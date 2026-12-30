package hdpack;
import com.badlogic.gdx.graphics.*; import com.badlogic.gdx.graphics.Pixmap.*; import java.nio.*;
/** Keeps a 4x copy (Pixmap.hd) in step with an image. Only images that touch HD art ever get one.
 *  It also hands the bigger copy to the graphics card. */
public final class H { public static final int Q=4; static int max=0;
  static Pixmap make(Pixmap p){ long w=(long)p.getWidth()*Q,h=(long)p.getHeight()*Q; // under 8px: mini-map samples, where HD only adds memory and gaps
    if(p.hdOwner!=null||w>16384||h>16384||p.getWidth()<8||p.getHeight()<8)return null;
    Pixmap n=new Pixmap((int)w,(int)h,p.getFormat()); n.setBlending(Blending.None); n.setFilter(Filter.NearestNeighbour); n.drawPixmap(p,0,0,p.getWidth(),p.getHeight(),0,0,(int)w,(int)h);
    n.setBlending(p.getBlending()); n.setFilter(p.getFilter()); attach(p,n); return n; }
  public static void attach(Pixmap p,Pixmap n){p.hd=n;n.hdOwner=p;}
  static Pixmap src(Pixmap s){return s.hd!=null&&!s.hd.isDisposed()&&s.hd.getWidth()==s.getWidth()*Q?s.hd:null;}
  public static void drawPixmap(Pixmap p,Pixmap s,int x,int y,int sx,int sy,int w,int h){ Pixmap a=src(s); if(p.hd==null&&(a==null||make(p)==null))return;
    if(a!=null)p.hd.drawPixmap(a,x*Q,y*Q,sx*Q,sy*Q,w*Q,h*Q); else near(p.hd,s,sx,sy,w,h,x,y,w,h); }
  public static void drawPixmap(Pixmap p,Pixmap s,int sx,int sy,int sw,int sh,int x,int y,int w,int h){ Pixmap a=src(s); if(p.hd==null&&(a==null||make(p)==null))return;
    if(a!=null)p.hd.drawPixmap(a,sx*Q,sy*Q,sw*Q,sh*Q,x*Q,y*Q,w*Q,h*Q); else near(p.hd,s,sx,sy,sw,sh,x,y,w,h); }
  static void near(Pixmap d,Pixmap s,int sx,int sy,int sw,int sh,int x,int y,int w,int h){ Filter f=d.getFilter(); d.setFilter(Filter.NearestNeighbour); d.drawPixmap(s,sx,sy,sw,sh,x*Q,y*Q,w*Q,h*Q); d.setFilter(f); }
  public static void fill(Pixmap p){if(p.hd!=null)p.hd.fill();}
  public static void setColor(Pixmap p,int c){if(p.hd!=null)p.hd.setColor(c);} public static void setColor(Pixmap p,float r,float g,float b,float a){if(p.hd!=null)p.hd.setColor(r,g,b,a);} public static void setColor(Pixmap p,Color c){if(p.hd!=null)p.hd.setColor(c);}
  public static void setBlending(Pixmap p,Blending b){if(p.hd!=null)p.hd.setBlending(b);} public static void setFilter(Pixmap p,Filter f){if(p.hd!=null)p.hd.setFilter(f);}
  public static void fillRectangle(Pixmap p,int x,int y,int w,int h){if(p.hd!=null)p.hd.fillRectangle(x*Q,y*Q,w*Q,h*Q);}
  public static void drawPixel(Pixmap p,int x,int y){if(p.hd!=null)p.hd.fillRectangle(x*Q,y*Q,Q,Q);}
  public static void drawPixel(Pixmap p,int x,int y,int c){if(p.hd!=null)for(int i=0;i<Q*Q;i++)p.hd.drawPixel(x*Q+i%Q,y*Q+i/Q,c);}
  public static void drawRectangle(Pixmap p,int x,int y,int w,int h){if(p.hd!=null)for(int i=0;i<Q;i++)p.hd.drawRectangle(x*Q+i,y*Q+i,w*Q-2*i,h*Q-2*i);}
  public static void drawLine(Pixmap p,int x,int y,int u,int v){if(p.hd!=null)for(int i=0;i<Q*Q;i++)p.hd.drawLine(x*Q+i%Q,y*Q+i/Q,u*Q+i%Q,v*Q+i/Q);}
  public static void drawCircle(Pixmap p,int x,int y,int r){if(p.hd!=null)for(int i=0;i<Q;i++)p.hd.drawCircle(x*Q+2,y*Q+2,r*Q+i);}
  public static void fillCircle(Pixmap p,int x,int y,int r){if(p.hd!=null)p.hd.fillCircle(x*Q+2,y*Q+2,r*Q+2);}
  public static void fillTriangle(Pixmap p,int a,int b,int c,int d,int e,int f){if(p.hd!=null)p.hd.fillTriangle(a*Q,b*Q,c*Q,d*Q,e*Q,f*Q);}
  public static void setPixels(Pixmap p,ByteBuffer b){drop(p);}
  static void drop(Pixmap p){Pixmap h=p.hd; if(h!=null){p.hd=null;h.hdOwner=null;if(!h.isDisposed())h.dispose();}}
  public static void dispose(Pixmap p){drop(p); Pixmap o=p.hdOwner; if(o!=null){p.hdOwner=null;o.hd=null;if(!o.isDisposed())o.dispose();}}
  // A moving part inside a still picture: <name>.move.png or .jpg holds the frames below each other, <name>.move.txt holds "x y frames milliseconds".
  static Pixmap moving,strip; static String from; static int[] at; static int tex=0,shown=-1,mip=-1;
  public static void move(Pixmap big,java.io.File f){ String b=f.getPath().replaceFirst("\\.png$",".move"); java.io.File t=new java.io.File(b+".txt"),i=new java.io.File(b+".png"); if(!i.isFile())i=new java.io.File(b+".jpg"); if(!t.isFile()||!i.isFile())return;
    try{ if(!b.equals(from)||strip==null){ int[] a=java.util.Arrays.stream(java.nio.file.Files.readString(t.toPath()).trim().split("\\s+")).mapToInt(Integer::parseInt).toArray(); Pixmap s=new Pixmap(new com.badlogic.gdx.files.FileHandle(i));
        if(a.length!=4||a[2]<1||a[3]<1||s.getHeight()%a[2]!=0||a[0]<0||a[1]<0||a[0]+s.getWidth()>big.getWidth()||a[1]+s.getHeight()/a[2]>big.getHeight()){s.dispose();throw new RuntimeException("does not fit the picture");}
        if(strip!=null)strip.dispose(); strip=s;at=a;from=b;tex=0; }
      moving=big; }catch(Exception e){System.err.println("[hd] "+t+": "+e);} }
  /** called by GLTexture right after it selects a texture for drawing: puts the frame for this moment into the picture */
  public static void bound(int handle){ if(handle!=tex||tex==0||strip==null)return; int n=(int)(System.nanoTime()/1000000L/at[3]%at[2]); if(n==shown)return; shown=n; GL20 g=com.badlogic.gdx.Gdx.gl; int h=strip.getHeight()/at[2]; ByteBuffer b=strip.getPixels(); int lim=b.limit(),size=lim/at[2];
    if(mip<0){IntBuffer q=ByteBuffer.allocateDirect(64).order(ByteOrder.nativeOrder()).asIntBuffer(); g.glGetTexParameteriv(GL20.GL_TEXTURE_2D,GL20.GL_TEXTURE_MIN_FILTER,q); mip=q.get(0)>=0x2700?1:0;}
    b.limit((n+1)*size); b.position(n*size); g.glPixelStorei(GL20.GL_UNPACK_ALIGNMENT,1); g.glTexSubImage2D(GL20.GL_TEXTURE_2D,0,at[0],at[1],strip.getWidth(),h,strip.getGLFormat(),strip.getGLType(),b); b.limit(lim); b.position(0);
    if(mip==1)g.glGenerateMipmap(GL20.GL_TEXTURE_2D); }
  public static void gone(int handle){ if(handle==tex){tex=0; if(strip!=null&&moving==null){strip.dispose();strip=null;}} }
  /** called by GLTexture with the image about to go to the graphics card */
  public static Pixmap upload(Pixmap p){ if(p==null||p.hd==null||p.hd.isDisposed())return p; // screens use 2x art, everything else 4x
    if(max==0){IntBuffer b=ByteBuffer.allocateDirect(64).order(ByteOrder.nativeOrder()).asIntBuffer(); com.badlogic.gdx.Gdx.gl.glGetIntegerv(GL20.GL_MAX_TEXTURE_SIZE,b); max=Math.max(1,b.get(0));}
    return p.hd.getWidth()>max||p.hd.getHeight()>max?p:big(p.hd); }
  static Pixmap big(Pixmap h){ if(h==moving){ IntBuffer b=ByteBuffer.allocateDirect(64).order(ByteOrder.nativeOrder()).asIntBuffer(); com.badlogic.gdx.Gdx.gl.glGetIntegerv(GL20.GL_TEXTURE_BINDING_2D,b); tex=b.get(0); shown=mip=-1; moving=null; } return h; }
}

package com.badlogic.gdx.graphics.glutils;
import com.badlogic.gdx.files.FileHandle; import com.badlogic.gdx.graphics.*; import com.badlogic.gdx.graphics.Pixmap.Format; import com.badlogic.gdx.utils.GdxRuntimeException;
/** libGDX FileTextureData; attaches retexture/<path> or retextureUI/<path>, when present, to the image it loads. */
public class FileTextureData implements TextureData {
  final FileHandle file; int width=0,height=0; Format format; Pixmap pixmap; boolean useMipMaps; boolean isPrepared=false;
  public FileTextureData(FileHandle f, Pixmap p, Format fm, boolean m){file=f;pixmap=p;format=fm;useMipMaps=m;
    if(p!=null){width=p.getWidth();height=p.getHeight();if(fm==null)format=p.getFormat();}}
  public boolean isPrepared(){return isPrepared;}
  public void prepare(){ if(isPrepared)throw new GdxRuntimeException("Already prepared");
    if(pixmap==null){pixmap=file.extension().equals("cim")?PixmapIO.readCIM(file):new Pixmap(file);width=pixmap.getWidth();height=pixmap.getHeight();if(format==null)format=pixmap.getFormat();}
    isPrepared=true;}
  public Pixmap consumePixmap(){ if(!isPrepared)throw new GdxRuntimeException("Call prepare() before calling getPixmap()");
    isPrepared=false; Pixmap p=pixmap; pixmap=null;
    boolean gpu=StackWalker.getInstance().walk(s->s.skip(1).findFirst()).map(x->x.getClassName().equals("com.badlogic.gdx.graphics.GLTexture")).orElse(false);
    java.io.File h=hd();
    // Map tilesets are uploaded again after the game pads them, so skip HD for the first, throwaway upload.
    if(h!=null&&gpu&&file.path().replace('\\','/').contains("/maps/")&&!file.sibling(file.nameWithoutExtension()+".atlas").exists())h=null;
    if(h!=null&&p.hd==null) try{ Pixmap q=new Pixmap(new FileHandle(h)); int k=q.getWidth()/p.getWidth(); if((k==hdpack.H.Q||k==2&&gpu)&&q.getWidth()==p.getWidth()*k&&q.getHeight()==p.getHeight()*k){ hdpack.H.attach(p,q); if(gpu)hdpack.H.move(q,h); } else q.dispose(); }catch(RuntimeException e){System.err.println("[hd] "+h+": "+e);}
    return p;}
  private java.io.File hd(){ if(file==null)return null; String s=file.path().replace('\\','/'); int i=s.lastIndexOf("res/adventure/"); if(i<0)return null;
    for(String d:new String[]{"retexture/","retextureUI/"}){ java.io.File h=new java.io.File(s.substring(0,i)+d+s.substring(i+4)); if(h.isFile())return h; } return null;}
  public boolean disposePixmap(){return true;} public int getWidth(){return width;} public int getHeight(){return height;} public Format getFormat(){return format;}
  public boolean useMipMaps(){return useMipMaps;} public boolean isManaged(){return true;} public FileHandle getFileHandle(){return file;}
  public TextureDataType getType(){return TextureDataType.Pixmap;} public void consumeCustomData(int t){throw new GdxRuntimeException("This TextureData implementation does not upload data itself");}
  public String toString(){return file.toString();}
}

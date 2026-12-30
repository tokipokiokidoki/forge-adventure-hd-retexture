package hdpack;
import java.lang.instrument.*; import java.security.ProtectionDomain; import java.util.*;
/** Swaps three libGDX image classes for versions that know about HD art. */
public class Agent { static final String G="com/badlogic/gdx/graphics/";
 public static void premain(String a, Instrumentation in) throws Exception { if(System.getProperty("hdpack")!=null)return; Map<String,byte[]> m=new HashMap<>();
  for(String c:new String[]{"Pixmap","GLTexture","glutils/FileTextureData"}) try(var s=Agent.class.getResourceAsStream("/patch/"+c.replace('/','_')+".bin")){m.put(G+c,s.readAllBytes());}
  System.setProperty("hdpack","on");
  in.addTransformer(new ClassFileTransformer(){public byte[] transform(ClassLoader l,String n,Class<?> c,ProtectionDomain d,byte[] x){
    if("forge/adventure/util/Config".equals(n)) try{return lock(x.clone(),Set.of("getFile","langFilePath"));}catch(Throwable t){return null;}
    return n==null?null:m.get(n);}});}
 /** Forge looks up files from several threads while it creates a world, but these methods share one text buffer.
  *  Two threads at once make a broken file name and world creation stops. Marking them synchronized lets one in at a time. */
 static byte[] lock(byte[] b,Set<String> names){ var u=java.nio.ByteBuffer.wrap(b); u.position(8); int n=u.getShort()&65535; String[] s=new String[n];
  for(int i=1;i<n;i++){ int t=u.get(); switch(t){ case 1->{byte[] q=new byte[u.getShort()&65535];u.get(q);s[i]=new String(q,java.nio.charset.StandardCharsets.UTF_8);}
    case 3,4,9,10,11,12,17,18->u.position(u.position()+4); case 5,6->{u.position(u.position()+8);i++;} case 7,8,16,19,20->u.position(u.position()+2); case 15->u.position(u.position()+3); default->throw new IllegalStateException(); } }
  u.position(u.position()+6); u.position(u.position()+2+2*(u.getShort(u.position())&65535)); int done=0;
  for(int k=0;k<2;k++) for(int c=u.getShort()&65535;c>0;c--){ int at=u.position(); int f=u.getShort(); String name=s[u.getShort()&65535]; u.getShort(); if(k==1&&names.contains(name)&&(f&0x400)==0){u.putShort(at,(short)(f|0x20));done++;}
    for(int a=u.getShort()&65535;a>0;a--){u.getShort();int len=u.getInt();u.position(u.position()+len);} }
  return done==0?null:b; }}

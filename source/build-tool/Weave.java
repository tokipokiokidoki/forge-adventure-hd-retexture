import jdk.internal.org.objectweb.asm.*; import java.nio.file.*; import java.util.*;
/** Build step: takes the engine's own Pixmap and GLTexture classes and adds calls into hdpack.H. */
public class Weave implements Opcodes {
  static final String PX="com/badlogic/gdx/graphics/Pixmap", GT="com/badlogic/gdx/graphics/GLTexture";
  static final Set<String> HOOK=Set.of("fill","drawRectangle","fillRectangle","drawPixel","setColor","setBlending","setFilter","drawPixmap","dispose","setPixels","drawLine","drawCircle","fillCircle","fillTriangle");
  public static void main(String[] a) throws Exception { Path out=Path.of(a[1]); int[] n={0,0,0};
    try(var fs=FileSystems.newFileSystem(Path.of(a[0]))){
      var r=new ClassReader(Files.readAllBytes(fs.getPath("/"+PX+".class"))); var w=new ClassWriter(r,ClassWriter.COMPUTE_MAXS);
      r.accept(new ClassVisitor(ASM8,w){
        public MethodVisitor visitMethod(int ac,String nm,String d,String s,String[] e){ var m=super.visitMethod(ac,nm,d,s,e);
          if(!HOOK.contains(nm)||(ac&ACC_STATIC)!=0||(nm.equals("drawPixmap")&&d.equals("(L"+PX+";II)V")))return m; n[0]++;
          return new MethodVisitor(ASM8,m){public void visitCode(){super.visitCode(); visitVarInsn(ALOAD,0); int i=1; for(Type t:Type.getArgumentTypes(d)){visitVarInsn(t.getOpcode(ILOAD),i);i+=t.getSize();}
            visitMethodInsn(INVOKESTATIC,"hdpack/H",nm,"(L"+PX+";"+d.substring(1),false);}};}
        public void visitEnd(){for(String f:new String[]{"hd","hdOwner"})visitField(ACC_PUBLIC|ACC_TRANSIENT,f,"L"+PX+";",null,null).visitEnd(); super.visitEnd();}},0);
      Files.createDirectories(out.resolve(PX).getParent()); Files.write(out.resolve(PX+".class"),w.toByteArray());
      r=new ClassReader(Files.readAllBytes(fs.getPath("/"+GT+".class"))); w=new ClassWriter(r,ClassWriter.COMPUTE_MAXS);
      r.accept(new ClassVisitor(ASM8,w){public MethodVisitor visitMethod(int ac,String nm,String d,String s,String[] e){ boolean bind=nm.equals("bind")&&d.equals("()V"),del=nm.equals("delete")&&d.equals("()V"); if(bind||del)n[2]++; return new MethodVisitor(ASM8,super.visitMethod(ac,nm,d,s,e)){
        void tell(String m){visitVarInsn(ALOAD,0);visitFieldInsn(GETFIELD,GT,"glHandle","I");super.visitMethodInsn(INVOKESTATIC,"hdpack/H",m,"(I)V",false);}
        public void visitCode(){super.visitCode(); if(del)tell("gone");}
        public void visitInsn(int o){if(bind&&o==RETURN)tell("bound"); super.visitInsn(o);}
        public void visitMethodInsn(int o,String ow,String mn,String md,boolean itf){super.visitMethodInsn(o,ow,mn,md,itf); if(mn.equals("consumePixmap")){n[1]++;super.visitMethodInsn(INVOKESTATIC,"hdpack/H","upload","(L"+PX+";)L"+PX+";",false);}}};}},0);
      Files.write(out.resolve(GT+".class"),w.toByteArray());}
    System.out.println("hooks "+n[0]+" uploads "+n[1]); if(n[0]<16||n[1]!=1||n[2]!=2)throw new Error("engine classes not as expected"); }
}

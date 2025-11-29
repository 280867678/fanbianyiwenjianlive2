package net.minidev.asm;

import java.lang.reflect.Method;
import java.util.HashMap;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.Label;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.Type;

public class BeansAccessBuilder {
    private static String METHOD_ACCESS_NAME = Type.getInternalName(BeansAccess.class);
    final String accessClassName;
    final String accessClassNameInternal;
    final Accessor[] accs;
    final String className;
    final String classNameInternal;
    final HashMap<Class<?>, Method> convMtds = new HashMap<>();
    Class<? extends Exception> exeptionClass = NoSuchFieldException.class;
    final DynamicClassLoader loader;
    final Class<?> type;

    private void dumpDebug(byte[] bArr, String str) {
    }

    public BeansAccessBuilder(Class<?> cls, Accessor[] accessorArr, DynamicClassLoader dynamicClassLoader) {
        this.type = cls;
        this.accs = accessorArr;
        this.loader = dynamicClassLoader;
        this.className = cls.getName();
        if (this.className.startsWith("java.")) {
            this.accessClassName = "net.minidev.asm." + this.className + "AccAccess";
        } else {
            this.accessClassName = this.className.concat("AccAccess");
        }
        this.accessClassNameInternal = this.accessClassName.replace('.', '/');
        this.classNameInternal = this.className.replace('.', '/');
    }

    public void addConversion(Iterable<Class<?>> iterable) {
        if (iterable != null) {
            for (Class<?> cls : iterable) {
                addConversion(cls);
            }
        }
    }

    public void addConversion(Class<?> cls) {
        if (cls != null) {
            Method[] methods = cls.getMethods();
            for (Method method : methods) {
                if ((method.getModifiers() & 8) != 0) {
                    Class<?>[] parameterTypes = method.getParameterTypes();
                    if (parameterTypes.length == 1 && parameterTypes[0].equals(Object.class)) {
                        Class<?> returnType = method.getReturnType();
                        if (!returnType.equals(Void.TYPE)) {
                            this.convMtds.put(returnType, method);
                        }
                    }
                }
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:45:0x01eb  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x01f2  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x0208  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x0280  */
    public Class<?> bulid() {
        Class<? extends Exception> cls;
        int i;
        Accessor[] accessorArr;
        int i2 = 1;
        ClassWriter classWriter = new ClassWriter(1);
        boolean z = this.accs.length > 10;
        classWriter.visit(50, 33, this.accessClassNameInternal, "Lnet/minidev/asm/BeansAccess<L" + this.classNameInternal + ";>;", METHOD_ACCESS_NAME, null);
        MethodVisitor visitMethod = classWriter.visitMethod(1, "<init>", "()V", null, null);
        visitMethod.visitCode();
        visitMethod.visitVarInsn(25, 0);
        visitMethod.visitMethodInsn(Opcodes.INVOKESPECIAL, METHOD_ACCESS_NAME, "<init>", "()V");
        visitMethod.visitInsn(177);
        visitMethod.visitMaxs(1, 1);
        visitMethod.visitEnd();
        MethodVisitor visitMethod2 = classWriter.visitMethod(1, "set", "(Ljava/lang/Object;ILjava/lang/Object;)V", null, null);
        visitMethod2.visitCode();
        Accessor[] accessorArr2 = this.accs;
        if (accessorArr2.length != 0) {
            if (accessorArr2.length > 14) {
                visitMethod2.visitVarInsn(21, 2);
                Label[] newLabels = ASMUtil.newLabels(this.accs.length);
                Label label = new Label();
                visitMethod2.visitTableSwitchInsn(0, newLabels.length - 1, label, newLabels);
                Accessor[] accessorArr3 = this.accs;
                int length = accessorArr3.length;
                int i3 = 0;
                int i4 = 0;
                while (i3 < length) {
                    Accessor accessor = accessorArr3[i3];
                    int i5 = i4 + 1;
                    visitMethod2.visitLabel(newLabels[i4]);
                    if (!accessor.isWritable()) {
                        visitMethod2.visitInsn(177);
                    } else {
                        internalSetFiled(visitMethod2, accessor);
                    }
                    i3++;
                    i4 = i5;
                }
                visitMethod2.visitLabel(label);
            } else {
                Label[] newLabels2 = ASMUtil.newLabels(accessorArr2.length);
                Accessor[] accessorArr4 = this.accs;
                int i6 = 0;
                for (Accessor accessor2 : accessorArr4) {
                    ifNotEqJmp(visitMethod2, 2, i6, newLabels2[i6]);
                    internalSetFiled(visitMethod2, accessor2);
                    visitMethod2.visitLabel(newLabels2[i6]);
                    visitMethod2.visitFrame(3, 0, null, 0, null);
                    i6++;
                }
            }
        }
        Class<? extends Exception> cls2 = this.exeptionClass;
        if (cls2 != null) {
            throwExIntParam(visitMethod2, cls2);
        } else {
            visitMethod2.visitInsn(177);
        }
        visitMethod2.visitMaxs(0, 0);
        visitMethod2.visitEnd();
        MethodVisitor visitMethod3 = classWriter.visitMethod(1, "get", "(Ljava/lang/Object;I)Ljava/lang/Object;", null, null);
        visitMethod3.visitCode();
        Accessor[] accessorArr5 = this.accs;
        int i7 = 192;
        int i8 = 176;
        if (accessorArr5.length == 0) {
            visitMethod3.visitFrame(3, 0, null, 0, null);
        } else if (accessorArr5.length > 14) {
            visitMethod3.visitVarInsn(21, 2);
            Label[] newLabels3 = ASMUtil.newLabels(this.accs.length);
            Label label2 = new Label();
            visitMethod3.visitTableSwitchInsn(0, newLabels3.length - 1, label2, newLabels3);
            Accessor[] accessorArr6 = this.accs;
            int length2 = accessorArr6.length;
            int i9 = 0;
            int i10 = 0;
            while (i9 < length2) {
                Accessor accessor3 = accessorArr6[i9];
                int i11 = i10 + 1;
                visitMethod3.visitLabel(newLabels3[i10]);
                visitMethod3.visitFrame(3, 0, null, 0, null);
                if (!accessor3.isReadable()) {
                    visitMethod3.visitInsn(i2);
                    visitMethod3.visitInsn(i8);
                } else {
                    visitMethod3.visitVarInsn(25, i2);
                    visitMethod3.visitTypeInsn(i7, this.classNameInternal);
                    Type type2 = Type.getType(accessor3.getType());
                    if (accessor3.isPublic()) {
                        visitMethod3.visitFieldInsn(180, this.classNameInternal, accessor3.getName(), type2.getDescriptor());
                    } else {
                        visitMethod3.visitMethodInsn(Opcodes.INVOKEVIRTUAL, this.classNameInternal, accessor3.getter.getName(), Type.getMethodDescriptor(accessor3.getter));
                    }
                    ASMUtil.autoBoxing(visitMethod3, type2);
                    visitMethod3.visitInsn(176);
                }
                i9++;
                i10 = i11;
                i8 = 176;
                i7 = 192;
                i2 = 1;
            }
            visitMethod3.visitLabel(label2);
            visitMethod3.visitFrame(3, 0, null, 0, null);
        } else {
            Label[] newLabels4 = ASMUtil.newLabels(accessorArr5.length);
            Accessor[] accessorArr7 = this.accs;
            int i12 = 0;
            for (Accessor accessor4 : accessorArr7) {
                ifNotEqJmp(visitMethod3, 2, i12, newLabels4[i12]);
                visitMethod3.visitVarInsn(25, 1);
                visitMethod3.visitTypeInsn(192, this.classNameInternal);
                Type type3 = Type.getType(accessor4.getType());
                if (accessor4.isPublic()) {
                    visitMethod3.visitFieldInsn(180, this.classNameInternal, accessor4.getName(), type3.getDescriptor());
                } else if (accessor4.getter != null) {
                    visitMethod3.visitMethodInsn(Opcodes.INVOKEVIRTUAL, this.classNameInternal, accessor4.getter.getName(), Type.getMethodDescriptor(accessor4.getter));
                } else {
                    throw new RuntimeException("no Getter for field " + accessor4.getName() + " in class " + this.className);
                }
                ASMUtil.autoBoxing(visitMethod3, type3);
                visitMethod3.visitInsn(176);
                visitMethod3.visitLabel(newLabels4[i12]);
                visitMethod3.visitFrame(3, 0, null, 0, null);
                i12++;
            }
            cls = this.exeptionClass;
            if (cls == null) {
                throwExIntParam(visitMethod3, cls);
                i = 0;
            } else {
                visitMethod3.visitInsn(1);
                visitMethod3.visitInsn(176);
                i = 0;
            }
            visitMethod3.visitMaxs(i, i);
            visitMethod3.visitEnd();
            if (!z) {
                MethodVisitor visitMethod4 = classWriter.visitMethod(1, "set", "(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;)V", null, null);
                visitMethod4.visitCode();
                Label[] newLabels5 = ASMUtil.newLabels(this.accs.length);
                Accessor[] accessorArr8 = this.accs;
                int i13 = 0;
                for (Accessor accessor5 : accessorArr8) {
                    visitMethod4.visitVarInsn(25, 2);
                    visitMethod4.visitLdcInsn(accessor5.fieldName);
                    visitMethod4.visitMethodInsn(Opcodes.INVOKEVIRTUAL, "java/lang/String", "equals", "(Ljava/lang/Object;)Z");
                    visitMethod4.visitJumpInsn(153, newLabels5[i13]);
                    internalSetFiled(visitMethod4, accessor5);
                    visitMethod4.visitLabel(newLabels5[i13]);
                    visitMethod4.visitFrame(3, 0, null, 0, null);
                    i13++;
                }
                Class<? extends Exception> cls3 = this.exeptionClass;
                if (cls3 != null) {
                    throwExStrParam(visitMethod4, cls3);
                } else {
                    visitMethod4.visitInsn(177);
                }
                visitMethod4.visitMaxs(0, 0);
                visitMethod4.visitEnd();
            }
            if (!z) {
                MethodVisitor visitMethod5 = classWriter.visitMethod(1, "get", "(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;", null, null);
                visitMethod5.visitCode();
                Label[] newLabels6 = ASMUtil.newLabels(this.accs.length);
                Accessor[] accessorArr9 = this.accs;
                int length3 = accessorArr9.length;
                int i14 = 0;
                int i15 = 0;
                while (i14 < length3) {
                    Accessor accessor6 = accessorArr9[i14];
                    visitMethod5.visitVarInsn(25, 2);
                    visitMethod5.visitLdcInsn(accessor6.fieldName);
                    visitMethod5.visitMethodInsn(Opcodes.INVOKEVIRTUAL, "java/lang/String", "equals", "(Ljava/lang/Object;)Z");
                    visitMethod5.visitJumpInsn(153, newLabels6[i15]);
                    visitMethod5.visitVarInsn(25, 1);
                    visitMethod5.visitTypeInsn(192, this.classNameInternal);
                    Type type4 = Type.getType(accessor6.getType());
                    if (accessor6.isPublic()) {
                        accessorArr = accessorArr9;
                        visitMethod5.visitFieldInsn(180, this.classNameInternal, accessor6.getName(), type4.getDescriptor());
                    } else {
                        accessorArr = accessorArr9;
                        visitMethod5.visitMethodInsn(Opcodes.INVOKEVIRTUAL, this.classNameInternal, accessor6.getter.getName(), Type.getMethodDescriptor(accessor6.getter));
                    }
                    ASMUtil.autoBoxing(visitMethod5, type4);
                    visitMethod5.visitInsn(176);
                    visitMethod5.visitLabel(newLabels6[i15]);
                    visitMethod5.visitFrame(3, 0, null, 0, null);
                    i15++;
                    i14++;
                    accessorArr9 = accessorArr;
                }
                Class<? extends Exception> cls4 = this.exeptionClass;
                if (cls4 != null) {
                    throwExStrParam(visitMethod5, cls4);
                } else {
                    visitMethod5.visitInsn(1);
                    visitMethod5.visitInsn(176);
                }
                visitMethod5.visitMaxs(0, 0);
                visitMethod5.visitEnd();
            }
            MethodVisitor visitMethod6 = classWriter.visitMethod(1, "newInstance", "()Ljava/lang/Object;", null, null);
            visitMethod6.visitCode();
            visitMethod6.visitTypeInsn(Opcodes.NEW, this.classNameInternal);
            visitMethod6.visitInsn(89);
            visitMethod6.visitMethodInsn(Opcodes.INVOKESPECIAL, this.classNameInternal, "<init>", "()V");
            visitMethod6.visitInsn(176);
            visitMethod6.visitMaxs(2, 1);
            visitMethod6.visitEnd();
            classWriter.visitEnd();
            return this.loader.defineClass(this.accessClassName, classWriter.toByteArray());
        }
        cls = this.exeptionClass;
        if (cls == null) {
        }
        visitMethod3.visitMaxs(i, i);
        visitMethod3.visitEnd();
        if (!z) {
        }
        if (!z) {
        }
        MethodVisitor visitMethod62 = classWriter.visitMethod(1, "newInstance", "()Ljava/lang/Object;", null, null);
        visitMethod62.visitCode();
        visitMethod62.visitTypeInsn(Opcodes.NEW, this.classNameInternal);
        visitMethod62.visitInsn(89);
        visitMethod62.visitMethodInsn(Opcodes.INVOKESPECIAL, this.classNameInternal, "<init>", "()V");
        visitMethod62.visitInsn(176);
        visitMethod62.visitMaxs(2, 1);
        visitMethod62.visitEnd();
        classWriter.visitEnd();
        return this.loader.defineClass(this.accessClassName, classWriter.toByteArray());
    }

    private void internalSetFiled(MethodVisitor methodVisitor, Accessor accessor) {
        methodVisitor.visitVarInsn(25, 1);
        methodVisitor.visitTypeInsn(192, this.classNameInternal);
        methodVisitor.visitVarInsn(25, 3);
        Type type2 = Type.getType(accessor.getType());
        Class<?> type3 = accessor.getType();
        String internalName = Type.getInternalName(type3);
        Method method = this.convMtds.get(type3);
        if (method != null) {
            methodVisitor.visitMethodInsn(Opcodes.INVOKESTATIC, Type.getInternalName(method.getDeclaringClass()), method.getName(), Type.getMethodDescriptor(method));
        } else if (accessor.isEnum()) {
            Label label = new Label();
            methodVisitor.visitJumpInsn(Opcodes.IFNULL, label);
            methodVisitor.visitVarInsn(25, 3);
            methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, "java/lang/Object", "toString", "()Ljava/lang/String;");
            methodVisitor.visitMethodInsn(Opcodes.INVOKESTATIC, internalName, "valueOf", "(Ljava/lang/String;)L" + internalName + ";");
            methodVisitor.visitVarInsn(58, 3);
            methodVisitor.visitLabel(label);
            methodVisitor.visitFrame(3, 0, null, 0, null);
            methodVisitor.visitVarInsn(25, 1);
            methodVisitor.visitTypeInsn(192, this.classNameInternal);
            methodVisitor.visitVarInsn(25, 3);
            methodVisitor.visitTypeInsn(192, internalName);
        } else if (type3.equals(String.class)) {
            Label label2 = new Label();
            methodVisitor.visitJumpInsn(Opcodes.IFNULL, label2);
            methodVisitor.visitVarInsn(25, 3);
            methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, "java/lang/Object", "toString", "()Ljava/lang/String;");
            methodVisitor.visitVarInsn(58, 3);
            methodVisitor.visitLabel(label2);
            methodVisitor.visitFrame(3, 0, null, 0, null);
            methodVisitor.visitVarInsn(25, 1);
            methodVisitor.visitTypeInsn(192, this.classNameInternal);
            methodVisitor.visitVarInsn(25, 3);
            methodVisitor.visitTypeInsn(192, internalName);
        } else {
            methodVisitor.visitTypeInsn(192, internalName);
        }
        if (accessor.isPublic()) {
            methodVisitor.visitFieldInsn(Opcodes.PUTFIELD, this.classNameInternal, accessor.getName(), type2.getDescriptor());
        } else {
            methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, this.classNameInternal, accessor.setter.getName(), Type.getMethodDescriptor(accessor.setter));
        }
        methodVisitor.visitInsn(177);
    }

    private void throwExIntParam(MethodVisitor methodVisitor, Class<?> cls) {
        String internalName = Type.getInternalName(cls);
        methodVisitor.visitTypeInsn(Opcodes.NEW, internalName);
        methodVisitor.visitInsn(89);
        methodVisitor.visitLdcInsn("mapping " + this.className + " failed to map field:");
        methodVisitor.visitVarInsn(21, 2);
        methodVisitor.visitMethodInsn(Opcodes.INVOKESTATIC, "java/lang/Integer", "toString", "(I)Ljava/lang/String;");
        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, "java/lang/String", "concat", "(Ljava/lang/String;)Ljava/lang/String;");
        methodVisitor.visitMethodInsn(Opcodes.INVOKESPECIAL, internalName, "<init>", "(Ljava/lang/String;)V");
        methodVisitor.visitInsn(Opcodes.ATHROW);
    }

    private void throwExStrParam(MethodVisitor methodVisitor, Class<?> cls) {
        String internalName = Type.getInternalName(cls);
        methodVisitor.visitTypeInsn(Opcodes.NEW, internalName);
        methodVisitor.visitInsn(89);
        methodVisitor.visitLdcInsn("mapping " + this.className + " failed to map field:");
        methodVisitor.visitVarInsn(25, 2);
        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, "java/lang/String", "concat", "(Ljava/lang/String;)Ljava/lang/String;");
        methodVisitor.visitMethodInsn(Opcodes.INVOKESPECIAL, internalName, "<init>", "(Ljava/lang/String;)V");
        methodVisitor.visitInsn(Opcodes.ATHROW);
    }

    private void ifNotEqJmp(MethodVisitor methodVisitor, int i, int i2, Label label) {
        methodVisitor.visitVarInsn(21, i);
        if (i2 == 0) {
            methodVisitor.visitJumpInsn(154, label);
        } else if (i2 == 1) {
            methodVisitor.visitInsn(4);
            methodVisitor.visitJumpInsn(160, label);
        } else if (i2 == 2) {
            methodVisitor.visitInsn(5);
            methodVisitor.visitJumpInsn(160, label);
        } else if (i2 == 3) {
            methodVisitor.visitInsn(6);
            methodVisitor.visitJumpInsn(160, label);
        } else if (i2 == 4) {
            methodVisitor.visitInsn(7);
            methodVisitor.visitJumpInsn(160, label);
        } else if (i2 == 5) {
            methodVisitor.visitInsn(8);
            methodVisitor.visitJumpInsn(160, label);
        } else if (i2 >= 6) {
            methodVisitor.visitIntInsn(16, i2);
            methodVisitor.visitJumpInsn(160, label);
        } else {
            throw new RuntimeException("non supported negative values");
        }
    }
}

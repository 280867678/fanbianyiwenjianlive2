package org.objectweb.asm;

import android.support.v4.internal.view.SupportMenu;
import android.support.v4.view.InputDeviceCompat;
import java.io.IOException;
import java.io.InputStream;
import kotlin.UByte;

public class ClassReader {
    public static final int EXPAND_FRAMES = 8;
    public static final int SKIP_CODE = 1;
    public static final int SKIP_DEBUG = 2;
    public static final int SKIP_FRAMES = 4;
    private final int[] a;
    public final byte[] b;
    private final String[] c;
    private final int d;
    public final int header;

    public ClassReader(InputStream inputStream) throws IOException {
        this(a(inputStream, false));
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    public ClassReader(String str) throws IOException {
        this(a(ClassLoader.getSystemResourceAsStream(r0.toString()), true));
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str.replace('.', '/'));
        stringBuffer.append(".class");
    }

    public ClassReader(byte[] bArr) {
        this(bArr, 0, bArr.length);
    }

    public ClassReader(byte[] bArr, int i, int i2) {
        this.b = bArr;
        if (readShort(i + 6) <= 52) {
            this.a = new int[readUnsignedShort(i + 8)];
            int length = this.a.length;
            this.c = new String[length];
            int i3 = 0;
            int i4 = i + 10;
            int i5 = 1;
            while (i5 < length) {
                int i6 = i4 + 1;
                this.a[i5] = i6;
                byte b2 = bArr[i4];
                int i7 = 5;
                if (b2 == 1) {
                    i7 = readUnsignedShort(i6) + 3;
                    if (i7 > i3) {
                        i3 = i7;
                    }
                } else if (b2 == 15) {
                    i7 = 4;
                } else if (!(b2 == 18 || b2 == 3 || b2 == 4)) {
                    if (b2 == 5 || b2 == 6) {
                        i7 = 9;
                        i5++;
                    } else {
                        switch (b2) {
                            case 9:
                            case 10:
                            case 11:
                            case 12:
                                break;
                            default:
                                i7 = 3;
                                continue;
                        }
                    }
                }
                i4 += i7;
                i5++;
            }
            this.d = i3;
            this.header = i4;
            return;
        }
        throw new IllegalArgumentException();
    }

    private int a() {
        int i = this.header;
        int readUnsignedShort = i + 8 + (readUnsignedShort(i + 6) * 2);
        for (int readUnsignedShort2 = readUnsignedShort(readUnsignedShort); readUnsignedShort2 > 0; readUnsignedShort2--) {
            for (int readUnsignedShort3 = readUnsignedShort(readUnsignedShort + 8); readUnsignedShort3 > 0; readUnsignedShort3--) {
                readUnsignedShort += readInt(readUnsignedShort + 12) + 6;
            }
            readUnsignedShort += 8;
        }
        int i2 = readUnsignedShort + 2;
        for (int readUnsignedShort4 = readUnsignedShort(i2); readUnsignedShort4 > 0; readUnsignedShort4--) {
            for (int readUnsignedShort5 = readUnsignedShort(i2 + 8); readUnsignedShort5 > 0; readUnsignedShort5--) {
                i2 += readInt(i2 + 12) + 6;
            }
            i2 += 8;
        }
        return i2 + 2;
    }

    private int a(int i, boolean z, boolean z2, Context context) {
        int i2;
        int i3;
        int i4;
        int i5;
        char[] cArr = context.c;
        Label[] labelArr = context.h;
        if (z) {
            int i6 = i + 1;
            i2 = this.b[i] & UByte.MAX_VALUE;
            i3 = i6;
        } else {
            context.o = -1;
            i3 = i;
            i2 = 255;
        }
        context.r = 0;
        if (i2 < 64) {
            context.p = 3;
            context.t = 0;
        } else if (i2 < 128) {
            i2 -= 64;
            i3 = a(context.u, 0, i3, cArr, labelArr);
            context.p = 4;
            context.t = 1;
        } else {
            i4 = readUnsignedShort(i3);
            i3 += 2;
            if (i2 == 247) {
                i3 = a(context.u, 0, i3, cArr, labelArr);
                context.p = 4;
                context.t = 1;
            } else {
                if (i2 >= 248 && i2 < 251) {
                    context.p = 2;
                    context.r = 251 - i2;
                    i5 = context.q - context.r;
                } else if (i2 == 251) {
                    context.p = 3;
                    context.t = 0;
                } else if (i2 < 255) {
                    int i7 = i2 - 251;
                    int i8 = z2 ? context.q : 0;
                    int i9 = i7;
                    while (i9 > 0) {
                        i3 = a(context.s, i8, i3, cArr, labelArr);
                        i9--;
                        i8++;
                    }
                    context.p = 1;
                    context.r = i7;
                    i5 = context.q + context.r;
                } else {
                    context.p = 0;
                    int readUnsignedShort = readUnsignedShort(i3);
                    int i10 = i3 + 2;
                    context.r = readUnsignedShort;
                    context.q = readUnsignedShort;
                    int i11 = 0;
                    while (readUnsignedShort > 0) {
                        i10 = a(context.s, i11, i10, cArr, labelArr);
                        readUnsignedShort--;
                        i11++;
                    }
                    int readUnsignedShort2 = readUnsignedShort(i10);
                    i3 = i10 + 2;
                    context.t = readUnsignedShort2;
                    int i12 = 0;
                    while (readUnsignedShort2 > 0) {
                        i3 = a(context.u, i12, i3, cArr, labelArr);
                        readUnsignedShort2--;
                        i12++;
                    }
                }
                context.q = i5;
                context.t = 0;
            }
            context.o += i4 + 1;
            readLabel(context.o, labelArr);
            return i3;
        }
        i4 = i2;
        context.o += i4 + 1;
        readLabel(context.o, labelArr);
        return i3;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:98:0x0104 */
    /* JADX DEBUG: Multi-variable search result rejected for r12v7, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r12v8, resolved type: short[] */
    /* JADX DEBUG: Multi-variable search result rejected for r12v9, resolved type: boolean[] */
    /* JADX DEBUG: Multi-variable search result rejected for r12v12, resolved type: byte[] */
    /* JADX DEBUG: Multi-variable search result rejected for r12v13, resolved type: char[] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v6, types: [float[]] */
    /* JADX WARN: Type inference failed for: r12v10, types: [int[]] */
    /* JADX WARN: Type inference failed for: r12v11, types: [long[]] */
    /* JADX WARN: Type inference failed for: r12v14, types: [double[]] */
    /* JADX WARNING: Incorrect type for immutable var: ssa=boolean[], code=char[], for r12v9, types: [boolean[]] */
    private int a(int i, char[] cArr, String str, AnnotationVisitor annotationVisitor) {
        Object obj;
        Object sh;
        char[] cArr2;
        int i2 = 0;
        if (annotationVisitor == null) {
            int i3 = this.b[i] & UByte.MAX_VALUE;
            return i3 != 64 ? i3 != 91 ? i3 != 101 ? i + 3 : i + 5 : a(i + 1, cArr, false, (AnnotationVisitor) null) : a(i + 3, cArr, true, (AnnotationVisitor) null);
        }
        int i4 = i + 1;
        int i5 = this.b[i] & UByte.MAX_VALUE;
        if (i5 == 64) {
            return a(i4 + 2, cArr, true, annotationVisitor.visitAnnotation(str, readUTF8(i4, cArr)));
        }
        if (i5 != 70) {
            if (i5 != 83) {
                if (i5 == 99) {
                    obj = Type.getType(readUTF8(i4, cArr));
                } else if (i5 == 101) {
                    annotationVisitor.visitEnum(str, readUTF8(i4, cArr), readUTF8(i4 + 2, cArr));
                    return i4 + 4;
                } else if (i5 == 115) {
                    obj = readUTF8(i4, cArr);
                } else if (!(i5 == 73 || i5 == 74)) {
                    if (i5 == 90) {
                        obj = readInt(this.a[readUnsignedShort(i4)]) == 0 ? Boolean.FALSE : Boolean.TRUE;
                    } else if (i5 != 91) {
                        switch (i5) {
                            case 66:
                                sh = new Byte((byte) readInt(this.a[readUnsignedShort(i4)]));
                                break;
                            case 67:
                                sh = new Character((char) readInt(this.a[readUnsignedShort(i4)]));
                                break;
                            case 68:
                                break;
                            default:
                                return i4;
                        }
                    } else {
                        int readUnsignedShort = readUnsignedShort(i4);
                        int i6 = i4 + 2;
                        if (readUnsignedShort == 0) {
                            return a(i6 - 2, cArr, false, annotationVisitor.visitArray(str));
                        }
                        int i7 = i6 + 1;
                        int i8 = this.b[i6] & UByte.MAX_VALUE;
                        if (i8 == 70) {
                            cArr2 = new float[readUnsignedShort];
                            while (i2 < readUnsignedShort) {
                                cArr2[i2] = Float.intBitsToFloat(readInt(this.a[readUnsignedShort(i7)]));
                                i7 += 3;
                                i2++;
                            }
                        } else if (i8 == 83) {
                            cArr2 = new short[readUnsignedShort];
                            while (i2 < readUnsignedShort) {
                                cArr2[i2] = (short) readInt(this.a[readUnsignedShort(i7)]);
                                i7 += 3;
                                i2++;
                            }
                        } else if (i8 == 90) {
                            cArr2 = new boolean[readUnsignedShort];
                            for (int i9 = 0; i9 < readUnsignedShort; i9++) {
                                cArr2[i9] = readInt(this.a[readUnsignedShort(i7)]) != 0;
                                i7 += 3;
                            }
                        } else if (i8 == 73) {
                            cArr2 = new int[readUnsignedShort];
                            while (i2 < readUnsignedShort) {
                                cArr2[i2] = readInt(this.a[readUnsignedShort(i7)]);
                                i7 += 3;
                                i2++;
                            }
                        } else if (i8 != 74) {
                            switch (i8) {
                                case 66:
                                    cArr2 = new byte[readUnsignedShort];
                                    while (i2 < readUnsignedShort) {
                                        cArr2[i2] = (byte) readInt(this.a[readUnsignedShort(i7)]);
                                        i7 += 3;
                                        i2++;
                                    }
                                    break;
                                case 67:
                                    cArr2 = new char[readUnsignedShort];
                                    while (i2 < readUnsignedShort) {
                                        cArr2[i2] = (char) readInt(this.a[readUnsignedShort(i7)]);
                                        i7 += 3;
                                        i2++;
                                    }
                                    break;
                                case 68:
                                    cArr2 = new double[readUnsignedShort];
                                    while (i2 < readUnsignedShort) {
                                        cArr2[i2] = Double.longBitsToDouble(readLong(this.a[readUnsignedShort(i7)]));
                                        i7 += 3;
                                        i2++;
                                    }
                                    break;
                                default:
                                    return a(i7 - 3, cArr, false, annotationVisitor.visitArray(str));
                            }
                        } else {
                            cArr2 = new long[readUnsignedShort];
                            while (i2 < readUnsignedShort) {
                                cArr2[i2] = readLong(this.a[readUnsignedShort(i7)]);
                                i7 += 3;
                                i2++;
                            }
                        }
                        annotationVisitor.visit(str, cArr2);
                        return i7 - 1;
                    }
                }
                annotationVisitor.visit(str, obj);
                return i4 + 2;
            }
            sh = new Short((short) readInt(this.a[readUnsignedShort(i4)]));
            annotationVisitor.visit(str, sh);
            return i4 + 2;
        }
        obj = readConst(readUnsignedShort(i4), cArr);
        annotationVisitor.visit(str, obj);
        return i4 + 2;
    }

    private int a(int i, char[] cArr, boolean z, AnnotationVisitor annotationVisitor) {
        int readUnsignedShort = readUnsignedShort(i);
        int i2 = i + 2;
        if (z) {
            while (readUnsignedShort > 0) {
                i2 = a(i2 + 2, cArr, readUTF8(i2, cArr), annotationVisitor);
                readUnsignedShort--;
            }
        } else {
            while (readUnsignedShort > 0) {
                i2 = a(i2, cArr, (String) null, annotationVisitor);
                readUnsignedShort--;
            }
        }
        if (annotationVisitor != null) {
            annotationVisitor.visitEnd();
        }
        return i2;
    }

    private int a(ClassVisitor classVisitor, Context context, int i) {
        int i2;
        Context context2 = context;
        char[] cArr = context2.c;
        int readUnsignedShort = readUnsignedShort(i);
        String readUTF8 = readUTF8(i + 2, cArr);
        String readUTF82 = readUTF8(i + 4, cArr);
        int i3 = i + 6;
        int i4 = i3;
        int i5 = readUnsignedShort;
        int readUnsignedShort2 = readUnsignedShort(i3);
        Attribute attribute = null;
        String str = null;
        Object obj = null;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        while (readUnsignedShort2 > 0) {
            String readUTF83 = readUTF8(i4 + 2, cArr);
            if ("ConstantValue".equals(readUTF83)) {
                int readUnsignedShort3 = readUnsignedShort(i4 + 8);
                obj = readUnsignedShort3 == 0 ? null : readConst(readUnsignedShort3, cArr);
            } else if ("Signature".equals(readUTF83)) {
                str = readUTF8(i4 + 8, cArr);
            } else {
                if ("Deprecated".equals(readUTF83)) {
                    i2 = 131072;
                } else if ("Synthetic".equals(readUTF83)) {
                    i2 = 266240;
                } else if ("RuntimeVisibleAnnotations".equals(readUTF83)) {
                    i9 = i4 + 8;
                } else if ("RuntimeVisibleTypeAnnotations".equals(readUTF83)) {
                    i7 = i4 + 8;
                } else if ("RuntimeInvisibleAnnotations".equals(readUTF83)) {
                    i8 = i4 + 8;
                } else if ("RuntimeInvisibleTypeAnnotations".equals(readUTF83)) {
                    i6 = i4 + 8;
                } else {
                    Attribute a2 = a(context2.a, readUTF83, i4 + 8, readInt(i4 + 4), cArr, -1, null);
                    if (a2 != null) {
                        a2.a = attribute;
                        i8 = i8;
                        attribute = a2;
                    } else {
                        i8 = i8;
                        attribute = attribute;
                    }
                    i9 = i9;
                    i6 = i6;
                    i7 = i7;
                }
                i5 |= i2;
            }
            i4 += readInt(i4 + 4) + 6;
            readUnsignedShort2--;
            context2 = context;
        }
        Attribute attribute2 = attribute;
        int i10 = i4 + 2;
        FieldVisitor visitField = classVisitor.visitField(i5, readUTF8, readUTF82, str, obj);
        if (visitField == null) {
            return i10;
        }
        if (i9 != 0) {
            int i11 = i9 + 2;
            for (int readUnsignedShort4 = readUnsignedShort(i9); readUnsignedShort4 > 0; readUnsignedShort4--) {
                i11 = a(i11 + 2, cArr, true, visitField.visitAnnotation(readUTF8(i11, cArr), true));
            }
        }
        if (i8 != 0) {
            int i12 = i8 + 2;
            for (int readUnsignedShort5 = readUnsignedShort(i8); readUnsignedShort5 > 0; readUnsignedShort5--) {
                i12 = a(i12 + 2, cArr, true, visitField.visitAnnotation(readUTF8(i12, cArr), false));
            }
        }
        if (i7 != 0) {
            int i13 = i7 + 2;
            for (int readUnsignedShort6 = readUnsignedShort(i7); readUnsignedShort6 > 0; readUnsignedShort6--) {
                int a3 = a(context, i13);
                i13 = a(a3 + 2, cArr, true, visitField.visitTypeAnnotation(context.i, context.j, readUTF8(a3, cArr), true));
            }
        }
        if (i6 != 0) {
            int i14 = i6 + 2;
            for (int readUnsignedShort7 = readUnsignedShort(i6); readUnsignedShort7 > 0; readUnsignedShort7--) {
                int a4 = a(context, i14);
                i14 = a(a4 + 2, cArr, true, visitField.visitTypeAnnotation(context.i, context.j, readUTF8(a4, cArr), false));
            }
        }
        while (attribute2 != null) {
            Attribute attribute3 = attribute2.a;
            attribute2.a = null;
            visitField.visitAttribute(attribute2);
            attribute2 = attribute3;
        }
        visitField.visitEnd();
        return i10;
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x0082  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0084  */
    private int a(Context context, int i) {
        int i2;
        int i3;
        int readInt = readInt(i);
        int i4 = readInt >>> 24;
        if (!(i4 == 0 || i4 == 1)) {
            int i5 = -16777216;
            if (i4 == 64 || i4 == 65) {
                i3 = readInt & -16777216;
                int readUnsignedShort = readUnsignedShort(i + 1);
                context.l = new Label[readUnsignedShort];
                context.m = new Label[readUnsignedShort];
                context.n = new int[readUnsignedShort];
                i2 = i + 3;
                for (int i6 = 0; i6 < readUnsignedShort; i6++) {
                    int readUnsignedShort2 = readUnsignedShort(i2);
                    int readUnsignedShort3 = readUnsignedShort(i2 + 2);
                    context.l[i6] = readLabel(readUnsignedShort2, context.h);
                    context.m[i6] = readLabel(readUnsignedShort2 + readUnsignedShort3, context.h);
                    context.n[i6] = readUnsignedShort(i2 + 4);
                    i2 += 6;
                }
                int readByte = readByte(i2);
                context.i = i3;
                context.j = readByte == 0 ? null : new TypePath(this.b, i2);
                return i2 + 1 + (readByte * 2);
            }
            switch (i4) {
                case 19:
                case 20:
                case 21:
                    i3 = readInt & -16777216;
                    i2 = i + 1;
                    break;
                case 22:
                    break;
                default:
                    switch (i4) {
                        case 71:
                        case 72:
                        case 73:
                        case 74:
                        case 75:
                            i3 = readInt & -16776961;
                            i2 = i + 4;
                            break;
                        default:
                            if (i4 < 67) {
                                i5 = InputDeviceCompat.SOURCE_ANY;
                            }
                            i3 = readInt & i5;
                            i2 = i + 3;
                            break;
                    }
            }
            int readByte2 = readByte(i2);
            context.i = i3;
            context.j = readByte2 == 0 ? null : new TypePath(this.b, i2);
            return i2 + 1 + (readByte2 * 2);
        }
        i3 = readInt & SupportMenu.CATEGORY_MASK;
        i2 = i + 2;
        int readByte22 = readByte(i2);
        context.i = i3;
        context.j = readByte22 == 0 ? null : new TypePath(this.b, i2);
        return i2 + 1 + (readByte22 * 2);
    }

    private int a(Object[] objArr, int i, int i2, char[] cArr, Label[] labelArr) {
        int i3 = i2 + 1;
        switch (this.b[i2] & UByte.MAX_VALUE) {
            case 0:
                objArr[i] = Opcodes.TOP;
                return i3;
            case 1:
                objArr[i] = Opcodes.INTEGER;
                return i3;
            case 2:
                objArr[i] = Opcodes.FLOAT;
                return i3;
            case 3:
                objArr[i] = Opcodes.DOUBLE;
                return i3;
            case 4:
                objArr[i] = Opcodes.LONG;
                return i3;
            case 5:
                objArr[i] = Opcodes.NULL;
                return i3;
            case 6:
                objArr[i] = Opcodes.UNINITIALIZED_THIS;
                return i3;
            case 7:
                objArr[i] = readClass(i3, cArr);
                break;
            default:
                objArr[i] = readLabel(readUnsignedShort(i3), labelArr);
                break;
        }
        return i3 + 2;
    }

    private String a(int i, int i2, char[] cArr) {
        int i3;
        int i4 = i2 + i;
        byte[] bArr = this.b;
        int i5 = 0;
        char c2 = 0;
        char c3 = 0;
        while (i < i4) {
            int i6 = i + 1;
            byte b2 = bArr[i];
            if (c2 != 0) {
                if (c2 == 1) {
                    cArr[i5] = (char) ((b2 & 63) | (c3 << 6));
                    i5++;
                    c2 = 0;
                } else if (c2 == 2) {
                    i3 = (b2 & 63) | (c3 << 6);
                }
                i = i6;
            } else {
                int i7 = b2 & UByte.MAX_VALUE;
                if (i7 < 128) {
                    cArr[i5] = (char) i7;
                    i5++;
                } else if (i7 >= 224 || i7 <= 191) {
                    c3 = (char) (i7 & 15);
                    c2 = 2;
                } else {
                    i3 = i7 & 31;
                }
                i = i6;
            }
            c3 = (char) i3;
            c2 = 1;
            i = i6;
        }
        return new String(cArr, 0, i5);
    }

    private Attribute a(Attribute[] attributeArr, String str, int i, int i2, char[] cArr, int i3, Label[] labelArr) {
        for (int i4 = 0; i4 < attributeArr.length; i4++) {
            if (attributeArr[i4].type.equals(str)) {
                return attributeArr[i4].read(this, i, i2, cArr, i3, labelArr);
            }
        }
        return new Attribute(str).read(this, i, i2, null, -1, null);
    }

    private void a(ClassWriter classWriter, Item[] itemArr, char[] cArr) {
        int i;
        boolean z;
        int a2 = a();
        int readUnsignedShort = readUnsignedShort(a2);
        while (true) {
            if (readUnsignedShort <= 0) {
                z = false;
                break;
            } else if ("BootstrapMethods".equals(readUTF8(a2 + 2, cArr))) {
                z = true;
                break;
            } else {
                a2 += readInt(a2 + 4) + 6;
                readUnsignedShort--;
            }
        }
        if (z) {
            int readUnsignedShort2 = readUnsignedShort(a2 + 8);
            int i2 = a2 + 10;
            int i3 = i2;
            for (i = 0; i < readUnsignedShort2; i++) {
                int i4 = (i3 - a2) - 10;
                int hashCode = readConst(readUnsignedShort(i3), cArr).hashCode();
                for (int readUnsignedShort3 = readUnsignedShort(i3 + 2); readUnsignedShort3 > 0; readUnsignedShort3--) {
                    hashCode ^= readConst(readUnsignedShort(i3 + 4), cArr).hashCode();
                    i3 += 2;
                }
                i3 += 4;
                Item item = new Item(i);
                item.a(i4, hashCode & Integer.MAX_VALUE);
                int length = item.j % itemArr.length;
                item.k = itemArr[length];
                itemArr[length] = item;
            }
            int readInt = readInt(a2 + 4);
            ByteVector byteVector = new ByteVector(readInt + 62);
            byteVector.putByteArray(this.b, i2, readInt - 2);
            classWriter.z = readUnsignedShort2;
            classWriter.A = byteVector;
        }
    }

    private void a(Context context) {
        int i;
        String str = context.g;
        Object[] objArr = context.s;
        int i2 = 0;
        if ((context.e & 8) == 0) {
            if ("<init>".equals(context.f)) {
                objArr[0] = Opcodes.UNINITIALIZED_THIS;
            } else {
                objArr[0] = readClass(this.header + 2, context.c);
            }
            i2 = 1;
        }
        int i3 = 1;
        while (true) {
            int i4 = i3 + 1;
            char charAt = str.charAt(i3);
            if (charAt == 'F') {
                i = i2 + 1;
                objArr[i2] = Opcodes.FLOAT;
            } else if (charAt != 'L') {
                if (!(charAt == 'S' || charAt == 'I')) {
                    if (charAt == 'J') {
                        i = i2 + 1;
                        objArr[i2] = Opcodes.LONG;
                    } else if (charAt != 'Z') {
                        if (charAt != '[') {
                            switch (charAt) {
                                case 'B':
                                case 'C':
                                    break;
                                case 'D':
                                    i = i2 + 1;
                                    objArr[i2] = Opcodes.DOUBLE;
                                    break;
                                default:
                                    context.q = i2;
                                    return;
                            }
                        } else {
                            while (str.charAt(i4) == '[') {
                                i4++;
                            }
                            if (str.charAt(i4) == 'L') {
                                do {
                                    i4++;
                                } while (str.charAt(i4) != ';');
                            }
                            int i5 = i4 + 1;
                            objArr[i2] = str.substring(i3, i5);
                            i3 = i5;
                            i2++;
                        }
                    }
                }
                i = i2 + 1;
                objArr[i2] = Opcodes.INTEGER;
            } else {
                int i6 = i4;
                while (str.charAt(i6) != ';') {
                    i6++;
                }
                objArr[i2] = str.substring(i4, i6);
                i2++;
                i3 = i6 + 1;
            }
            i2 = i;
            i3 = i4;
        }
    }

    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARNING: Removed duplicated region for block: B:170:0x04b9  */
    /* JADX WARNING: Removed duplicated region for block: B:172:0x04da  */
    /* JADX WARNING: Removed duplicated region for block: B:177:0x0510  */
    /* JADX WARNING: Removed duplicated region for block: B:181:0x0551  */
    /* JADX WARNING: Removed duplicated region for block: B:186:0x058e  */
    /* JADX WARNING: Removed duplicated region for block: B:187:0x05a0  */
    /* JADX WARNING: Removed duplicated region for block: B:188:0x05b2  */
    /* JADX WARNING: Removed duplicated region for block: B:189:0x05c6  */
    /* JADX WARNING: Removed duplicated region for block: B:191:0x05dd  */
    /* JADX WARNING: Removed duplicated region for block: B:195:0x05fd  */
    /* JADX WARNING: Removed duplicated region for block: B:199:0x0654  */
    /* JADX WARNING: Removed duplicated region for block: B:210:0x06a6  */
    /* JADX WARNING: Removed duplicated region for block: B:211:0x06b9  */
    /* JADX WARNING: Removed duplicated region for block: B:216:0x06d9  */
    /* JADX WARNING: Removed duplicated region for block: B:217:0x06ec  */
    /* JADX WARNING: Removed duplicated region for block: B:219:0x0702  */
    /* JADX WARNING: Removed duplicated region for block: B:221:0x0716  */
    /* JADX WARNING: Removed duplicated region for block: B:224:0x0728  */
    /* JADX WARNING: Removed duplicated region for block: B:228:0x072f  */
    /* JADX WARNING: Removed duplicated region for block: B:237:0x076b  */
    /* JADX WARNING: Removed duplicated region for block: B:241:0x0772  */
    /* JADX WARNING: Removed duplicated region for block: B:242:0x0792  */
    /* JADX WARNING: Removed duplicated region for block: B:245:0x079e  */
    /* JADX WARNING: Removed duplicated region for block: B:248:0x07b5  */
    private void a(MethodVisitor methodVisitor, Context context, int i) {
        int i2;
        boolean z;
        Label[] labelArr;
        Context context2;
        int[] iArr;
        int[] iArr2;
        Context context3;
        char[] cArr;
        int i3;
        int i4;
        int[] iArr3;
        String str;
        int i5;
        MethodVisitor methodVisitor2;
        int i6;
        boolean z2;
        Context context4;
        int[] iArr4;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        Label[] labelArr2;
        int i22;
        boolean z3;
        int i23;
        Object[] objArr;
        int i24;
        Object[] objArr2;
        int i25;
        int i26;
        MethodVisitor methodVisitor3;
        int i27;
        Label[] labelArr3;
        int readUnsignedShort;
        Label[] labelArr4;
        int i28;
        boolean z4;
        int i29;
        int[] iArr5;
        int[] iArr6;
        Label[] labelArr5;
        int i30;
        boolean z5;
        int[] iArr7;
        int[] iArr8;
        int i31;
        String str2;
        Attribute attribute;
        int i32;
        int i33;
        MethodVisitor methodVisitor4 = methodVisitor;
        Context context5 = context;
        byte[] bArr = this.b;
        char[] cArr2 = context5.c;
        int readUnsignedShort2 = readUnsignedShort(i);
        int readUnsignedShort3 = readUnsignedShort(i + 2);
        int readInt = readInt(i + 4);
        int i34 = i + 8;
        int i35 = i34 + readInt;
        Label[] labelArr6 = new Label[(readInt + 2)];
        context5.h = labelArr6;
        readLabel(readInt + 1, labelArr6);
        int i36 = i34;
        while (i36 < i35) {
            int i37 = i36 - i34;
            switch (ClassWriter.a[bArr[i36] & UByte.MAX_VALUE]) {
                case 0:
                case 4:
                    i36++;
                    break;
                case 1:
                case 3:
                case 11:
                    i36 += 2;
                    break;
                case 2:
                case 5:
                case 6:
                case 12:
                case 13:
                    i36 += 3;
                    break;
                case 7:
                case 8:
                    i36 += 5;
                    break;
                case 9:
                    readLabel(i37 + readShort(i36 + 1), labelArr6);
                    i36 += 3;
                    break;
                case 10:
                    readLabel(i37 + readInt(i36 + 1), labelArr6);
                    i36 += 5;
                    break;
                case 14:
                    int i38 = (i36 + 4) - (i37 & 3);
                    readLabel(readInt(i38) + i37, labelArr6);
                    for (int readInt2 = (readInt(i38 + 8) - readInt(i38 + 4)) + 1; readInt2 > 0; readInt2--) {
                        readLabel(readInt(i38 + 12) + i37, labelArr6);
                        i38 += 4;
                    }
                    i36 = i38 + 12;
                    break;
                case 15:
                    int i39 = (i36 + 4) - (i37 & 3);
                    readLabel(readInt(i39) + i37, labelArr6);
                    for (int readInt3 = readInt(i39 + 4); readInt3 > 0; readInt3--) {
                        readLabel(readInt(i39 + 12) + i37, labelArr6);
                        i39 += 8;
                    }
                    i36 = i39 + 8;
                    break;
                case 16:
                default:
                    i36 += 4;
                    break;
                case 17:
                    if ((bArr[i36 + 1] & UByte.MAX_VALUE) == 132) {
                        i36 += 6;
                        break;
                    }
                    i36 += 4;
                    break;
            }
        }
        for (int readUnsignedShort4 = readUnsignedShort(i36); readUnsignedShort4 > 0; readUnsignedShort4--) {
            i36 += 8;
            methodVisitor4.visitTryCatchBlock(readLabel(readUnsignedShort(i36 + 2), labelArr6), readLabel(readUnsignedShort(i36 + 4), labelArr6), readLabel(readUnsignedShort(i36 + 6), labelArr6), readUTF8(this.a[readUnsignedShort(i36)], cArr2));
        }
        int i40 = i36 + 2;
        boolean z6 = (context5.b & 8) != 0;
        int i41 = i40;
        int readUnsignedShort5 = readUnsignedShort(i40);
        int[] iArr9 = null;
        int[] iArr10 = null;
        int i42 = 0;
        int i43 = 0;
        int i44 = 0;
        int i45 = 0;
        boolean z7 = true;
        Attribute attribute2 = null;
        int i46 = 0;
        int i47 = -1;
        int i48 = -1;
        while (readUnsignedShort5 > 0) {
            String readUTF8 = readUTF8(i41 + 2, cArr2);
            if (!"LocalVariableTable".equals(readUTF8)) {
                iArr6 = iArr9;
                iArr5 = iArr10;
                if ("LocalVariableTypeTable".equals(readUTF8)) {
                    i45 = i41 + 8;
                } else if (!"LineNumberTable".equals(readUTF8)) {
                    if ("RuntimeVisibleTypeAnnotations".equals(readUTF8)) {
                        int[] a2 = a(methodVisitor4, context5, i41 + 8, true);
                        iArr10 = a2;
                        i47 = (a2.length == 0 || readByte(a2[0]) < 67) ? -1 : readUnsignedShort(a2[0] + 1);
                        z4 = z6;
                        labelArr4 = labelArr6;
                        i28 = i35;
                        iArr9 = iArr6;
                    } else if ("RuntimeInvisibleTypeAnnotations".equals(readUTF8)) {
                        iArr9 = a(methodVisitor4, context5, i41 + 8, false);
                        i48 = (iArr9.length == 0 || readByte(iArr9[0]) < 67) ? -1 : readUnsignedShort(iArr9[0] + 1);
                        z4 = z6;
                        labelArr4 = labelArr6;
                        i28 = i35;
                        i29 = readInt;
                        iArr10 = iArr5;
                        i41 += readInt(i41 + 4) + 6;
                        readUnsignedShort5--;
                        methodVisitor4 = methodVisitor;
                        labelArr6 = labelArr4;
                        readInt = i29;
                        z6 = z4;
                        i35 = i28;
                    } else if ("StackMapTable".equals(readUTF8)) {
                        if ((context5.b & 4) == 0) {
                            i42 = i41 + 10;
                            i43 = readInt(i41 + 4);
                            i46 = readUnsignedShort(i41 + 8);
                        }
                    } else if (!"StackMap".equals(readUTF8)) {
                        Attribute attribute3 = attribute2;
                        int i49 = 0;
                        while (i49 < context5.a.length) {
                            if (context5.a[i49].type.equals(readUTF8)) {
                                iArr8 = iArr6;
                                attribute = attribute3;
                                iArr7 = iArr5;
                                str2 = readUTF8;
                                i31 = readInt;
                                z5 = z6;
                                labelArr5 = labelArr6;
                                i30 = i35;
                                Attribute read = context5.a[i49].read(this, i41 + 8, readInt(i41 + 4), cArr2, i34 - 8, labelArr5);
                                if (read != null) {
                                    read.a = attribute;
                                    attribute3 = read;
                                    i49++;
                                    labelArr6 = labelArr5;
                                    readUTF8 = str2;
                                    readInt = i31;
                                    iArr6 = iArr8;
                                    iArr5 = iArr7;
                                    z6 = z5;
                                    i35 = i30;
                                }
                            } else {
                                attribute = attribute3;
                                str2 = readUTF8;
                                z5 = z6;
                                labelArr5 = labelArr6;
                                i30 = i35;
                                iArr8 = iArr6;
                                iArr7 = iArr5;
                                i31 = readInt;
                            }
                            attribute3 = attribute;
                            i49++;
                            labelArr6 = labelArr5;
                            readUTF8 = str2;
                            readInt = i31;
                            iArr6 = iArr8;
                            iArr5 = iArr7;
                            z6 = z5;
                            i35 = i30;
                        }
                        z4 = z6;
                        labelArr4 = labelArr6;
                        i28 = i35;
                        i29 = readInt;
                        attribute2 = attribute3;
                        iArr9 = iArr6;
                        iArr10 = iArr5;
                        i41 += readInt(i41 + 4) + 6;
                        readUnsignedShort5--;
                        methodVisitor4 = methodVisitor;
                        labelArr6 = labelArr4;
                        readInt = i29;
                        z6 = z4;
                        i35 = i28;
                    } else if ((context5.b & 4) == 0) {
                        i42 = i41 + 10;
                        i43 = readInt(i41 + 4);
                        i46 = readUnsignedShort(i41 + 8);
                        z4 = z6;
                        labelArr4 = labelArr6;
                        i28 = i35;
                        iArr9 = iArr6;
                        iArr10 = iArr5;
                        z7 = false;
                    }
                    i29 = readInt;
                    i41 += readInt(i41 + 4) + 6;
                    readUnsignedShort5--;
                    methodVisitor4 = methodVisitor;
                    labelArr6 = labelArr4;
                    readInt = i29;
                    z6 = z4;
                    i35 = i28;
                } else if ((context5.b & 2) == 0) {
                    int i50 = i41;
                    for (int readUnsignedShort6 = readUnsignedShort(i41 + 8); readUnsignedShort6 > 0; readUnsignedShort6--) {
                        int readUnsignedShort7 = readUnsignedShort(i50 + 10);
                        if (labelArr6[readUnsignedShort7] == null) {
                            readLabel(readUnsignedShort7, labelArr6).a |= 1;
                        }
                        Label label = labelArr6[readUnsignedShort7];
                        while (label.b > 0) {
                            if (label.k == null) {
                                label.k = new Label();
                            }
                            label = label.k;
                        }
                        label.b = readUnsignedShort(i50 + 12);
                        i50 += 4;
                    }
                }
                z4 = z6;
                labelArr4 = labelArr6;
                i28 = i35;
                iArr9 = iArr6;
                iArr10 = iArr5;
                i29 = readInt;
                i41 += readInt(i41 + 4) + 6;
                readUnsignedShort5--;
                methodVisitor4 = methodVisitor;
                labelArr6 = labelArr4;
                readInt = i29;
                z6 = z4;
                i35 = i28;
            } else if ((context5.b & 2) == 0) {
                int i51 = i41 + 8;
                int readUnsignedShort8 = readUnsignedShort(i51);
                int i52 = i41;
                while (readUnsignedShort8 > 0) {
                    int i53 = i52 + 10;
                    int readUnsignedShort9 = readUnsignedShort(i53);
                    if (labelArr6[readUnsignedShort9] == null) {
                        i33 = i53;
                        i32 = i51;
                        readLabel(readUnsignedShort9, labelArr6).a |= 1;
                    } else {
                        i33 = i53;
                        i32 = i51;
                    }
                    int readUnsignedShort10 = readUnsignedShort9 + readUnsignedShort(i52 + 12);
                    if (labelArr6[readUnsignedShort10] == null) {
                        readLabel(readUnsignedShort10, labelArr6).a |= 1;
                    }
                    readUnsignedShort8--;
                    i52 = i33;
                    iArr9 = iArr9;
                    iArr10 = iArr10;
                    i51 = i32;
                }
                z4 = z6;
                labelArr4 = labelArr6;
                i28 = i35;
                i44 = i51;
                i29 = readInt;
                i41 += readInt(i41 + 4) + 6;
                readUnsignedShort5--;
                methodVisitor4 = methodVisitor;
                labelArr6 = labelArr4;
                readInt = i29;
                z6 = z4;
                i35 = i28;
            } else {
                iArr6 = iArr9;
                iArr5 = iArr10;
            }
            z4 = z6;
            labelArr4 = labelArr6;
            i28 = i35;
            iArr9 = iArr6;
            iArr10 = iArr5;
            i29 = readInt;
            i41 += readInt(i41 + 4) + 6;
            readUnsignedShort5--;
            methodVisitor4 = methodVisitor;
            labelArr6 = labelArr4;
            readInt = i29;
            z6 = z4;
            i35 = i28;
        }
        int[] iArr11 = iArr9;
        int[] iArr12 = iArr10;
        Label[] labelArr7 = labelArr6;
        int i54 = i35;
        int i55 = readInt;
        if (i42 != 0) {
            context5.o = -1;
            context5.p = 0;
            context5.q = 0;
            context5.r = 0;
            context5.t = 0;
            context5.s = new Object[readUnsignedShort3];
            context5.u = new Object[readUnsignedShort2];
            z = z6;
            if (z) {
                a(context5);
            }
            int i56 = i42;
            while (i56 < (i42 + i43) - 2) {
                if (bArr[i56] != 8 || (readUnsignedShort = readUnsignedShort(i56 + 1)) < 0) {
                    labelArr3 = labelArr7;
                    i27 = i55;
                } else {
                    i27 = i55;
                    if (readUnsignedShort >= i27 || (bArr[i34 + readUnsignedShort] & UByte.MAX_VALUE) != 187) {
                        labelArr3 = labelArr7;
                    } else {
                        labelArr3 = labelArr7;
                        readLabel(readUnsignedShort, labelArr3);
                    }
                }
                i56++;
                labelArr7 = labelArr3;
                i55 = i27;
            }
            labelArr = labelArr7;
            i2 = i55;
            context2 = context5;
        } else {
            labelArr = labelArr7;
            i2 = i55;
            z = z6;
            context2 = null;
        }
        Context context6 = context2;
        int i57 = i34;
        int i58 = 0;
        int i59 = 0;
        while (true) {
            int i60 = i54;
            if (i57 < i60) {
                int i61 = i57 - i34;
                Label label2 = labelArr[i61];
                if (label2 != null) {
                    label2.k = null;
                    i5 = readUnsignedShort2;
                    methodVisitor2 = methodVisitor;
                    methodVisitor2.visitLabel(label2);
                    if ((context5.b & 2) == 0 && label2.b > 0) {
                        methodVisitor2.visitLineNumber(label2.b, label2);
                        for (Label label3 = label2.k; label3 != null; label3 = label3.k) {
                            methodVisitor2.visitLineNumber(label3.b, label2);
                        }
                    }
                } else {
                    i5 = readUnsignedShort2;
                    methodVisitor2 = methodVisitor;
                }
                Context context7 = context6;
                int i62 = i42;
                while (context7 != null) {
                    if (context7.o != i61) {
                        i18 = -1;
                        if (context7.o != -1) {
                            i6 = bArr[i57] & UByte.MAX_VALUE;
                            switch (ClassWriter.a[i6]) {
                                case 0:
                                    z2 = z;
                                    context4 = context7;
                                    methodVisitor2.visitInsn(i6);
                                    i57++;
                                    i8 = i58;
                                    i7 = i47;
                                    iArr4 = iArr12;
                                    while (iArr4 != null && i8 < iArr4.length && i7 <= i61) {
                                        if (i7 == i61) {
                                            int a3 = a(context5, iArr4[i8]);
                                            a(a3 + 2, cArr2, true, methodVisitor2.visitInsnAnnotation(context5.i, context5.j, readUTF8(a3, cArr2), true));
                                        }
                                        i8++;
                                        i7 = (i8 < iArr4.length || readByte(iArr4[i8]) < 67) ? -1 : readUnsignedShort(iArr4[i8] + 1);
                                    }
                                    i9 = i59;
                                    i10 = i48;
                                    while (iArr11 != null && i9 < iArr11.length && i10 <= i61) {
                                        if (i10 != i61) {
                                            int a4 = a(context5, iArr11[i9]);
                                            i13 = i8;
                                            i12 = i7;
                                            i11 = i62;
                                            a(a4 + 2, cArr2, true, methodVisitor2.visitInsnAnnotation(context5.i, context5.j, readUTF8(a4, cArr2), false));
                                        } else {
                                            i13 = i8;
                                            i12 = i7;
                                            i11 = i62;
                                        }
                                        i9++;
                                        if (i9 >= iArr11.length) {
                                            if (readByte(iArr11[i9]) >= 67) {
                                                i10 = readUnsignedShort(iArr11[i9] + 1);
                                                i8 = i13;
                                                i7 = i12;
                                                i62 = i11;
                                            }
                                        }
                                        i10 = -1;
                                        i8 = i13;
                                        i7 = i12;
                                        i62 = i11;
                                    }
                                    i58 = i8;
                                    i42 = i62;
                                    i48 = i10;
                                    iArr11 = iArr11;
                                    iArr12 = iArr4;
                                    z7 = z7;
                                    i47 = i7;
                                    readUnsignedShort2 = i5;
                                    labelArr = labelArr;
                                    i54 = i60;
                                    readUnsignedShort3 = readUnsignedShort3;
                                    i2 = i2;
                                    context6 = context4;
                                    z = z2;
                                    i59 = i9;
                                    break;
                                case 1:
                                    z2 = z;
                                    context4 = context7;
                                    methodVisitor2.visitIntInsn(i6, bArr[i57 + 1]);
                                    i57 += 2;
                                    i8 = i58;
                                    i7 = i47;
                                    iArr4 = iArr12;
                                    while (iArr4 != null) {
                                        if (i7 == i61) {
                                        }
                                        i8++;
                                        if (i8 < iArr4.length) {
                                            break;
                                        }
                                        break;
                                    }
                                    i9 = i59;
                                    i10 = i48;
                                    while (iArr11 != null) {
                                        if (i10 != i61) {
                                        }
                                        i9++;
                                        if (i9 >= iArr11.length) {
                                        }
                                        i10 = -1;
                                        i8 = i13;
                                        i7 = i12;
                                        i62 = i11;
                                        break;
                                    }
                                    i58 = i8;
                                    i42 = i62;
                                    i48 = i10;
                                    iArr11 = iArr11;
                                    iArr12 = iArr4;
                                    z7 = z7;
                                    i47 = i7;
                                    readUnsignedShort2 = i5;
                                    labelArr = labelArr;
                                    i54 = i60;
                                    readUnsignedShort3 = readUnsignedShort3;
                                    i2 = i2;
                                    context6 = context4;
                                    z = z2;
                                    i59 = i9;
                                    break;
                                case 2:
                                    z2 = z;
                                    context4 = context7;
                                    methodVisitor2.visitIntInsn(i6, readShort(i57 + 1));
                                    i57 += 3;
                                    i8 = i58;
                                    i7 = i47;
                                    iArr4 = iArr12;
                                    while (iArr4 != null) {
                                    }
                                    i9 = i59;
                                    i10 = i48;
                                    while (iArr11 != null) {
                                    }
                                    i58 = i8;
                                    i42 = i62;
                                    i48 = i10;
                                    iArr11 = iArr11;
                                    iArr12 = iArr4;
                                    z7 = z7;
                                    i47 = i7;
                                    readUnsignedShort2 = i5;
                                    labelArr = labelArr;
                                    i54 = i60;
                                    readUnsignedShort3 = readUnsignedShort3;
                                    i2 = i2;
                                    context6 = context4;
                                    z = z2;
                                    i59 = i9;
                                    break;
                                case 3:
                                    z2 = z;
                                    context4 = context7;
                                    methodVisitor2.visitVarInsn(i6, bArr[i57 + 1] & UByte.MAX_VALUE);
                                    i57 += 2;
                                    i8 = i58;
                                    i7 = i47;
                                    iArr4 = iArr12;
                                    while (iArr4 != null) {
                                    }
                                    i9 = i59;
                                    i10 = i48;
                                    while (iArr11 != null) {
                                    }
                                    i58 = i8;
                                    i42 = i62;
                                    i48 = i10;
                                    iArr11 = iArr11;
                                    iArr12 = iArr4;
                                    z7 = z7;
                                    i47 = i7;
                                    readUnsignedShort2 = i5;
                                    labelArr = labelArr;
                                    i54 = i60;
                                    readUnsignedShort3 = readUnsignedShort3;
                                    i2 = i2;
                                    context6 = context4;
                                    z = z2;
                                    i59 = i9;
                                    break;
                                case 4:
                                    z2 = z;
                                    context4 = context7;
                                    if (i6 > 54) {
                                        i14 = i6 - 59;
                                        i15 = (i14 >> 2) + 54;
                                    } else {
                                        i14 = i6 - 26;
                                        i15 = (i14 >> 2) + 21;
                                    }
                                    methodVisitor2.visitVarInsn(i15, i14 & 3);
                                    i57++;
                                    i8 = i58;
                                    i7 = i47;
                                    iArr4 = iArr12;
                                    while (iArr4 != null) {
                                    }
                                    i9 = i59;
                                    i10 = i48;
                                    while (iArr11 != null) {
                                    }
                                    i58 = i8;
                                    i42 = i62;
                                    i48 = i10;
                                    iArr11 = iArr11;
                                    iArr12 = iArr4;
                                    z7 = z7;
                                    i47 = i7;
                                    readUnsignedShort2 = i5;
                                    labelArr = labelArr;
                                    i54 = i60;
                                    readUnsignedShort3 = readUnsignedShort3;
                                    i2 = i2;
                                    context6 = context4;
                                    z = z2;
                                    i59 = i9;
                                    break;
                                case 5:
                                    z2 = z;
                                    context4 = context7;
                                    methodVisitor2.visitTypeInsn(i6, readClass(i57 + 1, cArr2));
                                    i57 += 3;
                                    i8 = i58;
                                    i7 = i47;
                                    iArr4 = iArr12;
                                    while (iArr4 != null) {
                                    }
                                    i9 = i59;
                                    i10 = i48;
                                    while (iArr11 != null) {
                                    }
                                    i58 = i8;
                                    i42 = i62;
                                    i48 = i10;
                                    iArr11 = iArr11;
                                    iArr12 = iArr4;
                                    z7 = z7;
                                    i47 = i7;
                                    readUnsignedShort2 = i5;
                                    labelArr = labelArr;
                                    i54 = i60;
                                    readUnsignedShort3 = readUnsignedShort3;
                                    i2 = i2;
                                    context6 = context4;
                                    z = z2;
                                    i59 = i9;
                                    break;
                                case 6:
                                case 7:
                                    z2 = z;
                                    int i63 = this.a[readUnsignedShort(i57 + 1)];
                                    boolean z8 = bArr[i63 + -1] == 11;
                                    String readClass = readClass(i63, cArr2);
                                    int i64 = this.a[readUnsignedShort(i63 + 2)];
                                    String readUTF82 = readUTF8(i64, cArr2);
                                    String readUTF83 = readUTF8(i64 + 2, cArr2);
                                    if (i6 < 182) {
                                        methodVisitor2.visitFieldInsn(i6, readClass, readUTF82, readUTF83);
                                        context4 = context7;
                                        i16 = i6;
                                    } else {
                                        context4 = context7;
                                        i16 = i6;
                                        methodVisitor.visitMethodInsn(i6, readClass, readUTF82, readUTF83, z8);
                                    }
                                    if (i16 == 185) {
                                        i57 += 5;
                                        i8 = i58;
                                        i7 = i47;
                                        iArr4 = iArr12;
                                        while (iArr4 != null) {
                                        }
                                        i9 = i59;
                                        i10 = i48;
                                        while (iArr11 != null) {
                                        }
                                        i58 = i8;
                                        i42 = i62;
                                        i48 = i10;
                                        iArr11 = iArr11;
                                        iArr12 = iArr4;
                                        z7 = z7;
                                        i47 = i7;
                                        readUnsignedShort2 = i5;
                                        labelArr = labelArr;
                                        i54 = i60;
                                        readUnsignedShort3 = readUnsignedShort3;
                                        i2 = i2;
                                        context6 = context4;
                                        z = z2;
                                        i59 = i9;
                                    }
                                    i57 += 3;
                                    i8 = i58;
                                    i7 = i47;
                                    iArr4 = iArr12;
                                    while (iArr4 != null) {
                                    }
                                    i9 = i59;
                                    i10 = i48;
                                    while (iArr11 != null) {
                                    }
                                    i58 = i8;
                                    i42 = i62;
                                    i48 = i10;
                                    iArr11 = iArr11;
                                    iArr12 = iArr4;
                                    z7 = z7;
                                    i47 = i7;
                                    readUnsignedShort2 = i5;
                                    labelArr = labelArr;
                                    i54 = i60;
                                    readUnsignedShort3 = readUnsignedShort3;
                                    i2 = i2;
                                    context6 = context4;
                                    z = z2;
                                    i59 = i9;
                                    break;
                                case 8:
                                    z2 = z;
                                    int i65 = this.a[readUnsignedShort(i57 + 1)];
                                    int i66 = context5.d[readUnsignedShort(i65)];
                                    Handle handle = (Handle) readConst(readUnsignedShort(i66), cArr2);
                                    int readUnsignedShort11 = readUnsignedShort(i66 + 2);
                                    Object[] objArr3 = new Object[readUnsignedShort11];
                                    int i67 = i66 + 4;
                                    for (int i68 = 0; i68 < readUnsignedShort11; i68++) {
                                        objArr3[i68] = readConst(readUnsignedShort(i67), cArr2);
                                        i67 += 2;
                                    }
                                    int i69 = this.a[readUnsignedShort(i65 + 2)];
                                    methodVisitor2.visitInvokeDynamicInsn(readUTF8(i69, cArr2), readUTF8(i69 + 2, cArr2), handle, objArr3);
                                    i57 += 5;
                                    context4 = context7;
                                    i8 = i58;
                                    i7 = i47;
                                    iArr4 = iArr12;
                                    while (iArr4 != null) {
                                    }
                                    i9 = i59;
                                    i10 = i48;
                                    while (iArr11 != null) {
                                    }
                                    i58 = i8;
                                    i42 = i62;
                                    i48 = i10;
                                    iArr11 = iArr11;
                                    iArr12 = iArr4;
                                    z7 = z7;
                                    i47 = i7;
                                    readUnsignedShort2 = i5;
                                    labelArr = labelArr;
                                    i54 = i60;
                                    readUnsignedShort3 = readUnsignedShort3;
                                    i2 = i2;
                                    context6 = context4;
                                    z = z2;
                                    i59 = i9;
                                    break;
                                case 9:
                                    z2 = z;
                                    methodVisitor2.visitJumpInsn(i6, labelArr[i61 + readShort(i57 + 1)]);
                                    i57 += 3;
                                    context4 = context7;
                                    i8 = i58;
                                    i7 = i47;
                                    iArr4 = iArr12;
                                    while (iArr4 != null) {
                                    }
                                    i9 = i59;
                                    i10 = i48;
                                    while (iArr11 != null) {
                                    }
                                    i58 = i8;
                                    i42 = i62;
                                    i48 = i10;
                                    iArr11 = iArr11;
                                    iArr12 = iArr4;
                                    z7 = z7;
                                    i47 = i7;
                                    readUnsignedShort2 = i5;
                                    labelArr = labelArr;
                                    i54 = i60;
                                    readUnsignedShort3 = readUnsignedShort3;
                                    i2 = i2;
                                    context6 = context4;
                                    z = z2;
                                    i59 = i9;
                                    break;
                                case 10:
                                    z2 = z;
                                    methodVisitor2.visitJumpInsn(i6 - 33, labelArr[i61 + readInt(i57 + 1)]);
                                    i57 += 5;
                                    context4 = context7;
                                    i8 = i58;
                                    i7 = i47;
                                    iArr4 = iArr12;
                                    while (iArr4 != null) {
                                    }
                                    i9 = i59;
                                    i10 = i48;
                                    while (iArr11 != null) {
                                    }
                                    i58 = i8;
                                    i42 = i62;
                                    i48 = i10;
                                    iArr11 = iArr11;
                                    iArr12 = iArr4;
                                    z7 = z7;
                                    i47 = i7;
                                    readUnsignedShort2 = i5;
                                    labelArr = labelArr;
                                    i54 = i60;
                                    readUnsignedShort3 = readUnsignedShort3;
                                    i2 = i2;
                                    context6 = context4;
                                    z = z2;
                                    i59 = i9;
                                    break;
                                case 11:
                                    z2 = z;
                                    methodVisitor2.visitLdcInsn(readConst(bArr[i57 + 1] & UByte.MAX_VALUE, cArr2));
                                    i57 += 2;
                                    context4 = context7;
                                    i8 = i58;
                                    i7 = i47;
                                    iArr4 = iArr12;
                                    while (iArr4 != null) {
                                    }
                                    i9 = i59;
                                    i10 = i48;
                                    while (iArr11 != null) {
                                    }
                                    i58 = i8;
                                    i42 = i62;
                                    i48 = i10;
                                    iArr11 = iArr11;
                                    iArr12 = iArr4;
                                    z7 = z7;
                                    i47 = i7;
                                    readUnsignedShort2 = i5;
                                    labelArr = labelArr;
                                    i54 = i60;
                                    readUnsignedShort3 = readUnsignedShort3;
                                    i2 = i2;
                                    context6 = context4;
                                    z = z2;
                                    i59 = i9;
                                    break;
                                case 12:
                                    z2 = z;
                                    methodVisitor2.visitLdcInsn(readConst(readUnsignedShort(i57 + 1), cArr2));
                                    i57 += 3;
                                    context4 = context7;
                                    i8 = i58;
                                    i7 = i47;
                                    iArr4 = iArr12;
                                    while (iArr4 != null) {
                                    }
                                    i9 = i59;
                                    i10 = i48;
                                    while (iArr11 != null) {
                                    }
                                    i58 = i8;
                                    i42 = i62;
                                    i48 = i10;
                                    iArr11 = iArr11;
                                    iArr12 = iArr4;
                                    z7 = z7;
                                    i47 = i7;
                                    readUnsignedShort2 = i5;
                                    labelArr = labelArr;
                                    i54 = i60;
                                    readUnsignedShort3 = readUnsignedShort3;
                                    i2 = i2;
                                    context6 = context4;
                                    z = z2;
                                    i59 = i9;
                                    break;
                                case 13:
                                    z2 = z;
                                    methodVisitor2.visitIincInsn(bArr[i57 + 1] & UByte.MAX_VALUE, bArr[i57 + 2]);
                                    i57 += 3;
                                    context4 = context7;
                                    i8 = i58;
                                    i7 = i47;
                                    iArr4 = iArr12;
                                    while (iArr4 != null) {
                                    }
                                    i9 = i59;
                                    i10 = i48;
                                    while (iArr11 != null) {
                                    }
                                    i58 = i8;
                                    i42 = i62;
                                    i48 = i10;
                                    iArr11 = iArr11;
                                    iArr12 = iArr4;
                                    z7 = z7;
                                    i47 = i7;
                                    readUnsignedShort2 = i5;
                                    labelArr = labelArr;
                                    i54 = i60;
                                    readUnsignedShort3 = readUnsignedShort3;
                                    i2 = i2;
                                    context6 = context4;
                                    z = z2;
                                    i59 = i9;
                                    break;
                                case 14:
                                    int i70 = (i57 + 4) - (i61 & 3);
                                    int readInt4 = i61 + readInt(i70);
                                    int readInt5 = readInt(i70 + 4);
                                    int readInt6 = readInt(i70 + 8);
                                    Label[] labelArr8 = new Label[((readInt6 - readInt5) + 1)];
                                    int i71 = i70 + 12;
                                    z2 = z;
                                    for (int i72 = 0; i72 < labelArr8.length; i72++) {
                                        labelArr8[i72] = labelArr[readInt(i71) + i61];
                                        i71 += 4;
                                    }
                                    methodVisitor2.visitTableSwitchInsn(readInt5, readInt6, labelArr[readInt4], labelArr8);
                                    i57 = i71;
                                    context4 = context7;
                                    i8 = i58;
                                    i7 = i47;
                                    iArr4 = iArr12;
                                    while (iArr4 != null) {
                                    }
                                    i9 = i59;
                                    i10 = i48;
                                    while (iArr11 != null) {
                                    }
                                    i58 = i8;
                                    i42 = i62;
                                    i48 = i10;
                                    iArr11 = iArr11;
                                    iArr12 = iArr4;
                                    z7 = z7;
                                    i47 = i7;
                                    readUnsignedShort2 = i5;
                                    labelArr = labelArr;
                                    i54 = i60;
                                    readUnsignedShort3 = readUnsignedShort3;
                                    i2 = i2;
                                    context6 = context4;
                                    z = z2;
                                    i59 = i9;
                                    break;
                                case 15:
                                    int i73 = (i57 + 4) - (i61 & 3);
                                    int readInt7 = readInt(i73) + i61;
                                    int readInt8 = readInt(i73 + 4);
                                    int[] iArr13 = new int[readInt8];
                                    Label[] labelArr9 = new Label[readInt8];
                                    i57 = i73 + 8;
                                    int i74 = 0;
                                    while (i74 < readInt8) {
                                        iArr13[i74] = readInt(i57);
                                        labelArr9[i74] = labelArr[readInt(i57 + 4) + i61];
                                        i57 += 8;
                                        i74++;
                                        readInt8 = readInt8;
                                    }
                                    methodVisitor2.visitLookupSwitchInsn(labelArr[readInt7], iArr13, labelArr9);
                                    z2 = z;
                                    context4 = context7;
                                    i8 = i58;
                                    i7 = i47;
                                    iArr4 = iArr12;
                                    while (iArr4 != null) {
                                    }
                                    i9 = i59;
                                    i10 = i48;
                                    while (iArr11 != null) {
                                    }
                                    i58 = i8;
                                    i42 = i62;
                                    i48 = i10;
                                    iArr11 = iArr11;
                                    iArr12 = iArr4;
                                    z7 = z7;
                                    i47 = i7;
                                    readUnsignedShort2 = i5;
                                    labelArr = labelArr;
                                    i54 = i60;
                                    readUnsignedShort3 = readUnsignedShort3;
                                    i2 = i2;
                                    context6 = context4;
                                    z = z2;
                                    i59 = i9;
                                    break;
                                case 16:
                                default:
                                    z2 = z;
                                    context4 = context7;
                                    methodVisitor2.visitMultiANewArrayInsn(readClass(i57 + 1, cArr2), bArr[i57 + 3] & UByte.MAX_VALUE);
                                    i57 += 4;
                                    i8 = i58;
                                    i7 = i47;
                                    iArr4 = iArr12;
                                    while (iArr4 != null) {
                                    }
                                    i9 = i59;
                                    i10 = i48;
                                    while (iArr11 != null) {
                                    }
                                    i58 = i8;
                                    i42 = i62;
                                    i48 = i10;
                                    iArr11 = iArr11;
                                    iArr12 = iArr4;
                                    z7 = z7;
                                    i47 = i7;
                                    readUnsignedShort2 = i5;
                                    labelArr = labelArr;
                                    i54 = i60;
                                    readUnsignedShort3 = readUnsignedShort3;
                                    i2 = i2;
                                    context6 = context4;
                                    z = z2;
                                    i59 = i9;
                                    break;
                                case 17:
                                    int i75 = bArr[i57 + 1] & UByte.MAX_VALUE;
                                    if (i75 == 132) {
                                        methodVisitor2.visitIincInsn(readUnsignedShort(i57 + 2), readShort(i57 + 4));
                                        i17 = i57 + 6;
                                    } else {
                                        methodVisitor2.visitVarInsn(i75, readUnsignedShort(i57 + 2));
                                        i17 = i57 + 4;
                                    }
                                    i57 = i17;
                                    z2 = z;
                                    context4 = context7;
                                    i8 = i58;
                                    i7 = i47;
                                    iArr4 = iArr12;
                                    while (iArr4 != null) {
                                    }
                                    i9 = i59;
                                    i10 = i48;
                                    while (iArr11 != null) {
                                    }
                                    i58 = i8;
                                    i42 = i62;
                                    i48 = i10;
                                    iArr11 = iArr11;
                                    iArr12 = iArr4;
                                    z7 = z7;
                                    i47 = i7;
                                    readUnsignedShort2 = i5;
                                    labelArr = labelArr;
                                    i54 = i60;
                                    readUnsignedShort3 = readUnsignedShort3;
                                    i2 = i2;
                                    context6 = context4;
                                    z = z2;
                                    i59 = i9;
                                    break;
                            }
                        }
                    } else {
                        i18 = -1;
                    }
                    if (context7.o != i18) {
                        if (!z7 || z) {
                            i21 = i60;
                            i22 = i57;
                            labelArr2 = labelArr;
                            i20 = readUnsignedShort3;
                            i19 = i2;
                            i23 = i61;
                            z3 = z7;
                            i26 = -1;
                            i25 = context7.q;
                            objArr2 = context7.s;
                            i24 = context7.t;
                            objArr = context7.u;
                            methodVisitor3 = methodVisitor;
                        } else {
                            int i76 = context7.p;
                            i25 = context7.r;
                            objArr2 = context7.s;
                            i24 = context7.t;
                            objArr = context7.u;
                            methodVisitor3 = methodVisitor;
                            i20 = readUnsignedShort3;
                            i23 = i61;
                            i26 = i76;
                            i21 = i60;
                            i19 = i2;
                            z3 = z7;
                            i22 = i57;
                            labelArr2 = labelArr;
                        }
                        methodVisitor3.visitFrame(i26, i25, objArr2, i24, objArr);
                    } else {
                        i21 = i60;
                        i22 = i57;
                        labelArr2 = labelArr;
                        i20 = readUnsignedShort3;
                        i19 = i2;
                        z3 = z7;
                        i23 = i61;
                    }
                    if (i46 > 0) {
                        i62 = a(i62, z3, z, context7);
                        i46--;
                        i61 = i23;
                        z7 = z3;
                        i57 = i22;
                        labelArr = labelArr2;
                        i60 = i21;
                        readUnsignedShort3 = i20;
                        i2 = i19;
                    } else {
                        i61 = i23;
                        z7 = z3;
                        i57 = i22;
                        labelArr = labelArr2;
                        i60 = i21;
                        readUnsignedShort3 = i20;
                        i2 = i19;
                        context7 = null;
                    }
                }
                i6 = bArr[i57] & UByte.MAX_VALUE;
                switch (ClassWriter.a[i6]) {
                }
            } else {
                int i77 = readUnsignedShort3;
                int i78 = readUnsignedShort2;
                int[] iArr14 = iArr11;
                int[] iArr15 = iArr12;
                if (labelArr[i2] != null) {
                    methodVisitor.visitLabel(labelArr[i2]);
                }
                if ((context5.b & 2) == 0 && i44 != 0) {
                    if (i45 != 0) {
                        int[] iArr16 = new int[(readUnsignedShort(i45) * 3)];
                        int length = iArr16.length;
                        int i79 = i45 + 2;
                        while (length > 0) {
                            int i80 = length - 1;
                            iArr16[i80] = i79 + 6;
                            int i81 = i80 - 1;
                            iArr16[i81] = readUnsignedShort(i79 + 8);
                            length = i81 - 1;
                            iArr16[length] = readUnsignedShort(i79);
                            i79 += 10;
                        }
                        iArr3 = iArr16;
                    } else {
                        iArr3 = null;
                    }
                    int readUnsignedShort12 = readUnsignedShort(i44);
                    int i82 = i44 + 2;
                    while (readUnsignedShort12 > 0) {
                        int readUnsignedShort13 = readUnsignedShort(i82);
                        int readUnsignedShort14 = readUnsignedShort(i82 + 2);
                        int readUnsignedShort15 = readUnsignedShort(i82 + 8);
                        if (iArr3 != null) {
                            int i83 = 0;
                            while (true) {
                                if (i83 < iArr3.length) {
                                    if (iArr3[i83] == readUnsignedShort13 && iArr3[i83 + 1] == readUnsignedShort15) {
                                        str = readUTF8(iArr3[i83 + 2], cArr2);
                                    } else {
                                        i83 += 3;
                                    }
                                }
                            }
                        }
                        str = null;
                        methodVisitor.visitLocalVariable(readUTF8(i82 + 4, cArr2), readUTF8(i82 + 6, cArr2), str, labelArr[readUnsignedShort13], labelArr[readUnsignedShort13 + readUnsignedShort14], readUnsignedShort15);
                        i82 += 10;
                        readUnsignedShort12--;
                        iArr14 = iArr14;
                    }
                }
                int i84 = 1;
                if (iArr15 != null) {
                    int i85 = 0;
                    while (i85 < iArr15.length) {
                        if ((readByte(iArr15[i85]) >> i84) == 32) {
                            int a5 = a(context5, iArr15[i85]);
                            iArr2 = iArr15;
                            i3 = i77;
                            i4 = i78;
                            cArr = cArr2;
                            context3 = context5;
                            a(a5 + 2, cArr, true, methodVisitor.visitLocalVariableAnnotation(context5.i, context5.j, context5.l, context5.m, context5.n, readUTF8(a5, cArr2), true));
                        } else {
                            iArr2 = iArr15;
                            cArr = cArr2;
                            context3 = context5;
                            i4 = i78;
                            i3 = i77;
                        }
                        i85++;
                        i78 = i4;
                        i77 = i3;
                        cArr2 = cArr;
                        context5 = context3;
                        iArr15 = iArr2;
                        i84 = 1;
                    }
                }
                Context context8 = context5;
                int i86 = 1;
                int[] iArr17 = iArr14;
                if (iArr17 != null) {
                    int i87 = 0;
                    while (i87 < iArr17.length) {
                        if ((readByte(iArr17[i87]) >> i86) == 32) {
                            int a6 = a(context8, iArr17[i87]);
                            iArr = iArr17;
                            a(a6 + 2, cArr2, true, methodVisitor.visitLocalVariableAnnotation(context8.i, context8.j, context8.l, context8.m, context8.n, readUTF8(a6, cArr2), false));
                        } else {
                            iArr = iArr17;
                        }
                        i87++;
                        context8 = context;
                        iArr17 = iArr;
                        i86 = 1;
                    }
                }
                Attribute attribute4 = attribute2;
                while (attribute4 != null) {
                    Attribute attribute5 = attribute4.a;
                    attribute4.a = null;
                    methodVisitor.visitAttribute(attribute4);
                    attribute4 = attribute5;
                }
                methodVisitor.visitMaxs(i78, i77);
                return;
            }
        }
    }

    private static byte[] a(InputStream inputStream, boolean z) throws IOException {
        if (inputStream != null) {
            try {
                byte[] bArr = new byte[inputStream.available()];
                int i = 0;
                while (true) {
                    int read = inputStream.read(bArr, i, bArr.length - i);
                    if (read == -1) {
                        if (i < bArr.length) {
                            byte[] bArr2 = new byte[i];
                            System.arraycopy(bArr, 0, bArr2, 0, i);
                            bArr = bArr2;
                        }
                        if (z) {
                            inputStream.close();
                        }
                        return bArr;
                    }
                    i += read;
                    if (i == bArr.length) {
                        int read2 = inputStream.read();
                        if (read2 < 0) {
                            return bArr;
                        }
                        byte[] bArr3 = new byte[(bArr.length + 1000)];
                        System.arraycopy(bArr, 0, bArr3, 0, i);
                        bArr3[i] = (byte) read2;
                        i++;
                        bArr = bArr3;
                    }
                }
            } finally {
                if (z) {
                    inputStream.close();
                }
            }
        } else {
            throw new IOException("Class not found");
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x0061  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x007e  */
    private int[] a(MethodVisitor methodVisitor, Context context, int i, boolean z) {
        int i2;
        char[] cArr = context.c;
        int[] iArr = new int[readUnsignedShort(i)];
        int i3 = i + 2;
        for (int i4 = 0; i4 < iArr.length; i4++) {
            iArr[i4] = i3;
            int readInt = readInt(i3);
            int i5 = readInt >>> 24;
            if (!(i5 == 0 || i5 == 1)) {
                if (i5 == 64 || i5 == 65) {
                    for (int readUnsignedShort = readUnsignedShort(i3 + 1); readUnsignedShort > 0; readUnsignedShort--) {
                        int readUnsignedShort2 = readUnsignedShort(i3 + 3);
                        int readUnsignedShort3 = readUnsignedShort(i3 + 5);
                        readLabel(readUnsignedShort2, context.h);
                        readLabel(readUnsignedShort2 + readUnsignedShort3, context.h);
                        i3 += 6;
                    }
                } else {
                    switch (i5) {
                        case 19:
                        case 20:
                        case 21:
                            i2 = i3 + 1;
                            break;
                        case 22:
                            break;
                        default:
                            switch (i5) {
                                case 71:
                                case 72:
                                case 73:
                                case 74:
                                case 75:
                                    i2 = i3 + 4;
                                    break;
                            }
                    }
                    int readByte = readByte(i2);
                    TypePath typePath = null;
                    if (i5 == 66) {
                        if (readByte != 0) {
                            typePath = new TypePath(this.b, i2);
                        }
                        int i6 = i2 + (readByte * 2) + 1;
                        i3 = a(i6 + 2, cArr, true, methodVisitor.visitTryCatchAnnotation(readInt, typePath, readUTF8(i6, cArr), z));
                    } else {
                        i3 = a(i2 + 3 + (readByte * 2), cArr, true, (AnnotationVisitor) null);
                    }
                }
                i2 = i3 + 3;
                int readByte2 = readByte(i2);
                TypePath typePath2 = null;
                if (i5 == 66) {
                }
            }
            i2 = i3 + 2;
            int readByte22 = readByte(i2);
            TypePath typePath22 = null;
            if (i5 == 66) {
            }
        }
        return iArr;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:69:0x01bf, code lost:
        if (r1.j == 0) goto L_0x01de;
     */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x01e3  */
    private int b(ClassVisitor classVisitor, Context context, int i) {
        boolean z;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        String str;
        String[] strArr;
        int i7;
        int i8;
        int i9;
        int i10;
        char[] cArr = context.c;
        context.e = readUnsignedShort(i);
        context.f = readUTF8(i + 2, cArr);
        context.g = readUTF8(i + 4, cArr);
        int i11 = i + 6;
        int i12 = i11;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        String[] strArr2 = null;
        String str2 = null;
        Attribute attribute = null;
        int i19 = 0;
        int i20 = 0;
        int i21 = 0;
        int i22 = 0;
        for (int readUnsignedShort = readUnsignedShort(i11); readUnsignedShort > 0; readUnsignedShort--) {
            String readUTF8 = readUTF8(i12 + 2, cArr);
            if (!"Code".equals(readUTF8)) {
                if ("Exceptions".equals(readUTF8)) {
                    String[] strArr3 = new String[readUnsignedShort(i12 + 8)];
                    i8 = i14;
                    int i23 = i12 + 10;
                    for (int i24 = 0; i24 < strArr3.length; i24++) {
                        strArr3[i24] = readClass(i23, cArr);
                        i23 += 2;
                    }
                    strArr2 = strArr3;
                    i20 = i23;
                } else {
                    i8 = i14;
                    if ("Signature".equals(readUTF8)) {
                        str2 = readUTF8(i12 + 8, cArr);
                    } else {
                        if ("Deprecated".equals(readUTF8)) {
                            i9 = context.e;
                            i10 = 131072;
                        } else if ("RuntimeVisibleAnnotations".equals(readUTF8)) {
                            i18 = i12 + 8;
                        } else if ("RuntimeVisibleTypeAnnotations".equals(readUTF8)) {
                            i15 = i12 + 8;
                        } else if ("AnnotationDefault".equals(readUTF8)) {
                            i16 = i12 + 8;
                        } else if ("Synthetic".equals(readUTF8)) {
                            i9 = context.e;
                            i10 = 266240;
                        } else if ("RuntimeInvisibleAnnotations".equals(readUTF8)) {
                            i17 = i12 + 8;
                        } else if ("RuntimeInvisibleTypeAnnotations".equals(readUTF8)) {
                            i14 = i12 + 8;
                        } else if ("RuntimeVisibleParameterAnnotations".equals(readUTF8)) {
                            i13 = i12 + 8;
                            i14 = i8;
                            i12 += readInt(i12 + 4) + 6;
                        } else if ("RuntimeInvisibleParameterAnnotations".equals(readUTF8)) {
                            i21 = i12 + 8;
                        } else if ("MethodParameters".equals(readUTF8)) {
                            i19 = i12 + 8;
                        } else {
                            i6 = i13;
                            i5 = i8;
                            i4 = i15;
                            i7 = i16;
                            i3 = i17;
                            i2 = i18;
                            strArr = strArr2;
                            str = str2;
                            Attribute a2 = a(context.a, readUTF8, i12 + 8, readInt(i12 + 4), cArr, -1, null);
                            if (a2 != null) {
                                a2.a = attribute;
                                attribute = a2;
                            }
                            i16 = i7;
                            strArr2 = strArr;
                            str2 = str;
                            i13 = i6;
                            i14 = i5;
                            i15 = i4;
                            i17 = i3;
                            i18 = i2;
                            i12 += readInt(i12 + 4) + 6;
                        }
                        context.e = i9 | i10;
                        i4 = i15;
                        i7 = i16;
                        i3 = i17;
                        i2 = i18;
                        str = str2;
                        i5 = i8;
                        i6 = i13;
                        strArr = strArr2;
                        i16 = i7;
                        strArr2 = strArr;
                        str2 = str;
                        i13 = i6;
                        i14 = i5;
                        i15 = i4;
                        i17 = i3;
                        i18 = i2;
                        i12 += readInt(i12 + 4) + 6;
                    }
                }
                i14 = i8;
            } else if ((context.b & 1) == 0) {
                i22 = i12 + 8;
            } else {
                i5 = i14;
                i4 = i15;
                i7 = i16;
                i3 = i17;
                i2 = i18;
                str = str2;
                i6 = i13;
                strArr = strArr2;
                i16 = i7;
                strArr2 = strArr;
                str2 = str;
                i13 = i6;
                i14 = i5;
                i15 = i4;
                i17 = i3;
                i18 = i2;
                i12 += readInt(i12 + 4) + 6;
            }
            i13 = i13;
            i12 += readInt(i12 + 4) + 6;
        }
        int i25 = i12 + 2;
        MethodVisitor visitMethod = classVisitor.visitMethod(context.e, context.f, context.g, str2, strArr2);
        if (visitMethod == null) {
            return i25;
        }
        if (visitMethod instanceof MethodWriter) {
            MethodWriter methodWriter = (MethodWriter) visitMethod;
            if (methodWriter.b.M == this && str2 == methodWriter.g) {
                if (strArr2 != null) {
                    if (strArr2.length == methodWriter.j) {
                        int length = strArr2.length - 1;
                        while (true) {
                            if (length < 0) {
                                break;
                            }
                            int i26 = i20 - 2;
                            if (methodWriter.k[length] != readUnsignedShort(i26)) {
                                break;
                            }
                            length--;
                            i20 = i26;
                        }
                    }
                    z = false;
                    if (z) {
                        methodWriter.h = i11;
                        methodWriter.i = i25 - i11;
                        return i25;
                    }
                }
                z = true;
                if (z) {
                }
            }
        }
        if (i19 != 0) {
            int i27 = this.b[i19] & UByte.MAX_VALUE;
            int i28 = i19 + 1;
            while (i27 > 0) {
                visitMethod.visitParameter(readUTF8(i28, cArr), readUnsignedShort(i28 + 2));
                i27--;
                i28 += 4;
            }
        }
        if (i16 != 0) {
            AnnotationVisitor visitAnnotationDefault = visitMethod.visitAnnotationDefault();
            a(i16, cArr, (String) null, visitAnnotationDefault);
            if (visitAnnotationDefault != null) {
                visitAnnotationDefault.visitEnd();
            }
        }
        if (i18 != 0) {
            int i29 = i18 + 2;
            for (int readUnsignedShort2 = readUnsignedShort(i18); readUnsignedShort2 > 0; readUnsignedShort2--) {
                i29 = a(i29 + 2, cArr, true, visitMethod.visitAnnotation(readUTF8(i29, cArr), true));
            }
        }
        if (i17 != 0) {
            int readUnsignedShort3 = readUnsignedShort(i17);
            int i30 = i17 + 2;
            while (readUnsignedShort3 > 0) {
                readUnsignedShort3--;
                i30 = a(i30 + 2, cArr, true, visitMethod.visitAnnotation(readUTF8(i30, cArr), false));
            }
        }
        if (i15 != 0) {
            int i31 = i15 + 2;
            for (int readUnsignedShort4 = readUnsignedShort(i15); readUnsignedShort4 > 0; readUnsignedShort4--) {
                int a3 = a(context, i31);
                i31 = a(a3 + 2, cArr, true, visitMethod.visitTypeAnnotation(context.i, context.j, readUTF8(a3, cArr), true));
            }
        }
        if (i14 != 0) {
            int i32 = i14 + 2;
            for (int readUnsignedShort5 = readUnsignedShort(i14); readUnsignedShort5 > 0; readUnsignedShort5--) {
                int a4 = a(context, i32);
                i32 = a(a4 + 2, cArr, true, visitMethod.visitTypeAnnotation(context.i, context.j, readUTF8(a4, cArr), false));
            }
        }
        if (i13 != 0) {
            b(visitMethod, context, i13, true);
        }
        if (i21 != 0) {
            b(visitMethod, context, i21, false);
        }
        while (attribute != null) {
            Attribute attribute2 = attribute.a;
            attribute.a = null;
            visitMethod.visitAttribute(attribute);
            attribute = attribute2;
        }
        if (i22 != 0) {
            visitMethod.visitCode();
            a(visitMethod, context, i22);
        }
        visitMethod.visitEnd();
        return i25;
    }

    private void b(MethodVisitor methodVisitor, Context context, int i, boolean z) {
        int i2 = i + 1;
        int i3 = this.b[i] & UByte.MAX_VALUE;
        int length = Type.getArgumentTypes(context.g).length - i3;
        int i4 = 0;
        while (i4 < length) {
            AnnotationVisitor visitParameterAnnotation = methodVisitor.visitParameterAnnotation(i4, "Ljava/lang/Synthetic;", false);
            if (visitParameterAnnotation != null) {
                visitParameterAnnotation.visitEnd();
            }
            i4++;
        }
        char[] cArr = context.c;
        while (i4 < i3 + length) {
            i2 += 2;
            for (int readUnsignedShort = readUnsignedShort(i2); readUnsignedShort > 0; readUnsignedShort--) {
                i2 = a(i2 + 2, cArr, true, methodVisitor.visitParameterAnnotation(i4, readUTF8(i2, cArr), z));
            }
            i4++;
        }
    }

    /* access modifiers changed from: package-private */
    public void a(ClassWriter classWriter) {
        char[] cArr = new char[this.d];
        int length = this.a.length;
        Item[] itemArr = new Item[length];
        int i = 1;
        while (i < length) {
            int i2 = this.a[i];
            byte b2 = this.b[i2 - 1];
            Item item = new Item(i);
            if (b2 == 1) {
                String[] strArr = this.c;
                String str = strArr[i];
                if (str == null) {
                    int i3 = this.a[i];
                    str = a(i3 + 2, readUnsignedShort(i3), cArr);
                    strArr[i] = str;
                }
                item.a(b2, str, null, null);
            } else if (b2 == 15) {
                int i4 = this.a[readUnsignedShort(i2 + 1)];
                int i5 = this.a[readUnsignedShort(i4 + 2)];
                item.a(readByte(i2) + 20, readClass(i4, cArr), readUTF8(i5, cArr), readUTF8(i5 + 2, cArr));
            } else if (b2 == 18) {
                if (classWriter.A == null) {
                    a(classWriter, itemArr, cArr);
                }
                int i6 = this.a[readUnsignedShort(i2 + 2)];
                item.a(readUTF8(i6, cArr), readUTF8(i6 + 2, cArr), readUnsignedShort(i2));
            } else if (b2 == 3) {
                item.a(readInt(i2));
            } else if (b2 != 4) {
                if (b2 == 5) {
                    item.a(readLong(i2));
                } else if (b2 != 6) {
                    switch (b2) {
                        case 9:
                        case 10:
                        case 11:
                            int i7 = this.a[readUnsignedShort(i2 + 2)];
                            item.a(b2, readClass(i2, cArr), readUTF8(i7, cArr), readUTF8(i7 + 2, cArr));
                            continue;
                        case 12:
                            item.a(b2, readUTF8(i2, cArr), readUTF8(i2 + 2, cArr), null);
                            continue;
                        default:
                            item.a(b2, readUTF8(i2, cArr), null, null);
                            continue;
                    }
                } else {
                    item.a(Double.longBitsToDouble(readLong(i2)));
                }
                i++;
            } else {
                item.a(Float.intBitsToFloat(readInt(i2)));
            }
            int length2 = item.j % itemArr.length;
            item.k = itemArr[length2];
            itemArr[length2] = item;
            i++;
        }
        int i8 = this.a[1] - 1;
        classWriter.d.putByteArray(this.b, i8, this.header - i8);
        classWriter.e = itemArr;
        double d2 = (double) length;
        Double.isNaN(d2);
        classWriter.f = (int) (d2 * 0.75d);
        classWriter.c = length;
    }

    public void accept(ClassVisitor classVisitor, int i) {
        accept(classVisitor, new Attribute[0], i);
    }

    public void accept(ClassVisitor classVisitor, Attribute[] attributeArr, int i) {
        Context context;
        String[] strArr;
        char[] cArr;
        int i2;
        String str;
        String str2;
        String str3;
        String str4;
        Attribute attribute;
        int i3;
        int i4 = this.header;
        char[] cArr2 = new char[this.d];
        Context context2 = new Context();
        context2.a = attributeArr;
        context2.b = i;
        context2.c = cArr2;
        int readUnsignedShort = readUnsignedShort(i4);
        String readClass = readClass(i4 + 2, cArr2);
        String readClass2 = readClass(i4 + 4, cArr2);
        String[] strArr2 = new String[readUnsignedShort(i4 + 6)];
        int i5 = i4 + 8;
        for (int i6 = 0; i6 < strArr2.length; i6++) {
            strArr2[i6] = readClass(i5, cArr2);
            i5 += 2;
        }
        int a2 = a();
        int i7 = a2;
        int i8 = readUnsignedShort;
        int readUnsignedShort2 = readUnsignedShort(a2);
        String[] strArr3 = strArr2;
        String str5 = null;
        int i9 = 0;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        Attribute attribute2 = null;
        while (readUnsignedShort2 > 0) {
            String readUTF8 = readUTF8(i7 + 2, cArr2);
            if ("SourceFile".equals(readUTF8)) {
                str8 = readUTF8(i7 + 8, cArr2);
            } else if ("InnerClasses".equals(readUTF8)) {
                i13 = i7 + 8;
            } else if ("EnclosingMethod".equals(readUTF8)) {
                str5 = readClass(i7 + 8, cArr2);
                int readUnsignedShort3 = readUnsignedShort(i7 + 10);
                if (readUnsignedShort3 != 0) {
                    str10 = readUTF8(this.a[readUnsignedShort3], cArr2);
                    str6 = readUTF8(this.a[readUnsignedShort3] + 2, cArr2);
                }
            } else if ("Signature".equals(readUTF8)) {
                str9 = readUTF8(i7 + 8, cArr2);
            } else if ("RuntimeVisibleAnnotations".equals(readUTF8)) {
                i9 = i7 + 8;
            } else if ("RuntimeVisibleTypeAnnotations".equals(readUTF8)) {
                i11 = i7 + 8;
            } else {
                if ("Deprecated".equals(readUTF8)) {
                    i3 = 131072;
                } else if ("Synthetic".equals(readUTF8)) {
                    i3 = 266240;
                } else if ("SourceDebugExtension".equals(readUTF8)) {
                    int readInt = readInt(i7 + 4);
                    str7 = a(i7 + 8, readInt, new char[readInt]);
                } else if ("RuntimeInvisibleAnnotations".equals(readUTF8)) {
                    i10 = i7 + 8;
                } else if ("RuntimeInvisibleTypeAnnotations".equals(readUTF8)) {
                    i12 = i7 + 8;
                } else {
                    if ("BootstrapMethods".equals(readUTF8)) {
                        int[] iArr = new int[readUnsignedShort(i7 + 8)];
                        int i14 = i7 + 10;
                        for (int i15 = 0; i15 < iArr.length; i15++) {
                            iArr[i15] = i14;
                            i14 += (readUnsignedShort(i14 + 2) + 2) << 1;
                        }
                        context2.d = iArr;
                        str2 = str5;
                        i2 = i9;
                        cArr = cArr2;
                        context = context2;
                        attribute = attribute2;
                        strArr = strArr3;
                        str = str6;
                        str3 = str7;
                        str4 = str8;
                    } else {
                        str2 = str5;
                        context = context2;
                        i2 = i9;
                        cArr = cArr2;
                        str4 = str8;
                        strArr = strArr3;
                        str = str6;
                        str3 = str7;
                        Attribute a3 = a(attributeArr, readUTF8, i7 + 8, readInt(i7 + 4), cArr2, -1, null);
                        if (a3 != null) {
                            a3.a = attribute2;
                            attribute2 = a3;
                            str8 = str4;
                            str7 = str3;
                            str5 = str2;
                            str6 = str;
                            i9 = i2;
                            i7 += readInt(i7 + 4) + 6;
                            readUnsignedShort2--;
                            cArr2 = cArr;
                            strArr3 = strArr;
                            context2 = context;
                        } else {
                            attribute = attribute2;
                        }
                    }
                    attribute2 = attribute;
                    str8 = str4;
                    str7 = str3;
                    str5 = str2;
                    str6 = str;
                    i9 = i2;
                    i7 += readInt(i7 + 4) + 6;
                    readUnsignedShort2--;
                    cArr2 = cArr;
                    strArr3 = strArr;
                    context2 = context;
                }
                i8 |= i3;
            }
            cArr = cArr2;
            context = context2;
            strArr = strArr3;
            i7 += readInt(i7 + 4) + 6;
            readUnsignedShort2--;
            cArr2 = cArr;
            strArr3 = strArr;
            context2 = context;
        }
        Attribute attribute3 = attribute2;
        classVisitor.visit(readInt(this.a[1] - 7), i8, readClass, str9, readClass2, strArr3);
        if ((i & 2) == 0 && !(str8 == null && str7 == null)) {
            classVisitor.visitSource(str8, str7);
        }
        if (str5 != null) {
            classVisitor.visitOuterClass(str5, str10, str6);
        }
        if (i9 != 0) {
            int i16 = i9 + 2;
            for (int readUnsignedShort4 = readUnsignedShort(i9); readUnsignedShort4 > 0; readUnsignedShort4--) {
                i16 = a(i16 + 2, cArr2, true, classVisitor.visitAnnotation(readUTF8(i16, cArr2), true));
            }
        }
        if (i10 != 0) {
            int i17 = i10 + 2;
            for (int readUnsignedShort5 = readUnsignedShort(i10); readUnsignedShort5 > 0; readUnsignedShort5--) {
                i17 = a(i17 + 2, cArr2, true, classVisitor.visitAnnotation(readUTF8(i17, cArr2), false));
            }
        }
        if (i11 != 0) {
            int i18 = i11 + 2;
            for (int readUnsignedShort6 = readUnsignedShort(i11); readUnsignedShort6 > 0; readUnsignedShort6--) {
                int a4 = a(context2, i18);
                i18 = a(a4 + 2, cArr2, true, classVisitor.visitTypeAnnotation(context2.i, context2.j, readUTF8(a4, cArr2), true));
            }
        }
        if (i12 != 0) {
            int i19 = i12 + 2;
            for (int readUnsignedShort7 = readUnsignedShort(i12); readUnsignedShort7 > 0; readUnsignedShort7--) {
                int a5 = a(context2, i19);
                i19 = a(a5 + 2, cArr2, true, classVisitor.visitTypeAnnotation(context2.i, context2.j, readUTF8(a5, cArr2), false));
            }
        }
        while (attribute3 != null) {
            Attribute attribute4 = attribute3.a;
            attribute3.a = null;
            classVisitor.visitAttribute(attribute3);
            attribute3 = attribute4;
        }
        if (i13 != 0) {
            int i20 = i13 + 2;
            for (int readUnsignedShort8 = readUnsignedShort(i13); readUnsignedShort8 > 0; readUnsignedShort8--) {
                classVisitor.visitInnerClass(readClass(i20, cArr2), readClass(i20 + 2, cArr2), readUTF8(i20 + 4, cArr2), readUnsignedShort(i20 + 6));
                i20 += 8;
            }
        }
        int length = this.header + 10 + (strArr3.length * 2);
        for (int readUnsignedShort9 = readUnsignedShort(length - 2); readUnsignedShort9 > 0; readUnsignedShort9--) {
            length = a(classVisitor, context2, length);
        }
        int i21 = length + 2;
        for (int readUnsignedShort10 = readUnsignedShort(i21 - 2); readUnsignedShort10 > 0; readUnsignedShort10--) {
            i21 = b(classVisitor, context2, i21);
        }
        classVisitor.visitEnd();
    }

    public int getAccess() {
        return readUnsignedShort(this.header);
    }

    public String getClassName() {
        return readClass(this.header + 2, new char[this.d]);
    }

    public String[] getInterfaces() {
        int i = this.header + 6;
        int readUnsignedShort = readUnsignedShort(i);
        String[] strArr = new String[readUnsignedShort];
        if (readUnsignedShort > 0) {
            char[] cArr = new char[this.d];
            for (int i2 = 0; i2 < readUnsignedShort; i2++) {
                i += 2;
                strArr[i2] = readClass(i, cArr);
            }
        }
        return strArr;
    }

    public int getItem(int i) {
        return this.a[i];
    }

    public int getItemCount() {
        return this.a.length;
    }

    public int getMaxStringLength() {
        return this.d;
    }

    public String getSuperName() {
        return readClass(this.header + 4, new char[this.d]);
    }

    public int readByte(int i) {
        return this.b[i] & UByte.MAX_VALUE;
    }

    public String readClass(int i, char[] cArr) {
        return readUTF8(this.a[readUnsignedShort(i)], cArr);
    }

    public Object readConst(int i, char[] cArr) {
        int i2 = this.a[i];
        byte b2 = this.b[i2 - 1];
        if (b2 == 16) {
            return Type.getMethodType(readUTF8(i2, cArr));
        }
        switch (b2) {
            case 3:
                return new Integer(readInt(i2));
            case 4:
                return new Float(Float.intBitsToFloat(readInt(i2)));
            case 5:
                return new Long(readLong(i2));
            case 6:
                return new Double(Double.longBitsToDouble(readLong(i2)));
            case 7:
                return Type.getObjectType(readUTF8(i2, cArr));
            case 8:
                return readUTF8(i2, cArr);
            default:
                int readByte = readByte(i2);
                int[] iArr = this.a;
                int i3 = iArr[readUnsignedShort(i2 + 1)];
                String readClass = readClass(i3, cArr);
                int i4 = iArr[readUnsignedShort(i3 + 2)];
                return new Handle(readByte, readClass, readUTF8(i4, cArr), readUTF8(i4 + 2, cArr));
        }
    }

    public int readInt(int i) {
        byte[] bArr = this.b;
        return (bArr[i + 3] & UByte.MAX_VALUE) | ((bArr[i] & UByte.MAX_VALUE) << 24) | ((bArr[i + 1] & UByte.MAX_VALUE) << 16) | ((bArr[i + 2] & UByte.MAX_VALUE) << 8);
    }

    /* access modifiers changed from: protected */
    public Label readLabel(int i, Label[] labelArr) {
        if (labelArr[i] == null) {
            labelArr[i] = new Label();
        }
        return labelArr[i];
    }

    public long readLong(int i) {
        return (((long) readInt(i)) << 32) | (((long) readInt(i + 4)) & 4294967295L);
    }

    public short readShort(int i) {
        byte[] bArr = this.b;
        return (short) ((bArr[i + 1] & UByte.MAX_VALUE) | ((bArr[i] & UByte.MAX_VALUE) << 8));
    }

    public String readUTF8(int i, char[] cArr) {
        int readUnsignedShort = readUnsignedShort(i);
        if (i == 0 || readUnsignedShort == 0) {
            return null;
        }
        String[] strArr = this.c;
        String str = strArr[readUnsignedShort];
        if (str != null) {
            return str;
        }
        int i2 = this.a[readUnsignedShort];
        String a2 = a(i2 + 2, readUnsignedShort(i2), cArr);
        strArr[readUnsignedShort] = a2;
        return a2;
    }

    public int readUnsignedShort(int i) {
        byte[] bArr = this.b;
        return (bArr[i + 1] & UByte.MAX_VALUE) | ((bArr[i] & UByte.MAX_VALUE) << 8);
    }
}

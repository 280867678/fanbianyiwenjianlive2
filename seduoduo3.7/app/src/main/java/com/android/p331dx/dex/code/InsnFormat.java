package com.android.p331dx.dex.code;

import com.android.p331dx.rop.code.RegisterSpec;
import com.android.p331dx.rop.code.RegisterSpecList;
import com.android.p331dx.rop.cst.CstKnownNull;
import com.android.p331dx.rop.cst.CstLiteral64;
import com.android.p331dx.rop.cst.CstLiteralBits;
import com.android.p331dx.util.AnnotatedOutput;
import com.android.p331dx.util.Hex;
import java.util.BitSet;

/* renamed from: com.android.dx.dex.code.InsnFormat */
/* loaded from: classes.dex */
public abstract class InsnFormat {
    /* renamed from: a */
    public static String m34498a(CstLiteralBits cstLiteralBits) {
        StringBuilder sb = new StringBuilder(100);
        sb.append('#');
        if (cstLiteralBits instanceof CstKnownNull) {
            sb.append("null");
        } else {
            sb.append(cstLiteralBits.mo33763h());
            sb.append(' ');
            sb.append(cstLiteralBits.mo33264c());
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static boolean m34504a(int i) {
        return ((byte) i) == i;
    }

    /* renamed from: b */
    public static boolean m34489b(int i) {
        return i >= -8 && i <= 7;
    }

    /* renamed from: c */
    public static boolean m34484c(int i) {
        return ((short) i) == i;
    }

    /* renamed from: d */
    public static boolean m34482d(int i) {
        return i == (i & 255);
    }

    /* renamed from: e */
    public static boolean m34481e(int i) {
        return i == (i & 15);
    }

    /* renamed from: f */
    public static boolean m34480f(int i) {
        return i == (65535 & i);
    }

    /* renamed from: a */
    public abstract int mo34355a();

    /* renamed from: a */
    public abstract String mo34354a(DalvInsn dalvInsn, boolean z);

    /* renamed from: a */
    public abstract void mo34353a(AnnotatedOutput annotatedOutput, DalvInsn dalvInsn);

    /* renamed from: a */
    public boolean mo34361a(TargetInsn targetInsn) {
        return false;
    }

    /* renamed from: b */
    public final String m34486b(DalvInsn dalvInsn, boolean z) {
        String c = dalvInsn.m34529h().m34514c();
        String d = mo34352d(dalvInsn);
        String a = mo34354a(dalvInsn, z);
        StringBuilder sb = new StringBuilder(100);
        sb.append(c);
        if (d.length() != 0) {
            sb.append(' ');
            sb.append(d);
        }
        if (a.length() != 0) {
            sb.append(" // ");
            sb.append(a);
        }
        return sb.toString();
    }

    /* renamed from: c */
    public BitSet mo34356c(DalvInsn dalvInsn) {
        return new BitSet();
    }

    /* renamed from: d */
    public abstract String mo34352d(DalvInsn dalvInsn);

    /* renamed from: e */
    public abstract boolean mo34351e(DalvInsn dalvInsn);

    /* renamed from: c */
    public static String m34483c(RegisterSpecList registerSpecList) {
        int size = registerSpecList.size();
        StringBuilder sb = new StringBuilder(30);
        sb.append("{");
        if (size != 0) {
            if (size != 1) {
                RegisterSpec registerSpec = registerSpecList.get(size - 1);
                if (registerSpec.m33980a() == 2) {
                    registerSpec = registerSpec.m33970b(1);
                }
                sb.append(registerSpecList.get(0).m33955r());
                sb.append("..");
                sb.append(registerSpec.m33955r());
            } else {
                sb.append(registerSpecList.get(0).m33955r());
            }
        }
        sb.append("}");
        return sb.toString();
    }

    /* renamed from: a */
    public static String m34497a(CstLiteralBits cstLiteralBits, int i) {
        long j;
        StringBuilder sb = new StringBuilder(20);
        sb.append("#");
        if (cstLiteralBits instanceof CstLiteral64) {
            j = ((CstLiteral64) cstLiteralBits).mo33799q();
        } else {
            j = cstLiteralBits.mo33800p();
        }
        if (i == 4) {
            sb.append(Hex.m33304i((int) j));
        } else if (i == 8) {
            sb.append(Hex.m33309d((int) j));
        } else if (i == 16) {
            sb.append(Hex.m33308e((int) j));
        } else if (i == 32) {
            sb.append(Hex.m33305h((int) j));
        } else if (i == 64) {
            sb.append(Hex.m33311b(j));
        } else {
            throw new RuntimeException("shouldn't happen");
        }
        return sb.toString();
    }

    /* renamed from: b */
    public static String m34485b(RegisterSpecList registerSpecList) {
        int size = registerSpecList.size();
        StringBuilder sb = new StringBuilder((size * 5) + 2);
        sb.append('{');
        for (int i = 0; i < size; i++) {
            if (i != 0) {
                sb.append(", ");
            }
            sb.append(registerSpecList.get(i).m33955r());
        }
        sb.append('}');
        return sb.toString();
    }

    /* renamed from: b */
    public static String m34487b(DalvInsn dalvInsn) {
        int o = ((TargetInsn) dalvInsn).m34368o();
        return o == ((char) o) ? Hex.m33308e(o) : Hex.m33305h(o);
    }

    /* renamed from: a */
    public static String m34501a(DalvInsn dalvInsn) {
        int p = ((TargetInsn) dalvInsn).m34367p();
        return p == ((short) p) ? Hex.m33312b(p) : Hex.m33310c(p);
    }

    /* renamed from: b */
    public static int m34488b(int i, int i2) {
        if ((i & 15) != i) {
            throw new IllegalArgumentException("low out of range 0..15");
        } else if ((i2 & 15) == i2) {
            return i | (i2 << 4);
        } else {
            throw new IllegalArgumentException("high out of range 0..15");
        }
    }

    /* renamed from: a */
    public static boolean m34499a(RegisterSpecList registerSpecList) {
        int size = registerSpecList.size();
        if (size < 2) {
            return true;
        }
        int j = registerSpecList.get(0).m33959j();
        for (int i = 0; i < size; i++) {
            RegisterSpec registerSpec = registerSpecList.get(i);
            if (registerSpec.m33959j() != j) {
                return false;
            }
            j += registerSpec.m33980a();
        }
        return true;
    }

    /* renamed from: a */
    public static short m34500a(DalvInsn dalvInsn, int i) {
        if ((i & 255) == i) {
            int e = dalvInsn.m34529h().m34512e();
            if ((e & 255) == e) {
                return (short) (e | (i << 8));
            }
            throw new IllegalArgumentException("opcode out of range 0..255");
        }
        throw new IllegalArgumentException("arg out of range 0..255");
    }

    /* renamed from: a */
    public static short m34503a(int i, int i2) {
        if ((i & 255) != i) {
            throw new IllegalArgumentException("low out of range 0..255");
        } else if ((i2 & 255) == i2) {
            return (short) (i | (i2 << 8));
        } else {
            throw new IllegalArgumentException("high out of range 0..255");
        }
    }

    /* renamed from: a */
    public static short m34502a(int i, int i2, int i3, int i4) {
        if ((i & 15) != i) {
            throw new IllegalArgumentException("n0 out of range 0..15");
        } else if ((i2 & 15) != i2) {
            throw new IllegalArgumentException("n1 out of range 0..15");
        } else if ((i3 & 15) != i3) {
            throw new IllegalArgumentException("n2 out of range 0..15");
        } else if ((i4 & 15) == i4) {
            return (short) (i | (i2 << 4) | (i3 << 8) | (i4 << 12));
        } else {
            throw new IllegalArgumentException("n3 out of range 0..15");
        }
    }

    /* renamed from: a */
    public static void m34496a(AnnotatedOutput annotatedOutput, short s) {
        annotatedOutput.writeShort(s);
    }

    /* renamed from: a */
    public static void m34493a(AnnotatedOutput annotatedOutput, short s, short s2) {
        annotatedOutput.writeShort(s);
        annotatedOutput.writeShort(s2);
    }

    /* renamed from: a */
    public static void m34492a(AnnotatedOutput annotatedOutput, short s, short s2, short s3) {
        annotatedOutput.writeShort(s);
        annotatedOutput.writeShort(s2);
        annotatedOutput.writeShort(s3);
    }

    /* renamed from: a */
    public static void m34491a(AnnotatedOutput annotatedOutput, short s, short s2, short s3, short s4) {
        annotatedOutput.writeShort(s);
        annotatedOutput.writeShort(s2);
        annotatedOutput.writeShort(s3);
        annotatedOutput.writeShort(s4);
    }

    /* renamed from: a */
    public static void m34490a(AnnotatedOutput annotatedOutput, short s, short s2, short s3, short s4, short s5) {
        annotatedOutput.writeShort(s);
        annotatedOutput.writeShort(s2);
        annotatedOutput.writeShort(s3);
        annotatedOutput.writeShort(s4);
        annotatedOutput.writeShort(s5);
    }

    /* renamed from: a */
    public static void m34495a(AnnotatedOutput annotatedOutput, short s, int i) {
        m34492a(annotatedOutput, s, (short) i, (short) (i >> 16));
    }

    /* renamed from: a */
    public static void m34494a(AnnotatedOutput annotatedOutput, short s, long j) {
        m34490a(annotatedOutput, s, (short) j, (short) (j >> 16), (short) (j >> 32), (short) (j >> 48));
    }
}

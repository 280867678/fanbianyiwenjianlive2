package org.aspectj.p543b.p544a;

/* renamed from: org.aspectj.b.a.e */
/* loaded from: classes.dex */
public final class C20283e {
    /* renamed from: a */
    public static Object m7205a() {
        return null;
    }

    /* renamed from: i */
    public static Object m7188i(Object obj) {
        if (obj == null) {
        }
        return obj;
    }

    private C20283e() {
    }

    /* renamed from: a */
    public static Object m7200a(int i) {
        return new Integer(i);
    }

    /* renamed from: a */
    public static Object m7197a(short s) {
        return new Short(s);
    }

    /* renamed from: a */
    public static Object m7204a(byte b) {
        return new Byte(b);
    }

    /* renamed from: a */
    public static Object m7203a(char c) {
        return new Character(c);
    }

    /* renamed from: a */
    public static Object m7199a(long j) {
        return new Long(j);
    }

    /* renamed from: a */
    public static Object m7201a(float f) {
        return new Float(f);
    }

    /* renamed from: a */
    public static Object m7202a(double d) {
        return new Double(d);
    }

    /* renamed from: a */
    public static Object m7196a(boolean z) {
        return new Boolean(z);
    }

    /* renamed from: a */
    public static int m7198a(Object obj) {
        if (obj == null) {
            return 0;
        }
        if (obj instanceof Number) {
            return ((Number) obj).intValue();
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(obj.getClass().getName());
        stringBuffer.append(" can not be converted to int");
        throw new ClassCastException(stringBuffer.toString());
    }

    /* renamed from: b */
    public static long m7195b(Object obj) {
        if (obj == null) {
            return 0L;
        }
        if (obj instanceof Number) {
            return ((Number) obj).longValue();
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(obj.getClass().getName());
        stringBuffer.append(" can not be converted to long");
        throw new ClassCastException(stringBuffer.toString());
    }

    /* renamed from: c */
    public static float m7194c(Object obj) {
        if (obj == null) {
            return 0.0f;
        }
        if (obj instanceof Number) {
            return ((Number) obj).floatValue();
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(obj.getClass().getName());
        stringBuffer.append(" can not be converted to float");
        throw new ClassCastException(stringBuffer.toString());
    }

    /* renamed from: d */
    public static double m7193d(Object obj) {
        if (obj == null) {
            return 0.0d;
        }
        if (obj instanceof Number) {
            return ((Number) obj).doubleValue();
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(obj.getClass().getName());
        stringBuffer.append(" can not be converted to double");
        throw new ClassCastException(stringBuffer.toString());
    }

    /* renamed from: e */
    public static byte m7192e(Object obj) {
        if (obj == null) {
            return (byte) 0;
        }
        if (obj instanceof Number) {
            return ((Number) obj).byteValue();
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(obj.getClass().getName());
        stringBuffer.append(" can not be converted to byte");
        throw new ClassCastException(stringBuffer.toString());
    }

    /* renamed from: f */
    public static short m7191f(Object obj) {
        if (obj == null) {
            return (short) 0;
        }
        if (obj instanceof Number) {
            return ((Number) obj).shortValue();
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(obj.getClass().getName());
        stringBuffer.append(" can not be converted to short");
        throw new ClassCastException(stringBuffer.toString());
    }

    /* renamed from: g */
    public static char m7190g(Object obj) {
        if (obj == null) {
            return (char) 0;
        }
        if (obj instanceof Character) {
            return ((Character) obj).charValue();
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(obj.getClass().getName());
        stringBuffer.append(" can not be converted to char");
        throw new ClassCastException(stringBuffer.toString());
    }

    /* renamed from: h */
    public static boolean m7189h(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(obj.getClass().getName());
        stringBuffer.append(" can not be converted to boolean");
        throw new ClassCastException(stringBuffer.toString());
    }
}

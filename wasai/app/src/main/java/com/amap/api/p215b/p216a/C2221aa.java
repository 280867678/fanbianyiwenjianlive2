package com.amap.api.p215b.p216a;

/* compiled from: HashCodeBuilder.java */
/* renamed from: com.amap.api.b.a.aa */
/* loaded from: classes.dex */
public class C2221aa {

    /* renamed from: a */
    private final int f10952a = 37;

    /* renamed from: b */
    private int f10953b;

    public C2221aa() {
        this.f10953b = 0;
        this.f10953b = 17;
    }

    /* renamed from: a */
    public C2221aa m13697a(boolean z) {
        this.f10953b = (this.f10953b * this.f10952a) + (!z ? 1 : 0);
        return this;
    }

    /* renamed from: a */
    public C2221aa m13688a(boolean[] zArr) {
        if (zArr == null) {
            this.f10953b *= this.f10952a;
        } else {
            for (boolean z : zArr) {
                m13697a(z);
            }
        }
        return this;
    }

    /* renamed from: a */
    public C2221aa m13705a(byte b) {
        this.f10953b = (this.f10953b * this.f10952a) + b;
        return this;
    }

    /* renamed from: a */
    public C2221aa m13696a(byte[] bArr) {
        if (bArr == null) {
            this.f10953b *= this.f10952a;
        } else {
            for (byte b : bArr) {
                m13705a(b);
            }
        }
        return this;
    }

    /* renamed from: a */
    public C2221aa m13704a(char c) {
        this.f10953b = (this.f10953b * this.f10952a) + c;
        return this;
    }

    /* renamed from: a */
    public C2221aa m13695a(char[] cArr) {
        if (cArr == null) {
            this.f10953b *= this.f10952a;
        } else {
            for (char c : cArr) {
                m13704a(c);
            }
        }
        return this;
    }

    /* renamed from: a */
    public C2221aa m13703a(double d) {
        return m13700a(Double.doubleToLongBits(d));
    }

    /* renamed from: a */
    public C2221aa m13694a(double[] dArr) {
        if (dArr == null) {
            this.f10953b *= this.f10952a;
        } else {
            for (double d : dArr) {
                m13703a(d);
            }
        }
        return this;
    }

    /* renamed from: a */
    public C2221aa m13702a(float f) {
        this.f10953b = (this.f10953b * this.f10952a) + Float.floatToIntBits(f);
        return this;
    }

    /* renamed from: a */
    public C2221aa m13693a(float[] fArr) {
        if (fArr == null) {
            this.f10953b *= this.f10952a;
        } else {
            for (float f : fArr) {
                m13702a(f);
            }
        }
        return this;
    }

    /* renamed from: a */
    public C2221aa m13701a(int i) {
        this.f10953b = (this.f10953b * this.f10952a) + i;
        return this;
    }

    /* renamed from: a */
    public C2221aa m13692a(int[] iArr) {
        if (iArr == null) {
            this.f10953b *= this.f10952a;
        } else {
            for (int i : iArr) {
                m13701a(i);
            }
        }
        return this;
    }

    /* renamed from: a */
    public C2221aa m13700a(long j) {
        this.f10953b = (this.f10953b * this.f10952a) + ((int) (j ^ (j >> 32)));
        return this;
    }

    /* renamed from: a */
    public C2221aa m13691a(long[] jArr) {
        if (jArr == null) {
            this.f10953b *= this.f10952a;
        } else {
            for (long j : jArr) {
                m13700a(j);
            }
        }
        return this;
    }

    /* renamed from: a */
    public C2221aa m13699a(Object obj) {
        if (obj == null) {
            this.f10953b *= this.f10952a;
        } else if (!obj.getClass().isArray()) {
            this.f10953b = (this.f10953b * this.f10952a) + obj.hashCode();
        } else if (obj instanceof long[]) {
            m13691a((long[]) obj);
        } else if (obj instanceof int[]) {
            m13692a((int[]) obj);
        } else if (obj instanceof short[]) {
            m13689a((short[]) obj);
        } else if (obj instanceof char[]) {
            m13695a((char[]) obj);
        } else if (obj instanceof byte[]) {
            m13696a((byte[]) obj);
        } else if (obj instanceof double[]) {
            m13694a((double[]) obj);
        } else if (obj instanceof float[]) {
            m13693a((float[]) obj);
        } else if (obj instanceof boolean[]) {
            m13688a((boolean[]) obj);
        } else {
            m13690a((Object[]) obj);
        }
        return this;
    }

    /* renamed from: a */
    public C2221aa m13690a(Object[] objArr) {
        if (objArr == null) {
            this.f10953b *= this.f10952a;
        } else {
            for (Object obj : objArr) {
                m13699a(obj);
            }
        }
        return this;
    }

    /* renamed from: a */
    public C2221aa m13698a(short s) {
        this.f10953b = (this.f10953b * this.f10952a) + s;
        return this;
    }

    /* renamed from: a */
    public C2221aa m13689a(short[] sArr) {
        if (sArr == null) {
            this.f10953b *= this.f10952a;
        } else {
            for (short s : sArr) {
                m13698a(s);
            }
        }
        return this;
    }

    /* renamed from: a */
    public int m13706a() {
        return this.f10953b;
    }

    public int hashCode() {
        return m13706a();
    }
}

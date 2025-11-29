package com.amap.api.p213a.p214a;

/* renamed from: com.amap.api.a.a.gv */
/* loaded from: classes.dex */
public class HashCodeBuilder {

    /* renamed from: a */
    private final int f9984a = 37;

    /* renamed from: b */
    private int f9985b;

    public HashCodeBuilder() {
        this.f9985b = 0;
        this.f9985b = 17;
    }

    /* renamed from: a */
    public HashCodeBuilder m14841a(boolean z) {
        this.f9985b = (this.f9985b * this.f9984a) + (!z ? 1 : 0);
        return this;
    }

    /* renamed from: a */
    public HashCodeBuilder m14832a(boolean[] zArr) {
        if (zArr == null) {
            this.f9985b *= this.f9984a;
        } else {
            for (boolean z : zArr) {
                m14841a(z);
            }
        }
        return this;
    }

    /* renamed from: a */
    public HashCodeBuilder m14849a(byte b) {
        this.f9985b = (this.f9985b * this.f9984a) + b;
        return this;
    }

    /* renamed from: a */
    public HashCodeBuilder m14840a(byte[] bArr) {
        if (bArr == null) {
            this.f9985b *= this.f9984a;
        } else {
            for (byte b : bArr) {
                m14849a(b);
            }
        }
        return this;
    }

    /* renamed from: a */
    public HashCodeBuilder m14848a(char c) {
        this.f9985b = (this.f9985b * this.f9984a) + c;
        return this;
    }

    /* renamed from: a */
    public HashCodeBuilder m14839a(char[] cArr) {
        if (cArr == null) {
            this.f9985b *= this.f9984a;
        } else {
            for (char c : cArr) {
                m14848a(c);
            }
        }
        return this;
    }

    /* renamed from: a */
    public HashCodeBuilder m14847a(double d) {
        return m14844a(Double.doubleToLongBits(d));
    }

    /* renamed from: a */
    public HashCodeBuilder m14838a(double[] dArr) {
        if (dArr == null) {
            this.f9985b *= this.f9984a;
        } else {
            for (double d : dArr) {
                m14847a(d);
            }
        }
        return this;
    }

    /* renamed from: a */
    public HashCodeBuilder m14846a(float f) {
        this.f9985b = (this.f9985b * this.f9984a) + Float.floatToIntBits(f);
        return this;
    }

    /* renamed from: a */
    public HashCodeBuilder m14837a(float[] fArr) {
        if (fArr == null) {
            this.f9985b *= this.f9984a;
        } else {
            for (float f : fArr) {
                m14846a(f);
            }
        }
        return this;
    }

    /* renamed from: a */
    public HashCodeBuilder m14845a(int i) {
        this.f9985b = (this.f9985b * this.f9984a) + i;
        return this;
    }

    /* renamed from: a */
    public HashCodeBuilder m14836a(int[] iArr) {
        if (iArr == null) {
            this.f9985b *= this.f9984a;
        } else {
            for (int i : iArr) {
                m14845a(i);
            }
        }
        return this;
    }

    /* renamed from: a */
    public HashCodeBuilder m14844a(long j) {
        this.f9985b = (this.f9985b * this.f9984a) + ((int) (j ^ (j >> 32)));
        return this;
    }

    /* renamed from: a */
    public HashCodeBuilder m14835a(long[] jArr) {
        if (jArr == null) {
            this.f9985b *= this.f9984a;
        } else {
            for (long j : jArr) {
                m14844a(j);
            }
        }
        return this;
    }

    /* renamed from: a */
    public HashCodeBuilder m14843a(Object obj) {
        if (obj == null) {
            this.f9985b *= this.f9984a;
        } else if (!obj.getClass().isArray()) {
            this.f9985b = (this.f9985b * this.f9984a) + obj.hashCode();
        } else if (obj instanceof long[]) {
            m14835a((long[]) obj);
        } else if (obj instanceof int[]) {
            m14836a((int[]) obj);
        } else if (obj instanceof short[]) {
            m14833a((short[]) obj);
        } else if (obj instanceof char[]) {
            m14839a((char[]) obj);
        } else if (obj instanceof byte[]) {
            m14840a((byte[]) obj);
        } else if (obj instanceof double[]) {
            m14838a((double[]) obj);
        } else if (obj instanceof float[]) {
            m14837a((float[]) obj);
        } else if (obj instanceof boolean[]) {
            m14832a((boolean[]) obj);
        } else {
            m14834a((Object[]) obj);
        }
        return this;
    }

    /* renamed from: a */
    public HashCodeBuilder m14834a(Object[] objArr) {
        if (objArr == null) {
            this.f9985b *= this.f9984a;
        } else {
            for (Object obj : objArr) {
                m14843a(obj);
            }
        }
        return this;
    }

    /* renamed from: a */
    public HashCodeBuilder m14842a(short s) {
        this.f9985b = (this.f9985b * this.f9984a) + s;
        return this;
    }

    /* renamed from: a */
    public HashCodeBuilder m14833a(short[] sArr) {
        if (sArr == null) {
            this.f9985b *= this.f9984a;
        } else {
            for (short s : sArr) {
                m14842a(s);
            }
        }
        return this;
    }

    /* renamed from: a */
    public int m14850a() {
        return this.f9985b;
    }

    public int hashCode() {
        return m14850a();
    }
}

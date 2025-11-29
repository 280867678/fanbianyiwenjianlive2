package com.p232b;

/* compiled from: HashCodeBuilder.java */
/* renamed from: com.b.g */
/* loaded from: classes.dex */
public final class C2659g {

    /* renamed from: a */
    private final int f13267a = 37;

    /* renamed from: b */
    private int f13268b;

    public C2659g() {
        this.f13268b = 0;
        this.f13268b = 17;
    }

    /* renamed from: a */
    private C2659g m11696a(long j) {
        this.f13268b = (this.f13268b * this.f13267a) + ((int) (j ^ (j >> 32)));
        return this;
    }

    /* renamed from: a */
    public final int m11697a() {
        return this.f13268b;
    }

    /* renamed from: a */
    public final C2659g m11695a(Object obj) {
        if (obj != null) {
            if (obj.getClass().isArray()) {
                int i = 0;
                if (obj instanceof long[]) {
                    long[] jArr = (long[]) obj;
                    if (jArr != null) {
                        while (i < jArr.length) {
                            m11696a(jArr[i]);
                            i++;
                        }
                    }
                } else if (obj instanceof int[]) {
                    int[] iArr = (int[]) obj;
                    if (iArr != null) {
                        while (i < iArr.length) {
                            this.f13268b = (this.f13268b * this.f13267a) + iArr[i];
                            i++;
                        }
                    }
                } else if (obj instanceof short[]) {
                    short[] sArr = (short[]) obj;
                    if (sArr != null) {
                        while (i < sArr.length) {
                            this.f13268b = (this.f13268b * this.f13267a) + sArr[i];
                            i++;
                        }
                    }
                } else if (obj instanceof char[]) {
                    char[] cArr = (char[]) obj;
                    if (cArr != null) {
                        while (i < cArr.length) {
                            this.f13268b = (this.f13268b * this.f13267a) + cArr[i];
                            i++;
                        }
                    }
                } else if (obj instanceof byte[]) {
                    byte[] bArr = (byte[]) obj;
                    if (bArr != null) {
                        while (i < bArr.length) {
                            this.f13268b = (this.f13268b * this.f13267a) + bArr[i];
                            i++;
                        }
                    }
                } else if (obj instanceof double[]) {
                    double[] dArr = (double[]) obj;
                    if (dArr != null) {
                        while (i < dArr.length) {
                            m11696a(Double.doubleToLongBits(dArr[i]));
                            i++;
                        }
                    }
                } else if (obj instanceof float[]) {
                    float[] fArr = (float[]) obj;
                    if (fArr != null) {
                        while (i < fArr.length) {
                            this.f13268b = (this.f13268b * this.f13267a) + Float.floatToIntBits(fArr[i]);
                            i++;
                        }
                    }
                } else if (obj instanceof boolean[]) {
                    boolean[] zArr = (boolean[]) obj;
                    if (zArr != null) {
                        while (i < zArr.length) {
                            this.f13268b = (this.f13268b * this.f13267a) + (!zArr[i] ? 1 : 0);
                            i++;
                        }
                    }
                } else {
                    m11694a((Object[]) obj);
                }
            } else {
                this.f13268b = (this.f13268b * this.f13267a) + obj.hashCode();
            }
            return this;
        }
        this.f13268b *= this.f13267a;
        return this;
    }

    /* renamed from: a */
    public final C2659g m11694a(Object[] objArr) {
        if (objArr == null) {
            this.f13268b *= this.f13267a;
        } else {
            for (Object obj : objArr) {
                m11695a(obj);
            }
        }
        return this;
    }

    public final int hashCode() {
        return this.f13268b;
    }
}

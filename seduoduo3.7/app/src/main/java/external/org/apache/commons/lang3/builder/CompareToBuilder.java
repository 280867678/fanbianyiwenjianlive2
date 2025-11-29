package external.org.apache.commons.lang3.builder;

import java.util.Comparator;

/* loaded from: classes2.dex */
public class CompareToBuilder implements Builder<Integer> {

    /* renamed from: a */
    public int f35294a = 0;

    /* renamed from: a */
    public CompareToBuilder m6031a(Object obj, Object obj2) {
        return m6030a(obj, obj2, (Comparator<?>) null);
    }

    /* renamed from: a */
    public CompareToBuilder m6030a(Object obj, Object obj2, Comparator<?> comparator) {
        if (this.f35294a != 0 || obj == obj2) {
            return this;
        }
        if (obj == null) {
            this.f35294a = -1;
            return this;
        } else if (obj2 == null) {
            this.f35294a = 1;
            return this;
        } else {
            if (obj.getClass().isArray()) {
                if (obj instanceof long[]) {
                    m6022a((long[]) obj, (long[]) obj2);
                } else if (obj instanceof int[]) {
                    m6023a((int[]) obj, (int[]) obj2);
                } else if (obj instanceof short[]) {
                    m6020a((short[]) obj, (short[]) obj2);
                } else if (obj instanceof char[]) {
                    m6026a((char[]) obj, (char[]) obj2);
                } else if (obj instanceof byte[]) {
                    m6027a((byte[]) obj, (byte[]) obj2);
                } else if (obj instanceof double[]) {
                    m6025a((double[]) obj, (double[]) obj2);
                } else if (obj instanceof float[]) {
                    m6024a((float[]) obj, (float[]) obj2);
                } else if (obj instanceof boolean[]) {
                    m6019a((boolean[]) obj, (boolean[]) obj2);
                } else {
                    m6021a((Object[]) obj, (Object[]) obj2, comparator);
                }
            } else if (comparator == null) {
                this.f35294a = ((Comparable) obj).compareTo(obj2);
            } else {
                this.f35294a = comparator.compare(obj, obj2);
            }
            return this;
        }
    }

    /* renamed from: a */
    public CompareToBuilder m6032a(long j, long j2) {
        if (this.f35294a != 0) {
            return this;
        }
        int i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
        this.f35294a = i < 0 ? -1 : i > 0 ? 1 : 0;
        return this;
    }

    /* renamed from: a */
    public CompareToBuilder m6033a(int i, int i2) {
        if (this.f35294a != 0) {
            return this;
        }
        this.f35294a = i < i2 ? -1 : i > i2 ? 1 : 0;
        return this;
    }

    /* renamed from: a */
    public CompareToBuilder m6029a(short s, short s2) {
        if (this.f35294a != 0) {
            return this;
        }
        this.f35294a = s < s2 ? -1 : s > s2 ? 1 : 0;
        return this;
    }

    /* renamed from: a */
    public CompareToBuilder m6036a(char c, char c2) {
        if (this.f35294a != 0) {
            return this;
        }
        this.f35294a = c < c2 ? -1 : c > c2 ? 1 : 0;
        return this;
    }

    /* renamed from: a */
    public CompareToBuilder m6037a(byte b, byte b2) {
        if (this.f35294a != 0) {
            return this;
        }
        this.f35294a = b < b2 ? -1 : b > b2 ? 1 : 0;
        return this;
    }

    /* renamed from: a */
    public CompareToBuilder m6035a(double d, double d2) {
        if (this.f35294a != 0) {
            return this;
        }
        this.f35294a = Double.compare(d, d2);
        return this;
    }

    /* renamed from: a */
    public CompareToBuilder m6034a(float f, float f2) {
        if (this.f35294a != 0) {
            return this;
        }
        this.f35294a = Float.compare(f, f2);
        return this;
    }

    /* renamed from: a */
    public CompareToBuilder m6028a(boolean z, boolean z2) {
        if (this.f35294a != 0 || z == z2) {
            return this;
        }
        if (!z) {
            this.f35294a = -1;
        } else {
            this.f35294a = 1;
        }
        return this;
    }

    /* renamed from: a */
    public CompareToBuilder m6021a(Object[] objArr, Object[] objArr2, Comparator<?> comparator) {
        if (this.f35294a != 0 || objArr == objArr2) {
            return this;
        }
        int i = -1;
        if (objArr == null) {
            this.f35294a = -1;
            return this;
        } else if (objArr2 == null) {
            this.f35294a = 1;
            return this;
        } else if (objArr.length != objArr2.length) {
            if (objArr.length >= objArr2.length) {
                i = 1;
            }
            this.f35294a = i;
            return this;
        } else {
            for (int i2 = 0; i2 < objArr.length && this.f35294a == 0; i2++) {
                m6030a(objArr[i2], objArr2[i2], comparator);
            }
            return this;
        }
    }

    /* renamed from: a */
    public CompareToBuilder m6022a(long[] jArr, long[] jArr2) {
        if (this.f35294a != 0 || jArr == jArr2) {
            return this;
        }
        int i = -1;
        if (jArr == null) {
            this.f35294a = -1;
            return this;
        } else if (jArr2 == null) {
            this.f35294a = 1;
            return this;
        } else if (jArr.length != jArr2.length) {
            if (jArr.length >= jArr2.length) {
                i = 1;
            }
            this.f35294a = i;
            return this;
        } else {
            for (int i2 = 0; i2 < jArr.length && this.f35294a == 0; i2++) {
                m6032a(jArr[i2], jArr2[i2]);
            }
            return this;
        }
    }

    /* renamed from: a */
    public CompareToBuilder m6023a(int[] iArr, int[] iArr2) {
        if (this.f35294a != 0 || iArr == iArr2) {
            return this;
        }
        int i = -1;
        if (iArr == null) {
            this.f35294a = -1;
            return this;
        } else if (iArr2 == null) {
            this.f35294a = 1;
            return this;
        } else if (iArr.length != iArr2.length) {
            if (iArr.length >= iArr2.length) {
                i = 1;
            }
            this.f35294a = i;
            return this;
        } else {
            for (int i2 = 0; i2 < iArr.length && this.f35294a == 0; i2++) {
                m6033a(iArr[i2], iArr2[i2]);
            }
            return this;
        }
    }

    /* renamed from: a */
    public CompareToBuilder m6020a(short[] sArr, short[] sArr2) {
        if (this.f35294a != 0 || sArr == sArr2) {
            return this;
        }
        int i = -1;
        if (sArr == null) {
            this.f35294a = -1;
            return this;
        } else if (sArr2 == null) {
            this.f35294a = 1;
            return this;
        } else if (sArr.length != sArr2.length) {
            if (sArr.length >= sArr2.length) {
                i = 1;
            }
            this.f35294a = i;
            return this;
        } else {
            for (int i2 = 0; i2 < sArr.length && this.f35294a == 0; i2++) {
                m6029a(sArr[i2], sArr2[i2]);
            }
            return this;
        }
    }

    /* renamed from: a */
    public CompareToBuilder m6026a(char[] cArr, char[] cArr2) {
        if (this.f35294a != 0 || cArr == cArr2) {
            return this;
        }
        int i = -1;
        if (cArr == null) {
            this.f35294a = -1;
            return this;
        } else if (cArr2 == null) {
            this.f35294a = 1;
            return this;
        } else if (cArr.length != cArr2.length) {
            if (cArr.length >= cArr2.length) {
                i = 1;
            }
            this.f35294a = i;
            return this;
        } else {
            for (int i2 = 0; i2 < cArr.length && this.f35294a == 0; i2++) {
                m6036a(cArr[i2], cArr2[i2]);
            }
            return this;
        }
    }

    /* renamed from: a */
    public CompareToBuilder m6027a(byte[] bArr, byte[] bArr2) {
        if (this.f35294a != 0 || bArr == bArr2) {
            return this;
        }
        int i = -1;
        if (bArr == null) {
            this.f35294a = -1;
            return this;
        } else if (bArr2 == null) {
            this.f35294a = 1;
            return this;
        } else if (bArr.length != bArr2.length) {
            if (bArr.length >= bArr2.length) {
                i = 1;
            }
            this.f35294a = i;
            return this;
        } else {
            for (int i2 = 0; i2 < bArr.length && this.f35294a == 0; i2++) {
                m6037a(bArr[i2], bArr2[i2]);
            }
            return this;
        }
    }

    /* renamed from: a */
    public CompareToBuilder m6025a(double[] dArr, double[] dArr2) {
        if (this.f35294a != 0 || dArr == dArr2) {
            return this;
        }
        int i = -1;
        if (dArr == null) {
            this.f35294a = -1;
            return this;
        } else if (dArr2 == null) {
            this.f35294a = 1;
            return this;
        } else if (dArr.length != dArr2.length) {
            if (dArr.length >= dArr2.length) {
                i = 1;
            }
            this.f35294a = i;
            return this;
        } else {
            for (int i2 = 0; i2 < dArr.length && this.f35294a == 0; i2++) {
                m6035a(dArr[i2], dArr2[i2]);
            }
            return this;
        }
    }

    /* renamed from: a */
    public CompareToBuilder m6024a(float[] fArr, float[] fArr2) {
        if (this.f35294a != 0 || fArr == fArr2) {
            return this;
        }
        int i = -1;
        if (fArr == null) {
            this.f35294a = -1;
            return this;
        } else if (fArr2 == null) {
            this.f35294a = 1;
            return this;
        } else if (fArr.length != fArr2.length) {
            if (fArr.length >= fArr2.length) {
                i = 1;
            }
            this.f35294a = i;
            return this;
        } else {
            for (int i2 = 0; i2 < fArr.length && this.f35294a == 0; i2++) {
                m6034a(fArr[i2], fArr2[i2]);
            }
            return this;
        }
    }

    /* renamed from: a */
    public CompareToBuilder m6019a(boolean[] zArr, boolean[] zArr2) {
        if (this.f35294a != 0 || zArr == zArr2) {
            return this;
        }
        int i = -1;
        if (zArr == null) {
            this.f35294a = -1;
            return this;
        } else if (zArr2 == null) {
            this.f35294a = 1;
            return this;
        } else if (zArr.length != zArr2.length) {
            if (zArr.length >= zArr2.length) {
                i = 1;
            }
            this.f35294a = i;
            return this;
        } else {
            for (int i2 = 0; i2 < zArr.length && this.f35294a == 0; i2++) {
                m6028a(zArr[i2], zArr2[i2]);
            }
            return this;
        }
    }

    /* renamed from: a */
    public int m6038a() {
        return this.f35294a;
    }
}

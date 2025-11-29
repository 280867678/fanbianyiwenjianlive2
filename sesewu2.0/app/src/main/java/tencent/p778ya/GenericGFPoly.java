package tencent.p778ya;

import java.util.Objects;

/* renamed from: tencent.ya.b */
/* loaded from: classes.dex */
public final class GenericGFPoly {

    /* renamed from: a */
    public final GenericGF f26442a;

    /* renamed from: b */
    public final int[] f26443b;

    public GenericGFPoly(GenericGF aVar, int[] iArr) {
        if (iArr.length != 0) {
            this.f26442a = aVar;
            int length = iArr.length;
            if (length <= 1 || iArr[0] != 0) {
                this.f26443b = iArr;
                return;
            }
            int i = 1;
            while (i < length && iArr[i] == 0) {
                i++;
            }
            if (i == length) {
                this.f26443b = new int[]{0};
                return;
            }
            int i2 = length - i;
            int[] iArr2 = new int[i2];
            this.f26443b = iArr2;
            System.arraycopy(iArr, i, iArr2, 0, i2);
            return;
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: a */
    public GenericGFPoly m552a(GenericGFPoly bVar) {
        if (!this.f26442a.equals(bVar.f26442a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        } else if (m549d()) {
            return bVar;
        } else {
            if (bVar.m549d()) {
                return this;
            }
            int[] iArr = this.f26443b;
            int[] iArr2 = bVar.f26443b;
            if (iArr.length <= iArr2.length) {
                iArr = iArr2;
                iArr2 = iArr;
            }
            int[] iArr3 = new int[iArr.length];
            int length = iArr.length - iArr2.length;
            System.arraycopy(iArr, 0, iArr3, 0, length);
            for (int i = length; i < iArr.length; i++) {
                iArr3[i] = iArr2[i - length] ^ iArr[i];
            }
            return new GenericGFPoly(this.f26442a, iArr3);
        }
    }

    /* renamed from: b */
    public int m551b(int i) {
        int[] iArr = this.f26443b;
        return iArr[(iArr.length - 1) - i];
    }

    /* renamed from: c */
    public int m550c() {
        return this.f26443b.length - 1;
    }

    /* renamed from: d */
    public boolean m549d() {
        return this.f26443b[0] == 0;
    }

    /* renamed from: e */
    public GenericGFPoly m548e(int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException();
        } else if (i2 == 0) {
            return this.f26442a.f26438c;
        } else {
            int length = this.f26443b.length;
            int[] iArr = new int[i + length];
            for (int i3 = 0; i3 < length; i3++) {
                iArr[i3] = this.f26442a.m553a(this.f26443b[i3], i2);
            }
            return new GenericGFPoly(this.f26442a, iArr);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(m550c() * 8);
        for (int c = m550c(); c >= 0; c--) {
            int b = m551b(c);
            if (b != 0) {
                if (b < 0) {
                    sb.append(" - ");
                    b = -b;
                } else if (sb.length() > 0) {
                    sb.append(" + ");
                }
                if (c == 0 || b != 1) {
                    GenericGF aVar = this.f26442a;
                    Objects.requireNonNull(aVar);
                    if (b != 0) {
                        int i = aVar.f26437b[b];
                        if (i == 0) {
                            sb.append('1');
                        } else if (i == 1) {
                            sb.append('a');
                        } else {
                            sb.append("a^");
                            sb.append(i);
                        }
                    } else {
                        throw new IllegalArgumentException();
                    }
                }
                if (c != 0) {
                    if (c == 1) {
                        sb.append('x');
                    } else {
                        sb.append("x^");
                        sb.append(c);
                    }
                }
            }
        }
        return sb.toString();
    }
}

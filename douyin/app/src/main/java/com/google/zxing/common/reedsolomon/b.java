package com.google.zxing.common.reedsolomon;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: GenericGFPoly.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private final a f7381a;

    /* renamed from: b  reason: collision with root package name */
    private final int[] f7382b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(a aVar, int[] iArr) {
        if (iArr.length != 0) {
            this.f7381a = aVar;
            int length = iArr.length;
            if (length <= 1 || iArr[0] != 0) {
                this.f7382b = iArr;
                return;
            }
            int i = 1;
            while (i < length && iArr[i] == 0) {
                i++;
            }
            if (i == length) {
                this.f7382b = new int[]{0};
                return;
            }
            this.f7382b = new int[length - i];
            int[] iArr2 = this.f7382b;
            System.arraycopy(iArr, i, iArr2, 0, iArr2.length);
            return;
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int[] a() {
        return this.f7382b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int b() {
        return this.f7382b.length - 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean c() {
        return this.f7382b[0] == 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(b() * 8);
        for (int b2 = b(); b2 >= 0; b2--) {
            int b3 = b(b2);
            if (b3 != 0) {
                if (b3 < 0) {
                    sb.append(" - ");
                    b3 = -b3;
                } else if (sb.length() > 0) {
                    sb.append(" + ");
                }
                if (b2 == 0 || b3 != 1) {
                    int c2 = this.f7381a.c(b3);
                    if (c2 == 0) {
                        sb.append('1');
                    } else if (c2 == 1) {
                        sb.append('a');
                    } else {
                        sb.append("a^");
                        sb.append(c2);
                    }
                }
                if (b2 != 0) {
                    if (b2 == 1) {
                        sb.append('x');
                    } else {
                        sb.append("x^");
                        sb.append(b2);
                    }
                }
            }
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int a(int i) {
        if (i == 0) {
            return b(0);
        }
        if (i == 1) {
            int i2 = 0;
            for (int i3 : this.f7382b) {
                i2 = a.c(i2, i3);
            }
            return i2;
        }
        int[] iArr = this.f7382b;
        int i4 = iArr[0];
        int length = iArr.length;
        for (int i5 = 1; i5 < length; i5++) {
            i4 = a.c(this.f7381a.b(i, i4), this.f7382b[i5]);
        }
        return i4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int b(int i) {
        int[] iArr = this.f7382b;
        return iArr[(iArr.length - 1) - i];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b c(b bVar) {
        if (!this.f7381a.equals(bVar.f7381a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        } else if (c() || bVar.c()) {
            return this.f7381a.d();
        } else {
            int[] iArr = this.f7382b;
            int length = iArr.length;
            int[] iArr2 = bVar.f7382b;
            int length2 = iArr2.length;
            int[] iArr3 = new int[(length + length2) - 1];
            for (int i = 0; i < length; i++) {
                int i2 = iArr[i];
                for (int i3 = 0; i3 < length2; i3++) {
                    int i4 = i + i3;
                    iArr3[i4] = a.c(iArr3[i4], this.f7381a.b(i2, iArr2[i3]));
                }
            }
            return new b(this.f7381a, iArr3);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b[] b(b bVar) {
        if (!this.f7381a.equals(bVar.f7381a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        } else if (!bVar.c()) {
            b d2 = this.f7381a.d();
            int b2 = this.f7381a.b(bVar.b(bVar.b()));
            b bVar2 = this;
            while (bVar2.b() >= bVar.b() && !bVar2.c()) {
                int b3 = bVar2.b() - bVar.b();
                int b4 = this.f7381a.b(bVar2.b(bVar2.b()), b2);
                b a2 = bVar.a(b3, b4);
                d2 = d2.a(this.f7381a.a(b3, b4));
                bVar2 = bVar2.a(a2);
            }
            return new b[]{d2, bVar2};
        } else {
            throw new IllegalArgumentException("Divide by 0");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b a(b bVar) {
        if (!this.f7381a.equals(bVar.f7381a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        } else if (c()) {
            return bVar;
        } else {
            if (bVar.c()) {
                return this;
            }
            int[] iArr = this.f7382b;
            int[] iArr2 = bVar.f7382b;
            if (iArr.length > iArr2.length) {
                iArr = iArr2;
                iArr2 = iArr;
            }
            int[] iArr3 = new int[iArr2.length];
            int length = iArr2.length - iArr.length;
            System.arraycopy(iArr2, 0, iArr3, 0, length);
            for (int i = length; i < iArr2.length; i++) {
                iArr3[i] = a.c(iArr[i - length], iArr2[i]);
            }
            return new b(this.f7381a, iArr3);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b c(int i) {
        if (i == 0) {
            return this.f7381a.d();
        }
        if (i == 1) {
            return this;
        }
        int length = this.f7382b.length;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = this.f7381a.b(this.f7382b[i2], i);
        }
        return new b(this.f7381a, iArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b a(int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException();
        } else if (i2 == 0) {
            return this.f7381a.d();
        } else {
            int length = this.f7382b.length;
            int[] iArr = new int[i + length];
            for (int i3 = 0; i3 < length; i3++) {
                iArr[i3] = this.f7381a.b(this.f7382b[i3], i2);
            }
            return new b(this.f7381a, iArr);
        }
    }
}

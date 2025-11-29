package com.google.zxing.t.e.k;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ModulusPoly.java */
/* loaded from: classes2.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private final b f7692a;

    /* renamed from: b  reason: collision with root package name */
    private final int[] f7693b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(b bVar, int[] iArr) {
        if (iArr.length != 0) {
            this.f7692a = bVar;
            int length = iArr.length;
            if (length <= 1 || iArr[0] != 0) {
                this.f7693b = iArr;
                return;
            }
            int i = 1;
            while (i < length && iArr[i] == 0) {
                i++;
            }
            if (i == length) {
                this.f7693b = new int[]{0};
                return;
            }
            this.f7693b = new int[length - i];
            int[] iArr2 = this.f7693b;
            System.arraycopy(iArr, i, iArr2, 0, iArr2.length);
            return;
        }
        throw new IllegalArgumentException();
    }

    int[] a() {
        return this.f7693b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int b() {
        return this.f7693b.length - 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean c() {
        return this.f7693b[0] == 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c d() {
        int length = this.f7693b.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            iArr[i] = this.f7692a.d(0, this.f7693b[i]);
        }
        return new c(this.f7692a, iArr);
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
                    sb.append(b3);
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
            for (int i3 : this.f7693b) {
                i2 = this.f7692a.a(i2, i3);
            }
            return i2;
        }
        int[] iArr = this.f7693b;
        int i4 = iArr[0];
        int length = iArr.length;
        for (int i5 = 1; i5 < length; i5++) {
            b bVar = this.f7692a;
            i4 = bVar.a(bVar.c(i, i4), this.f7693b[i5]);
        }
        return i4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int b(int i) {
        int[] iArr = this.f7693b;
        return iArr[(iArr.length - 1) - i];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c c(c cVar) {
        if (this.f7692a.equals(cVar.f7692a)) {
            return cVar.c() ? this : a(cVar.d());
        }
        throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c b(c cVar) {
        if (!this.f7692a.equals(cVar.f7692a)) {
            throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
        } else if (c() || cVar.c()) {
            return this.f7692a.c();
        } else {
            int[] iArr = this.f7693b;
            int length = iArr.length;
            int[] iArr2 = cVar.f7693b;
            int length2 = iArr2.length;
            int[] iArr3 = new int[(length + length2) - 1];
            for (int i = 0; i < length; i++) {
                int i2 = iArr[i];
                for (int i3 = 0; i3 < length2; i3++) {
                    int i4 = i + i3;
                    b bVar = this.f7692a;
                    iArr3[i4] = bVar.a(iArr3[i4], bVar.c(i2, iArr2[i3]));
                }
            }
            return new c(this.f7692a, iArr3);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c c(int i) {
        if (i == 0) {
            return this.f7692a.c();
        }
        if (i == 1) {
            return this;
        }
        int length = this.f7693b.length;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = this.f7692a.c(this.f7693b[i2], i);
        }
        return new c(this.f7692a, iArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c a(c cVar) {
        if (!this.f7692a.equals(cVar.f7692a)) {
            throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
        } else if (c()) {
            return cVar;
        } else {
            if (cVar.c()) {
                return this;
            }
            int[] iArr = this.f7693b;
            int[] iArr2 = cVar.f7693b;
            if (iArr.length > iArr2.length) {
                iArr = iArr2;
                iArr2 = iArr;
            }
            int[] iArr3 = new int[iArr2.length];
            int length = iArr2.length - iArr.length;
            System.arraycopy(iArr2, 0, iArr3, 0, length);
            for (int i = length; i < iArr2.length; i++) {
                iArr3[i] = this.f7692a.a(iArr[i - length], iArr2[i]);
            }
            return new c(this.f7692a, iArr3);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c a(int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException();
        } else if (i2 == 0) {
            return this.f7692a.c();
        } else {
            int length = this.f7693b.length;
            int[] iArr = new int[i + length];
            for (int i3 = 0; i3 < length; i3++) {
                iArr[i3] = this.f7692a.c(this.f7693b[i3], i2);
            }
            return new c(this.f7692a, iArr);
        }
    }
}

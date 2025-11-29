package e.j.b.t.e.j;

/* compiled from: ModulusPoly.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public final b f11297a;

    /* renamed from: b  reason: collision with root package name */
    public final int[] f11298b;

    public c(b bVar, int[] iArr) {
        if (iArr.length != 0) {
            this.f11297a = bVar;
            int length = iArr.length;
            if (length <= 1 || iArr[0] != 0) {
                this.f11298b = iArr;
                return;
            }
            int i2 = 1;
            while (i2 < length && iArr[i2] == 0) {
                i2++;
            }
            if (i2 == length) {
                this.f11298b = new int[]{0};
                return;
            }
            this.f11298b = new int[length - i2];
            int[] iArr2 = this.f11298b;
            System.arraycopy(iArr, i2, iArr2, 0, iArr2.length);
            return;
        }
        throw new IllegalArgumentException();
    }

    public int a() {
        return this.f11298b.length - 1;
    }

    public boolean b() {
        return this.f11298b[0] == 0;
    }

    public c c(c cVar) {
        if (this.f11297a.equals(cVar.f11297a)) {
            return cVar.b() ? this : a(cVar.c());
        }
        throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(a() * 8);
        for (int a2 = a(); a2 >= 0; a2--) {
            int b2 = b(a2);
            if (b2 != 0) {
                if (b2 < 0) {
                    sb.append(" - ");
                    b2 = -b2;
                } else if (sb.length() > 0) {
                    sb.append(" + ");
                }
                if (a2 == 0 || b2 != 1) {
                    sb.append(b2);
                }
                if (a2 != 0) {
                    if (a2 == 1) {
                        sb.append('x');
                    } else {
                        sb.append("x^");
                        sb.append(a2);
                    }
                }
            }
        }
        return sb.toString();
    }

    public int a(int i2) {
        if (i2 == 0) {
            return b(0);
        }
        if (i2 == 1) {
            int i3 = 0;
            for (int i4 : this.f11298b) {
                i3 = this.f11297a.a(i3, i4);
            }
            return i3;
        }
        int[] iArr = this.f11298b;
        int i5 = iArr[0];
        int length = iArr.length;
        for (int i6 = 1; i6 < length; i6++) {
            b bVar = this.f11297a;
            i5 = bVar.a(bVar.c(i2, i5), this.f11298b[i6]);
        }
        return i5;
    }

    public int b(int i2) {
        int[] iArr = this.f11298b;
        return iArr[(iArr.length - 1) - i2];
    }

    public c b(c cVar) {
        if (!this.f11297a.equals(cVar.f11297a)) {
            throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
        } else if (b() || cVar.b()) {
            return this.f11297a.c();
        } else {
            int[] iArr = this.f11298b;
            int length = iArr.length;
            int[] iArr2 = cVar.f11298b;
            int length2 = iArr2.length;
            int[] iArr3 = new int[(length + length2) - 1];
            for (int i2 = 0; i2 < length; i2++) {
                int i3 = iArr[i2];
                for (int i4 = 0; i4 < length2; i4++) {
                    int i5 = i2 + i4;
                    b bVar = this.f11297a;
                    iArr3[i5] = bVar.a(iArr3[i5], bVar.c(i3, iArr2[i4]));
                }
            }
            return new c(this.f11297a, iArr3);
        }
    }

    public c c() {
        int length = this.f11298b.length;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = this.f11297a.d(0, this.f11298b[i2]);
        }
        return new c(this.f11297a, iArr);
    }

    public c a(c cVar) {
        if (!this.f11297a.equals(cVar.f11297a)) {
            throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
        } else if (b()) {
            return cVar;
        } else {
            if (cVar.b()) {
                return this;
            }
            int[] iArr = this.f11298b;
            int[] iArr2 = cVar.f11298b;
            if (iArr.length > iArr2.length) {
                iArr = iArr2;
                iArr2 = iArr;
            }
            int[] iArr3 = new int[iArr2.length];
            int length = iArr2.length - iArr.length;
            System.arraycopy(iArr2, 0, iArr3, 0, length);
            for (int i2 = length; i2 < iArr2.length; i2++) {
                iArr3[i2] = this.f11297a.a(iArr[i2 - length], iArr2[i2]);
            }
            return new c(this.f11297a, iArr3);
        }
    }

    public c c(int i2) {
        if (i2 == 0) {
            return this.f11297a.c();
        }
        if (i2 == 1) {
            return this;
        }
        int length = this.f11298b.length;
        int[] iArr = new int[length];
        for (int i3 = 0; i3 < length; i3++) {
            iArr[i3] = this.f11297a.c(this.f11298b[i3], i2);
        }
        return new c(this.f11297a, iArr);
    }

    public c a(int i2, int i3) {
        if (i2 < 0) {
            throw new IllegalArgumentException();
        } else if (i3 == 0) {
            return this.f11297a.c();
        } else {
            int length = this.f11298b.length;
            int[] iArr = new int[i2 + length];
            for (int i4 = 0; i4 < length; i4++) {
                iArr[i4] = this.f11297a.c(this.f11298b[i4], i3);
            }
            return new c(this.f11297a, iArr);
        }
    }
}

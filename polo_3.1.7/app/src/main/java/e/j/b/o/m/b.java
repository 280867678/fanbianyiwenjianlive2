package e.j.b.o.m;

/* compiled from: GenericGFPoly.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final a f11100a;

    /* renamed from: b  reason: collision with root package name */
    public final int[] f11101b;

    public b(a aVar, int[] iArr) {
        if (iArr.length != 0) {
            this.f11100a = aVar;
            int length = iArr.length;
            if (length <= 1 || iArr[0] != 0) {
                this.f11101b = iArr;
                return;
            }
            int i2 = 1;
            while (i2 < length && iArr[i2] == 0) {
                i2++;
            }
            if (i2 == length) {
                this.f11101b = new int[]{0};
                return;
            }
            this.f11101b = new int[length - i2];
            int[] iArr2 = this.f11101b;
            System.arraycopy(iArr, i2, iArr2, 0, iArr2.length);
            return;
        }
        throw new IllegalArgumentException();
    }

    public int[] a() {
        return this.f11101b;
    }

    public int b() {
        return this.f11101b.length - 1;
    }

    public boolean c() {
        return this.f11101b[0] == 0;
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
                    int c2 = this.f11100a.c(b3);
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

    public int a(int i2) {
        if (i2 == 0) {
            return b(0);
        }
        if (i2 == 1) {
            int i3 = 0;
            for (int i4 : this.f11101b) {
                i3 = a.c(i3, i4);
            }
            return i3;
        }
        int[] iArr = this.f11101b;
        int i5 = iArr[0];
        int length = iArr.length;
        for (int i6 = 1; i6 < length; i6++) {
            i5 = a.c(this.f11100a.b(i2, i5), this.f11101b[i6]);
        }
        return i5;
    }

    public int b(int i2) {
        int[] iArr = this.f11101b;
        return iArr[(iArr.length - 1) - i2];
    }

    public b c(b bVar) {
        if (!this.f11100a.equals(bVar.f11100a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        } else if (c() || bVar.c()) {
            return this.f11100a.d();
        } else {
            int[] iArr = this.f11101b;
            int length = iArr.length;
            int[] iArr2 = bVar.f11101b;
            int length2 = iArr2.length;
            int[] iArr3 = new int[(length + length2) - 1];
            for (int i2 = 0; i2 < length; i2++) {
                int i3 = iArr[i2];
                for (int i4 = 0; i4 < length2; i4++) {
                    int i5 = i2 + i4;
                    iArr3[i5] = a.c(iArr3[i5], this.f11100a.b(i3, iArr2[i4]));
                }
            }
            return new b(this.f11100a, iArr3);
        }
    }

    public b[] b(b bVar) {
        if (!this.f11100a.equals(bVar.f11100a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        } else if (!bVar.c()) {
            b d2 = this.f11100a.d();
            int b2 = this.f11100a.b(bVar.b(bVar.b()));
            b bVar2 = this;
            while (bVar2.b() >= bVar.b() && !bVar2.c()) {
                int b3 = bVar2.b() - bVar.b();
                int b4 = this.f11100a.b(bVar2.b(bVar2.b()), b2);
                b a2 = bVar.a(b3, b4);
                d2 = d2.a(this.f11100a.a(b3, b4));
                bVar2 = bVar2.a(a2);
            }
            return new b[]{d2, bVar2};
        } else {
            throw new IllegalArgumentException("Divide by 0");
        }
    }

    public b a(b bVar) {
        if (!this.f11100a.equals(bVar.f11100a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        } else if (c()) {
            return bVar;
        } else {
            if (bVar.c()) {
                return this;
            }
            int[] iArr = this.f11101b;
            int[] iArr2 = bVar.f11101b;
            if (iArr.length > iArr2.length) {
                iArr = iArr2;
                iArr2 = iArr;
            }
            int[] iArr3 = new int[iArr2.length];
            int length = iArr2.length - iArr.length;
            System.arraycopy(iArr2, 0, iArr3, 0, length);
            for (int i2 = length; i2 < iArr2.length; i2++) {
                iArr3[i2] = a.c(iArr[i2 - length], iArr2[i2]);
            }
            return new b(this.f11100a, iArr3);
        }
    }

    public b c(int i2) {
        if (i2 == 0) {
            return this.f11100a.d();
        }
        if (i2 == 1) {
            return this;
        }
        int length = this.f11101b.length;
        int[] iArr = new int[length];
        for (int i3 = 0; i3 < length; i3++) {
            iArr[i3] = this.f11100a.b(this.f11101b[i3], i2);
        }
        return new b(this.f11100a, iArr);
    }

    public b a(int i2, int i3) {
        if (i2 < 0) {
            throw new IllegalArgumentException();
        } else if (i3 == 0) {
            return this.f11100a.d();
        } else {
            int length = this.f11101b.length;
            int[] iArr = new int[i2 + length];
            for (int i4 = 0; i4 < length; i4++) {
                iArr[i4] = this.f11100a.b(this.f11101b[i4], i3);
            }
            return new b(this.f11100a, iArr);
        }
    }
}

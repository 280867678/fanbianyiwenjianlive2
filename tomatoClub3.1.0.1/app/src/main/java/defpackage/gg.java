package defpackage;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: GenericGFPoly.java */
/* renamed from: gg  reason: default package */
/* loaded from: classes.dex */
public final class gg {
    private final fg a;
    private final int[] b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public gg(fg fgVar, int[] iArr) {
        if (iArr.length != 0) {
            this.a = fgVar;
            int length = iArr.length;
            int i = 1;
            if (length <= 1 || iArr[0] != 0) {
                this.b = iArr;
                return;
            }
            while (i < length && iArr[i] == 0) {
                i++;
            }
            if (i == length) {
                this.b = fgVar.a().b;
                return;
            }
            this.b = new int[length - i];
            int[] iArr2 = this.b;
            System.arraycopy(iArr, i, iArr2, 0, iArr2.length);
            return;
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int[] a() {
        return this.b;
    }

    int b() {
        return this.b.length - 1;
    }

    boolean c() {
        return this.b[0] == 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(b() * 8);
        for (int b = b(); b >= 0; b--) {
            int a = a(b);
            if (a != 0) {
                if (a < 0) {
                    sb.append(" - ");
                    a = -a;
                } else if (sb.length() > 0) {
                    sb.append(" + ");
                }
                if (b == 0 || a != 1) {
                    int c = this.a.c(a);
                    if (c == 0) {
                        sb.append('1');
                    } else if (c == 1) {
                        sb.append('a');
                    } else {
                        sb.append("a^");
                        sb.append(c);
                    }
                }
                if (b != 0) {
                    if (b == 1) {
                        sb.append('x');
                    } else {
                        sb.append("x^");
                        sb.append(b);
                    }
                }
            }
        }
        return sb.toString();
    }

    int a(int i) {
        int[] iArr = this.b;
        return iArr[(iArr.length - 1) - i];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public gg[] b(gg ggVar) {
        if (!this.a.equals(ggVar.a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        } else if (!ggVar.c()) {
            gg a = this.a.a();
            int b = this.a.b(ggVar.a(ggVar.b()));
            gg ggVar2 = this;
            while (ggVar2.b() >= ggVar.b() && !ggVar2.c()) {
                int b2 = ggVar2.b() - ggVar.b();
                int b3 = this.a.b(ggVar2.a(ggVar2.b()), b);
                gg a2 = ggVar.a(b2, b3);
                a = a.a(this.a.a(b2, b3));
                ggVar2 = ggVar2.a(a2);
            }
            return new gg[]{a, ggVar2};
        } else {
            throw new IllegalArgumentException("Divide by 0");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public gg c(gg ggVar) {
        if (!this.a.equals(ggVar.a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        } else if (c() || ggVar.c()) {
            return this.a.a();
        } else {
            int[] iArr = this.b;
            int length = iArr.length;
            int[] iArr2 = ggVar.b;
            int length2 = iArr2.length;
            int[] iArr3 = new int[(length + length2) - 1];
            for (int i = 0; i < length; i++) {
                int i2 = iArr[i];
                for (int i3 = 0; i3 < length2; i3++) {
                    int i4 = i + i3;
                    iArr3[i4] = fg.c(iArr3[i4], this.a.b(i2, iArr2[i3]));
                }
            }
            return new gg(this.a, iArr3);
        }
    }

    gg a(gg ggVar) {
        if (!this.a.equals(ggVar.a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        } else if (c()) {
            return ggVar;
        } else {
            if (ggVar.c()) {
                return this;
            }
            int[] iArr = this.b;
            int[] iArr2 = ggVar.b;
            if (iArr.length > iArr2.length) {
                iArr = iArr2;
                iArr2 = iArr;
            }
            int[] iArr3 = new int[iArr2.length];
            int length = iArr2.length - iArr.length;
            System.arraycopy(iArr2, 0, iArr3, 0, length);
            for (int i = length; i < iArr2.length; i++) {
                iArr3[i] = fg.c(iArr[i - length], iArr2[i]);
            }
            return new gg(this.a, iArr3);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public gg a(int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException();
        } else if (i2 == 0) {
            return this.a.a();
        } else {
            int length = this.b.length;
            int[] iArr = new int[i + length];
            for (int i3 = 0; i3 < length; i3++) {
                iArr[i3] = this.a.b(this.b[i3], i2);
            }
            return new gg(this.a, iArr);
        }
    }
}

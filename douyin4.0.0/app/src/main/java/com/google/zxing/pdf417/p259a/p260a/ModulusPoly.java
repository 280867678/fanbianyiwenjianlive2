package com.google.zxing.pdf417.p259a.p260a;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.zxing.pdf417.a.a.c */
/* loaded from: classes2.dex */
public final class ModulusPoly {

    /* renamed from: a */
    private final ModulusGF f26301a;

    /* renamed from: b */
    private final int[] f26302b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ModulusPoly(ModulusGF bVar, int[] iArr) {
        if (iArr.length != 0) {
            this.f26301a = bVar;
            int length = iArr.length;
            if (length <= 1 || iArr[0] != 0) {
                this.f26302b = iArr;
                return;
            }
            int i = 1;
            while (i < length && iArr[i] == 0) {
                i++;
            }
            if (i == length) {
                this.f26302b = new int[]{0};
                return;
            }
            this.f26302b = new int[length - i];
            int[] iArr2 = this.f26302b;
            System.arraycopy(iArr, i, iArr2, 0, iArr2.length);
            return;
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: a */
    int[] m15225a() {
        return this.f26302b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m15221b() {
        return this.f26302b.length - 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public boolean m15218c() {
        return this.f26302b[0] == 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int m15224a(int i) {
        int[] iArr = this.f26302b;
        return iArr[(iArr.length - 1) - i];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m15220b(int i) {
        if (i == 0) {
            return m15224a(0);
        }
        if (i == 1) {
            int i2 = 0;
            for (int i3 : this.f26302b) {
                i2 = this.f26301a.m15230b(i2, i3);
            }
            return i2;
        }
        int[] iArr = this.f26302b;
        int i4 = iArr[0];
        int length = iArr.length;
        for (int i5 = 1; i5 < length; i5++) {
            ModulusGF bVar = this.f26301a;
            i4 = bVar.m15230b(bVar.m15226d(i, i4), this.f26302b[i5]);
        }
        return i4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public ModulusPoly m15222a(ModulusPoly cVar) {
        if (!this.f26301a.equals(cVar.f26301a)) {
            throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
        } else if (m15218c()) {
            return cVar;
        } else {
            if (cVar.m15218c()) {
                return this;
            }
            int[] iArr = this.f26302b;
            int[] iArr2 = cVar.f26302b;
            if (iArr.length > iArr2.length) {
                iArr = iArr2;
                iArr2 = iArr;
            }
            int[] iArr3 = new int[iArr2.length];
            int length = iArr2.length - iArr.length;
            System.arraycopy(iArr2, 0, iArr3, 0, length);
            for (int i = length; i < iArr2.length; i++) {
                iArr3[i] = this.f26301a.m15230b(iArr[i - length], iArr2[i]);
            }
            return new ModulusPoly(this.f26301a, iArr3);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public ModulusPoly m15219b(ModulusPoly cVar) {
        if (this.f26301a.equals(cVar.f26301a)) {
            return cVar.m15218c() ? this : m15222a(cVar.m15215d());
        }
        throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public ModulusPoly m15216c(ModulusPoly cVar) {
        if (!this.f26301a.equals(cVar.f26301a)) {
            throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
        } else if (m15218c() || cVar.m15218c()) {
            return this.f26301a.m15235a();
        } else {
            int[] iArr = this.f26302b;
            int length = iArr.length;
            int[] iArr2 = cVar.f26302b;
            int length2 = iArr2.length;
            int[] iArr3 = new int[(length + length2) - 1];
            for (int i = 0; i < length; i++) {
                int i2 = iArr[i];
                for (int i3 = 0; i3 < length2; i3++) {
                    int i4 = i + i3;
                    ModulusGF bVar = this.f26301a;
                    iArr3[i4] = bVar.m15230b(iArr3[i4], bVar.m15226d(i2, iArr2[i3]));
                }
            }
            return new ModulusPoly(this.f26301a, iArr3);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public ModulusPoly m15215d() {
        int length = this.f26302b.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            iArr[i] = this.f26301a.m15227c(0, this.f26302b[i]);
        }
        return new ModulusPoly(this.f26301a, iArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public ModulusPoly m15217c(int i) {
        if (i == 0) {
            return this.f26301a.m15235a();
        }
        if (i == 1) {
            return this;
        }
        int length = this.f26302b.length;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = this.f26301a.m15226d(this.f26302b[i2], i);
        }
        return new ModulusPoly(this.f26301a, iArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public ModulusPoly m15223a(int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException();
        } else if (i2 == 0) {
            return this.f26301a.m15235a();
        } else {
            int length = this.f26302b.length;
            int[] iArr = new int[i + length];
            for (int i3 = 0; i3 < length; i3++) {
                iArr[i3] = this.f26301a.m15226d(this.f26302b[i3], i2);
            }
            return new ModulusPoly(this.f26301a, iArr);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(m15221b() * 8);
        for (int b = m15221b(); b >= 0; b--) {
            int a = m15224a(b);
            if (a != 0) {
                if (a < 0) {
                    sb.append(" - ");
                    a = -a;
                } else if (sb.length() > 0) {
                    sb.append(" + ");
                }
                if (b == 0 || a != 1) {
                    sb.append(a);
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
}

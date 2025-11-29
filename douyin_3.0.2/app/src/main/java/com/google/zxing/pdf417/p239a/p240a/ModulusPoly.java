package com.google.zxing.pdf417.p239a.p240a;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.zxing.pdf417.a.a.c */
/* loaded from: classes.dex */
public final class ModulusPoly {

    /* renamed from: a */
    private final ModulusGF f24275a;

    /* renamed from: b */
    private final int[] f24276b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ModulusPoly(ModulusGF bVar, int[] iArr) {
        if (iArr.length != 0) {
            this.f24275a = bVar;
            int length = iArr.length;
            if (length <= 1 || iArr[0] != 0) {
                this.f24276b = iArr;
                return;
            }
            int i = 1;
            while (i < length && iArr[i] == 0) {
                i++;
            }
            if (i == length) {
                this.f24276b = new int[]{0};
                return;
            }
            this.f24276b = new int[length - i];
            int[] iArr2 = this.f24276b;
            System.arraycopy(iArr, i, iArr2, 0, iArr2.length);
            return;
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: a */
    int[] m12640a() {
        return this.f24276b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m12636b() {
        return this.f24276b.length - 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public boolean m12633c() {
        return this.f24276b[0] == 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int m12639a(int i) {
        int[] iArr = this.f24276b;
        return iArr[(iArr.length - 1) - i];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m12635b(int i) {
        if (i == 0) {
            return m12639a(0);
        }
        if (i == 1) {
            int i2 = 0;
            for (int i3 : this.f24276b) {
                i2 = this.f24275a.m12645b(i2, i3);
            }
            return i2;
        }
        int[] iArr = this.f24276b;
        int i4 = iArr[0];
        int length = iArr.length;
        for (int i5 = 1; i5 < length; i5++) {
            ModulusGF bVar = this.f24275a;
            i4 = bVar.m12645b(bVar.m12641d(i, i4), this.f24276b[i5]);
        }
        return i4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public ModulusPoly m12637a(ModulusPoly cVar) {
        if (!this.f24275a.equals(cVar.f24275a)) {
            throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
        } else if (m12633c()) {
            return cVar;
        } else {
            if (cVar.m12633c()) {
                return this;
            }
            int[] iArr = this.f24276b;
            int[] iArr2 = cVar.f24276b;
            if (iArr.length > iArr2.length) {
                iArr = iArr2;
                iArr2 = iArr;
            }
            int[] iArr3 = new int[iArr2.length];
            int length = iArr2.length - iArr.length;
            System.arraycopy(iArr2, 0, iArr3, 0, length);
            for (int i = length; i < iArr2.length; i++) {
                iArr3[i] = this.f24275a.m12645b(iArr[i - length], iArr2[i]);
            }
            return new ModulusPoly(this.f24275a, iArr3);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public ModulusPoly m12634b(ModulusPoly cVar) {
        if (this.f24275a.equals(cVar.f24275a)) {
            return cVar.m12633c() ? this : m12637a(cVar.m12630d());
        }
        throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public ModulusPoly m12631c(ModulusPoly cVar) {
        if (!this.f24275a.equals(cVar.f24275a)) {
            throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
        } else if (m12633c() || cVar.m12633c()) {
            return this.f24275a.m12650a();
        } else {
            int[] iArr = this.f24276b;
            int length = iArr.length;
            int[] iArr2 = cVar.f24276b;
            int length2 = iArr2.length;
            int[] iArr3 = new int[(length + length2) - 1];
            for (int i = 0; i < length; i++) {
                int i2 = iArr[i];
                for (int i3 = 0; i3 < length2; i3++) {
                    int i4 = i + i3;
                    ModulusGF bVar = this.f24275a;
                    iArr3[i4] = bVar.m12645b(iArr3[i4], bVar.m12641d(i2, iArr2[i3]));
                }
            }
            return new ModulusPoly(this.f24275a, iArr3);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public ModulusPoly m12630d() {
        int length = this.f24276b.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            iArr[i] = this.f24275a.m12642c(0, this.f24276b[i]);
        }
        return new ModulusPoly(this.f24275a, iArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public ModulusPoly m12632c(int i) {
        if (i == 0) {
            return this.f24275a.m12650a();
        }
        if (i == 1) {
            return this;
        }
        int length = this.f24276b.length;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = this.f24275a.m12641d(this.f24276b[i2], i);
        }
        return new ModulusPoly(this.f24275a, iArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public ModulusPoly m12638a(int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException();
        } else if (i2 == 0) {
            return this.f24275a.m12650a();
        } else {
            int length = this.f24276b.length;
            int[] iArr = new int[i + length];
            for (int i3 = 0; i3 < length; i3++) {
                iArr[i3] = this.f24275a.m12641d(this.f24276b[i3], i2);
            }
            return new ModulusPoly(this.f24275a, iArr);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(m12636b() * 8);
        for (int b = m12636b(); b >= 0; b--) {
            int a = m12639a(b);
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

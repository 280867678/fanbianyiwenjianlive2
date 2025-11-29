package com.google.zxing.pdf417.decoder.p226a;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.zxing.pdf417.decoder.a.c */
/* loaded from: classes4.dex */
public final class C7182c {

    /* renamed from: a */
    private final C7181b f23689a;

    /* renamed from: b */
    private final int[] f23690b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7182c(C7181b bVar, int[] iArr) {
        if (iArr.length != 0) {
            this.f23689a = bVar;
            int length = iArr.length;
            if (length <= 1 || iArr[0] != 0) {
                this.f23690b = iArr;
                return;
            }
            int i = 1;
            while (i < length && iArr[i] == 0) {
                i++;
            }
            if (i == length) {
                this.f23690b = new int[]{0};
                return;
            }
            this.f23690b = new int[length - i];
            int[] iArr2 = this.f23690b;
            System.arraycopy(iArr, i, iArr2, 0, iArr2.length);
            return;
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: a */
    int[] m46284a() {
        return this.f23690b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m46280b() {
        return this.f23690b.length - 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public boolean m46277c() {
        return this.f23690b[0] == 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int m46283a(int i) {
        int[] iArr = this.f23690b;
        return iArr[(iArr.length - 1) - i];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m46279b(int i) {
        if (i == 0) {
            return m46283a(0);
        }
        if (i == 1) {
            int i2 = 0;
            for (int i3 : this.f23690b) {
                i2 = this.f23689a.m46289b(i2, i3);
            }
            return i2;
        }
        int[] iArr = this.f23690b;
        int i4 = iArr[0];
        int length = iArr.length;
        for (int i5 = 1; i5 < length; i5++) {
            C7181b bVar = this.f23689a;
            i4 = bVar.m46289b(bVar.m46285d(i, i4), this.f23690b[i5]);
        }
        return i4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public C7182c m46281a(C7182c cVar) {
        if (!this.f23689a.equals(cVar.f23689a)) {
            throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
        } else if (m46277c()) {
            return cVar;
        } else {
            if (cVar.m46277c()) {
                return this;
            }
            int[] iArr = this.f23690b;
            int[] iArr2 = cVar.f23690b;
            if (iArr.length > iArr2.length) {
                iArr = iArr2;
                iArr2 = iArr;
            }
            int[] iArr3 = new int[iArr2.length];
            int length = iArr2.length - iArr.length;
            System.arraycopy(iArr2, 0, iArr3, 0, length);
            for (int i = length; i < iArr2.length; i++) {
                iArr3[i] = this.f23689a.m46289b(iArr[i - length], iArr2[i]);
            }
            return new C7182c(this.f23689a, iArr3);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public C7182c m46278b(C7182c cVar) {
        if (this.f23689a.equals(cVar.f23689a)) {
            return cVar.m46277c() ? this : m46281a(cVar.m46274d());
        }
        throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public C7182c m46275c(C7182c cVar) {
        if (!this.f23689a.equals(cVar.f23689a)) {
            throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
        } else if (m46277c() || cVar.m46277c()) {
            return this.f23689a.m46294a();
        } else {
            int[] iArr = this.f23690b;
            int length = iArr.length;
            int[] iArr2 = cVar.f23690b;
            int length2 = iArr2.length;
            int[] iArr3 = new int[(length + length2) - 1];
            for (int i = 0; i < length; i++) {
                int i2 = iArr[i];
                for (int i3 = 0; i3 < length2; i3++) {
                    int i4 = i + i3;
                    C7181b bVar = this.f23689a;
                    iArr3[i4] = bVar.m46289b(iArr3[i4], bVar.m46285d(i2, iArr2[i3]));
                }
            }
            return new C7182c(this.f23689a, iArr3);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public C7182c m46274d() {
        int length = this.f23690b.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            iArr[i] = this.f23689a.m46286c(0, this.f23690b[i]);
        }
        return new C7182c(this.f23689a, iArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public C7182c m46276c(int i) {
        if (i == 0) {
            return this.f23689a.m46294a();
        }
        if (i == 1) {
            return this;
        }
        int length = this.f23690b.length;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = this.f23689a.m46285d(this.f23690b[i2], i);
        }
        return new C7182c(this.f23689a, iArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public C7182c m46282a(int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException();
        } else if (i2 == 0) {
            return this.f23689a.m46294a();
        } else {
            int length = this.f23690b.length;
            int[] iArr = new int[i + length];
            for (int i3 = 0; i3 < length; i3++) {
                iArr[i3] = this.f23689a.m46285d(this.f23690b[i3], i2);
            }
            return new C7182c(this.f23689a, iArr);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(m46280b() * 8);
        for (int b = m46280b(); b >= 0; b--) {
            int a = m46283a(b);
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

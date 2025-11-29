package com.google.zxing.common.reedsolomon;

import com.xiaomi.mipush.sdk.C16737c;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.zxing.common.reedsolomon.b */
/* loaded from: classes4.dex */
public final class C7072b {

    /* renamed from: a */
    private final C7071a f23284a;

    /* renamed from: b */
    private final int[] f23285b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7072b(C7071a aVar, int[] iArr) {
        if (iArr.length != 0) {
            this.f23284a = aVar;
            int length = iArr.length;
            if (length <= 1 || iArr[0] != 0) {
                this.f23285b = iArr;
                return;
            }
            int i = 1;
            while (i < length && iArr[i] == 0) {
                i++;
            }
            if (i == length) {
                this.f23285b = new int[]{0};
                return;
            }
            this.f23285b = new int[length - i];
            int[] iArr2 = this.f23285b;
            System.arraycopy(iArr, i, iArr2, 0, iArr2.length);
            return;
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int[] m46719a() {
        return this.f23285b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m46715b() {
        return this.f23285b.length - 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public boolean m46712c() {
        return this.f23285b[0] == 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int m46718a(int i) {
        int[] iArr = this.f23285b;
        return iArr[(iArr.length - 1) - i];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m46714b(int i) {
        if (i == 0) {
            return m46718a(0);
        }
        if (i == 1) {
            int i2 = 0;
            for (int i3 : this.f23285b) {
                i2 = C7071a.m46724b(i2, i3);
            }
            return i2;
        }
        int[] iArr = this.f23285b;
        int i4 = iArr[0];
        int length = iArr.length;
        for (int i5 = 1; i5 < length; i5++) {
            i4 = C7071a.m46724b(this.f23284a.m46721c(i, i4), this.f23285b[i5]);
        }
        return i4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public C7072b m46716a(C7072b bVar) {
        if (!this.f23284a.equals(bVar.f23284a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        } else if (m46712c()) {
            return bVar;
        } else {
            if (bVar.m46712c()) {
                return this;
            }
            int[] iArr = this.f23285b;
            int[] iArr2 = bVar.f23285b;
            if (iArr.length > iArr2.length) {
                iArr = iArr2;
                iArr2 = iArr;
            }
            int[] iArr3 = new int[iArr2.length];
            int length = iArr2.length - iArr.length;
            System.arraycopy(iArr2, 0, iArr3, 0, length);
            for (int i = length; i < iArr2.length; i++) {
                iArr3[i] = C7071a.m46724b(iArr[i - length], iArr2[i]);
            }
            return new C7072b(this.f23284a, iArr3);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public C7072b m46713b(C7072b bVar) {
        if (!this.f23284a.equals(bVar.f23284a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        } else if (m46712c() || bVar.m46712c()) {
            return this.f23284a.m46729a();
        } else {
            int[] iArr = this.f23285b;
            int length = iArr.length;
            int[] iArr2 = bVar.f23285b;
            int length2 = iArr2.length;
            int[] iArr3 = new int[(length + length2) - 1];
            for (int i = 0; i < length; i++) {
                int i2 = iArr[i];
                for (int i3 = 0; i3 < length2; i3++) {
                    int i4 = i + i3;
                    iArr3[i4] = C7071a.m46724b(iArr3[i4], this.f23284a.m46721c(i2, iArr2[i3]));
                }
            }
            return new C7072b(this.f23284a, iArr3);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public C7072b m46711c(int i) {
        if (i == 0) {
            return this.f23284a.m46729a();
        }
        if (i == 1) {
            return this;
        }
        int length = this.f23285b.length;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = this.f23284a.m46721c(this.f23285b[i2], i);
        }
        return new C7072b(this.f23284a, iArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public C7072b m46717a(int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException();
        } else if (i2 == 0) {
            return this.f23284a.m46729a();
        } else {
            int length = this.f23285b.length;
            int[] iArr = new int[i + length];
            for (int i3 = 0; i3 < length; i3++) {
                iArr[i3] = this.f23284a.m46721c(this.f23285b[i3], i2);
            }
            return new C7072b(this.f23284a, iArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public C7072b[] m46710c(C7072b bVar) {
        if (!this.f23284a.equals(bVar.f23284a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        } else if (!bVar.m46712c()) {
            C7072b a = this.f23284a.m46729a();
            int c = this.f23284a.m46722c(bVar.m46718a(bVar.m46715b()));
            C7072b bVar2 = this;
            while (bVar2.m46715b() >= bVar.m46715b() && !bVar2.m46712c()) {
                int b = bVar2.m46715b() - bVar.m46715b();
                int c2 = this.f23284a.m46721c(bVar2.m46718a(bVar2.m46715b()), c);
                C7072b a2 = bVar.m46717a(b, c2);
                a = a.m46716a(this.f23284a.m46727a(b, c2));
                bVar2 = bVar2.m46716a(a2);
            }
            return new C7072b[]{a, bVar2};
        } else {
            throw new IllegalArgumentException("Divide by 0");
        }
    }

    public String toString() {
        if (m46712c()) {
            return "0";
        }
        StringBuilder sb = new StringBuilder(m46715b() * 8);
        for (int b = m46715b(); b >= 0; b--) {
            int a = m46718a(b);
            if (a != 0) {
                if (a < 0) {
                    if (b == m46715b()) {
                        sb.append(C16737c.f52603s);
                    } else {
                        sb.append(" - ");
                    }
                    a = -a;
                } else if (sb.length() > 0) {
                    sb.append(" + ");
                }
                if (b == 0 || a != 1) {
                    int b2 = this.f23284a.m46725b(a);
                    if (b2 == 0) {
                        sb.append('1');
                    } else if (b2 == 1) {
                        sb.append('a');
                    } else {
                        sb.append("a^");
                        sb.append(b2);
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
}

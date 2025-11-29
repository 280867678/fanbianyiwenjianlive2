package com.google.zxing.pdf417.decoder.p340ec;

/* renamed from: com.google.zxing.pdf417.decoder.ec.ModulusPoly */
/* loaded from: classes2.dex */
public final class ModulusPoly {

    /* renamed from: a */
    public final ModulusGF f28424a;

    /* renamed from: b */
    public final int[] f28425b;

    public ModulusPoly(ModulusGF modulusGF, int[] iArr) {
        if (iArr.length != 0) {
            this.f28424a = modulusGF;
            int length = iArr.length;
            if (length <= 1 || iArr[0] != 0) {
                this.f28425b = iArr;
                return;
            }
            int i = 1;
            while (i < length && iArr[i] == 0) {
                i++;
            }
            if (i == length) {
                this.f28425b = new int[]{0};
                return;
            }
            this.f28425b = new int[length - i];
            int[] iArr2 = this.f28425b;
            System.arraycopy(iArr, i, iArr2, 0, iArr2.length);
            return;
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: a */
    public int m15074a() {
        return this.f28425b.length - 1;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(m15074a() * 8);
        for (int a = m15074a(); a >= 0; a--) {
            int a2 = m15073a(a);
            if (a2 != 0) {
                if (a2 < 0) {
                    sb.append(" - ");
                    a2 = -a2;
                } else if (sb.length() > 0) {
                    sb.append(" + ");
                }
                if (a == 0 || a2 != 1) {
                    sb.append(a2);
                }
                if (a != 0) {
                    if (a == 1) {
                        sb.append('x');
                    } else {
                        sb.append("x^");
                        sb.append(a);
                    }
                }
            }
        }
        return sb.toString();
    }

    /* renamed from: a */
    public int m15073a(int i) {
        int[] iArr = this.f28425b;
        return iArr[(iArr.length - 1) - i];
    }
}

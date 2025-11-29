package com;

import arm.rl;
import java.util.Arrays;
import java.util.List;

/* compiled from: ۖۢۖۖۖۖۢۖۖۖۖۖۢۢۢۢۢۖۖۖۖۖۢۖۖۢۖۢۖۖ */
/* renamed from: com.oj */
/* loaded from: classes6.dex */
public final class C8602oj {

    /* renamed from: a */
    public final C13445tf f27734a;

    /* renamed from: d */
    public boolean f27737d;

    /* renamed from: c */
    public int f27736c = Integer.MAX_VALUE;

    /* renamed from: f */
    public C8564ny[] f27739f = new C8564ny[8];

    /* renamed from: g */
    public int f27740g = 7;

    /* renamed from: h */
    public int f27741h = 0;

    /* renamed from: i */
    public int f27742i = 0;

    /* renamed from: e */
    public int f27738e = 4096;

    /* renamed from: b */
    public final boolean f27735b = true;

    public C8602oj(C13445tf tfVar) {
        this.f27734a = tfVar;
    }

    /* renamed from: a */
    public final int m42053a(int i) {
        int i2 = 0;
        if (i > 0) {
            int length = this.f27739f.length;
            while (true) {
                length--;
                if (length < this.f27740g || i <= 0) {
                    break;
                }
                C8564ny[] nyVarArr = this.f27739f;
                i -= nyVarArr[length].f27630c;
                this.f27742i -= nyVarArr[length].f27630c;
                this.f27741h--;
                i2++;
            }
            C8564ny[] nyVarArr2 = this.f27739f;
            int i3 = this.f27740g;
            System.arraycopy(nyVarArr2, i3 + 1, nyVarArr2, i3 + 1 + i2, this.f27741h);
            C8564ny[] nyVarArr3 = this.f27739f;
            int i4 = this.f27740g;
            Arrays.fill(nyVarArr3, i4 + 1, i4 + 1 + i2, (Object) null);
            this.f27740g += i2;
        }
        return i2;
    }

    /* renamed from: a */
    public final void m42054a() {
        Arrays.fill(this.f27739f, (Object) null);
        this.f27740g = this.f27739f.length - 1;
        this.f27741h = 0;
        this.f27742i = 0;
    }

    /* renamed from: a */
    public void m42052a(int i, int i2, int i3) {
        int i4;
        C13445tf tfVar;
        if (i < i2) {
            tfVar = this.f27734a;
            i4 = i | i3;
        } else {
            this.f27734a.writeByte(i3 | i2);
            i4 = i - i2;
            while (i4 >= 128) {
                this.f27734a.writeByte(128 | (i4 & 127));
                i4 >>>= 7;
            }
            tfVar = this.f27734a;
        }
        tfVar.writeByte(i4);
    }

    /* renamed from: a */
    public void m42051a(C3492bg bgVar) {
        C13445tf tfVar;
        int i = 0;
        if (this.f27735b) {
            if (C4379dS.f12839d != null) {
                long j = 0;
                for (int i2 = 0; i2 < bgVar.size(); i2++) {
                    j += C4379dS.f12838c[bgVar.getByte(i2) & 255];
                }
                if (((int) ((j + 7) >> 3)) < bgVar.size()) {
                    C13445tf tfVar2 = new C13445tf();
                    if (C4379dS.f12839d != null) {
                        long j2 = 0;
                        byte b = 0;
                        while (i < bgVar.size()) {
                            int i3 = bgVar.getByte(i) & 255;
                            int i4 = C4379dS.f12837b[i3];
                            byte b2 = C4379dS.f12838c[i3];
                            j2 = (j2 << b2) | i4;
                            int i5 = b + b2;
                            while (i5 >= 8) {
                                i5 = (i5 == 1 ? 1 : 0) - 8;
                                tfVar2.writeByte((int) (j2 >> i5));
                            }
                            i++;
                            b = i5;
                        }
                        if (b > 0) {
                            tfVar2.writeByte((int) ((j2 << (8 - b)) | (255 >>> b)));
                        }
                        bgVar = tfVar2.m26126k();
                        m42052a(bgVar.size(), 127, 128);
                        tfVar = this.f27734a;
                        if (tfVar == null) {
                            throw null;
                        }
                        bgVar.write(tfVar);
                    }
                    throw null;
                }
            } else {
                throw null;
            }
        }
        m42052a(bgVar.size(), 127, 0);
        tfVar = this.f27734a;
        if (tfVar == null) {
            throw null;
        }
        bgVar.write(tfVar);
    }

    /* renamed from: a */
    public final void m42050a(C8564ny nyVar) {
        int i = nyVar.f27630c;
        int i2 = this.f27738e;
        if (i > i2) {
            m42054a();
            return;
        }
        m42053a((this.f27742i + i) - i2);
        int i3 = this.f27741h + 1;
        C8564ny[] nyVarArr = this.f27739f;
        if (i3 > nyVarArr.length) {
            C8564ny[] nyVarArr2 = new C8564ny[nyVarArr.length * 2];
            System.arraycopy(nyVarArr, 0, nyVarArr2, nyVarArr.length, nyVarArr.length);
            this.f27740g = this.f27739f.length - 1;
            this.f27739f = nyVarArr2;
        }
        int i4 = this.f27740g;
        this.f27740g = i4 - 1;
        this.f27739f[i4] = nyVar;
        this.f27741h++;
        this.f27742i += i;
    }

    /* renamed from: a */
    public void m42049a(List<rl> list) {
        int i;
        int i2;
        if (this.f27737d) {
            int i3 = this.f27736c;
            if (i3 < this.f27738e) {
                m42052a(i3, 31, 32);
            }
            this.f27737d = false;
            this.f27736c = Integer.MAX_VALUE;
            m42052a(this.f27738e, 31, 32);
        }
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            C8564ny nyVar = (C8564ny) list.get(i4);
            C3492bg asciiLowercase = nyVar.f27628a.toAsciiLowercase();
            C3492bg bgVar = nyVar.f27629b;
            Integer num = C8603ok.f27744b.get(asciiLowercase);
            if (num != null) {
                i2 = num.intValue() + 1;
                if (i2 > 1 && i2 < 8) {
                    if (C8600oh.m42078a(C8603ok.f27743a[i2 - 1].f27629b, bgVar)) {
                        i = i2;
                    } else if (C8600oh.m42078a(C8603ok.f27743a[i2].f27629b, bgVar)) {
                        i2++;
                        i = i2;
                    }
                }
                i = i2;
                i2 = -1;
            } else {
                i2 = -1;
                i = -1;
            }
            if (i2 == -1) {
                int i5 = this.f27740g + 1;
                int length = this.f27739f.length;
                while (true) {
                    if (i5 >= length) {
                        break;
                    }
                    if (C8600oh.m42078a(this.f27739f[i5].f27628a, asciiLowercase)) {
                        if (C8600oh.m42078a(this.f27739f[i5].f27629b, bgVar)) {
                            i2 = C8603ok.f27743a.length + (i5 - this.f27740g);
                            break;
                        } else if (i == -1) {
                            i = (i5 - this.f27740g) + C8603ok.f27743a.length;
                        }
                    }
                    i5++;
                }
            }
            if (i2 != -1) {
                m42052a(i2, 127, 128);
            } else {
                if (i == -1) {
                    this.f27734a.writeByte(64);
                    m42051a(asciiLowercase);
                } else if (!asciiLowercase.startsWith(C8564ny.f27622d) || C8564ny.f27627i.equals(asciiLowercase)) {
                    m42052a(i, 63, 64);
                } else {
                    m42052a(i, 15, 0);
                    m42051a(bgVar);
                }
                m42051a(bgVar);
                m42050a(nyVar);
            }
        }
    }
}

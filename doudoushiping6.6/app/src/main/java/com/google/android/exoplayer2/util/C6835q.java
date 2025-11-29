package com.google.android.exoplayer2.util;

/* renamed from: com.google.android.exoplayer2.util.q */
/* loaded from: classes4.dex */
public final class C6835q {

    /* renamed from: a */
    public byte[] f22629a;

    /* renamed from: b */
    private int f22630b;

    /* renamed from: c */
    private int f22631c;

    /* renamed from: d */
    private int f22632d;

    public C6835q() {
    }

    public C6835q(byte[] bArr) {
        this(bArr, bArr.length);
    }

    public C6835q(byte[] bArr, int i) {
        this.f22629a = bArr;
        this.f22632d = i;
    }

    /* renamed from: a */
    public void m47625a(byte[] bArr) {
        m47624a(bArr, bArr.length);
    }

    /* renamed from: a */
    public void m47626a(C6836r rVar) {
        m47624a(rVar.f22633a, rVar.m47597c());
        m47628a(rVar.m47595d() * 8);
    }

    /* renamed from: a */
    public void m47624a(byte[] bArr, int i) {
        this.f22629a = bArr;
        this.f22630b = 0;
        this.f22631c = 0;
        this.f22632d = i;
    }

    /* renamed from: a */
    public int m47629a() {
        return ((this.f22632d - this.f22630b) * 8) - this.f22631c;
    }

    /* renamed from: b */
    public int m47622b() {
        return (this.f22630b * 8) + this.f22631c;
    }

    /* renamed from: c */
    public int m47619c() {
        C6808a.m47822b(this.f22631c == 0);
        return this.f22630b;
    }

    /* renamed from: a */
    public void m47628a(int i) {
        this.f22630b = i / 8;
        this.f22631c = i - (this.f22630b * 8);
        m47613g();
    }

    /* renamed from: d */
    public void m47617d() {
        int i = this.f22631c + 1;
        this.f22631c = i;
        if (i == 8) {
            this.f22631c = 0;
            this.f22630b++;
        }
        m47613g();
    }

    /* renamed from: b */
    public void m47621b(int i) {
        int i2 = i / 8;
        this.f22630b += i2;
        this.f22631c += i - (i2 * 8);
        int i3 = this.f22631c;
        if (i3 > 7) {
            this.f22630b++;
            this.f22631c = i3 - 8;
        }
        m47613g();
    }

    /* renamed from: e */
    public boolean m47615e() {
        boolean z = (this.f22629a[this.f22630b] & (128 >> this.f22631c)) != 0;
        m47617d();
        return z;
    }

    /* renamed from: c */
    public int m47618c(int i) {
        int i2;
        if (i == 0) {
            return 0;
        }
        this.f22631c += i;
        int i3 = 0;
        while (true) {
            i2 = this.f22631c;
            if (i2 <= 8) {
                break;
            }
            this.f22631c = i2 - 8;
            byte[] bArr = this.f22629a;
            int i4 = this.f22630b;
            this.f22630b = i4 + 1;
            i3 |= (bArr[i4] & 255) << this.f22631c;
        }
        byte[] bArr2 = this.f22629a;
        int i5 = this.f22630b;
        int i6 = ((-1) >>> (32 - i)) & (i3 | ((bArr2[i5] & 255) >> (8 - i2)));
        if (i2 == 8) {
            this.f22631c = 0;
            this.f22630b = i5 + 1;
        }
        m47613g();
        return i6;
    }

    /* renamed from: a */
    public void m47623a(byte[] bArr, int i, int i2) {
        int i3 = (i2 >> 3) + i;
        while (i < i3) {
            byte[] bArr2 = this.f22629a;
            int i4 = this.f22630b;
            this.f22630b = i4 + 1;
            byte b = bArr2[i4];
            int i5 = this.f22631c;
            bArr[i] = (byte) (b << i5);
            bArr[i] = (byte) (((255 & bArr2[this.f22630b]) >> (8 - i5)) | bArr[i]);
            i++;
        }
        int i6 = i2 & 7;
        if (i6 != 0) {
            bArr[i3] = (byte) (bArr[i3] & (255 >> i6));
            int i7 = this.f22631c;
            if (i7 + i6 > 8) {
                int i8 = bArr[i3];
                byte[] bArr3 = this.f22629a;
                int i9 = this.f22630b;
                this.f22630b = i9 + 1;
                bArr[i3] = (byte) (i8 | ((bArr3[i9] & 255) << i7));
                this.f22631c = i7 - 8;
            }
            this.f22631c += i6;
            byte[] bArr4 = this.f22629a;
            int i10 = this.f22630b;
            int i11 = this.f22631c;
            bArr[i3] = (byte) (((byte) (((bArr4[i10] & 255) >> (8 - i11)) << (8 - i6))) | bArr[i3]);
            if (i11 == 8) {
                this.f22631c = 0;
                this.f22630b = i10 + 1;
            }
            m47613g();
        }
    }

    /* renamed from: f */
    public void m47614f() {
        if (this.f22631c != 0) {
            this.f22631c = 0;
            this.f22630b++;
            m47613g();
        }
    }

    /* renamed from: b */
    public void m47620b(byte[] bArr, int i, int i2) {
        C6808a.m47822b(this.f22631c == 0);
        System.arraycopy(this.f22629a, this.f22630b, bArr, i, i2);
        this.f22630b += i2;
        m47613g();
    }

    /* renamed from: d */
    public void m47616d(int i) {
        C6808a.m47822b(this.f22631c == 0);
        this.f22630b += i;
        m47613g();
    }

    /* renamed from: a */
    public void m47627a(int i, int i2) {
        if (i2 < 32) {
            i &= (1 << i2) - 1;
        }
        int min = Math.min(8 - this.f22631c, i2);
        int i3 = this.f22631c;
        int i4 = (8 - i3) - min;
        byte[] bArr = this.f22629a;
        int i5 = this.f22630b;
        bArr[i5] = (byte) (((65280 >> i3) | ((1 << i4) - 1)) & bArr[i5]);
        int i6 = i2 - min;
        bArr[i5] = (byte) (((i >>> i6) << i4) | bArr[i5]);
        int i7 = i5 + 1;
        while (i6 > 8) {
            i7++;
            this.f22629a[i7] = (byte) (i >>> (i6 - 8));
            i6 -= 8;
        }
        int i8 = 8 - i6;
        byte[] bArr2 = this.f22629a;
        bArr2[i7] = (byte) (bArr2[i7] & ((1 << i8) - 1));
        bArr2[i7] = (byte) (((i & ((1 << i6) - 1)) << i8) | bArr2[i7]);
        m47621b(i2);
        m47613g();
    }

    /* renamed from: g */
    private void m47613g() {
        int i;
        int i2 = this.f22630b;
        C6808a.m47822b(i2 >= 0 && (i2 < (i = this.f22632d) || (i2 == i && this.f22631c == 0)));
    }
}

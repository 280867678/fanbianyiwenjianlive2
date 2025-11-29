package tencent.p774y6;

import androidx.recyclerview.widget.RecyclerView;
import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import tencent.p681v6.C5817h0;

/* renamed from: tencent.y6.a0 */
/* loaded from: classes.dex */
public final class ParsableBitArray {

    /* renamed from: a */
    public byte[] f26278a;

    /* renamed from: b */
    public int f26279b;

    /* renamed from: c */
    public int f26280c;

    /* renamed from: d */
    public int f26281d;

    public ParsableBitArray() {
        this.f26278a = C6958m0.f26350f;
    }

    /* renamed from: a */
    public final void m751a() {
        int i;
        int i2 = this.f26279b;
        C5817h0.m2426r(i2 >= 0 && (i2 < (i = this.f26281d) || (i2 == i && this.f26280c == 0)));
    }

    /* renamed from: b */
    public int m750b() {
        return ((this.f26281d - this.f26279b) * 8) - this.f26280c;
    }

    /* renamed from: c */
    public void m749c() {
        if (this.f26280c != 0) {
            this.f26280c = 0;
            this.f26279b++;
            m751a();
        }
    }

    /* renamed from: d */
    public int m748d() {
        C5817h0.m2426r(this.f26280c == 0);
        return this.f26279b;
    }

    /* renamed from: e */
    public int m747e() {
        return (this.f26279b * 8) + this.f26280c;
    }

    /* renamed from: f */
    public boolean m746f() {
        boolean z = (this.f26278a[this.f26279b] & (RecyclerView.AbstractC0155d0.FLAG_IGNORE >> this.f26280c)) != 0;
        m739m();
        return z;
    }

    /* renamed from: g */
    public int m745g(int i) {
        int i2;
        if (i == 0) {
            return 0;
        }
        this.f26280c += i;
        int i3 = 0;
        while (true) {
            i2 = this.f26280c;
            if (i2 <= 8) {
                break;
            }
            int i4 = i2 - 8;
            this.f26280c = i4;
            byte[] bArr = this.f26278a;
            int i5 = this.f26279b;
            this.f26279b = i5 + 1;
            i3 |= (bArr[i5] & 255) << i4;
        }
        byte[] bArr2 = this.f26278a;
        int i6 = this.f26279b;
        int i7 = ((-1) >>> (32 - i)) & (i3 | ((bArr2[i6] & 255) >> (8 - i2)));
        if (i2 == 8) {
            this.f26280c = 0;
            this.f26279b = i6 + 1;
        }
        m751a();
        return i7;
    }

    /* renamed from: h */
    public void m744h(byte[] bArr, int i, int i2) {
        int i3 = (i2 >> 3) + i;
        while (i < i3) {
            byte[] bArr2 = this.f26278a;
            int i4 = this.f26279b;
            int i5 = i4 + 1;
            this.f26279b = i5;
            byte b = bArr2[i4];
            int i6 = this.f26280c;
            bArr[i] = (byte) (b << i6);
            bArr[i] = (byte) (((255 & bArr2[i5]) >> (8 - i6)) | bArr[i]);
            i++;
        }
        int i7 = i2 & 7;
        if (i7 != 0) {
            bArr[i3] = (byte) (bArr[i3] & (NeuQuant.maxnetpos >> i7));
            int i8 = this.f26280c;
            if (i8 + i7 > 8) {
                int i9 = bArr[i3];
                byte[] bArr3 = this.f26278a;
                int i10 = this.f26279b;
                this.f26279b = i10 + 1;
                bArr[i3] = (byte) (i9 | ((bArr3[i10] & 255) << i8));
                this.f26280c = i8 - 8;
            }
            int i11 = this.f26280c + i7;
            this.f26280c = i11;
            byte[] bArr4 = this.f26278a;
            int i12 = this.f26279b;
            bArr[i3] = (byte) (((byte) (((255 & bArr4[i12]) >> (8 - i11)) << (8 - i7))) | bArr[i3]);
            if (i11 == 8) {
                this.f26280c = 0;
                this.f26279b = i12 + 1;
            }
            m751a();
        }
    }

    /* renamed from: i */
    public void m743i(byte[] bArr, int i, int i2) {
        C5817h0.m2426r(this.f26280c == 0);
        System.arraycopy(this.f26278a, this.f26279b, bArr, i, i2);
        this.f26279b += i2;
        m751a();
    }

    /* renamed from: j */
    public void m742j(byte[] bArr) {
        int length = bArr.length;
        this.f26278a = bArr;
        this.f26279b = 0;
        this.f26280c = 0;
        this.f26281d = length;
    }

    /* renamed from: k */
    public void m741k(byte[] bArr, int i) {
        this.f26278a = bArr;
        this.f26279b = 0;
        this.f26280c = 0;
        this.f26281d = i;
    }

    /* renamed from: l */
    public void m740l(int i) {
        int i2 = i / 8;
        this.f26279b = i2;
        this.f26280c = i - (i2 * 8);
        m751a();
    }

    /* renamed from: m */
    public void m739m() {
        int i = this.f26280c + 1;
        this.f26280c = i;
        if (i == 8) {
            this.f26280c = 0;
            this.f26279b++;
        }
        m751a();
    }

    /* renamed from: n */
    public void m738n(int i) {
        int i2 = i / 8;
        int i3 = this.f26279b + i2;
        this.f26279b = i3;
        int i4 = (i - (i2 * 8)) + this.f26280c;
        this.f26280c = i4;
        if (i4 > 7) {
            this.f26279b = i3 + 1;
            this.f26280c = i4 - 8;
        }
        m751a();
    }

    /* renamed from: o */
    public void m737o(int i) {
        C5817h0.m2426r(this.f26280c == 0);
        this.f26279b += i;
        m751a();
    }

    public ParsableBitArray(byte[] bArr) {
        int length = bArr.length;
        this.f26278a = bArr;
        this.f26281d = length;
    }

    public ParsableBitArray(byte[] bArr, int i) {
        this.f26278a = bArr;
        this.f26281d = i;
    }
}

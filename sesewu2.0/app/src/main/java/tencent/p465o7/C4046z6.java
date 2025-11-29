package tencent.p465o7;

import androidx.recyclerview.widget.RecyclerView;
import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import java.util.logging.Level;

/* compiled from: com.google.android.gms:play-services-measurement-base@@20.1.2 */
/* renamed from: tencent.o7.z6 */
/* loaded from: classes.dex */
public final class C4046z6 extends AbstractC3704c7 {

    /* renamed from: d */
    public final byte[] f16173d;

    /* renamed from: e */
    public final int f16174e;

    /* renamed from: f */
    public int f16175f;

    public C4046z6(byte[] bArr, int i, int i2) {
        super(null);
        int length = bArr.length;
        if (((length - i2) | i2) >= 0) {
            this.f16173d = bArr;
            this.f16175f = 0;
            this.f16174e = i2;
            return;
        }
        throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(length), 0, Integer.valueOf(i2)));
    }

    @Override // tencent.p465o7.AbstractC3704c7
    /* renamed from: c */
    public final void mo5481c(byte b) {
        try {
            byte[] bArr = this.f16173d;
            int i = this.f16175f;
            this.f16175f = i + 1;
            bArr[i] = b;
        } catch (IndexOutOfBoundsException e) {
            throw new C3674a7(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f16175f), Integer.valueOf(this.f16174e), 1), e);
        }
    }

    @Override // tencent.p465o7.AbstractC3704c7
    /* renamed from: d */
    public final void mo5480d(int i, boolean z) {
        mo5469o(i << 3);
        mo5481c(z ? (byte) 1 : (byte) 0);
    }

    @Override // tencent.p465o7.AbstractC3704c7
    /* renamed from: e */
    public final void mo5479e(int i, AbstractC4018x6 x6Var) {
        mo5469o((i << 3) | 2);
        mo5469o(x6Var.mo5563h());
        x6Var.mo5559m(this);
    }

    @Override // tencent.p465o7.AbstractC3704c7
    /* renamed from: f */
    public final void mo5478f(int i, int i2) {
        mo5469o((i << 3) | 5);
        mo5477g(i2);
    }

    @Override // tencent.p465o7.AbstractC3704c7
    /* renamed from: g */
    public final void mo5477g(int i) {
        try {
            byte[] bArr = this.f16173d;
            int i2 = this.f16175f;
            int i3 = i2 + 1;
            this.f16175f = i3;
            bArr[i2] = (byte) (i & NeuQuant.maxnetpos);
            int i4 = i3 + 1;
            this.f16175f = i4;
            bArr[i3] = (byte) ((i >> 8) & NeuQuant.maxnetpos);
            int i5 = i4 + 1;
            this.f16175f = i5;
            bArr[i4] = (byte) ((i >> 16) & NeuQuant.maxnetpos);
            this.f16175f = i5 + 1;
            bArr[i5] = (byte) ((i >> 24) & NeuQuant.maxnetpos);
        } catch (IndexOutOfBoundsException e) {
            throw new C3674a7(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f16175f), Integer.valueOf(this.f16174e), 1), e);
        }
    }

    @Override // tencent.p465o7.AbstractC3704c7
    /* renamed from: h */
    public final void mo5476h(int i, long j) {
        mo5469o((i << 3) | 1);
        mo5475i(j);
    }

    @Override // tencent.p465o7.AbstractC3704c7
    /* renamed from: i */
    public final void mo5475i(long j) {
        try {
            byte[] bArr = this.f16173d;
            int i = this.f16175f;
            int i2 = i + 1;
            this.f16175f = i2;
            bArr[i] = (byte) (((int) j) & NeuQuant.maxnetpos);
            int i3 = i2 + 1;
            this.f16175f = i3;
            bArr[i2] = (byte) (((int) (j >> 8)) & NeuQuant.maxnetpos);
            int i4 = i3 + 1;
            this.f16175f = i4;
            bArr[i3] = (byte) (((int) (j >> 16)) & NeuQuant.maxnetpos);
            int i5 = i4 + 1;
            this.f16175f = i5;
            bArr[i4] = (byte) (((int) (j >> 24)) & NeuQuant.maxnetpos);
            int i6 = i5 + 1;
            this.f16175f = i6;
            bArr[i5] = (byte) (((int) (j >> 32)) & NeuQuant.maxnetpos);
            int i7 = i6 + 1;
            this.f16175f = i7;
            bArr[i6] = (byte) (((int) (j >> 40)) & NeuQuant.maxnetpos);
            int i8 = i7 + 1;
            this.f16175f = i8;
            bArr[i7] = (byte) (((int) (j >> 48)) & NeuQuant.maxnetpos);
            this.f16175f = i8 + 1;
            bArr[i8] = (byte) (((int) (j >> 56)) & NeuQuant.maxnetpos);
        } catch (IndexOutOfBoundsException e) {
            throw new C3674a7(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f16175f), Integer.valueOf(this.f16174e), 1), e);
        }
    }

    @Override // tencent.p465o7.AbstractC3704c7
    /* renamed from: j */
    public final void mo5474j(int i, int i2) {
        mo5469o(i << 3);
        if (i2 >= 0) {
            mo5469o(i2);
        } else {
            mo5467q(i2);
        }
    }

    @Override // tencent.p465o7.AbstractC3704c7
    /* renamed from: k */
    public final void mo5473k(int i) {
        if (i >= 0) {
            mo5469o(i);
        } else {
            mo5467q(i);
        }
    }

    @Override // tencent.p465o7.AbstractC3704c7
    /* renamed from: l */
    public final void mo5472l(int i, String str) {
        mo5469o((i << 3) | 2);
        int i2 = this.f16175f;
        try {
            int a = AbstractC3704c7.m6319a(str.length() * 3);
            int a2 = AbstractC3704c7.m6319a(str.length());
            if (a2 == a) {
                int i3 = i2 + a2;
                this.f16175f = i3;
                int b = C3812ja.m6098b(str, this.f16173d, i3, this.f16174e - i3);
                this.f16175f = i2;
                mo5469o((b - i2) - a2);
                this.f16175f = b;
            } else {
                mo5469o(C3812ja.m6097c(str));
                byte[] bArr = this.f16173d;
                int i4 = this.f16175f;
                this.f16175f = C3812ja.m6098b(str, bArr, i4, this.f16174e - i4);
            }
        } catch (IndexOutOfBoundsException e) {
            throw new C3674a7(e);
        } catch (C3782ha e2) {
            this.f16175f = i2;
            AbstractC3704c7.f15582b.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e2);
            byte[] bytes = str.getBytes(C3675a8.f15512a);
            try {
                int length = bytes.length;
                mo5469o(length);
                m5464z(bytes, 0, length);
            } catch (IndexOutOfBoundsException e3) {
                throw new C3674a7(e3);
            }
        }
    }

    @Override // tencent.p465o7.AbstractC3704c7
    /* renamed from: m */
    public final void mo5471m(int i, int i2) {
        mo5469o((i << 3) | i2);
    }

    @Override // tencent.p465o7.AbstractC3704c7
    /* renamed from: n */
    public final void mo5470n(int i, int i2) {
        mo5469o(i << 3);
        mo5469o(i2);
    }

    @Override // tencent.p465o7.AbstractC3704c7
    /* renamed from: o */
    public final void mo5469o(int i) {
        while ((i & (-128)) != 0) {
            try {
                byte[] bArr = this.f16173d;
                int i2 = this.f16175f;
                this.f16175f = i2 + 1;
                bArr[i2] = (byte) ((i & 127) | RecyclerView.AbstractC0155d0.FLAG_IGNORE);
                i >>>= 7;
            } catch (IndexOutOfBoundsException e) {
                throw new C3674a7(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f16175f), Integer.valueOf(this.f16174e), 1), e);
            }
        }
        byte[] bArr2 = this.f16173d;
        int i3 = this.f16175f;
        this.f16175f = i3 + 1;
        bArr2[i3] = (byte) i;
    }

    @Override // tencent.p465o7.AbstractC3704c7
    /* renamed from: p */
    public final void mo5468p(int i, long j) {
        mo5469o(i << 3);
        mo5467q(j);
    }

    @Override // tencent.p465o7.AbstractC3704c7
    /* renamed from: q */
    public final void mo5467q(long j) {
        if (!AbstractC3704c7.f15583c || this.f16174e - this.f16175f < 10) {
            while ((j & (-128)) != 0) {
                try {
                    byte[] bArr = this.f16173d;
                    int i = this.f16175f;
                    this.f16175f = i + 1;
                    bArr[i] = (byte) ((((int) j) & 127) | RecyclerView.AbstractC0155d0.FLAG_IGNORE);
                    j >>>= 7;
                } catch (IndexOutOfBoundsException e) {
                    throw new C3674a7(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f16175f), Integer.valueOf(this.f16174e), 1), e);
                }
            }
            byte[] bArr2 = this.f16173d;
            int i2 = this.f16175f;
            this.f16175f = i2 + 1;
            bArr2[i2] = (byte) j;
            return;
        }
        while ((j & (-128)) != 0) {
            byte[] bArr3 = this.f16173d;
            int i3 = this.f16175f;
            this.f16175f = i3 + 1;
            C3737ea.f15636d.mo6294d(bArr3, C3737ea.f15639g + i3, (byte) ((((int) j) & 127) | RecyclerView.AbstractC0155d0.FLAG_IGNORE));
            j >>>= 7;
        }
        byte[] bArr4 = this.f16173d;
        int i4 = this.f16175f;
        this.f16175f = i4 + 1;
        C3737ea.f15636d.mo6294d(bArr4, C3737ea.f15639g + i4, (byte) j);
    }

    /* renamed from: x */
    public final int m5466x() {
        return this.f16174e - this.f16175f;
    }

    /* renamed from: y */
    public final void m5465y(byte[] bArr, int i, int i2) {
        try {
            System.arraycopy(bArr, 0, this.f16173d, this.f16175f, i2);
            this.f16175f += i2;
        } catch (IndexOutOfBoundsException e) {
            throw new C3674a7(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f16175f), Integer.valueOf(this.f16174e), Integer.valueOf(i2)), e);
        }
    }

    /* renamed from: z */
    public final void m5464z(byte[] bArr, int i, int i2) {
        m5465y(bArr, 0, i2);
    }
}

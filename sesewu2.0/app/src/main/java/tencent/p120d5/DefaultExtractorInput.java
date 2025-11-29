package tencent.p120d5;

import androidx.recyclerview.widget.RecyclerView;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import tencent.p712w6.DataReader;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.d5.d */
/* loaded from: classes.dex */
public final class DefaultExtractorInput implements ExtractorInput {

    /* renamed from: b */
    public final DataReader f7254b;

    /* renamed from: c */
    public final long f7255c;

    /* renamed from: d */
    public long f7256d;

    /* renamed from: f */
    public int f7258f;

    /* renamed from: g */
    public int f7259g;

    /* renamed from: e */
    public byte[] f7257e = new byte[65536];

    /* renamed from: a */
    public final byte[] f7253a = new byte[RecyclerView.AbstractC0155d0.FLAG_APPEARED_IN_PRE_LAYOUT];

    public DefaultExtractorInput(DataReader hVar, long j, long j2) {
        this.f7254b = hVar;
        this.f7256d = j;
        this.f7255c = j2;
    }

    @Override // tencent.p120d5.ExtractorInput
    /* renamed from: b */
    public long mo8343b() {
        return this.f7255c;
    }

    @Override // tencent.p120d5.ExtractorInput, tencent.p712w6.DataReader
    /* renamed from: c */
    public int mo225c(byte[] bArr, int i, int i2) {
        int i3 = this.f7259g;
        int i4 = 0;
        if (i3 != 0) {
            int min = Math.min(i3, i2);
            System.arraycopy(this.f7257e, 0, bArr, i, min);
            m9230x(min);
            i4 = min;
        }
        if (i4 == 0) {
            i4 = m9231w(bArr, i, i2, 0, true);
        }
        m9233u(i4);
        return i4;
    }

    @Override // tencent.p120d5.ExtractorInput
    /* renamed from: e */
    public int mo8342e(int i) {
        int min = Math.min(this.f7259g, i);
        m9230x(min);
        if (min == 0) {
            byte[] bArr = this.f7253a;
            min = m9231w(bArr, 0, Math.min(i, bArr.length), 0, true);
        }
        m9233u(min);
        return min;
    }

    @Override // tencent.p120d5.ExtractorInput
    /* renamed from: f */
    public boolean mo8341f(byte[] bArr, int i, int i2, boolean z) {
        int i3;
        int i4 = this.f7259g;
        if (i4 == 0) {
            i3 = 0;
        } else {
            i3 = Math.min(i4, i2);
            System.arraycopy(this.f7257e, 0, bArr, i, i3);
            m9230x(i3);
        }
        int i5 = i3;
        while (i5 < i2 && i5 != -1) {
            i5 = m9231w(bArr, i, i2, i5, z);
        }
        m9233u(i5);
        return i5 != -1;
    }

    @Override // tencent.p120d5.ExtractorInput
    /* renamed from: h */
    public int mo8340h(byte[] bArr, int i, int i2) {
        int i3;
        m9232v(i2);
        int i4 = this.f7259g;
        int i5 = this.f7258f;
        int i6 = i4 - i5;
        if (i6 == 0) {
            i3 = m9231w(this.f7257e, i5, i2, 0, true);
            if (i3 == -1) {
                return -1;
            }
            this.f7259g += i3;
        } else {
            i3 = Math.min(i2, i6);
        }
        System.arraycopy(this.f7257e, this.f7258f, bArr, i, i3);
        this.f7258f += i3;
        return i3;
    }

    @Override // tencent.p120d5.ExtractorInput
    /* renamed from: j */
    public void mo8339j() {
        this.f7258f = 0;
    }

    @Override // tencent.p120d5.ExtractorInput
    /* renamed from: k */
    public void mo8338k(int i) {
        int min = Math.min(this.f7259g, i);
        m9230x(min);
        int i2 = min;
        while (i2 < i && i2 != -1) {
            i2 = m9231w(this.f7253a, -i2, Math.min(i, this.f7253a.length + i2), i2, false);
        }
        m9233u(i2);
    }

    /* renamed from: l */
    public boolean m9234l(int i, boolean z) {
        m9232v(i);
        int i2 = this.f7259g - this.f7258f;
        while (i2 < i) {
            i2 = m9231w(this.f7257e, this.f7258f, i, i2, z);
            if (i2 == -1) {
                return false;
            }
            this.f7259g = this.f7258f + i2;
        }
        this.f7258f += i;
        return true;
    }

    @Override // tencent.p120d5.ExtractorInput
    /* renamed from: o */
    public boolean mo8337o(byte[] bArr, int i, int i2, boolean z) {
        if (!m9234l(i2, z)) {
            return false;
        }
        System.arraycopy(this.f7257e, this.f7258f - i2, bArr, i, i2);
        return true;
    }

    @Override // tencent.p120d5.ExtractorInput
    /* renamed from: p */
    public long mo8336p() {
        return this.f7256d + this.f7258f;
    }

    @Override // tencent.p120d5.ExtractorInput
    /* renamed from: r */
    public void mo8335r(byte[] bArr, int i, int i2) {
        mo8337o(bArr, i, i2, false);
    }

    @Override // tencent.p120d5.ExtractorInput
    public void readFully(byte[] bArr, int i, int i2) {
        mo8341f(bArr, i, i2, false);
    }

    @Override // tencent.p120d5.ExtractorInput
    /* renamed from: s */
    public void mo8334s(int i) {
        m9234l(i, false);
    }

    @Override // tencent.p120d5.ExtractorInput
    /* renamed from: t */
    public long mo8333t() {
        return this.f7256d;
    }

    /* renamed from: u */
    public final void m9233u(int i) {
        if (i != -1) {
            this.f7256d += i;
        }
    }

    /* renamed from: v */
    public final void m9232v(int i) {
        int i2 = this.f7258f + i;
        byte[] bArr = this.f7257e;
        if (i2 > bArr.length) {
            this.f7257e = Arrays.copyOf(this.f7257e, C6958m0.m620i(bArr.length * 2, 65536 + i2, i2 + 524288));
        }
    }

    /* renamed from: w */
    public final int m9231w(byte[] bArr, int i, int i2, int i3, boolean z) {
        if (!Thread.interrupted()) {
            int c = this.f7254b.mo225c(bArr, i + i3, i2 - i3);
            if (c != -1) {
                return i3 + c;
            }
            if (i3 == 0 && z) {
                return -1;
            }
            throw new EOFException();
        }
        throw new InterruptedIOException();
    }

    /* renamed from: x */
    public final void m9230x(int i) {
        int i2 = this.f7259g - i;
        this.f7259g = i2;
        this.f7258f = 0;
        byte[] bArr = this.f7257e;
        byte[] bArr2 = i2 < bArr.length - 524288 ? new byte[65536 + i2] : bArr;
        System.arraycopy(bArr, i, bArr2, 0, i2);
        this.f7257e = bArr2;
    }
}

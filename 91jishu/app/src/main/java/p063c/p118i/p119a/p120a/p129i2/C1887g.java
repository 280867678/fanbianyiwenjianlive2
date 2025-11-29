package p063c.p118i.p119a.p120a.p129i2;

import com.arialyy.aria.util.BufferedRandomAccessFile;
import com.google.android.exoplayer2.upstream.AbstractC4536k;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.i2.g */
/* loaded from: classes.dex */
public final class C1887g implements AbstractC1928k {

    /* renamed from: c */
    private final AbstractC4536k f8082c;

    /* renamed from: d */
    private final long f8083d;

    /* renamed from: e */
    private long f8084e;

    /* renamed from: g */
    private int f8086g;

    /* renamed from: h */
    private int f8087h;

    /* renamed from: f */
    private byte[] f8085f = new byte[BufferedRandomAccessFile.BuffSz_];

    /* renamed from: b */
    private final byte[] f8081b = new byte[4096];

    public C1887g(AbstractC4536k abstractC4536k, long j, long j2) {
        this.f8082c = abstractC4536k;
        this.f8084e = j;
        this.f8083d = j2;
    }

    /* renamed from: p */
    private void m19495p(int i) {
        if (i != -1) {
            this.f8084e += i;
        }
    }

    /* renamed from: q */
    private void m19494q(int i) {
        int i2 = this.f8086g + i;
        byte[] bArr = this.f8085f;
        if (i2 > bArr.length) {
            this.f8085f = Arrays.copyOf(this.f8085f, C2476p0.m17371q(bArr.length * 2, BufferedRandomAccessFile.BuffSz_ + i2, i2 + 524288));
        }
    }

    /* renamed from: r */
    private int m19493r(byte[] bArr, int i, int i2) {
        int i3 = this.f8087h;
        if (i3 == 0) {
            return 0;
        }
        int min = Math.min(i3, i2);
        System.arraycopy(this.f8085f, 0, bArr, i, min);
        m19489v(min);
        return min;
    }

    /* renamed from: s */
    private int m19492s(byte[] bArr, int i, int i2, int i3, boolean z) {
        if (!Thread.interrupted()) {
            int read = this.f8082c.read(bArr, i + i3, i2 - i3);
            if (read != -1) {
                return i3 + read;
            }
            if (i3 == 0 && z) {
                return -1;
            }
            throw new EOFException();
        }
        throw new InterruptedIOException();
    }

    /* renamed from: t */
    private int m19491t(int i) {
        int min = Math.min(this.f8087h, i);
        m19489v(min);
        return min;
    }

    /* renamed from: v */
    private void m19489v(int i) {
        int i2 = this.f8087h - i;
        this.f8087h = i2;
        this.f8086g = 0;
        byte[] bArr = this.f8085f;
        byte[] bArr2 = i2 < bArr.length - 524288 ? new byte[BufferedRandomAccessFile.BuffSz_ + i2] : bArr;
        System.arraycopy(bArr, i, bArr2, 0, i2);
        this.f8085f = bArr2;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1928k
    /* renamed from: b */
    public long mo18899b() {
        return this.f8083d;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1928k
    /* renamed from: c */
    public boolean mo18898c(byte[] bArr, int i, int i2, boolean z) {
        int m19493r = m19493r(bArr, i, i2);
        while (m19493r < i2 && m19493r != -1) {
            m19493r = m19492s(bArr, i, i2, m19493r, z);
        }
        m19495p(m19493r);
        return m19493r != -1;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1928k
    /* renamed from: e */
    public boolean mo18897e(byte[] bArr, int i, int i2, boolean z) {
        if (!mo18890m(i2, z)) {
            return false;
        }
        System.arraycopy(this.f8085f, this.f8086g - i2, bArr, i, i2);
        return true;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1928k
    /* renamed from: f */
    public long mo18896f() {
        return this.f8084e + this.f8086g;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1928k
    /* renamed from: g */
    public void mo18895g(int i) {
        mo18890m(i, false);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1928k
    public long getPosition() {
        return this.f8084e;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1928k
    /* renamed from: h */
    public int mo18894h(int i) {
        int m19491t = m19491t(i);
        if (m19491t == 0) {
            byte[] bArr = this.f8081b;
            m19491t = m19492s(bArr, 0, Math.min(i, bArr.length), 0, true);
        }
        m19495p(m19491t);
        return m19491t;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1928k
    /* renamed from: i */
    public int mo18893i(byte[] bArr, int i, int i2) {
        int min;
        m19494q(i2);
        int i3 = this.f8087h;
        int i4 = this.f8086g;
        int i5 = i3 - i4;
        if (i5 == 0) {
            min = m19492s(this.f8085f, i4, i2, 0, true);
            if (min == -1) {
                return -1;
            }
            this.f8087h += min;
        } else {
            min = Math.min(i2, i5);
        }
        System.arraycopy(this.f8085f, this.f8086g, bArr, i, min);
        this.f8086g += min;
        return min;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1928k
    /* renamed from: k */
    public void mo18892k() {
        this.f8086g = 0;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1928k
    /* renamed from: l */
    public void mo18891l(int i) {
        m19490u(i, false);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1928k
    /* renamed from: m */
    public boolean mo18890m(int i, boolean z) {
        m19494q(i);
        int i2 = this.f8087h - this.f8086g;
        while (i2 < i) {
            i2 = m19492s(this.f8085f, this.f8086g, i, i2, z);
            if (i2 == -1) {
                return false;
            }
            this.f8087h = this.f8086g + i2;
        }
        this.f8086g += i;
        return true;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1928k
    /* renamed from: o */
    public void mo18889o(byte[] bArr, int i, int i2) {
        mo18897e(bArr, i, i2, false);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1928k, com.google.android.exoplayer2.upstream.AbstractC4536k
    public int read(byte[] bArr, int i, int i2) {
        int m19493r = m19493r(bArr, i, i2);
        if (m19493r == 0) {
            m19493r = m19492s(bArr, i, i2, 0, true);
        }
        m19495p(m19493r);
        return m19493r;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1928k
    public void readFully(byte[] bArr, int i, int i2) {
        mo18898c(bArr, i, i2, false);
    }

    /* renamed from: u */
    public boolean m19490u(int i, boolean z) {
        int m19491t = m19491t(i);
        while (m19491t < i && m19491t != -1) {
            m19491t = m19492s(this.f8081b, -m19491t, Math.min(i, this.f8081b.length + m19491t), m19491t, z);
        }
        m19495p(m19491t);
        return m19491t != -1;
    }
}

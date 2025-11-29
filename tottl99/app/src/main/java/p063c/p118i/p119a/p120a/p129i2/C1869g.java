package p063c.p118i.p119a.p120a.p129i2;

import com.arialyy.aria.util.BufferedRandomAccessFile;
import com.google.android.exoplayer2.upstream.AbstractC4514k;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.i2.g */
/* loaded from: classes.dex */
public final class C1869g implements AbstractC1910k {

    /* renamed from: c */
    private final AbstractC4514k f8076c;

    /* renamed from: d */
    private final long f8077d;

    /* renamed from: e */
    private long f8078e;

    /* renamed from: g */
    private int f8080g;

    /* renamed from: h */
    private int f8081h;

    /* renamed from: f */
    private byte[] f8079f = new byte[BufferedRandomAccessFile.BuffSz_];

    /* renamed from: b */
    private final byte[] f8075b = new byte[4096];

    public C1869g(AbstractC4514k abstractC4514k, long j, long j2) {
        this.f8076c = abstractC4514k;
        this.f8078e = j;
        this.f8077d = j2;
    }

    /* renamed from: p */
    private void m8956p(int i) {
        if (i != -1) {
            this.f8078e += i;
        }
    }

    /* renamed from: q */
    private void m8957q(int i) {
        int i2 = this.f8080g + i;
        byte[] bArr = this.f8079f;
        if (i2 > bArr.length) {
            this.f8079f = Arrays.copyOf(this.f8079f, C2458p0.m11978q(bArr.length * 2, BufferedRandomAccessFile.BuffSz_ + i2, i2 + 524288));
        }
    }

    /* renamed from: r */
    private int m8958r(byte[] bArr, int i, int i2) {
        int i3 = this.f8081h;
        if (i3 == 0) {
            return 0;
        }
        int min = Math.min(i3, i2);
        System.arraycopy(this.f8079f, 0, bArr, i, min);
        m8961v(min);
        return min;
    }

    /* renamed from: s */
    private int m8959s(byte[] bArr, int i, int i2, int i3, boolean z) {
        if (!Thread.interrupted()) {
            int read = this.f8076c.read(bArr, i + i3, i2 - i3);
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
    private int m8960t(int i) {
        int min = Math.min(this.f8081h, i);
        m8961v(min);
        return min;
    }

    /* renamed from: v */
    private void m8961v(int i) {
        int i2 = this.f8081h - i;
        this.f8081h = i2;
        this.f8080g = 0;
        byte[] bArr = this.f8079f;
        byte[] bArr2 = i2 < bArr.length - 524288 ? new byte[BufferedRandomAccessFile.BuffSz_ + i2] : bArr;
        System.arraycopy(bArr, i, bArr2, 0, i2);
        this.f8079f = bArr2;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1910k
    /* renamed from: b */
    public long mo7642b() {
        return this.f8077d;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1910k
    /* renamed from: c */
    public boolean mo7643c(byte[] bArr, int i, int i2, boolean z) {
        int m8958r = m8958r(bArr, i, i2);
        while (m8958r < i2 && m8958r != -1) {
            m8958r = m8959s(bArr, i, i2, m8958r, z);
        }
        m8956p(m8958r);
        return m8958r != -1;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1910k
    /* renamed from: e */
    public boolean mo7644e(byte[] bArr, int i, int i2, boolean z) {
        if (!mo7652m(i2, z)) {
            return false;
        }
        System.arraycopy(this.f8079f, this.f8080g - i2, bArr, i, i2);
        return true;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1910k
    /* renamed from: f */
    public long mo7645f() {
        return this.f8078e + this.f8080g;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1910k
    /* renamed from: g */
    public void mo7646g(int i) {
        mo7652m(i, false);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1910k
    public long getPosition() {
        return this.f8078e;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1910k
    /* renamed from: h */
    public int mo7648h(int i) {
        int m8960t = m8960t(i);
        if (m8960t == 0) {
            byte[] bArr = this.f8075b;
            m8960t = m8959s(bArr, 0, Math.min(i, bArr.length), 0, true);
        }
        m8956p(m8960t);
        return m8960t;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1910k
    /* renamed from: i */
    public int mo7649i(byte[] bArr, int i, int i2) {
        int min;
        m8957q(i2);
        int i3 = this.f8081h;
        int i4 = this.f8080g;
        int i5 = i3 - i4;
        if (i5 == 0) {
            min = m8959s(this.f8079f, i4, i2, 0, true);
            if (min == -1) {
                return -1;
            }
            this.f8081h += min;
        } else {
            min = Math.min(i2, i5);
        }
        System.arraycopy(this.f8079f, this.f8080g, bArr, i, min);
        this.f8080g += min;
        return min;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1910k
    /* renamed from: k */
    public void mo7650k() {
        this.f8080g = 0;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1910k
    /* renamed from: l */
    public void mo7651l(int i) {
        mo7655u(i, false);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1910k
    /* renamed from: m */
    public boolean mo7652m(int i, boolean z) {
        m8957q(i);
        int i2 = this.f8081h - this.f8080g;
        while (i2 < i) {
            i2 = m8959s(this.f8079f, this.f8080g, i, i2, z);
            if (i2 == -1) {
                return false;
            }
            this.f8081h = this.f8080g + i2;
        }
        this.f8080g += i;
        return true;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1910k
    /* renamed from: o */
    public void mo7653o(byte[] bArr, int i, int i2) {
        mo7644e(bArr, i, i2, false);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1910k, com.google.android.exoplayer2.upstream.AbstractC4514k
    public int read(byte[] bArr, int i, int i2) {
        int m8958r = m8958r(bArr, i, i2);
        if (m8958r == 0) {
            m8958r = m8959s(bArr, i, i2, 0, true);
        }
        m8956p(m8958r);
        return m8958r;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1910k
    public void readFully(byte[] bArr, int i, int i2) {
        mo7643c(bArr, i, i2, false);
    }

    /* renamed from: u */
    public boolean mo7655u(int i, boolean z) {
        int m8960t = m8960t(i);
        while (m8960t < i && m8960t != -1) {
            m8960t = m8959s(this.f8075b, -m8960t, Math.min(i, this.f8075b.length + m8960t), m8960t, z);
        }
        m8956p(m8960t);
        return m8960t != -1;
    }
}

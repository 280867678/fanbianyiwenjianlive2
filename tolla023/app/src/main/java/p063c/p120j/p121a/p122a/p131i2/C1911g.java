package p063c.p120j.p121a.p122a.p131i2;

import com.arialyy.aria.util.BufferedRandomAccessFile;
import com.google.android.exoplayer2.upstream.AbstractC4609k;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.i2.g */
/* loaded from: classes.dex */
public final class C1911g implements AbstractC1952k {

    /* renamed from: c */
    private final AbstractC4609k f8110c;

    /* renamed from: d */
    private final long f8111d;

    /* renamed from: e */
    private long f8112e;

    /* renamed from: g */
    private int f8114g;

    /* renamed from: h */
    private int f8115h;

    /* renamed from: f */
    private byte[] f8113f = new byte[BufferedRandomAccessFile.BuffSz_];

    /* renamed from: b */
    private final byte[] f8109b = new byte[4096];

    public C1911g(AbstractC4609k abstractC4609k, long j, long j2) {
        this.f8110c = abstractC4609k;
        this.f8112e = j;
        this.f8111d = j2;
    }

    /* renamed from: p */
    private void m20502p(int i) {
        if (i != -1) {
            this.f8112e += i;
        }
    }

    /* renamed from: q */
    private void m20501q(int i) {
        int i2 = this.f8114g + i;
        byte[] bArr = this.f8113f;
        if (i2 > bArr.length) {
            this.f8113f = Arrays.copyOf(this.f8113f, C2500p0.m18378q(bArr.length * 2, BufferedRandomAccessFile.BuffSz_ + i2, i2 + 524288));
        }
    }

    /* renamed from: r */
    private int m20500r(byte[] bArr, int i, int i2) {
        int i3 = this.f8115h;
        if (i3 == 0) {
            return 0;
        }
        int min = Math.min(i3, i2);
        System.arraycopy(this.f8113f, 0, bArr, i, min);
        m20496v(min);
        return min;
    }

    /* renamed from: s */
    private int m20499s(byte[] bArr, int i, int i2, int i3, boolean z) {
        if (!Thread.interrupted()) {
            int read = this.f8110c.read(bArr, i + i3, i2 - i3);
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
    private int m20498t(int i) {
        int min = Math.min(this.f8115h, i);
        m20496v(min);
        return min;
    }

    /* renamed from: v */
    private void m20496v(int i) {
        int i2 = this.f8115h - i;
        this.f8115h = i2;
        this.f8114g = 0;
        byte[] bArr = this.f8113f;
        byte[] bArr2 = i2 < bArr.length - 524288 ? new byte[BufferedRandomAccessFile.BuffSz_ + i2] : bArr;
        System.arraycopy(bArr, i, bArr2, 0, i2);
        this.f8113f = bArr2;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1952k
    /* renamed from: b */
    public long mo19906b() {
        return this.f8111d;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1952k
    /* renamed from: c */
    public boolean mo19905c(byte[] bArr, int i, int i2, boolean z) {
        int m20500r = m20500r(bArr, i, i2);
        while (m20500r < i2 && m20500r != -1) {
            m20500r = m20499s(bArr, i, i2, m20500r, z);
        }
        m20502p(m20500r);
        return m20500r != -1;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1952k
    /* renamed from: e */
    public boolean mo19904e(byte[] bArr, int i, int i2, boolean z) {
        if (!mo19897m(i2, z)) {
            return false;
        }
        System.arraycopy(this.f8113f, this.f8114g - i2, bArr, i, i2);
        return true;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1952k
    /* renamed from: f */
    public long mo19903f() {
        return this.f8112e + this.f8114g;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1952k
    /* renamed from: g */
    public void mo19902g(int i) {
        mo19897m(i, false);
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1952k
    public long getPosition() {
        return this.f8112e;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1952k
    /* renamed from: h */
    public int mo19901h(int i) {
        int m20498t = m20498t(i);
        if (m20498t == 0) {
            byte[] bArr = this.f8109b;
            m20498t = m20499s(bArr, 0, Math.min(i, bArr.length), 0, true);
        }
        m20502p(m20498t);
        return m20498t;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1952k
    /* renamed from: i */
    public int mo19900i(byte[] bArr, int i, int i2) {
        int min;
        m20501q(i2);
        int i3 = this.f8115h;
        int i4 = this.f8114g;
        int i5 = i3 - i4;
        if (i5 == 0) {
            min = m20499s(this.f8113f, i4, i2, 0, true);
            if (min == -1) {
                return -1;
            }
            this.f8115h += min;
        } else {
            min = Math.min(i2, i5);
        }
        System.arraycopy(this.f8113f, this.f8114g, bArr, i, min);
        this.f8114g += min;
        return min;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1952k
    /* renamed from: k */
    public void mo19899k() {
        this.f8114g = 0;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1952k
    /* renamed from: l */
    public void mo19898l(int i) {
        m20497u(i, false);
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1952k
    /* renamed from: m */
    public boolean mo19897m(int i, boolean z) {
        m20501q(i);
        int i2 = this.f8115h - this.f8114g;
        while (i2 < i) {
            i2 = m20499s(this.f8113f, this.f8114g, i, i2, z);
            if (i2 == -1) {
                return false;
            }
            this.f8115h = this.f8114g + i2;
        }
        this.f8114g += i;
        return true;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1952k
    /* renamed from: o */
    public void mo19896o(byte[] bArr, int i, int i2) {
        mo19904e(bArr, i, i2, false);
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1952k, com.google.android.exoplayer2.upstream.AbstractC4609k
    public int read(byte[] bArr, int i, int i2) {
        int m20500r = m20500r(bArr, i, i2);
        if (m20500r == 0) {
            m20500r = m20499s(bArr, i, i2, 0, true);
        }
        m20502p(m20500r);
        return m20500r;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1952k
    public void readFully(byte[] bArr, int i, int i2) {
        mo19905c(bArr, i, i2, false);
    }

    /* renamed from: u */
    public boolean m20497u(int i, boolean z) {
        int m20498t = m20498t(i);
        while (m20498t < i && m20498t != -1) {
            m20498t = m20499s(this.f8109b, -m20498t, Math.min(i, this.f8109b.length + m20498t), m20498t, z);
        }
        m20502p(m20498t);
        return m20498t != -1;
    }
}

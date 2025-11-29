package p451h.p452k0.p465n;

import java.io.Closeable;
import java.io.IOException;
import java.util.Random;
import p426f.p440x.p442c.C7603l;
import p466i.AbstractC7953g;
import p466i.C7949f;
import p466i.C7955i;

/* renamed from: h.k0.n.h */
/* loaded from: classes2.dex */
public final class C7887h implements Closeable {

    /* renamed from: a */
    private final C7949f f30968a = new C7949f();

    /* renamed from: b */
    private final C7949f f30969b;

    /* renamed from: c */
    private boolean f30970c;

    /* renamed from: d */
    private C7870a f30971d;

    /* renamed from: e */
    private final byte[] f30972e;

    /* renamed from: f */
    private final C7949f.C7950a f30973f;

    /* renamed from: g */
    private final boolean f30974g;

    /* renamed from: h */
    private final AbstractC7953g f30975h;

    /* renamed from: i */
    private final Random f30976i;

    /* renamed from: j */
    private final boolean f30977j;

    /* renamed from: k */
    private final boolean f30978k;

    /* renamed from: l */
    private final long f30979l;

    public C7887h(boolean z, AbstractC7953g abstractC7953g, Random random, boolean z2, boolean z3, long j) {
        C7603l.m1980e(abstractC7953g, "sink");
        C7603l.m1980e(random, "random");
        this.f30974g = z;
        this.f30975h = abstractC7953g;
        this.f30976i = random;
        this.f30977j = z2;
        this.f30978k = z3;
        this.f30979l = j;
        this.f30969b = abstractC7953g.mo553e();
        C7949f.C7950a c7950a = null;
        this.f30972e = z ? new byte[4] : null;
        this.f30973f = z ? new C7949f.C7950a() : c7950a;
    }

    /* renamed from: d */
    private final void m912d(int i, C7955i c7955i) {
        if (!this.f30970c) {
            int m635s = c7955i.m635s();
            if (!(((long) m635s) <= 125)) {
                throw new IllegalArgumentException("Payload size must be less than or equal to 125".toString());
            }
            this.f30969b.writeByte(i | 128);
            if (this.f30974g) {
                this.f30969b.writeByte(m635s | 128);
                Random random = this.f30976i;
                byte[] bArr = this.f30972e;
                C7603l.m1982c(bArr);
                random.nextBytes(bArr);
                this.f30969b.write(this.f30972e);
                if (m635s > 0) {
                    long m666d0 = this.f30969b.m666d0();
                    this.f30969b.mo563w(c7955i);
                    C7949f c7949f = this.f30969b;
                    C7949f.C7950a c7950a = this.f30973f;
                    C7603l.m1982c(c7950a);
                    c7949f.m676Q(c7950a);
                    this.f30973f.m646n(m666d0);
                    C7884f.f30951a.m928b(this.f30973f, this.f30972e);
                    this.f30973f.close();
                }
            } else {
                this.f30969b.writeByte(m635s);
                this.f30969b.mo563w(c7955i);
            }
            this.f30975h.flush();
            return;
        }
        throw new IOException("closed");
    }

    /* renamed from: D */
    public final void m915D(C7955i c7955i) {
        C7603l.m1980e(c7955i, "payload");
        m912d(9, c7955i);
    }

    /* renamed from: E */
    public final void m914E(C7955i c7955i) {
        C7603l.m1980e(c7955i, "payload");
        m912d(10, c7955i);
    }

    /* renamed from: b */
    public final void m913b(int i, C7955i c7955i) {
        C7955i c7955i2 = C7955i.f31121a;
        if (i != 0 || c7955i != null) {
            if (i != 0) {
                C7884f.f30951a.m927c(i);
            }
            C7949f c7949f = new C7949f();
            c7949f.writeShort(i);
            if (c7955i != null) {
                c7949f.mo563w(c7955i);
            }
            c7955i2 = c7949f.mo544t();
        }
        try {
            m912d(8, c7955i2);
        } finally {
            this.f30970c = true;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        C7870a c7870a = this.f30971d;
        if (c7870a != null) {
            c7870a.close();
        }
    }

    /* renamed from: n */
    public final void m911n(int i, C7955i c7955i) {
        C7603l.m1980e(c7955i, "data");
        if (!this.f30970c) {
            this.f30968a.mo563w(c7955i);
            int i2 = 128;
            int i3 = i | 128;
            if (this.f30977j && c7955i.m635s() >= this.f30979l) {
                C7870a c7870a = this.f30971d;
                if (c7870a == null) {
                    c7870a = new C7870a(this.f30978k);
                    this.f30971d = c7870a;
                }
                c7870a.m963b(this.f30968a);
                i3 |= 64;
            }
            long m666d0 = this.f30968a.m666d0();
            this.f30969b.writeByte(i3);
            if (!this.f30974g) {
                i2 = 0;
            }
            if (m666d0 <= 125) {
                this.f30969b.writeByte(((int) m666d0) | i2);
            } else if (m666d0 <= 65535) {
                this.f30969b.writeByte(i2 | 126);
                this.f30969b.writeShort((int) m666d0);
            } else {
                this.f30969b.writeByte(i2 | 127);
                this.f30969b.m655o0(m666d0);
            }
            if (this.f30974g) {
                Random random = this.f30976i;
                byte[] bArr = this.f30972e;
                C7603l.m1982c(bArr);
                random.nextBytes(bArr);
                this.f30969b.write(this.f30972e);
                if (m666d0 > 0) {
                    C7949f c7949f = this.f30968a;
                    C7949f.C7950a c7950a = this.f30973f;
                    C7603l.m1982c(c7950a);
                    c7949f.m676Q(c7950a);
                    this.f30973f.m646n(0L);
                    C7884f.f30951a.m928b(this.f30973f, this.f30972e);
                    this.f30973f.close();
                }
            }
            this.f30969b.mo566q(this.f30968a, m666d0);
            this.f30975h.mo569g();
            return;
        }
        throw new IOException("closed");
    }
}

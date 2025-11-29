package p451h.p452k0.p465n;

import java.io.Closeable;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import p426f.p440x.p442c.C7603l;
import p451h.p452k0.C7687b;
import p466i.AbstractC7954h;
import p466i.C7949f;
import p466i.C7955i;

/* renamed from: h.k0.n.g */
/* loaded from: classes2.dex */
public final class C7885g implements Closeable {

    /* renamed from: a */
    private boolean f30952a;

    /* renamed from: b */
    private int f30953b;

    /* renamed from: c */
    private long f30954c;

    /* renamed from: d */
    private boolean f30955d;

    /* renamed from: e */
    private boolean f30956e;

    /* renamed from: f */
    private boolean f30957f;

    /* renamed from: g */
    private final C7949f f30958g = new C7949f();

    /* renamed from: h */
    private final C7949f f30959h = new C7949f();

    /* renamed from: i */
    private C7872c f30960i;

    /* renamed from: j */
    private final byte[] f30961j;

    /* renamed from: k */
    private final C7949f.C7950a f30962k;

    /* renamed from: l */
    private final boolean f30963l;

    /* renamed from: m */
    private final AbstractC7954h f30964m;

    /* renamed from: n */
    private final AbstractC7886a f30965n;

    /* renamed from: o */
    private final boolean f30966o;

    /* renamed from: p */
    private final boolean f30967p;

    /* renamed from: h.k0.n.g$a */
    /* loaded from: classes2.dex */
    public interface AbstractC7886a {
        /* renamed from: b */
        void mo920b(C7955i c7955i);

        /* renamed from: c */
        void mo919c(String str);

        /* renamed from: d */
        void mo918d(C7955i c7955i);

        /* renamed from: f */
        void mo917f(C7955i c7955i);

        /* renamed from: g */
        void mo916g(int i, String str);
    }

    public C7885g(boolean z, AbstractC7954h abstractC7954h, AbstractC7886a abstractC7886a, boolean z2, boolean z3) {
        C7603l.m1980e(abstractC7954h, "source");
        C7603l.m1980e(abstractC7886a, "frameCallback");
        this.f30963l = z;
        this.f30964m = abstractC7954h;
        this.f30965n = abstractC7886a;
        this.f30966o = z2;
        this.f30967p = z3;
        C7949f.C7950a c7950a = null;
        this.f30961j = z ? null : new byte[4];
        this.f30962k = !z ? new C7949f.C7950a() : c7950a;
    }

    /* renamed from: D */
    private final void m926D() {
        while (!this.f30952a) {
            long j = this.f30954c;
            if (j > 0) {
                this.f30964m.mo549j(this.f30959h, j);
                if (!this.f30963l) {
                    C7949f c7949f = this.f30959h;
                    C7949f.C7950a c7950a = this.f30962k;
                    C7603l.m1982c(c7950a);
                    c7949f.m676Q(c7950a);
                    this.f30962k.m646n(this.f30959h.m666d0() - this.f30954c);
                    C7884f c7884f = C7884f.f30951a;
                    C7949f.C7950a c7950a2 = this.f30962k;
                    byte[] bArr = this.f30961j;
                    C7603l.m1982c(bArr);
                    c7884f.m928b(c7950a2, bArr);
                    this.f30962k.close();
                }
            }
            if (this.f30955d) {
                return;
            }
            m924F();
            if (this.f30953b != 0) {
                throw new ProtocolException("Expected continuation opcode. Got: " + C7687b.m1629M(this.f30953b));
            }
        }
        throw new IOException("closed");
    }

    /* renamed from: E */
    private final void m925E() {
        int i = this.f30953b;
        if (i != 1 && i != 2) {
            throw new ProtocolException("Unknown opcode: " + C7687b.m1629M(i));
        }
        m926D();
        if (this.f30957f) {
            C7872c c7872c = this.f30960i;
            if (c7872c == null) {
                c7872c = new C7872c(this.f30967p);
                this.f30960i = c7872c;
            }
            c7872c.m960b(this.f30959h);
        }
        if (i == 1) {
            this.f30965n.mo919c(this.f30959h.m671a0());
        } else {
            this.f30965n.mo920b(this.f30959h.mo544t());
        }
    }

    /* renamed from: F */
    private final void m924F() {
        while (!this.f30952a) {
            m921n();
            if (!this.f30956e) {
                return;
            }
            m922d();
        }
    }

    /* renamed from: d */
    private final void m922d() {
        String str;
        long j = this.f30954c;
        if (j > 0) {
            this.f30964m.mo549j(this.f30958g, j);
            if (!this.f30963l) {
                C7949f c7949f = this.f30958g;
                C7949f.C7950a c7950a = this.f30962k;
                C7603l.m1982c(c7950a);
                c7949f.m676Q(c7950a);
                this.f30962k.m646n(0L);
                C7884f c7884f = C7884f.f30951a;
                C7949f.C7950a c7950a2 = this.f30962k;
                byte[] bArr = this.f30961j;
                C7603l.m1982c(bArr);
                c7884f.m928b(c7950a2, bArr);
                this.f30962k.close();
            }
        }
        switch (this.f30953b) {
            case 8:
                short s = 1005;
                long m666d0 = this.f30958g.m666d0();
                if (m666d0 == 1) {
                    throw new ProtocolException("Malformed close payload length of 1.");
                }
                if (m666d0 != 0) {
                    s = this.f30958g.readShort();
                    str = this.f30958g.m671a0();
                    String m929a = C7884f.f30951a.m929a(s);
                    if (m929a != null) {
                        throw new ProtocolException(m929a);
                    }
                } else {
                    str = "";
                }
                this.f30965n.mo916g(s, str);
                this.f30952a = true;
                return;
            case 9:
                this.f30965n.mo918d(this.f30958g.mo544t());
                return;
            case 10:
                this.f30965n.mo917f(this.f30958g.mo544t());
                return;
            default:
                throw new ProtocolException("Unknown control opcode: " + C7687b.m1629M(this.f30953b));
        }
    }

    /* renamed from: n */
    private final void m921n() {
        boolean z;
        if (!this.f30952a) {
            long mo616h = this.f30964m.mo552f().mo616h();
            this.f30964m.mo552f().mo622b();
            try {
                int m1616b = C7687b.m1616b(this.f30964m.readByte(), 255);
                this.f30964m.mo552f().mo617g(mo616h, TimeUnit.NANOSECONDS);
                int i = m1616b & 15;
                this.f30953b = i;
                boolean z2 = false;
                boolean z3 = (m1616b & 128) != 0;
                this.f30955d = z3;
                boolean z4 = (m1616b & 8) != 0;
                this.f30956e = z4;
                if (z4 && !z3) {
                    throw new ProtocolException("Control frames must be final.");
                }
                boolean z5 = (m1616b & 64) != 0;
                if (i == 1 || i == 2) {
                    if (!z5) {
                        z = false;
                    } else if (!this.f30966o) {
                        throw new ProtocolException("Unexpected rsv1 flag");
                    } else {
                        z = true;
                    }
                    this.f30957f = z;
                } else if (z5) {
                    throw new ProtocolException("Unexpected rsv1 flag");
                }
                if ((m1616b & 32) != 0) {
                    throw new ProtocolException("Unexpected rsv2 flag");
                }
                if ((m1616b & 16) != 0) {
                    throw new ProtocolException("Unexpected rsv3 flag");
                }
                int m1616b2 = C7687b.m1616b(this.f30964m.readByte(), 255);
                if ((m1616b2 & 128) != 0) {
                    z2 = true;
                }
                if (z2 == this.f30963l) {
                    throw new ProtocolException(this.f30963l ? "Server-sent frames must not be masked." : "Client-sent frames must be masked.");
                }
                long j = m1616b2 & 127;
                this.f30954c = j;
                if (j == 126) {
                    this.f30954c = C7687b.m1615c(this.f30964m.readShort(), 65535);
                } else if (j == 127) {
                    long readLong = this.f30964m.readLong();
                    this.f30954c = readLong;
                    if (readLong < 0) {
                        throw new ProtocolException("Frame length 0x" + C7687b.m1628N(this.f30954c) + " > 0x7FFFFFFFFFFFFFFF");
                    }
                }
                if (this.f30956e && this.f30954c > 125) {
                    throw new ProtocolException("Control frame must be less than 125B.");
                }
                if (!z2) {
                    return;
                }
                AbstractC7954h abstractC7954h = this.f30964m;
                byte[] bArr = this.f30961j;
                C7603l.m1982c(bArr);
                abstractC7954h.readFully(bArr);
                return;
            } catch (Throwable th) {
                this.f30964m.mo552f().mo617g(mo616h, TimeUnit.NANOSECONDS);
                throw th;
            }
        }
        throw new IOException("closed");
    }

    /* renamed from: b */
    public final void m923b() {
        m921n();
        if (this.f30956e) {
            m922d();
        } else {
            m925E();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        C7872c c7872c = this.f30960i;
        if (c7872c != null) {
            c7872c.close();
        }
    }
}

package p466i;

import java.nio.ByteBuffer;
import p426f.p440x.p442c.C7603l;

/* renamed from: i.v */
/* loaded from: classes2.dex */
public final class C7970v implements AbstractC7953g {

    /* renamed from: a */
    public final C7949f f31149a = new C7949f();

    /* renamed from: b */
    public boolean f31150b;

    /* renamed from: c */
    public final AbstractC7932a0 f31151c;

    public C7970v(AbstractC7932a0 abstractC7932a0) {
        C7603l.m1980e(abstractC7932a0, "sink");
        this.f31151c = abstractC7932a0;
    }

    @Override // p466i.AbstractC7932a0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f31150b) {
            return;
        }
        Throwable th = null;
        try {
            if (this.f31149a.m666d0() > 0) {
                AbstractC7932a0 abstractC7932a0 = this.f31151c;
                C7949f c7949f = this.f31149a;
                abstractC7932a0.mo566q(c7949f, c7949f.m666d0());
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            this.f31151c.close();
        } catch (Throwable th3) {
            if (th == null) {
                th = th3;
            }
        }
        this.f31150b = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // p466i.AbstractC7953g
    /* renamed from: e */
    public C7949f mo553e() {
        return this.f31149a;
    }

    @Override // p466i.AbstractC7932a0
    /* renamed from: f */
    public C7942d0 mo570f() {
        return this.f31151c.mo570f();
    }

    @Override // p466i.AbstractC7953g, p466i.AbstractC7932a0, java.io.Flushable
    public void flush() {
        if (!this.f31150b) {
            if (this.f31149a.m666d0() > 0) {
                AbstractC7932a0 abstractC7932a0 = this.f31151c;
                C7949f c7949f = this.f31149a;
                abstractC7932a0.mo566q(c7949f, c7949f.m666d0());
            }
            this.f31151c.flush();
            return;
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // p466i.AbstractC7953g
    /* renamed from: g */
    public AbstractC7953g mo569g() {
        if (!this.f31150b) {
            long m666d0 = this.f31149a.m666d0();
            if (m666d0 > 0) {
                this.f31151c.mo566q(this.f31149a, m666d0);
            }
            return this;
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f31150b;
    }

    @Override // p466i.AbstractC7953g
    /* renamed from: k */
    public AbstractC7953g mo568k() {
        if (!this.f31150b) {
            long m689D = this.f31149a.m689D();
            if (m689D > 0) {
                this.f31151c.mo566q(this.f31149a, m689D);
            }
            return this;
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // p466i.AbstractC7953g
    /* renamed from: o */
    public AbstractC7953g mo567o(String str) {
        C7603l.m1980e(str, "string");
        if (!this.f31150b) {
            this.f31149a.mo567o(str);
            return mo568k();
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // p466i.AbstractC7932a0
    /* renamed from: q */
    public void mo566q(C7949f c7949f, long j) {
        C7603l.m1980e(c7949f, "source");
        if (!this.f31150b) {
            this.f31149a.mo566q(c7949f, j);
            mo568k();
            return;
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // p466i.AbstractC7953g
    /* renamed from: r */
    public long mo565r(AbstractC7936c0 abstractC7936c0) {
        C7603l.m1980e(abstractC7936c0, "source");
        long j = 0;
        while (true) {
            long mo352c = abstractC7936c0.mo352c(this.f31149a, 8192);
            if (mo352c == -1) {
                return j;
            }
            j += mo352c;
            mo568k();
        }
    }

    @Override // p466i.AbstractC7953g
    /* renamed from: s */
    public AbstractC7953g mo564s(long j) {
        if (!this.f31150b) {
            this.f31149a.mo564s(j);
            return mo568k();
        }
        throw new IllegalStateException("closed".toString());
    }

    public String toString() {
        return "buffer(" + this.f31151c + ')';
    }

    @Override // p466i.AbstractC7953g
    /* renamed from: w */
    public AbstractC7953g mo563w(C7955i c7955i) {
        C7603l.m1980e(c7955i, "byteString");
        if (!this.f31150b) {
            this.f31149a.mo563w(c7955i);
            return mo568k();
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) {
        C7603l.m1980e(byteBuffer, "source");
        if (!this.f31150b) {
            int write = this.f31149a.write(byteBuffer);
            mo568k();
            return write;
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // p466i.AbstractC7953g
    public AbstractC7953g write(byte[] bArr) {
        C7603l.m1980e(bArr, "source");
        if (!this.f31150b) {
            this.f31149a.write(bArr);
            return mo568k();
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // p466i.AbstractC7953g
    public AbstractC7953g write(byte[] bArr, int i, int i2) {
        C7603l.m1980e(bArr, "source");
        if (!this.f31150b) {
            this.f31149a.write(bArr, i, i2);
            return mo568k();
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // p466i.AbstractC7953g
    public AbstractC7953g writeByte(int i) {
        if (!this.f31150b) {
            this.f31149a.writeByte(i);
            return mo568k();
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // p466i.AbstractC7953g
    public AbstractC7953g writeInt(int i) {
        if (!this.f31150b) {
            this.f31149a.writeInt(i);
            return mo568k();
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // p466i.AbstractC7953g
    public AbstractC7953g writeShort(int i) {
        if (!this.f31150b) {
            this.f31149a.writeShort(i);
            return mo568k();
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // p466i.AbstractC7953g
    /* renamed from: z */
    public AbstractC7953g mo562z(long j) {
        if (!this.f31150b) {
            this.f31149a.mo562z(j);
            return mo568k();
        }
        throw new IllegalStateException("closed".toString());
    }
}

package p460i;

import java.nio.ByteBuffer;
import p421f.p435x.p437c.C7261l;

/* renamed from: i.u */
/* loaded from: classes2.dex */
public final class C7603u implements AbstractC7587g {

    /* renamed from: a */
    public final C7584f f30277a = new C7584f();

    /* renamed from: b */
    public boolean f30278b;

    /* renamed from: c */
    public final AbstractC7610z f30279c;

    public C7603u(AbstractC7610z abstractC7610z) {
        C7261l.m1863e(abstractC7610z, "sink");
        this.f30279c = abstractC7610z;
    }

    @Override // p460i.AbstractC7610z, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f30278b) {
            return;
        }
        Throwable th = null;
        try {
            if (this.f30277a.m626X() > 0) {
                AbstractC7610z abstractC7610z = this.f30279c;
                C7584f c7584f = this.f30277a;
                abstractC7610z.mo484o(c7584f, c7584f.m626X());
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            this.f30279c.close();
        } catch (Throwable th3) {
            if (th == null) {
                th = th3;
            }
        }
        this.f30278b = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // p460i.AbstractC7587g
    /* renamed from: e */
    public C7584f mo523e() {
        return this.f30277a;
    }

    @Override // p460i.AbstractC7610z
    /* renamed from: f */
    public C7572c0 mo485f() {
        return this.f30279c.mo485f();
    }

    @Override // p460i.AbstractC7587g, p460i.AbstractC7610z, java.io.Flushable
    public void flush() {
        if (!this.f30278b) {
            if (this.f30277a.m626X() > 0) {
                AbstractC7610z abstractC7610z = this.f30279c;
                C7584f c7584f = this.f30277a;
                abstractC7610z.mo484o(c7584f, c7584f.m626X());
            }
            this.f30279c.flush();
            return;
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // p460i.AbstractC7587g
    /* renamed from: i */
    public AbstractC7587g mo535i() {
        if (!this.f30278b) {
            long m643B = this.f30277a.m643B();
            if (m643B > 0) {
                this.f30279c.mo484o(this.f30277a, m643B);
            }
            return this;
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f30278b;
    }

    @Override // p460i.AbstractC7587g
    /* renamed from: m */
    public AbstractC7587g mo534m(String str) {
        C7261l.m1863e(str, "string");
        if (!this.f30278b) {
            this.f30277a.mo534m(str);
            return mo535i();
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // p460i.AbstractC7610z
    /* renamed from: o */
    public void mo484o(C7584f c7584f, long j) {
        C7261l.m1863e(c7584f, "source");
        if (!this.f30278b) {
            this.f30277a.mo484o(c7584f, j);
            mo535i();
            return;
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // p460i.AbstractC7587g
    /* renamed from: p */
    public long mo533p(AbstractC7570b0 abstractC7570b0) {
        C7261l.m1863e(abstractC7570b0, "source");
        long j = 0;
        while (true) {
            long mo320c = abstractC7570b0.mo320c(this.f30277a, 8192);
            if (mo320c == -1) {
                return j;
            }
            j += mo320c;
            mo535i();
        }
    }

    @Override // p460i.AbstractC7587g
    /* renamed from: q */
    public AbstractC7587g mo532q(long j) {
        if (!this.f30278b) {
            this.f30277a.mo532q(j);
            return mo535i();
        }
        throw new IllegalStateException("closed".toString());
    }

    public String toString() {
        return "buffer(" + this.f30279c + ')';
    }

    @Override // p460i.AbstractC7587g
    /* renamed from: u */
    public AbstractC7587g mo531u(C7589i c7589i) {
        C7261l.m1863e(c7589i, "byteString");
        if (!this.f30278b) {
            this.f30277a.mo531u(c7589i);
            return mo535i();
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) {
        C7261l.m1863e(byteBuffer, "source");
        if (!this.f30278b) {
            int write = this.f30277a.write(byteBuffer);
            mo535i();
            return write;
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // p460i.AbstractC7587g
    public AbstractC7587g write(byte[] bArr) {
        C7261l.m1863e(bArr, "source");
        if (!this.f30278b) {
            this.f30277a.write(bArr);
            return mo535i();
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // p460i.AbstractC7587g
    public AbstractC7587g write(byte[] bArr, int i, int i2) {
        C7261l.m1863e(bArr, "source");
        if (!this.f30278b) {
            this.f30277a.write(bArr, i, i2);
            return mo535i();
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // p460i.AbstractC7587g
    public AbstractC7587g writeByte(int i) {
        if (!this.f30278b) {
            this.f30277a.writeByte(i);
            return mo535i();
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // p460i.AbstractC7587g
    public AbstractC7587g writeInt(int i) {
        if (!this.f30278b) {
            this.f30277a.writeInt(i);
            return mo535i();
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // p460i.AbstractC7587g
    public AbstractC7587g writeShort(int i) {
        if (!this.f30278b) {
            this.f30277a.writeShort(i);
            return mo535i();
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // p460i.AbstractC7587g
    /* renamed from: x */
    public AbstractC7587g mo530x(long j) {
        if (!this.f30278b) {
            this.f30277a.mo530x(j);
            return mo535i();
        }
        throw new IllegalStateException("closed".toString());
    }
}

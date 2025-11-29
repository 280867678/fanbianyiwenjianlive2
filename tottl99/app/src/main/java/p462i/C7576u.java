package p462i;

import java.nio.ByteBuffer;
import p423f.p437x.p439c.C7234l;

/* renamed from: i.u */
/* loaded from: classes2.dex */
public final class C7576u implements AbstractC7560g {

    /* renamed from: a */
    public final C7557f f27428a = new C7557f();

    /* renamed from: b */
    public boolean f27429b;

    /* renamed from: c */
    public final AbstractC7583z f27430c;

    public C7576u(AbstractC7583z abstractC7583z) {
        C7234l.m30617e(abstractC7583z, "sink");
        this.f27430c = abstractC7583z;
    }

    @Override // p462i.AbstractC7583z, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f27429b) {
            return;
        }
        Throwable th = null;
        try {
            if (this.f27428a.mo25987X() > 0) {
                AbstractC7583z abstractC7583z = this.f27430c;
                C7557f c7557f = this.f27428a;
                abstractC7583z.mo25384o(c7557f, c7557f.mo25987X());
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            this.f27430c.close();
        } catch (Throwable th3) {
            if (th == null) {
                th = th3;
            }
        }
        this.f27429b = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // p462i.AbstractC7560g
    /* renamed from: e */
    public C7557f mo25998e() {
        return this.f27428a;
    }

    @Override // p462i.AbstractC7583z
    /* renamed from: f */
    public C7545c0 mo25551f() {
        return this.f27430c.mo25551f();
    }

    @Override // p462i.AbstractC7560g, p462i.AbstractC7583z, java.io.Flushable
    public void flush() {
        if (!this.f27429b) {
            if (this.f27428a.mo25987X() > 0) {
                AbstractC7583z abstractC7583z = this.f27430c;
                C7557f c7557f = this.f27428a;
                abstractC7583z.mo25384o(c7557f, c7557f.mo25987X());
            }
            this.f27430c.flush();
            return;
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // p462i.AbstractC7560g
    /* renamed from: i */
    public AbstractC7560g mo26007i() {
        if (!this.f27429b) {
            long mo25970B = this.f27428a.mo25970B();
            if (mo25970B > 0) {
                this.f27430c.mo25384o(this.f27428a, mo25970B);
            }
            return this;
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f27429b;
    }

    @Override // p462i.AbstractC7560g
    /* renamed from: m */
    public AbstractC7560g mo26015m(String str) {
        C7234l.m30617e(str, "string");
        if (!this.f27429b) {
            this.f27428a.mo26015m(str);
            return mo26007i();
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // p462i.AbstractC7583z
    /* renamed from: o */
    public void mo25384o(C7557f c7557f, long j) {
        C7234l.m30617e(c7557f, "source");
        if (!this.f27429b) {
            this.f27428a.mo25384o(c7557f, j);
            mo26007i();
            return;
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // p462i.AbstractC7560g
    /* renamed from: p */
    public long mo26019p(AbstractC7543b0 abstractC7543b0) {
        C7234l.m30617e(abstractC7543b0, "source");
        long j = 0;
        while (true) {
            long mo25333c = abstractC7543b0.mo25333c(this.f27428a, 8192);
            if (mo25333c == -1) {
                return j;
            }
            j += mo25333c;
            mo26007i();
        }
    }

    @Override // p462i.AbstractC7560g
    /* renamed from: q */
    public AbstractC7560g mo26020q(long j) {
        if (!this.f27429b) {
            this.f27428a.mo26020q(j);
            return mo26007i();
        }
        throw new IllegalStateException("closed".toString());
    }

    public String toString() {
        return "buffer(" + this.f27430c + ')';
    }

    @Override // p462i.AbstractC7560g
    /* renamed from: u */
    public AbstractC7560g mo26030u(C7562i c7562i) {
        C7234l.m30617e(c7562i, "byteString");
        if (!this.f27429b) {
            this.f27428a.mo26030u(c7562i);
            return mo26007i();
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) {
        C7234l.m30617e(byteBuffer, "source");
        if (!this.f27429b) {
            int write = this.f27428a.write(byteBuffer);
            mo26007i();
            return write;
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // p462i.AbstractC7560g
    public AbstractC7560g write(byte[] bArr) {
        C7234l.m30617e(bArr, "source");
        if (!this.f27429b) {
            this.f27428a.write(bArr);
            return mo26007i();
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // p462i.AbstractC7560g
    public AbstractC7560g write(byte[] bArr, int i, int i2) {
        C7234l.m30617e(bArr, "source");
        if (!this.f27429b) {
            this.f27428a.write(bArr, i, i2);
            return mo26007i();
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // p462i.AbstractC7560g
    public AbstractC7560g writeByte(int i) {
        if (!this.f27429b) {
            this.f27428a.writeByte(i);
            return mo26007i();
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // p462i.AbstractC7560g
    public AbstractC7560g writeInt(int i) {
        if (!this.f27429b) {
            this.f27428a.writeInt(i);
            return mo26007i();
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // p462i.AbstractC7560g
    public AbstractC7560g writeShort(int i) {
        if (!this.f27429b) {
            this.f27428a.writeShort(i);
            return mo26007i();
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // p462i.AbstractC7560g
    /* renamed from: x */
    public AbstractC7560g mo26039x(long j) {
        if (!this.f27429b) {
            this.f27428a.mo26039x(j);
            return mo26007i();
        }
        throw new IllegalStateException("closed".toString());
    }
}

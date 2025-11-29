package f;

import b.a.a.a.a;
import d.j.b.d;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class r implements f {

    /* renamed from: b  reason: collision with root package name */
    public final e f3462b = new e();

    /* renamed from: c  reason: collision with root package name */
    public boolean f3463c;

    /* renamed from: d  reason: collision with root package name */
    public final w f3464d;

    public r(w wVar) {
        d.d(wVar, "sink");
        this.f3464d = wVar;
    }

    @Override // f.f
    public e a() {
        return this.f3462b;
    }

    @Override // f.w
    public z b() {
        return this.f3464d.b();
    }

    @Override // f.f
    public f c(byte[] bArr) {
        d.d(bArr, "source");
        if (!this.f3463c) {
            this.f3462b.K(bArr);
            y();
            return this;
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // f.w, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (!this.f3463c) {
            Throwable th = null;
            try {
                e eVar = this.f3462b;
                long j = eVar.f3436c;
                if (j > 0) {
                    this.f3464d.d(eVar, j);
                }
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                this.f3464d.close();
            } catch (Throwable th3) {
                th = th3;
                if (th == null) {
                }
            }
            this.f3463c = true;
            if (th != null) {
                throw th;
            }
        }
    }

    @Override // f.w
    public void d(e eVar, long j) {
        d.d(eVar, "source");
        if (!this.f3463c) {
            this.f3462b.d(eVar, j);
            y();
            return;
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // f.f
    public f e(h hVar) {
        d.d(hVar, "byteString");
        if (!this.f3463c) {
            this.f3462b.J(hVar);
            y();
            return this;
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // f.f
    public f f(long j) {
        if (!this.f3463c) {
            this.f3462b.f(j);
            return y();
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // f.f, f.w, java.io.Flushable
    public void flush() {
        if (!this.f3463c) {
            e eVar = this.f3462b;
            long j = eVar.f3436c;
            if (j > 0) {
                this.f3464d.d(eVar, j);
            }
            this.f3464d.flush();
            return;
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f3463c;
    }

    @Override // f.f
    public f l(int i) {
        if (!this.f3463c) {
            this.f3462b.Q(i);
            y();
            return this;
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // f.f
    public f n(int i) {
        if (!this.f3463c) {
            this.f3462b.P(i);
            y();
            return this;
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // f.f
    public f q(String str) {
        d.d(str, "string");
        if (!this.f3463c) {
            this.f3462b.R(str);
            y();
            return this;
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // f.f
    public f s(int i) {
        if (!this.f3463c) {
            this.f3462b.N(i);
            y();
            return this;
        }
        throw new IllegalStateException("closed".toString());
    }

    public String toString() {
        StringBuilder i = a.i("buffer(");
        i.append(this.f3464d);
        i.append(')');
        return i.toString();
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) {
        d.d(byteBuffer, "source");
        if (!this.f3463c) {
            int write = this.f3462b.write(byteBuffer);
            y();
            return write;
        }
        throw new IllegalStateException("closed".toString());
    }

    public f y() {
        int i;
        if (!this.f3463c) {
            e eVar = this.f3462b;
            long j = eVar.f3436c;
            if (j == 0) {
                j = 0;
            } else {
                t tVar = eVar.f3435b;
                d.b(tVar);
                t tVar2 = tVar.f3474g;
                d.b(tVar2);
                if (tVar2.f3470c < 8192 && tVar2.f3472e) {
                    j -= i - tVar2.f3469b;
                }
            }
            if (j > 0) {
                this.f3464d.d(this.f3462b, j);
            }
            return this;
        }
        throw new IllegalStateException("closed".toString());
    }
}

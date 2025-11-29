package tencent.p704vt;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Objects;
import tencent.p583s1.outline;
import tencent.p704vt.Okio;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: tencent.vt.s */
/* loaded from: classes.dex */
public final class RealBufferedSink implements BufferedSink {

    /* renamed from: a */
    public final C5969f f22817a = new C5969f();

    /* renamed from: b */
    public final Sink f22818b;

    /* renamed from: c */
    public boolean f22819c;

    public RealBufferedSink(Sink xVar) {
        Objects.requireNonNull(xVar, "sink == null");
        this.f22818b = xVar;
    }

    @Override // tencent.p704vt.BufferedSink
    /* renamed from: G */
    public BufferedSink mo2090G(ByteString iVar) {
        if (!this.f22819c) {
            this.f22817a.m2115v0(iVar);
            mo2089I();
            return this;
        }
        throw new IllegalStateException("closed");
    }

    @Override // tencent.p704vt.BufferedSink
    /* renamed from: I */
    public BufferedSink mo2089I() {
        if (!this.f22819c) {
            long s = this.f22817a.m2119s();
            if (s > 0) {
                this.f22818b.mo2042i(this.f22817a, s);
            }
            return this;
        }
        throw new IllegalStateException("closed");
    }

    @Override // tencent.p704vt.BufferedSink
    /* renamed from: b0 */
    public BufferedSink mo2088b0(String str) {
        if (!this.f22819c) {
            this.f22817a.m2133E0(str);
            return mo2089I();
        }
        throw new IllegalStateException("closed");
    }

    @Override // tencent.p704vt.BufferedSink
    /* renamed from: c */
    public C5969f mo2075c() {
        return this.f22817a;
    }

    @Override // tencent.p704vt.BufferedSink
    /* renamed from: c0 */
    public BufferedSink mo2087c0(long j) {
        if (!this.f22819c) {
            this.f22817a.mo2087c0(j);
            mo2089I();
            return this;
        }
        throw new IllegalStateException("closed");
    }

    @Override // tencent.p704vt.Sink, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (!this.f22819c) {
            Throwable th = null;
            try {
                C5969f fVar = this.f22817a;
                long j = fVar.f22791b;
                if (j > 0) {
                    this.f22818b.mo2042i(fVar, j);
                }
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                this.f22818b.close();
            } catch (Throwable th3) {
                th = th3;
                if (th == null) {
                }
            }
            this.f22819c = true;
            if (th != null) {
                Charset charset = C5965a0.f22780a;
                throw th;
            }
        }
    }

    @Override // tencent.p704vt.Sink
    /* renamed from: d */
    public Timeout mo2043d() {
        return this.f22818b.mo2043d();
    }

    @Override // tencent.p704vt.BufferedSink, tencent.p704vt.Sink, java.io.Flushable
    public void flush() {
        if (!this.f22819c) {
            C5969f fVar = this.f22817a;
            long j = fVar.f22791b;
            if (j > 0) {
                this.f22818b.mo2042i(fVar, j);
            }
            this.f22818b.flush();
            return;
        }
        throw new IllegalStateException("closed");
    }

    @Override // tencent.p704vt.Sink
    /* renamed from: i */
    public void mo2042i(C5969f fVar, long j) {
        if (!this.f22819c) {
            this.f22817a.mo2042i(fVar, j);
            mo2089I();
            return;
        }
        throw new IllegalStateException("closed");
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f22819c;
    }

    @Override // tencent.p704vt.BufferedSink
    /* renamed from: k */
    public long mo2086k(AbstractC5977y yVar) {
        long j = 0;
        while (true) {
            long L = ((Okio.C5972b) yVar).mo2041L(this.f22817a, IjkMediaMeta.AV_CH_TOP_FRONT_CENTER);
            if (L == -1) {
                return j;
            }
            j += L;
            mo2089I();
        }
    }

    @Override // tencent.p704vt.BufferedSink
    /* renamed from: l */
    public BufferedSink mo2085l(long j) {
        if (!this.f22819c) {
            this.f22817a.mo2085l(j);
            return mo2089I();
        }
        throw new IllegalStateException("closed");
    }

    public String toString() {
        StringBuilder T = outline.m3646T("buffer(");
        T.append(this.f22818b);
        T.append(")");
        return T.toString();
    }

    @Override // tencent.p704vt.BufferedSink
    public BufferedSink write(byte[] bArr) {
        if (!this.f22819c) {
            this.f22817a.m2114w0(bArr);
            mo2089I();
            return this;
        }
        throw new IllegalStateException("closed");
    }

    @Override // tencent.p704vt.BufferedSink
    public BufferedSink writeByte(int i) {
        if (!this.f22819c) {
            this.f22817a.m2112y0(i);
            mo2089I();
            return this;
        }
        throw new IllegalStateException("closed");
    }

    @Override // tencent.p704vt.BufferedSink
    public BufferedSink writeInt(int i) {
        if (!this.f22819c) {
            this.f22817a.m2136B0(i);
            mo2089I();
            return this;
        }
        throw new IllegalStateException("closed");
    }

    @Override // tencent.p704vt.BufferedSink
    public BufferedSink writeShort(int i) {
        if (!this.f22819c) {
            this.f22817a.m2135C0(i);
            mo2089I();
            return this;
        }
        throw new IllegalStateException("closed");
    }

    @Override // tencent.p704vt.BufferedSink
    public BufferedSink write(byte[] bArr, int i, int i2) {
        if (!this.f22819c) {
            this.f22817a.m2113x0(bArr, i, i2);
            mo2089I();
            return this;
        }
        throw new IllegalStateException("closed");
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) {
        if (!this.f22819c) {
            int write = this.f22817a.write(byteBuffer);
            mo2089I();
            return write;
        }
        throw new IllegalStateException("closed");
    }
}

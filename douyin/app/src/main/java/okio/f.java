package okio;

import java.io.IOException;
import java.util.zip.Deflater;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* compiled from: DeflaterSink.java */
/* loaded from: classes2.dex */
public final class f implements w {
    private final d o0;
    private final Deflater p0;
    private boolean q0;

    public f(w wVar, Deflater deflater) {
        this(o.a(wVar), deflater);
    }

    @IgnoreJRERequirement
    private void a(boolean z) throws IOException {
        t e;
        int i;
        c c2 = this.o0.c();
        while (true) {
            e = c2.e(1);
            if (z) {
                Deflater deflater = this.p0;
                byte[] bArr = e.f10583a;
                int i2 = e.f10585c;
                i = deflater.deflate(bArr, i2, 8192 - i2, 2);
            } else {
                Deflater deflater2 = this.p0;
                byte[] bArr2 = e.f10583a;
                int i3 = e.f10585c;
                i = deflater2.deflate(bArr2, i3, 8192 - i3);
            }
            if (i > 0) {
                e.f10585c += i;
                c2.p0 += i;
                this.o0.e();
            } else if (this.p0.needsInput()) {
                break;
            }
        }
        if (e.f10584b == e.f10585c) {
            c2.o0 = e.b();
            u.a(e);
        }
    }

    @Override // okio.w
    public void b(c cVar, long j) throws IOException {
        a0.a(cVar.p0, 0L, j);
        while (j > 0) {
            t tVar = cVar.o0;
            int min = (int) Math.min(j, tVar.f10585c - tVar.f10584b);
            this.p0.setInput(tVar.f10583a, tVar.f10584b, min);
            a(false);
            long j2 = min;
            cVar.p0 -= j2;
            tVar.f10584b += min;
            if (tVar.f10584b == tVar.f10585c) {
                cVar.o0 = tVar.b();
                u.a(tVar);
            }
            j -= j2;
        }
    }

    @Override // okio.w, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.q0) {
            Throwable th = null;
            try {
                b();
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                this.p0.end();
            } catch (Throwable th3) {
                th = th3;
                if (th == null) {
                }
            }
            try {
                this.o0.close();
            } catch (Throwable th4) {
                th = th4;
                if (th == null) {
                }
            }
            this.q0 = true;
            if (th != null) {
                a0.a(th);
            }
        }
    }

    @Override // okio.w, java.io.Flushable
    public void flush() throws IOException {
        a(true);
        this.o0.flush();
    }

    public String toString() {
        return "DeflaterSink(" + this.o0 + ")";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public f(d dVar, Deflater deflater) {
        if (dVar == null) {
            throw new IllegalArgumentException("source == null");
        } else if (deflater != null) {
            this.o0 = dVar;
            this.p0 = deflater;
        } else {
            throw new IllegalArgumentException("inflater == null");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b() throws IOException {
        this.p0.finish();
        a(false);
    }

    @Override // okio.w
    public y a() {
        return this.o0.a();
    }
}

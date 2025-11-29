package h;

import java.io.IOException;
import java.util.zip.Deflater;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* compiled from: DeflaterSink.java */
/* loaded from: classes.dex */
public final class g implements x {

    /* renamed from: a  reason: collision with root package name */
    private final d f12483a;

    /* renamed from: b  reason: collision with root package name */
    private final Deflater f12484b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f12485c;

    public g(x xVar, Deflater deflater) {
        this(p.a(xVar), deflater);
    }

    @IgnoreJRERequirement
    private void a(boolean z) throws IOException {
        u e2;
        int i2;
        c a2 = this.f12483a.a();
        while (true) {
            e2 = a2.e(1);
            if (z) {
                Deflater deflater = this.f12484b;
                byte[] bArr = e2.f12541a;
                int i3 = e2.f12543c;
                i2 = deflater.deflate(bArr, i3, 8192 - i3, 2);
            } else {
                Deflater deflater2 = this.f12484b;
                byte[] bArr2 = e2.f12541a;
                int i4 = e2.f12543c;
                i2 = deflater2.deflate(bArr2, i4, 8192 - i4);
            }
            if (i2 > 0) {
                e2.f12543c += i2;
                a2.f12468b += i2;
                this.f12483a.c();
            } else if (this.f12484b.needsInput()) {
                break;
            }
        }
        if (e2.f12542b == e2.f12543c) {
            a2.f12467a = e2.b();
            v.a(e2);
        }
    }

    @Override // h.x
    public z U() {
        return this.f12483a.U();
    }

    @Override // h.x
    public void b(c cVar, long j2) throws IOException {
        b0.a(cVar.f12468b, 0L, j2);
        while (j2 > 0) {
            u uVar = cVar.f12467a;
            int min = (int) Math.min(j2, uVar.f12543c - uVar.f12542b);
            this.f12484b.setInput(uVar.f12541a, uVar.f12542b, min);
            a(false);
            long j3 = min;
            cVar.f12468b -= j3;
            uVar.f12542b += min;
            if (uVar.f12542b == uVar.f12543c) {
                cVar.f12467a = uVar.b();
                v.a(uVar);
            }
            j2 -= j3;
        }
    }

    @Override // h.x, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.f12485c) {
            Throwable th = null;
            try {
                e();
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                this.f12484b.end();
            } catch (Throwable th3) {
                th = th3;
                if (th == null) {
                }
            }
            try {
                this.f12483a.close();
            } catch (Throwable th4) {
                th = th4;
                if (th == null) {
                }
            }
            this.f12485c = true;
            if (th != null) {
                b0.a(th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e() throws IOException {
        this.f12484b.finish();
        a(false);
    }

    @Override // h.x, java.io.Flushable
    public void flush() throws IOException {
        a(true);
        this.f12483a.flush();
    }

    public String toString() {
        return "DeflaterSink(" + this.f12483a + ")";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(d dVar, Deflater deflater) {
        if (dVar == null) {
            throw new IllegalArgumentException("source == null");
        } else if (deflater != null) {
            this.f12483a = dVar;
            this.f12484b = deflater;
        } else {
            throw new IllegalArgumentException("inflater == null");
        }
    }
}

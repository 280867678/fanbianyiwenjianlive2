package p063c.p118i.p119a.p120a.p165p2;

import java.io.BufferedOutputStream;
import java.io.OutputStream;

/* renamed from: c.i.a.a.p2.f0 */
/* loaded from: classes.dex */
public final class C2428f0 extends BufferedOutputStream {

    /* renamed from: a */
    private boolean f10409a;

    public C2428f0(OutputStream outputStream) {
        super(outputStream);
    }

    public C2428f0(OutputStream outputStream, int i) {
        super(outputStream, i);
    }

    /* renamed from: b */
    public void mo8908b(OutputStream outputStream) {
        C2427f.m11767f(this.f10409a);
        ((BufferedOutputStream) this).out = outputStream;
        ((BufferedOutputStream) this).count = 0;
        this.f10409a = false;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f10409a = true;
        try {
            flush();
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            ((BufferedOutputStream) this).out.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        if (th != null) {
            C2458p0.m11917L0(th);
        }
    }
}

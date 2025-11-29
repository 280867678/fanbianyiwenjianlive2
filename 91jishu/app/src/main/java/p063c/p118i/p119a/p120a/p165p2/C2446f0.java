package p063c.p118i.p119a.p120a.p165p2;

import java.io.BufferedOutputStream;
import java.io.OutputStream;

/* renamed from: c.i.a.a.p2.f0 */
/* loaded from: classes.dex */
public final class C2446f0 extends BufferedOutputStream {

    /* renamed from: a */
    private boolean f10415a;

    public C2446f0(OutputStream outputStream) {
        super(outputStream);
    }

    public C2446f0(OutputStream outputStream, int i) {
        super(outputStream, i);
    }

    /* renamed from: b */
    public void m17555b(OutputStream outputStream) {
        C2445f.m17559f(this.f10415a);
        ((BufferedOutputStream) this).out = outputStream;
        ((BufferedOutputStream) this).count = 0;
        this.f10415a = false;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f10415a = true;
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
            C2476p0.m17432L0(th);
        }
    }
}

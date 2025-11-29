package p063c.p120j.p121a.p122a.p167p2;

import java.io.BufferedOutputStream;
import java.io.OutputStream;

/* renamed from: c.j.a.a.p2.f0 */
/* loaded from: classes.dex */
public final class C2470f0 extends BufferedOutputStream {

    /* renamed from: a */
    private boolean f10443a;

    public C2470f0(OutputStream outputStream) {
        super(outputStream);
    }

    public C2470f0(OutputStream outputStream, int i) {
        super(outputStream, i);
    }

    /* renamed from: b */
    public void m18562b(OutputStream outputStream) {
        C2469f.m18566f(this.f10443a);
        ((BufferedOutputStream) this).out = outputStream;
        ((BufferedOutputStream) this).count = 0;
        this.f10443a = false;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f10443a = true;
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
            C2500p0.m18439L0(th);
        }
    }
}

package p067e.p170j.p171a.p172a.p219w0;

import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* renamed from: e.j.a.a.w0.z */
/* loaded from: classes.dex */
public final class ReusableBufferedOutputStream extends BufferedOutputStream {

    /* renamed from: b */
    public boolean f16481b;

    public ReusableBufferedOutputStream(OutputStream outputStream) {
        super(outputStream);
    }

    /* renamed from: a */
    public void m6077a(OutputStream outputStream) {
        Assertions.m6341b(this.f16481b);
        ((BufferedOutputStream) this).out = outputStream;
        ((BufferedOutputStream) this).count = 0;
        this.f16481b = false;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        Throwable th;
        this.f16481b = true;
        try {
            flush();
            th = null;
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            ((BufferedOutputStream) this).out.close();
        } catch (Throwable th3) {
            th = th3;
            if (th == null) {
            }
        }
        if (th != null) {
            C4643i0.m6257a(th);
            throw null;
        }
    }

    public ReusableBufferedOutputStream(OutputStream outputStream, int i) {
        super(outputStream, i);
    }
}

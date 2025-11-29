package e.j.a.a.w0;

import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* compiled from: ReusableBufferedOutputStream.java */
/* loaded from: classes.dex */
public final class z extends BufferedOutputStream {

    /* renamed from: b  reason: collision with root package name */
    public boolean f10913b;

    public z(OutputStream outputStream) {
        super(outputStream);
    }

    public void a(OutputStream outputStream) {
        e.b(this.f10913b);
        ((BufferedOutputStream) this).out = outputStream;
        ((BufferedOutputStream) this).count = 0;
        this.f10913b = false;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        Throwable th;
        this.f10913b = true;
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
            i0.a(th);
            throw null;
        }
    }

    public z(OutputStream outputStream, int i2) {
        super(outputStream, i2);
    }
}

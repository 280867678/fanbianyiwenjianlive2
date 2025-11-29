package tencent.p774y6;

import java.io.BufferedOutputStream;
import java.io.OutputStream;
import tencent.p681v6.C5817h0;

/* renamed from: tencent.y6.e0 */
/* loaded from: classes.dex */
public final class ReusableBufferedOutputStream extends BufferedOutputStream {

    /* renamed from: a */
    public boolean f26294a;

    public ReusableBufferedOutputStream(OutputStream outputStream) {
        super(outputStream);
    }

    /* renamed from: b */
    public void m693b(OutputStream outputStream) {
        C5817h0.m2426r(this.f26294a);
        ((BufferedOutputStream) this).out = outputStream;
        ((BufferedOutputStream) this).count = 0;
        this.f26294a = false;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Throwable th;
        this.f26294a = true;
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
            int i = C6958m0.f26345a;
            throw th;
        }
    }

    public ReusableBufferedOutputStream(OutputStream outputStream, int i) {
        super(outputStream, i);
    }
}

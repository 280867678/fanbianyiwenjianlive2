package okio;

import java.io.IOException;

/* compiled from: ForwardingSink.java */
/* loaded from: classes2.dex */
public abstract class g implements w {
    private final w o0;

    public g(w wVar) {
        if (wVar != null) {
            this.o0 = wVar;
            return;
        }
        throw new IllegalArgumentException("delegate == null");
    }

    @Override // okio.w
    public y a() {
        return this.o0.a();
    }

    public final w b() {
        return this.o0;
    }

    @Override // okio.w, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.o0.close();
    }

    @Override // okio.w, java.io.Flushable
    public void flush() throws IOException {
        this.o0.flush();
    }

    public String toString() {
        return getClass().getSimpleName() + "(" + this.o0.toString() + ")";
    }

    @Override // okio.w
    public void b(c cVar, long j) throws IOException {
        this.o0.b(cVar, j);
    }
}

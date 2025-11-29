package okio;

import java.io.IOException;

/* compiled from: ForwardingSource.java */
/* loaded from: classes2.dex */
public abstract class h implements x {
    private final x o0;

    public h(x xVar) {
        if (xVar != null) {
            this.o0 = xVar;
            return;
        }
        throw new IllegalArgumentException("delegate == null");
    }

    @Override // okio.x
    public y a() {
        return this.o0.a();
    }

    public final x b() {
        return this.o0;
    }

    @Override // okio.x
    public long c(c cVar, long j) throws IOException {
        return this.o0.c(cVar, j);
    }

    @Override // okio.x, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.o0.close();
    }

    public String toString() {
        return getClass().getSimpleName() + "(" + this.o0.toString() + ")";
    }
}

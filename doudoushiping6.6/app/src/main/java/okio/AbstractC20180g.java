package okio;

import java.io.IOException;

/* renamed from: okio.g */
/* loaded from: classes3.dex */
public abstract class AbstractC20180g implements AbstractC20203v {
    private final AbstractC20203v delegate;

    public AbstractC20180g(AbstractC20203v vVar) {
        if (vVar != null) {
            this.delegate = vVar;
            return;
        }
        throw new IllegalArgumentException("delegate == null");
    }

    public final AbstractC20203v delegate() {
        return this.delegate;
    }

    @Override // okio.AbstractC20203v
    public void write(C20173c cVar, long j) throws IOException {
        this.delegate.write(cVar, j);
    }

    @Override // okio.AbstractC20203v, java.io.Flushable
    public void flush() throws IOException {
        this.delegate.flush();
    }

    @Override // okio.AbstractC20203v
    public C20205x timeout() {
        return this.delegate.timeout();
    }

    @Override // okio.AbstractC20203v, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.delegate.close();
    }

    public String toString() {
        return getClass().getSimpleName() + "(" + this.delegate.toString() + ")";
    }
}

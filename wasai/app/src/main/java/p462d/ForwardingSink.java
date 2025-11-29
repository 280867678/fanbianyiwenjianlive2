package p462d;

import java.io.IOException;

/* renamed from: d.g */
/* loaded from: classes2.dex */
public abstract class ForwardingSink implements Sink {
    private final Sink delegate;

    public ForwardingSink(Sink rVar) {
        if (rVar != null) {
            this.delegate = rVar;
            return;
        }
        throw new IllegalArgumentException("delegate == null");
    }

    public final Sink delegate() {
        return this.delegate;
    }

    @Override // p462d.Sink
    public void write(Buffer cVar, long j) throws IOException {
        this.delegate.write(cVar, j);
    }

    @Override // p462d.Sink, java.io.Flushable
    public void flush() throws IOException {
        this.delegate.flush();
    }

    @Override // p462d.Sink
    public Timeout timeout() {
        return this.delegate.timeout();
    }

    @Override // p462d.Sink, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.delegate.close();
    }

    public String toString() {
        return getClass().getSimpleName() + "(" + this.delegate.toString() + ")";
    }
}

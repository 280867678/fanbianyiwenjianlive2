package okio;

import java.io.IOException;

/* loaded from: classes3.dex */
public abstract class ForwardingSink implements Sink {

    /* renamed from: a */
    public final Sink f42191a;

    public ForwardingSink(Sink sink) {
        if (sink != null) {
            this.f42191a = sink;
            return;
        }
        throw new IllegalArgumentException("delegate == null");
    }

    @Override // okio.Sink
    /* renamed from: b */
    public void mo2430b(Buffer buffer, long j) throws IOException {
        this.f42191a.mo2430b(buffer, j);
    }

    @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f42191a.close();
    }

    @Override // okio.Sink, java.io.Flushable
    public void flush() throws IOException {
        this.f42191a.flush();
    }

    @Override // okio.Sink
    /* renamed from: l */
    public Timeout mo2429l() {
        return this.f42191a.mo2429l();
    }

    public String toString() {
        return getClass().getSimpleName() + "(" + this.f42191a.toString() + ")";
    }
}

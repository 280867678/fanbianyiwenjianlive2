package okio;

import java.io.IOException;

/* loaded from: classes3.dex */
public abstract class ForwardingSource implements Source {

    /* renamed from: a */
    public final Source f42192a;

    public ForwardingSource(Source source) {
        if (source != null) {
            this.f42192a = source;
            return;
        }
        throw new IllegalArgumentException("delegate == null");
    }

    /* renamed from: a */
    public final Source m2518a() {
        return this.f42192a;
    }

    @Override // okio.Source
    /* renamed from: c */
    public long mo225c(Buffer buffer, long j) throws IOException {
        return this.f42192a.mo225c(buffer, j);
    }

    @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f42192a.close();
    }

    @Override // okio.Source
    /* renamed from: l */
    public Timeout mo2428l() {
        return this.f42192a.mo2428l();
    }

    public String toString() {
        return getClass().getSimpleName() + "(" + this.f42192a.toString() + ")";
    }
}

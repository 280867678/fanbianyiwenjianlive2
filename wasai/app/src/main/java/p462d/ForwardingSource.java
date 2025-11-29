package p462d;

import java.io.IOException;

/* renamed from: d.h */
/* loaded from: classes2.dex */
public abstract class ForwardingSource implements Source {

    /* renamed from: a */
    private final Source f26234a;

    public ForwardingSource(Source sVar) {
        if (sVar != null) {
            this.f26234a = sVar;
            return;
        }
        throw new IllegalArgumentException("delegate == null");
    }

    @Override // p462d.Source
    /* renamed from: a */
    public long mo184a(Buffer cVar, long j) throws IOException {
        return this.f26234a.mo184a(cVar, j);
    }

    @Override // p462d.Source
    public Timeout timeout() {
        return this.f26234a.timeout();
    }

    @Override // p462d.Source, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f26234a.close();
    }

    public String toString() {
        return getClass().getSimpleName() + "(" + this.f26234a.toString() + ")";
    }
}

package okio;

import java.io.IOException;

/* renamed from: okio.g */
/* loaded from: classes2.dex */
public abstract class ForwardingSink implements Sink {

    /* renamed from: a */
    private final Sink f33938a;

    public ForwardingSink(Sink wVar) {
        if (wVar != null) {
            this.f33938a = wVar;
            return;
        }
        throw new IllegalArgumentException("delegate == null");
    }

    /* renamed from: b */
    public final Sink m745b() {
        return this.f33938a;
    }

    @Override // okio.Sink
    /* renamed from: a_ */
    public void mo615a_(C6525c cVar, long j) throws IOException {
        this.f33938a.mo615a_(cVar, j);
    }

    @Override // okio.Sink, java.io.Flushable
    public void flush() throws IOException {
        this.f33938a.flush();
    }

    @Override // okio.Sink
    /* renamed from: a */
    public C6540y mo616a() {
        return this.f33938a.mo616a();
    }

    @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f33938a.close();
    }

    public String toString() {
        return getClass().getSimpleName() + "(" + this.f33938a.toString() + ")";
    }
}

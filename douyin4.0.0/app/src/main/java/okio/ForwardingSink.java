package okio;

import java.io.IOException;

/* renamed from: okio.g */
/* loaded from: classes2.dex */
public abstract class ForwardingSink implements Sink {

    /* renamed from: a */
    private final Sink f37456a;

    public ForwardingSink(Sink wVar) {
        if (wVar != null) {
            this.f37456a = wVar;
            return;
        }
        throw new IllegalArgumentException("delegate == null");
    }

    /* renamed from: b */
    public final Sink m745b() {
        return this.f37456a;
    }

    @Override // okio.Sink
    /* renamed from: a_ */
    public void mo615a_(C7593c cVar, long j) throws IOException {
        this.f37456a.mo615a_(cVar, j);
    }

    @Override // okio.Sink, java.io.Flushable
    public void flush() throws IOException {
        this.f37456a.flush();
    }

    @Override // okio.Sink
    /* renamed from: a */
    public C7608y mo616a() {
        return this.f37456a.mo616a();
    }

    @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f37456a.close();
    }

    public String toString() {
        return getClass().getSimpleName() + "(" + this.f37456a.toString() + ")";
    }
}

package okio;

import java.io.IOException;

/* renamed from: okio.h */
/* loaded from: classes2.dex */
public abstract class ForwardingSource implements AbstractC6539x {

    /* renamed from: a */
    private final AbstractC6539x f33939a;

    public ForwardingSource(AbstractC6539x xVar) {
        if (xVar != null) {
            this.f33939a = xVar;
            return;
        }
        throw new IllegalArgumentException("delegate == null");
    }

    /* renamed from: b */
    public final AbstractC6539x m744b() {
        return this.f33939a;
    }

    @Override // okio.AbstractC6539x
    /* renamed from: a */
    public long mo613a(C6525c cVar, long j) throws IOException {
        return this.f33939a.mo613a(cVar, j);
    }

    @Override // okio.AbstractC6539x
    /* renamed from: a */
    public C6540y mo614a() {
        return this.f33939a.mo614a();
    }

    @Override // okio.AbstractC6539x, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f33939a.close();
    }

    public String toString() {
        return getClass().getSimpleName() + "(" + this.f33939a.toString() + ")";
    }
}

package okio;

import java.io.IOException;

/* renamed from: okio.h */
/* loaded from: classes2.dex */
public abstract class ForwardingSource implements AbstractC7607x {

    /* renamed from: a */
    private final AbstractC7607x f37457a;

    public ForwardingSource(AbstractC7607x xVar) {
        if (xVar != null) {
            this.f37457a = xVar;
            return;
        }
        throw new IllegalArgumentException("delegate == null");
    }

    /* renamed from: b */
    public final AbstractC7607x m744b() {
        return this.f37457a;
    }

    @Override // okio.AbstractC7607x
    /* renamed from: a */
    public long mo613a(C7593c cVar, long j) throws IOException {
        return this.f37457a.mo613a(cVar, j);
    }

    @Override // okio.AbstractC7607x
    /* renamed from: a */
    public C7608y mo614a() {
        return this.f37457a.mo614a();
    }

    @Override // okio.AbstractC7607x, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f37457a.close();
    }

    public String toString() {
        return getClass().getSimpleName() + "(" + this.f37457a.toString() + ")";
    }
}

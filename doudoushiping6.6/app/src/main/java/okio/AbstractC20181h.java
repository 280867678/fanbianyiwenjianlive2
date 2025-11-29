package okio;

import java.io.IOException;

/* renamed from: okio.h */
/* loaded from: classes.dex */
public abstract class AbstractC20181h implements AbstractC20204w {

    /* renamed from: a */
    private final AbstractC20204w f62406a;

    public AbstractC20181h(AbstractC20204w wVar) {
        if (wVar != null) {
            this.f62406a = wVar;
            return;
        }
        throw new IllegalArgumentException("delegate == null");
    }

    /* renamed from: a */
    public final AbstractC20204w m7438a() {
        return this.f62406a;
    }

    @Override // okio.AbstractC20204w
    /* renamed from: b */
    public long mo345b(C20173c cVar, long j) throws IOException {
        return this.f62406a.mo345b(cVar, j);
    }

    @Override // okio.AbstractC20204w
    public C20205x timeout() {
        return this.f62406a.timeout();
    }

    @Override // okio.AbstractC20204w, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f62406a.close();
    }

    public String toString() {
        return getClass().getSimpleName() + "(" + this.f62406a.toString() + ")";
    }
}

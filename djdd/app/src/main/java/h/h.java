package h;

import java.io.IOException;

/* compiled from: ForwardingSink.java */
/* loaded from: classes.dex */
public abstract class h implements x {

    /* renamed from: a  reason: collision with root package name */
    private final x f12486a;

    public h(x xVar) {
        if (xVar != null) {
            this.f12486a = xVar;
            return;
        }
        throw new IllegalArgumentException("delegate == null");
    }

    @Override // h.x
    public z U() {
        return this.f12486a.U();
    }

    @Override // h.x
    public void b(c cVar, long j2) throws IOException {
        this.f12486a.b(cVar, j2);
    }

    @Override // h.x, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f12486a.close();
    }

    public final x e() {
        return this.f12486a;
    }

    @Override // h.x, java.io.Flushable
    public void flush() throws IOException {
        this.f12486a.flush();
    }

    public String toString() {
        return getClass().getSimpleName() + "(" + this.f12486a.toString() + ")";
    }
}

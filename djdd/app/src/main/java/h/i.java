package h;

import java.io.IOException;

/* compiled from: ForwardingSource.java */
/* loaded from: classes.dex */
public abstract class i implements y {

    /* renamed from: a  reason: collision with root package name */
    private final y f12487a;

    public i(y yVar) {
        if (yVar != null) {
            this.f12487a = yVar;
            return;
        }
        throw new IllegalArgumentException("delegate == null");
    }

    @Override // h.y
    public z U() {
        return this.f12487a.U();
    }

    public final y b() {
        return this.f12487a;
    }

    @Override // h.y
    public long c(c cVar, long j2) throws IOException {
        return this.f12487a.c(cVar, j2);
    }

    @Override // h.y, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f12487a.close();
    }

    public String toString() {
        return getClass().getSimpleName() + "(" + this.f12487a.toString() + ")";
    }
}

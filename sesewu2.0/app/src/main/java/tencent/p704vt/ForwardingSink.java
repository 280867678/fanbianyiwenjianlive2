package tencent.p704vt;

/* renamed from: tencent.vt.j */
/* loaded from: classes.dex */
public abstract class ForwardingSink implements Sink {

    /* renamed from: a */
    public final Sink f22796a;

    public ForwardingSink(Sink xVar) {
        if (xVar != null) {
            this.f22796a = xVar;
            return;
        }
        throw new IllegalArgumentException("delegate == null");
    }

    @Override // tencent.p704vt.Sink, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f22796a.close();
    }

    @Override // tencent.p704vt.Sink
    /* renamed from: d */
    public Timeout mo2043d() {
        return this.f22796a.mo2043d();
    }

    @Override // tencent.p704vt.Sink, java.io.Flushable
    public void flush() {
        this.f22796a.flush();
    }

    @Override // tencent.p704vt.Sink
    /* renamed from: i */
    public void mo2042i(C5969f fVar, long j) {
        this.f22796a.mo2042i(fVar, j);
    }

    public String toString() {
        return getClass().getSimpleName() + "(" + this.f22796a.toString() + ")";
    }
}

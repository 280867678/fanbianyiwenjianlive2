package tencent.p704vt;

/* renamed from: tencent.vt.k */
/* loaded from: classes.dex */
public abstract class ForwardingSource implements AbstractC5977y {

    /* renamed from: a */
    public final AbstractC5977y f22797a;

    public ForwardingSource(AbstractC5977y yVar) {
        if (yVar != null) {
            this.f22797a = yVar;
            return;
        }
        throw new IllegalArgumentException("delegate == null");
    }

    @Override // tencent.p704vt.AbstractC5977y
    /* renamed from: L */
    public long mo2041L(C5969f fVar, long j) {
        return this.f22797a.mo2041L(fVar, j);
    }

    @Override // tencent.p704vt.AbstractC5977y, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f22797a.close();
    }

    @Override // tencent.p704vt.AbstractC5977y
    /* renamed from: d */
    public Timeout mo2040d() {
        return this.f22797a.mo2040d();
    }

    public String toString() {
        return getClass().getSimpleName() + "(" + this.f22797a.toString() + ")";
    }
}

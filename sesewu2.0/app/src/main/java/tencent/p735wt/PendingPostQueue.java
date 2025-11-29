package tencent.p735wt;

/* renamed from: tencent.wt.k */
/* loaded from: classes.dex */
public final class PendingPostQueue {

    /* renamed from: a */
    public PendingPost f23988a;

    /* renamed from: b */
    public PendingPost f23989b;

    /* renamed from: a */
    public synchronized void m1710a(PendingPost jVar) {
        PendingPost jVar2 = this.f23989b;
        if (jVar2 != null) {
            jVar2.f23987c = jVar;
            this.f23989b = jVar;
        } else if (this.f23988a == null) {
            this.f23989b = jVar;
            this.f23988a = jVar;
        } else {
            throw new IllegalStateException("Head present, but no tail");
        }
        notifyAll();
    }

    /* renamed from: b */
    public synchronized PendingPost m1709b() {
        PendingPost jVar;
        jVar = this.f23988a;
        if (jVar != null) {
            PendingPost jVar2 = jVar.f23987c;
            this.f23988a = jVar2;
            if (jVar2 == null) {
                this.f23989b = null;
            }
        }
        return jVar;
    }
}

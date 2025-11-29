package p446h.p447i0.p452g;

import p421f.p435x.p437c.C7261l;
import p446h.AbstractC7323f0;
import p446h.C7560y;
import p460i.AbstractC7588h;

/* renamed from: h.i0.g.h */
/* loaded from: classes2.dex */
public final class C7404h extends AbstractC7323f0 {

    /* renamed from: a */
    private final String f29795a;

    /* renamed from: b */
    private final long f29796b;

    /* renamed from: c */
    private final AbstractC7588h f29797c;

    public C7404h(String str, long j, AbstractC7588h abstractC7588h) {
        C7261l.m1863e(abstractC7588h, "source");
        this.f29795a = str;
        this.f29796b = j;
        this.f29797c = abstractC7588h;
    }

    @Override // p446h.AbstractC7323f0
    public long contentLength() {
        return this.f29796b;
    }

    @Override // p446h.AbstractC7323f0
    public C7560y contentType() {
        String str = this.f29795a;
        if (str != null) {
            return C7560y.f30202c.m702b(str);
        }
        return null;
    }

    @Override // p446h.AbstractC7323f0
    public AbstractC7588h source() {
        return this.f29797c;
    }
}

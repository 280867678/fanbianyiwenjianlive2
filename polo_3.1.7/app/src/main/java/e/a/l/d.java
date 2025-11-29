package e.a.l;

import com.amazonaws.util.AWSRequestMetrics;
import e.a.f;
import e.a.g;
import e.a.w.n;

/* compiled from: RequestHandler2Adaptor.java */
/* loaded from: classes.dex */
public final class d extends c {

    /* renamed from: a  reason: collision with root package name */
    public final e f7598a;

    public d(e eVar) {
        if (eVar != null) {
            this.f7598a = eVar;
            return;
        }
        throw new IllegalArgumentException();
    }

    @Override // e.a.l.c
    public void a(f<?> fVar) {
        this.f7598a.a(fVar);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        return this.f7598a.equals(((d) obj).f7598a);
    }

    public int hashCode() {
        return this.f7598a.hashCode();
    }

    @Override // e.a.l.c
    public void a(f<?> fVar, g<?> gVar) {
        Object obj;
        n nVar = null;
        AWSRequestMetrics a2 = fVar == null ? null : fVar.a();
        if (gVar == null) {
            obj = null;
        } else {
            obj = gVar.a();
        }
        if (a2 != null) {
            nVar = a2.a();
        }
        this.f7598a.a(fVar, obj, nVar);
    }

    @Override // e.a.l.c
    public void a(f<?> fVar, g<?> gVar, Exception exc) {
        this.f7598a.a(fVar, exc);
    }
}

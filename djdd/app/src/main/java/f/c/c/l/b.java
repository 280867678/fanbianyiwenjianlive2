package f.c.c.l;

import f.c.c.d;
import f.c.c.e;
import f.c.c.i;

/* compiled from: MtopCacheListenerProxy.java */
/* loaded from: classes.dex */
public final class b extends a implements e.a {
    public b(i iVar) {
        super(iVar);
    }

    @Override // f.c.c.e.a
    public final void onCached(d dVar, Object obj) {
        i iVar = this.f11508b;
        if (iVar instanceof e.a) {
            ((e.a) iVar).onCached(dVar, obj);
            this.f11511e = true;
        }
    }
}

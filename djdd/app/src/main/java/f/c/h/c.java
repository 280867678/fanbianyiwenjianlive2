package f.c.h;

import a.b.a.g0;
import f.a.b.b;
import f.c.c.e;
import f.c.c.i;
import f.c.g.a;
import f.c.j.g;
import f.d.e;
import mtopsdk.network.domain.h;

/* compiled from: NetworkCallbackAdapter.java */
/* loaded from: classes.dex */
public final class c implements e {

    /* renamed from: a  reason: collision with root package name */
    public e.c f11606a;

    /* renamed from: b  reason: collision with root package name */
    final com.taobao.tao.remotebusiness.b.e f11607b;

    /* renamed from: c  reason: collision with root package name */
    b f11608c;

    public c(@g0 com.taobao.tao.remotebusiness.b.e eVar) {
        this.f11607b = eVar;
        if (eVar != null) {
            a aVar = eVar.a;
            if (aVar != null) {
                this.f11608c = aVar.e().L;
            }
            i iVar = eVar.e;
            if (iVar instanceof e.c) {
                this.f11606a = (e.c) iVar;
            }
        }
    }

    private void a(h hVar, Object obj, boolean z) {
        g gVar = this.f11607b.g;
        gVar.F = gVar.b();
        this.f11607b.d.R = obj;
        d dVar = new d(this, z, hVar, obj);
        com.taobao.tao.remotebusiness.b.e eVar = this.f11607b;
        f.a.c.a.a(eVar.d.Q, dVar, eVar.h.hashCode());
    }

    @Override // f.d.e
    public final void a(f.d.c cVar, Exception exc) {
        h a2 = new h.a().a(cVar.W()).a(-7).a(exc.getMessage()).a();
        a(a2, a2.f12957a.n, false);
    }

    @Override // f.d.e
    public final void a(f.d.c cVar, h hVar) {
        a(hVar, hVar.f12957a.n, true);
    }

    @Override // f.d.e
    public final void a(f.d.c cVar) {
        h a2 = new h.a().a(cVar.W()).a(-8).a();
        a(a2, a2.f12957a.n, false);
    }
}

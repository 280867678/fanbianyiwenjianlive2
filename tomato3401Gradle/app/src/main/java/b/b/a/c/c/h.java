package b.b.a.c.c;

import b.b.a.AbstractC0128k;
import b.b.a.a.d;
import b.b.a.l;

/* loaded from: classes2.dex */
public class h implements d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ i f101a;

    public h(i iVar) {
        this.f101a = iVar;
    }

    @Override // b.b.a.a.d
    public void a(AbstractC0128k kVar) {
        this.f101a.g.add(kVar);
    }

    @Override // b.b.a.a.d
    public void a(l lVar) {
        new g(this, lVar).b(lVar);
        lVar.d();
    }

    @Override // b.b.a.a.a
    public void a(Exception exc) {
        this.f101a.a(exc);
    }
}

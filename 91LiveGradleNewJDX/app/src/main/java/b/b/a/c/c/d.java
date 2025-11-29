package b.b.a.c.c;

import b.b.a.a.a;

/* loaded from: classes2.dex */
public class d implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ g f87a;

    public d(g gVar) {
        this.f87a = gVar;
    }

    @Override // b.b.a.a.a
    public void a(Exception exc) {
        this.f87a.d();
        if (exc != null) {
            this.f87a.b(exc);
            return;
        }
        g gVar = this.f87a;
        gVar.y = true;
        gVar.m();
    }
}

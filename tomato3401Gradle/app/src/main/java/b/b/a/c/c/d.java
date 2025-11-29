package b.b.a.c.c;

import b.b.a.a.a;

/* loaded from: classes2.dex */
public class d implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ g f99a;

    public d(g gVar) {
        this.f99a = gVar;
    }

    @Override // b.b.a.a.a
    public void a(Exception exc) {
        this.f99a.d();
        if (exc != null) {
            this.f99a.b(exc);
            return;
        }
        g gVar = this.f99a;
        gVar.y = true;
        gVar.m();
    }
}

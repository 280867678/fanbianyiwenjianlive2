package b.b.a.c.c;

import b.b.a.a.a;
import b.b.a.a.c;
import b.b.a.l;

/* loaded from: classes2.dex */
public class e extends o {
    public final /* synthetic */ g n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(g gVar, l lVar, m mVar) {
        super(lVar, mVar);
        this.n = gVar;
    }

    @Override // b.b.a.c.c.o
    public void b(Exception exc) {
        super.b(exc);
        if (exc != null) {
            this.n.C.a(new c.a());
            this.n.C.a(new a.C0004a());
            this.n.C.close();
        }
    }

    @Override // b.b.a.c.c.o
    public void f() {
        this.n.v = true;
        super.f();
        this.d.a((a) null);
        this.n.D.f101a.c(d(), this.n.x);
        this.n.o();
    }
}

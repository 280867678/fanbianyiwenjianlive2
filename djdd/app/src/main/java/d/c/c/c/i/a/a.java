package d.c.c.c.i.a;

import android.content.Context;
import d.c.c.c.e.b;
import d.c.c.c.f;
import d.c.c.c.m.k;
import d.c.c.c.o;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ANRAssembly.java */
/* loaded from: classes.dex */
public class a extends c {
    /* JADX INFO: Access modifiers changed from: package-private */
    public a(Context context, b bVar, d dVar) {
        super(f.ANR, context, bVar, dVar);
    }

    @Override // d.c.c.c.i.a.c
    public d.c.c.c.e.a a(d.c.c.c.e.a aVar) {
        d.c.c.c.e.a a2 = super.a(aVar);
        b a3 = b.a(this.f7581b);
        a3.a(o.a().a());
        a3.a(o.c().a());
        a3.b(this.f7582c.c());
        a2.a(a3);
        a2.a("process_name", d.c.c.c.m.a.d(this.f7581b));
        k.a(a2, a3, this.f7580a);
        return a2;
    }
}

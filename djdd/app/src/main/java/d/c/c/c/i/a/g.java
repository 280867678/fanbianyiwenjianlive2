package d.c.c.c.i.a;

import android.content.Context;
import d.c.c.c.e.a;
import d.c.c.c.e.b;
import d.c.c.c.f;
import d.c.c.c.m.k;
import d.c.c.c.o;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: JavaCrashAssembly.java */
/* loaded from: classes.dex */
public class g extends c {
    /* JADX INFO: Access modifiers changed from: package-private */
    public g(Context context, b bVar, d dVar) {
        super(f.JAVA, context, bVar, dVar);
    }

    @Override // d.c.c.c.i.a.c
    public a a(a aVar) {
        a a2 = super.a(aVar);
        a2.a("app_count", (Object) 1);
        a2.a("magic_tag", "ss_app_log");
        c(a2);
        b a3 = b.a(this.f7581b);
        a3.a(o.a().a());
        a3.a(o.c().a());
        a3.b(this.f7582c.c());
        a2.a(a3);
        k.a(a2, a3, this.f7580a);
        return a2;
    }
}

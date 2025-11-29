package d.l.c;

import android.content.Context;
import d.l.c.j;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class p0 extends j.a {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ m0 f10720a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public p0(m0 m0Var) {
        this.f10720a = m0Var;
    }

    @Override // d.l.c.j.a
    /* renamed from: a */
    public int mo6002a() {
        return 10053;
    }

    @Override // java.lang.Runnable
    public void run() {
        d1 d1Var;
        d1 d1Var2;
        Context context;
        d1Var = this.f10720a.f10601i;
        if (d1Var != null) {
            d1Var2 = this.f10720a.f10601i;
            context = this.f10720a.f10597e;
            d1Var2.b(context);
            this.f10720a.b("delete_time");
        }
    }
}

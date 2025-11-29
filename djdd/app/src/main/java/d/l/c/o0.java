package d.l.c;

import android.content.Context;
import d.l.a.a.a.c;
import d.l.c.j;
import java.lang.ref.WeakReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class o0 extends j.a {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ m0 f10675a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public o0(m0 m0Var) {
        this.f10675a = m0Var;
    }

    @Override // d.l.c.j.a
    /* renamed from: a */
    public int mo6002a() {
        return 10054;
    }

    @Override // java.lang.Runnable
    public void run() {
        String c2;
        Context context;
        Context context2;
        c.c("exec== DbSizeControlJob");
        c2 = this.f10675a.c();
        context = this.f10675a.f10597e;
        r0 r0Var = new r0(c2, new WeakReference(context));
        context2 = this.f10675a.f10597e;
        y0.a(context2).a(r0Var);
        this.f10675a.b("check_time");
    }
}

package d.l.c;

import android.content.Context;
import d.l.a.a.a.c;
import d.l.c.j;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class n0 extends j.a {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ m0 f10652a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public n0(m0 m0Var) {
        this.f10652a = m0Var;
    }

    @Override // d.l.c.j.a
    /* renamed from: a */
    public int mo6002a() {
        return 10052;
    }

    @Override // java.lang.Runnable
    public void run() {
        d1 d1Var;
        d1 d1Var2;
        Context context;
        c.c("exec== mUploadJob");
        d1Var = this.f10652a.f10601i;
        if (d1Var != null) {
            d1Var2 = this.f10652a.f10601i;
            context = this.f10652a.f10597e;
            d1Var2.a(context);
            this.f10652a.b("upload_time");
        }
    }
}

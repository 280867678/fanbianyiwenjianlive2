package d.l.c;

import android.content.Context;
import d.l.a.a.a.c;
import d.l.b.b.b;
import d.l.c.j;

/* loaded from: classes.dex */
public class d0 extends j.a {

    /* renamed from: a  reason: collision with root package name */
    private Context f10137a;

    public d0(Context context) {
        this.f10137a = context;
    }

    private boolean a() {
        return b.a(this.f10137a).a().f();
    }

    @Override // d.l.c.j.a
    /* renamed from: a */
    public int mo6002a() {
        return 100887;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (a()) {
                b.a(this.f10137a).c();
                c.c(this.f10137a.getPackageName() + "perf  begin upload");
            }
        } catch (Exception e2) {
            c.a(e2);
        }
    }
}

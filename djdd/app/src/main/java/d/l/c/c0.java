package d.l.c;

import android.content.Context;
import d.l.a.a.a.c;
import d.l.b.b.b;
import d.l.c.j;

/* loaded from: classes.dex */
public class c0 extends j.a {

    /* renamed from: a  reason: collision with root package name */
    private Context f10107a;

    public c0(Context context) {
        this.f10107a = context;
    }

    private boolean a() {
        return b.a(this.f10107a).a().e();
    }

    @Override // d.l.c.j.a
    /* renamed from: a */
    public int mo6002a() {
        return 100886;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (a()) {
                c.c(this.f10107a.getPackageName() + " begin upload event");
                b.a(this.f10107a).b();
            }
        } catch (Exception e2) {
            c.a(e2);
        }
    }
}

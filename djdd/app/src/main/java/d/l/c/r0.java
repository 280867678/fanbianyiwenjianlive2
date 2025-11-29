package d.l.c;

import android.content.Context;
import d.l.a.a.a.c;
import d.l.c.y0;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public class r0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    private String f10781a;

    /* renamed from: b  reason: collision with root package name */
    private WeakReference<Context> f10782b;

    public r0(String str, WeakReference<Context> weakReference) {
        this.f10781a = str;
        this.f10782b = weakReference;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context;
        WeakReference<Context> weakReference = this.f10782b;
        if (weakReference != null && (context = weakReference.get()) != null) {
            if (f1.a(this.f10781a) > q0.f44a) {
                u0 a2 = u0.a(this.f10781a);
                t0 a3 = t0.a(this.f10781a);
                a2.a(a3);
                a3.a(s0.a(context, this.f10781a, 1000));
                y0.a(context).a((y0.a) a2);
                return;
            }
            c.b("=====> do not need clean db");
        }
    }
}

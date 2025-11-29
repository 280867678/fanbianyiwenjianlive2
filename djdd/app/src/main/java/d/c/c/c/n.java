package d.c.c.c;

import a.b.a.g0;
import android.app.Application;
import android.content.Context;
import com.bytedance.tea.crash.upload.d;
import com.stub.StubApp;
import d.c.c.c.a.f;
import d.c.c.c.c.b;
import d.c.c.c.g.c;
import d.c.c.c.i.a.e;
import d.c.c.c.m.a;

/* compiled from: Npth.java */
/* loaded from: classes.dex */
public final class n {

    /* renamed from: a  reason: collision with root package name */
    private static boolean f7646a;

    /* renamed from: b  reason: collision with root package name */
    private static boolean f7647b;

    /* renamed from: c  reason: collision with root package name */
    private static boolean f7648c;

    /* renamed from: d  reason: collision with root package name */
    private static boolean f7649d;

    public static synchronized void a(@g0 Context context, @g0 h hVar, boolean z, boolean z2) {
        synchronized (n.class) {
            a(context, hVar, z, false, z2);
        }
    }

    public static synchronized void a(@g0 Context context, @g0 h hVar, boolean z, boolean z2, boolean z3) {
        synchronized (n.class) {
            a(context, hVar, z, z, z2, z3);
        }
    }

    public static synchronized void a(@g0 Context context, @g0 h hVar, boolean z, boolean z2, boolean z3, boolean z4) {
        synchronized (n.class) {
            if (!f7646a) {
                if (context == null) {
                    throw new IllegalArgumentException("context must be not null.");
                } else if (hVar != null) {
                    if (!(context instanceof Application)) {
                        context = StubApp.getOrigApplicationContext(context.getApplicationContext());
                    }
                    if (!a.c(context)) {
                        o.a(context, hVar);
                        e.a(context);
                        b.a().a(context);
                        d.a(context);
                        if (z || z2) {
                            d.c.c.c.g.a a2 = d.c.c.c.g.a.a();
                            if (z) {
                                a2.a(new c(context));
                            }
                            f7647b = true;
                        }
                        f7649d = z3;
                        if (z4) {
                            f.a(context).a();
                        }
                        f7646a = true;
                        f7648c = z4;
                    }
                } else {
                    throw new IllegalArgumentException("params must be not null.");
                }
            }
        }
    }

    public static void a(l lVar) {
        o.b().a(lVar);
    }
}

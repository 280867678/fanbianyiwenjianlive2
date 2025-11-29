package d.l.b.b;

import android.content.Context;
import android.os.Process;
import d.l.b.c.b;
import d.l.b.c.c;
import d.l.b.c.d;
import d.l.c.g5;

/* loaded from: classes.dex */
public class a {
    public static void a(Context context) {
        a(context, d.l.b.a.a.a(context), new c(context), new d(context));
    }

    public static void a(Context context, d.l.b.a.a aVar) {
        a(context, aVar, new c(context), new d(context));
    }

    public static void a(Context context, d.l.b.a.a aVar, d.l.b.c.a aVar2, b bVar) {
        d.l.a.a.a.c.c("init in process " + g5.a(context) + " pid :" + Process.myPid() + " threadId: " + Thread.currentThread().getId());
        b.a(context).a(aVar, aVar2, bVar);
        if (g5.m5708a(context)) {
            d.l.a.a.a.c.c("init in process\u3000start scheduleJob");
            b.a(context).m5605a();
        }
    }

    public static void a(Context context, d.l.b.a.b bVar) {
        if (bVar != null) {
            b.a(context).a(bVar);
        }
    }

    public static void a(Context context, d.l.b.a.c cVar) {
        if (cVar != null) {
            b.a(context).a(cVar);
        }
    }

    public static void b(Context context, d.l.b.a.a aVar) {
        if (aVar != null) {
            b.a(context).a(aVar.e(), aVar.f(), aVar.a(), aVar.c());
        }
    }
}

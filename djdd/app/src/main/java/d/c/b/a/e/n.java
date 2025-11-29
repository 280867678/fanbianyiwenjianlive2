package d.c.b.a.e;

import android.content.Context;
import d.c.b.a.g.a;
import d.c.b.a.g.c;
import java.io.File;

/* compiled from: QueueManager.java */
/* loaded from: classes.dex */
public class n {
    public static o a(Context context, a aVar) {
        if (aVar == null) {
            aVar = new k();
        }
        return a(context, new d(aVar));
    }

    private static o a(Context context, c cVar) {
        o oVar = new o(new i(new File(d.c.b.a.c.a(context), "reqQueue")), cVar);
        oVar.a();
        return oVar;
    }
}

package d.c.c.c.k;

import android.content.Context;
import android.os.Handler;
import d.c.c.c.m.j;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ScheduleTaskManager.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private List<a> f7630a = new ArrayList(3);

    private c(Handler handler, Context context) {
        this.f7630a.add(new b(handler, 0L, 15000L));
    }

    public static c a(Handler handler, Context context) {
        return new c(handler, context);
    }

    public void a() {
        j.a("[ScheduleTaskManager] execute, task size=" + this.f7630a.size());
        for (a aVar : this.f7630a) {
            try {
                aVar.a();
            } catch (Throwable unused) {
            }
        }
    }
}

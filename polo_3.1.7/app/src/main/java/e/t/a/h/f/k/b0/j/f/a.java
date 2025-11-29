package e.t.a.h.f.k.b0.j.f;

import android.support.v4.app.NotificationCompat;
import android.util.Log;
import com.lzy.okgo.model.Progress;
import g.i.b.d;

/* compiled from: DefaultLogCat.kt */
/* loaded from: classes2.dex */
public final class a implements b {
    @Override // e.t.a.h.f.k.b0.j.f.b
    public void a(String str, String str2) {
        d.b(str, Progress.TAG);
        d.b(str2, NotificationCompat.CATEGORY_MESSAGE);
        Log.d(str, str2);
    }

    @Override // e.t.a.h.f.k.b0.j.f.b
    public void b(String str, String str2) {
        d.b(str, Progress.TAG);
        d.b(str2, NotificationCompat.CATEGORY_MESSAGE);
        Log.e(str, str2);
    }

    @Override // e.t.a.h.f.k.b0.j.f.b
    public void c(String str, String str2) {
        d.b(str, Progress.TAG);
        d.b(str2, NotificationCompat.CATEGORY_MESSAGE);
        Log.w(str, str2);
    }

    @Override // e.t.a.h.f.k.b0.j.f.b
    public void d(String str, String str2) {
        d.b(str, Progress.TAG);
        d.b(str2, NotificationCompat.CATEGORY_MESSAGE);
        Log.i(str, str2);
    }

    @Override // e.t.a.h.f.k.b0.j.f.b
    public void a(String str, String str2, Throwable th) {
        d.b(str, Progress.TAG);
        d.b(str2, NotificationCompat.CATEGORY_MESSAGE);
        d.b(th, "error");
        Log.e(str, str2, th);
    }
}

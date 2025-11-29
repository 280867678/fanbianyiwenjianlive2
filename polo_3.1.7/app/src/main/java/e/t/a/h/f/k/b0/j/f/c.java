package e.t.a.h.f.k.b0.j.f;

import android.support.v4.app.NotificationCompat;
import com.lzy.okgo.model.Progress;
import g.i.b.d;

/* compiled from: LogUtils.kt */
/* loaded from: classes2.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public static final c f13219a = new c();

    public final void a(String str, String str2) {
        b a2;
        d.b(str, Progress.TAG);
        d.b(str2, NotificationCompat.CATEGORY_MESSAGE);
        if (d.f13222c.b() && (a2 = d.f13222c.a()) != null) {
            a2.a(str, str2);
        }
    }

    public final void b(String str, String str2) {
        b a2;
        d.b(str, Progress.TAG);
        d.b(str2, NotificationCompat.CATEGORY_MESSAGE);
        if (d.f13222c.b() && (a2 = d.f13222c.a()) != null) {
            a2.b(str, str2);
        }
    }

    public final void c(String str, String str2) {
        b a2;
        d.b(str, Progress.TAG);
        d.b(str2, NotificationCompat.CATEGORY_MESSAGE);
        if (d.f13222c.b() && (a2 = d.f13222c.a()) != null) {
            a2.d(str, str2);
        }
    }

    public final void d(String str, String str2) {
        b a2;
        d.b(str, Progress.TAG);
        d.b(str2, NotificationCompat.CATEGORY_MESSAGE);
        if (d.f13222c.b() && (a2 = d.f13222c.a()) != null) {
            a2.c(str, str2);
        }
    }

    public final void a(String str, String str2, Throwable th) {
        b a2;
        d.b(str, Progress.TAG);
        d.b(str2, NotificationCompat.CATEGORY_MESSAGE);
        d.b(th, "error");
        if (d.f13222c.b() && (a2 = d.f13222c.a()) != null) {
            a2.a(str, str2, th);
        }
    }
}

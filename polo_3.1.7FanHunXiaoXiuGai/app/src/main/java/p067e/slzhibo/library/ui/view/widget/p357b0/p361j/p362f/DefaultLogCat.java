package p067e.slzhibo.library.ui.view.widget.p357b0.p361j.p362f;

import android.support.p001v4.app.NotificationCompat;
import android.util.Log;
import com.lzy.okgo.model.Progress;
import p509g.p514i.p516b.Intrinsics;

/* renamed from: e.t.a.h.f.k.b0.j.f.a */
/* loaded from: classes2.dex */
public final class DefaultLogCat implements ILogger {
    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p357b0.p361j.p362f.ILogger
    /* renamed from: a */
    public void mo2741a(String str, String str2) {
        Intrinsics.m373b(str, Progress.TAG);
        Intrinsics.m373b(str2, NotificationCompat.CATEGORY_MESSAGE);
        Log.d(str, str2);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p357b0.p361j.p362f.ILogger
    /* renamed from: b */
    public void mo2739b(String str, String str2) {
        Intrinsics.m373b(str, Progress.TAG);
        Intrinsics.m373b(str2, NotificationCompat.CATEGORY_MESSAGE);
        Log.e(str, str2);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p357b0.p361j.p362f.ILogger
    /* renamed from: c */
    public void mo2738c(String str, String str2) {
        Intrinsics.m373b(str, Progress.TAG);
        Intrinsics.m373b(str2, NotificationCompat.CATEGORY_MESSAGE);
        Log.w(str, str2);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p357b0.p361j.p362f.ILogger
    /* renamed from: d */
    public void mo2737d(String str, String str2) {
        Intrinsics.m373b(str, Progress.TAG);
        Intrinsics.m373b(str2, NotificationCompat.CATEGORY_MESSAGE);
        Log.i(str, str2);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p357b0.p361j.p362f.ILogger
    /* renamed from: a */
    public void mo2740a(String str, String str2, Throwable th) {
        Intrinsics.m373b(str, Progress.TAG);
        Intrinsics.m373b(str2, NotificationCompat.CATEGORY_MESSAGE);
        Intrinsics.m373b(th, "error");
        Log.e(str, str2, th);
    }
}

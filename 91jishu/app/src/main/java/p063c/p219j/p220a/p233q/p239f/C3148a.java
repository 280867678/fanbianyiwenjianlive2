package p063c.p219j.p220a.p233q.p239f;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;

/* renamed from: c.j.a.q.f.a */
/* loaded from: classes.dex */
public class C3148a {
    /* renamed from: a */
    public static void m14977a(Activity activity, String str) {
        activity.startActivityForResult(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + str)), 14);
    }
}

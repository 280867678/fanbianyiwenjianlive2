package p063c.p221k.p222a.p235q.p241f;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;

/* renamed from: c.k.a.q.f.a */
/* loaded from: classes.dex */
public class C3172a {
    /* renamed from: a */
    public static void m15978a(Activity activity, String str) {
        activity.startActivityForResult(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + str)), 14);
    }
}

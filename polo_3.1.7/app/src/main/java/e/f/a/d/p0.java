package e.f.a.d;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* compiled from: WebViewUtil.java */
/* loaded from: classes.dex */
public class p0 {
    public static void a(Context context, String str) {
        Intent intent = new Intent();
        intent.setAction("android.intent.action.VIEW");
        intent.setData(Uri.parse(str));
        context.startActivity(intent);
    }
}

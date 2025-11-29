package p063c.p258p.p259a.p261c;

import android.annotation.TargetApi;
import android.app.AppOpsManager;
import android.content.Context;

@TargetApi(23)
/* renamed from: c.p.a.c.b */
/* loaded from: classes.dex */
class C3212b {
    /* renamed from: a */
    public static int m15866a(Context context, String str, String str2) {
        return ((AppOpsManager) context.getSystemService(AppOpsManager.class)).noteProxyOp(str, str2);
    }

    /* renamed from: b */
    public static String m15865b(String str) {
        return AppOpsManager.permissionToOp(str);
    }
}

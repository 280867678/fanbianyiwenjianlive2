package p063c.p254o.p255a.p257c;

import android.annotation.TargetApi;
import android.app.AppOpsManager;
import android.content.Context;

@TargetApi(23)
/* renamed from: c.o.a.c.b */
/* loaded from: classes.dex */
class C3183b {
    /* renamed from: a */
    public static int m14879a(Context context, String str, String str2) {
        return ((AppOpsManager) context.getSystemService(AppOpsManager.class)).noteProxyOp(str, str2);
    }

    /* renamed from: b */
    public static String m14878b(String str) {
        return AppOpsManager.permissionToOp(str);
    }
}

package com.huxq17.floatball.libarary.p264a.p265a;

import android.annotation.TargetApi;
import android.app.AppOpsManager;
import android.content.Context;
import android.content.Intent;
import android.os.Binder;
import android.os.Build;
import android.util.Log;

/* renamed from: com.huxq17.floatball.libarary.a.a.b */
/* loaded from: classes2.dex */
public class MeizuUtils {

    /* renamed from: a */
    private static final String f26560a = "MeizuUtils";

    /* renamed from: a */
    public static boolean m14844a(Context context) {
        if (Build.VERSION.SDK_INT >= 19) {
            return m14843a(context, 24);
        }
        return true;
    }

    /* renamed from: b */
    public static void m14842b(Context context) {
        Intent intent = new Intent("com.meizu.safe.security.SHOW_APPSEC");
        intent.setClassName("com.meizu.safe", "com.meizu.safe.security.AppSecActivity");
        intent.putExtra("packageName", context.getPackageName());
        intent.setFlags(268435456);
        context.startActivity(intent);
    }

    @TargetApi(19)
    /* renamed from: a */
    private static boolean m14843a(Context context, int i) {
        if (Build.VERSION.SDK_INT >= 19) {
            try {
                return ((Integer) AppOpsManager.class.getDeclaredMethod("checkOp", Integer.TYPE, Integer.TYPE, String.class).invoke((AppOpsManager) context.getSystemService("appops"), Integer.valueOf(i), Integer.valueOf(Binder.getCallingUid()), context.getPackageName())).intValue() == 0;
            } catch (Exception e) {
                Log.e(f26560a, Log.getStackTraceString(e));
            }
        } else {
            Log.e(f26560a, "Below API 19 cannot invoke!");
        }
        return false;
    }
}

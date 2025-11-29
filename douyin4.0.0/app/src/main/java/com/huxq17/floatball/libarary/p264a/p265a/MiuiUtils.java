package com.huxq17.floatball.libarary.p264a.p265a;

import android.annotation.TargetApi;
import android.app.AppOpsManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Binder;
import android.os.Build;
import android.util.Log;

/* renamed from: com.huxq17.floatball.libarary.a.a.c */
/* loaded from: classes2.dex */
public class MiuiUtils {

    /* renamed from: a */
    private static final String f26561a = "MiuiUtils";

    /* renamed from: a */
    public static int m14841a() {
        String a = C4686e.m14827a("ro.miui.ui.version.name");
        if (a == null) {
            return -1;
        }
        try {
            return Integer.parseInt(a.substring(1));
        } catch (Exception e) {
            Log.e(f26561a, "get miui version code error, version : " + a);
            Log.e(f26561a, Log.getStackTraceString(e));
            return -1;
        }
    }

    /* renamed from: a */
    public static boolean m14840a(Context context) {
        if (Build.VERSION.SDK_INT >= 19) {
            return m14839a(context, 24);
        }
        return true;
    }

    @TargetApi(19)
    /* renamed from: a */
    private static boolean m14839a(Context context, int i) {
        if (Build.VERSION.SDK_INT >= 19) {
            try {
                return ((Integer) AppOpsManager.class.getDeclaredMethod("checkOp", Integer.TYPE, Integer.TYPE, String.class).invoke((AppOpsManager) context.getSystemService("appops"), Integer.valueOf(i), Integer.valueOf(Binder.getCallingUid()), context.getPackageName())).intValue() == 0;
            } catch (Exception e) {
                Log.e(f26561a, Log.getStackTraceString(e));
            }
        } else {
            Log.e(f26561a, "Below API 19 cannot invoke!");
        }
        return false;
    }

    /* renamed from: b */
    public static void m14837b(Context context) {
        int a = m14841a();
        if (a == 5) {
            m14836c(context);
        } else if (a == 6) {
            m14835d(context);
        } else if (a == 7) {
            m14834e(context);
        } else if (a == 8) {
            m14833f(context);
        } else {
            Log.e(f26561a, "this is a special MIUI rom version, its version code " + a);
        }
    }

    /* renamed from: a */
    private static boolean m14838a(Intent intent, Context context) {
        return intent != null && context.getPackageManager().queryIntentActivities(intent, 65536).size() > 0;
    }

    /* renamed from: c */
    public static void m14836c(Context context) {
        String packageName = context.getPackageName();
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", packageName, null));
        intent.setFlags(268435456);
        if (m14838a(intent, context)) {
            context.startActivity(intent);
        } else {
            Log.e(f26561a, "intent is not available!");
        }
    }

    /* renamed from: d */
    public static void m14835d(Context context) {
        Intent intent = new Intent("miui.intent.action.APP_PERM_EDITOR");
        intent.setClassName("com.miui.securitycenter", "com.miui.permcenter.permissions.AppPermissionsEditorActivity");
        intent.putExtra("extra_pkgname", context.getPackageName());
        intent.setFlags(268435456);
        if (m14838a(intent, context)) {
            context.startActivity(intent);
        } else {
            Log.e(f26561a, "Intent is not available!");
        }
    }

    /* renamed from: e */
    public static void m14834e(Context context) {
        Intent intent = new Intent("miui.intent.action.APP_PERM_EDITOR");
        intent.setClassName("com.miui.securitycenter", "com.miui.permcenter.permissions.AppPermissionsEditorActivity");
        intent.putExtra("extra_pkgname", context.getPackageName());
        intent.setFlags(268435456);
        if (m14838a(intent, context)) {
            context.startActivity(intent);
        } else {
            Log.e(f26561a, "Intent is not available!");
        }
    }

    /* renamed from: f */
    public static void m14833f(Context context) {
        Intent intent = new Intent("miui.intent.action.APP_PERM_EDITOR");
        intent.setClassName("com.miui.securitycenter", "com.miui.permcenter.permissions.PermissionsEditorActivity");
        intent.putExtra("extra_pkgname", context.getPackageName());
        intent.setFlags(268435456);
        if (m14838a(intent, context)) {
            context.startActivity(intent);
            return;
        }
        Intent intent2 = new Intent("miui.intent.action.APP_PERM_EDITOR");
        intent2.setPackage("com.miui.securitycenter");
        intent2.putExtra("extra_pkgname", context.getPackageName());
        intent2.setFlags(268435456);
        if (m14838a(intent2, context)) {
            context.startActivity(intent2);
        } else {
            Log.e(f26561a, "Intent is not available!");
        }
    }
}

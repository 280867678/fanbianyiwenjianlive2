package cn.jiguang.p135y;

import android.content.Context;
import android.os.Build;
import cn.jiguang.p085ar.C0972a;
import cn.jiguang.p125o.C1232d;
import cn.jiguang.p130t.C1252a;

/* renamed from: cn.jiguang.y.c */
/* loaded from: classes.dex */
public class C1284c {
    /* renamed from: a */
    public static void m18886a(Context context, String str) {
        Object d;
        try {
            Object a = C1252a.m19020a(context);
            if (a != null && (d = C1252a.m19014d(a)) != null) {
                C1252a.m19018a(context, d, C1232d.m19089g(str));
            }
        } catch (Throwable th) {
            C0972a.m20675e("JDeviceIdsMapHelper", "set desc label e:" + th);
        }
    }

    /* renamed from: a */
    public static boolean m18887a(Context context) {
        if (context == null) {
            C0972a.m20675e("JDeviceIdsMapHelper", "[hasExternalStoragePermission] context is null");
            return false;
        }
        try {
            if (C1232d.m19125a(context, "android.permission.READ_EXTERNAL_STORAGE") && C1232d.m19125a(context, "android.permission.WRITE_EXTERNAL_STORAGE")) {
                C0972a.m20678b("JDeviceIdsMapHelper", "current sdk code: " + Build.VERSION.SDK_INT + ", has permission: WRITE_EXTERNAL_STORAGE and READ_EXTERNAL_STORAGE");
                return true;
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    /* renamed from: b */
    public static boolean m18885b(Context context) {
        if (context == null) {
            C0972a.m20675e("JDeviceIdsMapHelper", "[isTargetApi29] context is null");
            return false;
        }
        try {
            if (Build.VERSION.SDK_INT >= 29) {
                return context.getApplicationInfo().targetSdkVersion >= 29;
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: c */
    public static String m18884c(Context context) {
        Object d;
        Object a;
        try {
            Object a2 = C1252a.m19020a(context);
            return (a2 == null || (d = C1252a.m19014d(a2)) == null || (a = C1252a.m19017a(d)) == null) ? "" : C1232d.m19086h(C1252a.m19015c(a).toString());
        } catch (Throwable th) {
            C0972a.m20675e("JDeviceIdsMapHelper", "get desc label e:" + th);
            return "";
        }
    }
}

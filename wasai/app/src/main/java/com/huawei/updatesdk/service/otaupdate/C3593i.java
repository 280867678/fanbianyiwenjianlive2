package com.huawei.updatesdk.service.otaupdate;

import android.content.Context;
import android.content.res.Resources;
import android.util.Log;

/* renamed from: com.huawei.updatesdk.service.otaupdate.i */
/* loaded from: classes.dex */
public final class C3593i {

    /* renamed from: a */
    private static String f16684a;

    /* renamed from: b */
    private static Resources f16685b;

    /* renamed from: a */
    public static int m7346a(Context context, String str) {
        return m7345a(context, str, "id");
    }

    /* renamed from: a */
    private static int m7345a(Context context, String str, String str2) {
        if (f16685b == null) {
            f16685b = context.getResources();
        }
        return f16685b.getIdentifier(str, str2, m7347a(context));
    }

    /* renamed from: a */
    private static String m7347a(Context context) {
        if (f16684a == null) {
            f16684a = context.getPackageName();
        }
        return f16684a;
    }

    /* renamed from: b */
    public static int m7344b(Context context, String str) {
        return m7345a(context, str, "string");
    }

    /* renamed from: c */
    public static String m7343c(Context context, String str) {
        try {
            return context.getResources().getString(m7345a(context, str, "string"));
        } catch (Resources.NotFoundException unused) {
            Log.e("UpdateSDK", "recource get error name: " + str);
            return "";
        }
    }

    /* renamed from: d */
    public static int m7342d(Context context, String str) {
        return m7345a(context, str, "layout");
    }

    /* renamed from: e */
    public static int m7341e(Context context, String str) {
        return m7345a(context, str, "drawable");
    }

    /* renamed from: f */
    public static int m7340f(Context context, String str) {
        return m7345a(context, str, "color");
    }
}

package com.umeng.analytics;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.analytics.pro.SPHelper;

/* renamed from: com.umeng.analytics.c */
/* loaded from: classes.dex */
public class InternalConfig {

    /* renamed from: a */
    private static String[] f3457a = new String[2];

    /* renamed from: a */
    public static void m11251a(Context context, String str, String str2) {
        String[] strArr = f3457a;
        strArr[0] = str;
        strArr[1] = str2;
        if (context != null) {
            SPHelper.m11036a(context).m11034a(str, str2);
        }
    }

    /* renamed from: b */
    public static void m11250b(Context context) {
        String[] strArr = f3457a;
        strArr[0] = null;
        strArr[1] = null;
        if (context != null) {
            SPHelper.m11036a(context).m11033b();
        }
    }

    /* renamed from: a */
    public static String[] m11252a(Context context) {
        String[] a;
        if (!TextUtils.isEmpty(f3457a[0]) && !TextUtils.isEmpty(f3457a[1])) {
            return f3457a;
        }
        if (context == null || (a = SPHelper.m11036a(context).m11038a()) == null) {
            return null;
        }
        String[] strArr = f3457a;
        strArr[0] = a[0];
        strArr[1] = a[1];
        return strArr;
    }
}

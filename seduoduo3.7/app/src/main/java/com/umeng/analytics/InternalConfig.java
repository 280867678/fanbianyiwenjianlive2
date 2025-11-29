package com.umeng.analytics;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.analytics.pro.SPHelper;

/* renamed from: com.umeng.analytics.c */
/* loaded from: classes2.dex */
public class InternalConfig {

    /* renamed from: a */
    public static String[] f34061a = new String[2];

    /* renamed from: a */
    public static void m7366a(Context context, String str, String str2) {
        String[] strArr = f34061a;
        strArr[0] = str;
        strArr[1] = str2;
        if (context != null) {
            SPHelper.m7180a(context).m7179a(str, str2);
        }
    }

    /* renamed from: b */
    public static void m7365b(Context context) {
        String[] strArr = f34061a;
        strArr[0] = null;
        strArr[1] = null;
        if (context != null) {
            SPHelper.m7180a(context).m7178b();
        }
    }

    /* renamed from: a */
    public static String[] m7367a(Context context) {
        String[] a;
        if (!TextUtils.isEmpty(f34061a[0]) && !TextUtils.isEmpty(f34061a[1])) {
            return f34061a;
        }
        if (context == null || (a = SPHelper.m7180a(context).m7181a()) == null) {
            return null;
        }
        String[] strArr = f34061a;
        strArr[0] = a[0];
        strArr[1] = a[1];
        return strArr;
    }
}

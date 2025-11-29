package com.umeng.analytics;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.common.C6614b;

/* renamed from: com.umeng.analytics.c */
/* loaded from: classes.dex */
public class C6422c {

    /* renamed from: a */
    private static String[] f23897a = new String[2];

    /* renamed from: a */
    public static void m28075a(Context context, String str, String str2) {
        String[] strArr = f23897a;
        strArr[0] = str;
        strArr[1] = str2;
        if (context != null) {
            C6614b.m28852a(context).mo23924a(str, str2);
        }
    }

    /* renamed from: a */
    public static String[] m28076a(Context context) {
        String[] mo23925a;
        if (TextUtils.isEmpty(f23897a[0]) || TextUtils.isEmpty(f23897a[1])) {
            if (context == null || (mo23925a = C6614b.m28852a(context).mo23925a()) == null) {
                return null;
            }
            String[] strArr = f23897a;
            strArr[0] = mo23925a[0];
            strArr[1] = mo23925a[1];
            return strArr;
        }
        return f23897a;
    }

    /* renamed from: b */
    public static void m28077b(Context context) {
        String[] strArr = f23897a;
        strArr[0] = null;
        strArr[1] = null;
        if (context != null) {
            C6614b.m28852a(context).mo23926b();
        }
    }
}

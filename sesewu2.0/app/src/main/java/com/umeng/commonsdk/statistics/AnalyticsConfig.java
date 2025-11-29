package com.umeng.commonsdk.statistics;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.commonsdk.statistics.common.StoreHelper;

/* renamed from: com.umeng.commonsdk.statistics.a */
/* loaded from: classes.dex */
public class AnalyticsConfig {

    /* renamed from: a */
    public static String f4569a = "native";

    /* renamed from: b */
    public static String f4570b = "";

    /* renamed from: c */
    public static int f4571c;

    /* renamed from: d */
    private static String f4572d;

    /* renamed from: a */
    public static String m10383a(Context context) {
        if (TextUtils.isEmpty(f4572d)) {
            f4572d = StoreHelper.m10294a(context).m10291b();
        }
        return f4572d;
    }
}

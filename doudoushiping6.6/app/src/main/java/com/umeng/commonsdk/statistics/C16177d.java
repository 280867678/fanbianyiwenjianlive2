package com.umeng.commonsdk.statistics;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.commonsdk.statistics.p407a.C16134i;

/* renamed from: com.umeng.commonsdk.statistics.d */
/* loaded from: classes3.dex */
public class C16177d {

    /* renamed from: a */
    public static String f50317a = "native";

    /* renamed from: b */
    public static String f50318b = "";

    /* renamed from: c */
    public static int f50319c;

    /* renamed from: d */
    private static String f50320d;

    /* renamed from: a */
    public static String m23766a(Context context) {
        if (TextUtils.isEmpty(f50320d)) {
            f50320d = C16134i.m23920a(context).m23917b();
        }
        return f50320d;
    }
}

package com.bytedance.sdk.openadsdk.multipro;

import com.bytedance.sdk.openadsdk.multipro.d.a;

/* compiled from: MultiGlobalInfo.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f3439a;

    /* renamed from: b  reason: collision with root package name */
    public static boolean f3440b;

    public static void a() {
        a.a("sp_multi_info", "is_support_multi_process", (Boolean) true);
        f3439a = true;
        f3440b = true;
    }

    public static boolean b() {
        if (!f3440b) {
            f3439a = a.a("sp_multi_info", "is_support_multi_process", false);
            f3440b = true;
        }
        return f3439a;
    }
}

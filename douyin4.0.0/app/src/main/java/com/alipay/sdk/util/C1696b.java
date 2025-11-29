package com.alipay.sdk.util;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiManager;
import android.text.TextUtils;

/* renamed from: com.alipay.sdk.util.b */
/* loaded from: classes.dex */
public class C1696b {

    /* renamed from: a */
    private static final String f11498a = "00:00:00:00:00:00";

    /* renamed from: c */
    private static C1696b f11499c;

    /* renamed from: b */
    private String f11500b;

    /* renamed from: a */
    public String m32549a() {
        return "000000000000000";
    }

    /* renamed from: b */
    public String m32547b() {
        return "000000000000000";
    }

    /* renamed from: a */
    public static C1696b m32548a(Context context) {
        if (f11499c == null) {
            f11499c = new C1696b(context);
        }
        return f11499c;
    }

    private C1696b(Context context) {
        try {
            try {
                this.f11500b = ((WifiManager) context.getApplicationContext().getSystemService("wifi")).getConnectionInfo().getMacAddress();
                if (!TextUtils.isEmpty(this.f11500b)) {
                    return;
                }
            } catch (Exception e) {
                C1699e.m32533a(e);
                if (!TextUtils.isEmpty(this.f11500b)) {
                    return;
                }
            }
            this.f11500b = f11498a;
        } catch (Throwable th) {
            if (TextUtils.isEmpty(this.f11500b)) {
                this.f11500b = f11498a;
            }
            throw th;
        }
    }

    /* renamed from: c */
    public String m32545c() {
        String str = m32547b() + "|";
        String a = m32549a();
        if (TextUtils.isEmpty(a)) {
            return str + "000000000000000";
        }
        return str + a;
    }

    /* renamed from: d */
    public String m32543d() {
        return this.f11500b;
    }

    /* renamed from: b */
    public static EnumC1698d m32546b(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getApplicationContext().getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.getType() == 0) {
                return EnumC1698d.m32539a(activeNetworkInfo.getSubtype());
            }
            if (activeNetworkInfo == null || activeNetworkInfo.getType() != 1) {
                return EnumC1698d.NONE;
            }
            return EnumC1698d.WIFI;
        } catch (Exception unused) {
            return EnumC1698d.NONE;
        }
    }

    /* renamed from: c */
    public static String m32544c(Context context) {
        return m32548a(context).m32545c().substring(0, 8);
    }

    /* renamed from: d */
    public static String m32542d(Context context) {
        if (context == null) {
            return "";
        }
        try {
            return context.getResources().getConfiguration().locale.toString();
        } catch (Throwable unused) {
            return "";
        }
    }
}

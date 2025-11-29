package com.alipay.sdk.util;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiManager;
import android.text.TextUtils;

/* renamed from: com.alipay.sdk.util.a */
public class C0984a {

    /* renamed from: c */
    private static C0984a f1046c;

    /* renamed from: b */
    private String f1047b;

    /* renamed from: a */
    public String mo12731a() {
        return "000000000000000";
    }

    /* renamed from: b */
    public String mo12732b() {
        return "000000000000000";
    }

    /* renamed from: a */
    public static C0984a m1305a(Context context) {
        if (f1046c == null) {
            f1046c = new C0984a(context);
        }
        return f1046c;
    }

    private C0984a(Context context) {
        try {
            this.f1047b = ((WifiManager) context.getApplicationContext().getSystemService("wifi")).getConnectionInfo().getMacAddress();
            if (!TextUtils.isEmpty(this.f1047b)) {
                return;
            }
        } catch (Exception e) {
            C0986c.m1317a(e);
            if (!TextUtils.isEmpty(this.f1047b)) {
                return;
            }
        } catch (Throwable th) {
            if (TextUtils.isEmpty(this.f1047b)) {
                this.f1047b = "00:00:00:00:00:00";
            }
            throw th;
        }
        this.f1047b = "00:00:00:00:00:00";
    }

    /* renamed from: c */
    public String mo12733c() {
        String str = mo12732b() + "|";
        String a = mo12731a();
        if (TextUtils.isEmpty(a)) {
            return str + "000000000000000";
        }
        return str + a;
    }

    /* renamed from: d */
    public String mo12734d() {
        return this.f1047b;
    }

    /* renamed from: b */
    public static EnumC0987d m1306b(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getApplicationContext().getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.getType() == 0) {
                return EnumC0987d.m1323a(activeNetworkInfo.getSubtype());
            }
            if (activeNetworkInfo == null || activeNetworkInfo.getType() != 1) {
                return EnumC0987d.NONE;
            }
            return EnumC0987d.WIFI;
        } catch (Exception unused) {
            return EnumC0987d.NONE;
        }
    }

    /* renamed from: c */
    public static String m1307c(Context context) {
        return m1305a(context).mo12733c().substring(0, 8);
    }

    /* renamed from: d */
    public static String m1308d(Context context) {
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

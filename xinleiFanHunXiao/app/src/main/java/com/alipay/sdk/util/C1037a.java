package com.alipay.sdk.util;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiManager;
import android.text.TextUtils;
import com.slzhibo.library.analytics.AopConstants;

/* renamed from: com.alipay.sdk.util.a */
/* loaded from: classes.dex */
public class C1037a {

    /* renamed from: a */
    private static final String f610a = "00:00:00:00:00:00";

    /* renamed from: c */
    private static C1037a f611c;

    /* renamed from: b */
    private String f612b;

    /* renamed from: a */
    public String m2171a() {
        return "000000000000000";
    }

    /* renamed from: b */
    public String m2169b() {
        return "000000000000000";
    }

    /* renamed from: a */
    public static C1037a m2170a(Context context) {
        if (f611c == null) {
            f611c = new C1037a(context);
        }
        return f611c;
    }

    private C1037a(Context context) {
        try {
            try {
                this.f612b = ((WifiManager) context.getApplicationContext().getSystemService(AopConstants.WIFI)).getConnectionInfo().getMacAddress();
                if (!TextUtils.isEmpty(this.f612b)) {
                    return;
                }
            } catch (Exception e) {
                C1040c.m2158a(e);
                if (!TextUtils.isEmpty(this.f612b)) {
                    return;
                }
            }
            this.f612b = f610a;
        } catch (Throwable th) {
            if (TextUtils.isEmpty(this.f612b)) {
                this.f612b = f610a;
            }
            throw th;
        }
    }

    /* renamed from: c */
    public String m2167c() {
        String str = m2169b() + "|";
        String a = m2171a();
        if (TextUtils.isEmpty(a)) {
            return str + "000000000000000";
        }
        return str + a;
    }

    /* renamed from: d */
    public String m2165d() {
        return this.f612b;
    }

    /* renamed from: b */
    public static EnumC1041d m2168b(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getApplicationContext().getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.getType() == 0) {
                return EnumC1041d.m2151a(activeNetworkInfo.getSubtype());
            }
            if (activeNetworkInfo == null || activeNetworkInfo.getType() != 1) {
                return EnumC1041d.NONE;
            }
            return EnumC1041d.WIFI;
        } catch (Exception unused) {
            return EnumC1041d.NONE;
        }
    }

    /* renamed from: c */
    public static String m2166c(Context context) {
        return m2170a(context).m2167c().substring(0, 8);
    }

    /* renamed from: d */
    public static String m2164d(Context context) {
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

package com.alipay.sdk.util;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiManager;
import android.text.TextUtils;

/* renamed from: com.alipay.sdk.util.b */
/* loaded from: classes.dex */
public class C1484b {

    /* renamed from: a */
    private static final String f9968a = "00:00:00:00:00:00";

    /* renamed from: c */
    private static C1484b f9969c;

    /* renamed from: b */
    private String f9970b;

    /* renamed from: a */
    public String m28705a() {
        return "000000000000000";
    }

    /* renamed from: b */
    public String m28703b() {
        return "000000000000000";
    }

    /* renamed from: a */
    public static C1484b m28704a(Context context) {
        if (f9969c == null) {
            f9969c = new C1484b(context);
        }
        return f9969c;
    }

    private C1484b(Context context) {
        try {
            try {
                this.f9970b = ((WifiManager) context.getApplicationContext().getSystemService("wifi")).getConnectionInfo().getMacAddress();
                if (!TextUtils.isEmpty(this.f9970b)) {
                    return;
                }
            } catch (Exception e) {
                C1487e.m28689a(e);
                if (!TextUtils.isEmpty(this.f9970b)) {
                    return;
                }
            }
            this.f9970b = f9968a;
        } catch (Throwable th) {
            if (TextUtils.isEmpty(this.f9970b)) {
                this.f9970b = f9968a;
            }
            throw th;
        }
    }

    /* renamed from: c */
    public String m28701c() {
        String str = m28703b() + "|";
        String a = m28705a();
        if (TextUtils.isEmpty(a)) {
            return str + "000000000000000";
        }
        return str + a;
    }

    /* renamed from: d */
    public String m28699d() {
        return this.f9970b;
    }

    /* renamed from: b */
    public static EnumC1486d m28702b(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getApplicationContext().getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.getType() == 0) {
                return EnumC1486d.m28695a(activeNetworkInfo.getSubtype());
            }
            if (activeNetworkInfo == null || activeNetworkInfo.getType() != 1) {
                return EnumC1486d.NONE;
            }
            return EnumC1486d.WIFI;
        } catch (Exception unused) {
            return EnumC1486d.NONE;
        }
    }

    /* renamed from: c */
    public static String m28700c(Context context) {
        return m28704a(context).m28701c().substring(0, 8);
    }

    /* renamed from: d */
    public static String m28698d(Context context) {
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

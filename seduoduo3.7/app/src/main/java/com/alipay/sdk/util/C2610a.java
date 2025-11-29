package com.alipay.sdk.util;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiManager;
import android.text.TextUtils;

/* renamed from: com.alipay.sdk.util.a */
/* loaded from: classes.dex */
public class C2610a {

    /* renamed from: a */
    public static C2610a f8937a;

    /* renamed from: b */
    public String f8938b;

    public C2610a(Context context) {
        try {
            try {
                this.f8938b = ((WifiManager) context.getApplicationContext().getSystemService("wifi")).getConnectionInfo().getMacAddress();
                if (!TextUtils.isEmpty(this.f8938b)) {
                    return;
                }
            } catch (Exception e) {
                C2613c.m35466a(e);
                if (!TextUtils.isEmpty(this.f8938b)) {
                    return;
                }
            }
            this.f8938b = "00:00:00:00:00:00";
        } catch (Throwable th) {
            if (TextUtils.isEmpty(this.f8938b)) {
                this.f8938b = "00:00:00:00:00:00";
            }
            throw th;
        }
    }

    /* renamed from: a */
    public static C2610a m35475a(Context context) {
        if (f8937a == null) {
            f8937a = new C2610a(context);
        }
        return f8937a;
    }

    /* renamed from: b */
    public static EnumC2614d m35473b(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getApplicationContext().getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.getType() == 0) {
                return EnumC2614d.m35460a(activeNetworkInfo.getSubtype());
            }
            if (activeNetworkInfo == null || activeNetworkInfo.getType() != 1) {
                return EnumC2614d.NONE;
            }
            return EnumC2614d.WIFI;
        } catch (Exception unused) {
            return EnumC2614d.NONE;
        }
    }

    /* renamed from: a */
    public String m35476a() {
        return "000000000000000";
    }

    /* renamed from: b */
    public String m35474b() {
        return "000000000000000";
    }

    /* renamed from: c */
    public String m35472c() {
        return this.f8938b;
    }

    /* renamed from: c */
    public static String m35471c(Context context) {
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

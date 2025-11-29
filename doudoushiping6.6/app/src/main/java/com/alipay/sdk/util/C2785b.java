package com.alipay.sdk.util;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiManager;
import android.text.TextUtils;
import com.sensorsdata.analytics.android.sdk.AopConstants;

/* renamed from: com.alipay.sdk.util.b */
/* loaded from: classes2.dex */
public class C2785b {

    /* renamed from: a */
    private static final String f5725a = "00:00:00:00:00:00";

    /* renamed from: c */
    private static C2785b f5726c;

    /* renamed from: b */
    private String f5727b;

    /* renamed from: a */
    public String m66593a() {
        return "000000000000000";
    }

    /* renamed from: b */
    public String m66591b() {
        return "000000000000000";
    }

    /* renamed from: a */
    public static C2785b m66592a(Context context) {
        if (f5726c == null) {
            f5726c = new C2785b(context);
        }
        return f5726c;
    }

    private C2785b(Context context) {
        try {
            try {
                this.f5727b = ((WifiManager) context.getApplicationContext().getSystemService(AopConstants.WIFI)).getConnectionInfo().getMacAddress();
                if (!TextUtils.isEmpty(this.f5727b)) {
                    return;
                }
            } catch (Exception e) {
                C2788e.m66577a(e);
                if (!TextUtils.isEmpty(this.f5727b)) {
                    return;
                }
            }
            this.f5727b = f5725a;
        } catch (Throwable th) {
            if (TextUtils.isEmpty(this.f5727b)) {
                this.f5727b = f5725a;
            }
            throw th;
        }
    }

    /* renamed from: c */
    public String m66589c() {
        String str = m66591b() + "|";
        String a = m66593a();
        if (TextUtils.isEmpty(a)) {
            return str + "000000000000000";
        }
        return str + a;
    }

    /* renamed from: d */
    public String m66587d() {
        return this.f5727b;
    }

    /* renamed from: b */
    public static EnumC2787d m66590b(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getApplicationContext().getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.getType() == 0) {
                return EnumC2787d.m66583a(activeNetworkInfo.getSubtype());
            }
            if (activeNetworkInfo == null || activeNetworkInfo.getType() != 1) {
                return EnumC2787d.NONE;
            }
            return EnumC2787d.WIFI;
        } catch (Exception unused) {
            return EnumC2787d.NONE;
        }
    }

    /* renamed from: c */
    public static String m66588c(Context context) {
        return m66592a(context).m66589c().substring(0, 8);
    }

    /* renamed from: d */
    public static String m66586d(Context context) {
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

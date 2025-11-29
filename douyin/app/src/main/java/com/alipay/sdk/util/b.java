package com.alipay.sdk.util;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiManager;
import android.text.TextUtils;

/* loaded from: classes.dex */
public class b {

    /* renamed from: b  reason: collision with root package name */
    private static final String f3176b = "00:00:00:00:00:00";

    /* renamed from: c  reason: collision with root package name */
    private static b f3177c;

    /* renamed from: a  reason: collision with root package name */
    private String f3178a;

    private b(Context context) {
        try {
            try {
                this.f3178a = ((WifiManager) context.getApplicationContext().getSystemService("wifi")).getConnectionInfo().getMacAddress();
                if (!TextUtils.isEmpty(this.f3178a)) {
                    return;
                }
            } catch (Exception e) {
                e.a(e);
                if (!TextUtils.isEmpty(this.f3178a)) {
                    return;
                }
            }
            this.f3178a = f3176b;
        } catch (Throwable th) {
            if (TextUtils.isEmpty(this.f3178a)) {
                this.f3178a = f3176b;
            }
            throw th;
        }
    }

    public static b a(Context context) {
        if (f3177c == null) {
            f3177c = new b(context);
        }
        return f3177c;
    }

    public static d b(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getApplicationContext().getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.getType() == 0) {
                return d.a(activeNetworkInfo.getSubtype());
            }
            if (activeNetworkInfo == null || activeNetworkInfo.getType() != 1) {
                return d.NONE;
            }
            return d.WIFI;
        } catch (Exception unused) {
            return d.NONE;
        }
    }

    public String a() {
        return "000000000000000";
    }

    public String b() {
        return "000000000000000";
    }

    public String c() {
        String str = b() + "|";
        String a2 = a();
        if (TextUtils.isEmpty(a2)) {
            return str + "000000000000000";
        }
        return str + a2;
    }

    public String d() {
        return this.f3178a;
    }

    public static String d(Context context) {
        if (context == null) {
            return "";
        }
        try {
            return context.getResources().getConfiguration().locale.toString();
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String c(Context context) {
        return a(context).c().substring(0, 8);
    }
}

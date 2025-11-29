package com.alipay.sdk.p210j;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;

/* renamed from: com.alipay.sdk.j.b */
/* loaded from: classes.dex */
public final class C1920b {

    /* renamed from: d */
    private static C1920b f8300d;

    /* renamed from: a */
    public String f8301a;

    /* renamed from: b */
    private String f8302b;

    /* renamed from: c */
    private String f8303c;

    /* renamed from: a */
    public static C1920b m16387a(Context context) {
        if (f8300d == null) {
            f8300d = new C1920b(context);
        }
        return f8300d;
    }

    private C1920b(Context context) {
        try {
            try {
                TelephonyManager telephonyManager = (TelephonyManager) context.getApplicationContext().getSystemService("phone");
                m16386a(telephonyManager.getDeviceId());
                String subscriberId = telephonyManager.getSubscriberId();
                if (subscriberId != null) {
                    subscriberId = (subscriberId + "000000000000000").substring(0, 15);
                }
                this.f8302b = subscriberId;
                this.f8301a = ((WifiManager) context.getApplicationContext().getSystemService("wifi")).getConnectionInfo().getMacAddress();
                if (!TextUtils.isEmpty(this.f8301a)) {
                    return;
                }
            } catch (Exception e) {
                e.printStackTrace();
                if (!TextUtils.isEmpty(this.f8301a)) {
                    return;
                }
            }
            this.f8301a = "00:00:00:00:00:00";
        } catch (Throwable th) {
            if (TextUtils.isEmpty(this.f8301a)) {
                this.f8301a = "00:00:00:00:00:00";
            }
            throw th;
        }
    }

    /* renamed from: a */
    public final String m16388a() {
        if (TextUtils.isEmpty(this.f8302b)) {
            this.f8302b = "000000000000000";
        }
        return this.f8302b;
    }

    /* renamed from: b */
    public final String m16385b() {
        if (TextUtils.isEmpty(this.f8303c)) {
            this.f8303c = "000000000000000";
        }
        return this.f8303c;
    }

    /* renamed from: a */
    private void m16386a(String str) {
        if (str != null) {
            byte[] bytes = str.getBytes();
            for (int i = 0; i < bytes.length; i++) {
                if (bytes[i] < 48 || bytes[i] > 57) {
                    bytes[i] = 48;
                }
            }
            String str2 = new String(bytes);
            str = (str2 + "000000000000000").substring(0, 15);
        }
        this.f8303c = str;
    }

    /* renamed from: b */
    public static EnumC1922d m16384b(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getApplicationContext().getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.getType() == 0) {
                return EnumC1922d.m16380a(activeNetworkInfo.getSubtype());
            }
            if (activeNetworkInfo == null || activeNetworkInfo.getType() != 1) {
                return EnumC1922d.NONE;
            }
            return EnumC1922d.WIFI;
        } catch (Exception unused) {
            return EnumC1922d.NONE;
        }
    }

    /* renamed from: c */
    public static String m16383c(Context context) {
        String str;
        C1920b a = m16387a(context);
        String str2 = a.m16385b() + "|";
        String a2 = a.m16388a();
        if (TextUtils.isEmpty(a2)) {
            str = str2 + "000000000000000";
        } else {
            str = str2 + a2;
        }
        return str.substring(0, 8);
    }

    /* renamed from: d */
    public static String m16382d(Context context) {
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

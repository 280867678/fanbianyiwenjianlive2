package com.taobao.sophix.p380d.p383c;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.taobao.sophix.p375b.C6729b;

/* renamed from: com.taobao.sophix.d.c.a */
/* loaded from: classes.dex */
public class C6742a {

    /* renamed from: a */
    private int f26473a;

    /* renamed from: b */
    private String f26474b;

    /* renamed from: c */
    private String f26475c;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.taobao.sophix.d.c.a$a */
    /* loaded from: classes.dex */
    public static final class C6744a {

        /* renamed from: a */
        private static final C6742a f26476a = new C6742a();
    }

    private C6742a() {
        this.f26473a = 0;
        this.f26474b = "UNKNOWN";
        this.f26475c = "UNKNOWN";
    }

    /* renamed from: a */
    public static C6742a m4785a() {
        return C6744a.f26476a;
    }

    /* renamed from: b */
    private void m4782b(Context context) {
        int m4776f = m4776f(context);
        this.f26473a = m4776f;
        if (m4776f == 1) {
            this.f26474b = m4778d(context);
            this.f26475c = m4777e(context);
        } else if (m4776f == 2 || m4776f == 3 || m4776f == 4) {
            this.f26474b = m4780c(context);
        }
        if (TextUtils.isEmpty(this.f26474b)) {
            this.f26474b = "UNKNOWN";
        }
    }

    /* renamed from: c */
    private String m4780c(Context context) {
        try {
            String simOperator = ((TelephonyManager) context.getSystemService("phone")).getSimOperator();
            if (!TextUtils.isEmpty(simOperator)) {
                return simOperator;
            }
        } catch (Throwable unused) {
        }
        return String.valueOf(0);
    }

    /* renamed from: d */
    private String m4778d(Context context) {
        try {
            WifiInfo connectionInfo = ((WifiManager) C6729b.f26429b.getSystemService(NetworkUtil.NETWORK_TYPE_WIFI)).getConnectionInfo();
            if (connectionInfo == null) {
                return null;
            }
            return connectionInfo.getSSID();
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: e */
    private String m4777e(Context context) {
        try {
            WifiInfo connectionInfo = ((WifiManager) C6729b.f26429b.getSystemService(NetworkUtil.NETWORK_TYPE_WIFI)).getConnectionInfo();
            if (connectionInfo == null) {
                return null;
            }
            return connectionInfo.getBSSID();
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: f */
    private int m4776f(Context context) {
        ConnectivityManager connectivityManager;
        try {
            connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        } catch (Exception unused) {
        }
        if (connectivityManager == null) {
            return 0;
        }
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        if (activeNetworkInfo != null && activeNetworkInfo.isAvailable() && activeNetworkInfo.isConnected()) {
            if (activeNetworkInfo.getType() == 1) {
                return 1;
            }
            if (activeNetworkInfo.getType() != 0) {
                return 0;
            }
            switch (activeNetworkInfo.getSubtype()) {
                case 1:
                case 2:
                case 4:
                case 7:
                case 11:
                    return 2;
                case 3:
                case 5:
                case 6:
                case 8:
                case 9:
                case 10:
                case 15:
                    return 3;
                case 12:
                case 14:
                default:
                    return 0;
                case 13:
                    return 4;
            }
        }
        return 255;
    }

    /* renamed from: a */
    public void m4784a(Context context) {
        m4782b(context);
    }

    /* renamed from: b */
    public String m4783b() {
        return this.f26474b;
    }

    /* renamed from: c */
    public int m4781c() {
        return this.f26473a;
    }

    /* renamed from: d */
    public String m4779d() {
        int m4781c = m4785a().m4781c();
        return m4781c != 1 ? m4781c != 2 ? m4781c != 3 ? m4781c != 4 ? "UNKNOWN" : "4G" : "3G" : "2G" : "WIFI";
    }
}

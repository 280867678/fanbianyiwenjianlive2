package com.taobao.sophix.p376d.p379c;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.taobao.sophix.p371b.C6360b;

/* renamed from: com.taobao.sophix.d.c.a */
/* loaded from: classes.dex */
public class C6373a {

    /* renamed from: a */
    private int f23558a;

    /* renamed from: b */
    private String f23559b;

    /* renamed from: c */
    private String f23560c;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.taobao.sophix.d.c.a$a */
    /* loaded from: classes.dex */
    public static final class C6375a {

        /* renamed from: a */
        private static final C6373a f23561a = new C6373a();
    }

    private C6373a() {
        this.f23558a = 0;
        this.f23559b = "UNKNOWN";
        this.f23560c = "UNKNOWN";
    }

    /* renamed from: a */
    public static C6373a m27448a() {
        return C6375a.f23561a;
    }

    /* renamed from: b */
    private void m27449b(Context context) {
        int m27453f = m27453f(context);
        this.f23558a = m27453f;
        if (m27453f == 1) {
            this.f23559b = m27451d(context);
            this.f23560c = m27452e(context);
        } else if (m27453f == 2 || m27453f == 3 || m27453f == 4) {
            this.f23559b = m27450c(context);
        }
        if (TextUtils.isEmpty(this.f23559b)) {
            this.f23559b = "UNKNOWN";
        }
    }

    /* renamed from: c */
    private String m27450c(Context context) {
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
    private String m27451d(Context context) {
        try {
            WifiInfo connectionInfo = ((WifiManager) C6360b.f23514b.getSystemService(NetworkUtil.NETWORK_TYPE_WIFI)).getConnectionInfo();
            if (connectionInfo == null) {
                return null;
            }
            return connectionInfo.getSSID();
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: e */
    private String m27452e(Context context) {
        try {
            WifiInfo connectionInfo = ((WifiManager) C6360b.f23514b.getSystemService(NetworkUtil.NETWORK_TYPE_WIFI)).getConnectionInfo();
            if (connectionInfo == null) {
                return null;
            }
            return connectionInfo.getBSSID();
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: f */
    private int m27453f(Context context) {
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
    public void mo23348a(Context context) {
        m27449b(context);
    }

    /* renamed from: b */
    public String mo23349b() {
        return this.f23559b;
    }

    /* renamed from: c */
    public int mo23350c() {
        return this.f23558a;
    }

    /* renamed from: d */
    public String mo23351d() {
        int mo23350c = m27448a().mo23350c();
        return mo23350c != 1 ? mo23350c != 2 ? mo23350c != 3 ? mo23350c != 4 ? "UNKNOWN" : "4G" : "3G" : "2G" : "WIFI";
    }
}

package com.taobao.sophix.p375d.p378c;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.taobao.sophix.p370b.C6387b;

/* renamed from: com.taobao.sophix.d.c.a */
/* loaded from: classes.dex */
public class C6400a {

    /* renamed from: a */
    private int f25715a;

    /* renamed from: b */
    private String f25716b;

    /* renamed from: c */
    private String f25717c;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.taobao.sophix.d.c.a$a */
    /* loaded from: classes.dex */
    public static final class C6402a {

        /* renamed from: a */
        private static final C6400a f25718a = new C6400a();
    }

    private C6400a() {
        this.f25715a = 0;
        this.f25716b = "UNKNOWN";
        this.f25717c = "UNKNOWN";
    }

    /* renamed from: a */
    public static C6400a m4656a() {
        return C6402a.f25718a;
    }

    /* renamed from: b */
    private void m4653b(Context context) {
        int m4647f = m4647f(context);
        this.f25715a = m4647f;
        if (m4647f == 1) {
            this.f25716b = m4649d(context);
            this.f25717c = m4648e(context);
        } else if (m4647f == 2 || m4647f == 3 || m4647f == 4) {
            this.f25716b = m4651c(context);
        }
        if (TextUtils.isEmpty(this.f25716b)) {
            this.f25716b = "UNKNOWN";
        }
    }

    /* renamed from: c */
    private String m4651c(Context context) {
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
    private String m4649d(Context context) {
        try {
            WifiInfo connectionInfo = ((WifiManager) C6387b.f25671b.getSystemService(NetworkUtil.NETWORK_TYPE_WIFI)).getConnectionInfo();
            if (connectionInfo == null) {
                return null;
            }
            return connectionInfo.getSSID();
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: e */
    private String m4648e(Context context) {
        try {
            WifiInfo connectionInfo = ((WifiManager) C6387b.f25671b.getSystemService(NetworkUtil.NETWORK_TYPE_WIFI)).getConnectionInfo();
            if (connectionInfo == null) {
                return null;
            }
            return connectionInfo.getBSSID();
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: f */
    private int m4647f(Context context) {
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
    public void m4655a(Context context) {
        m4653b(context);
    }

    /* renamed from: b */
    public String m4654b() {
        return this.f25716b;
    }

    /* renamed from: c */
    public int m4652c() {
        return this.f25715a;
    }

    /* renamed from: d */
    public String m4650d() {
        int m4652c = m4656a().m4652c();
        return m4652c != 1 ? m4652c != 2 ? m4652c != 3 ? m4652c != 4 ? "UNKNOWN" : "4G" : "3G" : "2G" : "WIFI";
    }
}

package com.youdao.sdk.app.other;

import android.content.Context;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.youdao.sdk.app.other.h;
import java.net.NetworkInterface;
import java.net.SocketException;

/* loaded from: classes2.dex */
public abstract class l extends g {
    protected Context b;
    protected String c;
    protected String d;
    protected WifiManager e;

    public l(Context context) {
        this.b = context;
        TelephonyManager telephonyManager = (TelephonyManager) this.b.getSystemService("phone");
        this.e = (WifiManager) context.getSystemService("wifi");
    }

    public static String b() {
        byte[] hardwareAddress;
        StringBuffer stringBuffer = new StringBuffer();
        try {
            NetworkInterface byName = NetworkInterface.getByName("eth1");
            if (byName == null) {
                byName = NetworkInterface.getByName("wlan0");
            }
            if (!(byName == null || (hardwareAddress = byName.getHardwareAddress()) == null || hardwareAddress.length == 0)) {
                int length = hardwareAddress.length;
                for (int i = 0; i < length; i++) {
                    stringBuffer.append(String.format("%02X:", Byte.valueOf(hardwareAddress[i])));
                }
                if (stringBuffer.length() > 0) {
                    stringBuffer.deleteCharAt(stringBuffer.length() - 1);
                }
                return stringBuffer.toString();
            }
            return "02:00:00:00:00:00";
        } catch (SocketException e) {
            ro.b("Exception encounted", e);
            return "02:00:00:00:00:00";
        }
    }

    private int n(String str) {
        return Math.min(3, str.length());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(float f) {
        a("sc_a", "" + f);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void d(String str) {
        a("appKey", str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void e(String str) {
        a("cn", str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void f(String str) {
        a("imei", str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void g(String str) {
        a("iso", str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void h(String str) {
        a("q", str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void i(String str) {
        a("mcc", str == null ? "" : str.substring(0, n(str)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void j(String str) {
        a("mnc", str == null ? "" : str.substring(n(str)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void k(String str) {
        a("o", str);
    }

    public void l(String str) {
        a("pkn", str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void m(String str) {
        a("z", str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(h.a aVar) {
        a("ct", aVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(int i) {
        a("dct", String.valueOf(i));
    }

    private void a(String str, h.a aVar) {
        a(str, aVar.toString());
    }

    public void a() {
        WifiManager wifiManager = this.e;
        if (wifiManager != null) {
            WifiInfo wifiInfo = null;
            try {
                wifiInfo = wifiManager.getConnectionInfo();
            } catch (Exception e) {
                ro.a("Unable to fectch connection wifi info", e);
            }
            if (wifiInfo != null) {
                String str = "";
                StringBuilder sb = new StringBuilder(str);
                String macAddress = wifiInfo.getMacAddress();
                if (TextUtils.isEmpty(macAddress) || "02:00:00:00:00:00".equals(macAddress)) {
                    macAddress = b();
                }
                sb.append(macAddress);
                sb.append(",");
                if (wifiInfo.getSSID() != null) {
                    str = wifiInfo.getSSID();
                }
                sb.append(str);
                a("wifi", sb.toString());
            }
        }
    }
}

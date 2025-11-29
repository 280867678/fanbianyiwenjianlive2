package e.x.a.a.j;

import android.content.Context;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.youdao.sdk.app.other.h;
import e.c.a.k.q;
import e.x.a.b.f;
import java.net.NetworkInterface;
import java.net.SocketException;

/* loaded from: classes2.dex */
public abstract class k extends g {

    /* renamed from: b  reason: collision with root package name */
    public Context f14246b;

    /* renamed from: c  reason: collision with root package name */
    public String f14247c;

    /* renamed from: d  reason: collision with root package name */
    public String f14248d;

    /* renamed from: e  reason: collision with root package name */
    public WifiManager f14249e;

    public k(Context context) {
        this.f14246b = context;
        TelephonyManager telephonyManager = (TelephonyManager) this.f14246b.getSystemService("phone");
        this.f14249e = (WifiManager) context.getSystemService("wifi");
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
                for (int i2 = 0; i2 < length; i2++) {
                    stringBuffer.append(String.format("%02X:", Byte.valueOf(hardwareAddress[i2])));
                }
                if (stringBuffer.length() > 0) {
                    stringBuffer.deleteCharAt(stringBuffer.length() - 1);
                }
                return stringBuffer.toString();
            }
            return "02:00:00:00:00:00";
        } catch (SocketException e2) {
            f.b("Exception encounted", e2);
            return "02:00:00:00:00:00";
        }
    }

    public void a(float f2) {
        a("sc_a", "" + f2);
    }

    public final int d(String str) {
        return Math.min(3, str.length());
    }

    public void e(String str) {
        a("appKey", str);
    }

    public void f(String str) {
        a("cn", str);
    }

    public void g(String str) {
        a("imei", str);
    }

    public void h(String str) {
        a("iso", str);
    }

    public void i(String str) {
        a(q.f8590a, str);
    }

    public void j(String str) {
        a("mcc", str == null ? "" : str.substring(0, d(str)));
    }

    public void k(String str) {
        a("mnc", str == null ? "" : str.substring(d(str)));
    }

    public void l(String str) {
        a("o", str);
    }

    public void m(String str) {
        a("pkn", str);
    }

    public void n(String str) {
        a("z", str);
    }

    public void a(h.a aVar) {
        a("ct", aVar);
    }

    public void a(int i2) {
        a("dct", String.valueOf(i2));
    }

    public final void a(String str, h.a aVar) {
        a(str, aVar.toString());
    }

    public void a() {
        WifiManager wifiManager = this.f14249e;
        if (wifiManager != null) {
            WifiInfo wifiInfo = null;
            try {
                wifiInfo = wifiManager.getConnectionInfo();
            } catch (Exception e2) {
                f.a("Unable to fectch connection wifi info", e2);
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

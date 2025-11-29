package p067e.p475x.p476a.p477a.p478j;

import android.content.Context;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.youdao.sdk.app.other.C3903h;
import java.net.NetworkInterface;
import java.net.SocketException;
import p067e.p103c.p104a.p113k.EncryptManager;
import p067e.p475x.p476a.p479b.C6137f;

/* renamed from: e.x.a.a.j.k */
/* loaded from: classes2.dex */
public abstract class AbstractC6126k extends AbstractC6121g {

    /* renamed from: b */
    public Context f20509b;

    /* renamed from: c */
    public String f20510c;

    /* renamed from: d */
    public String f20511d;

    /* renamed from: e */
    public WifiManager f20512e;

    public AbstractC6126k(Context context) {
        this.f20509b = context;
        TelephonyManager telephonyManager = (TelephonyManager) this.f20509b.getSystemService("phone");
        this.f20512e = (WifiManager) context.getSystemService("wifi");
    }

    /* renamed from: b */
    public static String m757b() {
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
            C6137f.m725b("Exception encounted", e);
            return "02:00:00:00:00:00";
        }
    }

    /* renamed from: a */
    public void m761a(float f) {
        m775a("sc_a", "" + f);
    }

    /* renamed from: d */
    public final int m756d(String str) {
        return Math.min(3, str.length());
    }

    /* renamed from: e */
    public void m755e(String str) {
        m775a("appKey", str);
    }

    /* renamed from: f */
    public void m754f(String str) {
        m775a("cn", str);
    }

    /* renamed from: g */
    public void m753g(String str) {
        m775a("imei", str);
    }

    /* renamed from: h */
    public void m752h(String str) {
        m775a("iso", str);
    }

    /* renamed from: i */
    public void m751i(String str) {
        m775a(EncryptManager.f13051a, str);
    }

    /* renamed from: j */
    public void m750j(String str) {
        m775a("mcc", str == null ? "" : str.substring(0, m756d(str)));
    }

    /* renamed from: k */
    public void m749k(String str) {
        m775a("mnc", str == null ? "" : str.substring(m756d(str)));
    }

    /* renamed from: l */
    public void m748l(String str) {
        m775a("o", str);
    }

    /* renamed from: m */
    public void m747m(String str) {
        m775a("pkn", str);
    }

    /* renamed from: n */
    public void m746n(String str) {
        m775a("z", str);
    }

    /* renamed from: a */
    public void m759a(C3903h.EnumC3904a aVar) {
        m758a("ct", aVar);
    }

    /* renamed from: a */
    public void m760a(int i) {
        m775a("dct", String.valueOf(i));
    }

    /* renamed from: a */
    public final void m758a(String str, C3903h.EnumC3904a aVar) {
        m775a(str, aVar.toString());
    }

    /* renamed from: a */
    public void m762a() {
        WifiManager wifiManager = this.f20512e;
        if (wifiManager != null) {
            WifiInfo wifiInfo = null;
            try {
                wifiInfo = wifiManager.getConnectionInfo();
            } catch (Exception e) {
                C6137f.m727a("Unable to fectch connection wifi info", e);
            }
            if (wifiInfo != null) {
                String str = "";
                StringBuilder sb = new StringBuilder(str);
                String macAddress = wifiInfo.getMacAddress();
                if (TextUtils.isEmpty(macAddress) || "02:00:00:00:00:00".equals(macAddress)) {
                    macAddress = m757b();
                }
                sb.append(macAddress);
                sb.append(",");
                if (wifiInfo.getSSID() != null) {
                    str = wifiInfo.getSSID();
                }
                sb.append(str);
                m775a("wifi", sb.toString());
            }
        }
    }
}

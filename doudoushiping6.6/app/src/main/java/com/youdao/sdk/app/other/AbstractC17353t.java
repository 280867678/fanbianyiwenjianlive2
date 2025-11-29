package com.youdao.sdk.app.other;

import android.content.Context;
import android.location.Location;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.sensorsdata.analytics.android.sdk.AopConstants;
import com.wilbur.clingdemo.p436a.C16597c;
import com.xiaomi.mipush.sdk.C16737c;
import com.youdao.sdk.app.other.C17339h;
import com.youdao.sdk.p449a.C17316h;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Map;

/* renamed from: com.youdao.sdk.app.other.t */
/* loaded from: classes5.dex */
public abstract class AbstractC17353t extends AbstractC17338g {

    /* renamed from: h */
    public static final String f55153h = "00";

    /* renamed from: i */
    public static final String f55154i = "01";

    /* renamed from: j */
    public static final String f55155j = "03";

    /* renamed from: b */
    protected Context f55156b;

    /* renamed from: c */
    protected String f55157c;

    /* renamed from: d */
    protected String f55158d;

    /* renamed from: e */
    protected Location f55159e;

    /* renamed from: f */
    protected TelephonyManager f55160f;

    /* renamed from: g */
    protected WifiManager f55161g;

    /* renamed from: a */
    public abstract Map<String, String> mo18650a();

    @Deprecated
    /* renamed from: d */
    public AbstractC17353t m18639d(boolean z) {
        return this;
    }

    public AbstractC17353t(Context context) {
        this.f55156b = context;
        this.f55160f = (TelephonyManager) this.f55156b.getSystemService("phone");
        this.f55161g = (WifiManager) context.getSystemService(AopConstants.WIFI);
    }

    /* renamed from: g */
    public AbstractC17353t mo18638g(String str) {
        this.f55157c = str;
        return this;
    }

    /* renamed from: h */
    public AbstractC17353t m18637h(String str) {
        this.f55158d = str;
        return this;
    }

    /* renamed from: a */
    public AbstractC17353t m18647a(Location location) {
        this.f55159e = location;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: i */
    public void m18636i(String str) {
        m18701a("appKey", str);
    }

    /* renamed from: j */
    protected void mo18635j(String str) {
        m18701a("nv", str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: k */
    public void m18634k(String str) {
        m18701a("q", str);
    }

    /* renamed from: b */
    protected void m18643b(Location location) {
        if (location != null) {
            m18701a("ll", location.getLatitude() + C16737c.f52602r + location.getLongitude());
            StringBuilder sb = new StringBuilder();
            sb.append("");
            sb.append((int) location.getAccuracy());
            m18701a("lla", sb.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: l */
    public void m18633l(String str) {
        m18701a("z", str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: m */
    public void m18632m(String str) {
        m18701a("o", str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m18649a(float f) {
        m18701a("sc_a", "" + f);
    }

    /* renamed from: c */
    protected void m18641c(boolean z) {
        if (z) {
            m18701a("mr", "1");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: n */
    public void m18631n(String str) {
        m18701a("mcc", str == null ? "" : str.substring(0, m18625t(str)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: o */
    public void m18630o(String str) {
        m18701a("mnc", str == null ? "" : str.substring(m18625t(str)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: p */
    public void m18629p(String str) {
        m18701a("iso", str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: q */
    public void m18628q(String str) {
        m18701a("cn", str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m18646a(C17339h.EnumC17340a aVar) {
        m18645a("ct", aVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m18648a(int i) {
        m18701a("dct", String.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: r */
    public void m18627r(String str) {
        m18701a("imei", str);
    }

    /* renamed from: a */
    private void m18645a(String str, C17339h.EnumC17340a aVar) {
        m18701a(str, aVar.toString());
    }

    /* renamed from: t */
    private int m18625t(String str) {
        return Math.min(3, str.length());
    }

    /* renamed from: b */
    public void m18644b() {
        WifiManager wifiManager = this.f55161g;
        if (wifiManager != null) {
            WifiInfo wifiInfo = null;
            try {
                wifiInfo = wifiManager.getConnectionInfo();
            } catch (Exception e) {
                C17316h.m18786c("Unable to fectch connection wifi info", e);
            }
            if (wifiInfo != null) {
                String str = "";
                StringBuilder sb = new StringBuilder(str);
                String macAddress = wifiInfo.getMacAddress();
                if (TextUtils.isEmpty(macAddress) || "02:00:00:00:00:00".equals(macAddress)) {
                    macAddress = m18642c();
                }
                sb.append(macAddress);
                sb.append(C16737c.f52602r);
                if (wifiInfo.getSSID() != null) {
                    str = wifiInfo.getSSID();
                }
                sb.append(str);
                m18701a(AopConstants.WIFI, sb.toString());
            }
        }
    }

    /* renamed from: c */
    public static String m18642c() {
        byte[] hardwareAddress;
        StringBuffer stringBuffer = new StringBuffer();
        try {
            NetworkInterface byName = NetworkInterface.getByName("eth1");
            if (byName == null) {
                byName = NetworkInterface.getByName(C16597c.f52142a);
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
            C17316h.m18780f("Exception encounted", e);
            return "02:00:00:00:00:00";
        }
    }

    /* renamed from: d */
    protected String m18640d() {
        String networkOperator = this.f55160f.getNetworkOperator();
        return (this.f55160f.getPhoneType() == 2 && this.f55160f.getSimState() == 5) ? this.f55160f.getSimOperator() : networkOperator;
    }

    /* renamed from: s */
    public void m18626s(String str) {
        m18701a("pkn", str);
    }
}

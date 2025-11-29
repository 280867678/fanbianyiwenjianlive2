package p067e.p475x.p476a.p477a.p478j;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiManager;
import java.util.Map;
import p067e.p475x.p476a.p479b.C6136e;

/* renamed from: e.x.a.a.j.a */
/* loaded from: classes2.dex */
public class C6113a {

    /* renamed from: a */
    public Context f20485a;

    public C6113a(Context context) {
        this.f20485a = context;
    }

    /* renamed from: a */
    public String m795a() {
        return "1.1";
    }

    /* renamed from: b */
    public Map<String, String> m794b() {
        return new C6136e(this.f20485a).m734c();
    }

    /* renamed from: c */
    public String m793c() {
        String ssid = ((WifiManager) this.f20485a.getSystemService("wifi")).getConnectionInfo().getSSID();
        return ssid == null ? "" : (!ssid.startsWith("\"") || !ssid.endsWith("\"")) ? ssid : ssid.substring(1, ssid.length() - 1);
    }

    /* renamed from: d */
    public String m792d() {
        NetworkInfo activeNetworkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) this.f20485a.getSystemService("connectivity");
        if (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null) {
            return "unknown";
        }
        int type = activeNetworkInfo.getType();
        if (type != 0) {
            return type != 1 ? activeNetworkInfo.getTypeName() : "wifi";
        }
        switch (activeNetworkInfo.getSubtype()) {
            case 0:
                return "unknown";
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
                return "2g";
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
                return "3g";
            case 13:
                return "4g";
            default:
                return activeNetworkInfo.getTypeName();
        }
    }
}

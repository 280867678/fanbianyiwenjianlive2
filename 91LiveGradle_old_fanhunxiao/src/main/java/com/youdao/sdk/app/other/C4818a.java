package com.youdao.sdk.app.other;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiManager;
import com.youdao.sdk.common.YDUrlGenerator;
import java.util.Map;

/* renamed from: com.youdao.sdk.app.other.a */
public class C4818a {

    /* renamed from: a */
    private Context f2896a;

    /* renamed from: a */
    public String mo53197a() {
        return "1.1";
    }

    public C4818a(Context context) {
        this.f2896a = context;
    }

    /* renamed from: b */
    public Map<String, String> mo53198b() {
        return new YDUrlGenerator(this.f2896a).generateUrlMap();
    }

    /* renamed from: c */
    public String mo53199c() {
        String ssid = ((WifiManager) this.f2896a.getSystemService("wifi")).getConnectionInfo().getSSID();
        if (ssid == null) {
            return "";
        }
        return (!ssid.startsWith("\"") || !ssid.endsWith("\"")) ? ssid : ssid.substring(1, ssid.length() - 1);
    }

    /* renamed from: d */
    public String mo53200d() {
        NetworkInfo activeNetworkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) this.f2896a.getSystemService("connectivity");
        if (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null) {
            return "unknown";
        }
        int type = activeNetworkInfo.getType();
        if (type == 0) {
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
        } else if (type != 1) {
            return activeNetworkInfo.getTypeName();
        } else {
            return "wifi";
        }
    }
}

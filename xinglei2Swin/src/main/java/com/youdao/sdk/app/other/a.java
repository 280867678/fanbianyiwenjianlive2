package com.youdao.sdk.app.other;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiManager;
import com.slzhibo.library.analytics.AopConstants;
import com.youdao.sdk.common.YDUrlGenerator;
import java.util.Map;

public class a {
    private Context a;

    public String a() {
        return "1.1";
    }

    public a(Context context) {
        this.a = context;
    }

    public Map<String, String> b() {
        return new YDUrlGenerator(this.a).generateUrlMap();
    }

    public String c() {
        String ssid = ((WifiManager) this.a.getSystemService(AopConstants.WIFI)).getConnectionInfo().getSSID();
        if (ssid == null) {
            return "";
        }
        String str = "\"";
        if (ssid.startsWith(str) && ssid.endsWith(str)) {
            ssid = ssid.substring(1, ssid.length() - 1);
        }
        return ssid;
    }

    public String d() {
        ConnectivityManager connectivityManager = (ConnectivityManager) this.a.getSystemService("connectivity");
        String str = "unknown";
        if (connectivityManager == null) {
            return str;
        }
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        if (activeNetworkInfo == null) {
            return str;
        }
        int type = activeNetworkInfo.getType();
        if (type == 0) {
            switch (activeNetworkInfo.getSubtype()) {
                case 0:
                    return str;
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
            return AopConstants.WIFI;
        }
    }
}

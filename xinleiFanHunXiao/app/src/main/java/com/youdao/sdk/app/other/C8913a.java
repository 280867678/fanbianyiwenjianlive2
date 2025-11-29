package com.youdao.sdk.app.other;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiManager;
import com.slzhibo.library.analytics.AopConstants;
import com.youdao.sdk.common.YDUrlGenerator;
import java.util.Map;

/* renamed from: com.youdao.sdk.app.other.a */
/* loaded from: classes14.dex */
public class C8913a {

    /* renamed from: a */
    private Context f4162a;

    /* renamed from: a */
    public String m358a() {
        return "1.1";
    }

    public C8913a(Context context) {
        this.f4162a = context;
    }

    /* renamed from: b */
    public Map<String, String> m357b() {
        return new YDUrlGenerator(this.f4162a).generateUrlMap();
    }

    /* renamed from: c */
    public String m356c() {
        String ssid = ((WifiManager) this.f4162a.getSystemService(AopConstants.WIFI)).getConnectionInfo().getSSID();
        return ssid == null ? "" : (!ssid.startsWith("\"") || !ssid.endsWith("\"")) ? ssid : ssid.substring(1, ssid.length() - 1);
    }

    /* renamed from: d */
    public String m355d() {
        NetworkInfo activeNetworkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) this.f4162a.getSystemService("connectivity");
        if (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null) {
            return "unknown";
        }
        int type = activeNetworkInfo.getType();
        if (type != 0) {
            return type != 1 ? activeNetworkInfo.getTypeName() : AopConstants.WIFI;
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

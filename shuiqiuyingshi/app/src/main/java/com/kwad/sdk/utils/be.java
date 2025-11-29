package com.kwad.sdk.utils;

import android.content.Context;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.kwad.sdk.api.SdkConfig;
import com.kwad.sdk.service.ServiceProvider;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class be {

    /* renamed from: a */
    private static boolean f3739a = true;

    /* renamed from: b */
    private static boolean f3740b;
    private static final List<a> c = new ArrayList();

    /* loaded from: classes6.dex */
    public static class a implements com.kwad.sdk.core.b {

        /* renamed from: a */
        public int f3741a;

        /* renamed from: b */
        public String f3742b;
        public String c;

        @Override // com.kwad.sdk.core.b
        public final void parseJson(JSONObject jSONObject) {
        }

        @Override // com.kwad.sdk.core.b
        public final JSONObject toJson() {
            JSONObject jSONObject = new JSONObject();
            r.a(jSONObject, "level", this.f3741a);
            r.a(jSONObject, "ssid", this.f3742b);
            r.a(jSONObject, "bssid", this.c);
            return jSONObject;
        }
    }

    public static List<a> a(Context context, int i) {
        WifiManager wifiManager;
        if (an.k()) {
            return new ArrayList();
        }
        if (!f3740b && f3739a) {
            List<a> list = c;
            if (list.isEmpty() && context != null) {
                if (((com.kwad.sdk.service.kwai.f) ServiceProvider.a(com.kwad.sdk.service.kwai.f.class)).a(32L)) {
                    return list;
                }
                try {
                } catch (Exception e) {
                    f3740b = true;
                    com.kwad.sdk.core.d.b.b(e);
                }
                if (a(context) || (wifiManager = (WifiManager) context.getApplicationContext().getSystemService(NetworkUtil.NETWORK_TYPE_WIFI)) == null) {
                    return list;
                }
                WifiInfo connectionInfo = wifiManager.getConnectionInfo();
                List<ScanResult> scanResults = wifiManager.getScanResults();
                if (scanResults != null) {
                    for (ScanResult scanResult : scanResults) {
                        a aVar = new a();
                        aVar.f3742b = scanResult.SSID;
                        aVar.c = scanResult.BSSID;
                        aVar.f3741a = scanResult.level;
                        if (connectionInfo.getBSSID() == null || scanResult.BSSID == null || !TextUtils.equals(connectionInfo.getBSSID().replace("\"", ""), scanResult.BSSID.replace("\"", "")) || connectionInfo.getSSID() == null || scanResult.SSID == null || !TextUtils.equals(connectionInfo.getSSID().replace("\"", ""), scanResult.SSID.replace("\"", ""))) {
                            c.add(aVar);
                        } else {
                            c.add(0, aVar);
                        }
                        List<a> list2 = c;
                        if (list2.size() >= i) {
                            return list2;
                        }
                    }
                }
                return c;
            }
        }
        return c;
    }

    public static void a(SdkConfig sdkConfig) {
        f3739a = sdkConfig.canReadNearbyWifiList();
    }

    public static boolean a(Context context) {
        return (context.getApplicationInfo().targetSdkVersion < 29 || Build.VERSION.SDK_INT < 29) ? Build.VERSION.SDK_INT >= 23 && ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_FINE_LOCATION") == -1 && ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_COARSE_LOCATION") == -1 : ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_FINE_LOCATION") == -1;
    }
}

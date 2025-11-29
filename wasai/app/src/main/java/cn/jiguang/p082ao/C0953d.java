package cn.jiguang.p082ao;

import android.content.Context;
import android.net.wifi.ScanResult;
import android.net.wifi.SupplicantState;
import android.net.wifi.WifiConfiguration;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.text.TextUtils;
import cn.jiguang.p083ap.C0957c;
import cn.jiguang.p085ar.C0972a;
import cn.jiguang.p116f.C1189g;
import cn.jiguang.p125o.C1232d;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* renamed from: cn.jiguang.ao.d */
/* loaded from: classes.dex */
class C0953d {

    /* renamed from: a */
    private Context f5293a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0953d(Context context) {
        this.f5293a = context;
    }

    /* renamed from: a */
    private String m20766a(Context context) {
        WifiManager wifiManager;
        WifiInfo connectionInfo;
        String str = "";
        if (Build.VERSION.SDK_INT < 29 || (wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi")) == null || (connectionInfo = wifiManager.getConnectionInfo()) == null) {
            return str;
        }
        if (connectionInfo.getSupplicantState() == SupplicantState.COMPLETED) {
            str = connectionInfo.getSSID();
        }
        int networkId = connectionInfo.getNetworkId();
        for (WifiConfiguration wifiConfiguration : wifiManager.getConfiguredNetworks()) {
            if (wifiConfiguration.networkId == networkId) {
                str = wifiConfiguration.SSID;
            }
        }
        C0972a.m20678b("JLocationWifi", "ssid is " + str);
        return str.replace("\"", "");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public List<C0957c> m20767a(int i) {
        String str;
        String str2;
        if (!C1232d.m19081m(this.f5293a)) {
            return null;
        }
        WifiManager wifiManager = (WifiManager) this.f5293a.getApplicationContext().getSystemService("wifi");
        if (wifiManager == null) {
            C0972a.m20675e("JLocationWifi", "get wifiManager failed");
            return null;
        } else if (!wifiManager.isWifiEnabled()) {
            return null;
        } else {
            ArrayList arrayList = new ArrayList();
            WifiInfo connectionInfo = wifiManager.getConnectionInfo();
            C0957c cVar = new C0957c();
            cVar.f5311a = C1232d.m19087h(this.f5293a);
            cVar.f5312b = C1189g.m19418b((TextUtils.isEmpty(connectionInfo.getSSID()) || "<unknown ssid>".equals(connectionInfo.getSSID())) ? m20766a(this.f5293a) : connectionInfo.getSSID());
            cVar.f5313c = "connect";
            cVar.f5314d = connectionInfo.getRssi();
            cVar.f5315e = connectionInfo.getBSSID();
            C0972a.m20678b("JLocationWifi", "connectingWifi:" + cVar.toString());
            arrayList.add(cVar);
            if (Build.VERSION.SDK_INT >= 23 && !C1232d.m19125a(this.f5293a, "android.permission.ACCESS_COARSE_LOCATION") && !C1232d.m19125a(this.f5293a, "android.permission.ACCESS_FINE_LOCATION")) {
                str = "JLocationWifi";
                str2 = "scan wifi list failed because has no Manifest.permission.LOCATION";
            } else {
                List<ScanResult> scanResults = wifiManager.getScanResults();
                if (scanResults == null || scanResults.size() == 0) {
                    str = "JLocationWifi";
                    str2 = "scan wifi list failed";
                } else {
                    C0972a.m20678b("JLocationWifi", "scan wifi list success:" + scanResults);
                    ArrayList<ScanResult> arrayList2 = new ArrayList(scanResults);
                    for (ScanResult scanResult : arrayList2) {
                        if ((!cVar.f5312b.equals(C1232d.m19096e(scanResult.SSID)) || !cVar.f5315e.equals(scanResult.BSSID)) && scanResult.level >= -200) {
                            for (ScanResult scanResult2 : arrayList2) {
                                if (scanResult2 != scanResult && scanResult.SSID.equals(scanResult2.SSID) && scanResult.BSSID.equals(scanResult2.BSSID)) {
                                    scanResults.remove(scanResult);
                                }
                            }
                        } else {
                            scanResults.remove(scanResult);
                        }
                    }
                    arrayList2.clear();
                    Collections.sort(scanResults, new Comparator<ScanResult>() { // from class: cn.jiguang.ao.d.1
                        /* renamed from: a */
                        public int compare(ScanResult scanResult3, ScanResult scanResult4) {
                            return scanResult4.level - scanResult3.level;
                        }
                    });
                    for (int i2 = 0; i2 < scanResults.size() && i2 != i - 1; i2++) {
                        ScanResult scanResult3 = scanResults.get(i2);
                        String e = C1232d.m19096e(scanResult3.SSID);
                        C0957c cVar2 = new C0957c();
                        cVar2.f5311a = C1232d.m19087h(this.f5293a);
                        cVar2.f5312b = e;
                        cVar2.f5313c = null;
                        if (i2 == 0) {
                            cVar2.f5313c = "strongest";
                        }
                        cVar2.f5314d = scanResult3.level;
                        cVar2.f5315e = scanResult3.BSSID;
                        arrayList.add(cVar2);
                    }
                    return arrayList;
                }
            }
            C0972a.m20675e(str, str2);
            return arrayList;
        }
    }
}

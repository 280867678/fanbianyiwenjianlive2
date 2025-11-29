package cn.jiguang.p084aq;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.Location;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.SystemClock;
import android.telephony.NeighboringCellInfo;
import android.text.TextUtils;
import cn.jiguang.api.JCoreManager;
import cn.jiguang.p085ar.C0972a;
import cn.jiguang.p119i.C1199a;
import cn.jiguang.p125o.C1232d;
import cn.jiguang.p136z.C1295c;
import com.tencent.qcloud.core.util.IOUtils;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: cn.jiguang.aq.f */
/* loaded from: classes.dex */
public class C0965f {

    /* renamed from: a */
    private static C0965f f5358a;

    /* renamed from: b */
    private Context f5359b;

    /* renamed from: c */
    private C0958a f5360c;

    /* renamed from: d */
    private C0967h f5361d;

    private C0965f(Context context) {
        try {
            this.f5359b = context;
            C0962d.m20715a().m20714a(context);
            this.f5360c = new C0958a(context);
            this.f5360c.m20738a(this);
            this.f5361d = new C0967h(context);
            this.f5361d.m20689a(this);
        } catch (Throwable th) {
            C0972a.m20675e("LBSManager", "LBSManageer init error:" + th);
            th.printStackTrace();
        }
    }

    /* renamed from: a */
    public static C0965f m20707a(Context context) {
        if (f5358a == null) {
            f5358a = new C0965f(JCoreManager.getAppContext(context));
        }
        return f5358a;
    }

    /* renamed from: a */
    private String m20705a(ScanResult scanResult, WifiInfo wifiInfo) {
        long currentTimeMillis = Build.VERSION.SDK_INT >= 17 ? System.currentTimeMillis() - (((SystemClock.elapsedRealtimeNanos() / 1000) / 1000) - (scanResult.timestamp / 1000)) : 0L;
        if (scanResult != null) {
            String replace = scanResult.SSID.replace("|", "").replace("#", "").replace(",", "");
            String str = "";
            if (!(wifiInfo == null || scanResult.BSSID == null || !scanResult.BSSID.equals(wifiInfo.getBSSID()))) {
                str = "connect";
            }
            return replace + "#" + scanResult.BSSID + "#" + scanResult.level + "#" + scanResult.capabilities + "#" + currentTimeMillis + "#" + str;
        } else if (wifiInfo == null) {
            return "";
        } else {
            String replace2 = wifiInfo.getSSID().replace("|", "").replace("#", "").replace(",", "");
            return replace2 + "#" + wifiInfo.getBSSID() + "#" + wifiInfo.getRssi() + "##" + currentTimeMillis + "#connect";
        }
    }

    /* renamed from: b */
    private String m20700b(Location location) {
        StringBuilder sb = new StringBuilder();
        sb.append("g|");
        sb.append(System.currentTimeMillis());
        sb.append("|");
        if (location == null) {
            sb.append("none");
            sb.append("|");
            sb.append("0");
            sb.append("|");
            sb.append("0");
            sb.append("|");
            sb.append("0");
            sb.append("|");
            sb.append("0");
            sb.append("|");
            sb.append("0");
        } else {
            sb.append(location.getProvider());
            sb.append("|");
            sb.append(location.getLongitude());
            sb.append("|");
            sb.append(location.getLatitude());
            sb.append("|");
            sb.append(location.getAltitude());
            sb.append("|");
            sb.append(location.getBearing());
            sb.append("|");
            sb.append(location.getAccuracy());
        }
        return sb.toString();
    }

    /* renamed from: b */
    private String m20699b(C0960b bVar) {
        StringBuilder sb = new StringBuilder();
        sb.append("c|");
        sb.append(System.currentTimeMillis());
        sb.append("|");
        if (bVar == null) {
            sb.append(0);
            sb.append("|");
            sb.append(0);
            sb.append("|");
            sb.append(0);
            sb.append("|");
            sb.append(0);
            sb.append("|");
            sb.append("");
            sb.append("|");
            sb.append("");
            sb.append("|");
            sb.append("");
            sb.append("|");
        } else {
            sb.append(bVar.m20731a());
            sb.append("|");
            sb.append(bVar.m20727b());
            sb.append("|");
            sb.append(bVar.m20724c());
            sb.append("|");
            sb.append(bVar.m20721d());
            sb.append("|");
            sb.append(bVar.m20716h());
            sb.append("|");
            sb.append(bVar.m20718f());
            sb.append("|");
            sb.append(bVar.m20717g().replace("|", " "));
            sb.append("|");
            List<NeighboringCellInfo> e = bVar.m20719e();
            if (e != null) {
                C0972a.m20678b("LBSManager", "neighborCells size:" + e.size());
                for (int i = 0; i < e.size(); i++) {
                    sb.append(e.get(i).getCid());
                    if (i < e.size() - 1) {
                        sb.append(",");
                    }
                }
            } else {
                C0972a.m20678b("LBSManager", "neighborCells is null");
            }
        }
        return sb.toString();
    }

    /* renamed from: b */
    private String m20698b(List<ScanResult> list) {
        WifiInfo wifiInfo;
        StringBuilder sb = new StringBuilder();
        WifiManager wifiManager = (WifiManager) this.f5359b.getSystemService("wifi");
        if (wifiManager != null) {
            wifiInfo = wifiManager.getConnectionInfo();
            C0972a.m20678b("LBSManager", "connectingWifi:" + wifiInfo.toString());
        } else {
            wifiInfo = null;
        }
        if (list != null) {
            if (list.size() > 0) {
                sb.append("w|");
                for (int i = 0; i < list.size(); i++) {
                    String a = m20705a(list.get(i), wifiInfo);
                    if (!TextUtils.isEmpty(a)) {
                        sb.append(a);
                        if (i < list.size() - 1) {
                            sb.append(",");
                        }
                    }
                }
            } else if (wifiInfo != null) {
                sb.append("w|");
                sb.append(m20705a(null, wifiInfo));
            }
        }
        return sb.toString();
    }

    /* renamed from: a */
    public void m20708a() {
        if (this.f5361d != null) {
            C0972a.m20678b("LBSManager", "start scan wifi");
            this.f5361d.m20690a();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @SuppressLint({"MissingPermission"})
    /* renamed from: a */
    public void m20706a(Location location) {
        String b = m20700b(location);
        C0972a.m20678b("LBSManager", "location data:" + b);
        if (!TextUtils.isEmpty(b)) {
            m20703a(b);
        }
    }

    /* renamed from: a */
    public void m20704a(C0960b bVar) {
        String b = m20699b(bVar);
        C0972a.m20678b("LBSManager", "cell data：" + b);
        if (!TextUtils.isEmpty(b)) {
            m20703a(b);
        }
    }

    /* renamed from: a */
    public void m20703a(String str) {
        synchronized (this) {
            Context context = this.f5359b;
            boolean b = C1295c.m18808b(context, "rl2.catch", str + IOUtils.LINE_SEPARATOR_UNIX);
            C0972a.m20678b("LBSManager", "save lbs data success:" + b);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m20702a(List<ScanResult> list) {
        C0972a.m20678b("LBSManager", "wifi data. size:" + list.size());
        String b = m20698b(list);
        C0972a.m20678b("LBSManager", "info:" + b);
        if (!TextUtils.isEmpty(b)) {
            m20703a(b);
        }
    }

    /* renamed from: b */
    public void m20701b() {
        if (this.f5360c != null) {
            C0972a.m20678b("LBSManager", "start scanGps");
            this.f5360c.m20742a();
        }
    }

    /* renamed from: c */
    public void m20697c() {
        boolean b = C0962d.m20715a().m20712b();
        C0958a aVar = this.f5360c;
        if (aVar != null && b) {
            Location a = aVar.m20737a(false);
            C0972a.m20678b("LBSManager", "get gps");
            if (a != null) {
                m20706a(a);
            }
        }
    }

    /* renamed from: d */
    public void m20696d() {
        if (this.f5360c != null) {
            C0972a.m20678b("LBSManager", "start scan cell");
            this.f5360c.m20736b();
        }
    }

    /* renamed from: e */
    public JSONObject m20695e() {
        String[] split;
        synchronized (this) {
            try {
                String c = C1295c.m18807c(this.f5359b, "rl2.catch");
                if (TextUtils.isEmpty(c)) {
                    return null;
                }
                JSONObject jSONObject = new JSONObject();
                JSONArray jSONArray = new JSONArray();
                JSONArray jSONArray2 = new JSONArray();
                JSONArray jSONArray3 = new JSONArray();
                for (String str : c.split(IOUtils.LINE_SEPARATOR_UNIX)) {
                    if (!TextUtils.isEmpty(str)) {
                        if (str.startsWith("g|")) {
                            jSONArray2.put(str.replaceFirst("g\\|", ""));
                        } else if (str.startsWith("w|")) {
                            jSONArray.put(str.replaceFirst("w\\|", ""));
                        } else if (str.startsWith("c|")) {
                            jSONArray3.put(str.replaceFirst("c\\|", ""));
                        }
                    }
                }
                if (C1199a.m19304a().m19303a(1502)) {
                    jSONObject.put("g", jSONArray2);
                }
                if (C1199a.m19304a().m19303a(1505)) {
                    jSONObject.put("w", jSONArray);
                }
                if (C1199a.m19304a().m19303a(1501)) {
                    jSONObject.put("c", jSONArray3);
                }
                if (C1199a.m19304a().m19303a(1503)) {
                    jSONObject.put("local_dns", C1232d.m19095f());
                }
                if (C1199a.m19304a().m19303a(1504)) {
                    jSONObject.put("network_type", C1232d.m19083k(this.f5359b));
                }
                return jSONObject;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: f */
    public void m20694f() {
        synchronized (this) {
            C1295c.m18806d(this.f5359b, "rl2.catch");
        }
    }
}

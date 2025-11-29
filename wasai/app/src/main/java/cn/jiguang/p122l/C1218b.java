package cn.jiguang.p122l;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.DhcpInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.text.TextUtils;
import cn.jiguang.p085ar.C0972a;
import cn.jiguang.p119i.C1199a;
import cn.jiguang.p123m.C1219a;
import cn.jiguang.p124n.C1220a;
import cn.jiguang.p125o.AbstractC1225a;
import cn.jiguang.p125o.C1229b;
import cn.jiguang.p125o.C1232d;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: cn.jiguang.l.b */
/* loaded from: classes.dex */
public class C1218b extends AbstractC1225a {
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: c */
    private static volatile C1218b f6213c;

    /* renamed from: a */
    private Context f6214a;

    /* renamed from: b */
    private JSONObject f6215b;

    /* renamed from: d */
    private String f6216d;

    /* renamed from: e */
    private boolean f6217e;

    /* renamed from: a */
    public static C1218b m19245a() {
        if (f6213c == null) {
            synchronized (C1218b.class) {
                if (f6213c == null) {
                    f6213c = new C1218b();
                }
            }
        }
        return f6213c;
    }

    /* renamed from: a */
    private void m19244a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, List<C1219a> list) {
        try {
            if (this.f6215b == null) {
                this.f6215b = new JSONObject();
            }
            if (C1199a.m19304a().m19303a(1608)) {
                this.f6215b.put("ssid", str);
            }
            if (C1199a.m19304a().m19303a(1601)) {
                this.f6215b.put("bssid", str2);
            }
            if (C1199a.m19304a().m19303a(1605)) {
                this.f6215b.put("local_ip", str3);
            }
            if (C1199a.m19304a().m19303a(1606)) {
                this.f6215b.put("local_mac", str4);
            }
            if (C1199a.m19304a().m19303a(1607)) {
                this.f6215b.put("netmask", str5);
            }
            if (C1199a.m19304a().m19303a(1604)) {
                this.f6215b.put("gateway", str8);
            }
            if (C1199a.m19304a().m19303a(1602)) {
                this.f6215b.put("dhcp", str9);
            }
            if (C1199a.m19304a().m19303a(1603)) {
                JSONArray jSONArray = new JSONArray();
                if (!TextUtils.isEmpty(str6)) {
                    jSONArray.put(str6);
                }
                if (!TextUtils.isEmpty(str7)) {
                    jSONArray.put(str7);
                }
                this.f6215b.put("dns", jSONArray);
            }
            JSONArray jSONArray2 = new JSONArray();
            for (C1219a aVar : list) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("ip", aVar.f6218a);
                jSONObject.put("mac", aVar.f6221d);
                jSONArray2.put(jSONObject);
            }
            this.f6215b.put("data", jSONArray2);
        } catch (JSONException e) {
            C0972a.m20675e("JArp", "packageJson exception: " + e.getMessage());
        }
    }

    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: a */
    protected String mo18965a(Context context) {
        this.f6214a = context;
        return "JArp";
    }

    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: a */
    protected void mo18964a(String str, JSONObject jSONObject) {
        if (C1199a.m19304a().m19303a(1600)) {
            this.f6217e = true;
            JSONObject optJSONObject = jSONObject.optJSONObject("content");
            boolean z = !optJSONObject.optBoolean("disable");
            C1229b.m19194a(this.f6214a, "JArp", z);
            if (z) {
                long optLong = optJSONObject.optLong("frequency", 0L) * 1000;
                if (optLong == 0) {
                    C1229b.m19185b(this.f6214a, true);
                    return;
                }
                C1229b.m19185b(this.f6214a, false);
                C1229b.m19180c(this.f6214a, "JArp", optLong);
            }
        }
    }

    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: a */
    protected boolean mo18986a(Context context, String str) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: b */
    public boolean mo18993b(Context context, String str) {
        if (!C1199a.m19304a().m19303a(1600)) {
            return false;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (TextUtils.isEmpty(this.f6216d)) {
            this.f6216d = "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("JArp");
        sb.append(this.f6216d);
        return currentTimeMillis - C1229b.m19167i(context, sb.toString()) > C1229b.m19165j(context, "JArp");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: c */
    public void mo18962c(Context context, String str) {
        if (C1199a.m19304a().m19303a(1600)) {
            if (!C1232d.m19125a(context, "android.permission.ACCESS_WIFI_STATE")) {
                C0972a.m20675e("JArp", "collect arp failed because has no permission Manifest.permission.ACCESS_WIFI_STATE");
            } else if (!C1232d.m19083k(context).toUpperCase().startsWith("WIFI")) {
                C0972a.m20675e("JArp", "collect arp failed because networkType is not wifi");
            } else if (TextUtils.isEmpty(C1232d.m19102d(context))) {
                C0972a.m20675e("JArp", "collect arp failed because can't get registerId");
            } else {
                WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi");
                if (wifiManager == null) {
                    C0972a.m20678b("JArp", "collect arp failed because get wifiManager failed");
                    return;
                }
                WifiInfo connectionInfo = wifiManager.getConnectionInfo();
                String str2 = "";
                String str3 = "";
                if (connectionInfo != null) {
                    str3 = C1232d.m19096e(connectionInfo.getSSID());
                    str2 = connectionInfo.getBSSID();
                }
                if (TextUtils.isEmpty(str2)) {
                    str2 = "";
                }
                String str4 = TextUtils.isEmpty(str3) ? "" : str3;
                this.f6216d = TextUtils.isEmpty(str2) ? str4 : str2;
                if (!C1229b.m19174f(context) || !C1229b.m19147s(context, this.f6216d)) {
                    boolean b = mo18993b(context, "JArp");
                    if (this.f6217e || b) {
                        this.f6217e = false;
                        DhcpInfo dhcpInfo = wifiManager.getDhcpInfo();
                        if (dhcpInfo != null) {
                            byte[] a = C1220a.m19242a(dhcpInfo.ipAddress);
                            String str5 = "";
                            if (C1199a.m19304a().m19303a(1605)) {
                                str5 = C1220a.m19243a(dhcpInfo.ipAddress);
                                if (TextUtils.equals(str5, "0.0.0.0")) {
                                    str5 = "";
                                }
                            }
                            String str6 = "";
                            if (C1199a.m19304a().m19303a(1606)) {
                                str6 = C1232d.m19105c(context, "");
                            }
                            String str7 = "";
                            if (C1199a.m19304a().m19303a(1607)) {
                                str7 = C1220a.m19243a(dhcpInfo.netmask);
                                if (TextUtils.equals(str7, "0.0.0.0")) {
                                    str7 = "";
                                }
                            }
                            String str8 = "";
                            String str9 = "";
                            if (C1199a.m19304a().m19303a(1603)) {
                                str8 = C1220a.m19243a(dhcpInfo.dns1);
                                if (TextUtils.equals(str8, "0.0.0.0")) {
                                    str8 = "";
                                }
                                str9 = C1220a.m19243a(dhcpInfo.dns2);
                                if (TextUtils.equals(str9, "0.0.0.0")) {
                                    str9 = "";
                                }
                            }
                            String str10 = "";
                            if (C1199a.m19304a().m19303a(1604)) {
                                str10 = C1220a.m19243a(dhcpInfo.gateway);
                                if (TextUtils.equals(str10, "0.0.0.0")) {
                                    str10 = "";
                                }
                            }
                            String str11 = "";
                            if (C1199a.m19304a().m19303a(1602)) {
                                String a2 = C1220a.m19243a(dhcpInfo.serverAddress);
                                if (TextUtils.equals(a2, "0.0.0.0")) {
                                    a2 = "";
                                }
                                C1220a.m19240a(a2, a);
                                str11 = a2;
                            }
                            List<C1219a> a3 = C1220a.m19241a(str11);
                            if (a3 == null || a3.isEmpty()) {
                                C0972a.m20675e("JArp", "collect arp failed because can't get arp info");
                                return;
                            }
                            C0972a.m20678b("JArp", "collect arp success");
                            m19244a(str4, str2, str5, str6, str7, str8, str9, str10, str11, a3);
                            super.mo18962c(context, str);
                            return;
                        }
                        return;
                    }
                    C0972a.m20675e("JArp", "collect arp failed because this wifi 【" + this.f6216d + "】 is not in report time");
                    return;
                }
                C0972a.m20675e("JArp", "collect arp failed because this wifi 【" + this.f6216d + "】 can't report twice");
            }
        }
    }

    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: c */
    protected boolean mo18963c() {
        return C1229b.m19163k(this.f6214a, "JArp");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: d */
    public void mo18961d(Context context, String str) {
        if (C1199a.m19304a().m19303a(1600)) {
            JSONObject jSONObject = this.f6215b;
            if (jSONObject == null) {
                C0972a.m20678b("JArp", "there are no data to report");
                return;
            }
            C1232d.m19122a(context, jSONObject, "mac_list");
            C1232d.m19126a(context, this.f6215b, new C1217a(this.f6216d, context, "JArp", str));
            this.f6215b = null;
        }
    }
}

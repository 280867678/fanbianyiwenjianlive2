package com.tencent.liteav.network;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import com.sensorsdata.analytics.android.sdk.AopConstants;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.p364f.C12451b;
import com.tencent.liteav.basic.util.C12462b;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.tencent.liteav.network.m */
/* loaded from: classes5.dex */
public class C12887m {

    /* renamed from: a */
    protected static C12887m f44913a = new C12887m();

    /* renamed from: b */
    private Context f44914b = null;

    /* renamed from: c */
    private long f44915c = 3;

    /* renamed from: a */
    public static C12887m m28097a() {
        return f44913a;
    }

    protected C12887m() {
    }

    /* renamed from: a */
    public void m28096a(Context context) {
        if (this.f44914b == null) {
            this.f44914b = context.getApplicationContext();
        }
    }

    /* renamed from: b */
    public String m28091b() {
        WifiInfo connectionInfo;
        String str = "";
        try {
            if (this.f44914b != null) {
                int c = C12462b.m29878c(this.f44914b);
                if (c == 255) {
                    return str;
                }
                if (c != 1) {
                    return c == 2 ? "4g:" : c == 3 ? "3g:" : c == 4 ? "2g:" : c == 5 ? "ethernet:" : "xg:";
                }
                WifiManager wifiManager = (WifiManager) this.f44914b.getSystemService(AopConstants.WIFI);
                if (!(wifiManager == null || (connectionInfo = wifiManager.getConnectionInfo()) == null)) {
                    str = "wifi:" + connectionInfo.getSSID();
                    return str;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return str;
    }

    /* renamed from: a */
    public void m28093a(String str, long j, long j2, long j3, float f, float f2, float f3) {
        if (C12451b.m29990a().m29981a("Network", "QualityDataCacheCount") > 0) {
            TXCLog.m29916e("UploadQualityData", String.format("updateQualityData: accessID = %s serverType = %d totalTime = %d networkRTT = %d avgBlockCnt = %f avgVideoQue = %f avgAudioQue = %f", str, Long.valueOf(j), Long.valueOf(j2), Long.valueOf(j3), Float.valueOf(f), Float.valueOf(f2), Float.valueOf(f3)));
            if (!m28090b(str)) {
                try {
                    SharedPreferences sharedPreferences = this.f44914b.getSharedPreferences("com.tencent.liteav.network", 0);
                    JSONObject c = m28088c(sharedPreferences.getString("34238512-C08C-4931-A000-40E1D8B5BA5B", ""));
                    JSONObject optJSONObject = c.optJSONObject(str);
                    if (optJSONObject == null) {
                        optJSONObject = new JSONObject();
                    }
                    String str2 = j == 3 ? "DomainArrayData" : "OriginArrayData";
                    JSONArray optJSONArray = optJSONObject.optJSONArray(str2);
                    if (optJSONArray == null) {
                        optJSONArray = new JSONArray();
                    }
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("totalTime", j2);
                    jSONObject.put("networkRTT", j3);
                    jSONObject.put("avgBlockCnt", f);
                    jSONObject.put("avgVideoQue", f2);
                    jSONObject.put("avgAudioQue", f3);
                    optJSONArray.put(jSONObject);
                    int length = optJSONArray.length();
                    long j4 = length;
                    if (j4 > this.f44915c) {
                        JSONArray jSONArray = new JSONArray();
                        for (int i = (int) (j4 - this.f44915c); i < length; i++) {
                            jSONArray.put(optJSONArray.get(i));
                        }
                        optJSONArray = jSONArray;
                    }
                    optJSONObject.put(str2, optJSONArray);
                    c.put(str, optJSONObject);
                    sharedPreferences.edit().putString("34238512-C08C-4931-A000-40E1D8B5BA5B", c.toString()).commit();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    /* renamed from: c */
    public boolean m28089c() {
        m28087d();
        String b = m28091b();
        String str = "isDomainAddressBetter: accessID = " + b + " minQualityDataCount = " + this.f44915c;
        C12888a a = m28092a(b, true);
        C12888a a2 = m28092a(b, false);
        if (a != null) {
            str = String.format("%s \n isDomainAddressBetter：domainQualityData count = %d avgNetworkRTT = %f avgBlockCount = %f avgVideoQueue = %f avgAudioQueue = %f", str, Long.valueOf(a.f44920e), Float.valueOf(a.f44916a), Float.valueOf(a.f44917b), Float.valueOf(a.f44918c), Float.valueOf(a.f44919d));
        }
        if (a2 != null) {
            str = String.format("%s \n isDomainAddressBetter：originQualityData count = %d avgNetworkRTT = %f avgBlockCount = %f avgVideoQueue = %f avgAudioQueue = %f", str, Long.valueOf(a2.f44920e), Float.valueOf(a2.f44916a), Float.valueOf(a2.f44917b), Float.valueOf(a2.f44918c), Float.valueOf(a2.f44919d));
        }
        TXCLog.m29916e("UploadQualityData", str);
        return a != null && a.f44920e >= this.f44915c && a2 != null && a2.f44920e >= this.f44915c && a.f44917b < a2.f44917b && a.f44918c < a2.f44918c && a.f44919d < a2.f44919d;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: com.tencent.liteav.network.m$a */
    /* loaded from: classes5.dex */
    public class C12888a {

        /* renamed from: a */
        public float f44916a = 0.0f;

        /* renamed from: b */
        public float f44917b = 0.0f;

        /* renamed from: c */
        public float f44918c = 0.0f;

        /* renamed from: d */
        public float f44919d = 0.0f;

        /* renamed from: e */
        public long f44920e = 0;

        protected C12888a() {
        }
    }

    /* renamed from: a */
    private C12888a m28092a(String str, boolean z) {
        JSONObject optJSONObject;
        if (m28090b(str)) {
            return null;
        }
        try {
            String string = this.f44914b.getSharedPreferences("com.tencent.liteav.network", 0).getString("34238512-C08C-4931-A000-40E1D8B5BA5B", "");
            if (m28090b(string) || (optJSONObject = new JSONObject(string).optJSONObject(str)) == null) {
                return null;
            }
            JSONArray optJSONArray = optJSONObject.optJSONArray(z ? "DomainArrayData" : "OriginArrayData");
            if (optJSONArray == null) {
                return null;
            }
            long length = optJSONArray.length();
            if (length == 0) {
                return null;
            }
            String str2 = "";
            float f = 0.0f;
            float f2 = 0.0f;
            float f3 = 0.0f;
            float f4 = 0.0f;
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject = optJSONArray.getJSONObject(i);
                length = length;
                f += (float) jSONObject.optLong("networkRTT");
                double d = f2;
                double optDouble = jSONObject.optDouble("avgBlockCnt");
                Double.isNaN(d);
                f2 = (float) (d + optDouble);
                double d2 = f3;
                double optDouble2 = jSONObject.optDouble("avgVideoQue");
                Double.isNaN(d2);
                f3 = (float) (d2 + optDouble2);
                double d3 = f4;
                double optDouble3 = jSONObject.optDouble("avgAudioQue");
                Double.isNaN(d3);
                f4 = (float) (d3 + optDouble3);
                str2 = String.format("%s \n isDomainAddressBetter：itemData domain = %b NetworkRTT = %d avgBlockCount = %f avgVideoQueue = %f avgAudioQueue = %f", str2, Boolean.valueOf(z), Long.valueOf(jSONObject.optLong("networkRTT")), Double.valueOf(jSONObject.optDouble("avgBlockCnt")), Double.valueOf(jSONObject.optDouble("avgVideoQue")), Double.valueOf(jSONObject.optDouble("avgAudioQue")));
            }
            long j = length;
            float f5 = (float) j;
            float f6 = f / f5;
            float f7 = f2 / f5;
            float f8 = f3 / f5;
            float f9 = f4 / f5;
            C12888a aVar = new C12888a();
            aVar.f44916a = f6;
            aVar.f44917b = f7;
            aVar.f44918c = f8;
            aVar.f44919d = f9;
            aVar.f44920e = j;
            return aVar;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: b */
    private boolean m28090b(String str) {
        return str == null || str.length() == 0;
    }

    /* renamed from: c */
    private JSONObject m28088c(String str) {
        if (!m28090b(str)) {
            try {
                return new JSONObject(str);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return new JSONObject();
    }

    /* renamed from: d */
    private void m28087d() {
        this.f44915c = C12451b.m29990a().m29981a("Network", "QualityDataCacheCount");
        long j = this.f44915c;
        if (j == -1 || j < 3) {
            this.f44915c = 3L;
        }
    }

    /* renamed from: a */
    public long m28095a(String str) {
        Context context = this.f44914b;
        if (context != null) {
            return context.getSharedPreferences("com.tencent.liteav.network", 0).getLong(str, 0L);
        }
        return 0L;
    }

    /* renamed from: a */
    public void m28094a(String str, long j) {
        Context context = this.f44914b;
        if (context != null) {
            context.getSharedPreferences("com.tencent.liteav.network", 0).edit().putLong(str, j).commit();
        }
    }
}

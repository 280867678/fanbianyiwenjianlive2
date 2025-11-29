package com.tencent.liteav.network;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import com.sensorsdata.analytics.android.sdk.AopConstants;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.util.b;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: UploadQualityData.java */
/* loaded from: classes3.dex */
public class m {

    /* renamed from: a  reason: collision with root package name */
    protected static m f1368a = new m();

    /* renamed from: b  reason: collision with root package name */
    private Context f1369b = null;
    private long c = 3;

    public static m a() {
        return f1368a;
    }

    protected m() {
    }

    public void a(Context context) {
        if (this.f1369b == null) {
            this.f1369b = context.getApplicationContext();
        }
    }

    public String b() {
        WifiInfo connectionInfo;
        String str = "";
        try {
            if (this.f1369b != null) {
                int c = b.c(this.f1369b);
                if (c == 255) {
                    return str;
                }
                if (c != 1) {
                    return c == 2 ? "4g:" : c == 3 ? "3g:" : c == 4 ? "2g:" : c == 5 ? "ethernet:" : "xg:";
                }
                WifiManager wifiManager = (WifiManager) this.f1369b.getSystemService(AopConstants.WIFI);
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

    public void a(String str, long j, long j2, long j3, float f, float f2, float f3) {
        if (com.tencent.liteav.basic.f.b.a().a("Network", "QualityDataCacheCount") > 0) {
            TXCLog.e("UploadQualityData", String.format("updateQualityData: accessID = %s serverType = %d totalTime = %d networkRTT = %d avgBlockCnt = %f avgVideoQue = %f avgAudioQue = %f", str, Long.valueOf(j), Long.valueOf(j2), Long.valueOf(j3), Float.valueOf(f), Float.valueOf(f2), Float.valueOf(f3)));
            if (!b(str)) {
                try {
                    SharedPreferences sharedPreferences = this.f1369b.getSharedPreferences("com.tencent.liteav.network", 0);
                    JSONObject c = c(sharedPreferences.getString("34238512-C08C-4931-A000-40E1D8B5BA5B", ""));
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
                    if (j4 > this.c) {
                        JSONArray jSONArray = new JSONArray();
                        for (int i = (int) (j4 - this.c); i < length; i++) {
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

    public boolean c() {
        d();
        String b2 = b();
        String str = "isDomainAddressBetter: accessID = " + b2 + " minQualityDataCount = " + this.c;
        a a2 = a(b2, true);
        a a3 = a(b2, false);
        if (a2 != null) {
            str = String.format("%s \n isDomainAddressBetter：domainQualityData count = %d avgNetworkRTT = %f avgBlockCount = %f avgVideoQueue = %f avgAudioQueue = %f", str, Long.valueOf(a2.e), Float.valueOf(a2.f1370a), Float.valueOf(a2.f1371b), Float.valueOf(a2.c), Float.valueOf(a2.d));
        }
        if (a3 != null) {
            str = String.format("%s \n isDomainAddressBetter：originQualityData count = %d avgNetworkRTT = %f avgBlockCount = %f avgVideoQueue = %f avgAudioQueue = %f", str, Long.valueOf(a3.e), Float.valueOf(a3.f1370a), Float.valueOf(a3.f1371b), Float.valueOf(a3.c), Float.valueOf(a3.d));
        }
        TXCLog.e("UploadQualityData", str);
        if (a2 != null) {
            long j = a2.e;
            long j2 = this.c;
            if (j >= j2 && a3 != null && a3.e >= j2 && a2.f1371b < a3.f1371b && a2.c < a3.c && a2.d < a3.d) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: UploadQualityData.java */
    /* loaded from: classes3.dex */
    public class a {

        /* renamed from: a  reason: collision with root package name */
        public float f1370a = 0.0f;

        /* renamed from: b  reason: collision with root package name */
        public float f1371b = 0.0f;
        public float c = 0.0f;
        public float d = 0.0f;
        public long e = 0;

        protected a() {
        }
    }

    private a a(String str, boolean z) {
        JSONObject optJSONObject;
        if (b(str)) {
            return null;
        }
        try {
            String string = this.f1369b.getSharedPreferences("com.tencent.liteav.network", 0).getString("34238512-C08C-4931-A000-40E1D8B5BA5B", "");
            if (b(string) || (optJSONObject = new JSONObject(string).optJSONObject(str)) == null) {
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
                f2 = (float) (f2 + jSONObject.optDouble("avgBlockCnt"));
                f3 = (float) (f3 + jSONObject.optDouble("avgVideoQue"));
                f4 = (float) (f4 + jSONObject.optDouble("avgAudioQue"));
                str2 = String.format("%s \n isDomainAddressBetter：itemData domain = %b NetworkRTT = %d avgBlockCount = %f avgVideoQueue = %f avgAudioQueue = %f", str2, Boolean.valueOf(z), Long.valueOf(jSONObject.optLong("networkRTT")), Double.valueOf(jSONObject.optDouble("avgBlockCnt")), Double.valueOf(jSONObject.optDouble("avgVideoQue")), Double.valueOf(jSONObject.optDouble("avgAudioQue")));
            }
            long j = length;
            float f5 = (float) j;
            float f6 = f / f5;
            float f7 = f2 / f5;
            float f8 = f3 / f5;
            float f9 = f4 / f5;
            a aVar = new a();
            aVar.f1370a = f6;
            aVar.f1371b = f7;
            aVar.c = f8;
            aVar.d = f9;
            aVar.e = j;
            return aVar;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private boolean b(String str) {
        return str == null || str.length() == 0;
    }

    private JSONObject c(String str) {
        if (!b(str)) {
            try {
                return new JSONObject(str);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return new JSONObject();
    }

    private void d() {
        this.c = com.tencent.liteav.basic.f.b.a().a("Network", "QualityDataCacheCount");
        long j = this.c;
        if (j == -1 || j < 3) {
            this.c = 3L;
        }
    }

    public long a(String str) {
        Context context = this.f1369b;
        if (context != null) {
            return context.getSharedPreferences("com.tencent.liteav.network", 0).getLong(str, 0L);
        }
        return 0L;
    }

    public void a(String str, long j) {
        Context context = this.f1369b;
        if (context != null) {
            context.getSharedPreferences("com.tencent.liteav.network", 0).edit().putLong(str, j).commit();
        }
    }
}

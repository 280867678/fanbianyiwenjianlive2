package com.amap.api.p213a.p214a;

import android.content.Context;
import android.os.Handler;
import com.amap.api.maps.model.LatLng;
import com.amap.api.trace.TraceLocation;
import com.huawei.hms.framework.common.ContainerUtils;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.amap.api.a.a.fu */
/* loaded from: classes.dex */
public class TraceHandlerAbstract extends AbstractBasicLbsRestHandler<List<TraceLocation>, List<LatLng>> implements Runnable {

    /* renamed from: h */
    private List<TraceLocation> f9743h;

    /* renamed from: i */
    private Handler f9744i;

    /* renamed from: j */
    private int f9745j;

    /* renamed from: k */
    private int f9746k;

    /* renamed from: l */
    private String f9747l;

    public TraceHandlerAbstract(Context context, Handler handler, List<TraceLocation> list, int i, String str, int i2, int i3) {
        super(context, list);
        this.f9744i = null;
        this.f9745j = 0;
        this.f9746k = 0;
        this.f9743h = list;
        this.f9744i = handler;
        this.f9746k = i2;
        this.f9745j = i3;
        this.f9747l = str;
    }

    @Override // com.amap.api.p213a.p214a.AbstractBasicLbsRestHandler
    /* renamed from: e */
    protected String mo15100e() {
        JSONArray jSONArray = new JSONArray();
        long j = 0;
        for (int i = 0; i < this.f9743h.size(); i++) {
            TraceLocation traceLocation = this.f9743h.get(i);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("x", traceLocation.getLongitude());
                jSONObject.put("y", traceLocation.getLatitude());
                jSONObject.put("ag", (int) traceLocation.getBearing());
                long time = traceLocation.getTime();
                if (i == 0) {
                    if (time == 0) {
                        time = (System.currentTimeMillis() - 10000) / 1000;
                    }
                    jSONObject.put("tm", time / 1000);
                    j = time;
                } else {
                    if (time != 0) {
                        long j2 = time - j;
                        if (j2 >= 1000) {
                            jSONObject.put("tm", j2 / 1000);
                            j = time;
                        }
                    }
                    jSONObject.put("tm", 1);
                    j = time;
                }
                jSONObject.put("sp", (int) traceLocation.getSpeed());
            } catch (JSONException e) {
                e.printStackTrace();
            }
            jSONArray.put(jSONObject);
        }
        this.f9741g = getURL() + ContainerUtils.FIELD_DELIMITER + jSONArray.toString();
        return jSONArray.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public List<LatLng> mo14724c(String str) throws AMapException {
        JSONObject jSONObject;
        JSONArray optJSONArray;
        ArrayList arrayList = new ArrayList();
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException e) {
            e.printStackTrace();
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (!(!jSONObject.has("data") || (optJSONArray = jSONObject.optJSONObject("data").optJSONArray("points")) == null || optJSONArray.length() == 0)) {
            for (int i = 0; i < optJSONArray.length(); i++) {
                JSONObject optJSONObject = optJSONArray.optJSONObject(i);
                arrayList.add(new LatLng(Double.parseDouble(optJSONObject.optString("y")), Double.parseDouble(optJSONObject.optString("x"))));
            }
            return arrayList;
        }
        return arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        new ArrayList();
        try {
            try {
                TraceResultPool.m15079a().m15075a(this.f9747l, this.f9745j, m15110a());
                TraceResultPool.m15079a().m15077a(this.f9747l).m15073a(this.f9744i);
            } catch (AMapException e) {
                TraceResultPool.m15079a().m15078a(this.f9744i, this.f9746k, e.m15112a());
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.amap.api.p213a.p214a.AbstractC2158ja
    public String getURL() {
        String str = "key=" + AppInfo.m15053f(this.f9740f);
        String a = ClientInfo.m15026a();
        return "http://restapi.amap.com/v4/grasproad/driving?" + str + ("&ts=" + a) + ("&scode=" + ClientInfo.m15022a(this.f9740f, a, str));
    }
}

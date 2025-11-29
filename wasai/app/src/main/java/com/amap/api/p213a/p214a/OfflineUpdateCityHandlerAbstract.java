package com.amap.api.p213a.p214a;

import android.content.Context;
import com.amap.api.maps.AMapException;
import com.amap.api.maps.offlinemap.OfflineMapProvince;
import com.amap.api.p213a.p214a.AuthConfigManager;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.amap.api.a.a.ao */
/* loaded from: classes.dex */
public class OfflineUpdateCityHandlerAbstract extends AbstractProtocalHandler<String, List<OfflineMapProvince>> {

    /* renamed from: d */
    private Context f8673d;

    public OfflineUpdateCityHandlerAbstract(Context context, String str) {
        super(context, str);
    }

    /* renamed from: a */
    public void m16075a(Context context) {
        this.f8673d = context;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public List<OfflineMapProvince> mo15957b(JSONObject jSONObject) throws AMapException {
        try {
            if (this.f8673d != null) {
                Utility.m15964c(jSONObject.toString(), this.f8673d);
            }
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "OfflineUpdateCityHandlerAbstract", "loadData jsonInit");
            th.printStackTrace();
        }
        try {
            if (this.f8673d != null) {
                return Utility.m15972a(jSONObject, this.f8673d);
            }
            return null;
        } catch (JSONException e) {
            SDKLogHandler.m14807c(e, "OfflineUpdateCityHandlerAbstract", "loadData parseJson");
            e.printStackTrace();
            return null;
        }
    }

    @Override // com.amap.api.p213a.p214a.AbstractProtocalHandler
    /* renamed from: a */
    protected JSONObject mo15959a(AuthConfigManager.C2089a aVar) {
        if (aVar == null || aVar.f9844w == null) {
            return null;
        }
        JSONObject optJSONObject = aVar.f9844w.optJSONObject("015");
        if (!optJSONObject.has("result")) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("result", new JSONObject().put("offlinemap_with_province_vfour", optJSONObject));
                return jSONObject;
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        return optJSONObject;
    }

    @Override // com.amap.api.p213a.p214a.AbstractProtocalHandler
    /* renamed from: a */
    protected String mo15961a() {
        return "015";
    }

    @Override // com.amap.api.p213a.p214a.AbstractProtocalHandler
    /* renamed from: b */
    protected Map<String, String> mo15958b() {
        Hashtable hashtable = new Hashtable(16);
        hashtable.put("mapver", this.f8744a);
        return hashtable;
    }
}

package com.amap.api.p213a.p214a;

import android.content.Context;
import com.amap.api.maps.AMapException;
import com.amap.api.p213a.p214a.AuthConfigManager;
import java.util.Hashtable;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.amap.api.a.a.aj */
/* loaded from: classes.dex */
public class OfflineInitHandlerAbstract extends AbstractProtocalHandler<String, OfflineInitBean> {
    public OfflineInitHandlerAbstract(Context context, String str) {
        super(context, str);
    }

    @Override // com.amap.api.p213a.p214a.AbstractProtocalHandler
    /* renamed from: a */
    protected JSONObject mo15959a(AuthConfigManager.C2089a aVar) {
        if (aVar == null || aVar.f9844w == null) {
            return null;
        }
        return aVar.f9844w.optJSONObject("016");
    }

    @Override // com.amap.api.p213a.p214a.AbstractProtocalHandler
    /* renamed from: a */
    protected String mo15961a() {
        return "016";
    }

    @Override // com.amap.api.p213a.p214a.AbstractProtocalHandler
    /* renamed from: b */
    protected Map<String, String> mo15958b() {
        Hashtable hashtable = new Hashtable(16);
        hashtable.put("mapver", this.f8744a);
        return hashtable;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public OfflineInitBean mo15957b(JSONObject jSONObject) throws AMapException {
        OfflineInitBean aiVar = new OfflineInitBean();
        try {
            String optString = jSONObject.optString("update", "");
            if (optString.equals("0")) {
                aiVar.m16116a(false);
            } else if (optString.equals("1")) {
                aiVar.m16116a(true);
            }
            aiVar.m16117a(jSONObject.optString("version", ""));
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "OfflineInitHandlerAbstract", "loadData parseJson");
        }
        return aiVar;
    }
}

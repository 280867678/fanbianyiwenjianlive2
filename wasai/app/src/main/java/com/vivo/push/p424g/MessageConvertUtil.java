package com.vivo.push.p424g;

import com.vivo.push.p423f.InsideNotificationItem;
import com.vivo.push.p423f.UPSNotificationMessage;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.vivo.push.g.t */
/* loaded from: classes2.dex */
public final class MessageConvertUtil {
    /* renamed from: a */
    public static UPSNotificationMessage m5120a(InsideNotificationItem aVar) {
        UPSNotificationMessage bVar = new UPSNotificationMessage();
        bVar.m5271a(aVar.m5256i());
        bVar.m5269a(aVar.m5257h());
        bVar.m5258g(aVar.m5247r());
        bVar.m5265b(aVar.m5255j());
        bVar.m5266b(aVar.m5252m());
        bVar.m5261e(aVar.m5251n());
        bVar.m5262d(aVar.m5253l());
        bVar.m5263c(aVar.m5254k());
        bVar.m5260f(aVar.m5249p());
        bVar.m5264c(aVar.m5248q());
        bVar.m5267a(aVar.m5250o());
        bVar.m5270a(aVar.m5259g());
        bVar.m5268a(aVar.m5244u());
        return bVar;
    }

    /* renamed from: b */
    public static String m5119b(InsideNotificationItem aVar) {
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(aVar.m5256i());
        jSONArray.put(aVar.m5257h());
        jSONArray.put(aVar.m5247r());
        jSONArray.put(aVar.m5255j());
        jSONArray.put(aVar.m5252m());
        jSONArray.put(aVar.m5251n());
        jSONArray.put(aVar.m5253l());
        jSONArray.put(aVar.m5254k());
        jSONArray.put(aVar.m5249p());
        jSONArray.put(aVar.m5248q());
        jSONArray.put(aVar.m5250o());
        if (aVar.m5244u() != null) {
            jSONArray.put(new JSONObject(aVar.m5244u()));
        } else {
            jSONArray.put("{}");
        }
        jSONArray.put(aVar.m5277a());
        jSONArray.put(aVar.m5276b());
        jSONArray.put(aVar.m5275c());
        jSONArray.put(aVar.m5274d());
        jSONArray.put(aVar.m5273e());
        jSONArray.put(aVar.m5243v());
        jSONArray.put(aVar.m5242w());
        jSONArray.put(aVar.m5241x());
        jSONArray.put(aVar.m5272f());
        return jSONArray.toString();
    }
}

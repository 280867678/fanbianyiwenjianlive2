package com.flurry.sdk;

import android.support.transition.Transition;
import com.slzhibo.library.utils.litepal.parser.LitePalParser;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.flurry.sdk.cb */
/* loaded from: classes.dex */
public final class C1119cb {
    /* renamed from: a */
    public static List<C1130cj> m19689a(JSONObject jSONObject) {
        JSONArray optJSONArray = jSONObject.optJSONArray("variants");
        if (optJSONArray == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < optJSONArray.length(); i++) {
            JSONObject optJSONObject = optJSONArray.optJSONObject(i);
            if (optJSONObject != null) {
                arrayList.add(m19688b(optJSONObject));
            }
        }
        return arrayList;
    }

    /* renamed from: b */
    public static C1130cj m19688b(JSONObject jSONObject) {
        String optString;
        C1130cj cjVar = new C1130cj(C1125cg.m19678a(jSONObject.optString("document", C1125cg.f2563a.toString())));
        cjVar.f2579b = jSONObject.optInt(Transition.MATCH_ID_STR);
        cjVar.f2580c = jSONObject.optInt(LitePalParser.NODE_VERSION);
        cjVar.f2581d = jSONObject;
        JSONArray optJSONArray = jSONObject.optJSONArray("items");
        if (optJSONArray != null) {
            for (int i = 0; i < optJSONArray.length(); i++) {
                JSONObject optJSONObject = optJSONArray.optJSONObject(i);
                if (!(optJSONObject == null || (optString = optJSONObject.optString("name", null)) == null)) {
                    cjVar.f2582e.put(optString, new C1107by(optJSONObject));
                }
            }
        }
        return cjVar;
    }
}

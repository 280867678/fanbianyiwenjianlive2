package com.flurry.sdk;

import android.support.transition.Transition;
import com.slzhibo.library.utils.litepal.parser.LitePalParser;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class cb {
    public static List<cj> a(JSONObject jSONObject) {
        JSONArray optJSONArray = jSONObject.optJSONArray("variants");
        if (optJSONArray == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
            JSONObject optJSONObject = optJSONArray.optJSONObject(i2);
            if (optJSONObject != null) {
                arrayList.add(b(optJSONObject));
            }
        }
        return arrayList;
    }

    public static cj b(JSONObject jSONObject) {
        String optString;
        cj cjVar = new cj(cg.a(jSONObject.optString("document", cg.f1784a.toString())));
        cjVar.f1800b = jSONObject.optInt(Transition.MATCH_ID_STR);
        cjVar.f1801c = jSONObject.optInt(LitePalParser.NODE_VERSION);
        cjVar.f1802d = jSONObject;
        JSONArray optJSONArray = jSONObject.optJSONArray("items");
        if (optJSONArray != null) {
            for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                JSONObject optJSONObject = optJSONArray.optJSONObject(i2);
                if (!(optJSONObject == null || (optString = optJSONObject.optString("name", null)) == null)) {
                    cjVar.f1803e.put(optString, new by(optJSONObject));
                }
            }
        }
        return cjVar;
    }
}

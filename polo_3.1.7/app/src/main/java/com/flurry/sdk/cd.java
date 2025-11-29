package com.flurry.sdk;

import android.support.transition.Transition;
import com.flurry.sdk.bx;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class cd {
    public static List<bx> a(cp cpVar, bx.a aVar, ca caVar, ck ckVar) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ci(cpVar, aVar, caVar, ckVar));
        return arrayList;
    }

    public static JSONArray a() throws JSONException {
        JSONArray jSONArray = new JSONArray();
        for (Map.Entry<al, String> entry : n.a().f2329g.a().a().entrySet()) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(Transition.MATCH_ID_STR, entry.getValue());
            jSONObject.put("type", entry.getKey().f1481g);
            jSONArray.put(jSONObject);
        }
        return jSONArray;
    }
}

package com.flurry.sdk;

import android.support.transition.Transition;
import com.flurry.sdk.AbstractC1103bx;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.flurry.sdk.cd */
/* loaded from: classes.dex */
public final class C1122cd {
    /* renamed from: a */
    public static List<AbstractC1103bx> m19686a(AbstractRunnableC1136cp cpVar, AbstractC1103bx.AbstractC1106a aVar, C1118ca caVar, C1131ck ckVar) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C1128ci(cpVar, aVar, caVar, ckVar));
        return arrayList;
    }

    /* renamed from: a */
    public static JSONArray m19687a() throws JSONException {
        JSONArray jSONArray = new JSONArray();
        for (Map.Entry<EnumC1004al, String> entry : C1415n.m19299a().f3190g.m19883a().m19867a().entrySet()) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(Transition.MATCH_ID_STR, entry.getValue());
            jSONObject.put("type", entry.getKey().f2240g);
            jSONArray.put(jSONObject);
        }
        return jSONArray;
    }
}

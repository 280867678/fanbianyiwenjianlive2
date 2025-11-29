package com.huawei.hms.framework.network.grs.p323b.p324a;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.p323b.p325b.C3290c;
import com.huawei.hms.framework.network.grs.p326c.C3310c;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.huawei.hms.framework.network.grs.b.a.a */
/* loaded from: classes.dex */
public class C3285a {

    /* renamed from: a */
    private static final String f15669a = "a";

    /* renamed from: b */
    private static C3290c f15670b;

    /* renamed from: a */
    public static synchronized C3290c m8918a(Context context) {
        synchronized (C3285a.class) {
            if (f15670b != null) {
                return f15670b;
            }
            String a = C3310c.m8806a("grs_sdk_server_config.json", context);
            ArrayList arrayList = null;
            if (TextUtils.isEmpty(a)) {
                return null;
            }
            try {
                JSONObject jSONObject = new JSONObject(a).getJSONObject("grs_server");
                JSONArray jSONArray = jSONObject.getJSONArray("grs_base_url");
                if (jSONArray != null && jSONArray.length() > 0) {
                    arrayList = new ArrayList();
                    for (int i = 0; i < jSONArray.length(); i++) {
                        arrayList.add(jSONArray.get(i).toString());
                    }
                }
                f15670b = new C3290c();
                f15670b.m8904a(arrayList);
                f15670b.m8905a(jSONObject.getString("grs_query_endpoint_1.0"));
                f15670b.m8902b(jSONObject.getString("grs_query_endpoint_2.0"));
                f15670b.m8906a(jSONObject.getInt("grs_query_timeout"));
            } catch (JSONException e) {
                Logger.m8951w(f15669a, "getGrsServerBean catch JSONException", e);
            }
            return f15670b;
        }
    }
}

package com.mixpanel.android.util;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.mixpanel.android.util.d */
/* loaded from: classes3.dex */
public class C8432d {
    /* renamed from: a */
    public static String m42396a(JSONObject jSONObject, String str) throws JSONException {
        if (!jSONObject.has(str) || jSONObject.isNull(str)) {
            return null;
        }
        return jSONObject.getString(str);
    }
}

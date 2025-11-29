package com.umeng.commonsdk.utils;

import java.util.Comparator;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class JSONArraySortUtil implements Comparator<JSONObject> {

    /* renamed from: a */
    public String f35000a;

    /* renamed from: a */
    public void m6333a(String str) {
        this.f35000a = str;
    }

    /* renamed from: a */
    public int compare(JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            return (int) (jSONObject.getLong(this.f35000a) - jSONObject2.getLong(this.f35000a));
        } catch (JSONException e) {
            e.printStackTrace();
            return 0;
        }
    }
}

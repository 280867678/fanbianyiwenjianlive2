package com.alipay.sdk.util;

import java.util.Iterator;
import org.json.JSONObject;

public class b {
    public static JSONObject a(JSONObject jSONObject, JSONObject jSONObject2) {
        JSONObject jSONObject3 = new JSONObject();
        try {
            r1 = new JSONObject[2];
            int i = 0;
            r1[0] = jSONObject;
            r1[1] = jSONObject2;
            jSONObject = r1.length;
            while (i < jSONObject) {
                jSONObject2 = r1[i];
                if (jSONObject2 != null) {
                    Iterator keys = jSONObject2.keys();
                    while (keys.hasNext()) {
                        String str = (String) keys.next();
                        jSONObject3.put(str, jSONObject2.get(str));
                    }
                }
                i++;
            }
        } catch (Throwable e) {
            c.a(e);
        }
        return jSONObject3;
    }
}

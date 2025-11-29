package com.youdao.sdk.app;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

public class JsonHelper {
    public static List<String> parseList(JSONObject jSONObject, String str) {
        List<String> arrayList = new ArrayList();
        if (jSONObject == null || jSONObject.isNull(str)) {
            return arrayList;
        }
        jSONObject = jSONObject.getJSONArray(str);
        for (str = null; str < jSONObject.length(); str++) {
            arrayList.add(String.valueOf(jSONObject.get(str)));
        }
        return arrayList;
    }

    public static String parseValue(JSONObject jSONObject, String str, String str2) {
        if (jSONObject == null || jSONObject.isNull(str)) {
            return str2;
        }
        return jSONObject.getString(str);
    }

    public static int parseValue(JSONObject jSONObject, String str, int i) {
        if (jSONObject == null || jSONObject.isNull(str)) {
            return i;
        }
        return jSONObject.getInt(str);
    }

    public static JSONObject parseJSONObject(JSONObject jSONObject, String str) {
        if (jSONObject == null || jSONObject.isNull(str)) {
            return null;
        }
        return jSONObject.getJSONObject(str);
    }

    public static JSONArray parseJSONArray(JSONObject jSONObject, String str) {
        if (jSONObject == null || jSONObject.isNull(str)) {
            return null;
        }
        return jSONObject.getJSONArray(str);
    }
}

package com.seven.movie.commonres.utils;

import android.content.Context;
import com.seven.movie.common.utils.IOUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

public class ContryUtils {
    public static String getContryInfo(Context context) {
        Object obj = "";
        try {
            context = context.getAssets().open("country.json");
            byte[] bArr = new byte[context.available()];
            context.read(bArr);
            context.close();
            return new String(new String(bArr).replace(IOUtils.LINE_SEPARATOR_UNIX, obj).replace("\t", obj));
        } catch (Context context2) {
            context2.printStackTrace();
            return obj;
        }
    }

    public static LinkedHashMap<String, List<String>> getContryInfos(Context context) {
        LinkedHashMap<String, List<String>> linkedHashMap = new LinkedHashMap();
        try {
            JSONArray jSONArray = new JSONArray(getContryInfo(context));
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                Iterator keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String str = (String) keys.next();
                    JSONArray jSONArray2 = jSONObject.getJSONArray(str);
                    List arrayList = new ArrayList();
                    for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                        arrayList.add(jSONArray2.getString(i2));
                    }
                    linkedHashMap.put(str, arrayList);
                }
            }
            return linkedHashMap;
        } catch (Context context2) {
            context2.printStackTrace();
            return linkedHashMap;
        }
    }

    public static List<String> getContryInfoList(Context context) {
        List<String> arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(getContryInfo(context));
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                Iterator keys = jSONObject.keys();
                while (keys.hasNext()) {
                    JSONArray jSONArray2 = jSONObject.getJSONArray((String) keys.next());
                    for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                        arrayList.add(jSONArray2.getString(i2));
                    }
                }
            }
            return arrayList;
        } catch (Context context2) {
            context2.printStackTrace();
            return arrayList;
        }
    }

    public static Map<String, List<String>> getTestContryInfos(Context context) {
        Map<String, List<String>> hashMap = new HashMap();
        try {
            JSONArray jSONArray = new JSONArray(getContryInfo(context));
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                Iterator keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String str = (String) keys.next();
                    JSONArray jSONArray2 = jSONObject.getJSONArray(str);
                    List arrayList = new ArrayList();
                    for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                        arrayList.add(jSONArray2.getString(i2));
                    }
                    hashMap.put(str, arrayList);
                }
            }
            return hashMap;
        } catch (Context context2) {
            context2.printStackTrace();
            return hashMap;
        }
    }
}

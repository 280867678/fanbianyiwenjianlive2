package com.seven.movie.commonres.utils;

import android.content.Context;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.google.gson.internal.LinkedTreeMap;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import org.dom4j.Element;

public class XMLUtils {
    private static Element rootElement;

    public static class MapDeserializerDoubleAsIntFix implements JsonDeserializer<Map<String, Object>> {
        public Map<String, Object> deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
            return (Map) read(jsonElement);
        }

        public Object read(JsonElement jsonElement) {
            if (jsonElement.isJsonArray()) {
                List arrayList = new ArrayList();
                jsonElement = jsonElement.getAsJsonArray().iterator();
                while (jsonElement.hasNext()) {
                    arrayList.add(read((JsonElement) jsonElement.next()));
                }
                return arrayList;
            } else if (jsonElement.isJsonObject()) {
                Map linkedTreeMap = new LinkedTreeMap();
                for (Entry entry : jsonElement.getAsJsonObject().entrySet()) {
                    linkedTreeMap.put(entry.getKey(), read((JsonElement) entry.getValue()));
                }
                return linkedTreeMap;
            } else {
                if (jsonElement.isJsonPrimitive()) {
                    jsonElement = jsonElement.getAsJsonPrimitive();
                    if (jsonElement.isBoolean()) {
                        return Boolean.valueOf(jsonElement.getAsBoolean());
                    }
                    if (jsonElement.isString()) {
                        return jsonElement.getAsString();
                    }
                    if (jsonElement.isNumber()) {
                        jsonElement = jsonElement.getAsNumber();
                        if (Math.ceil(jsonElement.doubleValue()) == ((double) jsonElement.longValue())) {
                            return Long.valueOf(jsonElement.longValue());
                        }
                        return Double.valueOf(jsonElement.doubleValue());
                    }
                }
                return null;
            }
        }
    }

    public static List<String> searchCountryByName(String str, Context context) {
        List<String> arrayList = new ArrayList();
        context = ContryUtils.getContryInfoList(context);
        for (int i = 0; i < context.size(); i++) {
            String[] split = ((String) context.get(i)).split(",");
            if (split != null && split.length == 4 && (split[0].toLowerCase().contains(str.toLowerCase()) || split[1].toLowerCase().startsWith(str.toLowerCase()) || split[2].toLowerCase().startsWith(str.toLowerCase()))) {
                arrayList.add(context.get(i));
            }
        }
        return arrayList;
    }

    public static LinkedHashMap<Integer, String> searchCountryKeys(String str, Context context) {
        LinkedHashMap<Integer, String> linkedHashMap = new LinkedHashMap();
        context = ContryUtils.getContryInfos(context);
        List arrayList = new ArrayList();
        for (String add : context.keySet()) {
            arrayList.add(add);
        }
        List arrayList2 = new ArrayList();
        for (int i = 0; i < context.size(); i++) {
            linkedHashMap.put(Integer.valueOf(arrayList2.size()), arrayList.get(i));
            for (int i2 = 0; i2 < ((List) context.get(arrayList.get(i))).size(); i2++) {
                String[] split = ((String) ((List) context.get(arrayList.get(i))).get(i2)).split(",");
                if (split != null && split.length == 4 && (split[0].toLowerCase().contains(str.toLowerCase()) || split[1].toLowerCase().startsWith(str.toLowerCase()) || split[2].toLowerCase().startsWith(str.toLowerCase()))) {
                    arrayList2.add(((List) context.get(arrayList.get(i))).get(i2));
                }
            }
        }
        return linkedHashMap;
    }

    public static java.util.List<org.dom4j.Node> getCountryGroup(android.content.Context r2) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = new org.dom4j.io.SAXReader;
        r0.<init>();
        r2 = r2.getAssets();	 Catch:{ Exception -> 0x0022 }
        r1 = "default_country.xml";	 Catch:{ Exception -> 0x0022 }
        r2 = r2.open(r1);	 Catch:{ Exception -> 0x0022 }
        r2 = r0.read(r2);	 Catch:{ Exception -> 0x0022 }
        r2 = r2.getRootElement();	 Catch:{ Exception -> 0x0022 }
        rootElement = r2;	 Catch:{ Exception -> 0x0022 }
        r2 = rootElement;	 Catch:{ Exception -> 0x0022 }
        r0 = "//group";	 Catch:{ Exception -> 0x0022 }
        r2 = r2.selectNodes(r0);	 Catch:{ Exception -> 0x0022 }
        return r2;
    L_0x0022:
        r2 = 0;
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.commonres.utils.XMLUtils.getCountryGroup(android.content.Context):java.util.List<org.dom4j.Node>");
    }

    public static void releaseRootElement() {
        rootElement = null;
    }

    public static <K, T> String map2Json(Map<K, T> map) {
        return new Gson().toJson(map);
    }

    public static <E> String set2Json(Collection<E> collection) {
        return new Gson().toJson(collection);
    }

    public static <K, T> Map<K, T> json2Map(String str) {
        Map<K, T> hashMap = new HashMap();
        try {
            GsonBuilder gsonBuilder = new GsonBuilder();
            gsonBuilder.registerTypeAdapter(new TypeToken<Map<K, T>>() {
            }.getType(), new MapDeserializerDoubleAsIntFix());
            str = (Map) gsonBuilder.create().fromJson(str, new TypeToken<Map<K, T>>() {
            }.getType());
            if (str == null) {
                try {
                    str = new HashMap();
                } catch (Throwable th) {
                    Throwable th2 = th;
                    hashMap = str;
                    str = th2;
                    str.printStackTrace();
                    return hashMap;
                }
            }
            return str;
        } catch (Throwable th3) {
            str = th3;
            str.printStackTrace();
            return hashMap;
        }
    }

    public static <T> String bean2Json(T t) {
        return new Gson().toJson(t);
    }
}

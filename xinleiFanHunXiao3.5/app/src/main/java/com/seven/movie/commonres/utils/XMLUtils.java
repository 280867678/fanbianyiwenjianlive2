package com.seven.movie.commonres.utils;

import android.content.Context;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.google.gson.JsonPrimitive;
import com.google.gson.internal.LinkedTreeMap;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.dom4j.Element;
import org.dom4j.Node;
import org.dom4j.p143io.SAXReader;

/* loaded from: classes10.dex */
public class XMLUtils {
    private static Element rootElement;

    public static List<String> searchCountryByName(String str, Context context) {
        ArrayList arrayList = new ArrayList();
        List<String> contryInfoList = ContryUtils.getContryInfoList(context);
        for (int i = 0; i < contryInfoList.size(); i++) {
            String[] split = contryInfoList.get(i).split(CommonUtils.COMMA_STR);
            if (split != null && split.length == 4 && (split[0].toLowerCase().contains(str.toLowerCase()) || split[1].toLowerCase().startsWith(str.toLowerCase()) || split[2].toLowerCase().startsWith(str.toLowerCase()))) {
                arrayList.add(contryInfoList.get(i));
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static LinkedHashMap<Integer, String> searchCountryKeys(String str, Context context) {
        LinkedHashMap<Integer, String> linkedHashMap = new LinkedHashMap<>();
        LinkedHashMap<String, List<String>> contryInfos = ContryUtils.getContryInfos(context);
        ArrayList arrayList = new ArrayList();
        for (String str2 : contryInfos.keySet()) {
            arrayList.add(str2);
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < contryInfos.size(); i++) {
            linkedHashMap.put(Integer.valueOf(arrayList2.size()), arrayList.get(i));
            for (int i2 = 0; i2 < contryInfos.get(arrayList.get(i)).size(); i2++) {
                String[] split = contryInfos.get(arrayList.get(i)).get(i2).split(CommonUtils.COMMA_STR);
                if (split != null && split.length == 4 && (split[0].toLowerCase().contains(str.toLowerCase()) || split[1].toLowerCase().startsWith(str.toLowerCase()) || split[2].toLowerCase().startsWith(str.toLowerCase()))) {
                    arrayList2.add(contryInfos.get(arrayList.get(i)).get(i2));
                }
            }
        }
        return linkedHashMap;
    }

    public static List<Node> getCountryGroup(Context context) {
        try {
            rootElement = new SAXReader().read(context.getAssets().open("default_country.xml")).getRootElement();
            return rootElement.selectNodes("//group");
        } catch (Exception unused) {
            return null;
        }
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
        Throwable th;
        Map<K, T> hashMap = new HashMap<>();
        try {
            GsonBuilder gsonBuilder = new GsonBuilder();
            gsonBuilder.registerTypeAdapter(new TypeToken<Map<K, T>>() { // from class: com.seven.movie.commonres.utils.XMLUtils.1
            }.getType(), new MapDeserializerDoubleAsIntFix());
            Map<K, T> map = (Map) gsonBuilder.create().fromJson(str, new TypeToken<Map<K, T>>() { // from class: com.seven.movie.commonres.utils.XMLUtils.2
            }.getType());
            if (map != null) {
                return map;
            }
            try {
                return new HashMap();
            } catch (Throwable th2) {
                th = th2;
                hashMap = map;
                th.printStackTrace();
                return hashMap;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static <T> String bean2Json(T t) {
        return new Gson().toJson(t);
    }

    /* loaded from: classes10.dex */
    public static class MapDeserializerDoubleAsIntFix implements JsonDeserializer<Map<String, Object>> {
        @Override // com.google.gson.JsonDeserializer
        public Map<String, Object> deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
            return (Map) read(jsonElement);
        }

        public Object read(JsonElement jsonElement) {
            if (jsonElement.isJsonArray()) {
                ArrayList arrayList = new ArrayList();
                Iterator<JsonElement> it2 = jsonElement.getAsJsonArray().iterator();
                while (it2.hasNext()) {
                    arrayList.add(read(it2.next()));
                }
                return arrayList;
            } else if (jsonElement.isJsonObject()) {
                LinkedTreeMap linkedTreeMap = new LinkedTreeMap();
                for (Map.Entry<String, JsonElement> entry : jsonElement.getAsJsonObject().entrySet()) {
                    linkedTreeMap.put(entry.getKey(), read(entry.getValue()));
                }
                return linkedTreeMap;
            } else if (!jsonElement.isJsonPrimitive()) {
                return null;
            } else {
                JsonPrimitive asJsonPrimitive = jsonElement.getAsJsonPrimitive();
                if (asJsonPrimitive.isBoolean()) {
                    return Boolean.valueOf(asJsonPrimitive.getAsBoolean());
                }
                if (asJsonPrimitive.isString()) {
                    return asJsonPrimitive.getAsString();
                }
                if (!asJsonPrimitive.isNumber()) {
                    return null;
                }
                Number asNumber = asJsonPrimitive.getAsNumber();
                if (Math.ceil(asNumber.doubleValue()) == asNumber.longValue()) {
                    return Long.valueOf(asNumber.longValue());
                }
                return Double.valueOf(asNumber.doubleValue());
            }
        }
    }
}

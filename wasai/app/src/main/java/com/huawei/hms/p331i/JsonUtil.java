package com.huawei.hms.p331i;

import com.huawei.hms.p318e.p319a.IMessageEntity;
import com.huawei.hms.p318e.p319a.p320a.Packed;
import com.huawei.hms.support.p344d.HMSLog;
import com.huawei.hms.support.p344d.p346b.Base64;
import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.huawei.hms.i.g */
/* loaded from: classes.dex */
public class JsonUtil {
    /* renamed from: a */
    public static String m8268a(IMessageEntity bVar) {
        if (bVar == null) {
            HMSLog.m7975d("JsonUtil", "createJsonString error, the input IMessageEntity is null");
            return "";
        }
        try {
            return m8255b(bVar);
        } catch (IllegalAccessException e) {
            HMSLog.m7975d("JsonUtil", "catch IllegalAccessException " + e.getMessage());
            return "";
        } catch (JSONException e2) {
            HMSLog.m7975d("JsonUtil", "catch JSONException " + e2.getMessage());
            return "";
        }
    }

    /* renamed from: b */
    private static String m8255b(IMessageEntity bVar) throws IllegalAccessException, JSONException {
        Field[] declaredFields;
        JSONObject jSONObject = new JSONObject();
        for (Class<?> cls = bVar.getClass(); cls != null; cls = cls.getSuperclass()) {
            for (Field field : cls.getDeclaredFields()) {
                if (field.isAnnotationPresent(Packed.class)) {
                    boolean isAccessible = field.isAccessible();
                    m8259a(field, true);
                    String name = field.getName();
                    Object obj = field.get(bVar);
                    m8259a(field, isAccessible);
                    m8265a(name, obj, jSONObject);
                }
            }
        }
        return jSONObject.toString();
    }

    /* renamed from: a */
    private static void m8259a(final Field field, final boolean z) {
        AccessController.doPrivileged(new PrivilegedAction() { // from class: com.huawei.hms.i.g.1
            @Override // java.security.PrivilegedAction
            public Object run() {
                field.setAccessible(z);
                return null;
            }
        });
    }

    /* renamed from: a */
    private static boolean m8265a(String str, Object obj, JSONObject jSONObject) throws JSONException, IllegalAccessException {
        if (obj instanceof String) {
            jSONObject.put(str, (String) obj);
            return true;
        } else if (obj instanceof Integer) {
            jSONObject.put(str, ((Integer) obj).intValue());
            return true;
        } else if (obj instanceof Short) {
            jSONObject.put(str, (Short) obj);
            return true;
        } else if (obj instanceof Long) {
            jSONObject.put(str, (Long) obj);
            return true;
        } else if (obj instanceof Float) {
            jSONObject.put(str, (Float) obj);
            return true;
        } else if (obj instanceof Double) {
            jSONObject.put(str, (Double) obj);
            return true;
        } else if (obj instanceof Boolean) {
            jSONObject.put(str, (Boolean) obj);
            return true;
        } else if (obj instanceof JSONObject) {
            jSONObject.put(str, (JSONObject) obj);
            return true;
        } else if (obj instanceof byte[]) {
            m8260a(str, (byte[]) obj, jSONObject);
            return true;
        } else if (obj instanceof List) {
            m8263a(str, (List<?>) obj, jSONObject);
            return true;
        } else if (obj instanceof Map) {
            m8262a(str, (Map) obj, jSONObject);
            return true;
        } else if (!(obj instanceof IMessageEntity)) {
            return false;
        } else {
            try {
                jSONObject.put(str, m8255b((IMessageEntity) obj));
                return true;
            } catch (IllegalAccessException e) {
                HMSLog.m7975d("JsonUtil", "IllegalAccessException , " + e);
                return false;
            }
        }
    }

    /* renamed from: a */
    private static void m8262a(String str, Map map, JSONObject jSONObject) throws JSONException, IllegalAccessException {
        JSONArray jSONArray = new JSONArray();
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (key instanceof IMessageEntity) {
                jSONArray.put(m8255b((IMessageEntity) key));
            } else {
                jSONArray.put(key);
            }
            if (value instanceof IMessageEntity) {
                jSONArray.put(m8255b((IMessageEntity) value));
            } else {
                jSONArray.put(value);
            }
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("_val_type_", 3);
        jSONObject2.put("_map_", jSONArray.toString());
        jSONObject.put(str, jSONObject2);
    }

    /* renamed from: a */
    private static void m8260a(String str, byte[] bArr, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("_val_type_", 2);
        try {
            jSONObject2.put("_byte_", Base64.m7969a(bArr));
        } catch (IllegalArgumentException e) {
            HMSLog.m7975d("JsonUtil", "writeByte failed : " + e.getMessage());
        }
        jSONObject.put(str, jSONObject2);
    }

    /* renamed from: a */
    private static void m8263a(String str, List<?> list, JSONObject jSONObject) throws JSONException, IllegalAccessException {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("_val_type_", 1);
        jSONObject2.put("_list_size_", list.size());
        for (int i = 0; i < list.size(); i++) {
            m8265a("_list_item_" + i, list.get(i), jSONObject2);
            if (list.get(i) instanceof IMessageEntity) {
                jSONObject2.put("_val_type_", 0);
            }
        }
        jSONObject.put(str, jSONObject2);
    }

    /* renamed from: a */
    public static IMessageEntity m8266a(String str, IMessageEntity bVar) {
        Field[] declaredFields;
        try {
            JSONObject jSONObject = new JSONObject(str);
            for (Class<?> cls = bVar.getClass(); cls != null; cls = cls.getSuperclass()) {
                for (Field field : cls.getDeclaredFields()) {
                    if (field.isAnnotationPresent(Packed.class)) {
                        try {
                            m8267a(bVar, field, jSONObject);
                        } catch (IllegalAccessException unused) {
                            HMSLog.m7975d("JsonUtil", "jsonToEntity, set value of the field exception, field name:" + field.getName());
                        }
                    }
                }
            }
        } catch (JSONException e) {
            HMSLog.m7975d("JsonUtil", "catch JSONException when parse jsonString" + e.getMessage());
        }
        return bVar;
    }

    /* renamed from: a */
    private static void m8267a(IMessageEntity bVar, Field field, JSONObject jSONObject) throws JSONException, IllegalAccessException {
        Object b = m8254b(bVar, field, jSONObject);
        if (b != null) {
            boolean isAccessible = field.isAccessible();
            m8259a(field, true);
            field.set(bVar, b);
            m8259a(field, isAccessible);
        }
    }

    /* renamed from: b */
    private static Object m8254b(IMessageEntity bVar, Field field, JSONObject jSONObject) throws JSONException, IllegalAccessException {
        Object a = m8261a(field.getName(), jSONObject);
        if (a != null) {
            try {
                if (field.getType().getName().startsWith("com.huawei") && (field.getType().newInstance() instanceof IMessageEntity)) {
                    return m8266a((String) a, (IMessageEntity) field.getType().newInstance());
                }
                if (!(a instanceof JSONObject) || !((JSONObject) a).has("_val_type_")) {
                    return a;
                }
                int i = ((JSONObject) a).getInt("_val_type_");
                if (!(i == 1 || i == 0)) {
                    if (i == 2) {
                        return m8257a((JSONObject) a);
                    }
                    if (i == 3) {
                        return m8258a(field.getGenericType(), (JSONObject) a);
                    }
                    HMSLog.m7975d("JsonUtil", "cannot support type : " + i);
                }
                return m8253b(field.getGenericType(), (JSONObject) a);
            } catch (InstantiationException unused) {
                HMSLog.m7975d("JsonUtil", "InstantiationException  ");
                return null;
            }
        }
        return null;
    }

    /* renamed from: a */
    private static Object m8261a(String str, JSONObject jSONObject) throws JSONException {
        if (jSONObject.has(str)) {
            return jSONObject.get(str);
        }
        if (jSONObject.has("header") && jSONObject.getJSONObject("header").has(str)) {
            return jSONObject.getJSONObject("header").get(str);
        }
        if (!jSONObject.has("body") || !jSONObject.getJSONObject("body").has(str)) {
            return null;
        }
        return jSONObject.getJSONObject("body").get(str);
    }

    /* renamed from: a */
    private static Map m8258a(Type type, JSONObject jSONObject) throws JSONException, IllegalAccessException, InstantiationException {
        Class cls = (Class) ((ParameterizedType) type).getActualTypeArguments()[1];
        JSONArray jSONArray = new JSONArray(jSONObject.getString("_map_"));
        HashMap hashMap = new HashMap();
        for (int i = 0; i < jSONArray.length(); i += 2) {
            if (cls.newInstance() instanceof IMessageEntity) {
                hashMap.put(jSONArray.get(i), m8266a(jSONArray.getString(i + 1), (IMessageEntity) cls.newInstance()));
            } else {
                hashMap.put(jSONArray.get(i), jSONArray.get(i + 1));
            }
        }
        return hashMap;
    }

    /* renamed from: b */
    private static List<Object> m8253b(Type type, JSONObject jSONObject) throws JSONException, IllegalAccessException, InstantiationException {
        int i = jSONObject.getInt("_list_size_");
        int i2 = jSONObject.getInt("_val_type_");
        ArrayList arrayList = new ArrayList(i);
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = jSONObject.get("_list_item_" + i3);
            if (i2 == 0) {
                arrayList.add(m8266a((String) obj, (IMessageEntity) ((Class) ((ParameterizedType) type).getActualTypeArguments()[0]).newInstance()));
            } else if (i2 == 1) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    private static byte[] m8257a(JSONObject jSONObject) throws JSONException {
        try {
            return Base64.m7970a(jSONObject.getString("_byte_"));
        } catch (IllegalArgumentException e) {
            HMSLog.m7975d("JsonUtil", "readByte failed : " + e.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    public static Object m8264a(String str, String str2) {
        JSONObject jSONObject;
        if (str.isEmpty() || str2.isEmpty()) {
            return null;
        }
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException unused) {
            HMSLog.m7975d("JsonUtil", "getInfoFromJsonobject:parser json error :" + str2);
        }
        if (!jSONObject.has(str2)) {
            return null;
        }
        Object obj = jSONObject.get(str2);
        if (obj instanceof String) {
            return obj;
        }
        return null;
    }

    /* renamed from: a */
    public static String m8256a(JSONObject jSONObject, String str) throws JSONException {
        if (jSONObject == null || !jSONObject.has(str)) {
            return null;
        }
        return jSONObject.getString(str);
    }

    /* renamed from: b */
    public static int m8252b(JSONObject jSONObject, String str) throws JSONException {
        if (jSONObject == null || !jSONObject.has(str)) {
            return -1;
        }
        return jSONObject.getInt(str);
    }
}

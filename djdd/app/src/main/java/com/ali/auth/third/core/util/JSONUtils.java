package com.ali.auth.third.core.util;

import com.pgl.sys.ces.out.ISdkLite;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class JSONUtils {
    public static Boolean optBoolean(JSONObject jSONObject, String str) {
        return Boolean.valueOf(jSONObject.has(str) ? jSONObject.optBoolean(str) : false);
    }

    public static Integer optInteger(JSONObject jSONObject, String str) {
        if (jSONObject.has(str)) {
            return Integer.valueOf(jSONObject.optInt(str));
        }
        return null;
    }

    public static Long optLong(JSONObject jSONObject, String str) {
        if (jSONObject.has(str)) {
            return Long.valueOf(jSONObject.optLong(str));
        }
        return null;
    }

    public static String optString(JSONObject jSONObject, String str) {
        if (jSONObject.has(str)) {
            return jSONObject.optString(str);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v11, types: [java.lang.Character[], T] */
    /* JADX WARN: Type inference failed for: r5v9, types: [T, java.lang.Byte[]] */
    /* JADX WARN: Unknown variable types count: 2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static <T> T parseStringValue(java.lang.String r4, java.lang.Class<T> r5) {
        /*
            Method dump skipped, instructions count: 442
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ali.auth.third.core.util.JSONUtils.parseStringValue(java.lang.String, java.lang.Class):java.lang.Object");
    }

    public static JSONArray toJsonArray(List<Object> list) {
        JSONArray jSONArray = new JSONArray();
        for (Object obj : list) {
            if (obj instanceof Map) {
                obj = toJsonObject((Map) obj);
            }
            jSONArray.put(obj);
        }
        return jSONArray;
    }

    public static JSONArray toJsonArray(Object[] objArr) {
        JSONArray jSONArray = new JSONArray();
        for (Object obj : objArr) {
            if (obj instanceof Map) {
                obj = toJsonObject((Map) obj);
            }
            jSONArray.put(obj);
        }
        return jSONArray;
    }

    public static JSONObject toJsonObject(Map<String, ? extends Object> map) {
        String key;
        JSONObject jSONObject = new JSONObject();
        try {
            for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                Object value = entry.getValue();
                if (value != null) {
                    if (value instanceof Map) {
                        key = entry.getKey();
                        value = toJsonObject((Map) value);
                    } else if (value instanceof List) {
                        key = entry.getKey();
                        value = toJsonArray((List) value);
                    } else if (value.getClass().isArray()) {
                        key = entry.getKey();
                        value = toJsonArray((Object[]) value);
                    } else {
                        key = entry.getKey();
                    }
                    jSONObject.put(key, value);
                }
            }
            return jSONObject;
        } catch (JSONException e2) {
            throw new RuntimeException(e2);
        }
    }

    public static List<Object> toList(JSONArray jSONArray) throws JSONException {
        if (jSONArray == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(jSONArray.length());
        int length = jSONArray.length();
        for (int i2 = 0; i2 < length; i2++) {
            Object obj = jSONArray.get(i2);
            arrayList.add(obj instanceof JSONObject ? toMap((JSONObject) obj) : obj instanceof JSONArray ? toList((JSONArray) obj) : jSONArray.get(i2));
        }
        return arrayList;
    }

    public static Map<String, Object> toMap(Map<String, Object> map, JSONObject jSONObject) throws JSONException {
        if (map == null) {
            map = new HashMap<>();
        }
        if (jSONObject == null) {
            return map;
        }
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            Object opt = jSONObject.opt(next);
            if (opt instanceof JSONObject) {
                opt = toMap((JSONObject) opt);
            } else if (opt instanceof JSONArray) {
                opt = toList((JSONArray) opt);
            }
            map.put(next, opt);
        }
        return map;
    }

    public static Map<String, Object> toMap(JSONObject jSONObject) throws JSONException {
        return toMap(null, jSONObject);
    }

    public static <T> T toPOJO(JSONObject jSONObject, Class<T> cls) {
        Field[] fields;
        char c2;
        Object obj;
        if (jSONObject == null || cls == null || cls == Void.TYPE) {
            return null;
        }
        try {
            T newInstance = cls.newInstance();
            for (Field field : cls.getFields()) {
                Class<?> type = field.getType();
                String name = field.getName();
                if (jSONObject.has(name)) {
                    if (!type.isPrimitive()) {
                        if (type == String.class) {
                            obj = jSONObject.getString(name);
                        } else {
                            if (!(type == Boolean.class || type == Integer.class || type == Short.class || type == Long.class || type == Double.class)) {
                                obj = type.isArray() ? toPOJOArray(jSONObject.getJSONArray(name), type.getComponentType()) : Map.class.isAssignableFrom(type) ? toMap(jSONObject.getJSONObject(name)) : toPOJO(jSONObject.getJSONObject(name), type);
                            }
                            obj = jSONObject.get(name);
                        }
                        field.set(newInstance, obj);
                    } else if (type == Boolean.TYPE) {
                        field.setBoolean(newInstance, jSONObject.getBoolean(name));
                    } else if (type == Byte.TYPE) {
                        field.setByte(newInstance, (byte) jSONObject.getInt(name));
                    } else if (type == Character.TYPE) {
                        String string = jSONObject.getString(name);
                        if (!(string == null || string.length() == 0)) {
                            c2 = string.charAt(0);
                            field.setChar(newInstance, c2);
                        }
                        c2 = 0;
                        field.setChar(newInstance, c2);
                    } else if (type == Short.TYPE) {
                        field.setShort(newInstance, (short) jSONObject.getInt(name));
                    } else if (type == Integer.TYPE) {
                        field.setInt(newInstance, jSONObject.getInt(name));
                    } else if (type == Long.TYPE) {
                        field.setLong(newInstance, jSONObject.getLong(name));
                    } else if (type == Float.TYPE) {
                        field.setFloat(newInstance, (float) jSONObject.getDouble(name));
                    } else if (type == Double.TYPE) {
                        field.setDouble(newInstance, jSONObject.getDouble(name));
                    }
                }
            }
            return newInstance;
        } catch (Exception e2) {
            throw new RuntimeException(e2);
        }
    }

    public static <T> T[] toPOJOArray(JSONArray jSONArray, Class<T> cls) {
        char c2;
        Object obj;
        if (jSONArray == null || cls == null || cls == Void.TYPE) {
            return null;
        }
        Object newInstance = Array.newInstance((Class<?>) cls, jSONArray.length());
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            try {
                if (!cls.isPrimitive()) {
                    if (cls == String.class) {
                        obj = jSONArray.getString(i2);
                    } else {
                        if (!(cls == Boolean.class || cls == Integer.class || cls == Short.class || cls == Long.class || cls == Double.class)) {
                            obj = cls.isArray() ? toPOJOArray(jSONArray.getJSONArray(i2), cls.getComponentType()) : Map.class.isAssignableFrom(cls) ? toMap(jSONArray.getJSONObject(i2)) : toPOJO(jSONArray.getJSONObject(i2), cls);
                        }
                        obj = jSONArray.get(i2);
                    }
                    Array.set(newInstance, i2, obj);
                } else if (cls == Boolean.TYPE) {
                    Array.setBoolean(newInstance, i2, jSONArray.getBoolean(i2));
                } else if (cls == Byte.TYPE) {
                    Array.setByte(newInstance, i2, (byte) jSONArray.getInt(i2));
                } else if (cls == Character.TYPE) {
                    String string = jSONArray.getString(i2);
                    if (!(string == null || string.length() == 0)) {
                        c2 = string.charAt(0);
                        Array.setChar(newInstance, i2, c2);
                    }
                    c2 = 0;
                    Array.setChar(newInstance, i2, c2);
                } else if (cls == Short.TYPE) {
                    Array.setShort(newInstance, i2, (short) jSONArray.getInt(i2));
                } else if (cls == Integer.TYPE) {
                    Array.setInt(newInstance, i2, jSONArray.getInt(i2));
                } else if (cls == Long.TYPE) {
                    Array.setLong(newInstance, i2, jSONArray.getLong(i2));
                } else if (cls == Float.TYPE) {
                    Array.setFloat(newInstance, i2, (float) jSONArray.getDouble(i2));
                } else if (cls == Double.TYPE) {
                    Array.setDouble(newInstance, i2, jSONArray.getDouble(i2));
                }
            } catch (JSONException e2) {
                throw new RuntimeException(e2);
            }
        }
        return (T[]) ((Object[]) newInstance);
    }

    /* renamed from: ٌٌٍََََُُُّّّْٕٜٖٜٟٖٟٕٔٔٚٚٔ٘ٗٗٞٚٛٚٓٝٙٓ٘ٞ  reason: not valid java name and contains not printable characters */
    private static String m216(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 62514));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 13188));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 167));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٌٍٍَََََُِِِِٕٕٕٕٟٖٖٞٓٗٞٓٔٔٗٗٞٞ٘٘ٛٝٛٛ  reason: not valid java name and contains not printable characters */
    private static int m217(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1257328949);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }
}

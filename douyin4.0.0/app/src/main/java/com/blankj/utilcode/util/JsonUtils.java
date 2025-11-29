package com.blankj.utilcode.util;

import android.util.Log;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.blankj.utilcode.util.ad */
/* loaded from: classes.dex */
public final class JsonUtils {

    /* renamed from: a */
    private static final byte f12572a = 0;

    /* renamed from: b */
    private static final byte f12573b = 1;

    /* renamed from: c */
    private static final byte f12574c = 2;

    /* renamed from: d */
    private static final byte f12575d = 3;

    /* renamed from: e */
    private static final byte f12576e = 4;

    /* renamed from: f */
    private static final byte f12577f = 5;

    /* renamed from: g */
    private static final byte f12578g = 6;

    private JsonUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static boolean m30813a(JSONObject jSONObject, String str) {
        return m30805a(jSONObject, str, false);
    }

    /* renamed from: a */
    public static boolean m30805a(JSONObject jSONObject, String str, boolean z) {
        return ((Boolean) m30809a(jSONObject, str, Boolean.valueOf(z), (byte) 0)).booleanValue();
    }

    /* renamed from: a */
    public static boolean m30822a(String str, String str2) {
        return m30814a(str, str2, false);
    }

    /* renamed from: a */
    public static boolean m30814a(String str, String str2, boolean z) {
        return ((Boolean) m30818a(str, str2, Boolean.valueOf(z), (byte) 0)).booleanValue();
    }

    /* renamed from: b */
    public static int m30803b(JSONObject jSONObject, String str) {
        return m30811a(jSONObject, str, -1);
    }

    /* renamed from: a */
    public static int m30811a(JSONObject jSONObject, String str, int i) {
        return ((Integer) m30809a(jSONObject, str, Integer.valueOf(i), (byte) 1)).intValue();
    }

    /* renamed from: b */
    public static int m30804b(String str, String str2) {
        return m30820a(str, str2, -1);
    }

    /* renamed from: a */
    public static int m30820a(String str, String str2, int i) {
        return ((Integer) m30818a(str, str2, Integer.valueOf(i), (byte) 1)).intValue();
    }

    /* renamed from: c */
    public static long m30801c(JSONObject jSONObject, String str) {
        return m30810a(jSONObject, str, -1L);
    }

    /* renamed from: a */
    public static long m30810a(JSONObject jSONObject, String str, long j) {
        return ((Long) m30809a(jSONObject, str, Long.valueOf(j), (byte) 2)).longValue();
    }

    /* renamed from: c */
    public static long m30802c(String str, String str2) {
        return m30819a(str, str2, -1L);
    }

    /* renamed from: a */
    public static long m30819a(String str, String str2, long j) {
        return ((Long) m30818a(str, str2, Long.valueOf(j), (byte) 2)).longValue();
    }

    /* renamed from: d */
    public static double m30799d(JSONObject jSONObject, String str) {
        return m30812a(jSONObject, str, -1.0d);
    }

    /* renamed from: a */
    public static double m30812a(JSONObject jSONObject, String str, double d) {
        return ((Double) m30809a(jSONObject, str, Double.valueOf(d), (byte) 3)).doubleValue();
    }

    /* renamed from: d */
    public static double m30800d(String str, String str2) {
        return m30821a(str, str2, -1.0d);
    }

    /* renamed from: a */
    public static double m30821a(String str, String str2, double d) {
        return ((Double) m30818a(str, str2, Double.valueOf(d), (byte) 3)).doubleValue();
    }

    /* renamed from: e */
    public static String m30797e(JSONObject jSONObject, String str) {
        return m30808a(jSONObject, str, "");
    }

    /* renamed from: a */
    public static String m30808a(JSONObject jSONObject, String str, String str2) {
        return (String) m30809a(jSONObject, str, str2, (byte) 4);
    }

    /* renamed from: e */
    public static String m30798e(String str, String str2) {
        return m30817a(str, str2, "");
    }

    /* renamed from: a */
    public static String m30817a(String str, String str2, String str3) {
        return (String) m30818a(str, str2, str3, (byte) 4);
    }

    /* renamed from: a */
    public static JSONObject m30806a(JSONObject jSONObject, String str, JSONObject jSONObject2) {
        return (JSONObject) m30809a(jSONObject, str, jSONObject2, (byte) 5);
    }

    /* renamed from: a */
    public static JSONObject m30815a(String str, String str2, JSONObject jSONObject) {
        return (JSONObject) m30818a(str, str2, jSONObject, (byte) 5);
    }

    /* renamed from: a */
    public static JSONArray m30807a(JSONObject jSONObject, String str, JSONArray jSONArray) {
        return (JSONArray) m30809a(jSONObject, str, jSONArray, (byte) 6);
    }

    /* renamed from: a */
    public static JSONArray m30816a(String str, String str2, JSONArray jSONArray) {
        return (JSONArray) m30818a(str, str2, jSONArray, (byte) 6);
    }

    /* renamed from: a */
    private static <T> T m30809a(JSONObject jSONObject, String str, T t, byte b) {
        if (jSONObject == null || str == null || str.length() == 0) {
            return t;
        }
        try {
            if (b == 0) {
                return (T) Boolean.valueOf(jSONObject.getBoolean(str));
            }
            if (b == 1) {
                return (T) Integer.valueOf(jSONObject.getInt(str));
            }
            if (b == 2) {
                return (T) Long.valueOf(jSONObject.getLong(str));
            }
            if (b == 3) {
                return (T) Double.valueOf(jSONObject.getDouble(str));
            }
            if (b == 4) {
                return (T) jSONObject.getString(str);
            }
            if (b == 5) {
                return (T) jSONObject.getJSONObject(str);
            }
            return b == 6 ? (T) jSONObject.getJSONArray(str) : t;
        } catch (JSONException e) {
            Log.e("JsonUtils", "getValueByType: ", e);
            return t;
        }
    }

    /* renamed from: a */
    private static <T> T m30818a(String str, String str2, T t, byte b) {
        if (str == null || str.length() == 0 || str2 == null || str2.length() == 0) {
            return t;
        }
        try {
            return (T) m30809a(new JSONObject(str), str2, t, b);
        } catch (JSONException e) {
            Log.e("JsonUtils", "getValueByType: ", e);
            return t;
        }
    }

    /* renamed from: a */
    public static String m30824a(String str) {
        return m30823a(str, 4);
    }

    /* renamed from: a */
    public static String m30823a(String str, int i) {
        try {
            int length = str.length();
            for (int i2 = 0; i2 < length; i2++) {
                char charAt = str.charAt(i2);
                if (charAt == '{') {
                    return new JSONObject(str).toString(i);
                }
                if (charAt == '[') {
                    return new JSONArray(str).toString(i);
                }
                if (!Character.isWhitespace(charAt)) {
                    return str;
                }
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return str;
    }
}

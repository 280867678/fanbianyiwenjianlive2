package com.blankj.utilcode.util;

import android.util.Log;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.blankj.utilcode.util.ac */
/* loaded from: classes.dex */
public final class JsonUtils {

    /* renamed from: a */
    private static final byte f10956a = 0;

    /* renamed from: b */
    private static final byte f10957b = 1;

    /* renamed from: c */
    private static final byte f10958c = 2;

    /* renamed from: d */
    private static final byte f10959d = 3;

    /* renamed from: e */
    private static final byte f10960e = 4;

    /* renamed from: f */
    private static final byte f10961f = 5;

    /* renamed from: g */
    private static final byte f10962g = 6;

    private JsonUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static boolean m27148a(JSONObject jSONObject, String str) {
        return m27140a(jSONObject, str, false);
    }

    /* renamed from: a */
    public static boolean m27140a(JSONObject jSONObject, String str, boolean z) {
        return ((Boolean) m27144a(jSONObject, str, Boolean.valueOf(z), (byte) 0)).booleanValue();
    }

    /* renamed from: a */
    public static boolean m27157a(String str, String str2) {
        return m27149a(str, str2, false);
    }

    /* renamed from: a */
    public static boolean m27149a(String str, String str2, boolean z) {
        return ((Boolean) m27153a(str, str2, Boolean.valueOf(z), (byte) 0)).booleanValue();
    }

    /* renamed from: b */
    public static int m27138b(JSONObject jSONObject, String str) {
        return m27146a(jSONObject, str, -1);
    }

    /* renamed from: a */
    public static int m27146a(JSONObject jSONObject, String str, int i) {
        return ((Integer) m27144a(jSONObject, str, Integer.valueOf(i), (byte) 1)).intValue();
    }

    /* renamed from: b */
    public static int m27139b(String str, String str2) {
        return m27155a(str, str2, -1);
    }

    /* renamed from: a */
    public static int m27155a(String str, String str2, int i) {
        return ((Integer) m27153a(str, str2, Integer.valueOf(i), (byte) 1)).intValue();
    }

    /* renamed from: c */
    public static long m27136c(JSONObject jSONObject, String str) {
        return m27145a(jSONObject, str, -1L);
    }

    /* renamed from: a */
    public static long m27145a(JSONObject jSONObject, String str, long j) {
        return ((Long) m27144a(jSONObject, str, Long.valueOf(j), (byte) 2)).longValue();
    }

    /* renamed from: c */
    public static long m27137c(String str, String str2) {
        return m27154a(str, str2, -1L);
    }

    /* renamed from: a */
    public static long m27154a(String str, String str2, long j) {
        return ((Long) m27153a(str, str2, Long.valueOf(j), (byte) 2)).longValue();
    }

    /* renamed from: d */
    public static double m27134d(JSONObject jSONObject, String str) {
        return m27147a(jSONObject, str, -1.0d);
    }

    /* renamed from: a */
    public static double m27147a(JSONObject jSONObject, String str, double d) {
        return ((Double) m27144a(jSONObject, str, Double.valueOf(d), (byte) 3)).doubleValue();
    }

    /* renamed from: d */
    public static double m27135d(String str, String str2) {
        return m27156a(str, str2, -1.0d);
    }

    /* renamed from: a */
    public static double m27156a(String str, String str2, double d) {
        return ((Double) m27153a(str, str2, Double.valueOf(d), (byte) 3)).doubleValue();
    }

    /* renamed from: e */
    public static String m27132e(JSONObject jSONObject, String str) {
        return m27143a(jSONObject, str, "");
    }

    /* renamed from: a */
    public static String m27143a(JSONObject jSONObject, String str, String str2) {
        return (String) m27144a(jSONObject, str, str2, (byte) 4);
    }

    /* renamed from: e */
    public static String m27133e(String str, String str2) {
        return m27152a(str, str2, "");
    }

    /* renamed from: a */
    public static String m27152a(String str, String str2, String str3) {
        return (String) m27153a(str, str2, str3, (byte) 4);
    }

    /* renamed from: a */
    public static JSONObject m27141a(JSONObject jSONObject, String str, JSONObject jSONObject2) {
        return (JSONObject) m27144a(jSONObject, str, jSONObject2, (byte) 5);
    }

    /* renamed from: a */
    public static JSONObject m27150a(String str, String str2, JSONObject jSONObject) {
        return (JSONObject) m27153a(str, str2, jSONObject, (byte) 5);
    }

    /* renamed from: a */
    public static JSONArray m27142a(JSONObject jSONObject, String str, JSONArray jSONArray) {
        return (JSONArray) m27144a(jSONObject, str, jSONArray, (byte) 6);
    }

    /* renamed from: a */
    public static JSONArray m27151a(String str, String str2, JSONArray jSONArray) {
        return (JSONArray) m27153a(str, str2, jSONArray, (byte) 6);
    }

    /* renamed from: a */
    private static <T> T m27144a(JSONObject jSONObject, String str, T t, byte b) {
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
    private static <T> T m27153a(String str, String str2, T t, byte b) {
        if (str == null || str.length() == 0 || str2 == null || str2.length() == 0) {
            return t;
        }
        try {
            return (T) m27144a(new JSONObject(str), str2, t, b);
        } catch (JSONException e) {
            Log.e("JsonUtils", "getValueByType: ", e);
            return t;
        }
    }

    /* renamed from: a */
    public static String m27159a(String str) {
        return m27158a(str, 4);
    }

    /* renamed from: a */
    public static String m27158a(String str, int i) {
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

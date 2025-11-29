package com.blankj.utilcode.util;

import android.util.Log;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.blankj.utilcode.util.ac */
/* loaded from: classes2.dex */
public final class C3610ac {

    /* renamed from: a */
    private static final byte f10848a = 0;

    /* renamed from: b */
    private static final byte f10849b = 1;

    /* renamed from: c */
    private static final byte f10850c = 2;

    /* renamed from: d */
    private static final byte f10851d = 3;

    /* renamed from: e */
    private static final byte f10852e = 4;

    /* renamed from: f */
    private static final byte f10853f = 5;

    /* renamed from: g */
    private static final byte f10854g = 6;

    private C3610ac() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static boolean m59497a(JSONObject jSONObject, String str) {
        return m59489a(jSONObject, str, false);
    }

    /* renamed from: a */
    public static boolean m59489a(JSONObject jSONObject, String str, boolean z) {
        return ((Boolean) m59493a(jSONObject, str, Boolean.valueOf(z), (byte) 0)).booleanValue();
    }

    /* renamed from: a */
    public static boolean m59506a(String str, String str2) {
        return m59498a(str, str2, false);
    }

    /* renamed from: a */
    public static boolean m59498a(String str, String str2, boolean z) {
        return ((Boolean) m59502a(str, str2, Boolean.valueOf(z), (byte) 0)).booleanValue();
    }

    /* renamed from: b */
    public static int m59487b(JSONObject jSONObject, String str) {
        return m59495a(jSONObject, str, -1);
    }

    /* renamed from: a */
    public static int m59495a(JSONObject jSONObject, String str, int i) {
        return ((Integer) m59493a(jSONObject, str, Integer.valueOf(i), (byte) 1)).intValue();
    }

    /* renamed from: b */
    public static int m59488b(String str, String str2) {
        return m59504a(str, str2, -1);
    }

    /* renamed from: a */
    public static int m59504a(String str, String str2, int i) {
        return ((Integer) m59502a(str, str2, Integer.valueOf(i), (byte) 1)).intValue();
    }

    /* renamed from: c */
    public static long m59485c(JSONObject jSONObject, String str) {
        return m59494a(jSONObject, str, -1L);
    }

    /* renamed from: a */
    public static long m59494a(JSONObject jSONObject, String str, long j) {
        return ((Long) m59493a(jSONObject, str, Long.valueOf(j), (byte) 2)).longValue();
    }

    /* renamed from: c */
    public static long m59486c(String str, String str2) {
        return m59503a(str, str2, -1L);
    }

    /* renamed from: a */
    public static long m59503a(String str, String str2, long j) {
        return ((Long) m59502a(str, str2, Long.valueOf(j), (byte) 2)).longValue();
    }

    /* renamed from: d */
    public static double m59483d(JSONObject jSONObject, String str) {
        return m59496a(jSONObject, str, -1.0d);
    }

    /* renamed from: a */
    public static double m59496a(JSONObject jSONObject, String str, double d) {
        return ((Double) m59493a(jSONObject, str, Double.valueOf(d), (byte) 3)).doubleValue();
    }

    /* renamed from: d */
    public static double m59484d(String str, String str2) {
        return m59505a(str, str2, -1.0d);
    }

    /* renamed from: a */
    public static double m59505a(String str, String str2, double d) {
        return ((Double) m59502a(str, str2, Double.valueOf(d), (byte) 3)).doubleValue();
    }

    /* renamed from: e */
    public static String m59481e(JSONObject jSONObject, String str) {
        return m59492a(jSONObject, str, "");
    }

    /* renamed from: a */
    public static String m59492a(JSONObject jSONObject, String str, String str2) {
        return (String) m59493a(jSONObject, str, str2, (byte) 4);
    }

    /* renamed from: e */
    public static String m59482e(String str, String str2) {
        return m59501a(str, str2, "");
    }

    /* renamed from: a */
    public static String m59501a(String str, String str2, String str3) {
        return (String) m59502a(str, str2, str3, (byte) 4);
    }

    /* renamed from: a */
    public static JSONObject m59490a(JSONObject jSONObject, String str, JSONObject jSONObject2) {
        return (JSONObject) m59493a(jSONObject, str, jSONObject2, (byte) 5);
    }

    /* renamed from: a */
    public static JSONObject m59499a(String str, String str2, JSONObject jSONObject) {
        return (JSONObject) m59502a(str, str2, jSONObject, (byte) 5);
    }

    /* renamed from: a */
    public static JSONArray m59491a(JSONObject jSONObject, String str, JSONArray jSONArray) {
        return (JSONArray) m59493a(jSONObject, str, jSONArray, (byte) 6);
    }

    /* renamed from: a */
    public static JSONArray m59500a(String str, String str2, JSONArray jSONArray) {
        return (JSONArray) m59502a(str, str2, jSONArray, (byte) 6);
    }

    /* renamed from: a */
    private static <T> T m59493a(JSONObject jSONObject, String str, T t, byte b) {
        if (!(jSONObject == null || str == null || str.length() == 0)) {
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
                if (b == 6) {
                    return (T) jSONObject.getJSONArray(str);
                }
            } catch (JSONException e) {
                Log.e("JsonUtils", "getValueByType: ", e);
            }
        }
        return t;
    }

    /* renamed from: a */
    private static <T> T m59502a(String str, String str2, T t, byte b) {
        if (!(str == null || str.length() == 0 || str2 == null || str2.length() == 0)) {
            try {
                return (T) m59493a(new JSONObject(str), str2, t, b);
            } catch (JSONException e) {
                Log.e("JsonUtils", "getValueByType: ", e);
            }
        }
        return t;
    }

    /* renamed from: a */
    public static String m59508a(String str) {
        return m59507a(str, 4);
    }

    /* renamed from: a */
    public static String m59507a(String str, int i) {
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

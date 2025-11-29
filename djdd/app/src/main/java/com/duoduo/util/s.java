package com.duoduo.util;

import com.pgl.sys.ces.out.ISdkLite;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: JsonUtils.java */
/* loaded from: classes.dex */
public class s {
    public static int a(JSONObject jSONObject, String str, int i2) {
        if (jSONObject != null) {
            try {
                if (jSONObject.has(str)) {
                    return jSONObject.getInt(str);
                }
            } catch (Exception unused) {
            }
        }
        return i2;
    }

    public static double b(JSONObject jSONObject, String str) throws JSONException {
        a(jSONObject);
        return a(jSONObject, str, -1.0d);
    }

    public static int c(JSONObject jSONObject, String str) throws JSONException {
        a(jSONObject);
        return jSONObject.getInt(str);
    }

    public static JSONArray d(JSONObject jSONObject, String str) {
        if (jSONObject != null) {
            try {
                if (jSONObject.has(str)) {
                    return jSONObject.getJSONArray(str);
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public static JSONObject e(JSONObject jSONObject, String str) {
        if (jSONObject == null) {
            return null;
        }
        try {
            if (jSONObject.has(str)) {
                return jSONObject.getJSONObject(str);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public static long f(JSONObject jSONObject, String str) throws JSONException {
        a(jSONObject);
        return a(jSONObject, str, -1L);
    }

    public static String g(JSONObject jSONObject, String str) throws JSONException {
        a(jSONObject);
        return a(jSONObject, str, "");
    }

    /* renamed from: ًًًًٌٌٌٌٍٍََُِّّْْْْٕٜٖٟٕٓٗٓ٘ٗ٘ٛٚٝ٘ٓٔٔٙٔ  reason: not valid java name and contains not printable characters */
    private static int m4077(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1283883109;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٌٌٍُُُُّّْْٜٜٕٜٖٜٗٔٛٔٝٛٝٔ٘ٗٞٙٙ٘ٛٙٙٛٗٞ  reason: not valid java name and contains not printable characters */
    private static String m4078(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 64095));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 34949));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 30324));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public static List<Integer> a(JSONObject jSONObject, String str, List<Integer> list) {
        if (jSONObject != null) {
            try {
                if (jSONObject.has(str)) {
                    JSONArray jSONArray = jSONObject.getJSONArray(str);
                    ArrayList arrayList = new ArrayList();
                    for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                        arrayList.add(Integer.valueOf(jSONArray.getInt(i2)));
                    }
                    return arrayList;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return list;
    }

    public static String a(JSONObject jSONObject, String str, String str2) {
        if (jSONObject != null) {
            try {
                if (jSONObject.has(str)) {
                    String string = jSONObject.getString(str);
                    if (!k0.e(string)) {
                        return string;
                    }
                }
            } catch (JSONException unused) {
            }
        }
        return str2;
    }

    public static boolean a(JSONObject jSONObject, String str) throws JSONException {
        a(jSONObject);
        return a(jSONObject, str, false);
    }

    public static boolean a(JSONObject jSONObject, String str, boolean z) {
        if (jSONObject != null) {
            try {
                if (jSONObject.has(str)) {
                    return jSONObject.getBoolean(str);
                }
            } catch (JSONException unused) {
            }
        }
        return z;
    }

    public static double a(JSONObject jSONObject, String str, double d2) {
        if (jSONObject != null) {
            try {
                if (jSONObject.has(str)) {
                    return jSONObject.getDouble(str);
                }
            } catch (JSONException unused) {
            }
        }
        return d2;
    }

    public static long a(JSONObject jSONObject, String str, long j2) {
        if (jSONObject != null) {
            try {
                if (jSONObject.has(str)) {
                    return jSONObject.getLong(str);
                }
            } catch (JSONException unused) {
            }
        }
        return j2;
    }

    private static void a(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            throw new JSONException(m4078("卑裶瘛ﾑ奔裬瘇\uffdf僧裰瘘ﾓ").intern());
        }
    }
}

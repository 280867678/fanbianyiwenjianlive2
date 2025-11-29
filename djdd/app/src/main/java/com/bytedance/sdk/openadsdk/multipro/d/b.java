package com.bytedance.sdk.openadsdk.multipro.d;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.pgl.sys.ces.out.ISdkLite;
import com.yalantis.ucrop.view.CropImageView;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Map;

/* compiled from: SPMultiHelperImpl.java */
/* loaded from: classes.dex */
class b {

    /* renamed from: a  reason: collision with root package name */
    private static SoftReference<Map<String, Map<String, Object>>> f3457a;

    private static String a(String str) {
        return TextUtils.isEmpty(str) ? m2392("䮼蝶ꄲﾚ䮣蝶ꄿﾍ䮐蝲ꄮﾐ䮿蝣ꄴﾞ䮫蝵ꄾﾔ").intern() : str;
    }

    private static void b(String str) {
        Map<String, Object> map;
        SoftReference<Map<String, Map<String, Object>>> softReference = f3457a;
        if (softReference != null && softReference.get() != null && (map = f3457a.get().get(a(str))) != null) {
            map.clear();
        }
    }

    private static SharedPreferences c(Context context, String str) {
        if (context == null) {
            return null;
        }
        return context.getSharedPreferences(a(str), 0);
    }

    /* renamed from: ًٌٌٌٍٍَُُُُِِّّْٜٕٟٖٕٖٜٟٓٙٛٛٔٙٚ٘ٚٗٙٚٝ٘ٛ٘  reason: not valid java name and contains not printable characters */
    private static int m2391(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1575341257);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌَُُُِِِّْٟٖٟٜٟٟٕٖٕٟٟٕٛٔٝٝٚٚ٘ٝٙ٘ٙٔٓٚٔٗ  reason: not valid java name and contains not printable characters */
    private static String m2392(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 19407));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 34566));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 41306));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    private static Object a(String str, String str2) {
        Map<String, Map<String, Object>> map;
        Map<String, Object> map2;
        SoftReference<Map<String, Map<String, Object>>> softReference = f3457a;
        if (softReference == null || (map = softReference.get()) == null || (map2 = map.get(a(str))) == null) {
            return null;
        }
        return map2.get(str2);
    }

    private static String c(Context context, String str, String str2, String str3) {
        SharedPreferences c2 = c(context, str);
        return c2 == null ? str3 : c2.getString(str2, str3);
    }

    private static Object b(Context context, String str, String str2, String str3) {
        String a2 = a(str);
        if (!a(context, a2, str2)) {
            return null;
        }
        if (str3.equalsIgnoreCase(m2392("䮼蝲ꄨﾖ䮡蝡").intern())) {
            return c(context, a2, str2, null);
        }
        if (str3.equalsIgnoreCase(m2392("䮭蝩ꄵﾓ䮪蝧ꄴ").intern())) {
            return Boolean.valueOf(a(context, a2, str2, false));
        }
        if (str3.equalsIgnoreCase(m2392("䮦蝨ꄮ").intern())) {
            return Integer.valueOf(a(context, a2, str2, 0));
        }
        if (str3.equalsIgnoreCase(m2392("䮣蝩ꄴﾘ").intern())) {
            return Long.valueOf(a(context, a2, str2, 0L));
        }
        if (str3.equalsIgnoreCase(m2392("䮩蝪ꄵﾞ䮻").intern())) {
            return Float.valueOf(a(context, a2, str2, (float) CropImageView.DEFAULT_ASPECT_RATIO));
        }
        if (str3.equalsIgnoreCase(m2392("䮼蝲ꄨﾖ䮡蝡ꄅﾌ䮪蝲").intern())) {
            return c(context, a2, str2, null);
        }
        return null;
    }

    private static void a(String str, String str2, Object obj) {
        SoftReference<Map<String, Map<String, Object>>> softReference = f3457a;
        if (softReference == null || softReference.get() == null) {
            f3457a = new SoftReference<>(new HashMap());
        }
        String a2 = a(str);
        Map<String, Map<String, Object>> map = f3457a.get();
        if (map.get(a2) == null) {
            map.put(a2, new HashMap());
        }
        map.get(a2).put(str2, obj);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static synchronized <T> void a(Context context, String str, String str2, T t) {
        synchronized (b.class) {
            SharedPreferences c2 = c(context, str);
            if (c2 != null) {
                if (!t.equals(a(str, str2))) {
                    SharedPreferences.Editor edit = c2.edit();
                    if (t instanceof Boolean) {
                        edit.putBoolean(str2, ((Boolean) t).booleanValue());
                    }
                    if (t instanceof String) {
                        edit.putString(str2, (String) t);
                    }
                    if (t instanceof Integer) {
                        edit.putInt(str2, ((Integer) t).intValue());
                    }
                    if (t instanceof Long) {
                        edit.putLong(str2, ((Long) t).longValue());
                    }
                    if (t instanceof Float) {
                        edit.putFloat(str2, ((Float) t).floatValue());
                    }
                    edit.apply();
                    a(str, str2, t);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void b(Context context, String str, String str2) {
        SharedPreferences c2 = c(context, str);
        if (c2 != null) {
            SharedPreferences.Editor edit = c2.edit();
            edit.remove(str2);
            edit.apply();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Map<String, ?> b(Context context, String str) {
        return c(context, str).getAll();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String a(Context context, String str, String str2, String str3) {
        Object a2 = a(str, str2);
        if (a2 != null) {
            return a2 + "";
        }
        Object b2 = b(context, str, str2, str3);
        a(str, str2, b2);
        return b2 + "";
    }

    private static int a(Context context, String str, String str2, int i2) {
        SharedPreferences c2 = c(context, str);
        return c2 == null ? i2 : c2.getInt(str2, i2);
    }

    private static float a(Context context, String str, String str2, float f2) {
        SharedPreferences c2 = c(context, str);
        return c2 == null ? f2 : c2.getFloat(str2, f2);
    }

    private static boolean a(Context context, String str, String str2, boolean z) {
        SharedPreferences c2 = c(context, str);
        return c2 == null ? z : c2.getBoolean(str2, z);
    }

    private static long a(Context context, String str, String str2, long j2) {
        SharedPreferences c2 = c(context, str);
        return c2 == null ? j2 : c2.getLong(str2, j2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean a(Context context, String str, String str2) {
        SharedPreferences c2 = c(context, str);
        return c2 != null && c2.contains(str2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(Context context, String str) {
        SharedPreferences.Editor edit = c(context, str).edit();
        edit.clear();
        edit.apply();
        b(str);
    }
}

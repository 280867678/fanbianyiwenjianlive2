package defpackage;

import android.text.TextUtils;
import com.zzbwuhan.beard.BCrypto;
import java.util.HashMap;
import java.util.Map;

/* compiled from: HlsPlayConstant.java */
/* renamed from: k4  reason: default package */
/* loaded from: classes.dex */
public class k4 {
    private static Map<String, Object> a = new HashMap();

    public static void a(Map<String, Object> map, int i) {
        if (map != null) {
            map.put("hls_play_ts_count", new Integer(i));
        }
    }

    private static j4 b(Map<String, Object> map, String str) {
        Object obj;
        String a2 = a(str);
        if (!TextUtils.isEmpty(a2) && (obj = map.get(a2)) != null) {
            return (j4) obj;
        }
        return null;
    }

    public static boolean c(Map<String, Object> map) {
        Object obj;
        return (map == null || (obj = map.get("hls_play_m3u8_load")) == null || ((Integer) obj).intValue() <= 1) ? false : true;
    }

    public static void d(Map<String, Object> map) {
        if (map != null) {
            Object obj = map.get("hls_play_m3u8_load");
            if (obj == null) {
                map.put("hls_play_m3u8_load", new Integer(1));
            } else {
                map.put("hls_play_m3u8_load", Integer.valueOf(((Integer) obj).intValue() + 1));
            }
        }
    }

    public static void e(Map<String, Object> map, String str) {
        b(map, c(map, str));
    }

    public static int a(Map<String, Object> map) {
        Object obj = map.get("hls_play_ts_count");
        if (obj == null) {
            return 0;
        }
        return ((Integer) obj).intValue();
    }

    public static Long e() {
        Object obj = a.get("hls_play_key_ptr");
        if (obj != null) {
            return Long.valueOf(((Long) obj).longValue());
        }
        String c = c();
        if (TextUtils.isEmpty(c)) {
            return 0L;
        }
        long decodeKey = BCrypto.decodeKey(c, d());
        a(Long.valueOf(decodeKey));
        return Long.valueOf(decodeKey);
    }

    public static String a(String str) {
        return TextUtils.isEmpty(str) ? "" : o4.e(str);
    }

    private static int c(Map<String, Object> map, String str) {
        j4 b = b(map, str);
        if (b == null) {
            return 0;
        }
        return b.a;
    }

    public static int b(Map<String, Object> map) {
        Object obj = map.get("hls_play_current_num");
        if (obj == null) {
            return 0;
        }
        return ((Integer) obj).intValue();
    }

    public static j4 a(Map<String, Object> map, String str) {
        Object obj;
        if (map == null || TextUtils.isEmpty(str) || (obj = map.get(str)) == null) {
            return null;
        }
        return (j4) obj;
    }

    public static String c() {
        Object obj = a.get("hls_play_m3u8_key");
        return obj == null ? "" : obj.toString();
    }

    private static void b(Map<String, Object> map, int i) {
        if (map != null) {
            map.put("hls_play_current_num", Integer.valueOf(i));
        }
    }

    public static boolean d(Map<String, Object> map, String str) {
        j4 b = b(map, str);
        if (b == null) {
            return false;
        }
        int i = b.a;
        int b2 = b(map);
        return b2 != 0 && b2 + 1 == i;
    }

    public static void b(String str) {
        a.put("hls_play_m3u8_key", str);
    }

    public static void a(int i) {
        a.put("hls_play_m3u8_key_index", Integer.valueOf(i));
    }

    public static boolean b() {
        Object obj = a.get("hls_play_is_error");
        if (obj != null) {
            return ((Boolean) obj).booleanValue();
        }
        return false;
    }

    public static void a(Long l) {
        a.put("hls_play_key_ptr", l);
    }

    public static int d() {
        Object obj = a.get("hls_play_m3u8_key_index");
        if (obj == null) {
            return -1;
        }
        return ((Integer) obj).intValue();
    }

    public static void a(boolean z) {
        a.put("hls_play_is_error", Boolean.valueOf(z));
    }

    public static void a() {
        if (e().longValue() != 0) {
            BCrypto.releaseKey(e().longValue());
        }
        a.clear();
    }
}

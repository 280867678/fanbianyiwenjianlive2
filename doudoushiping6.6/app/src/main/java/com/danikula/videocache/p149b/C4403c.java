package com.danikula.videocache.p149b;

import android.text.TextUtils;
import android.util.Log;
import com.danikula.videocache.p150c.C4428d;
import com.zzbwuhan.beard.BCrypto;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.danikula.videocache.b.c */
/* loaded from: classes2.dex */
public class C4403c {

    /* renamed from: a */
    public static Map<String, Object> f12873a = new HashMap();

    /* renamed from: b */
    public static final String f12874b = "hls_play_m3u8_load";

    /* renamed from: c */
    public static final String f12875c = "hls_play_ts_count";

    /* renamed from: d */
    public static final String f12876d = "hls_play_m3u8_key";

    /* renamed from: e */
    public static final String f12877e = "hls_play_m3u8_key_index";

    /* renamed from: f */
    public static final String f12878f = "hls_play_key_ptr";

    /* renamed from: g */
    public static final String f12879g = "hls_play_current_num";

    /* renamed from: h */
    public static final String f12880h = "hls_play_is_error";

    /* renamed from: a */
    public static void m55932a(Map<String, Object> map) {
        if (map != null) {
            Object obj = map.get(f12874b);
            if (obj == null) {
                map.put(f12874b, new Integer(1));
            } else {
                map.put(f12874b, Integer.valueOf(((Integer) obj).intValue() + 1));
            }
        }
    }

    /* renamed from: b */
    public static boolean m55925b(Map<String, Object> map) {
        Object obj;
        return (map == null || (obj = map.get(f12874b)) == null || ((Integer) obj).intValue() <= 1) ? false : true;
    }

    /* renamed from: a */
    public static void m55931a(Map<String, Object> map, int i) {
        if (map != null) {
            map.put(f12875c, new Integer(i));
        }
    }

    /* renamed from: c */
    public static int m55921c(Map<String, Object> map) {
        Object obj = map.get(f12875c);
        if (obj == null) {
            return 0;
        }
        return ((Integer) obj).intValue();
    }

    /* renamed from: a */
    public static String m55935a(String str) {
        return TextUtils.isEmpty(str) ? "" : C4428d.m55826b(str);
    }

    /* renamed from: d */
    private static C4402b m55917d(Map<String, Object> map, String str) {
        Object obj;
        String a = m55935a(str);
        if (!TextUtils.isEmpty(a) && (obj = map.get(a)) != null) {
            return (C4402b) obj;
        }
        return null;
    }

    /* renamed from: e */
    private static int m55916e(Map<String, Object> map, String str) {
        C4402b d = m55917d(map, str);
        if (d == null) {
            return 0;
        }
        return d.f12870a;
    }

    /* renamed from: d */
    public static int m55918d(Map<String, Object> map) {
        Object obj = map.get(f12879g);
        if (obj == null) {
            return 0;
        }
        return ((Integer) obj).intValue();
    }

    /* renamed from: b */
    private static void m55924b(Map<String, Object> map, int i) {
        if (map != null) {
            map.put(f12879g, Integer.valueOf(i));
        }
    }

    /* renamed from: a */
    public static void m55930a(Map<String, Object> map, String str) {
        m55924b(map, m55916e(map, str));
    }

    /* renamed from: b */
    public static boolean m55923b(Map<String, Object> map, String str) {
        C4402b d = m55917d(map, str);
        if (d == null) {
            return false;
        }
        int i = d.f12870a;
        int d2 = m55918d(map);
        return d2 != 0 && d2 + 1 == i;
    }

    /* renamed from: c */
    public static C4402b m55920c(Map<String, Object> map, String str) {
        Object obj;
        if (map == null || TextUtils.isEmpty(str) || (obj = map.get(str)) == null) {
            return null;
        }
        return (C4402b) obj;
    }

    /* renamed from: a */
    public static void m55934a(String str, int i) {
        f12873a.put(f12876d, str);
        f12873a.put(f12877e, Integer.valueOf(i));
    }

    /* renamed from: a */
    public static void m55933a(String str, String str2) {
        Log.i("test", "jjj  putHlsKey path:" + str + "   keyIdx:" + str2);
        Map<String, Object> map = f12873a;
        StringBuilder sb = new StringBuilder();
        sb.append(f12876d);
        sb.append(str);
        map.put(sb.toString(), str2);
    }

    /* renamed from: b */
    public static void m55926b(String str, int i) {
        Log.i("test", "jjj  putHlsKeyIdx path:" + str + "   keyIdx:" + i);
        Map<String, Object> map = f12873a;
        StringBuilder sb = new StringBuilder();
        sb.append(f12877e);
        sb.append(str);
        map.put(sb.toString(), Integer.valueOf(i));
    }

    /* renamed from: b */
    public static String m55927b(String str) {
        Map<String, Object> map = f12873a;
        Object obj = map.get(f12876d + str);
        return obj == null ? "" : obj.toString();
    }

    /* renamed from: c */
    public static int m55922c(String str) {
        Map<String, Object> map = f12873a;
        Object obj = map.get(f12877e + str);
        if (obj == null) {
            return -1;
        }
        return ((Integer) obj).intValue();
    }

    /* renamed from: a */
    public static void m55936a(Long l) {
        f12873a.put(f12878f, l);
    }

    /* renamed from: d */
    public static Long m55919d(String str) {
        return 0L;
    }

    /* renamed from: a */
    public static void m55929a(boolean z) {
        f12873a.put(f12880h, Boolean.valueOf(z));
    }

    /* renamed from: a */
    public static boolean m55937a() {
        Object obj = f12873a.get(f12880h);
        if (obj != null) {
            return ((Boolean) obj).booleanValue();
        }
        return false;
    }

    /* renamed from: b */
    public static void m55928b() {
        Map<String, Object> map = f12873a;
        if (map != null) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key.startsWith(f12878f)) {
                    BCrypto.releaseKey(m55919d(key).longValue());
                }
            }
            f12873a.clear();
        }
    }
}

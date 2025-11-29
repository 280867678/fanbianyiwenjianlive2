package com.google.android.gms.internal.measurement;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public class zzck {

    /* renamed from: f */
    public static HashMap<String, String> f20348f;

    /* renamed from: k */
    public static Object f20353k;

    /* renamed from: l */
    public static boolean f20354l;

    /* renamed from: a */
    public static final Uri f20343a = Uri.parse("content://com.google.android.gsf.gservices");

    /* renamed from: b */
    public static final Uri f20344b = Uri.parse("content://com.google.android.gsf.gservices/prefix");

    /* renamed from: c */
    public static final Pattern f20345c = Pattern.compile("^(1|true|t|on|yes|y)$", 2);

    /* renamed from: d */
    public static final Pattern f20346d = Pattern.compile("^(0|false|f|off|no|n)$", 2);

    /* renamed from: e */
    public static final AtomicBoolean f20347e = new AtomicBoolean();

    /* renamed from: g */
    public static final HashMap<String, Boolean> f20349g = new HashMap<>();

    /* renamed from: h */
    public static final HashMap<String, Integer> f20350h = new HashMap<>();

    /* renamed from: i */
    public static final HashMap<String, Long> f20351i = new HashMap<>();

    /* renamed from: j */
    public static final HashMap<String, Float> f20352j = new HashMap<>();

    /* renamed from: m */
    public static String[] f20355m = new String[0];

    /* renamed from: a */
    public static String m23958a(ContentResolver contentResolver, String str, String str2) {
        synchronized (zzck.class) {
            if (f20348f == null) {
                f20347e.set(false);
                f20348f = new HashMap<>();
                f20353k = new Object();
                f20354l = false;
                contentResolver.registerContentObserver(f20343a, true, new zzcn(null));
            } else if (f20347e.getAndSet(false)) {
                f20348f.clear();
                f20349g.clear();
                f20350h.clear();
                f20351i.clear();
                f20352j.clear();
                f20353k = new Object();
                f20354l = false;
            }
            Object obj = f20353k;
            if (f20348f.containsKey(str)) {
                String str3 = f20348f.get(str);
                if (str3 == null) {
                    str3 = null;
                }
                return str3;
            }
            for (String str4 : f20355m) {
                if (str.startsWith(str4)) {
                    if (!f20354l || f20348f.isEmpty()) {
                        f20348f.putAll(m23957a(contentResolver, f20355m));
                        f20354l = true;
                        if (f20348f.containsKey(str)) {
                            String str5 = f20348f.get(str);
                            if (str5 == null) {
                                str5 = null;
                            }
                            return str5;
                        }
                    }
                    return null;
                }
            }
            Cursor query = contentResolver.query(f20343a, null, null, new String[]{str}, null);
            if (query == null) {
                return null;
            }
            try {
                if (!query.moveToFirst()) {
                    m23956a(obj, str, (String) null);
                    if (query != null) {
                        query.close();
                    }
                    return null;
                }
                String string = query.getString(1);
                if (string != null && string.equals(null)) {
                    string = null;
                }
                m23956a(obj, str, string);
                if (string == null) {
                    string = null;
                }
                if (query != null) {
                    query.close();
                }
                return string;
            } finally {
                if (query != null) {
                    query.close();
                }
            }
        }
    }

    /* renamed from: a */
    public static void m23956a(Object obj, String str, String str2) {
        synchronized (zzck.class) {
            if (obj == f20353k) {
                f20348f.put(str, str2);
            }
        }
    }

    /* renamed from: a */
    public static Map<String, String> m23957a(ContentResolver contentResolver, String... strArr) {
        Cursor query = contentResolver.query(f20344b, null, null, strArr, null);
        TreeMap treeMap = new TreeMap();
        if (query == null) {
            return treeMap;
        }
        while (query.moveToNext()) {
            try {
                treeMap.put(query.getString(0), query.getString(1));
            } finally {
                query.close();
            }
        }
        return treeMap;
    }
}

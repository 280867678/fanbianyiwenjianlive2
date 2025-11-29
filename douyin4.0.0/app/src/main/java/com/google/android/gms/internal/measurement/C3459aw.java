package com.google.android.gms.internal.measurement;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.aw */
/* loaded from: classes.dex */
public class C3459aw {

    /* renamed from: f */
    private static HashMap<String, String> f21980f;

    /* renamed from: k */
    private static Object f21985k;

    /* renamed from: l */
    private static boolean f21986l;

    /* renamed from: a */
    public static final Uri f21975a = Uri.parse("content://com.google.android.gsf.gservices");

    /* renamed from: d */
    private static final Uri f21978d = Uri.parse("content://com.google.android.gsf.gservices/prefix");

    /* renamed from: b */
    public static final Pattern f21976b = Pattern.compile("^(1|true|t|on|yes|y)$", 2);

    /* renamed from: c */
    public static final Pattern f21977c = Pattern.compile("^(0|false|f|off|no|n)$", 2);

    /* renamed from: e */
    private static final AtomicBoolean f21979e = new AtomicBoolean();

    /* renamed from: g */
    private static final HashMap<String, Boolean> f21981g = new HashMap<>();

    /* renamed from: h */
    private static final HashMap<String, Integer> f21982h = new HashMap<>();

    /* renamed from: i */
    private static final HashMap<String, Long> f21983i = new HashMap<>();

    /* renamed from: j */
    private static final HashMap<String, Float> f21984j = new HashMap<>();

    /* renamed from: m */
    private static String[] f21987m = new String[0];

    /* renamed from: a */
    private static void m20766a(ContentResolver contentResolver) {
        if (f21980f == null) {
            f21979e.set(false);
            f21980f = new HashMap<>();
            f21985k = new Object();
            f21986l = false;
            contentResolver.registerContentObserver(f21975a, true, new C3458av(null));
        } else if (f21979e.getAndSet(false)) {
            f21980f.clear();
            f21981g.clear();
            f21982h.clear();
            f21983i.clear();
            f21984j.clear();
            f21985k = new Object();
            f21986l = false;
        }
    }

    /* renamed from: a */
    public static String m20765a(ContentResolver contentResolver, String str, String str2) {
        synchronized (C3459aw.class) {
            m20766a(contentResolver);
            Object obj = f21985k;
            if (f21980f.containsKey(str)) {
                String str3 = f21980f.get(str);
                if (str3 == null) {
                    str3 = null;
                }
                return str3;
            }
            for (String str4 : f21987m) {
                if (str.startsWith(str4)) {
                    if (!f21986l || f21980f.isEmpty()) {
                        f21980f.putAll(m20764a(contentResolver, f21987m));
                        f21986l = true;
                        if (f21980f.containsKey(str)) {
                            String str5 = f21980f.get(str);
                            if (str5 == null) {
                                str5 = null;
                            }
                            return str5;
                        }
                    }
                    return null;
                }
            }
            Cursor query = contentResolver.query(f21975a, null, null, new String[]{str}, null);
            if (query == null) {
                return null;
            }
            try {
                if (!query.moveToFirst()) {
                    m20763a(obj, str, (String) null);
                    if (query != null) {
                        query.close();
                    }
                    return null;
                }
                String string = query.getString(1);
                if (string != null && string.equals(null)) {
                    string = null;
                }
                m20763a(obj, str, string);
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
    private static void m20763a(Object obj, String str, String str2) {
        synchronized (C3459aw.class) {
            if (obj == f21985k) {
                f21980f.put(str, str2);
            }
        }
    }

    /* renamed from: a */
    private static Map<String, String> m20764a(ContentResolver contentResolver, String... strArr) {
        Cursor query = contentResolver.query(f21978d, null, null, strArr, null);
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

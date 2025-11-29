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
public class C3096aw {

    /* renamed from: f */
    private static HashMap<String, String> f19954f;

    /* renamed from: k */
    private static Object f19959k;

    /* renamed from: l */
    private static boolean f19960l;

    /* renamed from: a */
    public static final Uri f19949a = Uri.parse("content://com.google.android.gsf.gservices");

    /* renamed from: d */
    private static final Uri f19952d = Uri.parse("content://com.google.android.gsf.gservices/prefix");

    /* renamed from: b */
    public static final Pattern f19950b = Pattern.compile("^(1|true|t|on|yes|y)$", 2);

    /* renamed from: c */
    public static final Pattern f19951c = Pattern.compile("^(0|false|f|off|no|n)$", 2);

    /* renamed from: e */
    private static final AtomicBoolean f19953e = new AtomicBoolean();

    /* renamed from: g */
    private static final HashMap<String, Boolean> f19955g = new HashMap<>();

    /* renamed from: h */
    private static final HashMap<String, Integer> f19956h = new HashMap<>();

    /* renamed from: i */
    private static final HashMap<String, Long> f19957i = new HashMap<>();

    /* renamed from: j */
    private static final HashMap<String, Float> f19958j = new HashMap<>();

    /* renamed from: m */
    private static String[] f19961m = new String[0];

    /* renamed from: a */
    private static void m18181a(ContentResolver contentResolver) {
        if (f19954f == null) {
            f19953e.set(false);
            f19954f = new HashMap<>();
            f19959k = new Object();
            f19960l = false;
            contentResolver.registerContentObserver(f19949a, true, new C3095av(null));
        } else if (f19953e.getAndSet(false)) {
            f19954f.clear();
            f19955g.clear();
            f19956h.clear();
            f19957i.clear();
            f19958j.clear();
            f19959k = new Object();
            f19960l = false;
        }
    }

    /* renamed from: a */
    public static String m18180a(ContentResolver contentResolver, String str, String str2) {
        synchronized (C3096aw.class) {
            m18181a(contentResolver);
            Object obj = f19959k;
            if (f19954f.containsKey(str)) {
                String str3 = f19954f.get(str);
                if (str3 == null) {
                    str3 = null;
                }
                return str3;
            }
            for (String str4 : f19961m) {
                if (str.startsWith(str4)) {
                    if (!f19960l || f19954f.isEmpty()) {
                        f19954f.putAll(m18179a(contentResolver, f19961m));
                        f19960l = true;
                        if (f19954f.containsKey(str)) {
                            String str5 = f19954f.get(str);
                            if (str5 == null) {
                                str5 = null;
                            }
                            return str5;
                        }
                    }
                    return null;
                }
            }
            Cursor query = contentResolver.query(f19949a, null, null, new String[]{str}, null);
            if (query == null) {
                return null;
            }
            try {
                if (!query.moveToFirst()) {
                    m18178a(obj, str, (String) null);
                    if (query != null) {
                        query.close();
                    }
                    return null;
                }
                String string = query.getString(1);
                if (string != null && string.equals(null)) {
                    string = null;
                }
                m18178a(obj, str, string);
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
    private static void m18178a(Object obj, String str, String str2) {
        synchronized (C3096aw.class) {
            if (obj == f19959k) {
                f19954f.put(str, str2);
            }
        }
    }

    /* renamed from: a */
    private static Map<String, String> m18179a(ContentResolver contentResolver, String... strArr) {
        Cursor query = contentResolver.query(f19952d, null, null, strArr, null);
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

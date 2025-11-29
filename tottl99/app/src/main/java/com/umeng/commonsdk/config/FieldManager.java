package com.umeng.commonsdk.config;

import android.content.Context;
import android.util.Pair;
import com.umeng.commonsdk.config.C6632d;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class FieldManager {

    /* renamed from: a */
    private static final String f24826a = "cfgfd";

    /* renamed from: b */
    private static C6628b f24827b = C6628b.m28891b();

    /* renamed from: c */
    private static boolean f24828c = false;

    /* renamed from: d */
    private static Object f24829d = new Object();

    /* renamed from: com.umeng.commonsdk.config.FieldManager$a */
    /* loaded from: classes.dex */
    public static class C6626a {

        /* renamed from: a */
        private static final FieldManager f24830a = new FieldManager();

        private C6626a() {
        }
    }

    private FieldManager() {
    }

    /* renamed from: a */
    private static Pair<Long, String> m28878a(String str) {
        Pair<Long, String> pair = new Pair<>(-1L, null);
        if (str != null && str.length() >= 2) {
            String[] split = str.split("@");
            if (split.length < 2) {
                return pair;
            }
            try {
                long parseLong = Long.parseLong(split[0]);
                return new Pair<>(Long.valueOf(parseLong), split[1]);
            } catch (Throwable unused) {
            }
        }
        return pair;
    }

    /* renamed from: a */
    public static FieldManager m28879a() {
        return C6626a.f24830a;
    }

    public static boolean allow(String str) {
        synchronized (f24829d) {
            if (!f24828c) {
                return false;
            }
            return C6628b.m28890a(str);
        }
    }

    /* renamed from: b */
    public static boolean m28880b() {
        boolean z;
        synchronized (f24829d) {
            z = f24828c;
        }
        return z;
    }

    /* renamed from: a */
    public void mo23937a(Context context) {
        String str;
        String str2 = "1001@3749699455,2130669566,262139,1983";
        String[] strArr = {C6632d.EnumC6633a.class.getName(), C6632d.EnumC6634b.class.getName(), C6632d.EnumC6635c.class.getName(), C6632d.EnumC6636d.class.getName()};
        String imprintProperty = UMEnvelopeBuild.imprintProperty(context, "cfgfd", str2);
        synchronized (f24829d) {
            Pair<Long, String> m28878a = m28878a(imprintProperty);
            if (((Long) m28878a.first).longValue() > 1000 && (str = (String) m28878a.second) != null && str.length() > 0) {
                str2 = str;
            }
            String[] split = str2.split(",");
            int length = split.length;
            if (length > 0) {
                ArrayList arrayList = new ArrayList();
                C6639g c6639g = new C6639g();
                for (int i = 0; i < length; i++) {
                    arrayList.add(c6639g);
                    ((AbstractC6637e) arrayList.get(i)).mo23941a(split[i], f24827b, C6632d.m28897b(strArr[i]));
                }
            }
            f24828c = true;
        }
    }

    /* renamed from: a */
    public void mo23938a(Context context, String str) {
        String str2;
        String str3 = "1001@3749699455,2130669566,262139,1983";
        String[] strArr = {C6632d.EnumC6633a.class.getName(), C6632d.EnumC6634b.class.getName(), C6632d.EnumC6635c.class.getName(), C6632d.EnumC6636d.class.getName()};
        synchronized (f24829d) {
            f24827b.mo23939a();
            if (str != null) {
                Pair<Long, String> m28878a = m28878a(str);
                if (((Long) m28878a.first).longValue() > 1000 && (str2 = (String) m28878a.second) != null && str2.length() > 0) {
                    str3 = str2;
                }
            }
            String[] split = str3.split(",");
            int length = split.length;
            if (length > 0) {
                ArrayList arrayList = new ArrayList();
                C6639g c6639g = new C6639g();
                for (int i = 0; i < length; i++) {
                    arrayList.add(c6639g);
                    ((AbstractC6637e) arrayList.get(i)).mo23941a(split[i], f24827b, C6632d.m28897b(strArr[i]));
                }
            }
            f24828c = true;
        }
    }
}

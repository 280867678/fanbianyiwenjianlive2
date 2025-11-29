package com.umeng.commonsdk.config;

import android.content.Context;
import android.util.Pair;
import com.umeng.commonsdk.config.C6659d;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class FieldManager {

    /* renamed from: a */
    private static final String f27674a = "cfgfd";

    /* renamed from: b */
    private static C6655b f27675b = C6655b.m3372b();

    /* renamed from: c */
    private static boolean f27676c = false;

    /* renamed from: d */
    private static Object f27677d = new Object();

    /* renamed from: com.umeng.commonsdk.config.FieldManager$a */
    /* loaded from: classes.dex */
    public static class C6653a {

        /* renamed from: a */
        private static final FieldManager f27678a = new FieldManager();

        private C6653a() {
        }
    }

    private FieldManager() {
    }

    /* renamed from: a */
    private static Pair<Long, String> m3383a(String str) {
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
    public static FieldManager m3386a() {
        return C6653a.f27678a;
    }

    public static boolean allow(String str) {
        synchronized (f27677d) {
            if (!f27676c) {
                return false;
            }
            return C6655b.m3373a(str);
        }
    }

    /* renamed from: b */
    public static boolean m3382b() {
        boolean z;
        synchronized (f27677d) {
            z = f27676c;
        }
        return z;
    }

    /* renamed from: a */
    public void m3385a(Context context) {
        String str;
        String str2 = "1001@3749699455,2130669566,262139,1983";
        String[] strArr = {C6659d.EnumC6660a.class.getName(), C6659d.EnumC6661b.class.getName(), C6659d.EnumC6662c.class.getName(), C6659d.EnumC6663d.class.getName()};
        String imprintProperty = UMEnvelopeBuild.imprintProperty(context, "cfgfd", str2);
        synchronized (f27677d) {
            Pair<Long, String> m3383a = m3383a(imprintProperty);
            if (((Long) m3383a.first).longValue() > 1000 && (str = (String) m3383a.second) != null && str.length() > 0) {
                str2 = str;
            }
            String[] split = str2.split(",");
            int length = split.length;
            if (length > 0) {
                ArrayList arrayList = new ArrayList();
                C6666g c6666g = new C6666g();
                for (int i = 0; i < length; i++) {
                    arrayList.add(c6666g);
                    ((AbstractC6664e) arrayList.get(i)).mo3367a(split[i], f27675b, C6659d.m3369b(strArr[i]));
                }
            }
            f27676c = true;
        }
    }

    /* renamed from: a */
    public void m3384a(Context context, String str) {
        String str2;
        String str3 = "1001@3749699455,2130669566,262139,1983";
        String[] strArr = {C6659d.EnumC6660a.class.getName(), C6659d.EnumC6661b.class.getName(), C6659d.EnumC6662c.class.getName(), C6659d.EnumC6663d.class.getName()};
        synchronized (f27677d) {
            f27675b.m3374a();
            if (str != null) {
                Pair<Long, String> m3383a = m3383a(str);
                if (((Long) m3383a.first).longValue() > 1000 && (str2 = (String) m3383a.second) != null && str2.length() > 0) {
                    str3 = str2;
                }
            }
            String[] split = str3.split(",");
            int length = split.length;
            if (length > 0) {
                ArrayList arrayList = new ArrayList();
                C6666g c6666g = new C6666g();
                for (int i = 0; i < length; i++) {
                    arrayList.add(c6666g);
                    ((AbstractC6664e) arrayList.get(i)).mo3367a(split[i], f27675b, C6659d.m3369b(strArr[i]));
                }
            }
            f27676c = true;
        }
    }
}

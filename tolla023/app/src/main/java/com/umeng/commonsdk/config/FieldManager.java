package com.umeng.commonsdk.config;

import android.content.Context;
import android.util.Pair;
import com.umeng.commonsdk.config.C7001d;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public class FieldManager {

    /* renamed from: a */
    private static final String f28432a = "cfgfd";

    /* renamed from: b */
    private static C6997b f28433b = C6997b.m3501b();

    /* renamed from: c */
    private static boolean f28434c = false;

    /* renamed from: d */
    private static Object f28435d = new Object();

    /* renamed from: com.umeng.commonsdk.config.FieldManager$a */
    /* loaded from: classes2.dex */
    public static class C6995a {

        /* renamed from: a */
        private static final FieldManager f28436a = new FieldManager();

        private C6995a() {
        }
    }

    private FieldManager() {
    }

    /* renamed from: a */
    private static Pair<Long, String> m3512a(String str) {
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
    public static FieldManager m3515a() {
        return C6995a.f28436a;
    }

    public static boolean allow(String str) {
        synchronized (f28435d) {
            if (!f28434c) {
                return false;
            }
            return C6997b.m3502a(str);
        }
    }

    /* renamed from: b */
    public static boolean m3511b() {
        boolean z;
        synchronized (f28435d) {
            z = f28434c;
        }
        return z;
    }

    /* renamed from: a */
    public void m3514a(Context context) {
        String str;
        String str2 = "1001@3749699455,2130669566,262139,1983";
        String[] strArr = {C7001d.EnumC7002a.class.getName(), C7001d.EnumC7003b.class.getName(), C7001d.EnumC7004c.class.getName(), C7001d.EnumC7005d.class.getName()};
        String imprintProperty = UMEnvelopeBuild.imprintProperty(context, "cfgfd", str2);
        synchronized (f28435d) {
            Pair<Long, String> m3512a = m3512a(imprintProperty);
            if (((Long) m3512a.first).longValue() > 1000 && (str = (String) m3512a.second) != null && str.length() > 0) {
                str2 = str;
            }
            String[] split = str2.split(",");
            int length = split.length;
            if (length > 0) {
                ArrayList arrayList = new ArrayList();
                C7008g c7008g = new C7008g();
                for (int i = 0; i < length; i++) {
                    arrayList.add(c7008g);
                    ((AbstractC7006e) arrayList.get(i)).mo3496a(split[i], f28433b, C7001d.m3498b(strArr[i]));
                }
            }
            f28434c = true;
        }
    }

    /* renamed from: a */
    public void m3513a(Context context, String str) {
        String str2;
        String str3 = "1001@3749699455,2130669566,262139,1983";
        String[] strArr = {C7001d.EnumC7002a.class.getName(), C7001d.EnumC7003b.class.getName(), C7001d.EnumC7004c.class.getName(), C7001d.EnumC7005d.class.getName()};
        synchronized (f28435d) {
            f28433b.m3503a();
            if (str != null) {
                Pair<Long, String> m3512a = m3512a(str);
                if (((Long) m3512a.first).longValue() > 1000 && (str2 = (String) m3512a.second) != null && str2.length() > 0) {
                    str3 = str2;
                }
            }
            String[] split = str3.split(",");
            int length = split.length;
            if (length > 0) {
                ArrayList arrayList = new ArrayList();
                C7008g c7008g = new C7008g();
                for (int i = 0; i < length; i++) {
                    arrayList.add(c7008g);
                    ((AbstractC7006e) arrayList.get(i)).mo3496a(split[i], f28433b, C7001d.m3498b(strArr[i]));
                }
            }
            f28434c = true;
        }
    }
}

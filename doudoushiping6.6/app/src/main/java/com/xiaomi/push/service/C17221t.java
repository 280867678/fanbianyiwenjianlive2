package com.xiaomi.push.service;

import android.util.Pair;
import com.xiaomi.push.C17016h;
import com.xiaomi.push.C17031ho;
import com.xiaomi.push.C17033hq;
import com.xiaomi.push.C17046ic;
import com.xiaomi.push.C17047id;
import com.xiaomi.push.EnumC17028hl;
import com.xiaomi.push.EnumC17029hm;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.xiaomi.push.service.t */
/* loaded from: classes3.dex */
public class C17221t {
    /* renamed from: a */
    public static int m19089a(C17219s sVar, EnumC17028hl hlVar) {
        String a = m19090a(hlVar);
        int i = 0;
        if (C17222u.f54813a[hlVar.ordinal()] == 1) {
            i = 1;
        }
        return sVar.f54809a.getInt(a, i);
    }

    /* renamed from: a */
    private static String m19090a(EnumC17028hl hlVar) {
        return "oc_version_" + hlVar.m20261a();
    }

    /* renamed from: a */
    private static List<Pair<Integer, Object>> m19085a(List<C17033hq> list, boolean z) {
        if (C17016h.m20313a(list)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (C17033hq hqVar : list) {
            int a = hqVar.m20238a();
            EnumC17029hm a2 = EnumC17029hm.m20259a(hqVar.m20230b());
            if (a2 != null) {
                if (!z || !hqVar.f53855a) {
                    int i = C17222u.f54814b[a2.ordinal()];
                    arrayList.add(i != 1 ? i != 2 ? i != 3 ? i != 4 ? null : new Pair(Integer.valueOf(a), Boolean.valueOf(hqVar.m20218g())) : new Pair(Integer.valueOf(a), hqVar.m20236a()) : new Pair(Integer.valueOf(a), Long.valueOf(hqVar.m20237a())) : new Pair(Integer.valueOf(a), Integer.valueOf(hqVar.m20227c())));
                } else {
                    arrayList.add(new Pair(Integer.valueOf(a), null));
                }
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static void m19088a(C17219s sVar, EnumC17028hl hlVar, int i) {
        sVar.f54809a.edit().putInt(m19090a(hlVar), i).commit();
    }

    /* renamed from: a */
    public static void m19087a(C17219s sVar, C17046ic icVar) {
        sVar.m19092b(m19085a(icVar.m19989a(), true));
        sVar.m19094b();
    }

    /* renamed from: a */
    public static void m19086a(C17219s sVar, C17047id idVar) {
        for (C17031ho hoVar : idVar.m19984a()) {
            if (hoVar.m20247a() > m19089a(sVar, hoVar.m20246a())) {
                m19088a(sVar, hoVar.m20246a(), hoVar.m20247a());
                sVar.m19095a(m19085a(hoVar.f53790a, false));
            }
        }
        sVar.m19094b();
    }
}

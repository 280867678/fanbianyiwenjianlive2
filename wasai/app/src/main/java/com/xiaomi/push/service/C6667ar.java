package com.xiaomi.push.service;

import android.util.Pair;
import com.xiaomi.push.C6297ad;
import com.xiaomi.push.C6553ho;
import com.xiaomi.push.C6555hq;
import com.xiaomi.push.C6568ic;
import com.xiaomi.push.C6569id;
import com.xiaomi.push.EnumC6550hl;
import com.xiaomi.push.EnumC6551hm;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.xiaomi.push.service.ar */
/* loaded from: classes2.dex */
public class C6667ar {
    /* renamed from: a */
    public static int m668a(C6665aq aqVar, EnumC6550hl hlVar) {
        String a = m669a(hlVar);
        int i = 0;
        switch (hlVar) {
            case MISC_CONFIG:
                i = 1;
                break;
        }
        return aqVar.f25879a.getInt(a, i);
    }

    /* renamed from: a */
    private static String m669a(EnumC6550hl hlVar) {
        return "oc_version_" + hlVar.m1595a();
    }

    /* renamed from: a */
    private static List<Pair<Integer, Object>> m664a(List<C6555hq> list, boolean z) {
        Pair pair;
        if (C6297ad.m2694a(list)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (C6555hq hqVar : list) {
            int a = hqVar.m1572a();
            EnumC6551hm a2 = EnumC6551hm.m1593a(hqVar.m1564b());
            if (a2 != null) {
                if (!z || !hqVar.f25148a) {
                    switch (a2) {
                        case INT:
                            pair = new Pair(Integer.valueOf(a), Integer.valueOf(hqVar.m1561c()));
                            break;
                        case LONG:
                            pair = new Pair(Integer.valueOf(a), Long.valueOf(hqVar.m1571a()));
                            break;
                        case STRING:
                            pair = new Pair(Integer.valueOf(a), hqVar.m1570a());
                            break;
                        case BOOLEAN:
                            pair = new Pair(Integer.valueOf(a), Boolean.valueOf(hqVar.m1552g()));
                            break;
                        default:
                            pair = null;
                            break;
                    }
                    arrayList.add(pair);
                } else {
                    arrayList.add(new Pair(Integer.valueOf(a), null));
                }
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static void m667a(C6665aq aqVar, EnumC6550hl hlVar, int i) {
        aqVar.f25879a.edit().putInt(m669a(hlVar), i).commit();
    }

    /* renamed from: a */
    public static void m666a(C6665aq aqVar, C6568ic icVar) {
        aqVar.m670b(m664a(icVar.m1285a(), true));
        aqVar.m672b();
    }

    /* renamed from: a */
    public static void m665a(C6665aq aqVar, C6569id idVar) {
        for (C6553ho hoVar : idVar.m1280a()) {
            if (hoVar.m1581a() > m668a(aqVar, hoVar.m1580a())) {
                m667a(aqVar, hoVar.m1580a(), hoVar.m1581a());
                aqVar.m673a(m664a(hoVar.f25083a, false));
            }
        }
        aqVar.m672b();
    }
}

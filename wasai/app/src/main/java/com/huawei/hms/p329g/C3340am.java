package com.huawei.hms.p329g;

import android.util.Pair;
import java.util.List;
import java.util.Map;

/* renamed from: com.huawei.hms.g.am */
/* loaded from: classes.dex */
public class C3340am extends C3381d {
    /* renamed from: a */
    public static C3377br m8674a(List<C3376bq> list, String str, String str2, String str3, String str4) {
        C3385g.m8415b("hmsSdk", "generate UploadData");
        C3377br a = C3381d.m8442a();
        if (a == null) {
            return null;
        }
        a.m8458a(m8672b(C3383f.m8430a().m8426d(), str, str2, str3));
        a.m8459a(m8671c(str, str2));
        a.m8457a(m8673b(str2, str, str4));
        a.m8456a(AbstractC3353ax.m8620f(str, str2));
        a.m8455a(list);
        return a;
    }

    /* renamed from: b */
    protected static C3343ao m8672b(String str, String str2, String str3, String str4) {
        C3343ao a = C3381d.m8439a(str, str2, str3, str4);
        String a2 = C3335ai.m8702a().m8699a(AbstractC3353ax.m8615k(str2, str3));
        long currentTimeMillis = System.currentTimeMillis();
        String a3 = C3355az.m8605a().m8603a(AbstractC3328ab.m8729e() + a2 + currentTimeMillis);
        a.m8479c(String.valueOf(currentTimeMillis));
        a.m8663a(a3);
        return a;
    }

    /* renamed from: b */
    protected static C3344ap m8673b(String str, String str2, String str3) {
        C3344ap a = C3381d.m8440a(str, str2, str3);
        Pair<String, String> b = C3335ai.m8702a().m8698b(str2, str);
        a.m8662a((String) b.first);
        a.m8661b((String) b.second);
        a.m8660c(C3338ak.m8578c());
        a.m8470h(C3335ai.m8702a().m8694f(str2, str));
        return a;
    }

    /* renamed from: c */
    protected static C3342an m8671c(String str, String str2) {
        C3342an a = C3381d.m8441a(str, str2);
        C3333ag a2 = C3335ai.m8702a().m8700a(str, str2);
        a.m8665e(C3335ai.m8702a().m8699a(AbstractC3353ax.m8615k(str, str2)));
        a.m8667c(AbstractC3353ax.m8626a(str, str2));
        a.m8664f(C3335ai.m8702a().m8697c(str, str2));
        switch (a2.m8704a()) {
            case SN:
                a.m8668b(a2.m8703b());
                break;
            case IMEI:
                a.m8669a(a2.m8703b());
                break;
            case UDID:
                a.m8666d(a2.m8703b());
                break;
        }
        return a;
    }

    /* renamed from: c */
    public static Map<String, String> m8670c(String str, String str2, String str3) {
        Map<String, String> b = m8438b(str, str3);
        Map<String, String> l = AbstractC3353ax.m8614l(str, str2);
        if (l == null) {
            return b;
        }
        b.putAll(l);
        return b;
    }
}

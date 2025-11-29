package com.alipay.p084a.p085a;

import com.alipay.p084a.p086b.C1325a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import org.json.alipay.C6545a;
import org.json.alipay.C6546b;

/* renamed from: com.alipay.a.a.f */
/* loaded from: classes.dex */
public final class C1318f {

    /* renamed from: a */
    private static List<AbstractC1322j> f9366a;

    static {
        ArrayList arrayList = new ArrayList();
        f9366a = arrayList;
        arrayList.add(new C1324l());
        f9366a.add(new C1316d());
        f9366a.add(new C1315c());
        f9366a.add(new C1320h());
        f9366a.add(new C1314b());
        f9366a.add(new C1313a());
        f9366a.add(new C1319g());
    }

    /* renamed from: a */
    public static String m29306a(Object obj) {
        if (obj == null) {
            return null;
        }
        Object b = m29305b(obj);
        if (C1325a.m29300a(b.getClass())) {
            return C6546b.m595c(b.toString());
        }
        if (Collection.class.isAssignableFrom(b.getClass())) {
            return new C6545a((Collection) ((List) b)).toString();
        }
        if (Map.class.isAssignableFrom(b.getClass())) {
            return new C6546b((Map) b).toString();
        }
        throw new IllegalArgumentException("Unsupported Class : " + b.getClass());
    }

    /* renamed from: b */
    public static Object m29305b(Object obj) {
        Object a;
        if (obj == null) {
            return null;
        }
        for (AbstractC1322j jVar : f9366a) {
            if (jVar.mo29303a(obj.getClass()) && (a = jVar.mo29302a(obj)) != null) {
                return a;
            }
        }
        throw new IllegalArgumentException("Unsupported Class : " + obj.getClass());
    }
}

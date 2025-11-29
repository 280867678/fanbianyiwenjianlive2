package com.alipay.p178a.p179a;

import com.alipay.p178a.p180b.C1765a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import org.json.alipay.C7055a;
import org.json.alipay.C7056b;

/* renamed from: com.alipay.a.a.f */
/* loaded from: classes.dex */
public final class C1758f {

    /* renamed from: a */
    private static List<AbstractC1762j> f7960a;

    static {
        ArrayList arrayList = new ArrayList();
        f7960a = arrayList;
        arrayList.add(new C1764l());
        f7960a.add(new C1756d());
        f7960a.add(new C1755c());
        f7960a.add(new C1760h());
        f7960a.add(new C1754b());
        f7960a.add(new C1753a());
        f7960a.add(new C1759g());
    }

    /* renamed from: a */
    public static String m16819a(Object obj) {
        if (obj == null) {
            return null;
        }
        Object b = m16818b(obj);
        if (C1765a.m16813a(b.getClass())) {
            return C7056b.m54c(b.toString());
        }
        if (Collection.class.isAssignableFrom(b.getClass())) {
            return new C7055a((Collection) ((List) b)).toString();
        }
        if (Map.class.isAssignableFrom(b.getClass())) {
            return new C7056b((Map) b).toString();
        }
        throw new IllegalArgumentException("Unsupported Class : " + b.getClass());
    }

    /* renamed from: b */
    public static Object m16818b(Object obj) {
        Object a;
        if (obj == null) {
            return null;
        }
        for (AbstractC1762j jVar : f7960a) {
            if (jVar.mo16816a(obj.getClass()) && (a = jVar.mo16815a(obj)) != null) {
                return a;
            }
        }
        throw new IllegalArgumentException("Unsupported Class : " + obj.getClass());
    }
}

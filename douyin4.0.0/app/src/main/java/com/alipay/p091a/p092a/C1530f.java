package com.alipay.p091a.p092a;

import com.alipay.p091a.p093b.C1537a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import org.json.alipay.C7613a;
import org.json.alipay.C7614b;

/* renamed from: com.alipay.a.a.f */
/* loaded from: classes.dex */
public final class C1530f {

    /* renamed from: a */
    private static List<AbstractC1534j> f10896a;

    static {
        ArrayList arrayList = new ArrayList();
        f10896a = arrayList;
        arrayList.add(new C1536l());
        f10896a.add(new C1528d());
        f10896a.add(new C1527c());
        f10896a.add(new C1532h());
        f10896a.add(new C1526b());
        f10896a.add(new C1525a());
        f10896a.add(new C1531g());
    }

    /* renamed from: a */
    public static String m33150a(Object obj) {
        if (obj == null) {
            return null;
        }
        Object b = m33149b(obj);
        if (C1537a.m33144a(b.getClass())) {
            return C7614b.m595c(b.toString());
        }
        if (Collection.class.isAssignableFrom(b.getClass())) {
            return new C7613a((Collection) ((List) b)).toString();
        }
        if (Map.class.isAssignableFrom(b.getClass())) {
            return new C7614b((Map) b).toString();
        }
        throw new IllegalArgumentException("Unsupported Class : " + b.getClass());
    }

    /* renamed from: b */
    public static Object m33149b(Object obj) {
        Object a;
        if (obj == null) {
            return null;
        }
        for (AbstractC1534j jVar : f10896a) {
            if (jVar.mo33147a(obj.getClass()) && (a = jVar.mo33146a(obj)) != null) {
                return a;
            }
        }
        throw new IllegalArgumentException("Unsupported Class : " + obj.getClass());
    }
}

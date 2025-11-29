package com.alipay.p036a.p037a;

import com.alipay.p036a.p038b.C0865a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import org.json.alipay.C5023a;
import org.json.alipay.C5024b;

/* renamed from: com.alipay.a.a.f */
public final class C0858f {

    /* renamed from: a */
    private static List<AbstractC0862j> f758a;

    static {
        ArrayList arrayList = new ArrayList();
        f758a = arrayList;
        arrayList.add(new C0864l());
        f758a.add(new C0856d());
        f758a.add(new C0855c());
        f758a.add(new C0860h());
        f758a.add(new C0854b());
        f758a.add(new C0853a());
        f758a.add(new C0859g());
    }

    /* renamed from: a */
    public static String m830a(Object obj) {
        if (obj == null) {
            return null;
        }
        Object b = m831b(obj);
        if (C0865a.m849a(b.getClass())) {
            return C5024b.m3333c(b.toString());
        }
        if (Collection.class.isAssignableFrom(b.getClass())) {
            return new C5023a((Collection) ((List) b)).toString();
        }
        if (Map.class.isAssignableFrom(b.getClass())) {
            return new C5024b((Map) b).toString();
        }
        throw new IllegalArgumentException("Unsupported Class : " + b.getClass());
    }

    /* renamed from: b */
    public static Object m831b(Object obj) {
        Object a;
        if (obj == null) {
            return null;
        }
        for (AbstractC0862j jVar : f758a) {
            if (jVar.mo12491a(obj.getClass()) && (a = jVar.mo12489a(obj)) != null) {
                return a;
            }
        }
        throw new IllegalArgumentException("Unsupported Class : " + obj.getClass());
    }
}

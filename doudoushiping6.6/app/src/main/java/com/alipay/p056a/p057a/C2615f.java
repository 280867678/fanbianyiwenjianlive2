package com.alipay.p056a.p057a;

import com.alipay.p056a.p058b.C2622a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import org.json.alipay.C21190a;
import org.json.alipay.C21191b;

/* renamed from: com.alipay.a.a.f */
/* loaded from: classes2.dex */
public final class C2615f {

    /* renamed from: a */
    private static List<AbstractC2619j> f5138a;

    static {
        ArrayList arrayList = new ArrayList();
        f5138a = arrayList;
        arrayList.add(new C2621l());
        f5138a.add(new C2613d());
        f5138a.add(new C2612c());
        f5138a.add(new C2617h());
        f5138a.add(new C2611b());
        f5138a.add(new C2610a());
        f5138a.add(new C2616g());
    }

    /* renamed from: a */
    public static String m67196a(Object obj) {
        if (obj == null) {
            return null;
        }
        Object b = m67195b(obj);
        if (C2622a.m67190a(b.getClass())) {
            return C21191b.m2557c(b.toString());
        }
        if (Collection.class.isAssignableFrom(b.getClass())) {
            return new C21190a((Collection) ((List) b)).toString();
        }
        if (Map.class.isAssignableFrom(b.getClass())) {
            return new C21191b((Map) b).toString();
        }
        throw new IllegalArgumentException("Unsupported Class : " + b.getClass());
    }

    /* renamed from: b */
    public static Object m67195b(Object obj) {
        Object a;
        if (obj == null) {
            return null;
        }
        for (AbstractC2619j jVar : f5138a) {
            if (jVar.mo67193a(obj.getClass()) && (a = jVar.mo67192a(obj)) != null) {
                return a;
            }
        }
        throw new IllegalArgumentException("Unsupported Class : " + obj.getClass());
    }
}

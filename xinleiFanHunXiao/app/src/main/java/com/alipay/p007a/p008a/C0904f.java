package com.alipay.p007a.p008a;

import com.alipay.p007a.p009b.C0911a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import org.json.alipay.C10222a;
import org.json.alipay.C10223b;

/* renamed from: com.alipay.a.a.f */
/* loaded from: classes.dex */
public final class C0904f {

    /* renamed from: a */
    private static List<AbstractC0908j> f91a;

    static {
        ArrayList arrayList = new ArrayList();
        f91a = arrayList;
        arrayList.add(new C0910l());
        f91a.add(new C0902d());
        f91a.add(new C0901c());
        f91a.add(new C0906h());
        f91a.add(new C0900b());
        f91a.add(new C0899a());
        f91a.add(new C0905g());
    }

    /* renamed from: a */
    public static String m2629a(Object obj) {
        if (obj == null) {
            return null;
        }
        Object b = m2628b(obj);
        if (C0911a.m2623a(b.getClass())) {
            return C10223b.m52c(b.toString());
        }
        if (Collection.class.isAssignableFrom(b.getClass())) {
            return new C10222a((Collection) ((List) b)).toString();
        }
        if (Map.class.isAssignableFrom(b.getClass())) {
            return new C10223b((Map) b).toString();
        }
        throw new IllegalArgumentException("Unsupported Class : " + b.getClass());
    }

    /* renamed from: b */
    public static Object m2628b(Object obj) {
        Object a;
        if (obj == null) {
            return null;
        }
        for (AbstractC0908j jVar : f91a) {
            if (jVar.mo2626a(obj.getClass()) && (a = jVar.mo2625a(obj)) != null) {
                return a;
            }
        }
        throw new IllegalArgumentException("Unsupported Class : " + obj.getClass());
    }
}

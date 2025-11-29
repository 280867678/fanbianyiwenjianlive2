package com.alipay.p315a.p316a;

import com.alipay.p315a.p317b.C2488a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import org.json.alipay.C5369a;
import org.json.alipay.C5370b;

/* renamed from: com.alipay.a.a.f */
/* loaded from: classes.dex */
public final class C2481f {

    /* renamed from: a */
    public static List<AbstractC2485j> f8609a;

    static {
        ArrayList arrayList = new ArrayList();
        f8609a = arrayList;
        arrayList.add(new C2487l());
        f8609a.add(new C2479d());
        f8609a.add(new C2478c());
        f8609a.add(new C2483h());
        f8609a.add(new C2477b());
        f8609a.add(new C2476a());
        f8609a.add(new C2482g());
    }

    /* renamed from: a */
    public static String m35911a(Object obj) {
        if (obj == null) {
            return null;
        }
        Object b = m35910b(obj);
        if (C2488a.m35905a(b.getClass())) {
            return C5370b.m299c(b.toString());
        }
        if (Collection.class.isAssignableFrom(b.getClass())) {
            return new C5369a((Collection) ((List) b)).toString();
        }
        if (Map.class.isAssignableFrom(b.getClass())) {
            return new C5370b((Map) b).toString();
        }
        throw new IllegalArgumentException("Unsupported Class : " + b.getClass());
    }

    /* renamed from: b */
    public static Object m35910b(Object obj) {
        Object a;
        if (obj == null) {
            return null;
        }
        for (AbstractC2485j jVar : f8609a) {
            if (jVar.mo35908a(obj.getClass()) && (a = jVar.mo35907a(obj)) != null) {
                return a;
            }
        }
        throw new IllegalArgumentException("Unsupported Class : " + obj.getClass());
    }
}

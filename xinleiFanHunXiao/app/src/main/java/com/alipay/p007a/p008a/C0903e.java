package com.alipay.p007a.p008a;

import com.alipay.p007a.p009b.C0911a;
import com.alipay.sdk.util.C1047i;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import org.json.alipay.C10222a;
import org.json.alipay.C10223b;

/* renamed from: com.alipay.a.a.e */
/* loaded from: classes.dex */
public final class C0903e {

    /* renamed from: a */
    static List<AbstractC0907i> f90a;

    static {
        ArrayList arrayList = new ArrayList();
        f90a = arrayList;
        arrayList.add(new C0910l());
        f90a.add(new C0902d());
        f90a.add(new C0901c());
        f90a.add(new C0906h());
        f90a.add(new C0909k());
        f90a.add(new C0900b());
        f90a.add(new C0899a());
        f90a.add(new C0905g());
    }

    /* renamed from: a */
    public static final <T> T m2631a(Object obj, Type type) {
        T t;
        for (AbstractC0907i iVar : f90a) {
            if (iVar.mo2626a(C0911a.m2622a(type)) && (t = (T) iVar.mo2624a(obj, type)) != null) {
                return t;
            }
        }
        return null;
    }

    /* renamed from: a */
    public static final Object m2630a(String str, Type type) {
        Object bVar;
        if (str == null || str.length() == 0) {
            return null;
        }
        String trim = str.trim();
        if (trim.startsWith("[") && trim.endsWith("]")) {
            bVar = new C10222a(trim);
        } else if (!trim.startsWith("{") || !trim.endsWith(C1047i.f651d)) {
            return m2631a((Object) trim, type);
        } else {
            bVar = new C10223b(trim);
        }
        return m2631a(bVar, type);
    }
}

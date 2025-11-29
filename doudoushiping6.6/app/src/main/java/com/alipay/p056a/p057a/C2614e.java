package com.alipay.p056a.p057a;

import com.alipay.p056a.p058b.C2622a;
import com.alipay.sdk.util.C2794j;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import org.json.alipay.C21190a;
import org.json.alipay.C21191b;

/* renamed from: com.alipay.a.a.e */
/* loaded from: classes2.dex */
public final class C2614e {

    /* renamed from: a */
    static List<AbstractC2618i> f5137a;

    static {
        ArrayList arrayList = new ArrayList();
        f5137a = arrayList;
        arrayList.add(new C2621l());
        f5137a.add(new C2613d());
        f5137a.add(new C2612c());
        f5137a.add(new C2617h());
        f5137a.add(new C2620k());
        f5137a.add(new C2611b());
        f5137a.add(new C2610a());
        f5137a.add(new C2616g());
    }

    /* renamed from: a */
    public static final <T> T m67198a(Object obj, Type type) {
        T t;
        for (AbstractC2618i iVar : f5137a) {
            if (iVar.mo67193a(C2622a.m67189a(type)) && (t = (T) iVar.mo67191a(obj, type)) != null) {
                return t;
            }
        }
        return null;
    }

    /* renamed from: a */
    public static final Object m67197a(String str, Type type) {
        Object bVar;
        if (str == null || str.length() == 0) {
            return null;
        }
        String trim = str.trim();
        if (trim.startsWith("[") && trim.endsWith("]")) {
            bVar = new C21190a(trim);
        } else if (!trim.startsWith("{") || !trim.endsWith(C2794j.f5766d)) {
            return m67198a((Object) trim, type);
        } else {
            bVar = new C21191b(trim);
        }
        return m67198a(bVar, type);
    }
}

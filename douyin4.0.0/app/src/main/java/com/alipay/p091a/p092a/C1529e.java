package com.alipay.p091a.p092a;

import com.alipay.p091a.p093b.C1537a;
import com.alipay.sdk.util.C1705g;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import org.json.alipay.C7613a;
import org.json.alipay.C7614b;

/* renamed from: com.alipay.a.a.e */
/* loaded from: classes.dex */
public final class C1529e {

    /* renamed from: a */
    static List<AbstractC1533i> f10895a;

    static {
        ArrayList arrayList = new ArrayList();
        f10895a = arrayList;
        arrayList.add(new C1536l());
        f10895a.add(new C1528d());
        f10895a.add(new C1527c());
        f10895a.add(new C1532h());
        f10895a.add(new C1535k());
        f10895a.add(new C1526b());
        f10895a.add(new C1525a());
        f10895a.add(new C1531g());
    }

    /* renamed from: a */
    public static final <T> T m33152a(Object obj, Type type) {
        T t;
        for (AbstractC1533i iVar : f10895a) {
            if (iVar.mo33147a(C1537a.m33143a(type)) && (t = (T) iVar.mo33145a(obj, type)) != null) {
                return t;
            }
        }
        return null;
    }

    /* renamed from: a */
    public static final Object m33151a(String str, Type type) {
        Object bVar;
        if (str == null || str.length() == 0) {
            return null;
        }
        String trim = str.trim();
        if (trim.startsWith("[") && trim.endsWith("]")) {
            bVar = new C7613a(trim);
        } else if (!trim.startsWith("{") || !trim.endsWith(C1705g.f11538d)) {
            return m33152a((Object) trim, type);
        } else {
            bVar = new C7614b(trim);
        }
        return m33152a(bVar, type);
    }
}

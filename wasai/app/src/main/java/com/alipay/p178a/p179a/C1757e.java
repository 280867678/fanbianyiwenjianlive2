package com.alipay.p178a.p179a;

import com.alipay.p178a.p180b.C1765a;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import org.json.alipay.C7055a;
import org.json.alipay.C7056b;

/* renamed from: com.alipay.a.a.e */
/* loaded from: classes.dex */
public final class C1757e {

    /* renamed from: a */
    static List<AbstractC1761i> f7959a;

    static {
        ArrayList arrayList = new ArrayList();
        f7959a = arrayList;
        arrayList.add(new C1764l());
        f7959a.add(new C1756d());
        f7959a.add(new C1755c());
        f7959a.add(new C1760h());
        f7959a.add(new C1763k());
        f7959a.add(new C1754b());
        f7959a.add(new C1753a());
        f7959a.add(new C1759g());
    }

    /* renamed from: a */
    public static final <T> T m16821a(Object obj, Type type) {
        T t;
        for (AbstractC1761i iVar : f7959a) {
            if (iVar.mo16816a(C1765a.m16812a(type)) && (t = (T) iVar.mo16814a(obj, type)) != null) {
                return t;
            }
        }
        return null;
    }

    /* renamed from: a */
    public static final Object m16820a(String str, Type type) {
        Object bVar;
        if (str == null || str.length() == 0) {
            return null;
        }
        String trim = str.trim();
        if (trim.startsWith("[") && trim.endsWith("]")) {
            bVar = new C7055a(trim);
        } else if (!trim.startsWith("{") || !trim.endsWith("}")) {
            return m16821a((Object) trim, type);
        } else {
            bVar = new C7056b(trim);
        }
        return m16821a(bVar, type);
    }
}

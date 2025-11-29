package com.alipay.p036a.p037a;

import com.alipay.p036a.p038b.C0865a;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import org.json.alipay.C5023a;
import org.json.alipay.C5024b;

/* renamed from: com.alipay.a.a.e */
public final class C0857e {

    /* renamed from: a */
    static List<AbstractC0861i> f757a;

    static {
        ArrayList arrayList = new ArrayList();
        f757a = arrayList;
        arrayList.add(new C0864l());
        f757a.add(new C0856d());
        f757a.add(new C0855c());
        f757a.add(new C0860h());
        f757a.add(new C0863k());
        f757a.add(new C0854b());
        f757a.add(new C0853a());
        f757a.add(new C0859g());
    }

    /* renamed from: a */
    public static final <T> T m828a(Object obj, Type type) {
        T t;
        for (AbstractC0861i iVar : f757a) {
            if (iVar.mo12491a(C0865a.m848a(type)) && (t = (T) iVar.mo12490a(obj, type)) != null) {
                return t;
            }
        }
        return null;
    }

    /* renamed from: a */
    public static final Object m829a(String str, Type type) {
        Object bVar;
        if (str == null || str.length() == 0) {
            return null;
        }
        String trim = str.trim();
        if (trim.startsWith("[") && trim.endsWith("]")) {
            bVar = new C5023a(trim);
        } else if (!trim.startsWith("{") || !trim.endsWith("}")) {
            return m828a((Object) trim, type);
        } else {
            bVar = new C5024b(trim);
        }
        return m828a(bVar, type);
    }
}

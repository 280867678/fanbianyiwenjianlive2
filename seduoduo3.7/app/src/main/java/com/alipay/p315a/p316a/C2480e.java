package com.alipay.p315a.p316a;

import com.alipay.p315a.p317b.C2488a;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import org.json.alipay.C5369a;
import org.json.alipay.C5370b;

/* renamed from: com.alipay.a.a.e */
/* loaded from: classes.dex */
public final class C2480e {

    /* renamed from: a */
    public static List<AbstractC2484i> f8608a;

    static {
        ArrayList arrayList = new ArrayList();
        f8608a = arrayList;
        arrayList.add(new C2487l());
        f8608a.add(new C2479d());
        f8608a.add(new C2478c());
        f8608a.add(new C2483h());
        f8608a.add(new C2486k());
        f8608a.add(new C2477b());
        f8608a.add(new C2476a());
        f8608a.add(new C2482g());
    }

    /* renamed from: a */
    public static final <T> T m35913a(Object obj, Type type) {
        T t;
        for (AbstractC2484i iVar : f8608a) {
            if (iVar.mo35908a(C2488a.m35904a(type)) && (t = (T) iVar.mo35906a(obj, type)) != null) {
                return t;
            }
        }
        return null;
    }

    /* renamed from: a */
    public static final Object m35912a(String str, Type type) {
        Object bVar;
        if (str == null || str.length() == 0) {
            return null;
        }
        String trim = str.trim();
        if (trim.startsWith("[") && trim.endsWith("]")) {
            bVar = new C5369a(trim);
        } else if (!trim.startsWith("{") || !trim.endsWith("}")) {
            return m35913a((Object) trim, type);
        } else {
            bVar = new C5370b(trim);
        }
        return m35913a(bVar, type);
    }
}

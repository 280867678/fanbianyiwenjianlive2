package com.alipay.p084a.p085a;

import com.alipay.p084a.p086b.C1325a;
import com.alipay.sdk.util.C1493g;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import org.json.alipay.C6545a;
import org.json.alipay.C6546b;

/* renamed from: com.alipay.a.a.e */
/* loaded from: classes.dex */
public final class C1317e {

    /* renamed from: a */
    static List<AbstractC1321i> f9365a;

    static {
        ArrayList arrayList = new ArrayList();
        f9365a = arrayList;
        arrayList.add(new C1324l());
        f9365a.add(new C1316d());
        f9365a.add(new C1315c());
        f9365a.add(new C1320h());
        f9365a.add(new C1323k());
        f9365a.add(new C1314b());
        f9365a.add(new C1313a());
        f9365a.add(new C1319g());
    }

    /* renamed from: a */
    public static final <T> T m29308a(Object obj, Type type) {
        T t;
        for (AbstractC1321i iVar : f9365a) {
            if (iVar.mo29303a(C1325a.m29299a(type)) && (t = (T) iVar.mo29301a(obj, type)) != null) {
                return t;
            }
        }
        return null;
    }

    /* renamed from: a */
    public static final Object m29307a(String str, Type type) {
        Object bVar;
        if (str == null || str.length() == 0) {
            return null;
        }
        String trim = str.trim();
        if (trim.startsWith("[") && trim.endsWith("]")) {
            bVar = new C6545a(trim);
        } else if (!trim.startsWith("{") || !trim.endsWith(C1493g.f10008d)) {
            return m29308a((Object) trim, type);
        } else {
            bVar = new C6546b(trim);
        }
        return m29308a(bVar, type);
    }
}

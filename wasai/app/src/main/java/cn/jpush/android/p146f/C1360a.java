package cn.jpush.android.p146f;

import cn.jpush.android.p145e.AbstractC1357a;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: cn.jpush.android.f.a */
/* loaded from: classes.dex */
public final class C1360a {

    /* renamed from: a */
    private static Map<C1361b, AbstractC1357a> f6751a = new ConcurrentHashMap();

    /* renamed from: a */
    public static AbstractC1357a m18415a(C1361b bVar) {
        return f6751a.get(bVar);
    }

    /* renamed from: a */
    public static void m18414a(C1361b bVar, AbstractC1357a aVar) {
        if (aVar != null) {
            f6751a.put(bVar, aVar);
        }
    }

    /* renamed from: b */
    public static void m18413b(C1361b bVar) {
        f6751a.remove(bVar);
    }
}

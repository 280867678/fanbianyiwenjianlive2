package c.a.a.a;

import c.a.a.b.a;
import com.alipay.sdk.util.g;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import org.json.alipay.b;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    static List<i> f2572a;

    static {
        ArrayList arrayList = new ArrayList();
        f2572a = arrayList;
        arrayList.add(new l());
        f2572a.add(new d());
        f2572a.add(new c());
        f2572a.add(new h());
        f2572a.add(new k());
        f2572a.add(new b());
        f2572a.add(new a());
        f2572a.add(new g());
    }

    public static final <T> T a(Object obj, Type type) {
        T t;
        for (i iVar : f2572a) {
            if (iVar.a(a.a(type)) && (t = (T) iVar.a(obj, type)) != null) {
                return t;
            }
        }
        return null;
    }

    public static final Object a(String str, Type type) {
        Object bVar;
        if (str == null || str.length() == 0) {
            return null;
        }
        String trim = str.trim();
        if (trim.startsWith("[") && trim.endsWith("]")) {
            bVar = new org.json.alipay.a(trim);
        } else if (!trim.startsWith("{") || !trim.endsWith(g.f3195d)) {
            return a((Object) trim, type);
        } else {
            bVar = new b(trim);
        }
        return a(bVar, type);
    }
}

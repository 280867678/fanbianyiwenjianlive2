package e.a.j;

import e.a.n.f.c;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: SignerFactory.java */
/* loaded from: classes.dex */
public final class v {

    /* renamed from: a  reason: collision with root package name */
    public static final Map<String, Class<? extends u>> f7587a = new ConcurrentHashMap();

    static {
        f7587a.put("QueryStringSignerType", r.class);
        f7587a.put("AWS3SignerType", a.class);
        f7587a.put("AWS4SignerType", b.class);
        f7587a.put("NoOpSignerType", o.class);
    }

    public static void a(String str, Class<? extends u> cls) {
        if (str == null) {
            throw new IllegalArgumentException("signerType cannot be null");
        } else if (cls != null) {
            f7587a.put(str, cls);
        } else {
            throw new IllegalArgumentException("signerClass cannot be null");
        }
    }

    public static u b(String str, String str2) {
        return d(str, str2);
    }

    public static u c(String str, String str2) {
        return a(str, str2);
    }

    public static u d(String str, String str2) {
        return a(c.a.a().a(str, str2).a(), str);
    }

    public static u a(String str, String str2) {
        Class<? extends u> cls = f7587a.get(str);
        if (cls != null) {
            try {
                u uVar = (u) cls.newInstance();
                if (uVar instanceof t) {
                    ((t) uVar).a(str2);
                }
                return uVar;
            } catch (IllegalAccessException e2) {
                throw new IllegalStateException("Cannot create an instance of " + cls.getName(), e2);
            } catch (InstantiationException e3) {
                throw new IllegalStateException("Cannot create an instance of " + cls.getName(), e3);
            }
        } else {
            throw new IllegalArgumentException();
        }
    }
}

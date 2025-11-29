package c.b.a.a;

import com.buyi.huxq17.serviceagency.ServiceConfig;
import com.buyi.huxq17.serviceagency.exception.AgencyException;
import java.util.HashMap;
import java.util.LinkedHashMap;

/* compiled from: ServiceAgency.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private final HashMap<Class, Object> f2680a = new LinkedHashMap();

    /* renamed from: b  reason: collision with root package name */
    private boolean f2681b;

    /* compiled from: ServiceAgency.java */
    /* renamed from: c.b.a.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private static class C0093a {

        /* renamed from: a  reason: collision with root package name */
        private static final a f2682a = new a();

        private C0093a() {
        }
    }

    public static <T> T b(Class<T> cls) {
        return (T) C0093a.f2682a.a(cls);
    }

    public <T> T a(Class<T> cls) {
        if (!this.f2681b) {
            try {
                Class.forName("com.buyi.huxq17.serviceagency.ServiceConfig");
                this.f2681b = true;
            } catch (ClassNotFoundException unused) {
                throw new AgencyException("No class annotate with ServiceAgent.");
            }
        }
        T t = (T) this.f2680a.get(cls);
        if (t == null) {
            for (ServiceConfig serviceConfig : ServiceConfig.values()) {
                try {
                    Class<?> cls2 = Class.forName(serviceConfig.className);
                    if (cls.isAssignableFrom(cls2)) {
                        T t2 = (T) c.b.a.a.b.a.a(cls2);
                        this.f2680a.put(cls, t2);
                        return t2;
                    }
                } catch (ClassNotFoundException e) {
                    throw new AgencyException(e);
                }
            }
        }
        if (t != null) {
            return t;
        }
        throw new AgencyException("No class implements " + cls.getName() + " and annotated with ServiceAgent.");
    }

    public static void b() {
        C0093a.f2682a.a();
    }

    public void a() {
        this.f2680a.clear();
    }
}

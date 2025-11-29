package e.d.a.a;

import com.buyi.huxq17.serviceagency.ServiceConfig;
import com.buyi.huxq17.serviceagency.exception.AgencyException;
import java.util.HashMap;
import java.util.LinkedHashMap;

/* compiled from: ServiceAgency.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap<Class, Object> f8614a = new LinkedHashMap();

    /* renamed from: b  reason: collision with root package name */
    public boolean f8615b;

    /* compiled from: ServiceAgency.java */
    /* renamed from: e.d.a.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0079a {

        /* renamed from: a  reason: collision with root package name */
        public static final a f8616a = new a();
    }

    public static <T> T b(Class<T> cls) {
        return (T) C0079a.f8616a.a(cls);
    }

    public <T> T a(Class<T> cls) {
        if (!this.f8615b) {
            try {
                Class.forName("com.buyi.huxq17.serviceagency.ServiceConfig");
                this.f8615b = true;
            } catch (ClassNotFoundException unused) {
                throw new AgencyException("No class annotate with ServiceAgent.");
            }
        }
        T t = (T) this.f8614a.get(cls);
        if (t == null) {
            for (ServiceConfig serviceConfig : ServiceConfig.values()) {
                try {
                    Class<?> cls2 = Class.forName(serviceConfig.className);
                    if (cls.isAssignableFrom(cls2)) {
                        T t2 = (T) e.d.a.a.b.a.a(cls2);
                        this.f8614a.put(cls, t2);
                        return t2;
                    }
                } catch (ClassNotFoundException e2) {
                    throw new AgencyException(e2);
                }
            }
        }
        if (t != null) {
            return t;
        }
        throw new AgencyException("No class implements " + cls.getName() + " and annotated with ServiceAgent.");
    }
}

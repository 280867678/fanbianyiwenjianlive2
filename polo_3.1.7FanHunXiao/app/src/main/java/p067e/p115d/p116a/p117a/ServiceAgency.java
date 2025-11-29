package p067e.p115d.p116a.p117a;

import com.buyi.huxq17.serviceagency.ServiceConfig;
import com.buyi.huxq17.serviceagency.exception.AgencyException;
import java.util.HashMap;
import java.util.LinkedHashMap;
import p067e.p115d.p116a.p117a.p118b.ReflectUtil;

/* renamed from: e.d.a.a.a */
/* loaded from: classes.dex */
public class ServiceAgency {

    /* renamed from: a */
    public final HashMap<Class, Object> f13078a = new LinkedHashMap();

    /* renamed from: b */
    public boolean f13079b;

    /* compiled from: ServiceAgency.java */
    /* renamed from: e.d.a.a.a$a */
    /* loaded from: classes.dex */
    public static class C4257a {

        /* renamed from: a */
        public static final ServiceAgency f13080a = new ServiceAgency();
    }

    /* renamed from: b */
    public static <T> T m9345b(Class<T> cls) {
        return (T) C4257a.f13080a.m9346a(cls);
    }

    /* renamed from: a */
    public <T> T m9346a(Class<T> cls) {
        if (!this.f13079b) {
            try {
                Class.forName("com.buyi.huxq17.serviceagency.ServiceConfig");
                this.f13079b = true;
            } catch (ClassNotFoundException unused) {
                throw new AgencyException("No class annotate with ServiceAgent.");
            }
        }
        T t = (T) this.f13078a.get(cls);
        if (t == null) {
            for (ServiceConfig serviceConfig : ServiceConfig.values()) {
                try {
                    Class<?> cls2 = Class.forName(serviceConfig.className);
                    if (cls.isAssignableFrom(cls2)) {
                        T t2 = (T) ReflectUtil.m9343a(cls2);
                        this.f13078a.put(cls, t2);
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
}

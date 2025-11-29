package com.buyi.huxq17.serviceagency;

import com.buyi.huxq17.serviceagency.exception.AgencyException;
import com.buyi.huxq17.serviceagency.p158a.ReflectUtil;
import java.util.HashMap;
import java.util.LinkedHashMap;

/* renamed from: com.buyi.huxq17.serviceagency.a */
/* loaded from: classes.dex */
public class ServiceAgency {

    /* renamed from: a */
    private final HashMap<Class, Object> f14372a = new LinkedHashMap();

    /* renamed from: b */
    private boolean f14373b;

    /* compiled from: ServiceAgency.java */
    /* renamed from: com.buyi.huxq17.serviceagency.a$a */
    /* loaded from: classes.dex */
    private static class C2284a {

        /* renamed from: a */
        private static final ServiceAgency f14374a = new ServiceAgency();

        private C2284a() {
        }
    }

    /* renamed from: a */
    public static <T> T m27289a(Class<T> cls) {
        return (T) C2284a.f14374a.m27287b(cls);
    }

    /* renamed from: a */
    public static void m27290a() {
        C2284a.f14374a.m27288b();
    }

    /* renamed from: b */
    public <T> T m27287b(Class<T> cls) {
        if (!this.f14373b) {
            try {
                Class.forName("com.buyi.huxq17.serviceagency.ServiceConfig");
                this.f14373b = true;
            } catch (ClassNotFoundException unused) {
                throw new AgencyException("No class annotate with ServiceAgent.");
            }
        }
        T t = (T) this.f14372a.get(cls);
        if (t == null) {
            for (ServiceConfig serviceConfig : ServiceConfig.values()) {
                try {
                    Class<?> cls2 = Class.forName(serviceConfig.className);
                    if (cls.isAssignableFrom(cls2)) {
                        T t2 = (T) ReflectUtil.m27285a(cls2);
                        this.f14372a.put(cls, t2);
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

    /* renamed from: b */
    public void m27288b() {
        this.f14372a.clear();
    }
}

package org.eclipse.jetty.servlet.p571b;

import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import org.eclipse.jetty.util.C20958m;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* renamed from: org.eclipse.jetty.servlet.b.a */
/* loaded from: classes.dex */
public class C20827a implements ServletContextListener {

    /* renamed from: a */
    private static final AbstractC20904e f64864a = C20902d.m3444a(C20827a.class);

    @Override // javax.servlet.ServletContextListener
    /* renamed from: a */
    public void mo3884a(ServletContextEvent servletContextEvent) {
    }

    @Override // javax.servlet.ServletContextListener
    /* renamed from: b */
    public void mo3881b(ServletContextEvent servletContextEvent) {
        try {
            m3887a(m3888a(C20958m.m3064a(getClass(), "javax.el.BeanELResolver")));
            f64864a.mo3400b("javax.el.BeanELResolver purged", new Object[0]);
        } catch (ClassNotFoundException unused) {
        } catch (IllegalAccessException e) {
            f64864a.mo3415a("Cannot purge classes from javax.el.BeanELResolver", e);
        } catch (IllegalArgumentException e2) {
            f64864a.mo3415a("Cannot purge classes from javax.el.BeanELResolver", e2);
        } catch (NoSuchFieldException unused2) {
            f64864a.mo3400b("Not cleaning cached beans: no such field javax.el.BeanELResolver.properties", new Object[0]);
        } catch (SecurityException e3) {
            f64864a.mo3415a("Cannot purge classes from javax.el.BeanELResolver", e3);
        }
    }

    /* renamed from: a */
    protected Field m3888a(Class cls) throws SecurityException, NoSuchFieldException {
        if (cls == null) {
            return null;
        }
        return cls.getDeclaredField("properties");
    }

    /* renamed from: a */
    protected void m3887a(Field field) throws IllegalArgumentException, IllegalAccessException {
        if (field != null) {
            if (!field.isAccessible()) {
                field.setAccessible(true);
            }
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) field.get(null);
            if (concurrentHashMap != null) {
                Iterator it2 = concurrentHashMap.keySet().iterator();
                while (it2.hasNext()) {
                    Class cls = (Class) it2.next();
                    AbstractC20904e eVar = f64864a;
                    eVar.mo3400b("Clazz: " + cls + " loaded by " + cls.getClassLoader(), new Object[0]);
                    if (Thread.currentThread().getContextClassLoader().equals(cls.getClassLoader())) {
                        it2.remove();
                        f64864a.mo3400b("removed", new Object[0]);
                    } else {
                        AbstractC20904e eVar2 = f64864a;
                        eVar2.mo3400b("not removed: contextclassloader=" + Thread.currentThread().getContextClassLoader() + "clazz's classloader=" + cls.getClassLoader(), new Object[0]);
                    }
                }
            }
        }
    }
}

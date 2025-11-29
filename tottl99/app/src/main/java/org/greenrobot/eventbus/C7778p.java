package org.greenrobot.eventbus;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.greenrobot.eventbus.p480s.AbstractC7782a;
import org.greenrobot.eventbus.p480s.AbstractC7783b;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: org.greenrobot.eventbus.p */
/* loaded from: classes2.dex */
public class C7778p {

    /* renamed from: a */
    private static final Map<Class<?>, List<C7777o>> f27947a = new ConcurrentHashMap();

    /* renamed from: b */
    private static final C7779a[] f27948b = new C7779a[4];

    /* renamed from: c */
    private List<AbstractC7783b> f27949c;

    /* renamed from: d */
    private final boolean f27950d;

    /* renamed from: e */
    private final boolean f27951e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: org.greenrobot.eventbus.p$a */
    /* loaded from: classes2.dex */
    public static class C7779a {

        /* renamed from: a */
        final List<C7777o> f27952a = new ArrayList();

        /* renamed from: b */
        final Map<Class, Object> f27953b = new HashMap();

        /* renamed from: c */
        final Map<String, Class> f27954c = new HashMap();

        /* renamed from: d */
        final StringBuilder f27955d = new StringBuilder(128);

        /* renamed from: e */
        Class<?> f27956e;

        /* renamed from: f */
        Class<?> f27957f;

        /* renamed from: g */
        boolean f27958g;

        /* renamed from: h */
        AbstractC7782a f27959h;

        C7779a() {
        }

        /* renamed from: b */
        private boolean m32729b(Method method, Class<?> cls) {
            this.f27955d.setLength(0);
            this.f27955d.append(method.getName());
            StringBuilder sb = this.f27955d;
            sb.append('>');
            sb.append(cls.getName());
            String sb2 = this.f27955d.toString();
            Class<?> declaringClass = method.getDeclaringClass();
            Class put = this.f27954c.put(sb2, declaringClass);
            if (put == null || put.isAssignableFrom(declaringClass)) {
                return true;
            }
            this.f27954c.put(sb2, put);
            return false;
        }

        /* renamed from: a */
        boolean mo26447a(Method method, Class<?> cls) {
            Object put = this.f27953b.put(cls, method);
            if (put == null) {
                return true;
            }
            if (put instanceof Method) {
                if (!m32729b((Method) put, cls)) {
                    throw new IllegalStateException();
                }
                this.f27953b.put(cls, this);
            }
            return m32729b(method, cls);
        }

        /* renamed from: c */
        void mo26448c(Class<?> cls) {
            this.f27957f = cls;
            this.f27956e = cls;
            this.f27958g = false;
            this.f27959h = null;
        }

        /* renamed from: d */
        void mo26449d() {
            if (!this.f27958g) {
                Class<? super Object> superclass = this.f27957f.getSuperclass();
                this.f27957f = superclass;
                String name = superclass.getName();
                if (!name.startsWith("java.") && !name.startsWith("javax.") && !name.startsWith("android.") && !name.startsWith("androidx.")) {
                    return;
                }
            }
            this.f27957f = null;
        }

        /* renamed from: e */
        void mo26450e() {
            this.f27952a.clear();
            this.f27953b.clear();
            this.f27954c.clear();
            this.f27955d.setLength(0);
            this.f27956e = null;
            this.f27957f = null;
            this.f27958g = false;
            this.f27959h = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7778p(List<AbstractC7783b> list, boolean z, boolean z2) {
        this.f27949c = list;
        this.f27950d = z;
        this.f27951e = z2;
    }

    /* renamed from: b */
    private List<C7777o> m32722b(Class<?> cls) {
        C7777o[] mo26453a;
        C7779a m32727g = m32727g();
        m32727g.mo26448c(cls);
        while (m32727g.f27957f != null) {
            AbstractC7782a m32726f = m32726f(m32727g);
            m32727g.f27959h = m32726f;
            if (m32726f != null) {
                for (C7777o c7777o : m32726f.mo26453a()) {
                    if (m32727g.mo26447a(c7777o.f27941a, c7777o.f27943c)) {
                        m32727g.f27952a.add(c7777o);
                    }
                }
            } else {
                m32724d(m32727g);
            }
            m32727g.mo26449d();
        }
        return m32725e(m32727g);
    }

    /* renamed from: c */
    private List<C7777o> m32723c(Class<?> cls) {
        C7779a m32727g = m32727g();
        m32727g.mo26448c(cls);
        while (m32727g.f27957f != null) {
            m32724d(m32727g);
            m32727g.mo26449d();
        }
        return m32725e(m32727g);
    }

    /* renamed from: d */
    private void m32724d(C7779a c7779a) {
        StringBuilder sb;
        String str;
        Method[] methods;
        try {
            try {
                methods = c7779a.f27957f.getDeclaredMethods();
            } catch (LinkageError e) {
                String str2 = "Could not inspect methods of " + c7779a.f27957f.getName();
                if (this.f27951e) {
                    sb = new StringBuilder();
                    sb.append(str2);
                    str = ". Please consider using EventBus annotation processor to avoid reflection.";
                } else {
                    sb = new StringBuilder();
                    sb.append(str2);
                    str = ". Please make this class visible to EventBus annotation processor to avoid reflection.";
                }
                sb.append(str);
                throw new C7764e(sb.toString(), e);
            }
        } catch (Throwable unused) {
            methods = c7779a.f27957f.getMethods();
            c7779a.f27958g = true;
        }
        for (Method method : methods) {
            int modifiers = method.getModifiers();
            if ((modifiers & 1) != 0 && (modifiers & 5192) == 0) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length == 1) {
                    AbstractC7775m abstractC7775m = (AbstractC7775m) method.getAnnotation(AbstractC7775m.class);
                    if (abstractC7775m != null) {
                        Class<?> cls = parameterTypes[0];
                        if (c7779a.mo26447a(method, cls)) {
                            c7779a.f27952a.add(new C7777o(method, cls, abstractC7775m.threadMode(), abstractC7775m.priority(), abstractC7775m.sticky()));
                        }
                    }
                } else if (this.f27950d && method.isAnnotationPresent(AbstractC7775m.class)) {
                    throw new C7764e("@Subscribe method " + (method.getDeclaringClass().getName() + "." + method.getName()) + "must have exactly 1 parameter but has " + parameterTypes.length);
                }
            } else if (this.f27950d && method.isAnnotationPresent(AbstractC7775m.class)) {
                throw new C7764e((method.getDeclaringClass().getName() + "." + method.getName()) + " is a illegal @Subscribe method: must be public, non-static, and non-abstract");
            }
        }
    }

    /* renamed from: e */
    private List<C7777o> m32725e(C7779a c7779a) {
        ArrayList arrayList = new ArrayList(c7779a.f27952a);
        c7779a.mo26450e();
        synchronized (f27948b) {
            int i = 0;
            while (true) {
                if (i >= 4) {
                    break;
                }
                C7779a[] c7779aArr = f27948b;
                if (c7779aArr[i] == null) {
                    c7779aArr[i] = c7779a;
                    break;
                }
                i++;
            }
        }
        return arrayList;
    }

    /* renamed from: f */
    private AbstractC7782a m32726f(C7779a c7779a) {
        AbstractC7782a abstractC7782a = c7779a.f27959h;
        if (abstractC7782a != null && abstractC7782a.mo26454b() != null) {
            AbstractC7782a mo26454b = c7779a.f27959h.mo26454b();
            if (c7779a.f27957f == mo26454b.mo26455c()) {
                return mo26454b;
            }
        }
        List<AbstractC7783b> list = this.f27949c;
        if (list != null) {
            for (AbstractC7783b abstractC7783b : list) {
                AbstractC7782a mo26456a = abstractC7783b.mo26456a(c7779a.f27957f);
                if (mo26456a != null) {
                    return mo26456a;
                }
            }
            return null;
        }
        return null;
    }

    /* renamed from: g */
    private C7779a m32727g() {
        synchronized (f27948b) {
            for (int i = 0; i < 4; i++) {
                C7779a[] c7779aArr = f27948b;
                C7779a c7779a = c7779aArr[i];
                if (c7779a != null) {
                    c7779aArr[i] = null;
                    return c7779a;
                }
            }
            return new C7779a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public List<C7777o> mo26446a(Class<?> cls) {
        Map<Class<?>, List<C7777o>> map = f27947a;
        List<C7777o> list = map.get(cls);
        if (list != null) {
            return list;
        }
        List<C7777o> m32723c = this.f27951e ? m32723c(cls) : m32722b(cls);
        if (!m32723c.isEmpty()) {
            map.put(cls, m32723c);
            return m32723c;
        }
        throw new C7764e("Subscriber " + cls + " and its super classes have no public methods with the @Subscribe annotation");
    }
}

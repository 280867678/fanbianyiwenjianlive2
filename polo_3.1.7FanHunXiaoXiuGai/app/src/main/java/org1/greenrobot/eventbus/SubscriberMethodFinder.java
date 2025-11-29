package org1.greenrobot.eventbus;

import com.amazonaws.services.p010s3.model.InstructionFileId;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.greenrobot.eventbus.EventBusException;
import org1.greenrobot.eventbus.p526r.SubscriberInfo;
import org1.greenrobot.eventbus.p526r.SubscriberInfoIndex;

/* renamed from: h.a.a.o */
/* loaded from: classes2.dex */
public class SubscriberMethodFinder {

    /* renamed from: d */
    public static final Map<Class<?>, List<SubscriberMethod>> f20986d = new ConcurrentHashMap();

    /* renamed from: e */
    public static final C6266a[] f20987e = new C6266a[4];

    /* renamed from: a */
    public List<SubscriberInfoIndex> f20988a;

    /* renamed from: b */
    public final boolean f20989b;

    /* renamed from: c */
    public final boolean f20990c;

    public SubscriberMethodFinder(List<SubscriberInfoIndex> list, boolean z, boolean z2) {
        this.f20988a = list;
        this.f20989b = z;
        this.f20990c = z2;
    }

    /* renamed from: a */
    public List<SubscriberMethod> m291a(Class<?> cls) {
        List<SubscriberMethod> list;
        List<SubscriberMethod> list2 = f20986d.get(cls);
        if (list2 != null) {
            return list2;
        }
        if (this.f20990c) {
            list = m287c(cls);
        } else {
            list = m289b(cls);
        }
        if (!list.isEmpty()) {
            f20986d.put(cls, list);
            return list;
        }
        throw new EventBusException("Subscriber " + cls + " and its super classes have no public methods with the @Subscribe annotation");
    }

    /* renamed from: b */
    public final List<SubscriberMethod> m289b(Class<?> cls) {
        SubscriberMethod[] a;
        C6266a a2 = m293a();
        a2.m285a(cls);
        while (a2.f20995e != null) {
            a2.f20997g = m288c(a2);
            SubscriberInfo aVar = a2.f20997g;
            if (aVar != null) {
                for (SubscriberMethod nVar : aVar.m277a()) {
                    if (a2.m284a(nVar.f20980a, nVar.f20982c)) {
                        a2.f20991a.add(nVar);
                    }
                }
            } else {
                m292a(a2);
            }
            a2.m286a();
        }
        return m290b(a2);
    }

    /* renamed from: c */
    public final SubscriberInfo m288c(C6266a aVar) {
        SubscriberInfo aVar2 = aVar.f20997g;
        if (!(aVar2 == null || aVar2.m276b() == null)) {
            SubscriberInfo b = aVar.f20997g.m276b();
            if (aVar.f20995e == b.m275c()) {
                return b;
            }
        }
        List<SubscriberInfoIndex> list = this.f20988a;
        if (list == null) {
            return null;
        }
        for (SubscriberInfoIndex bVar : list) {
            SubscriberInfo a = bVar.m274a(aVar.f20995e);
            if (a != null) {
                return a;
            }
        }
        return null;
    }

    /* compiled from: SubscriberMethodFinder.java */
    /* renamed from: h.a.a.o$a */
    /* loaded from: classes2.dex */
    public static class C6266a {

        /* renamed from: a */
        public final List<SubscriberMethod> f20991a = new ArrayList();

        /* renamed from: b */
        public final Map<Class, Object> f20992b = new HashMap();

        /* renamed from: c */
        public final Map<String, Class> f20993c = new HashMap();

        /* renamed from: d */
        public final StringBuilder f20994d = new StringBuilder(128);

        /* renamed from: e */
        public Class<?> f20995e;

        /* renamed from: f */
        public boolean f20996f;

        /* renamed from: g */
        public SubscriberInfo f20997g;

        /* renamed from: a */
        public void m285a(Class<?> cls) {
            this.f20995e = cls;
            this.f20996f = false;
            this.f20997g = null;
        }

        /* renamed from: b */
        public void m283b() {
            this.f20991a.clear();
            this.f20992b.clear();
            this.f20993c.clear();
            this.f20994d.setLength(0);
            this.f20995e = null;
            this.f20996f = false;
            this.f20997g = null;
        }

        /* renamed from: a */
        public boolean m284a(Method method, Class<?> cls) {
            Object put = this.f20992b.put(cls, method);
            if (put == null) {
                return true;
            }
            if (put instanceof Method) {
                if (m282b((Method) put, cls)) {
                    this.f20992b.put(cls, this);
                } else {
                    throw new IllegalStateException();
                }
            }
            return m282b(method, cls);
        }

        /* renamed from: b */
        public final boolean m282b(Method method, Class<?> cls) {
            this.f20994d.setLength(0);
            this.f20994d.append(method.getName());
            StringBuilder sb = this.f20994d;
            sb.append('>');
            sb.append(cls.getName());
            String sb2 = this.f20994d.toString();
            Class<?> declaringClass = method.getDeclaringClass();
            Class put = this.f20993c.put(sb2, declaringClass);
            if (put == null || put.isAssignableFrom(declaringClass)) {
                return true;
            }
            this.f20993c.put(sb2, put);
            return false;
        }

        /* renamed from: a */
        public void m286a() {
            if (this.f20996f) {
                this.f20995e = null;
                return;
            }
            this.f20995e = this.f20995e.getSuperclass();
            String name = this.f20995e.getName();
            if (name.startsWith("java.") || name.startsWith("javax.") || name.startsWith("android.") || name.startsWith("androidx.")) {
                this.f20995e = null;
            }
        }
    }

    /* renamed from: c */
    public final List<SubscriberMethod> m287c(Class<?> cls) {
        C6266a a = m293a();
        a.m285a(cls);
        while (a.f20995e != null) {
            m292a(a);
            a.m286a();
        }
        return m290b(a);
    }

    /* renamed from: a */
    public final C6266a m293a() {
        synchronized (f20987e) {
            for (int i = 0; i < 4; i++) {
                C6266a aVar = f20987e[i];
                if (aVar != null) {
                    f20987e[i] = null;
                    return aVar;
                }
            }
            return new C6266a();
        }
    }

    /* renamed from: b */
    public final List<SubscriberMethod> m290b(C6266a aVar) {
        ArrayList arrayList = new ArrayList(aVar.f20991a);
        aVar.m283b();
        synchronized (f20987e) {
            int i = 0;
            while (true) {
                if (i >= 4) {
                    break;
                } else if (f20987e[i] == null) {
                    f20987e[i] = aVar;
                    break;
                } else {
                    i++;
                }
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public final void m292a(C6266a aVar) {
        Method[] methodArr;
        try {
            try {
                methodArr = aVar.f20995e.getDeclaredMethods();
            } catch (LinkageError e) {
                String str = "Could not inspect methods of " + aVar.f20995e.getName();
                throw new EventBusException(this.f20990c ? str + ". Please consider using EventBus annotation processor to avoid reflection." : str + ". Please make this class visible to EventBus annotation processor to avoid reflection.", e);
            }
        } catch (Throwable unused) {
            methodArr = aVar.f20995e.getMethods();
            aVar.f20996f = true;
        }
        for (Method method : methodArr) {
            int modifiers = method.getModifiers();
            if ((modifiers & 1) != 0 && (modifiers & 5192) == 0) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length == 1) {
                    Subscribe lVar = (Subscribe) method.getAnnotation(Subscribe.class);
                    if (lVar != null) {
                        Class<?> cls = parameterTypes[0];
                        if (aVar.m284a(method, cls)) {
                            aVar.f20991a.add(new SubscriberMethod(method, cls, lVar.threadMode(), lVar.priority(), lVar.sticky()));
                        }
                    }
                } else if (this.f20989b && method.isAnnotationPresent(Subscribe.class)) {
                    throw new EventBusException("@Subscribe method " + (method.getDeclaringClass().getName() + InstructionFileId.DOT + method.getName()) + "must have exactly 1 parameter but has " + parameterTypes.length);
                }
            } else if (this.f20989b && method.isAnnotationPresent(Subscribe.class)) {
                throw new EventBusException((method.getDeclaringClass().getName() + InstructionFileId.DOT + method.getName()) + " is a illegal @Subscribe method: must be public, non-static, and non-abstract");
            }
        }
    }
}

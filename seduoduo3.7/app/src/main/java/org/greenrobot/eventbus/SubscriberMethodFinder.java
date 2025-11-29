package org.greenrobot.eventbus;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.greenrobot.eventbus.meta.SubscriberInfo;
import org.greenrobot.eventbus.meta.SubscriberInfoIndex;

/* loaded from: classes3.dex */
public class SubscriberMethodFinder {

    /* renamed from: a */
    public static final Map<Class<?>, List<SubscriberMethod>> f44298a = new ConcurrentHashMap();

    /* renamed from: b */
    public static final FindState[] f44299b = new FindState[4];

    /* renamed from: c */
    public List<SubscriberInfoIndex> f44300c;

    /* renamed from: d */
    public final boolean f44301d;

    /* renamed from: e */
    public final boolean f44302e;

    public SubscriberMethodFinder(List<SubscriberInfoIndex> list, boolean z, boolean z2) {
        this.f44300c = list;
        this.f44301d = z;
        this.f44302e = z2;
    }

    /* renamed from: a */
    public List<SubscriberMethod> m385a(Class<?> cls) {
        List<SubscriberMethod> list;
        List<SubscriberMethod> list2 = f44298a.get(cls);
        if (list2 != null) {
            return list2;
        }
        if (this.f44302e) {
            list = m381c(cls);
        } else {
            list = m383b(cls);
        }
        if (!list.isEmpty()) {
            f44298a.put(cls, list);
            return list;
        }
        throw new EventBusException("Subscriber " + cls + " and its super classes have no public methods with the @Subscribe annotation");
    }

    /* renamed from: b */
    public final List<SubscriberMethod> m383b(Class<?> cls) {
        SubscriberMethod[] a;
        FindState a2 = m386a();
        a2.m378a(cls);
        while (a2.f44308f != null) {
            a2.f44310h = m380c(a2);
            SubscriberInfo subscriberInfo = a2.f44310h;
            if (subscriberInfo != null) {
                for (SubscriberMethod subscriberMethod : subscriberInfo.mo373a()) {
                    if (a2.m377a(subscriberMethod.f44292a, subscriberMethod.f44294c)) {
                        a2.f44303a.add(subscriberMethod);
                    }
                }
            } else {
                m384a(a2);
            }
            a2.m379a();
        }
        return m382b(a2);
    }

    /* renamed from: c */
    public final SubscriberInfo m380c(FindState findState) {
        SubscriberInfo subscriberInfo = findState.f44310h;
        if (!(subscriberInfo == null || subscriberInfo.mo371c() == null)) {
            SubscriberInfo c = findState.f44310h.mo371c();
            if (findState.f44308f == c.mo372b()) {
                return c;
            }
        }
        List<SubscriberInfoIndex> list = this.f44300c;
        if (list == null) {
            return null;
        }
        for (SubscriberInfoIndex subscriberInfoIndex : list) {
            SubscriberInfo a = subscriberInfoIndex.m370a(findState.f44308f);
            if (a != null) {
                return a;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public static class FindState {

        /* renamed from: a */
        public final List<SubscriberMethod> f44303a = new ArrayList();

        /* renamed from: b */
        public final Map<Class, Object> f44304b = new HashMap();

        /* renamed from: c */
        public final Map<String, Class> f44305c = new HashMap();

        /* renamed from: d */
        public final StringBuilder f44306d = new StringBuilder(128);

        /* renamed from: e */
        public Class<?> f44307e;

        /* renamed from: f */
        public Class<?> f44308f;

        /* renamed from: g */
        public boolean f44309g;

        /* renamed from: h */
        public SubscriberInfo f44310h;

        /* renamed from: a */
        public void m378a(Class<?> cls) {
            this.f44308f = cls;
            this.f44307e = cls;
            this.f44309g = false;
            this.f44310h = null;
        }

        /* renamed from: b */
        public void m376b() {
            this.f44303a.clear();
            this.f44304b.clear();
            this.f44305c.clear();
            this.f44306d.setLength(0);
            this.f44307e = null;
            this.f44308f = null;
            this.f44309g = false;
            this.f44310h = null;
        }

        /* renamed from: a */
        public boolean m377a(Method method, Class<?> cls) {
            Object put = this.f44304b.put(cls, method);
            if (put == null) {
                return true;
            }
            if (put instanceof Method) {
                if (m375b((Method) put, cls)) {
                    this.f44304b.put(cls, this);
                } else {
                    throw new IllegalStateException();
                }
            }
            return m375b(method, cls);
        }

        /* renamed from: b */
        public final boolean m375b(Method method, Class<?> cls) {
            this.f44306d.setLength(0);
            this.f44306d.append(method.getName());
            StringBuilder sb = this.f44306d;
            sb.append('>');
            sb.append(cls.getName());
            String sb2 = this.f44306d.toString();
            Class<?> declaringClass = method.getDeclaringClass();
            Class put = this.f44305c.put(sb2, declaringClass);
            if (put == null || put.isAssignableFrom(declaringClass)) {
                return true;
            }
            this.f44305c.put(sb2, put);
            return false;
        }

        /* renamed from: a */
        public void m379a() {
            if (this.f44309g) {
                this.f44308f = null;
                return;
            }
            this.f44308f = this.f44308f.getSuperclass();
            String name = this.f44308f.getName();
            if (name.startsWith("java.") || name.startsWith("javax.") || name.startsWith("android.")) {
                this.f44308f = null;
            }
        }
    }

    /* renamed from: c */
    public final List<SubscriberMethod> m381c(Class<?> cls) {
        FindState a = m386a();
        a.m378a(cls);
        while (a.f44308f != null) {
            m384a(a);
            a.m379a();
        }
        return m382b(a);
    }

    /* renamed from: a */
    public final FindState m386a() {
        synchronized (f44299b) {
            for (int i = 0; i < 4; i++) {
                FindState findState = f44299b[i];
                if (findState != null) {
                    f44299b[i] = null;
                    return findState;
                }
            }
            return new FindState();
        }
    }

    /* renamed from: b */
    public final List<SubscriberMethod> m382b(FindState findState) {
        ArrayList arrayList = new ArrayList(findState.f44303a);
        findState.m376b();
        synchronized (f44299b) {
            int i = 0;
            while (true) {
                if (i >= 4) {
                    break;
                } else if (f44299b[i] == null) {
                    f44299b[i] = findState;
                    break;
                } else {
                    i++;
                }
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public final void m384a(FindState findState) {
        Method[] methodArr;
        try {
            methodArr = findState.f44308f.getDeclaredMethods();
        } catch (Throwable unused) {
            methodArr = findState.f44308f.getMethods();
            findState.f44309g = true;
        }
        for (Method method : methodArr) {
            int modifiers = method.getModifiers();
            if ((modifiers & 1) != 0 && (modifiers & 5192) == 0) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length == 1) {
                    Subscribe subscribe = (Subscribe) method.getAnnotation(Subscribe.class);
                    if (subscribe != null) {
                        Class<?> cls = parameterTypes[0];
                        if (findState.m377a(method, cls)) {
                            findState.f44303a.add(new SubscriberMethod(method, cls, subscribe.threadMode(), subscribe.priority(), subscribe.sticky()));
                        }
                    }
                } else if (this.f44301d && method.isAnnotationPresent(Subscribe.class)) {
                    throw new EventBusException("@Subscribe method " + (method.getDeclaringClass().getName() + "." + method.getName()) + "must have exactly 1 parameter but has " + parameterTypes.length);
                }
            } else if (this.f44301d && method.isAnnotationPresent(Subscribe.class)) {
                throw new EventBusException((method.getDeclaringClass().getName() + "." + method.getName()) + " is a illegal @Subscribe method: must be public, non-static, and non-abstract");
            }
        }
    }
}

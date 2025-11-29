package i.b.a;

import e.a.a.c.b;
import i.b.a.p.c;
import i.b.a.p.d;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: SubscriberMethodFinder.java */
/* loaded from: classes.dex */
class m {

    /* renamed from: d  reason: collision with root package name */
    private static final int f12648d = 64;

    /* renamed from: e  reason: collision with root package name */
    private static final int f12649e = 4096;

    /* renamed from: f  reason: collision with root package name */
    private static final int f12650f = 5192;

    /* renamed from: h  reason: collision with root package name */
    private static final int f12652h = 4;

    /* renamed from: a  reason: collision with root package name */
    private List<d> f12654a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f12655b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f12656c;

    /* renamed from: g  reason: collision with root package name */
    private static final Map<Class<?>, List<l>> f12651g = new ConcurrentHashMap();

    /* renamed from: i  reason: collision with root package name */
    private static final a[] f12653i = new a[4];

    /* JADX INFO: Access modifiers changed from: package-private */
    public m(List<d> list, boolean z, boolean z2) {
        this.f12654a = list;
        this.f12655b = z;
        this.f12656c = z2;
    }

    private List<l> b(Class<?> cls) {
        l[] a2;
        a b2 = b();
        b2.a(cls);
        while (b2.f12662f != null) {
            b2.f12664h = c(b2);
            c cVar = b2.f12664h;
            if (cVar != null) {
                for (l lVar : cVar.a()) {
                    if (b2.a(lVar.f12642a, lVar.f12644c)) {
                        b2.f12657a.add(lVar);
                    }
                }
            } else {
                a(b2);
            }
            b2.a();
        }
        return b(b2);
    }

    private c c(a aVar) {
        c cVar = aVar.f12664h;
        if (!(cVar == null || cVar.b() == null)) {
            c b2 = aVar.f12664h.b();
            if (aVar.f12662f == b2.d()) {
                return b2;
            }
        }
        List<d> list = this.f12654a;
        if (list == null) {
            return null;
        }
        for (d dVar : list) {
            c a2 = dVar.a(aVar.f12662f);
            if (a2 != null) {
                return a2;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<l> a(Class<?> cls) {
        List<l> list;
        List<l> list2 = f12651g.get(cls);
        if (list2 != null) {
            return list2;
        }
        if (this.f12656c) {
            list = c(cls);
        } else {
            list = b(cls);
        }
        if (!list.isEmpty()) {
            f12651g.put(cls, list);
            return list;
        }
        throw new e("Subscriber " + cls + " and its super classes have no public methods with the @Subscribe annotation");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SubscriberMethodFinder.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        final List<l> f12657a = new ArrayList();

        /* renamed from: b  reason: collision with root package name */
        final Map<Class, Object> f12658b = new HashMap();

        /* renamed from: c  reason: collision with root package name */
        final Map<String, Class> f12659c = new HashMap();

        /* renamed from: d  reason: collision with root package name */
        final StringBuilder f12660d = new StringBuilder((int) b.FILTER_TYPE_DUPLICATE_MERGE);

        /* renamed from: e  reason: collision with root package name */
        Class<?> f12661e;

        /* renamed from: f  reason: collision with root package name */
        Class<?> f12662f;

        /* renamed from: g  reason: collision with root package name */
        boolean f12663g;

        /* renamed from: h  reason: collision with root package name */
        c f12664h;

        a() {
        }

        void a(Class<?> cls) {
            this.f12662f = cls;
            this.f12661e = cls;
            this.f12663g = false;
            this.f12664h = null;
        }

        void b() {
            this.f12657a.clear();
            this.f12658b.clear();
            this.f12659c.clear();
            this.f12660d.setLength(0);
            this.f12661e = null;
            this.f12662f = null;
            this.f12663g = false;
            this.f12664h = null;
        }

        boolean a(Method method, Class<?> cls) {
            Object put = this.f12658b.put(cls, method);
            if (put == null) {
                return true;
            }
            if (put instanceof Method) {
                if (b((Method) put, cls)) {
                    this.f12658b.put(cls, this);
                } else {
                    throw new IllegalStateException();
                }
            }
            return b(method, cls);
        }

        private boolean b(Method method, Class<?> cls) {
            this.f12660d.setLength(0);
            this.f12660d.append(method.getName());
            StringBuilder sb = this.f12660d;
            sb.append('>');
            sb.append(cls.getName());
            String sb2 = this.f12660d.toString();
            Class<?> declaringClass = method.getDeclaringClass();
            Class put = this.f12659c.put(sb2, declaringClass);
            if (put == null || put.isAssignableFrom(declaringClass)) {
                return true;
            }
            this.f12659c.put(sb2, put);
            return false;
        }

        void a() {
            if (this.f12663g) {
                this.f12662f = null;
                return;
            }
            this.f12662f = this.f12662f.getSuperclass();
            String name = this.f12662f.getName();
            if (name.startsWith("java.") || name.startsWith("javax.") || name.startsWith("android.")) {
                this.f12662f = null;
            }
        }
    }

    private List<l> c(Class<?> cls) {
        a b2 = b();
        b2.a(cls);
        while (b2.f12662f != null) {
            a(b2);
            b2.a();
        }
        return b(b2);
    }

    private void a(a aVar) {
        Method[] methodArr;
        try {
            methodArr = aVar.f12662f.getDeclaredMethods();
        } catch (Throwable unused) {
            methodArr = aVar.f12662f.getMethods();
            aVar.f12663g = true;
        }
        for (Method method : methodArr) {
            int modifiers = method.getModifiers();
            if ((modifiers & 1) != 0 && (modifiers & f12650f) == 0) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length == 1) {
                    j jVar = (j) method.getAnnotation(j.class);
                    if (jVar != null) {
                        Class<?> cls = parameterTypes[0];
                        if (aVar.a(method, cls)) {
                            aVar.f12657a.add(new l(method, cls, jVar.threadMode(), jVar.priority(), jVar.sticky()));
                        }
                    }
                } else if (this.f12655b && method.isAnnotationPresent(j.class)) {
                    throw new e("@Subscribe method " + (method.getDeclaringClass().getName() + "." + method.getName()) + "must have exactly 1 parameter but has " + parameterTypes.length);
                }
            } else if (this.f12655b && method.isAnnotationPresent(j.class)) {
                throw new e((method.getDeclaringClass().getName() + "." + method.getName()) + " is a illegal @Subscribe method: must be public, non-static, and non-abstract");
            }
        }
    }

    private List<l> b(a aVar) {
        ArrayList arrayList = new ArrayList(aVar.f12657a);
        aVar.b();
        synchronized (f12653i) {
            int i2 = 0;
            while (true) {
                if (i2 >= 4) {
                    break;
                } else if (f12653i[i2] == null) {
                    f12653i[i2] = aVar;
                    break;
                } else {
                    i2++;
                }
            }
        }
        return arrayList;
    }

    private a b() {
        synchronized (f12653i) {
            for (int i2 = 0; i2 < 4; i2++) {
                a aVar = f12653i[i2];
                if (aVar != null) {
                    f12653i[i2] = null;
                    return aVar;
                }
            }
            return new a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a() {
        f12651g.clear();
    }
}

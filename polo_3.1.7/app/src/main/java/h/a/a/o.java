package h.a.a;

import com.amazonaws.services.s3.model.InstructionFileId;
import h.a.a.r.b;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.greenrobot.eventbus.EventBusException;

/* compiled from: SubscriberMethodFinder.java */
/* loaded from: classes2.dex */
public class o {

    /* renamed from: d  reason: collision with root package name */
    public static final Map<Class<?>, List<n>> f14690d = new ConcurrentHashMap();

    /* renamed from: e  reason: collision with root package name */
    public static final a[] f14691e = new a[4];

    /* renamed from: a  reason: collision with root package name */
    public List<b> f14692a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f14693b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f14694c;

    public o(List<b> list, boolean z, boolean z2) {
        this.f14692a = list;
        this.f14693b = z;
        this.f14694c = z2;
    }

    public List<n> a(Class<?> cls) {
        List<n> list;
        List<n> list2 = f14690d.get(cls);
        if (list2 != null) {
            return list2;
        }
        if (this.f14694c) {
            list = c(cls);
        } else {
            list = b(cls);
        }
        if (!list.isEmpty()) {
            f14690d.put(cls, list);
            return list;
        }
        throw new EventBusException("Subscriber " + cls + " and its super classes have no public methods with the @Subscribe annotation");
    }

    public final List<n> b(Class<?> cls) {
        n[] a2;
        a a3 = a();
        a3.a(cls);
        while (a3.f14699e != null) {
            a3.f14701g = c(a3);
            h.a.a.r.a aVar = a3.f14701g;
            if (aVar != null) {
                for (n nVar : aVar.a()) {
                    if (a3.a(nVar.f14684a, nVar.f14686c)) {
                        a3.f14695a.add(nVar);
                    }
                }
            } else {
                a(a3);
            }
            a3.a();
        }
        return b(a3);
    }

    public final h.a.a.r.a c(a aVar) {
        h.a.a.r.a aVar2 = aVar.f14701g;
        if (!(aVar2 == null || aVar2.b() == null)) {
            h.a.a.r.a b2 = aVar.f14701g.b();
            if (aVar.f14699e == b2.c()) {
                return b2;
            }
        }
        List<b> list = this.f14692a;
        if (list == null) {
            return null;
        }
        for (b bVar : list) {
            h.a.a.r.a a2 = bVar.a(aVar.f14699e);
            if (a2 != null) {
                return a2;
            }
        }
        return null;
    }

    /* compiled from: SubscriberMethodFinder.java */
    /* loaded from: classes2.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public final List<n> f14695a = new ArrayList();

        /* renamed from: b  reason: collision with root package name */
        public final Map<Class, Object> f14696b = new HashMap();

        /* renamed from: c  reason: collision with root package name */
        public final Map<String, Class> f14697c = new HashMap();

        /* renamed from: d  reason: collision with root package name */
        public final StringBuilder f14698d = new StringBuilder(128);

        /* renamed from: e  reason: collision with root package name */
        public Class<?> f14699e;

        /* renamed from: f  reason: collision with root package name */
        public boolean f14700f;

        /* renamed from: g  reason: collision with root package name */
        public h.a.a.r.a f14701g;

        public void a(Class<?> cls) {
            this.f14699e = cls;
            this.f14700f = false;
            this.f14701g = null;
        }

        public void b() {
            this.f14695a.clear();
            this.f14696b.clear();
            this.f14697c.clear();
            this.f14698d.setLength(0);
            this.f14699e = null;
            this.f14700f = false;
            this.f14701g = null;
        }

        public boolean a(Method method, Class<?> cls) {
            Object put = this.f14696b.put(cls, method);
            if (put == null) {
                return true;
            }
            if (put instanceof Method) {
                if (b((Method) put, cls)) {
                    this.f14696b.put(cls, this);
                } else {
                    throw new IllegalStateException();
                }
            }
            return b(method, cls);
        }

        public final boolean b(Method method, Class<?> cls) {
            this.f14698d.setLength(0);
            this.f14698d.append(method.getName());
            StringBuilder sb = this.f14698d;
            sb.append('>');
            sb.append(cls.getName());
            String sb2 = this.f14698d.toString();
            Class<?> declaringClass = method.getDeclaringClass();
            Class put = this.f14697c.put(sb2, declaringClass);
            if (put == null || put.isAssignableFrom(declaringClass)) {
                return true;
            }
            this.f14697c.put(sb2, put);
            return false;
        }

        public void a() {
            if (this.f14700f) {
                this.f14699e = null;
                return;
            }
            this.f14699e = this.f14699e.getSuperclass();
            String name = this.f14699e.getName();
            if (name.startsWith("java.") || name.startsWith("javax.") || name.startsWith("android.") || name.startsWith("androidx.")) {
                this.f14699e = null;
            }
        }
    }

    public final List<n> c(Class<?> cls) {
        a a2 = a();
        a2.a(cls);
        while (a2.f14699e != null) {
            a(a2);
            a2.a();
        }
        return b(a2);
    }

    public final a a() {
        synchronized (f14691e) {
            for (int i2 = 0; i2 < 4; i2++) {
                a aVar = f14691e[i2];
                if (aVar != null) {
                    f14691e[i2] = null;
                    return aVar;
                }
            }
            return new a();
        }
    }

    public final List<n> b(a aVar) {
        ArrayList arrayList = new ArrayList(aVar.f14695a);
        aVar.b();
        synchronized (f14691e) {
            int i2 = 0;
            while (true) {
                if (i2 >= 4) {
                    break;
                } else if (f14691e[i2] == null) {
                    f14691e[i2] = aVar;
                    break;
                } else {
                    i2++;
                }
            }
        }
        return arrayList;
    }

    public final void a(a aVar) {
        Method[] methodArr;
        try {
            try {
                methodArr = aVar.f14699e.getDeclaredMethods();
            } catch (LinkageError e2) {
                String str = "Could not inspect methods of " + aVar.f14699e.getName();
                throw new EventBusException(this.f14694c ? str + ". Please consider using EventBus annotation processor to avoid reflection." : str + ". Please make this class visible to EventBus annotation processor to avoid reflection.", e2);
            }
        } catch (Throwable unused) {
            methodArr = aVar.f14699e.getMethods();
            aVar.f14700f = true;
        }
        for (Method method : methodArr) {
            int modifiers = method.getModifiers();
            if ((modifiers & 1) != 0 && (modifiers & 5192) == 0) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length == 1) {
                    l lVar = (l) method.getAnnotation(l.class);
                    if (lVar != null) {
                        Class<?> cls = parameterTypes[0];
                        if (aVar.a(method, cls)) {
                            aVar.f14695a.add(new n(method, cls, lVar.threadMode(), lVar.priority(), lVar.sticky()));
                        }
                    }
                } else if (this.f14693b && method.isAnnotationPresent(l.class)) {
                    throw new EventBusException("@Subscribe method " + (method.getDeclaringClass().getName() + InstructionFileId.DOT + method.getName()) + "must have exactly 1 parameter but has " + parameterTypes.length);
                }
            } else if (this.f14693b && method.isAnnotationPresent(l.class)) {
                throw new EventBusException((method.getDeclaringClass().getName() + InstructionFileId.DOT + method.getName()) + " is a illegal @Subscribe method: must be public, non-static, and non-abstract");
            }
        }
    }
}

package h.a.a;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.logging.Level;
import org.greenrobot.eventbus.EventBusException;
import org.greenrobot.eventbus.ThreadMode;

/* compiled from: EventBus.java */
/* loaded from: classes2.dex */
public class c {
    public static volatile c s;
    public static final d t = new d();
    public static final Map<Class<?>, List<Class<?>>> u = new HashMap();

    /* renamed from: a  reason: collision with root package name */
    public final Map<Class<?>, CopyOnWriteArrayList<p>> f14645a;

    /* renamed from: b  reason: collision with root package name */
    public final Map<Object, List<Class<?>>> f14646b;

    /* renamed from: c  reason: collision with root package name */
    public final Map<Class<?>, Object> f14647c;

    /* renamed from: d  reason: collision with root package name */
    public final ThreadLocal<C0186c> f14648d;

    /* renamed from: e  reason: collision with root package name */
    public final g f14649e;

    /* renamed from: f  reason: collision with root package name */
    public final k f14650f;

    /* renamed from: g  reason: collision with root package name */
    public final h.a.a.b f14651g;

    /* renamed from: h  reason: collision with root package name */
    public final h.a.a.a f14652h;

    /* renamed from: i  reason: collision with root package name */
    public final o f14653i;
    public final ExecutorService j;
    public final boolean k;
    public final boolean l;
    public final boolean m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final int q;
    public final f r;

    /* compiled from: EventBus.java */
    /* loaded from: classes2.dex */
    public class a extends ThreadLocal<C0186c> {
        public a(c cVar) {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.lang.ThreadLocal
        public C0186c initialValue() {
            return new C0186c();
        }
    }

    /* compiled from: EventBus.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14654a = new int[ThreadMode.values().length];

        static {
            try {
                f14654a[ThreadMode.POSTING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14654a[ThreadMode.MAIN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14654a[ThreadMode.MAIN_ORDERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14654a[ThreadMode.BACKGROUND.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f14654a[ThreadMode.ASYNC.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* compiled from: EventBus.java */
    /* renamed from: h.a.a.c$c  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0186c {

        /* renamed from: a  reason: collision with root package name */
        public final List<Object> f14655a = new ArrayList();

        /* renamed from: b  reason: collision with root package name */
        public boolean f14656b;

        /* renamed from: c  reason: collision with root package name */
        public boolean f14657c;

        /* renamed from: d  reason: collision with root package name */
        public p f14658d;

        /* renamed from: e  reason: collision with root package name */
        public Object f14659e;

        /* renamed from: f  reason: collision with root package name */
        public boolean f14660f;
    }

    public c() {
        this(t);
    }

    public static c d() {
        c cVar = s;
        if (cVar == null) {
            synchronized (c.class) {
                cVar = s;
                if (cVar == null) {
                    cVar = new c();
                    s = cVar;
                }
            }
        }
        return cVar;
    }

    public final void a(Object obj, n nVar) {
        Class<?> cls = nVar.f14686c;
        p pVar = new p(obj, nVar);
        CopyOnWriteArrayList<p> copyOnWriteArrayList = this.f14645a.get(cls);
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            this.f14645a.put(cls, copyOnWriteArrayList);
        } else if (copyOnWriteArrayList.contains(pVar)) {
            throw new EventBusException("Subscriber " + obj.getClass() + " already registered to event " + cls);
        }
        int size = copyOnWriteArrayList.size();
        for (int i2 = 0; i2 <= size; i2++) {
            if (i2 == size || nVar.f14687d > copyOnWriteArrayList.get(i2).f14703b.f14687d) {
                copyOnWriteArrayList.add(i2, pVar);
                break;
            }
        }
        List<Class<?>> list = this.f14646b.get(obj);
        if (list == null) {
            list = new ArrayList<>();
            this.f14646b.put(obj, list);
        }
        list.add(cls);
        if (!nVar.f14688e) {
            return;
        }
        if (this.p) {
            for (Map.Entry<Class<?>, Object> entry : this.f14647c.entrySet()) {
                if (cls.isAssignableFrom(entry.getKey())) {
                    a(pVar, entry.getValue());
                }
            }
            return;
        }
        a(pVar, this.f14647c.get(cls));
    }

    public void b(Object obj) {
        synchronized (this.f14647c) {
            this.f14647c.put(obj.getClass(), obj);
        }
        a(obj);
    }

    public void c(Object obj) {
        List<n> a2 = this.f14653i.a(obj.getClass());
        synchronized (this) {
            for (n nVar : a2) {
                a(obj, nVar);
            }
        }
    }

    public String toString() {
        return "EventBus[indexCount=" + this.q + ", eventInheritance=" + this.p + "]";
    }

    public c(d dVar) {
        this.f14648d = new a(this);
        this.r = dVar.a();
        this.f14645a = new HashMap();
        this.f14646b = new HashMap();
        this.f14647c = new ConcurrentHashMap();
        this.f14649e = dVar.b();
        g gVar = this.f14649e;
        this.f14650f = gVar != null ? gVar.a(this) : null;
        this.f14651g = new h.a.a.b(this);
        this.f14652h = new h.a.a.a(this);
        List<h.a.a.r.b> list = dVar.j;
        this.q = list != null ? list.size() : 0;
        this.f14653i = new o(dVar.j, dVar.f14668h, dVar.f14667g);
        this.l = dVar.f14661a;
        this.m = dVar.f14662b;
        this.n = dVar.f14663c;
        this.o = dVar.f14664d;
        this.k = dVar.f14665e;
        this.p = dVar.f14666f;
        this.j = dVar.f14669i;
    }

    public void b(p pVar, Object obj) {
        try {
            pVar.f14703b.f14684a.invoke(pVar.f14702a, obj);
        } catch (IllegalAccessException e2) {
            throw new IllegalStateException("Unexpected exception", e2);
        } catch (InvocationTargetException e3) {
            a(pVar, obj, e3.getCause());
        }
    }

    public synchronized void d(Object obj) {
        List<Class<?>> list = this.f14646b.get(obj);
        if (list != null) {
            for (Class<?> cls : list) {
                a(obj, cls);
            }
            this.f14646b.remove(obj);
        } else {
            f fVar = this.r;
            Level level = Level.WARNING;
            fVar.a(level, "Subscriber to unregister was not registered before: " + obj.getClass());
        }
    }

    public final boolean c() {
        g gVar = this.f14649e;
        return gVar == null || gVar.a();
    }

    public f b() {
        return this.r;
    }

    public final void a(p pVar, Object obj) {
        if (obj != null) {
            a(pVar, obj, c());
        }
    }

    public final void a(Object obj, Class<?> cls) {
        CopyOnWriteArrayList<p> copyOnWriteArrayList = this.f14645a.get(cls);
        if (copyOnWriteArrayList != null) {
            int size = copyOnWriteArrayList.size();
            int i2 = 0;
            while (i2 < size) {
                p pVar = copyOnWriteArrayList.get(i2);
                if (pVar.f14702a == obj) {
                    pVar.f14704c = false;
                    copyOnWriteArrayList.remove(i2);
                    i2--;
                    size--;
                }
                i2++;
            }
        }
    }

    public void a(Object obj) {
        C0186c cVar = this.f14648d.get();
        List<Object> list = cVar.f14655a;
        list.add(obj);
        if (!cVar.f14656b) {
            cVar.f14657c = c();
            cVar.f14656b = true;
            if (!cVar.f14660f) {
                while (true) {
                    try {
                        if (!list.isEmpty()) {
                            a(list.remove(0), cVar);
                        } else {
                            return;
                        }
                    } finally {
                        cVar.f14656b = false;
                        cVar.f14657c = false;
                    }
                }
            } else {
                throw new EventBusException("Internal error. Abort state was not reset");
            }
        }
    }

    public final void a(Object obj, C0186c cVar) throws Error {
        boolean z;
        Class<?> cls = obj.getClass();
        if (this.p) {
            List<Class<?>> a2 = a(cls);
            int size = a2.size();
            z = false;
            for (int i2 = 0; i2 < size; i2++) {
                z |= a(obj, cVar, a2.get(i2));
            }
        } else {
            z = a(obj, cVar, cls);
        }
        if (!z) {
            if (this.m) {
                f fVar = this.r;
                Level level = Level.FINE;
                fVar.a(level, "No subscribers registered for event " + cls);
            }
            if (!(!this.o || cls == h.class || cls == m.class)) {
                a(new h(this, obj));
            }
        }
    }

    public final boolean a(Object obj, C0186c cVar, Class<?> cls) {
        CopyOnWriteArrayList<p> copyOnWriteArrayList;
        synchronized (this) {
            copyOnWriteArrayList = this.f14645a.get(cls);
        }
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        Iterator<p> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            p next = it.next();
            cVar.f14659e = obj;
            cVar.f14658d = next;
            try {
                a(next, obj, cVar.f14657c);
                if (cVar.f14660f) {
                    return true;
                }
            } finally {
                cVar.f14659e = null;
                cVar.f14658d = null;
                cVar.f14660f = false;
            }
        }
        return true;
    }

    public final void a(p pVar, Object obj, boolean z) {
        int i2 = b.f14654a[pVar.f14703b.f14685b.ordinal()];
        if (i2 == 1) {
            b(pVar, obj);
        } else if (i2 != 2) {
            if (i2 == 3) {
                k kVar = this.f14650f;
                if (kVar != null) {
                    kVar.a(pVar, obj);
                } else {
                    b(pVar, obj);
                }
            } else if (i2 != 4) {
                if (i2 == 5) {
                    this.f14652h.a(pVar, obj);
                    return;
                }
                throw new IllegalStateException("Unknown thread mode: " + pVar.f14703b.f14685b);
            } else if (z) {
                this.f14651g.a(pVar, obj);
            } else {
                b(pVar, obj);
            }
        } else if (z) {
            b(pVar, obj);
        } else {
            this.f14650f.a(pVar, obj);
        }
    }

    public static List<Class<?>> a(Class<?> cls) {
        List<Class<?>> list;
        synchronized (u) {
            list = u.get(cls);
            if (list == null) {
                list = new ArrayList<>();
                for (Class<?> cls2 = cls; cls2 != null; cls2 = cls2.getSuperclass()) {
                    list.add(cls2);
                    a(list, cls2.getInterfaces());
                }
                u.put(cls, list);
            }
        }
        return list;
    }

    public static void a(List<Class<?>> list, Class<?>[] clsArr) {
        for (Class<?> cls : clsArr) {
            if (!list.contains(cls)) {
                list.add(cls);
                a(list, cls.getInterfaces());
            }
        }
    }

    public void a(i iVar) {
        Object obj = iVar.f14676a;
        p pVar = iVar.f14677b;
        i.a(iVar);
        if (pVar.f14704c) {
            b(pVar, obj);
        }
    }

    public final void a(p pVar, Object obj, Throwable th) {
        if (obj instanceof m) {
            if (this.l) {
                f fVar = this.r;
                Level level = Level.SEVERE;
                fVar.a(level, "SubscriberExceptionEvent subscriber " + pVar.f14702a.getClass() + " threw an exception", th);
                m mVar = (m) obj;
                f fVar2 = this.r;
                Level level2 = Level.SEVERE;
                fVar2.a(level2, "Initial event " + mVar.f14682b + " caused exception in " + mVar.f14683c, mVar.f14681a);
            }
        } else if (!this.k) {
            if (this.l) {
                f fVar3 = this.r;
                Level level3 = Level.SEVERE;
                fVar3.a(level3, "Could not dispatch event: " + obj.getClass() + " to subscribing class " + pVar.f14702a.getClass(), th);
            }
            if (this.n) {
                a(new m(this, th, obj, pVar.f14702a));
            }
        } else {
            throw new EventBusException("Invoking subscriber failed", th);
        }
    }

    public ExecutorService a() {
        return this.j;
    }
}

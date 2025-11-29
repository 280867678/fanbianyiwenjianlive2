package org.greenrobot.eventbus;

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

/* renamed from: org.greenrobot.eventbus.c */
/* loaded from: classes3.dex */
public class C21094c {

    /* renamed from: a */
    public static String f65485a = "EventBus";

    /* renamed from: b */
    static volatile C21094c f65486b;

    /* renamed from: c */
    private static final C21099d f65487c = new C21099d();

    /* renamed from: d */
    private static final Map<Class<?>, List<Class<?>>> f65488d = new HashMap();

    /* renamed from: e */
    private final Map<Class<?>, CopyOnWriteArrayList<C21116p>> f65489e;

    /* renamed from: f */
    private final Map<Object, List<Class<?>>> f65490f;

    /* renamed from: g */
    private final Map<Class<?>, Object> f65491g;

    /* renamed from: h */
    private final ThreadLocal<C21098b> f65492h;

    /* renamed from: i */
    private final AbstractC21105g f65493i;

    /* renamed from: j */
    private final AbstractC21110k f65494j;

    /* renamed from: k */
    private final RunnableC21093b f65495k;

    /* renamed from: l */
    private final RunnableC21087a f65496l;

    /* renamed from: m */
    private final C21114o f65497m;

    /* renamed from: n */
    private final ExecutorService f65498n;

    /* renamed from: o */
    private final boolean f65499o;

    /* renamed from: p */
    private final boolean f65500p;

    /* renamed from: q */
    private final boolean f65501q;

    /* renamed from: r */
    private final boolean f65502r;

    /* renamed from: s */
    private final boolean f65503s;

    /* renamed from: t */
    private final boolean f65504t;

    /* renamed from: u */
    private final int f65505u;

    /* renamed from: v */
    private final AbstractC21101f f65506v;

    /* renamed from: org.greenrobot.eventbus.c$a */
    /* loaded from: classes.dex */
    interface AbstractC21097a {
        /* renamed from: a */
        void m2878a(List<C21112m> list);
    }

    /* renamed from: a */
    public static C21094c m2907a() {
        if (f65486b == null) {
            synchronized (C21094c.class) {
                if (f65486b == null) {
                    f65486b = new C21094c();
                }
            }
        }
        return f65486b;
    }

    /* renamed from: b */
    public static C21099d m2895b() {
        return new C21099d();
    }

    /* renamed from: c */
    public static void m2891c() {
        C21114o.m2844a();
        f65488d.clear();
    }

    public C21094c() {
        this(f65487c);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C21094c(C21099d dVar) {
        this.f65492h = new ThreadLocal<C21098b>() { // from class: org.greenrobot.eventbus.c.1
            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a */
            public C21098b initialValue() {
                return new C21098b();
            }
        };
        this.f65506v = dVar.m2877a();
        this.f65489e = new HashMap();
        this.f65490f = new HashMap();
        this.f65491g = new ConcurrentHashMap();
        this.f65493i = dVar.m2871b();
        AbstractC21105g gVar = this.f65493i;
        this.f65494j = gVar != null ? gVar.mo2855a(this) : null;
        this.f65495k = new RunnableC21093b(this);
        this.f65496l = new RunnableC21087a(this);
        this.f65505u = dVar.f65526k != null ? dVar.f65526k.size() : 0;
        this.f65497m = new C21114o(dVar.f65526k, dVar.f65523h, dVar.f65522g);
        this.f65500p = dVar.f65516a;
        this.f65501q = dVar.f65517b;
        this.f65502r = dVar.f65518c;
        this.f65503s = dVar.f65519d;
        this.f65499o = dVar.f65520e;
        this.f65504t = dVar.f65521f;
        this.f65498n = dVar.f65524i;
    }

    /* renamed from: a */
    public void m2905a(Object obj) {
        List<C21113n> a = this.f65497m.m2843a(obj.getClass());
        synchronized (this) {
            for (C21113n nVar : a) {
                m2901a(obj, nVar);
            }
        }
    }

    /* renamed from: a */
    private void m2901a(Object obj, C21113n nVar) {
        Class<?> cls = nVar.f65551c;
        C21116p pVar = new C21116p(obj, nVar);
        CopyOnWriteArrayList<C21116p> copyOnWriteArrayList = this.f65489e.get(cls);
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            this.f65489e.put(cls, copyOnWriteArrayList);
        } else if (copyOnWriteArrayList.contains(pVar)) {
            throw new EventBusException("Subscriber " + obj.getClass() + " already registered to event " + cls);
        }
        int size = copyOnWriteArrayList.size();
        for (int i = 0; i <= size; i++) {
            if (i == size || nVar.f65552d > copyOnWriteArrayList.get(i).f65573b.f65552d) {
                copyOnWriteArrayList.add(i, pVar);
                break;
            }
        }
        List<Class<?>> list = this.f65490f.get(obj);
        if (list == null) {
            list = new ArrayList<>();
            this.f65490f.put(obj, list);
        }
        list.add(cls);
        if (!nVar.f65553e) {
            return;
        }
        if (this.f65504t) {
            for (Map.Entry<Class<?>, Object> entry : this.f65491g.entrySet()) {
                if (cls.isAssignableFrom(entry.getKey())) {
                    m2892b(pVar, entry.getValue());
                }
            }
            return;
        }
        m2892b(pVar, this.f65491g.get(cls));
    }

    /* renamed from: b */
    private void m2892b(C21116p pVar, Object obj) {
        if (obj != null) {
            m2896a(pVar, obj, m2881g());
        }
    }

    /* renamed from: g */
    private boolean m2881g() {
        AbstractC21105g gVar = this.f65493i;
        if (gVar != null) {
            return gVar.mo2856a();
        }
        return true;
    }

    /* renamed from: b */
    public synchronized boolean m2893b(Object obj) {
        return this.f65490f.containsKey(obj);
    }

    /* renamed from: a */
    private void m2904a(Object obj, Class<?> cls) {
        CopyOnWriteArrayList<C21116p> copyOnWriteArrayList = this.f65489e.get(cls);
        if (copyOnWriteArrayList != null) {
            int size = copyOnWriteArrayList.size();
            int i = 0;
            while (i < size) {
                C21116p pVar = copyOnWriteArrayList.get(i);
                if (pVar.f65572a == obj) {
                    pVar.f65574c = false;
                    copyOnWriteArrayList.remove(i);
                    i--;
                    size--;
                }
                i++;
            }
        }
    }

    /* renamed from: c */
    public synchronized void m2889c(Object obj) {
        List<Class<?>> list = this.f65490f.get(obj);
        if (list != null) {
            for (Class<?> cls : list) {
                m2904a(obj, cls);
            }
            this.f65490f.remove(obj);
        } else {
            AbstractC21101f fVar = this.f65506v;
            Level level = Level.WARNING;
            fVar.mo2858a(level, "Subscriber to unregister was not registered before: " + obj.getClass());
        }
    }

    /* renamed from: d */
    public void m2886d(Object obj) {
        C21098b bVar = this.f65492h.get();
        List<Object> list = bVar.f65509a;
        list.add(obj);
        if (!bVar.f65510b) {
            bVar.f65511c = m2881g();
            bVar.f65510b = true;
            if (!bVar.f65514f) {
                while (true) {
                    try {
                        if (!list.isEmpty()) {
                            m2903a(list.remove(0), bVar);
                        } else {
                            return;
                        }
                    } finally {
                        bVar.f65510b = false;
                        bVar.f65511c = false;
                    }
                }
            } else {
                throw new EventBusException("Internal error. Abort state was not reset");
            }
        }
    }

    /* renamed from: e */
    public void m2884e(Object obj) {
        C21098b bVar = this.f65492h.get();
        if (!bVar.f65510b) {
            throw new EventBusException("This method may only be called from inside event handling methods on the posting thread");
        } else if (obj == null) {
            throw new EventBusException("Event may not be null");
        } else if (bVar.f65513e != obj) {
            throw new EventBusException("Only the currently handled event may be aborted");
        } else if (bVar.f65512d.f65573b.f65550b == ThreadMode.POSTING) {
            bVar.f65514f = true;
        } else {
            throw new EventBusException(" event handlers may only abort the incoming event");
        }
    }

    /* renamed from: f */
    public void m2882f(Object obj) {
        synchronized (this.f65491g) {
            this.f65491g.put(obj.getClass(), obj);
        }
        m2886d(obj);
    }

    /* renamed from: a */
    public <T> T m2906a(Class<T> cls) {
        T cast;
        synchronized (this.f65491g) {
            cast = cls.cast(this.f65491g.get(cls));
        }
        return cast;
    }

    /* renamed from: b */
    public <T> T m2894b(Class<T> cls) {
        T cast;
        synchronized (this.f65491g) {
            cast = cls.cast(this.f65491g.remove(cls));
        }
        return cast;
    }

    /* renamed from: g */
    public boolean m2880g(Object obj) {
        synchronized (this.f65491g) {
            Class<?> cls = obj.getClass();
            if (!obj.equals(this.f65491g.get(cls))) {
                return false;
            }
            this.f65491g.remove(cls);
            return true;
        }
    }

    /* renamed from: d */
    public void m2888d() {
        synchronized (this.f65491g) {
            this.f65491g.clear();
        }
    }

    /* renamed from: c */
    public boolean m2890c(Class<?> cls) {
        CopyOnWriteArrayList<C21116p> copyOnWriteArrayList;
        List<Class<?>> d = m2887d(cls);
        if (d != null) {
            int size = d.size();
            for (int i = 0; i < size; i++) {
                Class<?> cls2 = d.get(i);
                synchronized (this) {
                    copyOnWriteArrayList = this.f65489e.get(cls2);
                }
                if (!(copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    private void m2903a(Object obj, C21098b bVar) throws Error {
        boolean z;
        Class<?> cls = obj.getClass();
        if (this.f65504t) {
            List<Class<?>> d = m2887d(cls);
            int size = d.size();
            z = false;
            for (int i = 0; i < size; i++) {
                z |= m2902a(obj, bVar, d.get(i));
            }
        } else {
            z = m2902a(obj, bVar, cls);
        }
        if (!z) {
            if (this.f65501q) {
                AbstractC21101f fVar = this.f65506v;
                Level level = Level.FINE;
                fVar.mo2858a(level, "No subscribers registered for event " + cls);
            }
            if (!(!this.f65503s || cls == C21107h.class || cls == C21112m.class)) {
                m2886d(new C21107h(this, obj));
            }
        }
    }

    /* renamed from: a */
    private boolean m2902a(Object obj, C21098b bVar, Class<?> cls) {
        CopyOnWriteArrayList<C21116p> copyOnWriteArrayList;
        synchronized (this) {
            copyOnWriteArrayList = this.f65489e.get(cls);
        }
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        Iterator<C21116p> it2 = copyOnWriteArrayList.iterator();
        while (it2.hasNext()) {
            C21116p next = it2.next();
            bVar.f65513e = obj;
            bVar.f65512d = next;
            try {
                m2896a(next, obj, bVar.f65511c);
                if (bVar.f65514f) {
                    return true;
                }
            } finally {
                bVar.f65513e = null;
                bVar.f65512d = null;
                bVar.f65514f = false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: org.greenrobot.eventbus.c$2 */
    /* loaded from: classes3.dex */
    public static /* synthetic */ class C210962 {

        /* renamed from: a */
        static final /* synthetic */ int[] f65508a = new int[ThreadMode.values().length];

        static {
            try {
                f65508a[ThreadMode.POSTING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f65508a[ThreadMode.MAIN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f65508a[ThreadMode.MAIN_ORDERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f65508a[ThreadMode.BACKGROUND.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f65508a[ThreadMode.ASYNC.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: a */
    private void m2896a(C21116p pVar, Object obj, boolean z) {
        int i = C210962.f65508a[pVar.f65573b.f65550b.ordinal()];
        if (i == 1) {
            m2898a(pVar, obj);
        } else if (i != 2) {
            if (i == 3) {
                AbstractC21110k kVar = this.f65494j;
                if (kVar != null) {
                    kVar.mo2849a(pVar, obj);
                } else {
                    m2898a(pVar, obj);
                }
            } else if (i != 4) {
                if (i == 5) {
                    this.f65496l.mo2849a(pVar, obj);
                    return;
                }
                throw new IllegalStateException("Unknown thread mode: " + pVar.f65573b.f65550b);
            } else if (z) {
                this.f65495k.mo2849a(pVar, obj);
            } else {
                m2898a(pVar, obj);
            }
        } else if (z) {
            m2898a(pVar, obj);
        } else {
            this.f65494j.mo2849a(pVar, obj);
        }
    }

    /* renamed from: d */
    private static List<Class<?>> m2887d(Class<?> cls) {
        List<Class<?>> list;
        synchronized (f65488d) {
            list = f65488d.get(cls);
            if (list == null) {
                list = new ArrayList<>();
                for (Class<?> cls2 = cls; cls2 != null; cls2 = cls2.getSuperclass()) {
                    list.add(cls2);
                    m2900a(list, cls2.getInterfaces());
                }
                f65488d.put(cls, list);
            }
        }
        return list;
    }

    /* renamed from: a */
    static void m2900a(List<Class<?>> list, Class<?>[] clsArr) {
        for (Class<?> cls : clsArr) {
            if (!list.contains(cls)) {
                list.add(cls);
                m2900a(list, cls.getInterfaces());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m2899a(C21108i iVar) {
        Object obj = iVar.f65540a;
        C21116p pVar = iVar.f65541b;
        C21108i.m2854a(iVar);
        if (pVar.f65574c) {
            m2898a(pVar, obj);
        }
    }

    /* renamed from: a */
    void m2898a(C21116p pVar, Object obj) {
        try {
            pVar.f65573b.f65549a.invoke(pVar.f65572a, obj);
        } catch (IllegalAccessException e) {
            throw new IllegalStateException("Unexpected exception", e);
        } catch (InvocationTargetException e2) {
            m2897a(pVar, obj, e2.getCause());
        }
    }

    /* renamed from: a */
    private void m2897a(C21116p pVar, Object obj, Throwable th) {
        if (obj instanceof C21112m) {
            if (this.f65500p) {
                AbstractC21101f fVar = this.f65506v;
                Level level = Level.SEVERE;
                fVar.mo2857a(level, "SubscriberExceptionEvent subscriber " + pVar.f65572a.getClass() + " threw an exception", th);
                C21112m mVar = (C21112m) obj;
                AbstractC21101f fVar2 = this.f65506v;
                Level level2 = Level.SEVERE;
                fVar2.mo2857a(level2, "Initial event " + mVar.f65547c + " caused exception in " + mVar.f65548d, mVar.f65546b);
            }
        } else if (!this.f65499o) {
            if (this.f65500p) {
                AbstractC21101f fVar3 = this.f65506v;
                Level level3 = Level.SEVERE;
                fVar3.mo2857a(level3, "Could not dispatch event: " + obj.getClass() + " to subscribing class " + pVar.f65572a.getClass(), th);
            }
            if (this.f65502r) {
                m2886d(new C21112m(this, th, obj, pVar.f65572a));
            }
        } else {
            throw new EventBusException("Invoking subscriber failed", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: org.greenrobot.eventbus.c$b */
    /* loaded from: classes3.dex */
    public static final class C21098b {

        /* renamed from: a */
        final List<Object> f65509a = new ArrayList();

        /* renamed from: b */
        boolean f65510b;

        /* renamed from: c */
        boolean f65511c;

        /* renamed from: d */
        C21116p f65512d;

        /* renamed from: e */
        Object f65513e;

        /* renamed from: f */
        boolean f65514f;

        C21098b() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public ExecutorService m2885e() {
        return this.f65498n;
    }

    /* renamed from: f */
    public AbstractC21101f m2883f() {
        return this.f65506v;
    }

    public String toString() {
        return "EventBus[indexCount=" + this.f65505u + ", eventInheritance=" + this.f65504t + "]";
    }
}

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
import org.greenrobot.eventbus.p476s.AbstractC7810b;

/* renamed from: org.greenrobot.eventbus.c */
/* loaded from: classes2.dex */
public class C7786c {

    /* renamed from: a */
    static volatile C7786c f30731a;

    /* renamed from: b */
    private static final C7790d f30732b = new C7790d();

    /* renamed from: c */
    private static final Map<Class<?>, List<Class<?>>> f30733c = new HashMap();

    /* renamed from: d */
    private final Map<Class<?>, CopyOnWriteArrayList<C7807q>> f30734d;

    /* renamed from: e */
    private final Map<Object, List<Class<?>>> f30735e;

    /* renamed from: f */
    private final Map<Class<?>, Object> f30736f;

    /* renamed from: g */
    private final ThreadLocal<C7789c> f30737g;

    /* renamed from: h */
    private final AbstractC7796h f30738h;

    /* renamed from: i */
    private final AbstractC7801l f30739i;

    /* renamed from: j */
    private final RunnableC7785b f30740j;

    /* renamed from: k */
    private final RunnableC7784a f30741k;

    /* renamed from: l */
    private final C7805p f30742l;

    /* renamed from: m */
    private final ExecutorService f30743m;

    /* renamed from: n */
    private final boolean f30744n;

    /* renamed from: o */
    private final boolean f30745o;

    /* renamed from: p */
    private final boolean f30746p;

    /* renamed from: q */
    private final boolean f30747q;

    /* renamed from: r */
    private final boolean f30748r;

    /* renamed from: s */
    private final boolean f30749s;

    /* renamed from: t */
    private final int f30750t;

    /* renamed from: u */
    private final AbstractC7793g f30751u;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: org.greenrobot.eventbus.c$a */
    /* loaded from: classes2.dex */
    public class C7787a extends ThreadLocal<C7789c> {
        C7787a() {
            C7786c.this = r1;
        }

        @Override // java.lang.ThreadLocal
        /* renamed from: a */
        public C7789c initialValue() {
            return new C7789c();
        }
    }

    /* renamed from: org.greenrobot.eventbus.c$b */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class C7788b {

        /* renamed from: a */
        static final /* synthetic */ int[] f30753a;

        static {
            int[] iArr = new int[ThreadMode.values().length];
            f30753a = iArr;
            try {
                iArr[ThreadMode.POSTING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f30753a[ThreadMode.MAIN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f30753a[ThreadMode.MAIN_ORDERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f30753a[ThreadMode.BACKGROUND.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f30753a[ThreadMode.ASYNC.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: org.greenrobot.eventbus.c$c */
    /* loaded from: classes2.dex */
    public static final class C7789c {

        /* renamed from: a */
        final List<Object> f30754a = new ArrayList();

        /* renamed from: b */
        boolean f30755b;

        /* renamed from: c */
        boolean f30756c;

        /* renamed from: d */
        C7807q f30757d;

        /* renamed from: e */
        Object f30758e;

        /* renamed from: f */
        boolean f30759f;

        C7789c() {
        }
    }

    public C7786c() {
        this(f30732b);
    }

    C7786c(C7790d c7790d) {
        this.f30737g = new C7787a();
        this.f30751u = c7790d.m158b();
        this.f30734d = new HashMap();
        this.f30735e = new HashMap();
        this.f30736f = new ConcurrentHashMap();
        AbstractC7796h m157c = c7790d.m157c();
        this.f30738h = m157c;
        this.f30739i = m157c != null ? m157c.mo154a(this) : null;
        this.f30740j = new RunnableC7785b(this);
        this.f30741k = new RunnableC7784a(this);
        List<AbstractC7810b> list = c7790d.f30770k;
        this.f30750t = list != null ? list.size() : 0;
        this.f30742l = new C7805p(c7790d.f30770k, c7790d.f30768i, c7790d.f30767h);
        this.f30745o = c7790d.f30761b;
        this.f30746p = c7790d.f30762c;
        this.f30747q = c7790d.f30763d;
        this.f30748r = c7790d.f30764e;
        this.f30744n = c7790d.f30765f;
        this.f30749s = c7790d.f30766g;
        this.f30743m = c7790d.f30769j;
    }

    /* renamed from: a */
    static void m179a(List<Class<?>> list, Class<?>[] clsArr) {
        for (Class<?> cls : clsArr) {
            if (!list.contains(cls)) {
                list.add(cls);
                m179a(list, cls.getInterfaces());
            }
        }
    }

    /* renamed from: b */
    private void m178b(C7807q c7807q, Object obj) {
        if (obj != null) {
            m165o(c7807q, obj, m171i());
        }
    }

    /* renamed from: c */
    public static C7786c m177c() {
        C7786c c7786c = f30731a;
        if (c7786c == null) {
            synchronized (C7786c.class) {
                c7786c = f30731a;
                if (c7786c == null) {
                    c7786c = new C7786c();
                    f30731a = c7786c;
                }
            }
        }
        return c7786c;
    }

    /* renamed from: f */
    private void m174f(C7807q c7807q, Object obj, Throwable th) {
        if (!(obj instanceof C7803n)) {
            if (this.f30744n) {
                throw new C7791e("Invoking subscriber failed", th);
            }
            if (this.f30745o) {
                AbstractC7793g abstractC7793g = this.f30751u;
                Level level = Level.SEVERE;
                abstractC7793g.mo132b(level, "Could not dispatch event: " + obj.getClass() + " to subscribing class " + c7807q.f30809a.getClass(), th);
            }
            if (!this.f30747q) {
                return;
            }
            m168l(new C7803n(this, th, obj, c7807q.f30809a));
        } else if (!this.f30745o) {
        } else {
            AbstractC7793g abstractC7793g2 = this.f30751u;
            Level level2 = Level.SEVERE;
            abstractC7793g2.mo132b(level2, "SubscriberExceptionEvent subscriber " + c7807q.f30809a.getClass() + " threw an exception", th);
            C7803n c7803n = (C7803n) obj;
            AbstractC7793g abstractC7793g3 = this.f30751u;
            abstractC7793g3.mo132b(level2, "Initial event " + c7803n.f30788c + " caused exception in " + c7803n.f30789d, c7803n.f30787b);
        }
    }

    /* renamed from: i */
    private boolean m171i() {
        AbstractC7796h abstractC7796h = this.f30738h;
        return abstractC7796h == null || abstractC7796h.mo153b();
    }

    /* renamed from: k */
    private static List<Class<?>> m169k(Class<?> cls) {
        List<Class<?>> list;
        Map<Class<?>, List<Class<?>>> map = f30733c;
        synchronized (map) {
            list = map.get(cls);
            if (list == null) {
                list = new ArrayList<>();
                for (Class<?> cls2 = cls; cls2 != null; cls2 = cls2.getSuperclass()) {
                    list.add(cls2);
                    m179a(list, cls2.getInterfaces());
                }
                f30733c.put(cls, list);
            }
        }
        return list;
    }

    /* renamed from: m */
    private void m167m(Object obj, C7789c c7789c) {
        boolean m166n;
        Class<?> cls = obj.getClass();
        if (this.f30749s) {
            List<Class<?>> m169k = m169k(cls);
            int size = m169k.size();
            m166n = false;
            for (int i = 0; i < size; i++) {
                m166n |= m166n(obj, c7789c, m169k.get(i));
            }
        } else {
            m166n = m166n(obj, c7789c, cls);
        }
        if (!m166n) {
            if (this.f30746p) {
                AbstractC7793g abstractC7793g = this.f30751u;
                Level level = Level.FINE;
                abstractC7793g.mo133a(level, "No subscribers registered for event " + cls);
            }
            if (!this.f30748r || cls == C7798i.class || cls == C7803n.class) {
                return;
            }
            m168l(new C7798i(this, obj));
        }
    }

    /* renamed from: n */
    private boolean m166n(Object obj, C7789c c7789c, Class<?> cls) {
        CopyOnWriteArrayList<C7807q> copyOnWriteArrayList;
        synchronized (this) {
            copyOnWriteArrayList = this.f30734d.get(cls);
        }
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        Iterator<C7807q> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            C7807q next = it.next();
            c7789c.f30758e = obj;
            c7789c.f30757d = next;
            try {
                m165o(next, obj, c7789c.f30756c);
                if (c7789c.f30759f) {
                    return true;
                }
            } finally {
                c7789c.f30758e = null;
                c7789c.f30757d = null;
                c7789c.f30759f = false;
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0046, code lost:
        if (r5 != null) goto L21;
     */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m165o(C7807q c7807q, Object obj, boolean z) {
        AbstractC7801l abstractC7801l;
        int i = C7788b.f30753a[c7807q.f30810b.f30791b.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    abstractC7801l = this.f30739i;
                } else if (i != 4) {
                    if (i == 5) {
                        this.f30741k.mo147a(c7807q, obj);
                        return;
                    }
                    throw new IllegalStateException("Unknown thread mode: " + c7807q.f30810b.f30791b);
                } else if (z) {
                    this.f30740j.mo147a(c7807q, obj);
                    return;
                }
            } else if (!z) {
                abstractC7801l = this.f30739i;
                abstractC7801l.mo147a(c7807q, obj);
                return;
            }
        }
        m172h(c7807q, obj);
    }

    /* renamed from: q */
    private void m163q(Object obj, C7804o c7804o) {
        Class<?> cls = c7804o.f30792c;
        C7807q c7807q = new C7807q(obj, c7804o);
        CopyOnWriteArrayList<C7807q> copyOnWriteArrayList = this.f30734d.get(cls);
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            this.f30734d.put(cls, copyOnWriteArrayList);
        } else if (copyOnWriteArrayList.contains(c7807q)) {
            throw new C7791e("Subscriber " + obj.getClass() + " already registered to event " + cls);
        }
        int size = copyOnWriteArrayList.size();
        for (int i = 0; i <= size; i++) {
            if (i == size || c7804o.f30793d > copyOnWriteArrayList.get(i).f30810b.f30793d) {
                copyOnWriteArrayList.add(i, c7807q);
                break;
            }
        }
        List<Class<?>> list = this.f30735e.get(obj);
        if (list == null) {
            list = new ArrayList<>();
            this.f30735e.put(obj, list);
        }
        list.add(cls);
        if (c7804o.f30794e) {
            if (!this.f30749s) {
                m178b(c7807q, this.f30736f.get(cls));
                return;
            }
            for (Map.Entry<Class<?>, Object> entry : this.f30736f.entrySet()) {
                if (cls.isAssignableFrom(entry.getKey())) {
                    m178b(c7807q, entry.getValue());
                }
            }
        }
    }

    /* renamed from: s */
    private void m161s(Object obj, Class<?> cls) {
        CopyOnWriteArrayList<C7807q> copyOnWriteArrayList = this.f30734d.get(cls);
        if (copyOnWriteArrayList != null) {
            int size = copyOnWriteArrayList.size();
            int i = 0;
            while (i < size) {
                C7807q c7807q = copyOnWriteArrayList.get(i);
                if (c7807q.f30809a == obj) {
                    c7807q.f30811c = false;
                    copyOnWriteArrayList.remove(i);
                    i--;
                    size--;
                }
                i++;
            }
        }
    }

    /* renamed from: d */
    public ExecutorService m176d() {
        return this.f30743m;
    }

    /* renamed from: e */
    public AbstractC7793g m175e() {
        return this.f30751u;
    }

    /* renamed from: g */
    public void m173g(C7799j c7799j) {
        Object obj = c7799j.f30781b;
        C7807q c7807q = c7799j.f30782c;
        C7799j.m151b(c7799j);
        if (c7807q.f30811c) {
            m172h(c7807q, obj);
        }
    }

    /* renamed from: h */
    void m172h(C7807q c7807q, Object obj) {
        try {
            c7807q.f30810b.f30790a.invoke(c7807q.f30809a, obj);
        } catch (IllegalAccessException e) {
            throw new IllegalStateException("Unexpected exception", e);
        } catch (InvocationTargetException e2) {
            m174f(c7807q, obj, e2.getCause());
        }
    }

    /* renamed from: j */
    public synchronized boolean m170j(Object obj) {
        return this.f30735e.containsKey(obj);
    }

    /* renamed from: l */
    public void m168l(Object obj) {
        C7789c c7789c = this.f30737g.get();
        List<Object> list = c7789c.f30754a;
        list.add(obj);
        if (!c7789c.f30755b) {
            c7789c.f30756c = m171i();
            c7789c.f30755b = true;
            if (c7789c.f30759f) {
                throw new C7791e("Internal error. Abort state was not reset");
            }
            while (true) {
                try {
                    if (list.isEmpty()) {
                        return;
                    }
                    m167m(list.remove(0), c7789c);
                } finally {
                    c7789c.f30755b = false;
                    c7789c.f30756c = false;
                }
            }
        }
    }

    /* renamed from: p */
    public void m164p(Object obj) {
        List<C7804o> m145a = this.f30742l.m145a(obj.getClass());
        synchronized (this) {
            for (C7804o c7804o : m145a) {
                m163q(obj, c7804o);
            }
        }
    }

    /* renamed from: r */
    public synchronized void m162r(Object obj) {
        List<Class<?>> list = this.f30735e.get(obj);
        if (list != null) {
            for (Class<?> cls : list) {
                m161s(obj, cls);
            }
            this.f30735e.remove(obj);
        } else {
            AbstractC7793g abstractC7793g = this.f30751u;
            Level level = Level.WARNING;
            abstractC7793g.mo133a(level, "Subscriber to unregister was not registered before: " + obj.getClass());
        }
    }

    public String toString() {
        return "EventBus[indexCount=" + this.f30750t + ", eventInheritance=" + this.f30749s + "]";
    }
}

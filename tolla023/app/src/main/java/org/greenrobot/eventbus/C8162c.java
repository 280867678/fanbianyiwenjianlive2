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
import org.greenrobot.eventbus.p485s.AbstractC8186b;

/* renamed from: org.greenrobot.eventbus.c */
/* loaded from: classes2.dex */
public class C8162c {

    /* renamed from: a */
    static volatile C8162c f31629a;

    /* renamed from: b */
    private static final C8166d f31630b = new C8166d();

    /* renamed from: c */
    private static final Map<Class<?>, List<Class<?>>> f31631c = new HashMap();

    /* renamed from: d */
    private final Map<Class<?>, CopyOnWriteArrayList<C8183q>> f31632d;

    /* renamed from: e */
    private final Map<Object, List<Class<?>>> f31633e;

    /* renamed from: f */
    private final Map<Class<?>, Object> f31634f;

    /* renamed from: g */
    private final ThreadLocal<C8165c> f31635g;

    /* renamed from: h */
    private final AbstractC8172h f31636h;

    /* renamed from: i */
    private final AbstractC8177l f31637i;

    /* renamed from: j */
    private final RunnableC8161b f31638j;

    /* renamed from: k */
    private final RunnableC8160a f31639k;

    /* renamed from: l */
    private final C8181p f31640l;

    /* renamed from: m */
    private final ExecutorService f31641m;

    /* renamed from: n */
    private final boolean f31642n;

    /* renamed from: o */
    private final boolean f31643o;

    /* renamed from: p */
    private final boolean f31644p;

    /* renamed from: q */
    private final boolean f31645q;

    /* renamed from: r */
    private final boolean f31646r;

    /* renamed from: s */
    private final boolean f31647s;

    /* renamed from: t */
    private final int f31648t;

    /* renamed from: u */
    private final AbstractC8169g f31649u;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: org.greenrobot.eventbus.c$a */
    /* loaded from: classes2.dex */
    public class C8163a extends ThreadLocal<C8165c> {
        C8163a() {
            C8162c.this = r1;
        }

        @Override // java.lang.ThreadLocal
        /* renamed from: a */
        public C8165c initialValue() {
            return new C8165c();
        }
    }

    /* renamed from: org.greenrobot.eventbus.c$b */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class C8164b {

        /* renamed from: a */
        static final /* synthetic */ int[] f31651a;

        static {
            int[] iArr = new int[ThreadMode.values().length];
            f31651a = iArr;
            try {
                iArr[ThreadMode.POSTING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f31651a[ThreadMode.MAIN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f31651a[ThreadMode.MAIN_ORDERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f31651a[ThreadMode.BACKGROUND.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f31651a[ThreadMode.ASYNC.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: org.greenrobot.eventbus.c$c */
    /* loaded from: classes2.dex */
    public static final class C8165c {

        /* renamed from: a */
        final List<Object> f31652a = new ArrayList();

        /* renamed from: b */
        boolean f31653b;

        /* renamed from: c */
        boolean f31654c;

        /* renamed from: d */
        C8183q f31655d;

        /* renamed from: e */
        Object f31656e;

        /* renamed from: f */
        boolean f31657f;

        C8165c() {
        }
    }

    public C8162c() {
        this(f31630b);
    }

    C8162c(C8166d c8166d) {
        this.f31635g = new C8163a();
        this.f31649u = c8166d.m158b();
        this.f31632d = new HashMap();
        this.f31633e = new HashMap();
        this.f31634f = new ConcurrentHashMap();
        AbstractC8172h m157c = c8166d.m157c();
        this.f31636h = m157c;
        this.f31637i = m157c != null ? m157c.mo154a(this) : null;
        this.f31638j = new RunnableC8161b(this);
        this.f31639k = new RunnableC8160a(this);
        List<AbstractC8186b> list = c8166d.f31668k;
        this.f31648t = list != null ? list.size() : 0;
        this.f31640l = new C8181p(c8166d.f31668k, c8166d.f31666i, c8166d.f31665h);
        this.f31643o = c8166d.f31659b;
        this.f31644p = c8166d.f31660c;
        this.f31645q = c8166d.f31661d;
        this.f31646r = c8166d.f31662e;
        this.f31642n = c8166d.f31663f;
        this.f31647s = c8166d.f31664g;
        this.f31641m = c8166d.f31667j;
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
    private void m178b(C8183q c8183q, Object obj) {
        if (obj != null) {
            m165o(c8183q, obj, m171i());
        }
    }

    /* renamed from: c */
    public static C8162c m177c() {
        C8162c c8162c = f31629a;
        if (c8162c == null) {
            synchronized (C8162c.class) {
                c8162c = f31629a;
                if (c8162c == null) {
                    c8162c = new C8162c();
                    f31629a = c8162c;
                }
            }
        }
        return c8162c;
    }

    /* renamed from: f */
    private void m174f(C8183q c8183q, Object obj, Throwable th) {
        if (!(obj instanceof C8179n)) {
            if (this.f31642n) {
                throw new C8167e("Invoking subscriber failed", th);
            }
            if (this.f31643o) {
                AbstractC8169g abstractC8169g = this.f31649u;
                Level level = Level.SEVERE;
                abstractC8169g.mo132b(level, "Could not dispatch event: " + obj.getClass() + " to subscribing class " + c8183q.f31707a.getClass(), th);
            }
            if (!this.f31645q) {
                return;
            }
            m168l(new C8179n(this, th, obj, c8183q.f31707a));
        } else if (!this.f31643o) {
        } else {
            AbstractC8169g abstractC8169g2 = this.f31649u;
            Level level2 = Level.SEVERE;
            abstractC8169g2.mo132b(level2, "SubscriberExceptionEvent subscriber " + c8183q.f31707a.getClass() + " threw an exception", th);
            C8179n c8179n = (C8179n) obj;
            AbstractC8169g abstractC8169g3 = this.f31649u;
            abstractC8169g3.mo132b(level2, "Initial event " + c8179n.f31686c + " caused exception in " + c8179n.f31687d, c8179n.f31685b);
        }
    }

    /* renamed from: i */
    private boolean m171i() {
        AbstractC8172h abstractC8172h = this.f31636h;
        return abstractC8172h == null || abstractC8172h.mo153b();
    }

    /* renamed from: k */
    private static List<Class<?>> m169k(Class<?> cls) {
        List<Class<?>> list;
        Map<Class<?>, List<Class<?>>> map = f31631c;
        synchronized (map) {
            list = map.get(cls);
            if (list == null) {
                list = new ArrayList<>();
                for (Class<?> cls2 = cls; cls2 != null; cls2 = cls2.getSuperclass()) {
                    list.add(cls2);
                    m179a(list, cls2.getInterfaces());
                }
                f31631c.put(cls, list);
            }
        }
        return list;
    }

    /* renamed from: m */
    private void m167m(Object obj, C8165c c8165c) {
        boolean m166n;
        Class<?> cls = obj.getClass();
        if (this.f31647s) {
            List<Class<?>> m169k = m169k(cls);
            int size = m169k.size();
            m166n = false;
            for (int i = 0; i < size; i++) {
                m166n |= m166n(obj, c8165c, m169k.get(i));
            }
        } else {
            m166n = m166n(obj, c8165c, cls);
        }
        if (!m166n) {
            if (this.f31644p) {
                AbstractC8169g abstractC8169g = this.f31649u;
                Level level = Level.FINE;
                abstractC8169g.mo133a(level, "No subscribers registered for event " + cls);
            }
            if (!this.f31646r || cls == C8174i.class || cls == C8179n.class) {
                return;
            }
            m168l(new C8174i(this, obj));
        }
    }

    /* renamed from: n */
    private boolean m166n(Object obj, C8165c c8165c, Class<?> cls) {
        CopyOnWriteArrayList<C8183q> copyOnWriteArrayList;
        synchronized (this) {
            copyOnWriteArrayList = this.f31632d.get(cls);
        }
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        Iterator<C8183q> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            C8183q next = it.next();
            c8165c.f31656e = obj;
            c8165c.f31655d = next;
            try {
                m165o(next, obj, c8165c.f31654c);
                if (c8165c.f31657f) {
                    return true;
                }
            } finally {
                c8165c.f31656e = null;
                c8165c.f31655d = null;
                c8165c.f31657f = false;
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
    private void m165o(C8183q c8183q, Object obj, boolean z) {
        AbstractC8177l abstractC8177l;
        int i = C8164b.f31651a[c8183q.f31708b.f31689b.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    abstractC8177l = this.f31637i;
                } else if (i != 4) {
                    if (i == 5) {
                        this.f31639k.mo147a(c8183q, obj);
                        return;
                    }
                    throw new IllegalStateException("Unknown thread mode: " + c8183q.f31708b.f31689b);
                } else if (z) {
                    this.f31638j.mo147a(c8183q, obj);
                    return;
                }
            } else if (!z) {
                abstractC8177l = this.f31637i;
                abstractC8177l.mo147a(c8183q, obj);
                return;
            }
        }
        m172h(c8183q, obj);
    }

    /* renamed from: q */
    private void m163q(Object obj, C8180o c8180o) {
        Class<?> cls = c8180o.f31690c;
        C8183q c8183q = new C8183q(obj, c8180o);
        CopyOnWriteArrayList<C8183q> copyOnWriteArrayList = this.f31632d.get(cls);
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            this.f31632d.put(cls, copyOnWriteArrayList);
        } else if (copyOnWriteArrayList.contains(c8183q)) {
            throw new C8167e("Subscriber " + obj.getClass() + " already registered to event " + cls);
        }
        int size = copyOnWriteArrayList.size();
        for (int i = 0; i <= size; i++) {
            if (i == size || c8180o.f31691d > copyOnWriteArrayList.get(i).f31708b.f31691d) {
                copyOnWriteArrayList.add(i, c8183q);
                break;
            }
        }
        List<Class<?>> list = this.f31633e.get(obj);
        if (list == null) {
            list = new ArrayList<>();
            this.f31633e.put(obj, list);
        }
        list.add(cls);
        if (c8180o.f31692e) {
            if (!this.f31647s) {
                m178b(c8183q, this.f31634f.get(cls));
                return;
            }
            for (Map.Entry<Class<?>, Object> entry : this.f31634f.entrySet()) {
                if (cls.isAssignableFrom(entry.getKey())) {
                    m178b(c8183q, entry.getValue());
                }
            }
        }
    }

    /* renamed from: s */
    private void m161s(Object obj, Class<?> cls) {
        CopyOnWriteArrayList<C8183q> copyOnWriteArrayList = this.f31632d.get(cls);
        if (copyOnWriteArrayList != null) {
            int size = copyOnWriteArrayList.size();
            int i = 0;
            while (i < size) {
                C8183q c8183q = copyOnWriteArrayList.get(i);
                if (c8183q.f31707a == obj) {
                    c8183q.f31709c = false;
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
        return this.f31641m;
    }

    /* renamed from: e */
    public AbstractC8169g m175e() {
        return this.f31649u;
    }

    /* renamed from: g */
    public void m173g(C8175j c8175j) {
        Object obj = c8175j.f31679b;
        C8183q c8183q = c8175j.f31680c;
        C8175j.m151b(c8175j);
        if (c8183q.f31709c) {
            m172h(c8183q, obj);
        }
    }

    /* renamed from: h */
    void m172h(C8183q c8183q, Object obj) {
        try {
            c8183q.f31708b.f31688a.invoke(c8183q.f31707a, obj);
        } catch (IllegalAccessException e) {
            throw new IllegalStateException("Unexpected exception", e);
        } catch (InvocationTargetException e2) {
            m174f(c8183q, obj, e2.getCause());
        }
    }

    /* renamed from: j */
    public synchronized boolean m170j(Object obj) {
        return this.f31633e.containsKey(obj);
    }

    /* renamed from: l */
    public void m168l(Object obj) {
        C8165c c8165c = this.f31635g.get();
        List<Object> list = c8165c.f31652a;
        list.add(obj);
        if (!c8165c.f31653b) {
            c8165c.f31654c = m171i();
            c8165c.f31653b = true;
            if (c8165c.f31657f) {
                throw new C8167e("Internal error. Abort state was not reset");
            }
            while (true) {
                try {
                    if (list.isEmpty()) {
                        return;
                    }
                    m167m(list.remove(0), c8165c);
                } finally {
                    c8165c.f31653b = false;
                    c8165c.f31654c = false;
                }
            }
        }
    }

    /* renamed from: p */
    public void m164p(Object obj) {
        List<C8180o> m145a = this.f31640l.m145a(obj.getClass());
        synchronized (this) {
            for (C8180o c8180o : m145a) {
                m163q(obj, c8180o);
            }
        }
    }

    /* renamed from: r */
    public synchronized void m162r(Object obj) {
        List<Class<?>> list = this.f31633e.get(obj);
        if (list != null) {
            for (Class<?> cls : list) {
                m161s(obj, cls);
            }
            this.f31633e.remove(obj);
        } else {
            AbstractC8169g abstractC8169g = this.f31649u;
            Level level = Level.WARNING;
            abstractC8169g.mo133a(level, "Subscriber to unregister was not registered before: " + obj.getClass());
        }
    }

    public String toString() {
        return "EventBus[indexCount=" + this.f31648t + ", eventInheritance=" + this.f31647s + "]";
    }
}

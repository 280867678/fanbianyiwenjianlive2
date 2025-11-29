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
import org.greenrobot.eventbus.p480s.AbstractC7783b;

/* renamed from: org.greenrobot.eventbus.c */
/* loaded from: classes2.dex */
public class C7759c {

    /* renamed from: a */
    static volatile C7759c f27882a;

    /* renamed from: b */
    private static final C7763d f27883b = new C7763d();

    /* renamed from: c */
    private static final Map<Class<?>, List<Class<?>>> f27884c = new HashMap();

    /* renamed from: d */
    private final Map<Class<?>, CopyOnWriteArrayList<C7780q>> f27885d;

    /* renamed from: e */
    private final Map<Object, List<Class<?>>> f27886e;

    /* renamed from: f */
    private final Map<Class<?>, Object> f27887f;

    /* renamed from: g */
    private final ThreadLocal<C7762c> f27888g;

    /* renamed from: h */
    private final AbstractC7769h f27889h;

    /* renamed from: i */
    private final AbstractC7774l f27890i;

    /* renamed from: j */
    private final RunnableC7758b f27891j;

    /* renamed from: k */
    private final RunnableC7757a f27892k;

    /* renamed from: l */
    private final C7778p f27893l;

    /* renamed from: m */
    private final ExecutorService f27894m;

    /* renamed from: n */
    private final boolean f27895n;

    /* renamed from: o */
    private final boolean f27896o;

    /* renamed from: p */
    private final boolean f27897p;

    /* renamed from: q */
    private final boolean f27898q;

    /* renamed from: r */
    private final boolean f27899r;

    /* renamed from: s */
    private final boolean f27900s;

    /* renamed from: t */
    private final int f27901t;

    /* renamed from: u */
    private final AbstractC7766g f27902u;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: org.greenrobot.eventbus.c$a */
    /* loaded from: classes2.dex */
    public class C7760a extends ThreadLocal<C7762c> {
        C7760a() {
            C7759c.this = r1;
        }

        @Override // java.lang.ThreadLocal
        /* renamed from: a */
        public C7762c initialValue() {
            return new C7762c();
        }
    }

    /* renamed from: org.greenrobot.eventbus.c$b */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class C7761b {

        /* renamed from: a */
        static final /* synthetic */ int[] f27904a;

        static {
            int[] iArr = new int[ThreadMode.values().length];
            f27904a = iArr;
            try {
                iArr[ThreadMode.POSTING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f27904a[ThreadMode.MAIN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f27904a[ThreadMode.MAIN_ORDERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f27904a[ThreadMode.BACKGROUND.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f27904a[ThreadMode.ASYNC.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: org.greenrobot.eventbus.c$c */
    /* loaded from: classes2.dex */
    public static final class C7762c {

        /* renamed from: a */
        final List<Object> f27905a = new ArrayList();

        /* renamed from: b */
        boolean f27906b;

        /* renamed from: c */
        boolean f27907c;

        /* renamed from: d */
        C7780q f27908d;

        /* renamed from: e */
        Object f27909e;

        /* renamed from: f */
        boolean f27910f;

        C7762c() {
        }
    }

    public C7759c() {
        this(f27883b);
    }

    C7759c(C7763d c7763d) {
        this.f27888g = new C7760a();
        this.f27902u = c7763d.mo26431b();
        this.f27885d = new HashMap();
        this.f27886e = new HashMap();
        this.f27887f = new ConcurrentHashMap();
        AbstractC7769h mo26432c = c7763d.mo26432c();
        this.f27889h = mo26432c;
        this.f27890i = mo26432c != null ? mo26432c.mo26436a(this) : null;
        this.f27891j = new RunnableC7758b(this);
        this.f27892k = new RunnableC7757a(this);
        List<AbstractC7783b> list = c7763d.f27921k;
        this.f27901t = list != null ? list.size() : 0;
        this.f27893l = new C7778p(c7763d.f27921k, c7763d.f27919i, c7763d.f27918h);
        this.f27896o = c7763d.f27912b;
        this.f27897p = c7763d.f27913c;
        this.f27898q = c7763d.f27914d;
        this.f27899r = c7763d.f27915e;
        this.f27895n = c7763d.f27916f;
        this.f27900s = c7763d.f27917g;
        this.f27894m = c7763d.f27920j;
    }

    /* renamed from: a */
    static void m32681a(List<Class<?>> list, Class<?>[] clsArr) {
        for (Class<?> cls : clsArr) {
            if (!list.contains(cls)) {
                list.add(cls);
                m32681a(list, cls.getInterfaces());
            }
        }
    }

    /* renamed from: b */
    private void m32682b(C7780q c7780q, Object obj) {
        if (obj != null) {
            m32689o(c7780q, obj, m32685i());
        }
    }

    /* renamed from: c */
    public static C7759c m32683c() {
        C7759c c7759c = f27882a;
        if (c7759c == null) {
            synchronized (C7759c.class) {
                c7759c = f27882a;
                if (c7759c == null) {
                    c7759c = new C7759c();
                    f27882a = c7759c;
                }
            }
        }
        return c7759c;
    }

    /* renamed from: f */
    private void m32684f(C7780q c7780q, Object obj, Throwable th) {
        if (!(obj instanceof C7776n)) {
            if (this.f27895n) {
                throw new C7764e("Invoking subscriber failed", th);
            }
            if (this.f27896o) {
                AbstractC7766g abstractC7766g = this.f27902u;
                Level level = Level.SEVERE;
                abstractC7766g.mo26435b(level, "Could not dispatch event: " + obj.getClass() + " to subscribing class " + c7780q.f27960a.getClass(), th);
            }
            if (!this.f27898q) {
                return;
            }
            mo26425l(new C7776n(this, th, obj, c7780q.f27960a));
        } else if (!this.f27896o) {
        } else {
            AbstractC7766g abstractC7766g2 = this.f27902u;
            Level level2 = Level.SEVERE;
            abstractC7766g2.mo26435b(level2, "SubscriberExceptionEvent subscriber " + c7780q.f27960a.getClass() + " threw an exception", th);
            C7776n c7776n = (C7776n) obj;
            AbstractC7766g abstractC7766g3 = this.f27902u;
            abstractC7766g3.mo26435b(level2, "Initial event " + c7776n.f27939c + " caused exception in " + c7776n.f27940d, c7776n.f27938b);
        }
    }

    /* renamed from: i */
    private boolean m32685i() {
        AbstractC7769h abstractC7769h = this.f27889h;
        return abstractC7769h == null || abstractC7769h.mo26437b();
    }

    /* renamed from: k */
    private static List<Class<?>> m32686k(Class<?> cls) {
        List<Class<?>> list;
        Map<Class<?>, List<Class<?>>> map = f27884c;
        synchronized (map) {
            list = map.get(cls);
            if (list == null) {
                list = new ArrayList<>();
                for (Class<?> cls2 = cls; cls2 != null; cls2 = cls2.getSuperclass()) {
                    list.add(cls2);
                    m32681a(list, cls2.getInterfaces());
                }
                f27884c.put(cls, list);
            }
        }
        return list;
    }

    /* renamed from: m */
    private void m32687m(Object obj, C7762c c7762c) {
        boolean m32688n;
        Class<?> cls = obj.getClass();
        if (this.f27900s) {
            List<Class<?>> m32686k = m32686k(cls);
            int size = m32686k.size();
            m32688n = false;
            for (int i = 0; i < size; i++) {
                m32688n |= m32688n(obj, c7762c, m32686k.get(i));
            }
        } else {
            m32688n = m32688n(obj, c7762c, cls);
        }
        if (!m32688n) {
            if (this.f27897p) {
                AbstractC7766g abstractC7766g = this.f27902u;
                Level level = Level.FINE;
                abstractC7766g.mo26434a(level, "No subscribers registered for event " + cls);
            }
            if (!this.f27899r || cls == C7771i.class || cls == C7776n.class) {
                return;
            }
            mo26425l(new C7771i(this, obj));
        }
    }

    /* renamed from: n */
    private boolean m32688n(Object obj, C7762c c7762c, Class<?> cls) {
        CopyOnWriteArrayList<C7780q> copyOnWriteArrayList;
        synchronized (this) {
            copyOnWriteArrayList = this.f27885d.get(cls);
        }
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        Iterator<C7780q> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            C7780q next = it.next();
            c7762c.f27909e = obj;
            c7762c.f27908d = next;
            try {
                m32689o(next, obj, c7762c.f27907c);
                if (c7762c.f27910f) {
                    return true;
                }
            } finally {
                c7762c.f27909e = null;
                c7762c.f27908d = null;
                c7762c.f27910f = false;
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
    private void m32689o(C7780q c7780q, Object obj, boolean z) {
        AbstractC7774l abstractC7774l;
        int i = C7761b.f27904a[c7780q.f27961b.f27942b.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    abstractC7774l = this.f27890i;
                } else if (i != 4) {
                    if (i == 5) {
                        this.f27892k.mo26417a(c7780q, obj);
                        return;
                    }
                    throw new IllegalStateException("Unknown thread mode: " + c7780q.f27961b.f27942b);
                } else if (z) {
                    this.f27891j.mo26417a(c7780q, obj);
                    return;
                }
            } else if (!z) {
                abstractC7774l = this.f27890i;
                abstractC7774l.mo26417a(c7780q, obj);
                return;
            }
        }
        mo26423h(c7780q, obj);
    }

    /* renamed from: q */
    private void m32690q(Object obj, C7777o c7777o) {
        Class<?> cls = c7777o.f27943c;
        C7780q c7780q = new C7780q(obj, c7777o);
        CopyOnWriteArrayList<C7780q> copyOnWriteArrayList = this.f27885d.get(cls);
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            this.f27885d.put(cls, copyOnWriteArrayList);
        } else if (copyOnWriteArrayList.contains(c7780q)) {
            throw new C7764e("Subscriber " + obj.getClass() + " already registered to event " + cls);
        }
        int size = copyOnWriteArrayList.size();
        for (int i = 0; i <= size; i++) {
            if (i == size || c7777o.f27944d > copyOnWriteArrayList.get(i).f27961b.f27944d) {
                copyOnWriteArrayList.add(i, c7780q);
                break;
            }
        }
        List<Class<?>> list = this.f27886e.get(obj);
        if (list == null) {
            list = new ArrayList<>();
            this.f27886e.put(obj, list);
        }
        list.add(cls);
        if (c7777o.f27945e) {
            if (!this.f27900s) {
                m32682b(c7780q, this.f27887f.get(cls));
                return;
            }
            for (Map.Entry<Class<?>, Object> entry : this.f27887f.entrySet()) {
                if (cls.isAssignableFrom(entry.getKey())) {
                    m32682b(c7780q, entry.getValue());
                }
            }
        }
    }

    /* renamed from: s */
    private void m32691s(Object obj, Class<?> cls) {
        CopyOnWriteArrayList<C7780q> copyOnWriteArrayList = this.f27885d.get(cls);
        if (copyOnWriteArrayList != null) {
            int size = copyOnWriteArrayList.size();
            int i = 0;
            while (i < size) {
                C7780q c7780q = copyOnWriteArrayList.get(i);
                if (c7780q.f27960a == obj) {
                    c7780q.f27962c = false;
                    copyOnWriteArrayList.remove(i);
                    i--;
                    size--;
                }
                i++;
            }
        }
    }

    /* renamed from: d */
    public ExecutorService mo26420d() {
        return this.f27894m;
    }

    /* renamed from: e */
    public AbstractC7766g mo26421e() {
        return this.f27902u;
    }

    /* renamed from: g */
    public void mo26422g(C7772j c7772j) {
        Object obj = c7772j.f27932b;
        C7780q c7780q = c7772j.f27933c;
        C7772j.m32716b(c7772j);
        if (c7780q.f27962c) {
            mo26423h(c7780q, obj);
        }
    }

    /* renamed from: h */
    void mo26423h(C7780q c7780q, Object obj) {
        try {
            c7780q.f27961b.f27941a.invoke(c7780q.f27960a, obj);
        } catch (IllegalAccessException e) {
            throw new IllegalStateException("Unexpected exception", e);
        } catch (InvocationTargetException e2) {
            m32684f(c7780q, obj, e2.getCause());
        }
    }

    /* renamed from: j */
    public synchronized boolean mo26424j(Object obj) {
        return this.f27886e.containsKey(obj);
    }

    /* renamed from: l */
    public void mo26425l(Object obj) {
        C7762c c7762c = this.f27888g.get();
        List<Object> list = c7762c.f27905a;
        list.add(obj);
        if (!c7762c.f27906b) {
            c7762c.f27907c = m32685i();
            c7762c.f27906b = true;
            if (c7762c.f27910f) {
                throw new C7764e("Internal error. Abort state was not reset");
            }
            while (true) {
                try {
                    if (list.isEmpty()) {
                        return;
                    }
                    m32687m(list.remove(0), c7762c);
                } finally {
                    c7762c.f27906b = false;
                    c7762c.f27907c = false;
                }
            }
        }
    }

    /* renamed from: p */
    public void mo26426p(Object obj) {
        List<C7777o> mo26446a = this.f27893l.mo26446a(obj.getClass());
        synchronized (this) {
            for (C7777o c7777o : mo26446a) {
                m32690q(obj, c7777o);
            }
        }
    }

    /* renamed from: r */
    public synchronized void mo26427r(Object obj) {
        List<Class<?>> list = this.f27886e.get(obj);
        if (list != null) {
            for (Class<?> cls : list) {
                m32691s(obj, cls);
            }
            this.f27886e.remove(obj);
        } else {
            AbstractC7766g abstractC7766g = this.f27902u;
            Level level = Level.WARNING;
            abstractC7766g.mo26434a(level, "Subscriber to unregister was not registered before: " + obj.getClass());
        }
    }

    public String toString() {
        return "EventBus[indexCount=" + this.f27901t + ", eventInheritance=" + this.f27900s + "]";
    }
}

package org1.greenrobot.eventbus;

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
import org1.greenrobot.eventbus.p526r.SubscriberInfoIndex;

/* renamed from: h.a.a.c */
/* loaded from: classes2.dex */
public class EventBus {

    /* renamed from: s */
    public static volatile EventBus f20925s;

    /* renamed from: t */
    public static final EventBusBuilder f20926t = new EventBusBuilder();

    /* renamed from: u */
    public static final Map<Class<?>, List<Class<?>>> f20927u = new HashMap();

    /* renamed from: a */
    public final Map<Class<?>, CopyOnWriteArrayList<Subscription>> f20928a;

    /* renamed from: b */
    public final Map<Object, List<Class<?>>> f20929b;

    /* renamed from: c */
    public final Map<Class<?>, Object> f20930c;

    /* renamed from: d */
    public final ThreadLocal<C6262c> f20931d;

    /* renamed from: e */
    public final MainThreadSupport f20932e;

    /* renamed from: f */
    public final Poster f20933f;

    /* renamed from: g */
    public final BackgroundPoster f20934g;

    /* renamed from: h */
    public final AsyncPoster f20935h;

    /* renamed from: i */
    public final SubscriberMethodFinder f20936i;

    /* renamed from: j */
    public final ExecutorService f20937j;

    /* renamed from: k */
    public final boolean f20938k;

    /* renamed from: l */
    public final boolean f20939l;

    /* renamed from: m */
    public final boolean f20940m;

    /* renamed from: n */
    public final boolean f20941n;

    /* renamed from: o */
    public final boolean f20942o;

    /* renamed from: p */
    public final boolean f20943p;

    /* renamed from: q */
    public final int f20944q;

    /* renamed from: r */
    public final Logger f20945r;

    /* compiled from: EventBus.java */
    /* renamed from: h.a.a.c$a */
    /* loaded from: classes2.dex */
    public class C6260a extends ThreadLocal<C6262c> {
        public C6260a(EventBus cVar) {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.lang.ThreadLocal
        public C6262c initialValue() {
            return new C6262c();
        }
    }

    /* compiled from: EventBus.java */
    /* renamed from: h.a.a.c$b */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class C6261b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f20946a = new int[ThreadMode.values().length];

        static {
            try {
                f20946a[ThreadMode.POSTING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20946a[ThreadMode.MAIN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f20946a[ThreadMode.MAIN_ORDERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f20946a[ThreadMode.BACKGROUND.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f20946a[ThreadMode.ASYNC.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* compiled from: EventBus.java */
    /* renamed from: h.a.a.c$c */
    /* loaded from: classes2.dex */
    public static final class C6262c {

        /* renamed from: a */
        public final List<Object> f20947a = new ArrayList();

        /* renamed from: b */
        public boolean f20948b;

        /* renamed from: c */
        public boolean f20949c;

        /* renamed from: d */
        public Subscription f20950d;

        /* renamed from: e */
        public Object f20951e;

        /* renamed from: f */
        public boolean f20952f;
    }

    public EventBus() {
        this(f20926t);
    }

    /* renamed from: d */
    public static EventBus m309d() {
        EventBus cVar = f20925s;
        if (cVar == null) {
            synchronized (EventBus.class) {
                cVar = f20925s;
                if (cVar == null) {
                    cVar = new EventBus();
                    f20925s = cVar;
                }
            }
        }
        return cVar;
    }

    /* renamed from: a */
    public final void m317a(Object obj, SubscriberMethod nVar) {
        Class<?> cls = nVar.f20982c;
        Subscription pVar = new Subscription(obj, nVar);
        CopyOnWriteArrayList<Subscription> copyOnWriteArrayList = this.f20928a.get(cls);
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            this.f20928a.put(cls, copyOnWriteArrayList);
        } else if (copyOnWriteArrayList.contains(pVar)) {
            throw new EventBusException("Subscriber " + obj.getClass() + " already registered to event " + cls);
        }
        int size = copyOnWriteArrayList.size();
        for (int i = 0; i <= size; i++) {
            if (i == size || nVar.f20983d > copyOnWriteArrayList.get(i).f20999b.f20983d) {
                copyOnWriteArrayList.add(i, pVar);
                break;
            }
        }
        List<Class<?>> list = this.f20929b.get(obj);
        if (list == null) {
            list = new ArrayList<>();
            this.f20929b.put(obj, list);
        }
        list.add(cls);
        if (!nVar.f20984e) {
            return;
        }
        if (this.f20943p) {
            for (Map.Entry<Class<?>, Object> entry : this.f20930c.entrySet()) {
                if (cls.isAssignableFrom(entry.getKey())) {
                    m324a(pVar, entry.getValue());
                }
            }
            return;
        }
        m324a(pVar, this.f20930c.get(cls));
    }

    /* renamed from: b */
    public void m312b(Object obj) {
        synchronized (this.f20930c) {
            this.f20930c.put(obj.getClass(), obj);
        }
        m320a(obj);
    }

    /* renamed from: c */
    public void m310c(Object obj) {
        List<SubscriberMethod> a = this.f20936i.m291a(obj.getClass());
        synchronized (this) {
            for (SubscriberMethod nVar : a) {
                m317a(obj, nVar);
            }
        }
    }

    public String toString() {
        return "EventBus[indexCount=" + this.f20944q + ", eventInheritance=" + this.f20943p + "]";
    }

    public EventBus(EventBusBuilder dVar) {
        this.f20931d = new C6260a(this);
        this.f20945r = dVar.m307a();
        this.f20928a = new HashMap();
        this.f20929b = new HashMap();
        this.f20930c = new ConcurrentHashMap();
        this.f20932e = dVar.m306b();
        MainThreadSupport gVar = this.f20932e;
        this.f20933f = gVar != null ? gVar.mo301a(this) : null;
        this.f20934g = new BackgroundPoster(this);
        this.f20935h = new AsyncPoster(this);
        List<SubscriberInfoIndex> list = dVar.f20963j;
        this.f20944q = list != null ? list.size() : 0;
        this.f20936i = new SubscriberMethodFinder(dVar.f20963j, dVar.f20961h, dVar.f20960g);
        this.f20939l = dVar.f20954a;
        this.f20940m = dVar.f20955b;
        this.f20941n = dVar.f20956c;
        this.f20942o = dVar.f20957d;
        this.f20938k = dVar.f20958e;
        this.f20943p = dVar.f20959f;
        this.f20937j = dVar.f20962i;
    }

    /* renamed from: b */
    public void m313b(Subscription pVar, Object obj) {
        try {
            pVar.f20999b.f20980a.invoke(pVar.f20998a, obj);
        } catch (IllegalAccessException e) {
            throw new IllegalStateException("Unexpected exception", e);
        } catch (InvocationTargetException e2) {
            m323a(pVar, obj, e2.getCause());
        }
    }

    /* renamed from: d */
    public synchronized void m308d(Object obj) {
        List<Class<?>> list = this.f20929b.get(obj);
        if (list != null) {
            for (Class<?> cls : list) {
                m316a(obj, cls);
            }
            this.f20929b.remove(obj);
        } else {
            Logger fVar = this.f20945r;
            Level level = Level.WARNING;
            fVar.mo279a(level, "Subscriber to unregister was not registered before: " + obj.getClass());
        }
    }

    /* renamed from: c */
    public final boolean m311c() {
        MainThreadSupport gVar = this.f20932e;
        return gVar == null || gVar.mo302a();
    }

    /* renamed from: b */
    public Logger m314b() {
        return this.f20945r;
    }

    /* renamed from: a */
    public final void m324a(Subscription pVar, Object obj) {
        if (obj != null) {
            m322a(pVar, obj, m311c());
        }
    }

    /* renamed from: a */
    public final void m316a(Object obj, Class<?> cls) {
        CopyOnWriteArrayList<Subscription> copyOnWriteArrayList = this.f20928a.get(cls);
        if (copyOnWriteArrayList != null) {
            int size = copyOnWriteArrayList.size();
            int i = 0;
            while (i < size) {
                Subscription pVar = copyOnWriteArrayList.get(i);
                if (pVar.f20998a == obj) {
                    pVar.f21000c = false;
                    copyOnWriteArrayList.remove(i);
                    i--;
                    size--;
                }
                i++;
            }
        }
    }

    /* renamed from: a */
    public void m320a(Object obj) {
        C6262c cVar = this.f20931d.get();
        List<Object> list = cVar.f20947a;
        list.add(obj);
        if (!cVar.f20948b) {
            cVar.f20949c = m311c();
            cVar.f20948b = true;
            if (!cVar.f20952f) {
                while (true) {
                    try {
                        if (!list.isEmpty()) {
                            m319a(list.remove(0), cVar);
                        } else {
                            return;
                        }
                    } finally {
                        cVar.f20948b = false;
                        cVar.f20949c = false;
                    }
                }
            } else {
                throw new EventBusException("Internal error. Abort state was not reset");
            }
        }
    }

    /* renamed from: a */
    public final void m319a(Object obj, C6262c cVar) throws Error {
        boolean z;
        Class<?> cls = obj.getClass();
        if (this.f20943p) {
            List<Class<?>> a = m321a(cls);
            int size = a.size();
            z = false;
            for (int i = 0; i < size; i++) {
                z |= m318a(obj, cVar, a.get(i));
            }
        } else {
            z = m318a(obj, cVar, cls);
        }
        if (!z) {
            if (this.f20940m) {
                Logger fVar = this.f20945r;
                Level level = Level.FINE;
                fVar.mo279a(level, "No subscribers registered for event " + cls);
            }
            if (!(!this.f20942o || cls == NoSubscriberEvent.class || cls == SubscriberExceptionEvent.class)) {
                m320a(new NoSubscriberEvent(this, obj));
            }
        }
    }

    /* renamed from: a */
    public final boolean m318a(Object obj, C6262c cVar, Class<?> cls) {
        CopyOnWriteArrayList<Subscription> copyOnWriteArrayList;
        synchronized (this) {
            copyOnWriteArrayList = this.f20928a.get(cls);
        }
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        Iterator<Subscription> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            Subscription next = it.next();
            cVar.f20951e = obj;
            cVar.f20950d = next;
            try {
                m322a(next, obj, cVar.f20949c);
                if (cVar.f20952f) {
                    return true;
                }
            } finally {
                cVar.f20951e = null;
                cVar.f20950d = null;
                cVar.f20952f = false;
            }
        }
        return true;
    }

    /* renamed from: a */
    public final void m322a(Subscription pVar, Object obj, boolean z) {
        int i = C6261b.f20946a[pVar.f20999b.f20981b.ordinal()];
        if (i == 1) {
            m313b(pVar, obj);
        } else if (i != 2) {
            if (i == 3) {
                Poster kVar = this.f20933f;
                if (kVar != null) {
                    kVar.mo295a(pVar, obj);
                } else {
                    m313b(pVar, obj);
                }
            } else if (i != 4) {
                if (i == 5) {
                    this.f20935h.mo295a(pVar, obj);
                    return;
                }
                throw new IllegalStateException("Unknown thread mode: " + pVar.f20999b.f20981b);
            } else if (z) {
                this.f20934g.mo295a(pVar, obj);
            } else {
                m313b(pVar, obj);
            }
        } else if (z) {
            m313b(pVar, obj);
        } else {
            this.f20933f.mo295a(pVar, obj);
        }
    }

    /* renamed from: a */
    public static List<Class<?>> m321a(Class<?> cls) {
        List<Class<?>> list;
        synchronized (f20927u) {
            list = f20927u.get(cls);
            if (list == null) {
                list = new ArrayList<>();
                for (Class<?> cls2 = cls; cls2 != null; cls2 = cls2.getSuperclass()) {
                    list.add(cls2);
                    m315a(list, cls2.getInterfaces());
                }
                f20927u.put(cls, list);
            }
        }
        return list;
    }

    /* renamed from: a */
    public static void m315a(List<Class<?>> list, Class<?>[] clsArr) {
        for (Class<?> cls : clsArr) {
            if (!list.contains(cls)) {
                list.add(cls);
                m315a(list, cls.getInterfaces());
            }
        }
    }

    /* renamed from: a */
    public void m325a(PendingPost iVar) {
        Object obj = iVar.f20972a;
        Subscription pVar = iVar.f20973b;
        PendingPost.m300a(iVar);
        if (pVar.f21000c) {
            m313b(pVar, obj);
        }
    }

    /* renamed from: a */
    public final void m323a(Subscription pVar, Object obj, Throwable th) {
        if (obj instanceof SubscriberExceptionEvent) {
            if (this.f20939l) {
                Logger fVar = this.f20945r;
                Level level = Level.SEVERE;
                fVar.mo278a(level, "SubscriberExceptionEvent subscriber " + pVar.f20998a.getClass() + " threw an exception", th);
                SubscriberExceptionEvent mVar = (SubscriberExceptionEvent) obj;
                Logger fVar2 = this.f20945r;
                Level level2 = Level.SEVERE;
                fVar2.mo278a(level2, "Initial event " + mVar.f20978b + " caused exception in " + mVar.f20979c, mVar.f20977a);
            }
        } else if (!this.f20938k) {
            if (this.f20939l) {
                Logger fVar3 = this.f20945r;
                Level level3 = Level.SEVERE;
                fVar3.mo278a(level3, "Could not dispatch event: " + obj.getClass() + " to subscribing class " + pVar.f20998a.getClass(), th);
            }
            if (this.f20941n) {
                m320a(new SubscriberExceptionEvent(this, th, obj, pVar.f20998a));
            }
        } else {
            throw new EventBusException("Invoking subscriber failed", th);
        }
    }

    /* renamed from: a */
    public ExecutorService m326a() {
        return this.f20937j;
    }
}

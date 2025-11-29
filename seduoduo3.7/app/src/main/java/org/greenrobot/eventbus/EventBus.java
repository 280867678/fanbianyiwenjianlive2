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
import org.greenrobot.eventbus.meta.SubscriberInfoIndex;

/* loaded from: classes3.dex */
public class EventBus {

    /* renamed from: a */
    public static volatile EventBus f44231a;

    /* renamed from: b */
    public static final EventBusBuilder f44232b = new EventBusBuilder();

    /* renamed from: c */
    public static final Map<Class<?>, List<Class<?>>> f44233c = new HashMap();

    /* renamed from: d */
    public final Map<Class<?>, CopyOnWriteArrayList<Subscription>> f44234d;

    /* renamed from: e */
    public final Map<Object, List<Class<?>>> f44235e;

    /* renamed from: f */
    public final Map<Class<?>, Object> f44236f;

    /* renamed from: g */
    public final ThreadLocal<PostingThreadState> f44237g;

    /* renamed from: h */
    public final MainThreadSupport f44238h;

    /* renamed from: i */
    public final Poster f44239i;

    /* renamed from: j */
    public final BackgroundPoster f44240j;

    /* renamed from: k */
    public final AsyncPoster f44241k;

    /* renamed from: l */
    public final SubscriberMethodFinder f44242l;

    /* renamed from: m */
    public final ExecutorService f44243m;

    /* renamed from: n */
    public final boolean f44244n;

    /* renamed from: o */
    public final boolean f44245o;

    /* renamed from: p */
    public final boolean f44246p;

    /* renamed from: q */
    public final boolean f44247q;

    /* renamed from: r */
    public final boolean f44248r;

    /* renamed from: s */
    public final boolean f44249s;

    /* renamed from: t */
    public final int f44250t;

    /* renamed from: u */
    public final Logger f44251u;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: org.greenrobot.eventbus.EventBus$2 */
    /* loaded from: classes3.dex */
    public static /* synthetic */ class C53502 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f44252a = new int[ThreadMode.values().length];

        static {
            try {
                f44252a[ThreadMode.POSTING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f44252a[ThreadMode.MAIN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f44252a[ThreadMode.MAIN_ORDERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f44252a[ThreadMode.BACKGROUND.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f44252a[ThreadMode.ASYNC.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* loaded from: classes3.dex */
    interface PostCallback {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public static final class PostingThreadState {

        /* renamed from: a */
        public final List<Object> f44253a = new ArrayList();

        /* renamed from: b */
        public boolean f44254b;

        /* renamed from: c */
        public boolean f44255c;

        /* renamed from: d */
        public Subscription f44256d;

        /* renamed from: e */
        public Object f44257e;

        /* renamed from: f */
        public boolean f44258f;
    }

    public EventBus() {
        this(f44232b);
    }

    /* renamed from: a */
    public static EventBus m420a() {
        if (f44231a == null) {
            synchronized (EventBus.class) {
                if (f44231a == null) {
                    f44231a = new EventBus();
                }
            }
        }
        return f44231a;
    }

    /* renamed from: b */
    public void m407b(Object obj) {
        List<SubscriberMethod> a = this.f44242l.m385a(obj.getClass());
        synchronized (this) {
            for (SubscriberMethod subscriberMethod : a) {
                m414a(obj, subscriberMethod);
            }
        }
    }

    /* renamed from: c */
    public synchronized void m404c(Object obj) {
        List<Class<?>> list = this.f44235e.get(obj);
        if (list != null) {
            for (Class<?> cls : list) {
                m417a(obj, cls);
            }
            this.f44235e.remove(obj);
        } else {
            Logger logger = this.f44251u;
            Level level = Level.WARNING;
            logger.mo397a(level, "Subscriber to unregister was not registered before: " + obj.getClass());
        }
    }

    /* renamed from: d */
    public final boolean m403d() {
        MainThreadSupport mainThreadSupport = this.f44238h;
        if (mainThreadSupport != null) {
            return mainThreadSupport.mo395a();
        }
        return true;
    }

    public String toString() {
        return "EventBus[indexCount=" + this.f44250t + ", eventInheritance=" + this.f44249s + "]";
    }

    public EventBus(EventBusBuilder eventBusBuilder) {
        this.f44237g = new ThreadLocal<PostingThreadState>() { // from class: org.greenrobot.eventbus.EventBus.1
            @Override // java.lang.ThreadLocal
            public PostingThreadState initialValue() {
                return new PostingThreadState();
            }
        };
        this.f44251u = eventBusBuilder.m401b();
        this.f44234d = new HashMap();
        this.f44235e = new HashMap();
        this.f44236f = new ConcurrentHashMap();
        this.f44238h = eventBusBuilder.m400c();
        MainThreadSupport mainThreadSupport = this.f44238h;
        this.f44239i = mainThreadSupport != null ? mainThreadSupport.mo394a(this) : null;
        this.f44240j = new BackgroundPoster(this);
        this.f44241k = new AsyncPoster(this);
        List<SubscriberInfoIndex> list = eventBusBuilder.f44269k;
        this.f44250t = list != null ? list.size() : 0;
        this.f44242l = new SubscriberMethodFinder(eventBusBuilder.f44269k, eventBusBuilder.f44267i, eventBusBuilder.f44266h);
        this.f44245o = eventBusBuilder.f44260b;
        this.f44246p = eventBusBuilder.f44261c;
        this.f44247q = eventBusBuilder.f44262d;
        this.f44248r = eventBusBuilder.f44263e;
        this.f44244n = eventBusBuilder.f44264f;
        this.f44249s = eventBusBuilder.f44265g;
        this.f44243m = eventBusBuilder.f44268j;
    }

    /* renamed from: a */
    public final void m414a(Object obj, SubscriberMethod subscriberMethod) {
        Class<?> cls = subscriberMethod.f44294c;
        Subscription subscription = new Subscription(obj, subscriberMethod);
        CopyOnWriteArrayList<Subscription> copyOnWriteArrayList = this.f44234d.get(cls);
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            this.f44234d.put(cls, copyOnWriteArrayList);
        } else if (copyOnWriteArrayList.contains(subscription)) {
            throw new EventBusException("Subscriber " + obj.getClass() + " already registered to event " + cls);
        }
        int size = copyOnWriteArrayList.size();
        for (int i = 0; i <= size; i++) {
            if (i == size || subscriberMethod.f44295d > copyOnWriteArrayList.get(i).f44312b.f44295d) {
                copyOnWriteArrayList.add(i, subscription);
                break;
            }
        }
        List<Class<?>> list = this.f44235e.get(obj);
        if (list == null) {
            list = new ArrayList<>();
            this.f44235e.put(obj, list);
        }
        list.add(cls);
        if (!subscriberMethod.f44296e) {
            return;
        }
        if (this.f44249s) {
            for (Map.Entry<Class<?>, Object> entry : this.f44236f.entrySet()) {
                if (cls.isAssignableFrom(entry.getKey())) {
                    m411a(subscription, entry.getValue());
                }
            }
            return;
        }
        m411a(subscription, this.f44236f.get(cls));
    }

    /* renamed from: b */
    public void m406b(Subscription subscription, Object obj) {
        try {
            subscription.f44312b.f44292a.invoke(subscription.f44311a, obj);
        } catch (IllegalAccessException e) {
            throw new IllegalStateException("Unexpected exception", e);
        } catch (InvocationTargetException e2) {
            m410a(subscription, obj, e2.getCause());
        }
    }

    /* renamed from: c */
    public Logger m405c() {
        return this.f44251u;
    }

    /* renamed from: b */
    public ExecutorService m408b() {
        return this.f44243m;
    }

    /* renamed from: a */
    public final void m411a(Subscription subscription, Object obj) {
        if (obj != null) {
            m409a(subscription, obj, m403d());
        }
    }

    /* renamed from: a */
    public final void m417a(Object obj, Class<?> cls) {
        CopyOnWriteArrayList<Subscription> copyOnWriteArrayList = this.f44234d.get(cls);
        if (copyOnWriteArrayList != null) {
            int size = copyOnWriteArrayList.size();
            int i = 0;
            while (i < size) {
                Subscription subscription = copyOnWriteArrayList.get(i);
                if (subscription.f44311a == obj) {
                    subscription.f44313c = false;
                    copyOnWriteArrayList.remove(i);
                    i--;
                    size--;
                }
                i++;
            }
        }
    }

    /* renamed from: a */
    public void m418a(Object obj) {
        PostingThreadState postingThreadState = this.f44237g.get();
        List<Object> list = postingThreadState.f44253a;
        list.add(obj);
        if (!postingThreadState.f44254b) {
            postingThreadState.f44255c = m403d();
            postingThreadState.f44254b = true;
            if (!postingThreadState.f44258f) {
                while (true) {
                    try {
                        if (!list.isEmpty()) {
                            m416a(list.remove(0), postingThreadState);
                        } else {
                            return;
                        }
                    } finally {
                        postingThreadState.f44254b = false;
                        postingThreadState.f44255c = false;
                    }
                }
            } else {
                throw new EventBusException("Internal error. Abort state was not reset");
            }
        }
    }

    /* renamed from: a */
    public final void m416a(Object obj, PostingThreadState postingThreadState) throws Error {
        boolean z;
        Class<?> cls = obj.getClass();
        if (this.f44249s) {
            List<Class<?>> a = m419a(cls);
            int size = a.size();
            z = false;
            for (int i = 0; i < size; i++) {
                z |= m415a(obj, postingThreadState, a.get(i));
            }
        } else {
            z = m415a(obj, postingThreadState, cls);
        }
        if (!z) {
            if (this.f44246p) {
                Logger logger = this.f44251u;
                Level level = Level.FINE;
                logger.mo397a(level, "No subscribers registered for event " + cls);
            }
            if (!(!this.f44248r || cls == NoSubscriberEvent.class || cls == SubscriberExceptionEvent.class)) {
                m418a(new NoSubscriberEvent(this, obj));
            }
        }
    }

    /* renamed from: a */
    public final boolean m415a(Object obj, PostingThreadState postingThreadState, Class<?> cls) {
        CopyOnWriteArrayList<Subscription> copyOnWriteArrayList;
        synchronized (this) {
            copyOnWriteArrayList = this.f44234d.get(cls);
        }
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        Iterator<Subscription> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            Subscription next = it.next();
            postingThreadState.f44257e = obj;
            postingThreadState.f44256d = next;
            try {
                m409a(next, obj, postingThreadState.f44255c);
                if (postingThreadState.f44258f) {
                    return true;
                }
            } finally {
                postingThreadState.f44257e = null;
                postingThreadState.f44256d = null;
                postingThreadState.f44258f = false;
            }
        }
        return true;
    }

    /* renamed from: a */
    public final void m409a(Subscription subscription, Object obj, boolean z) {
        int i = C53502.f44252a[subscription.f44312b.f44293b.ordinal()];
        if (i == 1) {
            m406b(subscription, obj);
        } else if (i != 2) {
            if (i == 3) {
                Poster poster = this.f44239i;
                if (poster != null) {
                    poster.mo388a(subscription, obj);
                } else {
                    m406b(subscription, obj);
                }
            } else if (i != 4) {
                if (i == 5) {
                    this.f44241k.mo388a(subscription, obj);
                    return;
                }
                throw new IllegalStateException("Unknown thread mode: " + subscription.f44312b.f44293b);
            } else if (z) {
                this.f44240j.mo388a(subscription, obj);
            } else {
                m406b(subscription, obj);
            }
        } else if (z) {
            m406b(subscription, obj);
        } else {
            this.f44239i.mo388a(subscription, obj);
        }
    }

    /* renamed from: a */
    public static List<Class<?>> m419a(Class<?> cls) {
        List<Class<?>> list;
        synchronized (f44233c) {
            list = f44233c.get(cls);
            if (list == null) {
                list = new ArrayList<>();
                for (Class<?> cls2 = cls; cls2 != null; cls2 = cls2.getSuperclass()) {
                    list.add(cls2);
                    m413a(list, cls2.getInterfaces());
                }
                f44233c.put(cls, list);
            }
        }
        return list;
    }

    /* renamed from: a */
    public static void m413a(List<Class<?>> list, Class<?>[] clsArr) {
        for (Class<?> cls : clsArr) {
            if (!list.contains(cls)) {
                list.add(cls);
                m413a(list, cls.getInterfaces());
            }
        }
    }

    /* renamed from: a */
    public void m412a(PendingPost pendingPost) {
        Object obj = pendingPost.f44283b;
        Subscription subscription = pendingPost.f44284c;
        PendingPost.m393a(pendingPost);
        if (subscription.f44313c) {
            m406b(subscription, obj);
        }
    }

    /* renamed from: a */
    public final void m410a(Subscription subscription, Object obj, Throwable th) {
        if (obj instanceof SubscriberExceptionEvent) {
            if (this.f44245o) {
                Logger logger = this.f44251u;
                Level level = Level.SEVERE;
                logger.mo396a(level, "SubscriberExceptionEvent subscriber " + subscription.f44311a.getClass() + " threw an exception", th);
                SubscriberExceptionEvent subscriberExceptionEvent = (SubscriberExceptionEvent) obj;
                Logger logger2 = this.f44251u;
                Level level2 = Level.SEVERE;
                logger2.mo396a(level2, "Initial event " + subscriberExceptionEvent.f44290c + " caused exception in " + subscriberExceptionEvent.f44291d, subscriberExceptionEvent.f44289b);
            }
        } else if (!this.f44244n) {
            if (this.f44245o) {
                Logger logger3 = this.f44251u;
                Level level3 = Level.SEVERE;
                logger3.mo396a(level3, "Could not dispatch event: " + obj.getClass() + " to subscribing class " + subscription.f44311a.getClass(), th);
            }
            if (this.f44247q) {
                m418a(new SubscriberExceptionEvent(this, th, obj, subscription.f44311a));
            }
        } else {
            throw new EventBusException("Invoking subscriber failed", th);
        }
    }
}

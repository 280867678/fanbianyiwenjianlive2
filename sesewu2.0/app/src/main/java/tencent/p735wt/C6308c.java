package tencent.p735wt;

import android.os.Looper;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.logging.Level;
import tencent.p583s1.outline;
import tencent.p735wt.MainThreadSupport;

/* compiled from: EventBus.java */
/* renamed from: tencent.wt.c */
/* loaded from: classes.dex */
public class C6308c {

    /* renamed from: q */
    public static volatile C6308c f23952q;

    /* renamed from: r */
    public static final EventBusBuilder f23953r = new EventBusBuilder();

    /* renamed from: s */
    public static final Map<Class<?>, List<Class<?>>> f23954s = new HashMap();

    /* renamed from: a */
    public final Map<Class<?>, CopyOnWriteArrayList<Subscription>> f23955a;

    /* renamed from: b */
    public final Map<Object, List<Class<?>>> f23956b;

    /* renamed from: c */
    public final Map<Class<?>, Object> f23957c;

    /* renamed from: d */
    public final ThreadLocal<C6310b> f23958d = new C6309a(this);

    /* renamed from: e */
    public final MainThreadSupport f23959e;

    /* renamed from: f */
    public final Poster f23960f;

    /* renamed from: g */
    public final BackgroundPoster f23961g;

    /* renamed from: h */
    public final AsyncPoster f23962h;

    /* renamed from: i */
    public final SubscriberMethodFinder f23963i;

    /* renamed from: j */
    public final ExecutorService f23964j;

    /* renamed from: k */
    public final boolean f23965k;

    /* renamed from: l */
    public final boolean f23966l;

    /* renamed from: m */
    public final boolean f23967m;

    /* renamed from: n */
    public final boolean f23968n;

    /* renamed from: o */
    public final boolean f23969o;

    /* renamed from: p */
    public final AbstractC6311g f23970p;

    /* compiled from: EventBus.java */
    /* renamed from: tencent.wt.c$a */
    /* loaded from: classes.dex */
    public class C6309a extends ThreadLocal<C6310b> {
        public C6309a(C6308c cVar) {
        }

        @Override // java.lang.ThreadLocal
        public C6310b initialValue() {
            return new C6310b();
        }
    }

    /* compiled from: EventBus.java */
    /* renamed from: tencent.wt.c$b */
    /* loaded from: classes.dex */
    public static final class C6310b {

        /* renamed from: a */
        public final List<Object> f23971a = new ArrayList();

        /* renamed from: b */
        public boolean f23972b;

        /* renamed from: c */
        public boolean f23973c;

        /* renamed from: d */
        public Object f23974d;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0044 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public C6308c() {
        /*
            r5 = this;
            tencent.wt.d r0 = tencent.p735wt.C6308c.f23953r
            r5.<init>()
            tencent.wt.c$a r1 = new tencent.wt.c$a
            r1.<init>(r5)
            r5.f23958d = r1
            java.util.Objects.requireNonNull(r0)
            boolean r1 = tencent.p735wt.AbstractC6311g.C6312a.f23981a
            r2 = 0
            if (r1 == 0) goto L24
            android.os.Looper r1 = android.os.Looper.getMainLooper()     // Catch: java.lang.RuntimeException -> L19
            goto L1a
        L19:
            r1 = r2
        L1a:
            if (r1 == 0) goto L24
            tencent.wt.g$a r1 = new tencent.wt.g$a
            java.lang.String r3 = "EventBus"
            r1.<init>(r3)
            goto L29
        L24:
            tencent.wt.g$b r1 = new tencent.wt.g$b
            r1.<init>()
        L29:
            r5.f23970p = r1
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r5.f23955a = r1
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r5.f23956b = r1
            java.util.concurrent.ConcurrentHashMap r1 = new java.util.concurrent.ConcurrentHashMap
            r1.<init>()
            r5.f23957c = r1
            boolean r1 = tencent.p735wt.AbstractC6311g.C6312a.f23981a
            if (r1 == 0) goto L53
            android.os.Looper r1 = android.os.Looper.getMainLooper()     // Catch: java.lang.RuntimeException -> L49
            goto L4a
        L49:
            r1 = r2
        L4a:
            if (r1 != 0) goto L4d
            goto L53
        L4d:
            tencent.wt.h$a r3 = new tencent.wt.h$a
            r3.<init>(r1)
            goto L54
        L53:
            r3 = r2
        L54:
            r5.f23959e = r3
            if (r3 == 0) goto L62
            tencent.wt.f r1 = new tencent.wt.f
            android.os.Looper r3 = r3.f23982a
            r4 = 10
            r1.<init>(r5, r3, r4)
            goto L63
        L62:
            r1 = r2
        L63:
            r5.f23960f = r1
            tencent.wt.b r1 = new tencent.wt.b
            r1.<init>(r5)
            r5.f23961g = r1
            tencent.wt.a r1 = new tencent.wt.a
            r1.<init>(r5)
            r5.f23962h = r1
            r1 = 0
            tencent.wt.p r3 = new tencent.wt.p
            r3.<init>(r2, r1, r1)
            r5.f23963i = r3
            r1 = 1
            r5.f23965k = r1
            r5.f23966l = r1
            r5.f23967m = r1
            r5.f23968n = r1
            r5.f23969o = r1
            java.util.concurrent.ExecutorService r0 = r0.f23976a
            r5.f23964j = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p735wt.C6308c.<init>():void");
    }

    /* renamed from: a */
    public static void m1726a(List<Class<?>> list, Class<?>[] clsArr) {
        for (Class<?> cls : clsArr) {
            if (!list.contains(cls)) {
                list.add(cls);
                m1726a(list, cls.getInterfaces());
            }
        }
    }

    /* renamed from: b */
    public static C6308c m1725b() {
        if (f23952q == null) {
            synchronized (C6308c.class) {
                if (f23952q == null) {
                    f23952q = new C6308c();
                }
            }
        }
        return f23952q;
    }

    /* renamed from: c */
    public void m1724c(PendingPost jVar) {
        Object obj = jVar.f23985a;
        Subscription qVar = jVar.f23986b;
        jVar.f23985a = null;
        jVar.f23986b = null;
        jVar.f23987c = null;
        List<PendingPost> list = PendingPost.f23984d;
        synchronized (list) {
            if (list.size() < 10000) {
                list.add(jVar);
            }
        }
        if (qVar.f24010c) {
            m1723d(qVar, obj);
        }
    }

    /* renamed from: d */
    public void m1723d(Subscription qVar, Object obj) {
        try {
            qVar.f24009b.f23993a.invoke(qVar.f24008a, obj);
        } catch (IllegalAccessException e) {
            throw new IllegalStateException("Unexpected exception", e);
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (!(obj instanceof SubscriberExceptionEvent)) {
                if (this.f23965k) {
                    AbstractC6311g gVar = this.f23970p;
                    Level level = Level.SEVERE;
                    StringBuilder T = outline.m3646T("Could not dispatch event: ");
                    T.append(obj.getClass());
                    T.append(" to subscribing class ");
                    T.append(qVar.f24008a.getClass());
                    gVar.mo1712b(level, T.toString(), cause);
                }
                if (this.f23967m) {
                    m1721f(new SubscriberExceptionEvent(this, cause, obj, qVar.f24008a));
                }
            } else if (this.f23965k) {
                AbstractC6311g gVar2 = this.f23970p;
                Level level2 = Level.SEVERE;
                StringBuilder T2 = outline.m3646T("SubscriberExceptionEvent subscriber ");
                T2.append(qVar.f24008a.getClass());
                T2.append(" threw an exception");
                gVar2.mo1712b(level2, T2.toString(), cause);
                SubscriberExceptionEvent nVar = (SubscriberExceptionEvent) obj;
                AbstractC6311g gVar3 = this.f23970p;
                StringBuilder T3 = outline.m3646T("Initial event ");
                T3.append(nVar.f23991b);
                T3.append(" caused exception in ");
                T3.append(nVar.f23992c);
                gVar3.mo1712b(level2, T3.toString(), nVar.f23990a);
            }
        }
    }

    /* renamed from: e */
    public final boolean m1722e() {
        MainThreadSupport hVar = this.f23959e;
        return hVar == null || ((MainThreadSupport.C6314a) hVar).f23982a == Looper.myLooper();
    }

    /* renamed from: f */
    public void m1721f(Object obj) {
        C6310b bVar = this.f23958d.get();
        List<Object> list = bVar.f23971a;
        list.add(obj);
        if (!bVar.f23972b) {
            bVar.f23973c = m1722e();
            bVar.f23972b = true;
            while (true) {
                try {
                    if (!list.isEmpty()) {
                        m1720g(list.remove(0), bVar);
                    } else {
                        return;
                    }
                } finally {
                    bVar.f23972b = false;
                    bVar.f23973c = false;
                }
            }
        }
    }

    /* renamed from: g */
    public final void m1720g(Object obj, C6310b bVar) {
        boolean z;
        ArrayList arrayList;
        Class<?> cls = obj.getClass();
        if (this.f23969o) {
            Map<Class<?>, List<Class<?>>> map = f23954s;
            synchronized (map) {
                List<Class<?>> list = map.get(cls);
                arrayList = list;
                if (list == null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Class<?> cls2 = cls; cls2 != null; cls2 = cls2.getSuperclass()) {
                        arrayList2.add(cls2);
                        m1726a(arrayList2, cls2.getInterfaces());
                    }
                    f23954s.put(cls, arrayList2);
                    arrayList = arrayList2;
                }
            }
            int size = arrayList.size();
            z = false;
            for (int i = 0; i < size; i++) {
                z |= m1719h(obj, bVar, arrayList.get(i));
            }
        } else {
            z = m1719h(obj, bVar, cls);
        }
        if (!z) {
            if (this.f23966l) {
                this.f23970p.mo1713a(Level.FINE, "No subscribers registered for event " + cls);
            }
            if (!(!this.f23968n || cls == NoSubscriberEvent.class || cls == SubscriberExceptionEvent.class)) {
                m1721f(new NoSubscriberEvent(this, obj));
            }
        }
    }

    /* renamed from: h */
    public final boolean m1719h(Object obj, C6310b bVar, Class<?> cls) {
        CopyOnWriteArrayList<Subscription> copyOnWriteArrayList;
        synchronized (this) {
            copyOnWriteArrayList = this.f23955a.get(cls);
        }
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        Iterator<Subscription> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            Subscription next = it.next();
            bVar.f23974d = obj;
            m1718i(next, obj, bVar.f23973c);
        }
        return true;
    }

    /* renamed from: i */
    public final void m1718i(Subscription qVar, Object obj, boolean z) {
        int ordinal = qVar.f24009b.f23994b.ordinal();
        if (ordinal == 0) {
            m1723d(qVar, obj);
        } else if (ordinal != 1) {
            if (ordinal == 2) {
                Poster lVar = this.f23960f;
                if (lVar != null) {
                    lVar.mo1708a(qVar, obj);
                } else {
                    m1723d(qVar, obj);
                }
            } else if (ordinal != 3) {
                if (ordinal == 4) {
                    this.f23962h.mo1708a(qVar, obj);
                    return;
                }
                StringBuilder T = outline.m3646T("Unknown thread mode: ");
                T.append(qVar.f24009b.f23994b);
                throw new IllegalStateException(T.toString());
            } else if (z) {
                this.f23961g.mo1708a(qVar, obj);
            } else {
                m1723d(qVar, obj);
            }
        } else if (z) {
            m1723d(qVar, obj);
        } else {
            this.f23960f.mo1708a(qVar, obj);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x003a, code lost:
        if (r2.f24005e == r5.m1185b()) goto L14;
     */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m1717j(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Class r0 = r12.getClass()
            tencent.wt.p r1 = r11.f23963i
            java.util.Objects.requireNonNull(r1)
            java.util.Map<java.lang.Class<?>, java.util.List<tencent.wt.o>> r2 = tencent.p735wt.SubscriberMethodFinder.f23999a
            java.lang.Object r2 = r2.get(r0)
            java.util.List r2 = (java.util.List) r2
            if (r2 == 0) goto L14
            goto L77
        L14:
            tencent.wt.p$a r2 = r1.m1704c()
            r2.f24005e = r0
            r3 = 0
            r2.f24006f = r3
            r4 = 0
            r2.f24007g = r4
        L20:
            java.lang.Class<?> r5 = r2.f24005e
            if (r5 == 0) goto L65
            tencent.xt.a r5 = r2.f24007g
            if (r5 == 0) goto L3d
            tencent.xt.a r5 = r5.m1184c()
            if (r5 == 0) goto L3d
            tencent.xt.a r5 = r2.f24007g
            tencent.xt.a r5 = r5.m1184c()
            java.lang.Class<?> r6 = r2.f24005e
            java.lang.Class r7 = r5.m1185b()
            if (r6 != r7) goto L3d
            goto L3e
        L3d:
            r5 = r4
        L3e:
            r2.f24007g = r5
            if (r5 == 0) goto L5e
            tencent.wt.o[] r5 = r5.m1186a()
            int r6 = r5.length
            r7 = r3
        L48:
            if (r7 >= r6) goto L61
            r8 = r5[r7]
            java.lang.reflect.Method r9 = r8.f23993a
            java.lang.Class<?> r10 = r8.f23995c
            boolean r9 = r2.m1703a(r9, r10)
            if (r9 == 0) goto L5b
            java.util.List<tencent.wt.o> r9 = r2.f24001a
            r9.add(r8)
        L5b:
            int r7 = r7 + 1
            goto L48
        L5e:
            r1.m1706a(r2)
        L61:
            r2.m1701c()
            goto L20
        L65:
            java.util.List r2 = r1.m1705b(r2)
            r1 = r2
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L91
            java.util.Map<java.lang.Class<?>, java.util.List<tencent.wt.o>> r1 = tencent.p735wt.SubscriberMethodFinder.f23999a
            r1.put(r0, r2)
        L77:
            monitor-enter(r11)
            java.util.Iterator r0 = r2.iterator()     // Catch: java.lang.Throwable -> L8e
        L7c:
            boolean r1 = r0.hasNext()     // Catch: java.lang.Throwable -> L8e
            if (r1 == 0) goto L8c
            java.lang.Object r1 = r0.next()     // Catch: java.lang.Throwable -> L8e
            tencent.wt.o r1 = (tencent.p735wt.SubscriberMethod) r1     // Catch: java.lang.Throwable -> L8e
            r11.m1716k(r12, r1)     // Catch: java.lang.Throwable -> L8e
            goto L7c
        L8c:
            monitor-exit(r11)     // Catch: java.lang.Throwable -> L8e
            return
        L8e:
            r12 = move-exception
            monitor-exit(r11)     // Catch: java.lang.Throwable -> L8e
            throw r12
        L91:
            tencent.wt.e r12 = new tencent.wt.e
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Subscriber "
            r1.append(r2)
            r1.append(r0)
            java.lang.String r0 = " and its super classes have no public methods with the @Subscribe annotation"
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r12.<init>(r0)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p735wt.C6308c.m1717j(java.lang.Object):void");
    }

    /* renamed from: k */
    public final void m1716k(Object obj, SubscriberMethod oVar) {
        Object value;
        Class<?> cls = oVar.f23995c;
        Subscription qVar = new Subscription(obj, oVar);
        CopyOnWriteArrayList<Subscription> copyOnWriteArrayList = this.f23955a.get(cls);
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            this.f23955a.put(cls, copyOnWriteArrayList);
        } else if (copyOnWriteArrayList.contains(qVar)) {
            StringBuilder T = outline.m3646T("Subscriber ");
            T.append(obj.getClass());
            T.append(" already registered to event ");
            T.append(cls);
            throw new EventBusException(T.toString());
        }
        int size = copyOnWriteArrayList.size();
        for (int i = 0; i <= size; i++) {
            if (i == size || oVar.f23996d > copyOnWriteArrayList.get(i).f24009b.f23996d) {
                copyOnWriteArrayList.add(i, qVar);
                break;
            }
        }
        List<Class<?>> list = this.f23956b.get(obj);
        if (list == null) {
            list = new ArrayList<>();
            this.f23956b.put(obj, list);
        }
        list.add(cls);
        if (!oVar.f23997e) {
            return;
        }
        if (this.f23969o) {
            for (Map.Entry<Class<?>, Object> entry : this.f23957c.entrySet()) {
                if (cls.isAssignableFrom(entry.getKey()) && (value = entry.getValue()) != null) {
                    m1718i(qVar, value, m1722e());
                }
            }
            return;
        }
        Object obj2 = this.f23957c.get(cls);
        if (obj2 != null) {
            m1718i(qVar, obj2, m1722e());
        }
    }

    /* renamed from: l */
    public synchronized void m1715l(Object obj) {
        List<Class<?>> list = this.f23956b.get(obj);
        if (list != null) {
            for (Class<?> cls : list) {
                CopyOnWriteArrayList<Subscription> copyOnWriteArrayList = this.f23955a.get(cls);
                if (copyOnWriteArrayList != null) {
                    int size = copyOnWriteArrayList.size();
                    int i = 0;
                    while (i < size) {
                        Subscription qVar = copyOnWriteArrayList.get(i);
                        if (qVar.f24008a == obj) {
                            qVar.f24010c = false;
                            copyOnWriteArrayList.remove(i);
                            i--;
                            size--;
                        }
                        i++;
                    }
                }
            }
            this.f23956b.remove(obj);
        } else {
            this.f23970p.mo1713a(Level.WARNING, "Subscriber to unregister was not registered before: " + obj.getClass());
        }
    }

    public String toString() {
        StringBuilder U = outline.m3645U("EventBus[indexCount=", 0, ", eventInheritance=");
        U.append(this.f23969o);
        U.append("]");
        return U.toString();
    }
}

package i.b.a;

import android.os.Looper;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;

/* compiled from: EventBus.java */
/* loaded from: classes.dex */
public class c {
    public static String TAG = "EventBus";
    static volatile c q;
    private static final i.b.a.d r = new i.b.a.d();
    private static final Map<Class<?>, List<Class<?>>> s = new HashMap();

    /* renamed from: a  reason: collision with root package name */
    private final Map<Class<?>, CopyOnWriteArrayList<n>> f12595a;

    /* renamed from: b  reason: collision with root package name */
    private final Map<Object, List<Class<?>>> f12596b;

    /* renamed from: c  reason: collision with root package name */
    private final Map<Class<?>, Object> f12597c;

    /* renamed from: d  reason: collision with root package name */
    private final ThreadLocal<d> f12598d;

    /* renamed from: e  reason: collision with root package name */
    private final f f12599e;

    /* renamed from: f  reason: collision with root package name */
    private final i.b.a.b f12600f;

    /* renamed from: g  reason: collision with root package name */
    private final i.b.a.a f12601g;

    /* renamed from: h  reason: collision with root package name */
    private final m f12602h;

    /* renamed from: i  reason: collision with root package name */
    private final ExecutorService f12603i;

    /* renamed from: j  reason: collision with root package name */
    private final boolean f12604j;

    /* renamed from: k  reason: collision with root package name */
    private final boolean f12605k;
    private final boolean l;
    private final boolean m;
    private final boolean n;
    private final boolean o;
    private final int p;

    /* compiled from: EventBus.java */
    /* loaded from: classes.dex */
    class a extends ThreadLocal<d> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.lang.ThreadLocal
        public d initialValue() {
            return new d();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: EventBus.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f12607a = new int[o.values().length];

        static {
            try {
                f12607a[o.POSTING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12607a[o.MAIN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12607a[o.BACKGROUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f12607a[o.ASYNC.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* compiled from: EventBus.java */
    /* renamed from: i.b.a.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    interface AbstractC0341c {
        void a(List<k> list);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: EventBus.java */
    /* loaded from: classes.dex */
    public static final class d {

        /* renamed from: a  reason: collision with root package name */
        final List<Object> f12608a = new ArrayList();

        /* renamed from: b  reason: collision with root package name */
        boolean f12609b;

        /* renamed from: c  reason: collision with root package name */
        boolean f12610c;

        /* renamed from: d  reason: collision with root package name */
        n f12611d;

        /* renamed from: e  reason: collision with root package name */
        Object f12612e;

        /* renamed from: f  reason: collision with root package name */
        boolean f12613f;

        d() {
        }
    }

    public c() {
        this(r);
    }

    private void a(Object obj, l lVar) {
        Class<?> cls = lVar.f12644c;
        n nVar = new n(obj, lVar);
        CopyOnWriteArrayList<n> copyOnWriteArrayList = this.f12595a.get(cls);
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            this.f12595a.put(cls, copyOnWriteArrayList);
        } else if (copyOnWriteArrayList.contains(nVar)) {
            throw new e("Subscriber " + obj.getClass() + " already registered to event " + cls);
        }
        int size = copyOnWriteArrayList.size();
        for (int i2 = 0; i2 <= size; i2++) {
            if (i2 == size || lVar.f12645d > copyOnWriteArrayList.get(i2).f12666b.f12645d) {
                copyOnWriteArrayList.add(i2, nVar);
                break;
            }
        }
        List<Class<?>> list = this.f12596b.get(obj);
        if (list == null) {
            list = new ArrayList<>();
            this.f12596b.put(obj, list);
        }
        list.add(cls);
        if (!lVar.f12646e) {
            return;
        }
        if (this.o) {
            for (Map.Entry<Class<?>, Object> entry : this.f12597c.entrySet()) {
                if (cls.isAssignableFrom(entry.getKey())) {
                    b(nVar, entry.getValue());
                }
            }
            return;
        }
        b(nVar, this.f12597c.get(cls));
    }

    private void b(n nVar, Object obj) {
        if (obj != null) {
            a(nVar, obj, Looper.getMainLooper() == Looper.myLooper());
        }
    }

    public static i.b.a.d c() {
        return new i.b.a.d();
    }

    public static void d() {
        m.a();
        s.clear();
    }

    public static c e() {
        if (q == null) {
            synchronized (c.class) {
                if (q == null) {
                    q = new c();
                }
            }
        }
        return q;
    }

    public boolean f(Object obj) {
        synchronized (this.f12597c) {
            Class<?> cls = obj.getClass();
            if (!obj.equals(this.f12597c.get(cls))) {
                return false;
            }
            this.f12597c.remove(cls);
            return true;
        }
    }

    public synchronized void g(Object obj) {
        List<Class<?>> list = this.f12596b.get(obj);
        if (list != null) {
            for (Class<?> cls : list) {
                a(obj, cls);
            }
            this.f12596b.remove(obj);
        } else {
            String str = TAG;
            Log.w(str, "Subscriber to unregister was not registered before: " + obj.getClass());
        }
    }

    public String toString() {
        return "EventBus[indexCount=" + this.p + ", eventInheritance=" + this.o + "]";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(i.b.a.d dVar) {
        this.f12598d = new a();
        this.f12595a = new HashMap();
        this.f12596b = new HashMap();
        this.f12597c = new ConcurrentHashMap();
        this.f12599e = new f(this, Looper.getMainLooper(), 10);
        this.f12600f = new i.b.a.b(this);
        this.f12601g = new i.b.a.a(this);
        List<i.b.a.p.d> list = dVar.f12624k;
        this.p = list != null ? list.size() : 0;
        this.f12602h = new m(dVar.f12624k, dVar.f12621h, dVar.f12620g);
        this.f12605k = dVar.f12614a;
        this.l = dVar.f12615b;
        this.m = dVar.f12616c;
        this.n = dVar.f12617d;
        this.f12604j = dVar.f12618e;
        this.o = dVar.f12619f;
        this.f12603i = dVar.f12622i;
    }

    public synchronized boolean b(Object obj) {
        return this.f12596b.containsKey(obj);
    }

    public void c(Object obj) {
        d dVar = this.f12598d.get();
        List<Object> list = dVar.f12608a;
        list.add(obj);
        if (!dVar.f12609b) {
            dVar.f12610c = Looper.getMainLooper() == Looper.myLooper();
            dVar.f12609b = true;
            if (!dVar.f12613f) {
                while (!list.isEmpty()) {
                    try {
                        a(list.remove(0), dVar);
                    } finally {
                        dVar.f12609b = false;
                        dVar.f12610c = false;
                    }
                }
                return;
            }
            throw new e("Internal error. Abort state was not reset");
        }
    }

    public void b() {
        synchronized (this.f12597c) {
            this.f12597c.clear();
        }
    }

    public void d(Object obj) {
        synchronized (this.f12597c) {
            this.f12597c.put(obj.getClass(), obj);
        }
        c(obj);
    }

    public boolean b(Class<?> cls) {
        CopyOnWriteArrayList<n> copyOnWriteArrayList;
        List<Class<?>> d2 = d(cls);
        if (d2 != null) {
            int size = d2.size();
            for (int i2 = 0; i2 < size; i2++) {
                Class<?> cls2 = d2.get(i2);
                synchronized (this) {
                    copyOnWriteArrayList = this.f12595a.get(cls2);
                }
                if (!(copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty())) {
                    return true;
                }
            }
        }
        return false;
    }

    public void e(Object obj) {
        List<l> a2 = this.f12602h.a(obj.getClass());
        synchronized (this) {
            for (l lVar : a2) {
                a(obj, lVar);
            }
        }
    }

    private static List<Class<?>> d(Class<?> cls) {
        List<Class<?>> list;
        synchronized (s) {
            list = s.get(cls);
            if (list == null) {
                list = new ArrayList<>();
                for (Class<?> cls2 = cls; cls2 != null; cls2 = cls2.getSuperclass()) {
                    list.add(cls2);
                    a(list, cls2.getInterfaces());
                }
                s.put(cls, list);
            }
        }
        return list;
    }

    public <T> T c(Class<T> cls) {
        T cast;
        synchronized (this.f12597c) {
            cast = cls.cast(this.f12597c.remove(cls));
        }
        return cast;
    }

    private void a(Object obj, Class<?> cls) {
        CopyOnWriteArrayList<n> copyOnWriteArrayList = this.f12595a.get(cls);
        if (copyOnWriteArrayList != null) {
            int size = copyOnWriteArrayList.size();
            int i2 = 0;
            while (i2 < size) {
                n nVar = copyOnWriteArrayList.get(i2);
                if (nVar.f12665a == obj) {
                    nVar.f12667c = false;
                    copyOnWriteArrayList.remove(i2);
                    i2--;
                    size--;
                }
                i2++;
            }
        }
    }

    public void a(Object obj) {
        d dVar = this.f12598d.get();
        if (!dVar.f12609b) {
            throw new e("This method may only be called from inside event handling methods on the posting thread");
        } else if (obj == null) {
            throw new e("Event may not be null");
        } else if (dVar.f12612e != obj) {
            throw new e("Only the currently handled event may be aborted");
        } else if (dVar.f12611d.f12666b.f12643b == o.POSTING) {
            dVar.f12613f = true;
        } else {
            throw new e(" event handlers may only abort the incoming event");
        }
    }

    public <T> T a(Class<T> cls) {
        T cast;
        synchronized (this.f12597c) {
            cast = cls.cast(this.f12597c.get(cls));
        }
        return cast;
    }

    private void a(Object obj, d dVar) throws Error {
        boolean z;
        Class<?> cls = obj.getClass();
        if (this.o) {
            List<Class<?>> d2 = d(cls);
            int size = d2.size();
            z = false;
            for (int i2 = 0; i2 < size; i2++) {
                z |= a(obj, dVar, d2.get(i2));
            }
        } else {
            z = a(obj, dVar, cls);
        }
        if (!z) {
            if (this.l) {
                String str = TAG;
                Log.d(str, "No subscribers registered for event " + cls);
            }
            if (!(!this.n || cls == g.class || cls == k.class)) {
                c(new g(this, obj));
            }
        }
    }

    private boolean a(Object obj, d dVar, Class<?> cls) {
        CopyOnWriteArrayList<n> copyOnWriteArrayList;
        synchronized (this) {
            copyOnWriteArrayList = this.f12595a.get(cls);
        }
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        Iterator<n> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            n next = it.next();
            dVar.f12612e = obj;
            dVar.f12611d = next;
            try {
                a(next, obj, dVar.f12610c);
                if (dVar.f12613f) {
                    return true;
                }
            } finally {
                dVar.f12612e = null;
                dVar.f12611d = null;
                dVar.f12613f = false;
            }
        }
        return true;
    }

    private void a(n nVar, Object obj, boolean z) {
        int i2 = b.f12607a[nVar.f12666b.f12643b.ordinal()];
        if (i2 == 1) {
            a(nVar, obj);
        } else if (i2 != 2) {
            if (i2 != 3) {
                if (i2 == 4) {
                    this.f12601g.a(nVar, obj);
                    return;
                }
                throw new IllegalStateException("Unknown thread mode: " + nVar.f12666b.f12643b);
            } else if (z) {
                this.f12600f.a(nVar, obj);
            } else {
                a(nVar, obj);
            }
        } else if (z) {
            a(nVar, obj);
        } else {
            this.f12599e.a(nVar, obj);
        }
    }

    static void a(List<Class<?>> list, Class<?>[] clsArr) {
        for (Class<?> cls : clsArr) {
            if (!list.contains(cls)) {
                list.add(cls);
                a(list, cls.getInterfaces());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(h hVar) {
        Object obj = hVar.f12633a;
        n nVar = hVar.f12634b;
        h.a(hVar);
        if (nVar.f12667c) {
            a(nVar, obj);
        }
    }

    void a(n nVar, Object obj) {
        try {
            nVar.f12666b.f12642a.invoke(nVar.f12665a, obj);
        } catch (IllegalAccessException e2) {
            throw new IllegalStateException("Unexpected exception", e2);
        } catch (InvocationTargetException e3) {
            a(nVar, obj, e3.getCause());
        }
    }

    private void a(n nVar, Object obj, Throwable th) {
        if (obj instanceof k) {
            if (this.f12605k) {
                String str = TAG;
                Log.e(str, "SubscriberExceptionEvent subscriber " + nVar.f12665a.getClass() + " threw an exception", th);
                k kVar = (k) obj;
                String str2 = TAG;
                Log.e(str2, "Initial event " + kVar.f12640c + " caused exception in " + kVar.f12641d, kVar.f12639b);
            }
        } else if (!this.f12604j) {
            if (this.f12605k) {
                String str3 = TAG;
                Log.e(str3, "Could not dispatch event: " + obj.getClass() + " to subscribing class " + nVar.f12665a.getClass(), th);
            }
            if (this.m) {
                c(new k(this, th, obj, nVar.f12665a));
            }
        } else {
            throw new e("Invoking subscriber failed", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ExecutorService a() {
        return this.f12603i;
    }
}

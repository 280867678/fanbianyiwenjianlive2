package tencent.p312j9;

import android.util.Log;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import tencent.p157ea.Event;
import tencent.p157ea.EventHandler;
import tencent.p157ea.Publisher;
import tencent.p157ea.Subscriber;
import tencent.p220ga.Deferred;
import tencent.p220ga.Provider;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p808z9.ComponentLoader;

/* renamed from: tencent.j9.r */
/* loaded from: classes.dex */
public class ComponentRuntime extends AbstractComponentContainer implements ComponentLoader {

    /* renamed from: g */
    public static final /* synthetic */ int f11717g = 0;

    /* renamed from: d */
    public final List<Provider<ComponentRegistrar>> f11721d;

    /* renamed from: e */
    public final EventBus f11722e;

    /* renamed from: a */
    public final Map<Component<?>, Provider<?>> f11718a = new HashMap();

    /* renamed from: b */
    public final Map<Class<?>, Provider<?>> f11719b = new HashMap();

    /* renamed from: c */
    public final Map<Class<?>, LazySet<?>> f11720c = new HashMap();

    /* renamed from: f */
    public final AtomicReference<Boolean> f11723f = new AtomicReference<>();

    public ComponentRuntime(Executor executor, Iterable iterable, Collection collection, C2633a aVar) {
        EventBus yVar = new EventBus(executor);
        this.f11722e = yVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(Component.m7758c(yVar, EventBus.class, Subscriber.class, Publisher.class));
        arrayList.add(Component.m7758c(this, ComponentLoader.class, new Class[0]));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            Component nVar = (Component) it.next();
            if (nVar != null) {
                arrayList.add(nVar);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : iterable) {
            arrayList2.add(obj);
        }
        this.f11721d = arrayList2;
        ArrayList arrayList3 = new ArrayList();
        synchronized (this) {
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                try {
                    ComponentRegistrar qVar = (ComponentRegistrar) ((Provider) it2.next()).get();
                    if (qVar != null) {
                        arrayList.addAll(qVar.getComponents());
                        it2.remove();
                    }
                } catch (InvalidRegistrarException e) {
                    it2.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e);
                }
            }
            if (this.f11718a.isEmpty()) {
                AnimatorSetCompat.m2312v(arrayList);
            } else {
                ArrayList arrayList4 = new ArrayList(this.f11718a.keySet());
                arrayList4.addAll(arrayList);
                AnimatorSetCompat.m2312v(arrayList4);
            }
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                final Component<?> nVar2 = (Component) it3.next();
                this.f11718a.put(nVar2, new Lazy(new Provider() { // from class: tencent.j9.d
                    @Override // tencent.p220ga.Provider
                    public final Object get() {
                        ComponentRuntime rVar = ComponentRuntime.this;
                        Component nVar3 = nVar2;
                        Objects.requireNonNull(rVar);
                        return nVar3.f11709e.mo6791a(new RestrictedComponentContainer(nVar3, rVar));
                    }
                }));
            }
            arrayList3.addAll(m7746h(arrayList));
            arrayList3.addAll(m7745i());
            m7747g();
        }
        Iterator it4 = arrayList3.iterator();
        while (it4.hasNext()) {
            ((Runnable) it4.next()).run();
        }
        Boolean bool = this.f11723f.get();
        if (bool != null) {
            m7748f(this.f11718a, bool.booleanValue());
        }
    }

    @Override // tencent.p312j9.ComponentContainer
    /* renamed from: c */
    public synchronized <T> Provider<T> mo7751c(Class<T> cls) {
        Objects.requireNonNull(cls, "Null interface requested.");
        return (Provider<T>) this.f11719b.get(cls);
    }

    @Override // tencent.p312j9.ComponentContainer
    /* renamed from: d */
    public synchronized <T> Provider<Set<T>> mo7750d(Class<T> cls) {
        LazySet<?> b0Var = this.f11720c.get(cls);
        if (b0Var != null) {
            return b0Var;
        }
        return C2627i.f11700a;
    }

    @Override // tencent.p312j9.ComponentContainer
    /* renamed from: e */
    public <T> Deferred<T> mo7749e(Class<T> cls) {
        Provider<T> c = mo7751c(cls);
        if (c == null) {
            return new OptionalProvider(C2629k.f11702a, C2628j.f11701a);
        }
        if (c instanceof OptionalProvider) {
            return (OptionalProvider) c;
        }
        return new OptionalProvider(null, c);
    }

    /* renamed from: f */
    public final void m7748f(Map<Component<?>, Provider<?>> map, boolean z) {
        Queue<Event<?>> queue;
        Set<Map.Entry<EventHandler<Object>, Executor>> emptySet;
        for (Map.Entry<Component<?>, Provider<?>> entry : map.entrySet()) {
            Provider<?> value = entry.getValue();
            int i = entry.getKey().f11707c;
            boolean z2 = false;
            if (!(i == 1)) {
                if (i == 2) {
                    z2 = true;
                }
                if (z2 && z) {
                }
            }
            value.get();
        }
        EventBus yVar = this.f11722e;
        synchronized (yVar) {
            queue = yVar.f11733b;
            if (queue != null) {
                yVar.f11733b = null;
            } else {
                queue = null;
            }
        }
        if (queue != null) {
            for (final Event<?> aVar : queue) {
                Objects.requireNonNull(aVar);
                synchronized (yVar) {
                    Queue<Event<?>> queue2 = yVar.f11733b;
                    if (queue2 != null) {
                        queue2.add(aVar);
                    } else {
                        synchronized (yVar) {
                            ConcurrentHashMap<EventHandler<Object>, Executor> concurrentHashMap = yVar.f11732a.get(null);
                            emptySet = concurrentHashMap == null ? Collections.emptySet() : concurrentHashMap.entrySet();
                        }
                        for (final Map.Entry<EventHandler<Object>, Executor> entry2 : emptySet) {
                            entry2.getValue().execute(new Runnable() { // from class: tencent.j9.h
                                @Override // java.lang.Runnable
                                public final void run() {
                                    Map.Entry entry3 = entry2;
                                    ((EventHandler) entry3.getKey()).mo8434a(aVar);
                                }
                            });
                        }
                    }
                }
            }
        }
    }

    /* renamed from: g */
    public final void m7747g() {
        for (Component<?> nVar : this.f11718a.keySet()) {
            for (Dependency vVar : nVar.f11706b) {
                if (vVar.m7743a() && !this.f11720c.containsKey(vVar.f11729a)) {
                    this.f11720c.put(vVar.f11729a, new LazySet<>(Collections.emptySet()));
                } else if (this.f11719b.containsKey(vVar.f11729a)) {
                    continue;
                } else if (vVar.f11730b == 1) {
                    throw new MissingDependencyException(String.format("Unsatisfied dependency for component %s: %s", nVar, vVar.f11729a));
                } else if (!vVar.m7743a()) {
                    this.f11719b.put(vVar.f11729a, new OptionalProvider(C2629k.f11702a, C2628j.f11701a));
                }
            }
        }
    }

    /* renamed from: h */
    public final List<Runnable> m7746h(List<Component<?>> list) {
        ArrayList arrayList = new ArrayList();
        for (Component<?> nVar : list) {
            if (nVar.m7759b()) {
                final Provider<?> bVar = this.f11718a.get(nVar);
                for (Class<? super Object> cls : nVar.f11705a) {
                    if (!this.f11719b.containsKey(cls)) {
                        this.f11719b.put(cls, bVar);
                    } else {
                        final OptionalProvider d0Var = (OptionalProvider) this.f11719b.get(cls);
                        arrayList.add(new Runnable() { // from class: tencent.j9.g
                            @Override // java.lang.Runnable
                            public final void run() {
                                Deferred.AbstractC2149a<T> aVar;
                                OptionalProvider d0Var2 = OptionalProvider.this;
                                Provider<T> bVar2 = bVar;
                                if (d0Var2.f11684b == C2628j.f11701a) {
                                    synchronized (d0Var2) {
                                        aVar = d0Var2.f11683a;
                                        d0Var2.f11683a = null;
                                        d0Var2.f11684b = bVar2;
                                    }
                                    aVar.mo7193a(bVar2);
                                    return;
                                }
                                throw new IllegalStateException("provide() can be called only once.");
                            }
                        });
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: i */
    public final List<Runnable> m7745i() {
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = new HashMap();
        for (Map.Entry<Component<?>, Provider<?>> entry : this.f11718a.entrySet()) {
            Component<?> key = entry.getKey();
            if (!key.m7759b()) {
                Provider<?> value = entry.getValue();
                for (Class<? super Object> cls : key.f11705a) {
                    if (!hashMap.containsKey(cls)) {
                        hashMap.put(cls, new HashSet());
                    }
                    ((Set) hashMap.get(cls)).add(value);
                }
            }
        }
        for (Map.Entry entry2 : hashMap.entrySet()) {
            if (!this.f11720c.containsKey(entry2.getKey())) {
                this.f11720c.put((Class) entry2.getKey(), new LazySet<>((Set) ((Collection) entry2.getValue())));
            } else {
                final LazySet<?> b0Var = this.f11720c.get(entry2.getKey());
                for (final Provider bVar : (Set) entry2.getValue()) {
                    arrayList.add(new Runnable() { // from class: tencent.j9.f
                        @Override // java.lang.Runnable
                        public final void run() {
                            LazySet b0Var2 = LazySet.this;
                            Provider bVar2 = bVar;
                            synchronized (b0Var2) {
                                if (b0Var2.f11678b == null) {
                                    b0Var2.f11677a.add(bVar2);
                                } else {
                                    b0Var2.f11678b.add(bVar2.get());
                                }
                            }
                        }
                    });
                }
            }
        }
        return arrayList;
    }
}

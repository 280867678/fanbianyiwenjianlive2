package tencent.p052b1;

import android.annotation.SuppressLint;
import androidx.lifecycle.CompositeGeneratedAdaptersObserver;
import androidx.lifecycle.FullLifecycleObserverAdapter;
import androidx.lifecycle.ReflectiveGenericLifecycleObserver;
import androidx.lifecycle.SingleGeneratedAdapterObserver;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import tencent.p052b1.Lifecycle;
import tencent.p519q.ArchTaskExecutor;
import tencent.p550r.FastSafeIterableMap;
import tencent.p550r.SafeIterableMap;
import tencent.p583s1.outline;

/* renamed from: tencent.b1.h */
/* loaded from: classes.dex */
public class LifecycleRegistry extends Lifecycle {

    /* renamed from: c */
    public final WeakReference<LifecycleOwner> f5704c;

    /* renamed from: a */
    public FastSafeIterableMap<LifecycleObserver, C0985a> f5702a = new FastSafeIterableMap<>();

    /* renamed from: d */
    public int f5705d = 0;

    /* renamed from: e */
    public boolean f5706e = false;

    /* renamed from: f */
    public boolean f5707f = false;

    /* renamed from: g */
    public ArrayList<Lifecycle.EnumC0984b> f5708g = new ArrayList<>();

    /* renamed from: b */
    public Lifecycle.EnumC0984b f5703b = Lifecycle.EnumC0984b.INITIALIZED;

    /* renamed from: h */
    public final boolean f5709h = true;

    /* compiled from: LifecycleRegistry.java */
    /* renamed from: tencent.b1.h$a */
    /* loaded from: classes.dex */
    public static class C0985a {

        /* renamed from: a */
        public Lifecycle.EnumC0984b f5710a;

        /* renamed from: b */
        public LifecycleEventObserver f5711b;

        public C0985a(LifecycleObserver fVar, Lifecycle.EnumC0984b bVar) {
            LifecycleEventObserver eVar;
            Map<Class<?>, Integer> map = Lifecycling.f5712a;
            boolean z = fVar instanceof LifecycleEventObserver;
            boolean z2 = fVar instanceof FullLifecycleObserver;
            if (z && z2) {
                eVar = new FullLifecycleObserverAdapter((FullLifecycleObserver) fVar, (LifecycleEventObserver) fVar);
            } else if (z2) {
                eVar = new FullLifecycleObserverAdapter((FullLifecycleObserver) fVar, null);
            } else if (z) {
                eVar = (LifecycleEventObserver) fVar;
            } else {
                Class<?> cls = fVar.getClass();
                if (Lifecycling.m9800c(cls) == 2) {
                    List<Constructor<? extends GeneratedAdapter>> list = Lifecycling.f5713b.get(cls);
                    if (list.size() == 1) {
                        eVar = new SingleGeneratedAdapterObserver(Lifecycling.m9802a(list.get(0), fVar));
                    } else {
                        GeneratedAdapter[] cVarArr = new GeneratedAdapter[list.size()];
                        for (int i = 0; i < list.size(); i++) {
                            cVarArr[i] = Lifecycling.m9802a(list.get(i), fVar);
                        }
                        eVar = new CompositeGeneratedAdaptersObserver(cVarArr);
                    }
                } else {
                    eVar = new ReflectiveGenericLifecycleObserver(fVar);
                }
            }
            this.f5711b = eVar;
            this.f5710a = bVar;
        }

        /* renamed from: a */
        public void m9803a(LifecycleOwner gVar, Lifecycle.EnumC0983a aVar) {
            Lifecycle.EnumC0984b a = aVar.m9814a();
            this.f5710a = LifecycleRegistry.m9807f(this.f5710a, a);
            this.f5711b.onStateChanged(gVar, aVar);
            this.f5710a = a;
        }
    }

    public LifecycleRegistry(LifecycleOwner gVar) {
        this.f5704c = new WeakReference<>(gVar);
    }

    /* renamed from: f */
    public static Lifecycle.EnumC0984b m9807f(Lifecycle.EnumC0984b bVar, Lifecycle.EnumC0984b bVar2) {
        return (bVar2 == null || bVar2.compareTo(bVar) >= 0) ? bVar : bVar2;
    }

    @Override // tencent.p052b1.Lifecycle
    /* renamed from: a */
    public void mo9812a(LifecycleObserver fVar) {
        LifecycleOwner gVar;
        m9809d("addObserver");
        Lifecycle.EnumC0984b bVar = this.f5703b;
        Lifecycle.EnumC0984b bVar2 = Lifecycle.EnumC0984b.DESTROYED;
        if (bVar != bVar2) {
            bVar2 = Lifecycle.EnumC0984b.INITIALIZED;
        }
        C0985a aVar = new C0985a(fVar, bVar2);
        if (this.f5702a.mo4464i(fVar, aVar) == null && (gVar = this.f5704c.get()) != null) {
            boolean z = this.f5705d != 0 || this.f5706e;
            Lifecycle.EnumC0984b c = m9810c(fVar);
            this.f5705d++;
            while (aVar.f5710a.compareTo(c) < 0 && this.f5702a.f18433e.containsKey(fVar)) {
                this.f5708g.add(aVar.f5710a);
                Lifecycle.EnumC0983a b = Lifecycle.EnumC0983a.m9813b(aVar.f5710a);
                if (b != null) {
                    aVar.m9803a(gVar, b);
                    m9805h();
                    c = m9810c(fVar);
                } else {
                    StringBuilder T = outline.m3646T("no event up from ");
                    T.append(aVar.f5710a);
                    throw new IllegalStateException(T.toString());
                }
            }
            if (!z) {
                m9804i();
            }
            this.f5705d--;
        }
    }

    @Override // tencent.p052b1.Lifecycle
    /* renamed from: b */
    public void mo9811b(LifecycleObserver fVar) {
        m9809d("removeObserver");
        this.f5702a.mo4463j(fVar);
    }

    /* renamed from: c */
    public final Lifecycle.EnumC0984b m9810c(LifecycleObserver fVar) {
        FastSafeIterableMap<LifecycleObserver, C0985a> aVar = this.f5702a;
        Lifecycle.EnumC0984b bVar = null;
        SafeIterableMap.C4720c<LifecycleObserver, C0985a> cVar = aVar.f18433e.containsKey(fVar) ? aVar.f18433e.get(fVar).f18441d : null;
        Lifecycle.EnumC0984b bVar2 = cVar != null ? cVar.f18439b.f5710a : null;
        if (!this.f5708g.isEmpty()) {
            ArrayList<Lifecycle.EnumC0984b> arrayList = this.f5708g;
            bVar = arrayList.get(arrayList.size() - 1);
        }
        return m9807f(m9807f(this.f5703b, bVar2), bVar);
    }

    @SuppressLint({"RestrictedApi"})
    /* renamed from: d */
    public final void m9809d(String str) {
        if (this.f5709h && !ArchTaskExecutor.m4813c().mo4811b()) {
            throw new IllegalStateException(outline.m3661E("Method ", str, " must be called on the main thread"));
        }
    }

    /* renamed from: e */
    public void m9808e(Lifecycle.EnumC0983a aVar) {
        m9809d("handleLifecycleEvent");
        m9806g(aVar.m9814a());
    }

    /* renamed from: g */
    public final void m9806g(Lifecycle.EnumC0984b bVar) {
        if (this.f5703b != bVar) {
            this.f5703b = bVar;
            if (this.f5706e || this.f5705d != 0) {
                this.f5707f = true;
                return;
            }
            this.f5706e = true;
            m9804i();
            this.f5706e = false;
        }
    }

    /* renamed from: h */
    public final void m9805h() {
        ArrayList<Lifecycle.EnumC0984b> arrayList = this.f5708g;
        arrayList.remove(arrayList.size() - 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: i */
    public final void m9804i() {
        Lifecycle.EnumC0983a aVar;
        LifecycleOwner gVar = this.f5704c.get();
        if (gVar != null) {
            while (true) {
                FastSafeIterableMap<LifecycleObserver, C0985a> aVar2 = this.f5702a;
                boolean z = true;
                if (aVar2.f18437d != 0) {
                    Lifecycle.EnumC0984b bVar = aVar2.f18434a.f18439b.f5710a;
                    Lifecycle.EnumC0984b bVar2 = aVar2.f18435b.f18439b.f5710a;
                    if (!(bVar == bVar2 && this.f5703b == bVar2)) {
                        z = false;
                    }
                }
                if (!z) {
                    this.f5707f = false;
                    if (this.f5703b.compareTo(aVar2.f18434a.f18439b.f5710a) < 0) {
                        FastSafeIterableMap<LifecycleObserver, C0985a> aVar3 = this.f5702a;
                        SafeIterableMap.C4719b bVar3 = new SafeIterableMap.C4719b(aVar3.f18435b, aVar3.f18434a);
                        aVar3.f18436c.put(bVar3, Boolean.FALSE);
                        while (bVar3.hasNext() && !this.f5707f) {
                            Map.Entry entry = (Map.Entry) bVar3.next();
                            C0985a aVar4 = (C0985a) entry.getValue();
                            while (aVar4.f5710a.compareTo(this.f5703b) > 0 && !this.f5707f && this.f5702a.contains(entry.getKey())) {
                                int ordinal = aVar4.f5710a.ordinal();
                                if (ordinal == 2) {
                                    aVar = Lifecycle.EnumC0983a.ON_DESTROY;
                                } else if (ordinal != 3) {
                                    aVar = ordinal != 4 ? null : Lifecycle.EnumC0983a.ON_PAUSE;
                                } else {
                                    aVar = Lifecycle.EnumC0983a.ON_STOP;
                                }
                                if (aVar != null) {
                                    this.f5708g.add(aVar.m9814a());
                                    aVar4.m9803a(gVar, aVar);
                                    m9805h();
                                } else {
                                    StringBuilder T = outline.m3646T("no event down from ");
                                    T.append(aVar4.f5710a);
                                    throw new IllegalStateException(T.toString());
                                }
                            }
                        }
                    }
                    SafeIterableMap.C4720c<LifecycleObserver, C0985a> cVar = this.f5702a.f18435b;
                    if (!this.f5707f && cVar != null && this.f5703b.compareTo(cVar.f18439b.f5710a) > 0) {
                        SafeIterableMap<LifecycleObserver, C0985a>.C4721d g = this.f5702a.m4466g();
                        while (g.hasNext() && !this.f5707f) {
                            Map.Entry entry2 = (Map.Entry) g.next();
                            C0985a aVar5 = (C0985a) entry2.getValue();
                            while (aVar5.f5710a.compareTo(this.f5703b) < 0 && !this.f5707f && this.f5702a.contains(entry2.getKey())) {
                                this.f5708g.add(aVar5.f5710a);
                                Lifecycle.EnumC0983a b = Lifecycle.EnumC0983a.m9813b(aVar5.f5710a);
                                if (b != null) {
                                    aVar5.m9803a(gVar, b);
                                    m9805h();
                                } else {
                                    StringBuilder T2 = outline.m3646T("no event up from ");
                                    T2.append(aVar5.f5710a);
                                    throw new IllegalStateException(T2.toString());
                                }
                            }
                        }
                    }
                } else {
                    this.f5707f = false;
                    return;
                }
            }
        } else {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is alreadygarbage collected. It is too late to change lifecycle state.");
        }
    }
}

package com;

import android.util.Log;
import arm.af;
import arm.f9;
import arm.j7;
import arm.l7;
import arm.o6;
import arm.p7;
import arm.q6;
import arm.q8;
import arm.r8;
import arm.t8;
import arm.u8;
import arm.v8;
import arm.x8;
import arm.z8;
import java.util.Map;
import java.util.concurrent.Executor;

/* compiled from: ۖۢۖۖۖۢۖۖۢۢۖۢۖۖۖۖۖۖۢۖۢۖۢۖۢۢۖۢۢۖ */
/* renamed from: com.px */
/* loaded from: classes6.dex */
public class C11364px implements AbstractC11362pv, AbstractC4570eX, AbstractC11363pw {

    /* renamed from: i */
    public static final boolean f38916i = Log.isLoggable("Engine", 2);

    /* renamed from: c */
    public final AbstractC4595em f38919c;

    /* renamed from: d */
    public final C11359ps f38920d;

    /* renamed from: f */
    public final C11360pt f38922f;

    /* renamed from: g */
    public final C11274pq f38923g;

    /* renamed from: h */
    public final C5192gW f38924h;

    /* renamed from: b */
    public final C11490sQ f38918b = new C11490sQ();

    /* renamed from: a */
    public final C3798by f38917a = new C3798by();

    /* renamed from: e */
    public final C7488gq f38921e = new C7488gq();

    public C11364px(AbstractC4595em emVar, AbstractC2382aB aBVar, ExecutorServiceC7578hd hdVar, ExecutorServiceC7578hd hdVar2, ExecutorServiceC7578hd hdVar3, ExecutorServiceC7578hd hdVar4, boolean z) {
        this.f38919c = emVar;
        this.f38922f = new C11360pt(aBVar);
        C5192gW gWVar = new C5192gW(z);
        this.f38924h = gWVar;
        gWVar.m52373a(this);
        this.f38920d = new C11359ps(hdVar, hdVar2, hdVar3, hdVar4, this, this);
        this.f38923g = new C11274pq(this.f38922f);
        ((C4596en) emVar).f13332d = this;
    }

    /* renamed from: a */
    public static void m33741a(String str, long j, AbstractC4545dz dzVar) {
        String str2 = str + " in " + C11371qD.m33716a(j) + "ms, key: " + dzVar;
    }

    /* renamed from: a */
    public <R> u8.d m33746a(o6 o6Var, Object obj, j7 j7Var, int i, int i2, Class<?> cls, Class<R> cls2, q6 q6Var, t8 t8Var, Map<Class<?>, p7<?>> map, boolean z, boolean z2, l7 l7Var, boolean z3, boolean z4, boolean z5, boolean z6, af afVar, Executor executor) {
        long a = f38916i ? C11371qD.m33717a() : 0L;
        if (this.f38918b != null) {
            C11431rK rKVar = new C11431rK(obj, j7Var, i, i2, map, cls, cls2, l7Var);
            synchronized (this) {
                f9<?> a2 = m33742a((x8) rKVar, z3, a);
                if (a2 == null) {
                    return m33745a(o6Var, obj, j7Var, i, i2, cls, cls2, q6Var, t8Var, map, z, z2, l7Var, z3, z4, z5, z6, afVar, executor, rKVar, a);
                }
                ((C2400aT) afVar).m67790a(a2, EnumC4534do.MEMORY_CACHE);
                return null;
            }
        }
        throw null;
    }

    /* renamed from: a */
    public void m33748a(f9<?> f9Var) {
        if (f9Var instanceof C15954tx) {
            ((C15954tx) f9Var).m24759f();
            return;
        }
        throw new IllegalArgumentException("Cannot release anything but an EngineResource");
    }

    /* renamed from: a */
    public final z8<?> m33742a(x8 x8Var, boolean z, long j) {
        z8<?> z8Var;
        if (!z) {
            return null;
        }
        z8<?> b = this.f38924h.m52372b(x8Var);
        if (b != null) {
            b.m24764a();
        }
        if (b != null) {
            if (f38916i) {
                m33741a("Loaded resource from active resources", j, (AbstractC4545dz) x8Var);
            }
            return b;
        }
        z8<?> a = ((C4596en) this.f38919c).m55361a(x8Var);
        if (a == null) {
            z8Var = null;
        } else {
            z8Var = a instanceof C15954tx ? (C15954tx) a : new C15954tx<>(a, true, true, x8Var, this);
        }
        if (z8Var != null) {
            z8Var.m24764a();
            this.f38924h.m52375a(x8Var, z8Var);
        }
        if (z8Var == null) {
            return null;
        }
        if (f38916i) {
            m33741a("Loaded resource from cache", j, (AbstractC4545dz) x8Var);
        }
        return z8Var;
    }

    /* renamed from: a */
    public synchronized void m33744a(v8<?> v8Var, j7 j7Var) {
        C3798by byVar = this.f38917a;
        if (byVar != null) {
            Map<j7, v8<?>> a = byVar.m57869a(v8Var.f39093p);
            if (v8Var.equals(a.get(j7Var))) {
                a.remove(j7Var);
            }
        } else {
            throw null;
        }
    }

    /* renamed from: a */
    public synchronized void m33743a(v8<?> v8Var, j7 j7Var, z8<?> z8Var) {
        if (z8Var != null) {
            if (z8Var.f49482a) {
                this.f38924h.m52375a(j7Var, z8Var);
            }
        }
        C3798by byVar = this.f38917a;
        if (byVar != null) {
            Map<j7, v8<?>> a = byVar.m57869a(v8Var.f39093p);
            if (v8Var.equals(a.get(j7Var))) {
                a.remove(j7Var);
            }
        } else {
            throw null;
        }
    }

    @Override // com.AbstractC11363pw
    /* renamed from: a */
    public void mo33747a(j7 j7Var, z8<?> z8Var) {
        this.f38924h.m52376a((AbstractC4545dz) j7Var);
        if (z8Var.f49482a) {
            ((C4596en) this.f38919c).m55360a((AbstractC4545dz) j7Var, (AbstractC2394aN) z8Var);
        } else {
            this.f38921e.m45075a(z8Var, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public final <R> u8.d m33745a(o6 o6Var, Object obj, j7 j7Var, int i, int i2, Class<?> cls, Class<R> cls2, q6 q6Var, t8 t8Var, Map<Class<?>, p7<?>> map, boolean z, boolean z2, l7 l7Var, boolean z3, boolean z4, boolean z5, boolean z6, af afVar, Executor executor, x8 x8Var, long j) {
        C3798by byVar = this.f38917a;
        C11419qz qzVar = (C11419qz) (z6 ? byVar.f11165b : byVar.f11164a).get(x8Var);
        if (qzVar != null) {
            qzVar.m33653a((AbstractC2032T) afVar, executor);
            if (f38916i) {
                m33741a("Added to existing load", j, (AbstractC4545dz) x8Var);
            }
            return new C11361pu(this, afVar, qzVar);
        }
        v8<?> v8Var = (C11419qz) this.f38920d.f38910g.m44028a();
        C11458rl.m33503a(v8Var, "Argument must not be null");
        v8Var.m33651a(x8Var, z3, z4, z5, z6);
        C11274pq pqVar = this.f38923g;
        r8<R> r8Var = (RunnableC8540na) pqVar.f38577b.m44028a();
        C11458rl.m33503a(r8Var, "Argument must not be null");
        int i3 = pqVar.f38578c;
        pqVar.f38578c = i3 + 1;
        q8<R> q8Var = r8Var.f27553a;
        AbstractC8106mW mWVar = r8Var.f27556d;
        q8Var.f27458c = o6Var;
        q8Var.f27459d = obj;
        q8Var.f27469n = j7Var;
        q8Var.f27460e = i;
        q8Var.f27461f = i2;
        q8Var.f27471p = t8Var;
        q8Var.f27462g = cls;
        q8Var.f27463h = mWVar;
        q8Var.f27466k = cls2;
        q8Var.f27470o = q6Var;
        q8Var.f27464i = l7Var;
        q8Var.f27465j = map;
        q8Var.f27472q = z;
        q8Var.f27473r = z2;
        r8Var.f27560h = o6Var;
        r8Var.f27561i = j7Var;
        r8Var.f27562j = q6Var;
        r8Var.f27563k = x8Var;
        r8Var.f27564l = i;
        r8Var.f27565m = i2;
        r8Var.f27566n = t8Var;
        r8Var.f27573u = z6;
        r8Var.f27567o = l7Var;
        r8Var.f27568p = v8Var;
        r8Var.f27569q = i3;
        r8Var.f27571s = EnumC8108mY.INITIALIZE;
        r8Var.f27574v = obj;
        C3798by byVar2 = this.f38917a;
        if (byVar2 != null) {
            byVar2.m57869a(v8Var.f39093p).put(x8Var, v8Var);
            v8Var.m33653a(afVar, executor);
            v8Var.m33648b(r8Var);
            if (f38916i) {
                m33741a("Started new load", j, (AbstractC4545dz) x8Var);
            }
            return new C11361pu(this, afVar, v8Var);
        }
        throw null;
    }
}

package com;

import android.os.Build;
import android.util.Log;
import arm.a9;
import arm.ag;
import arm.e7;
import arm.f9;
import arm.j7;
import arm.l7;
import arm.l8;
import arm.p8;
import arm.q8;
import arm.r8;
import arm.t7;
import arm.y;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ۖۢۢۖۖۖۖۢۖۖۖۖۖۢۖۖۢۖۖۢۖۖۢۖۢۖۢۢۖۖ */
/* renamed from: com.na */
/* loaded from: classes6.dex */
public class RunnableC8540na<R> implements p8.a, Runnable, Comparable<r8<?>>, ag.d {

    /* renamed from: A */
    public EnumC4534do f27548A;

    /* renamed from: B */
    public t7<?> f27549B;

    /* renamed from: C */
    public volatile AbstractC4566eT f27550C;

    /* renamed from: D */
    public volatile boolean f27551D;

    /* renamed from: E */
    public volatile boolean f27552E;

    /* renamed from: d */
    public final AbstractC8106mW f27556d;

    /* renamed from: e */
    public final y<r8<?>> f27557e;

    /* renamed from: h */
    public C7986kI f27560h;

    /* renamed from: i */
    public AbstractC4545dz f27561i;

    /* renamed from: j */
    public EnumC8499mm f27562j;

    /* renamed from: k */
    public C11431rK f27563k;

    /* renamed from: l */
    public int f27564l;

    /* renamed from: m */
    public int f27565m;

    /* renamed from: n */
    public AbstractC11198ov f27566n;

    /* renamed from: o */
    public C7637iC f27567o;

    /* renamed from: p */
    public r8.a<R> f27568p;

    /* renamed from: q */
    public int f27569q;

    /* renamed from: r */
    public EnumC8109mZ f27570r;

    /* renamed from: s */
    public EnumC8108mY f27571s;

    /* renamed from: t */
    public long f27572t;

    /* renamed from: u */
    public boolean f27573u;

    /* renamed from: v */
    public Object f27574v;

    /* renamed from: w */
    public Thread f27575w;

    /* renamed from: x */
    public AbstractC4545dz f27576x;

    /* renamed from: y */
    public AbstractC4545dz f27577y;

    /* renamed from: z */
    public Object f27578z;

    /* renamed from: a */
    public final q8<R> f27553a = new C8501mo();

    /* renamed from: b */
    public final List<Throwable> f27554b = new ArrayList();

    /* renamed from: c */
    public final AbstractC3955cV f27555c = new C3956cW();

    /* renamed from: f */
    public final r8.c<?> f27558f = new C8105mV();

    /* renamed from: g */
    public final C8107mX f27559g = new C8107mX();

    public RunnableC8540na(r8.d dVar, y<r8<?>> yVar) {
        this.f27556d = dVar;
        this.f27557e = yVar;
    }

    /* renamed from: a */
    public final <Data> f9<R> m42183a(t7<?> t7Var, Data data, e7 e7Var) {
        if (data == null) {
            return null;
        }
        try {
            long a = C11371qD.m33717a();
            f9<R> a2 = m42179a(data, e7Var);
            if (Log.isLoggable("DecodeJob", 2)) {
                m42178a("Decoded result " + a2, a, (String) null);
            }
            return a2;
        } finally {
            t7Var.m68466b();
        }
    }

    /* renamed from: a */
    public AbstractC3955cV m42184a() {
        return this.f27555c;
    }

    /* renamed from: a */
    public final EnumC8109mZ m42180a(EnumC8109mZ mZVar) {
        int ordinal = mZVar.ordinal();
        if (ordinal == 0) {
            return this.f27566n.mo34260b() ? EnumC8109mZ.RESOURCE_CACHE : m42180a(EnumC8109mZ.RESOURCE_CACHE);
        }
        if (ordinal == 1) {
            return this.f27566n.mo34263a() ? EnumC8109mZ.DATA_CACHE : m42180a(EnumC8109mZ.DATA_CACHE);
        }
        if (ordinal == 2) {
            return this.f27573u ? EnumC8109mZ.FINISHED : EnumC8109mZ.SOURCE;
        }
        if (ordinal == 3 || ordinal == 5) {
            return EnumC8109mZ.FINISHED;
        }
        throw new IllegalArgumentException("Unrecognized stage: " + mZVar);
    }

    /* renamed from: a */
    public void m42182a(j7 j7Var, Exception exc, t7<?> t7Var, e7 e7Var) {
        t7Var.m68466b();
        C2013A a = new C2013A("Fetching data failed", exc);
        a.setLoggingDetails(j7Var, e7Var, t7Var.m68468a());
        this.f27554b.add(a);
        if (Thread.currentThread() != this.f27575w) {
            this.f27571s = EnumC8108mY.SWITCH_TO_SOURCE_SERVICE;
            this.f27568p.m33650a((r8<?>) this);
            return;
        }
        m42172g();
    }

    /* renamed from: a */
    public void m42181a(j7 j7Var, Object obj, t7<?> t7Var, e7 e7Var, j7 j7Var2) {
        this.f27576x = j7Var;
        this.f27578z = obj;
        this.f27549B = t7Var;
        this.f27548A = e7Var;
        this.f27577y = j7Var2;
        if (Thread.currentThread() != this.f27575w) {
            this.f27571s = EnumC8108mY.DECODE_DATA;
            this.f27568p.m33650a((r8<?>) this);
            return;
        }
        m42176c();
    }

    /* renamed from: a */
    public final void m42178a(String str, long j, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" in ");
        sb.append(C11371qD.m33716a(j));
        sb.append(", load key: ");
        sb.append(this.f27563k);
        sb.append(str2 != null ? C7565hQ.m44560a(", ", str2) : "");
        sb.append(", thread: ");
        sb.append(Thread.currentThread().getName());
        sb.toString();
    }

    /* renamed from: b */
    public void m42177b() {
        this.f27571s = EnumC8108mY.SWITCH_TO_SOURCE_SERVICE;
        this.f27568p.m33650a((r8<?>) this);
    }

    /* renamed from: c */
    public final void m42176c() {
        f9<R> f9Var;
        f9<R> f9Var2;
        if (Log.isLoggable("DecodeJob", 2)) {
            long j = this.f27572t;
            StringBuilder a = C7565hQ.m44562a("data: ");
            a.append(this.f27578z);
            a.append(", cache key: ");
            a.append(this.f27576x);
            a.append(", fetcher: ");
            a.append(this.f27549B);
            m42178a("Retrieved data", j, a.toString());
        }
        try {
            f9Var = m42183a(this.f27549B, (t7<?>) this.f27578z, (e7) this.f27548A);
        } catch (a9 e) {
            e.setLoggingDetails(this.f27577y, this.f27548A);
            this.f27554b.add(e);
            f9Var = null;
        }
        if (f9Var != null) {
            e7 e7Var = this.f27548A;
            if (f9Var instanceof AbstractC3454ax) {
                ((AbstractC3454ax) f9Var).m60410a();
            }
            boolean z = true;
            if (this.f27558f.f26347c != 0) {
                f9Var = C4537dr.m55455a(f9Var);
                f9Var2 = f9Var;
            } else {
                f9Var2 = null;
            }
            m42170i();
            this.f27568p.m33652a((AbstractC2394aN) f9Var, e7Var);
            this.f27570r = EnumC8109mZ.ENCODE;
            try {
                if (this.f27558f.f26347c == 0) {
                    z = false;
                }
                if (z) {
                    r8.c<?> cVar = this.f27558f;
                    AbstractC8106mW mWVar = this.f27556d;
                    C7637iC iCVar = this.f27567o;
                    if (cVar != null) {
                        ((C11360pt) mWVar).m33750a().mo24757a(cVar.f26345a, new C7988kK(cVar.f26346b, cVar.f26347c, iCVar));
                        cVar.f26347c.m55450f();
                    } else {
                        throw null;
                    }
                }
                if (this.f27559g.m43451a()) {
                    m42173f();
                }
            } finally {
                if (f9Var2 != null) {
                    f9Var2.m55450f();
                }
            }
        } else {
            m42172g();
        }
    }

    @Override // java.lang.Comparable
    public int compareTo(r8<?> r8Var) {
        RunnableC8540na naVar = (RunnableC8540na) r8Var;
        int ordinal = this.f27562j.ordinal() - naVar.f27562j.ordinal();
        return ordinal == 0 ? this.f27569q - naVar.f27569q : ordinal;
    }

    /* renamed from: d */
    public final AbstractC4566eT m42175d() {
        int ordinal = this.f27570r.ordinal();
        if (ordinal == 1) {
            return new C4567eU(this.f27553a, this);
        }
        if (ordinal == 2) {
            return new C7968jr(this.f27553a, this);
        }
        if (ordinal == 3) {
            return new C7571hW(this.f27553a, this);
        }
        if (ordinal == 5) {
            return null;
        }
        StringBuilder a = C7565hQ.m44562a("Unrecognized stage: ");
        a.append(this.f27570r);
        throw new IllegalStateException(a.toString());
    }

    /* renamed from: e */
    public final void m42174e() {
        m42170i();
        this.f27568p.m33655a(new C2013A("Failed to load resource", new ArrayList(this.f27554b)));
        if (this.f27559g.m43449b()) {
            m42173f();
        }
    }

    /* renamed from: f */
    public final void m42173f() {
        this.f27559g.m43447c();
        r8.c<?> cVar = this.f27558f;
        cVar.f26345a = null;
        cVar.f26346b = null;
        cVar.f26347c = null;
        q8<R> q8Var = this.f27553a;
        q8Var.f27458c = null;
        q8Var.f27459d = null;
        q8Var.f27469n = null;
        q8Var.f27462g = null;
        q8Var.f27466k = null;
        q8Var.f27464i = null;
        q8Var.f27470o = null;
        q8Var.f27465j = null;
        q8Var.f27471p = null;
        q8Var.f27456a.clear();
        q8Var.f27467l = false;
        q8Var.f27457b.clear();
        q8Var.f27468m = false;
        this.f27551D = false;
        this.f27560h = null;
        this.f27561i = null;
        this.f27567o = null;
        this.f27562j = null;
        this.f27563k = null;
        this.f27568p = null;
        this.f27570r = null;
        this.f27550C = null;
        this.f27575w = null;
        this.f27576x = null;
        this.f27578z = null;
        this.f27548A = null;
        this.f27549B = null;
        this.f27572t = 0L;
        this.f27552E = false;
        this.f27574v = null;
        this.f27554b.clear();
        this.f27557e.m44027a(this);
    }

    /* renamed from: g */
    public final void m42172g() {
        this.f27575w = Thread.currentThread();
        this.f27572t = C11371qD.m33717a();
        boolean z = false;
        while (!this.f27552E && this.f27550C != null && !(z = this.f27550C.mo44556a())) {
            this.f27570r = m42180a(this.f27570r);
            this.f27550C = m42175d();
            if (this.f27570r == EnumC8109mZ.SOURCE) {
                this.f27571s = EnumC8108mY.SWITCH_TO_SOURCE_SERVICE;
                this.f27568p.m33650a((r8<?>) this);
                return;
            }
        }
        if ((this.f27570r == EnumC8109mZ.FINISHED || this.f27552E) && !z) {
            m42174e();
        }
    }

    /* renamed from: h */
    public final void m42171h() {
        int ordinal = this.f27571s.ordinal();
        if (ordinal == 0) {
            this.f27570r = m42180a(EnumC8109mZ.INITIALIZE);
            this.f27550C = m42175d();
        } else if (ordinal != 1) {
            if (ordinal == 2) {
                m42176c();
                return;
            }
            StringBuilder a = C7565hQ.m44562a("Unrecognized run reason: ");
            a.append(this.f27571s);
            throw new IllegalStateException(a.toString());
        }
        m42172g();
    }

    /* renamed from: i */
    public final void m42170i() {
        Throwable th;
        this.f27555c.mo57204a();
        if (this.f27551D) {
            if (this.f27554b.isEmpty()) {
                th = null;
            } else {
                List<Throwable> list = this.f27554b;
                th = list.get(list.size() - 1);
            }
            throw new IllegalStateException("Already notified", th);
        }
        this.f27551D = true;
    }

    @Override // java.lang.Runnable
    public void run() {
        t7<?> t7Var = this.f27549B;
        try {
            try {
                if (this.f27552E) {
                    m42174e();
                    if (t7Var != null) {
                        t7Var.m68466b();
                        return;
                    }
                    return;
                }
                m42171h();
                if (t7Var != null) {
                    t7Var.m68466b();
                }
            } catch (l8 e) {
                throw e;
            }
        }
    }

    /* renamed from: a */
    public final <Data> f9<R> m42179a(Data data, e7 e7Var) {
        C3938cE a = this.f27553a.m42232a(data.getClass());
        l7 l7Var = this.f27567o;
        if (Build.VERSION.SDK_INT >= 26) {
            boolean z = e7Var == EnumC4534do.RESOURCE_DISK_CACHE || this.f27553a.f27473r;
            Boolean bool = (Boolean) l7Var.m44261a(C3470bK.f10365i);
            if (bool == null || (bool.booleanValue() && !z)) {
                l7Var = new C7637iC();
                l7Var.m44260a(this.f27567o);
                l7Var.f25467b.put(C3470bK.f10365i, Boolean.valueOf(z));
            }
        }
        l7 l7Var2 = l7Var;
        AbstractC16659x a2 = this.f27560h.f26081b.f27524e.m33658a((C11413qt) data);
        try {
            return a.m57224a(a2, l7Var2, this.f27564l, this.f27565m, new C8104mU(this, e7Var));
        } finally {
            a2.m22032b();
        }
    }
}

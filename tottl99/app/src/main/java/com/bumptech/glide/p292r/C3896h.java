package com.bumptech.glide.p292r;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.Log;
import com.bumptech.glide.C3420d;
import com.bumptech.glide.C3426e;
import com.bumptech.glide.EnumC3430h;
import com.bumptech.glide.load.EnumC3477a;
import com.bumptech.glide.load.p275o.AbstractC3640v;
import com.bumptech.glide.load.p275o.C3615k;
import com.bumptech.glide.load.p275o.C3633q;
import com.bumptech.glide.load.p281q.p284f.C3801a;
import com.bumptech.glide.p292r.p293j.AbstractC3907h;
import com.bumptech.glide.p292r.p293j.AbstractC3908i;
import com.bumptech.glide.p292r.p294k.AbstractC3919e;
import com.bumptech.glide.p296t.C3933f;
import com.bumptech.glide.p296t.C3939k;
import com.bumptech.glide.p296t.p297l.AbstractC3950c;
import java.util.List;
import java.util.concurrent.Executor;

/* renamed from: com.bumptech.glide.r.h */
/* loaded from: classes.dex */
public final class C3896h<R> implements AbstractC3890c, AbstractC3907h, AbstractC3895g {

    /* renamed from: a */
    private static final boolean f14874a = Log.isLoggable("Request", 2);

    /* renamed from: A */
    private int f14875A;

    /* renamed from: B */
    private int f14876B;

    /* renamed from: C */
    private boolean f14877C;

    /* renamed from: D */
    private RuntimeException f14878D;

    /* renamed from: b */
    private final String f14879b;

    /* renamed from: c */
    private final AbstractC3950c f14880c;

    /* renamed from: d */
    private final Object f14881d;

    /* renamed from: e */
    private final AbstractC3893e<R> f14882e;

    /* renamed from: f */
    private final AbstractC3891d f14883f;

    /* renamed from: g */
    private final Context f14884g;

    /* renamed from: h */
    private final C3426e f14885h;

    /* renamed from: i */
    private final Object f14886i;

    /* renamed from: j */
    private final Class<R> f14887j;

    /* renamed from: k */
    private final AbstractC3888a<?> f14888k;

    /* renamed from: l */
    private final int f14889l;

    /* renamed from: m */
    private final int f14890m;

    /* renamed from: n */
    private final EnumC3430h f14891n;

    /* renamed from: o */
    private final AbstractC3908i<R> f14892o;

    /* renamed from: p */
    private final List<AbstractC3893e<R>> f14893p;

    /* renamed from: q */
    private final AbstractC3919e<? super R> f14894q;

    /* renamed from: r */
    private final Executor f14895r;

    /* renamed from: s */
    private AbstractC3640v<R> f14896s;

    /* renamed from: t */
    private C3615k.C3621d f14897t;

    /* renamed from: u */
    private long f14898u;

    /* renamed from: v */
    private volatile C3615k f14899v;

    /* renamed from: w */
    private EnumC3897a f14900w;

    /* renamed from: x */
    private Drawable f14901x;

    /* renamed from: y */
    private Drawable f14902y;

    /* renamed from: z */
    private Drawable f14903z;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.r.h$a */
    /* loaded from: classes.dex */
    public enum EnumC3897a {
        PENDING,
        RUNNING,
        WAITING_FOR_SIZE,
        COMPLETE,
        FAILED,
        CLEARED
    }

    private C3896h(Context context, C3426e c3426e, Object obj, Object obj2, Class<R> cls, AbstractC3888a<?> abstractC3888a, int i, int i2, EnumC3430h enumC3430h, AbstractC3908i<R> abstractC3908i, AbstractC3893e<R> abstractC3893e, List<AbstractC3893e<R>> list, AbstractC3891d abstractC3891d, C3615k c3615k, AbstractC3919e<? super R> abstractC3919e, Executor executor) {
        this.f14879b = f14874a ? String.valueOf(super.hashCode()) : null;
        this.f14880c = AbstractC3950c.m17482a();
        this.f14881d = obj;
        this.f14884g = context;
        this.f14885h = c3426e;
        this.f14886i = obj2;
        this.f14887j = cls;
        this.f14888k = abstractC3888a;
        this.f14889l = i;
        this.f14890m = i2;
        this.f14891n = enumC3430h;
        this.f14892o = abstractC3908i;
        this.f14882e = abstractC3893e;
        this.f14893p = list;
        this.f14883f = abstractC3891d;
        this.f14899v = c3615k;
        this.f14894q = abstractC3919e;
        this.f14895r = executor;
        this.f14900w = EnumC3897a.PENDING;
        if (this.f14878D != null || !c3426e.mo12742g().mo12745a(C3420d.C3424d.class)) {
            return;
        }
        this.f14878D = new RuntimeException("Glide request origin trace");
    }

    /* renamed from: i */
    private void m17283i() {
        if (!this.f14877C) {
            return;
        }
        throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
    }

    /* renamed from: j */
    private boolean m17284j() {
        AbstractC3891d abstractC3891d = this.f14883f;
        return abstractC3891d == null || abstractC3891d.mo13666j(this);
    }

    /* renamed from: k */
    private boolean m17285k() {
        AbstractC3891d abstractC3891d = this.f14883f;
        return abstractC3891d == null || abstractC3891d.mo13659e(this);
    }

    /* renamed from: l */
    private boolean m17286l() {
        AbstractC3891d abstractC3891d = this.f14883f;
        return abstractC3891d == null || abstractC3891d.mo13661g(this);
    }

    /* renamed from: m */
    private void m17287m() {
        m17283i();
        this.f14880c.mo13746c();
        this.f14892o.mo13679c(this);
        C3615k.C3621d c3621d = this.f14897t;
        if (c3621d != null) {
            c3621d.mo13195a();
            this.f14897t = null;
        }
    }

    /* renamed from: n */
    private Drawable m17288n() {
        if (this.f14901x == null) {
            Drawable mo13640n = this.f14888k.mo13640n();
            this.f14901x = mo13640n;
            if (mo13640n == null && this.f14888k.mo13638m() > 0) {
                this.f14901x = m17292r(this.f14888k.mo13638m());
            }
        }
        return this.f14901x;
    }

    /* renamed from: o */
    private Drawable m17289o() {
        if (this.f14903z == null) {
            Drawable mo13642o = this.f14888k.mo13642o();
            this.f14903z = mo13642o;
            if (mo13642o == null && this.f14888k.mo13643p() > 0) {
                this.f14903z = m17292r(this.f14888k.mo13643p());
            }
        }
        return this.f14903z;
    }

    /* renamed from: p */
    private Drawable m17290p() {
        if (this.f14902y == null) {
            Drawable mo13648u = this.f14888k.mo13648u();
            this.f14902y = mo13648u;
            if (mo13648u == null && this.f14888k.mo13649v() > 0) {
                this.f14902y = m17292r(this.f14888k.mo13649v());
            }
        }
        return this.f14902y;
    }

    /* renamed from: q */
    private boolean m17291q() {
        AbstractC3891d abstractC3891d = this.f14883f;
        return abstractC3891d == null || !abstractC3891d.mo13656c().mo13655b();
    }

    /* renamed from: r */
    private Drawable m17292r(int i) {
        return C3801a.m16841a(this.f14885h, i, this.f14888k.mo13599A() != null ? this.f14888k.mo13599A() : this.f14884g.getTheme());
    }

    /* renamed from: s */
    private void m17293s(String str) {
        Log.v("Request", str + " this: " + this.f14879b);
    }

    /* renamed from: t */
    private static int m17294t(int i, float f) {
        return i == Integer.MIN_VALUE ? i : Math.round(f * i);
    }

    /* renamed from: u */
    private void m17295u() {
        AbstractC3891d abstractC3891d = this.f14883f;
        if (abstractC3891d != null) {
            abstractC3891d.mo13654a(this);
        }
    }

    /* renamed from: v */
    private void m17296v() {
        AbstractC3891d abstractC3891d = this.f14883f;
        if (abstractC3891d != null) {
            abstractC3891d.mo13663i(this);
        }
    }

    /* renamed from: w */
    public static <R> C3896h<R> m17297w(Context context, C3426e c3426e, Object obj, Object obj2, Class<R> cls, AbstractC3888a<?> abstractC3888a, int i, int i2, EnumC3430h enumC3430h, AbstractC3908i<R> abstractC3908i, AbstractC3893e<R> abstractC3893e, List<AbstractC3893e<R>> list, AbstractC3891d abstractC3891d, C3615k c3615k, AbstractC3919e<? super R> abstractC3919e, Executor executor) {
        return new C3896h<>(context, c3426e, obj, obj2, cls, abstractC3888a, i, i2, enumC3430h, abstractC3908i, abstractC3893e, list, abstractC3891d, c3615k, abstractC3919e, executor);
    }

    /* renamed from: x */
    private void m17298x(C3633q c3633q, int i) {
        boolean z;
        this.f14880c.mo13746c();
        synchronized (this.f14881d) {
            c3633q.mo13235k(this.f14878D);
            int mo12743h = this.f14885h.mo12743h();
            if (mo12743h <= i) {
                Log.w("Glide", "Load failed for " + this.f14886i + " with size [" + this.f14875A + "x" + this.f14876B + "]", c3633q);
                if (mo12743h <= 4) {
                    c3633q.mo13231g("Glide");
                }
            }
            this.f14897t = null;
            this.f14900w = EnumC3897a.FAILED;
            boolean z2 = true;
            this.f14877C = true;
            List<AbstractC3893e<R>> list = this.f14893p;
            if (list != null) {
                z = false;
                for (AbstractC3893e<R> abstractC3893e : list) {
                    z |= abstractC3893e.mo6747a(c3633q, this.f14886i, this.f14892o, m17291q());
                }
            } else {
                z = false;
            }
            AbstractC3893e<R> abstractC3893e2 = this.f14882e;
            if (abstractC3893e2 == null || !abstractC3893e2.mo6747a(c3633q, this.f14886i, this.f14892o, m17291q())) {
                z2 = false;
            }
            if (!(z | z2)) {
                m17300z();
            }
            this.f14877C = false;
            m17295u();
        }
    }

    /* renamed from: y */
    private void m17299y(AbstractC3640v<R> abstractC3640v, R r, EnumC3477a enumC3477a, boolean z) {
        boolean z2;
        boolean m17291q = m17291q();
        this.f14900w = EnumC3897a.COMPLETE;
        this.f14896s = abstractC3640v;
        if (this.f14885h.mo12743h() <= 3) {
            Log.d("Glide", "Finished loading " + r.getClass().getSimpleName() + " from " + enumC3477a + " for " + this.f14886i + " with size [" + this.f14875A + "x" + this.f14876B + "] in " + C3933f.m17422a(this.f14898u) + " ms");
        }
        boolean z3 = true;
        this.f14877C = true;
        try {
            List<AbstractC3893e<R>> list = this.f14893p;
            if (list != null) {
                z2 = false;
                for (AbstractC3893e<R> abstractC3893e : list) {
                    z2 |= abstractC3893e.mo6748b(r, this.f14886i, this.f14892o, enumC3477a, m17291q);
                }
            } else {
                z2 = false;
            }
            AbstractC3893e<R> abstractC3893e2 = this.f14882e;
            if (abstractC3893e2 == null || !abstractC3893e2.mo6748b(r, this.f14886i, this.f14892o, enumC3477a, m17291q)) {
                z3 = false;
            }
            if (!(z3 | z2)) {
                this.f14892o.mo12861d(r, this.f14894q.mo13695a(enumC3477a, m17291q));
            }
            this.f14877C = false;
            m17296v();
        } catch (Throwable th) {
            this.f14877C = false;
            throw th;
        }
    }

    /* renamed from: z */
    private void m17300z() {
        if (!m17285k()) {
            return;
        }
        Drawable drawable = null;
        if (this.f14886i == null) {
            drawable = m17289o();
        }
        if (drawable == null) {
            drawable = m17288n();
        }
        if (drawable == null) {
            drawable = m17290p();
        }
        this.f14892o.mo13675g(drawable);
    }

    @Override // com.bumptech.glide.p292r.AbstractC3895g
    /* renamed from: a */
    public void mo13670a(C3633q c3633q) {
        m17298x(c3633q, 5);
    }

    @Override // com.bumptech.glide.p292r.AbstractC3890c
    /* renamed from: b */
    public boolean mo13655b() {
        boolean z;
        synchronized (this.f14881d) {
            z = this.f14900w == EnumC3897a.COMPLETE;
        }
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bumptech.glide.p292r.AbstractC3895g
    /* renamed from: c */
    public void mo13671c(AbstractC3640v<?> abstractC3640v, EnumC3477a enumC3477a, boolean z) {
        this.f14880c.mo13746c();
        AbstractC3640v<?> abstractC3640v2 = null;
        try {
            try {
                synchronized (this.f14881d) {
                    this.f14897t = null;
                    if (abstractC3640v == null) {
                        mo13670a(new C3633q("Expected to receive a Resource<R> with an object of " + this.f14887j + " inside, but instead got null."));
                        return;
                    }
                    Object obj = abstractC3640v.get();
                    try {
                        if (obj != null && this.f14887j.isAssignableFrom(obj.getClass())) {
                            if (m17286l()) {
                                m17299y(abstractC3640v, obj, enumC3477a, z);
                                return;
                            }
                            this.f14896s = null;
                            this.f14900w = EnumC3897a.COMPLETE;
                            this.f14899v.mo13190l(abstractC3640v);
                            return;
                        }
                        this.f14896s = null;
                        StringBuilder sb = new StringBuilder();
                        sb.append("Expected to receive an object of ");
                        sb.append(this.f14887j);
                        sb.append(" but instead got ");
                        sb.append(obj != null ? obj.getClass() : "");
                        sb.append("{");
                        sb.append(obj);
                        sb.append("} inside Resource{");
                        sb.append(abstractC3640v);
                        sb.append("}.");
                        sb.append(obj != null ? "" : " To indicate failure return a null Resource object, rather than a Resource object containing null data.");
                        mo13670a(new C3633q(sb.toString()));
                        this.f14899v.mo13190l(abstractC3640v);
                    } catch (Throwable th) {
                        abstractC3640v2 = abstractC3640v;
                        th = th;
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            if (abstractC3640v2 != null) {
                this.f14899v.mo13190l(abstractC3640v2);
            }
            throw th3;
        }
    }

    @Override // com.bumptech.glide.p292r.AbstractC3890c
    public void clear() {
        synchronized (this.f14881d) {
            m17283i();
            this.f14880c.mo13746c();
            EnumC3897a enumC3897a = this.f14900w;
            EnumC3897a enumC3897a2 = EnumC3897a.CLEARED;
            if (enumC3897a == enumC3897a2) {
                return;
            }
            m17287m();
            AbstractC3640v<R> abstractC3640v = this.f14896s;
            if (abstractC3640v != null) {
                this.f14896s = null;
            } else {
                abstractC3640v = null;
            }
            if (m17284j()) {
                this.f14892o.mo12864k(m17290p());
            }
            this.f14900w = enumC3897a2;
            if (abstractC3640v == null) {
                return;
            }
            this.f14899v.mo13190l(abstractC3640v);
        }
    }

    @Override // com.bumptech.glide.p292r.AbstractC3890c
    /* renamed from: d */
    public boolean mo13658d(AbstractC3890c abstractC3890c) {
        int i;
        int i2;
        Object obj;
        Class<R> cls;
        AbstractC3888a<?> abstractC3888a;
        EnumC3430h enumC3430h;
        int size;
        int i3;
        int i4;
        Object obj2;
        Class<R> cls2;
        AbstractC3888a<?> abstractC3888a2;
        EnumC3430h enumC3430h2;
        int size2;
        if (!(abstractC3890c instanceof C3896h)) {
            return false;
        }
        synchronized (this.f14881d) {
            i = this.f14889l;
            i2 = this.f14890m;
            obj = this.f14886i;
            cls = this.f14887j;
            abstractC3888a = this.f14888k;
            enumC3430h = this.f14891n;
            List<AbstractC3893e<R>> list = this.f14893p;
            size = list != null ? list.size() : 0;
        }
        C3896h c3896h = (C3896h) abstractC3890c;
        synchronized (c3896h.f14881d) {
            i3 = c3896h.f14889l;
            i4 = c3896h.f14890m;
            obj2 = c3896h.f14886i;
            cls2 = c3896h.f14887j;
            abstractC3888a2 = c3896h.f14888k;
            enumC3430h2 = c3896h.f14891n;
            List<AbstractC3893e<R>> list2 = c3896h.f14893p;
            size2 = list2 != null ? list2.size() : 0;
        }
        return i == i3 && i2 == i4 && C3939k.m17443c(obj, obj2) && cls.equals(cls2) && abstractC3888a.equals(abstractC3888a2) && enumC3430h == enumC3430h2 && size == size2;
    }

    @Override // com.bumptech.glide.p292r.p293j.AbstractC3907h
    /* renamed from: e */
    public void mo13673e(int i, int i2) {
        Object obj;
        this.f14880c.mo13746c();
        Object obj2 = this.f14881d;
        synchronized (obj2) {
            try {
                try {
                    boolean z = f14874a;
                    if (z) {
                        m17293s("Got onSizeReady in " + C3933f.m17422a(this.f14898u));
                    }
                    if (this.f14900w == EnumC3897a.WAITING_FOR_SIZE) {
                        EnumC3897a enumC3897a = EnumC3897a.RUNNING;
                        this.f14900w = enumC3897a;
                        float mo13653z = this.f14888k.mo13653z();
                        this.f14875A = m17294t(i, mo13653z);
                        this.f14876B = m17294t(i2, mo13653z);
                        if (z) {
                            m17293s("finished setup for calling load in " + C3933f.m17422a(this.f14898u));
                        }
                        obj = obj2;
                        try {
                            this.f14897t = this.f14899v.mo13189g(this.f14885h, this.f14886i, this.f14888k.mo13652y(), this.f14875A, this.f14876B, this.f14888k.mo13651x(), this.f14887j, this.f14891n, this.f14888k.mo13635k(), this.f14888k.mo13600B(), this.f14888k.mo13608L(), this.f14888k.mo13606H(), this.f14888k.mo13645r(), this.f14888k.mo13604F(), this.f14888k.mo13602D(), this.f14888k.mo13601C(), this.f14888k.mo13644q(), this, this.f14895r);
                            if (this.f14900w != enumC3897a) {
                                this.f14897t = null;
                            }
                            if (z) {
                                m17293s("finished onSizeReady in " + C3933f.m17422a(this.f14898u));
                            }
                        } catch (Throwable th) {
                            th = th;
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
                obj = obj2;
            }
        }
    }

    @Override // com.bumptech.glide.p292r.AbstractC3890c
    /* renamed from: f */
    public boolean mo13660f() {
        boolean z;
        synchronized (this.f14881d) {
            z = this.f14900w == EnumC3897a.CLEARED;
        }
        return z;
    }

    @Override // com.bumptech.glide.p292r.AbstractC3895g
    /* renamed from: g */
    public Object mo13672g() {
        this.f14880c.mo13746c();
        return this.f14881d;
    }

    @Override // com.bumptech.glide.p292r.AbstractC3890c
    /* renamed from: h */
    public void mo13662h() {
        synchronized (this.f14881d) {
            m17283i();
            this.f14880c.mo13746c();
            this.f14898u = C3933f.m17423b();
            if (this.f14886i == null) {
                if (C3939k.m17460t(this.f14889l, this.f14890m)) {
                    this.f14875A = this.f14889l;
                    this.f14876B = this.f14890m;
                }
                m17298x(new C3633q("Received null model"), m17289o() == null ? 5 : 3);
                return;
            }
            EnumC3897a enumC3897a = this.f14900w;
            EnumC3897a enumC3897a2 = EnumC3897a.RUNNING;
            if (enumC3897a == enumC3897a2) {
                throw new IllegalArgumentException("Cannot restart a running request");
            }
            if (enumC3897a == EnumC3897a.COMPLETE) {
                mo13671c(this.f14896s, EnumC3477a.MEMORY_CACHE, false);
                return;
            }
            EnumC3897a enumC3897a3 = EnumC3897a.WAITING_FOR_SIZE;
            this.f14900w = enumC3897a3;
            if (C3939k.m17460t(this.f14889l, this.f14890m)) {
                mo13673e(this.f14889l, this.f14890m);
            } else {
                this.f14892o.mo13682l(this);
            }
            EnumC3897a enumC3897a4 = this.f14900w;
            if ((enumC3897a4 == enumC3897a2 || enumC3897a4 == enumC3897a3) && m17285k()) {
                this.f14892o.mo13676i(m17290p());
            }
            if (f14874a) {
                m17293s("finished run method in " + C3933f.m17422a(this.f14898u));
            }
        }
    }

    @Override // com.bumptech.glide.p292r.AbstractC3890c
    public boolean isComplete() {
        boolean z;
        synchronized (this.f14881d) {
            z = this.f14900w == EnumC3897a.COMPLETE;
        }
        return z;
    }

    @Override // com.bumptech.glide.p292r.AbstractC3890c
    public boolean isRunning() {
        boolean z;
        synchronized (this.f14881d) {
            EnumC3897a enumC3897a = this.f14900w;
            if (enumC3897a != EnumC3897a.RUNNING && enumC3897a != EnumC3897a.WAITING_FOR_SIZE) {
                z = false;
            }
            z = true;
        }
        return z;
    }

    @Override // com.bumptech.glide.p292r.AbstractC3890c
    public void pause() {
        synchronized (this.f14881d) {
            if (isRunning()) {
                clear();
            }
        }
    }
}

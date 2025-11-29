package com.bumptech.glide.p291r;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.Log;
import com.bumptech.glide.C3438d;
import com.bumptech.glide.C3444e;
import com.bumptech.glide.EnumC3448h;
import com.bumptech.glide.load.EnumC3495a;
import com.bumptech.glide.load.p274o.AbstractC3658v;
import com.bumptech.glide.load.p274o.C3633k;
import com.bumptech.glide.load.p274o.C3651q;
import com.bumptech.glide.load.p280q.p283f.C3819a;
import com.bumptech.glide.p291r.p292j.AbstractC3925h;
import com.bumptech.glide.p291r.p292j.AbstractC3926i;
import com.bumptech.glide.p291r.p293k.AbstractC3937e;
import com.bumptech.glide.p295t.C3951f;
import com.bumptech.glide.p295t.C3957k;
import com.bumptech.glide.p295t.p296l.AbstractC3968c;
import java.util.List;
import java.util.concurrent.Executor;

/* renamed from: com.bumptech.glide.r.h */
/* loaded from: classes.dex */
public final class C3914h<R> implements AbstractC3908c, AbstractC3925h, AbstractC3913g {

    /* renamed from: a */
    private static final boolean f14880a = Log.isLoggable("Request", 2);

    /* renamed from: A */
    private int f14881A;

    /* renamed from: B */
    private int f14882B;

    /* renamed from: C */
    private boolean f14883C;

    /* renamed from: D */
    private RuntimeException f14884D;

    /* renamed from: b */
    private final String f14885b;

    /* renamed from: c */
    private final AbstractC3968c f14886c;

    /* renamed from: d */
    private final Object f14887d;

    /* renamed from: e */
    private final AbstractC3911e<R> f14888e;

    /* renamed from: f */
    private final AbstractC3909d f14889f;

    /* renamed from: g */
    private final Context f14890g;

    /* renamed from: h */
    private final C3444e f14891h;

    /* renamed from: i */
    private final Object f14892i;

    /* renamed from: j */
    private final Class<R> f14893j;

    /* renamed from: k */
    private final AbstractC3906a<?> f14894k;

    /* renamed from: l */
    private final int f14895l;

    /* renamed from: m */
    private final int f14896m;

    /* renamed from: n */
    private final EnumC3448h f14897n;

    /* renamed from: o */
    private final AbstractC3926i<R> f14898o;

    /* renamed from: p */
    private final List<AbstractC3911e<R>> f14899p;

    /* renamed from: q */
    private final AbstractC3937e<? super R> f14900q;

    /* renamed from: r */
    private final Executor f14901r;

    /* renamed from: s */
    private AbstractC3658v<R> f14902s;

    /* renamed from: t */
    private C3633k.C3639d f14903t;

    /* renamed from: u */
    private long f14904u;

    /* renamed from: v */
    private volatile C3633k f14905v;

    /* renamed from: w */
    private EnumC3915a f14906w;

    /* renamed from: x */
    private Drawable f14907x;

    /* renamed from: y */
    private Drawable f14908y;

    /* renamed from: z */
    private Drawable f14909z;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.r.h$a */
    /* loaded from: classes.dex */
    public enum EnumC3915a {
        PENDING,
        RUNNING,
        WAITING_FOR_SIZE,
        COMPLETE,
        FAILED,
        CLEARED
    }

    private C3914h(Context context, C3444e c3444e, Object obj, Object obj2, Class<R> cls, AbstractC3906a<?> abstractC3906a, int i, int i2, EnumC3448h enumC3448h, AbstractC3926i<R> abstractC3926i, AbstractC3911e<R> abstractC3911e, List<AbstractC3911e<R>> list, AbstractC3909d abstractC3909d, C3633k c3633k, AbstractC3937e<? super R> abstractC3937e, Executor executor) {
        this.f14885b = f14880a ? String.valueOf(super.hashCode()) : null;
        this.f14886c = AbstractC3968c.m12920a();
        this.f14887d = obj;
        this.f14890g = context;
        this.f14891h = c3444e;
        this.f14892i = obj2;
        this.f14893j = cls;
        this.f14894k = abstractC3906a;
        this.f14895l = i;
        this.f14896m = i2;
        this.f14897n = enumC3448h;
        this.f14898o = abstractC3926i;
        this.f14888e = abstractC3911e;
        this.f14899p = list;
        this.f14889f = abstractC3909d;
        this.f14905v = c3633k;
        this.f14900q = abstractC3937e;
        this.f14901r = executor;
        this.f14906w = EnumC3915a.PENDING;
        if (this.f14884D != null || !c3444e.m14155g().m14152a(C3438d.C3442d.class)) {
            return;
        }
        this.f14884D = new RuntimeException("Glide request origin trace");
    }

    /* renamed from: i */
    private void m13076i() {
        if (!this.f14883C) {
            return;
        }
        throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
    }

    /* renamed from: j */
    private boolean m13075j() {
        AbstractC3909d abstractC3909d = this.f14889f;
        return abstractC3909d == null || abstractC3909d.mo13049j(this);
    }

    /* renamed from: k */
    private boolean m13074k() {
        AbstractC3909d abstractC3909d = this.f14889f;
        return abstractC3909d == null || abstractC3909d.mo13054e(this);
    }

    /* renamed from: l */
    private boolean m13073l() {
        AbstractC3909d abstractC3909d = this.f14889f;
        return abstractC3909d == null || abstractC3909d.mo13052g(this);
    }

    /* renamed from: m */
    private void m13072m() {
        m13076i();
        this.f14886c.mo12918c();
        this.f14898o.mo13031c(this);
        C3633k.C3639d c3639d = this.f14903t;
        if (c3639d != null) {
            c3639d.m13711a();
            this.f14903t = null;
        }
    }

    /* renamed from: n */
    private Drawable m13071n() {
        if (this.f14907x == null) {
            Drawable m13103n = this.f14894k.m13103n();
            this.f14907x = m13103n;
            if (m13103n == null && this.f14894k.m13105m() > 0) {
                this.f14907x = m13067r(this.f14894k.m13105m());
            }
        }
        return this.f14907x;
    }

    /* renamed from: o */
    private Drawable m13070o() {
        if (this.f14909z == null) {
            Drawable m13102o = this.f14894k.m13102o();
            this.f14909z = m13102o;
            if (m13102o == null && this.f14894k.m13101p() > 0) {
                this.f14909z = m13067r(this.f14894k.m13101p());
            }
        }
        return this.f14909z;
    }

    /* renamed from: p */
    private Drawable m13069p() {
        if (this.f14908y == null) {
            Drawable m13096u = this.f14894k.m13096u();
            this.f14908y = m13096u;
            if (m13096u == null && this.f14894k.m13095v() > 0) {
                this.f14908y = m13067r(this.f14894k.m13095v());
            }
        }
        return this.f14908y;
    }

    /* renamed from: q */
    private boolean m13068q() {
        AbstractC3909d abstractC3909d = this.f14889f;
        return abstractC3909d == null || !abstractC3909d.mo13056c().mo13057b();
    }

    /* renamed from: r */
    private Drawable m13067r(int i) {
        return C3819a.m13415a(this.f14891h, i, this.f14894k.m13127A() != null ? this.f14894k.m13127A() : this.f14890g.getTheme());
    }

    /* renamed from: s */
    private void m13066s(String str) {
        Log.v("Request", str + " this: " + this.f14885b);
    }

    /* renamed from: t */
    private static int m13065t(int i, float f) {
        return i == Integer.MIN_VALUE ? i : Math.round(f * i);
    }

    /* renamed from: u */
    private void m13064u() {
        AbstractC3909d abstractC3909d = this.f14889f;
        if (abstractC3909d != null) {
            abstractC3909d.mo13058a(this);
        }
    }

    /* renamed from: v */
    private void m13063v() {
        AbstractC3909d abstractC3909d = this.f14889f;
        if (abstractC3909d != null) {
            abstractC3909d.mo13050i(this);
        }
    }

    /* renamed from: w */
    public static <R> C3914h<R> m13062w(Context context, C3444e c3444e, Object obj, Object obj2, Class<R> cls, AbstractC3906a<?> abstractC3906a, int i, int i2, EnumC3448h enumC3448h, AbstractC3926i<R> abstractC3926i, AbstractC3911e<R> abstractC3911e, List<AbstractC3911e<R>> list, AbstractC3909d abstractC3909d, C3633k c3633k, AbstractC3937e<? super R> abstractC3937e, Executor executor) {
        return new C3914h<>(context, c3444e, obj, obj2, cls, abstractC3906a, i, i2, enumC3448h, abstractC3926i, abstractC3911e, list, abstractC3909d, c3633k, abstractC3937e, executor);
    }

    /* renamed from: x */
    private void m13061x(C3651q c3651q, int i) {
        boolean z;
        this.f14886c.mo12918c();
        synchronized (this.f14887d) {
            c3651q.m13668k(this.f14884D);
            int m14154h = this.f14891h.m14154h();
            if (m14154h <= i) {
                Log.w("Glide", "Load failed for " + this.f14892i + " with size [" + this.f14881A + "x" + this.f14882B + "]", c3651q);
                if (m14154h <= 4) {
                    c3651q.m13672g("Glide");
                }
            }
            this.f14903t = null;
            this.f14906w = EnumC3915a.FAILED;
            boolean z2 = true;
            this.f14883C = true;
            List<AbstractC3911e<R>> list = this.f14899p;
            if (list != null) {
                z = false;
                for (AbstractC3911e<R> abstractC3911e : list) {
                    z |= abstractC3911e.mo13085a(c3651q, this.f14892i, this.f14898o, m13068q());
                }
            } else {
                z = false;
            }
            AbstractC3911e<R> abstractC3911e2 = this.f14888e;
            if (abstractC3911e2 == null || !abstractC3911e2.mo13085a(c3651q, this.f14892i, this.f14898o, m13068q())) {
                z2 = false;
            }
            if (!(z | z2)) {
                m13059z();
            }
            this.f14883C = false;
            m13064u();
        }
    }

    /* renamed from: y */
    private void m13060y(AbstractC3658v<R> abstractC3658v, R r, EnumC3495a enumC3495a, boolean z) {
        boolean z2;
        boolean m13068q = m13068q();
        this.f14906w = EnumC3915a.COMPLETE;
        this.f14902s = abstractC3658v;
        if (this.f14891h.m14154h() <= 3) {
            Log.d("Glide", "Finished loading " + r.getClass().getSimpleName() + " from " + enumC3495a + " for " + this.f14892i + " with size [" + this.f14881A + "x" + this.f14882B + "] in " + C3951f.m12978a(this.f14904u) + " ms");
        }
        boolean z3 = true;
        this.f14883C = true;
        try {
            List<AbstractC3911e<R>> list = this.f14899p;
            if (list != null) {
                z2 = false;
                for (AbstractC3911e<R> abstractC3911e : list) {
                    z2 |= abstractC3911e.mo13084b(r, this.f14892i, this.f14898o, enumC3495a, m13068q);
                }
            } else {
                z2 = false;
            }
            AbstractC3911e<R> abstractC3911e2 = this.f14888e;
            if (abstractC3911e2 == null || !abstractC3911e2.mo13084b(r, this.f14892i, this.f14898o, enumC3495a, m13068q)) {
                z3 = false;
            }
            if (!(z3 | z2)) {
                this.f14898o.mo13033d(r, this.f14900q.mo13002a(enumC3495a, m13068q));
            }
            this.f14883C = false;
            m13063v();
        } catch (Throwable th) {
            this.f14883C = false;
            throw th;
        }
    }

    /* renamed from: z */
    private void m13059z() {
        if (!m13074k()) {
            return;
        }
        Drawable drawable = null;
        if (this.f14892i == null) {
            drawable = m13070o();
        }
        if (drawable == null) {
            drawable = m13071n();
        }
        if (drawable == null) {
            drawable = m13069p();
        }
        this.f14898o.mo13032g(drawable);
    }

    @Override // com.bumptech.glide.p291r.AbstractC3913g
    /* renamed from: a */
    public void mo13079a(C3651q c3651q) {
        m13061x(c3651q, 5);
    }

    @Override // com.bumptech.glide.p291r.AbstractC3908c
    /* renamed from: b */
    public boolean mo13057b() {
        boolean z;
        synchronized (this.f14887d) {
            z = this.f14906w == EnumC3915a.COMPLETE;
        }
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bumptech.glide.p291r.AbstractC3913g
    /* renamed from: c */
    public void mo13078c(AbstractC3658v<?> abstractC3658v, EnumC3495a enumC3495a, boolean z) {
        this.f14886c.mo12918c();
        AbstractC3658v<?> abstractC3658v2 = null;
        try {
            try {
                synchronized (this.f14887d) {
                    this.f14903t = null;
                    if (abstractC3658v == null) {
                        mo13079a(new C3651q("Expected to receive a Resource<R> with an object of " + this.f14893j + " inside, but instead got null."));
                        return;
                    }
                    Object obj = abstractC3658v.get();
                    try {
                        if (obj != null && this.f14893j.isAssignableFrom(obj.getClass())) {
                            if (m13073l()) {
                                m13060y(abstractC3658v, obj, enumC3495a, z);
                                return;
                            }
                            this.f14902s = null;
                            this.f14906w = EnumC3915a.COMPLETE;
                            this.f14905v.m13718l(abstractC3658v);
                            return;
                        }
                        this.f14902s = null;
                        StringBuilder sb = new StringBuilder();
                        sb.append("Expected to receive an object of ");
                        sb.append(this.f14893j);
                        sb.append(" but instead got ");
                        sb.append(obj != null ? obj.getClass() : "");
                        sb.append("{");
                        sb.append(obj);
                        sb.append("} inside Resource{");
                        sb.append(abstractC3658v);
                        sb.append("}.");
                        sb.append(obj != null ? "" : " To indicate failure return a null Resource object, rather than a Resource object containing null data.");
                        mo13079a(new C3651q(sb.toString()));
                        this.f14905v.m13718l(abstractC3658v);
                    } catch (Throwable th) {
                        abstractC3658v2 = abstractC3658v;
                        th = th;
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            if (abstractC3658v2 != null) {
                this.f14905v.m13718l(abstractC3658v2);
            }
            throw th3;
        }
    }

    @Override // com.bumptech.glide.p291r.AbstractC3908c
    public void clear() {
        synchronized (this.f14887d) {
            m13076i();
            this.f14886c.mo12918c();
            EnumC3915a enumC3915a = this.f14906w;
            EnumC3915a enumC3915a2 = EnumC3915a.CLEARED;
            if (enumC3915a == enumC3915a2) {
                return;
            }
            m13072m();
            AbstractC3658v<R> abstractC3658v = this.f14902s;
            if (abstractC3658v != null) {
                this.f14902s = null;
            } else {
                abstractC3658v = null;
            }
            if (m13075j()) {
                this.f14898o.mo13027k(m13069p());
            }
            this.f14906w = enumC3915a2;
            if (abstractC3658v == null) {
                return;
            }
            this.f14905v.m13718l(abstractC3658v);
        }
    }

    @Override // com.bumptech.glide.p291r.AbstractC3908c
    /* renamed from: d */
    public boolean mo13055d(AbstractC3908c abstractC3908c) {
        int i;
        int i2;
        Object obj;
        Class<R> cls;
        AbstractC3906a<?> abstractC3906a;
        EnumC3448h enumC3448h;
        int size;
        int i3;
        int i4;
        Object obj2;
        Class<R> cls2;
        AbstractC3906a<?> abstractC3906a2;
        EnumC3448h enumC3448h2;
        int size2;
        if (!(abstractC3908c instanceof C3914h)) {
            return false;
        }
        synchronized (this.f14887d) {
            i = this.f14895l;
            i2 = this.f14896m;
            obj = this.f14892i;
            cls = this.f14893j;
            abstractC3906a = this.f14894k;
            enumC3448h = this.f14897n;
            List<AbstractC3911e<R>> list = this.f14899p;
            size = list != null ? list.size() : 0;
        }
        C3914h c3914h = (C3914h) abstractC3908c;
        synchronized (c3914h.f14887d) {
            i3 = c3914h.f14895l;
            i4 = c3914h.f14896m;
            obj2 = c3914h.f14892i;
            cls2 = c3914h.f14893j;
            abstractC3906a2 = c3914h.f14894k;
            enumC3448h2 = c3914h.f14897n;
            List<AbstractC3911e<R>> list2 = c3914h.f14899p;
            size2 = list2 != null ? list2.size() : 0;
        }
        return i == i3 && i2 == i4 && C3957k.m12957c(obj, obj2) && cls.equals(cls2) && abstractC3906a.equals(abstractC3906a2) && enumC3448h == enumC3448h2 && size == size2;
    }

    @Override // com.bumptech.glide.p291r.p292j.AbstractC3925h
    /* renamed from: e */
    public void mo13034e(int i, int i2) {
        Object obj;
        this.f14886c.mo12918c();
        Object obj2 = this.f14887d;
        synchronized (obj2) {
            try {
                try {
                    boolean z = f14880a;
                    if (z) {
                        m13066s("Got onSizeReady in " + C3951f.m12978a(this.f14904u));
                    }
                    if (this.f14906w == EnumC3915a.WAITING_FOR_SIZE) {
                        EnumC3915a enumC3915a = EnumC3915a.RUNNING;
                        this.f14906w = enumC3915a;
                        float m13091z = this.f14894k.m13091z();
                        this.f14881A = m13065t(i, m13091z);
                        this.f14882B = m13065t(i2, m13091z);
                        if (z) {
                            m13066s("finished setup for calling load in " + C3951f.m12978a(this.f14904u));
                        }
                        obj = obj2;
                        try {
                            this.f14903t = this.f14905v.m13723g(this.f14891h, this.f14892i, this.f14894k.m13092y(), this.f14881A, this.f14882B, this.f14894k.m13093x(), this.f14893j, this.f14897n, this.f14894k.m13108k(), this.f14894k.m13126B(), this.f14894k.m13116L(), this.f14894k.m13120H(), this.f14894k.m13099r(), this.f14894k.m13122F(), this.f14894k.m13124D(), this.f14894k.m13125C(), this.f14894k.m13100q(), this, this.f14901r);
                            if (this.f14906w != enumC3915a) {
                                this.f14903t = null;
                            }
                            if (z) {
                                m13066s("finished onSizeReady in " + C3951f.m12978a(this.f14904u));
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

    @Override // com.bumptech.glide.p291r.AbstractC3908c
    /* renamed from: f */
    public boolean mo13053f() {
        boolean z;
        synchronized (this.f14887d) {
            z = this.f14906w == EnumC3915a.CLEARED;
        }
        return z;
    }

    @Override // com.bumptech.glide.p291r.AbstractC3913g
    /* renamed from: g */
    public Object mo13077g() {
        this.f14886c.mo12918c();
        return this.f14887d;
    }

    @Override // com.bumptech.glide.p291r.AbstractC3908c
    /* renamed from: h */
    public void mo13051h() {
        synchronized (this.f14887d) {
            m13076i();
            this.f14886c.mo12918c();
            this.f14904u = C3951f.m12977b();
            if (this.f14892i == null) {
                if (C3957k.m12940t(this.f14895l, this.f14896m)) {
                    this.f14881A = this.f14895l;
                    this.f14882B = this.f14896m;
                }
                m13061x(new C3651q("Received null model"), m13070o() == null ? 5 : 3);
                return;
            }
            EnumC3915a enumC3915a = this.f14906w;
            EnumC3915a enumC3915a2 = EnumC3915a.RUNNING;
            if (enumC3915a == enumC3915a2) {
                throw new IllegalArgumentException("Cannot restart a running request");
            }
            if (enumC3915a == EnumC3915a.COMPLETE) {
                mo13078c(this.f14902s, EnumC3495a.MEMORY_CACHE, false);
                return;
            }
            EnumC3915a enumC3915a3 = EnumC3915a.WAITING_FOR_SIZE;
            this.f14906w = enumC3915a3;
            if (C3957k.m12940t(this.f14895l, this.f14896m)) {
                mo13034e(this.f14895l, this.f14896m);
            } else {
                this.f14898o.mo13026l(this);
            }
            EnumC3915a enumC3915a4 = this.f14906w;
            if ((enumC3915a4 == enumC3915a2 || enumC3915a4 == enumC3915a3) && m13074k()) {
                this.f14898o.mo13029i(m13069p());
            }
            if (f14880a) {
                m13066s("finished run method in " + C3951f.m12978a(this.f14904u));
            }
        }
    }

    @Override // com.bumptech.glide.p291r.AbstractC3908c
    public boolean isComplete() {
        boolean z;
        synchronized (this.f14887d) {
            z = this.f14906w == EnumC3915a.COMPLETE;
        }
        return z;
    }

    @Override // com.bumptech.glide.p291r.AbstractC3908c
    public boolean isRunning() {
        boolean z;
        synchronized (this.f14887d) {
            EnumC3915a enumC3915a = this.f14906w;
            if (enumC3915a != EnumC3915a.RUNNING && enumC3915a != EnumC3915a.WAITING_FOR_SIZE) {
                z = false;
            }
            z = true;
        }
        return z;
    }

    @Override // com.bumptech.glide.p291r.AbstractC3908c
    public void pause() {
        synchronized (this.f14887d) {
            if (isRunning()) {
                clear();
            }
        }
    }
}

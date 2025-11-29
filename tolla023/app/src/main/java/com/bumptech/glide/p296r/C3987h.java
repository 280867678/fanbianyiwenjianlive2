package com.bumptech.glide.p296r;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.Log;
import com.bumptech.glide.C3511d;
import com.bumptech.glide.C3517e;
import com.bumptech.glide.EnumC3521h;
import com.bumptech.glide.load.EnumC3568a;
import com.bumptech.glide.load.p279o.AbstractC3731v;
import com.bumptech.glide.load.p279o.C3706k;
import com.bumptech.glide.load.p279o.C3724q;
import com.bumptech.glide.load.p285q.p288f.C3892a;
import com.bumptech.glide.p296r.p297j.AbstractC3998h;
import com.bumptech.glide.p296r.p297j.AbstractC3999i;
import com.bumptech.glide.p296r.p298k.AbstractC4010e;
import com.bumptech.glide.p300t.C4024f;
import com.bumptech.glide.p300t.C4030k;
import com.bumptech.glide.p300t.p301l.AbstractC4041c;
import java.util.List;
import java.util.concurrent.Executor;

/* renamed from: com.bumptech.glide.r.h */
/* loaded from: classes.dex */
public final class C3987h<R> implements AbstractC3981c, AbstractC3998h, AbstractC3986g {

    /* renamed from: a */
    private static final boolean f15053a = Log.isLoggable("Request", 2);

    /* renamed from: A */
    private int f15054A;

    /* renamed from: B */
    private int f15055B;

    /* renamed from: C */
    private boolean f15056C;

    /* renamed from: D */
    private RuntimeException f15057D;

    /* renamed from: b */
    private final String f15058b;

    /* renamed from: c */
    private final AbstractC4041c f15059c;

    /* renamed from: d */
    private final Object f15060d;

    /* renamed from: e */
    private final AbstractC3984e<R> f15061e;

    /* renamed from: f */
    private final AbstractC3982d f15062f;

    /* renamed from: g */
    private final Context f15063g;

    /* renamed from: h */
    private final C3517e f15064h;

    /* renamed from: i */
    private final Object f15065i;

    /* renamed from: j */
    private final Class<R> f15066j;

    /* renamed from: k */
    private final AbstractC3979a<?> f15067k;

    /* renamed from: l */
    private final int f15068l;

    /* renamed from: m */
    private final int f15069m;

    /* renamed from: n */
    private final EnumC3521h f15070n;

    /* renamed from: o */
    private final AbstractC3999i<R> f15071o;

    /* renamed from: p */
    private final List<AbstractC3984e<R>> f15072p;

    /* renamed from: q */
    private final AbstractC4010e<? super R> f15073q;

    /* renamed from: r */
    private final Executor f15074r;

    /* renamed from: s */
    private AbstractC3731v<R> f15075s;

    /* renamed from: t */
    private C3706k.C3712d f15076t;

    /* renamed from: u */
    private long f15077u;

    /* renamed from: v */
    private volatile C3706k f15078v;

    /* renamed from: w */
    private EnumC3988a f15079w;

    /* renamed from: x */
    private Drawable f15080x;

    /* renamed from: y */
    private Drawable f15081y;

    /* renamed from: z */
    private Drawable f15082z;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.r.h$a */
    /* loaded from: classes.dex */
    public enum EnumC3988a {
        PENDING,
        RUNNING,
        WAITING_FOR_SIZE,
        COMPLETE,
        FAILED,
        CLEARED
    }

    private C3987h(Context context, C3517e c3517e, Object obj, Object obj2, Class<R> cls, AbstractC3979a<?> abstractC3979a, int i, int i2, EnumC3521h enumC3521h, AbstractC3999i<R> abstractC3999i, AbstractC3984e<R> abstractC3984e, List<AbstractC3984e<R>> list, AbstractC3982d abstractC3982d, C3706k c3706k, AbstractC4010e<? super R> abstractC4010e, Executor executor) {
        this.f15058b = f15053a ? String.valueOf(super.hashCode()) : null;
        this.f15059c = AbstractC4041c.m13831a();
        this.f15060d = obj;
        this.f15063g = context;
        this.f15064h = c3517e;
        this.f15065i = obj2;
        this.f15066j = cls;
        this.f15067k = abstractC3979a;
        this.f15068l = i;
        this.f15069m = i2;
        this.f15070n = enumC3521h;
        this.f15071o = abstractC3999i;
        this.f15061e = abstractC3984e;
        this.f15072p = list;
        this.f15062f = abstractC3982d;
        this.f15078v = c3706k;
        this.f15073q = abstractC4010e;
        this.f15074r = executor;
        this.f15079w = EnumC3988a.PENDING;
        if (this.f15057D != null || !c3517e.m15066g().m15063a(C3511d.C3515d.class)) {
            return;
        }
        this.f15057D = new RuntimeException("Glide request origin trace");
    }

    /* renamed from: i */
    private void m13987i() {
        if (!this.f15056C) {
            return;
        }
        throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
    }

    /* renamed from: j */
    private boolean m13986j() {
        AbstractC3982d abstractC3982d = this.f15062f;
        return abstractC3982d == null || abstractC3982d.mo13960j(this);
    }

    /* renamed from: k */
    private boolean m13985k() {
        AbstractC3982d abstractC3982d = this.f15062f;
        return abstractC3982d == null || abstractC3982d.mo13965e(this);
    }

    /* renamed from: l */
    private boolean m13984l() {
        AbstractC3982d abstractC3982d = this.f15062f;
        return abstractC3982d == null || abstractC3982d.mo13963g(this);
    }

    /* renamed from: m */
    private void m13983m() {
        m13987i();
        this.f15059c.mo13829c();
        this.f15071o.mo13942c(this);
        C3706k.C3712d c3712d = this.f15076t;
        if (c3712d != null) {
            c3712d.m14622a();
            this.f15076t = null;
        }
    }

    /* renamed from: n */
    private Drawable m13982n() {
        if (this.f15080x == null) {
            Drawable m14012p = this.f15067k.m14012p();
            this.f15080x = m14012p;
            if (m14012p == null && this.f15067k.m14014o() > 0) {
                this.f15080x = m13978r(this.f15067k.m14014o());
            }
        }
        return this.f15080x;
    }

    /* renamed from: o */
    private Drawable m13981o() {
        if (this.f15082z == null) {
            Drawable m14011q = this.f15067k.m14011q();
            this.f15082z = m14011q;
            if (m14011q == null && this.f15067k.m14010r() > 0) {
                this.f15082z = m13978r(this.f15067k.m14010r());
            }
        }
        return this.f15082z;
    }

    /* renamed from: p */
    private Drawable m13980p() {
        if (this.f15081y == null) {
            Drawable m14005w = this.f15067k.m14005w();
            this.f15081y = m14005w;
            if (m14005w == null && this.f15067k.m14004x() > 0) {
                this.f15081y = m13978r(this.f15067k.m14004x());
            }
        }
        return this.f15081y;
    }

    /* renamed from: q */
    private boolean m13979q() {
        AbstractC3982d abstractC3982d = this.f15062f;
        return abstractC3982d == null || !abstractC3982d.mo13967c().mo13968b();
    }

    /* renamed from: r */
    private Drawable m13978r(int i) {
        return C3892a.m14326a(this.f15064h, i, this.f15067k.m14036C() != null ? this.f15067k.m14036C() : this.f15063g.getTheme());
    }

    /* renamed from: s */
    private void m13977s(String str) {
        Log.v("Request", str + " this: " + this.f15058b);
    }

    /* renamed from: t */
    private static int m13976t(int i, float f) {
        return i == Integer.MIN_VALUE ? i : Math.round(f * i);
    }

    /* renamed from: u */
    private void m13975u() {
        AbstractC3982d abstractC3982d = this.f15062f;
        if (abstractC3982d != null) {
            abstractC3982d.mo13969a(this);
        }
    }

    /* renamed from: v */
    private void m13974v() {
        AbstractC3982d abstractC3982d = this.f15062f;
        if (abstractC3982d != null) {
            abstractC3982d.mo13961i(this);
        }
    }

    /* renamed from: w */
    public static <R> C3987h<R> m13973w(Context context, C3517e c3517e, Object obj, Object obj2, Class<R> cls, AbstractC3979a<?> abstractC3979a, int i, int i2, EnumC3521h enumC3521h, AbstractC3999i<R> abstractC3999i, AbstractC3984e<R> abstractC3984e, List<AbstractC3984e<R>> list, AbstractC3982d abstractC3982d, C3706k c3706k, AbstractC4010e<? super R> abstractC4010e, Executor executor) {
        return new C3987h<>(context, c3517e, obj, obj2, cls, abstractC3979a, i, i2, enumC3521h, abstractC3999i, abstractC3984e, list, abstractC3982d, c3706k, abstractC4010e, executor);
    }

    /* renamed from: x */
    private void m13972x(C3724q c3724q, int i) {
        boolean z;
        this.f15059c.mo13829c();
        synchronized (this.f15060d) {
            c3724q.m14579k(this.f15057D);
            int m15065h = this.f15064h.m15065h();
            if (m15065h <= i) {
                Log.w("Glide", "Load failed for " + this.f15065i + " with size [" + this.f15054A + "x" + this.f15055B + "]", c3724q);
                if (m15065h <= 4) {
                    c3724q.m14583g("Glide");
                }
            }
            this.f15076t = null;
            this.f15079w = EnumC3988a.FAILED;
            boolean z2 = true;
            this.f15056C = true;
            List<AbstractC3984e<R>> list = this.f15072p;
            if (list != null) {
                z = false;
                for (AbstractC3984e<R> abstractC3984e : list) {
                    z |= abstractC3984e.mo13996a(c3724q, this.f15065i, this.f15071o, m13979q());
                }
            } else {
                z = false;
            }
            AbstractC3984e<R> abstractC3984e2 = this.f15061e;
            if (abstractC3984e2 == null || !abstractC3984e2.mo13996a(c3724q, this.f15065i, this.f15071o, m13979q())) {
                z2 = false;
            }
            if (!(z | z2)) {
                m13970z();
            }
            this.f15056C = false;
            m13975u();
        }
    }

    /* renamed from: y */
    private void m13971y(AbstractC3731v<R> abstractC3731v, R r, EnumC3568a enumC3568a, boolean z) {
        boolean z2;
        boolean m13979q = m13979q();
        this.f15079w = EnumC3988a.COMPLETE;
        this.f15075s = abstractC3731v;
        if (this.f15064h.m15065h() <= 3) {
            Log.d("Glide", "Finished loading " + r.getClass().getSimpleName() + " from " + enumC3568a + " for " + this.f15065i + " with size [" + this.f15054A + "x" + this.f15055B + "] in " + C4024f.m13889a(this.f15077u) + " ms");
        }
        boolean z3 = true;
        this.f15056C = true;
        try {
            List<AbstractC3984e<R>> list = this.f15072p;
            if (list != null) {
                z2 = false;
                for (AbstractC3984e<R> abstractC3984e : list) {
                    z2 |= abstractC3984e.mo13995b(r, this.f15065i, this.f15071o, enumC3568a, m13979q);
                }
            } else {
                z2 = false;
            }
            AbstractC3984e<R> abstractC3984e2 = this.f15061e;
            if (abstractC3984e2 == null || !abstractC3984e2.mo13995b(r, this.f15065i, this.f15071o, enumC3568a, m13979q)) {
                z3 = false;
            }
            if (!(z3 | z2)) {
                this.f15071o.mo13944d(r, this.f15073q.mo13913a(enumC3568a, m13979q));
            }
            this.f15056C = false;
            m13974v();
        } catch (Throwable th) {
            this.f15056C = false;
            throw th;
        }
    }

    /* renamed from: z */
    private void m13970z() {
        if (!m13985k()) {
            return;
        }
        Drawable drawable = null;
        if (this.f15065i == null) {
            drawable = m13981o();
        }
        if (drawable == null) {
            drawable = m13982n();
        }
        if (drawable == null) {
            drawable = m13980p();
        }
        this.f15071o.mo13943g(drawable);
    }

    @Override // com.bumptech.glide.p296r.AbstractC3986g
    /* renamed from: a */
    public void mo13990a(C3724q c3724q) {
        m13972x(c3724q, 5);
    }

    @Override // com.bumptech.glide.p296r.AbstractC3981c
    /* renamed from: b */
    public boolean mo13968b() {
        boolean z;
        synchronized (this.f15060d) {
            z = this.f15079w == EnumC3988a.COMPLETE;
        }
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bumptech.glide.p296r.AbstractC3986g
    /* renamed from: c */
    public void mo13989c(AbstractC3731v<?> abstractC3731v, EnumC3568a enumC3568a, boolean z) {
        this.f15059c.mo13829c();
        AbstractC3731v<?> abstractC3731v2 = null;
        try {
            try {
                synchronized (this.f15060d) {
                    this.f15076t = null;
                    if (abstractC3731v == null) {
                        mo13990a(new C3724q("Expected to receive a Resource<R> with an object of " + this.f15066j + " inside, but instead got null."));
                        return;
                    }
                    Object obj = abstractC3731v.get();
                    try {
                        if (obj != null && this.f15066j.isAssignableFrom(obj.getClass())) {
                            if (m13984l()) {
                                m13971y(abstractC3731v, obj, enumC3568a, z);
                                return;
                            }
                            this.f15075s = null;
                            this.f15079w = EnumC3988a.COMPLETE;
                            this.f15078v.m14629l(abstractC3731v);
                            return;
                        }
                        this.f15075s = null;
                        StringBuilder sb = new StringBuilder();
                        sb.append("Expected to receive an object of ");
                        sb.append(this.f15066j);
                        sb.append(" but instead got ");
                        sb.append(obj != null ? obj.getClass() : "");
                        sb.append("{");
                        sb.append(obj);
                        sb.append("} inside Resource{");
                        sb.append(abstractC3731v);
                        sb.append("}.");
                        sb.append(obj != null ? "" : " To indicate failure return a null Resource object, rather than a Resource object containing null data.");
                        mo13990a(new C3724q(sb.toString()));
                        this.f15078v.m14629l(abstractC3731v);
                    } catch (Throwable th) {
                        abstractC3731v2 = abstractC3731v;
                        th = th;
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            if (abstractC3731v2 != null) {
                this.f15078v.m14629l(abstractC3731v2);
            }
            throw th3;
        }
    }

    @Override // com.bumptech.glide.p296r.AbstractC3981c
    public void clear() {
        synchronized (this.f15060d) {
            m13987i();
            this.f15059c.mo13829c();
            EnumC3988a enumC3988a = this.f15079w;
            EnumC3988a enumC3988a2 = EnumC3988a.CLEARED;
            if (enumC3988a == enumC3988a2) {
                return;
            }
            m13983m();
            AbstractC3731v<R> abstractC3731v = this.f15075s;
            if (abstractC3731v != null) {
                this.f15075s = null;
            } else {
                abstractC3731v = null;
            }
            if (m13986j()) {
                this.f15071o.mo13938k(m13980p());
            }
            this.f15079w = enumC3988a2;
            if (abstractC3731v == null) {
                return;
            }
            this.f15078v.m14629l(abstractC3731v);
        }
    }

    @Override // com.bumptech.glide.p296r.AbstractC3981c
    /* renamed from: d */
    public boolean mo13966d(AbstractC3981c abstractC3981c) {
        int i;
        int i2;
        Object obj;
        Class<R> cls;
        AbstractC3979a<?> abstractC3979a;
        EnumC3521h enumC3521h;
        int size;
        int i3;
        int i4;
        Object obj2;
        Class<R> cls2;
        AbstractC3979a<?> abstractC3979a2;
        EnumC3521h enumC3521h2;
        int size2;
        if (!(abstractC3981c instanceof C3987h)) {
            return false;
        }
        synchronized (this.f15060d) {
            i = this.f15068l;
            i2 = this.f15069m;
            obj = this.f15065i;
            cls = this.f15066j;
            abstractC3979a = this.f15067k;
            enumC3521h = this.f15070n;
            List<AbstractC3984e<R>> list = this.f15072p;
            size = list != null ? list.size() : 0;
        }
        C3987h c3987h = (C3987h) abstractC3981c;
        synchronized (c3987h.f15060d) {
            i3 = c3987h.f15068l;
            i4 = c3987h.f15069m;
            obj2 = c3987h.f15065i;
            cls2 = c3987h.f15066j;
            abstractC3979a2 = c3987h.f15067k;
            enumC3521h2 = c3987h.f15070n;
            List<AbstractC3984e<R>> list2 = c3987h.f15072p;
            size2 = list2 != null ? list2.size() : 0;
        }
        return i == i3 && i2 == i4 && C4030k.m13868c(obj, obj2) && cls.equals(cls2) && abstractC3979a.equals(abstractC3979a2) && enumC3521h == enumC3521h2 && size == size2;
    }

    @Override // com.bumptech.glide.p296r.p297j.AbstractC3998h
    /* renamed from: e */
    public void mo13945e(int i, int i2) {
        Object obj;
        this.f15059c.mo13829c();
        Object obj2 = this.f15060d;
        synchronized (obj2) {
            try {
                try {
                    boolean z = f15053a;
                    if (z) {
                        m13977s("Got onSizeReady in " + C4024f.m13889a(this.f15077u));
                    }
                    if (this.f15079w == EnumC3988a.WAITING_FOR_SIZE) {
                        EnumC3988a enumC3988a = EnumC3988a.RUNNING;
                        this.f15079w = enumC3988a;
                        float m14037B = this.f15067k.m14037B();
                        this.f15054A = m13976t(i, m14037B);
                        this.f15055B = m13976t(i2, m14037B);
                        if (z) {
                            m13977s("finished setup for calling load in " + C4024f.m13889a(this.f15077u));
                        }
                        obj = obj2;
                        try {
                            this.f15076t = this.f15078v.m14634g(this.f15064h, this.f15065i, this.f15067k.m14038A(), this.f15054A, this.f15055B, this.f15067k.m14002z(), this.f15066j, this.f15070n, this.f15067k.m14017m(), this.f15067k.m14035D(), this.f15067k.m14025N(), this.f15067k.m14029J(), this.f15067k.m14008t(), this.f15067k.m14031H(), this.f15067k.m14033F(), this.f15067k.m14034E(), this.f15067k.m14009s(), this, this.f15074r);
                            if (this.f15079w != enumC3988a) {
                                this.f15076t = null;
                            }
                            if (z) {
                                m13977s("finished onSizeReady in " + C4024f.m13889a(this.f15077u));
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

    @Override // com.bumptech.glide.p296r.AbstractC3981c
    /* renamed from: f */
    public boolean mo13964f() {
        boolean z;
        synchronized (this.f15060d) {
            z = this.f15079w == EnumC3988a.CLEARED;
        }
        return z;
    }

    @Override // com.bumptech.glide.p296r.AbstractC3986g
    /* renamed from: g */
    public Object mo13988g() {
        this.f15059c.mo13829c();
        return this.f15060d;
    }

    @Override // com.bumptech.glide.p296r.AbstractC3981c
    /* renamed from: h */
    public void mo13962h() {
        synchronized (this.f15060d) {
            m13987i();
            this.f15059c.mo13829c();
            this.f15077u = C4024f.m13888b();
            if (this.f15065i == null) {
                if (C4030k.m13851t(this.f15068l, this.f15069m)) {
                    this.f15054A = this.f15068l;
                    this.f15055B = this.f15069m;
                }
                m13972x(new C3724q("Received null model"), m13981o() == null ? 5 : 3);
                return;
            }
            EnumC3988a enumC3988a = this.f15079w;
            EnumC3988a enumC3988a2 = EnumC3988a.RUNNING;
            if (enumC3988a == enumC3988a2) {
                throw new IllegalArgumentException("Cannot restart a running request");
            }
            if (enumC3988a == EnumC3988a.COMPLETE) {
                mo13989c(this.f15075s, EnumC3568a.MEMORY_CACHE, false);
                return;
            }
            EnumC3988a enumC3988a3 = EnumC3988a.WAITING_FOR_SIZE;
            this.f15079w = enumC3988a3;
            if (C4030k.m13851t(this.f15068l, this.f15069m)) {
                mo13945e(this.f15068l, this.f15069m);
            } else {
                this.f15071o.mo13937l(this);
            }
            EnumC3988a enumC3988a4 = this.f15079w;
            if ((enumC3988a4 == enumC3988a2 || enumC3988a4 == enumC3988a3) && m13985k()) {
                this.f15071o.mo13940i(m13980p());
            }
            if (f15053a) {
                m13977s("finished run method in " + C4024f.m13889a(this.f15077u));
            }
        }
    }

    @Override // com.bumptech.glide.p296r.AbstractC3981c
    public boolean isComplete() {
        boolean z;
        synchronized (this.f15060d) {
            z = this.f15079w == EnumC3988a.COMPLETE;
        }
        return z;
    }

    @Override // com.bumptech.glide.p296r.AbstractC3981c
    public boolean isRunning() {
        boolean z;
        synchronized (this.f15060d) {
            EnumC3988a enumC3988a = this.f15079w;
            if (enumC3988a != EnumC3988a.RUNNING && enumC3988a != EnumC3988a.WAITING_FOR_SIZE) {
                z = false;
            }
            z = true;
        }
        return z;
    }

    @Override // com.bumptech.glide.p296r.AbstractC3981c
    public void pause() {
        synchronized (this.f15060d) {
            if (isRunning()) {
                clear();
            }
        }
    }
}

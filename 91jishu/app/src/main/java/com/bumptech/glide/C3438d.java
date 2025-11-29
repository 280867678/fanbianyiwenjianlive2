package com.bumptech.glide;

import android.content.Context;
import com.bumptech.glide.C3445f;
import com.bumptech.glide.ComponentCallbacks2C3436c;
import com.bumptech.glide.load.p274o.C3633k;
import com.bumptech.glide.load.p274o.p275a0.AbstractC3554b;
import com.bumptech.glide.load.p274o.p275a0.AbstractC3559e;
import com.bumptech.glide.load.p274o.p275a0.C3560f;
import com.bumptech.glide.load.p274o.p275a0.C3565j;
import com.bumptech.glide.load.p274o.p275a0.C3568k;
import com.bumptech.glide.load.p274o.p276b0.AbstractC3578a;
import com.bumptech.glide.load.p274o.p276b0.AbstractC3591h;
import com.bumptech.glide.load.p274o.p276b0.C3588f;
import com.bumptech.glide.load.p274o.p276b0.C3590g;
import com.bumptech.glide.load.p274o.p276b0.C3593i;
import com.bumptech.glide.load.p274o.p277c0.ExecutorServiceC3601a;
import com.bumptech.glide.manager.AbstractC3858d;
import com.bumptech.glide.manager.C3861f;
import com.bumptech.glide.manager.C3872p;
import com.bumptech.glide.p291r.AbstractC3911e;
import com.bumptech.glide.p291r.C3912f;
import com.bumptech.glide.p295t.C3956j;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p006b.p020d.C0926a;

/* renamed from: com.bumptech.glide.d */
/* loaded from: classes.dex */
public final class C3438d {

    /* renamed from: c */
    private C3633k f13856c;

    /* renamed from: d */
    private AbstractC3559e f13857d;

    /* renamed from: e */
    private AbstractC3554b f13858e;

    /* renamed from: f */
    private AbstractC3591h f13859f;

    /* renamed from: g */
    private ExecutorServiceC3601a f13860g;

    /* renamed from: h */
    private ExecutorServiceC3601a f13861h;

    /* renamed from: i */
    private AbstractC3578a.AbstractC3579a f13862i;

    /* renamed from: j */
    private C3593i f13863j;

    /* renamed from: k */
    private AbstractC3858d f13864k;

    /* renamed from: n */
    private C3872p.AbstractC3874b f13867n;

    /* renamed from: o */
    private ExecutorServiceC3601a f13868o;

    /* renamed from: p */
    private boolean f13869p;

    /* renamed from: q */
    private List<AbstractC3911e<Object>> f13870q;

    /* renamed from: a */
    private final Map<Class<?>, AbstractC3852m<?, ?>> f13854a = new C0926a();

    /* renamed from: b */
    private final C3445f.C3446a f13855b = new C3445f.C3446a();

    /* renamed from: l */
    private int f13865l = 4;

    /* renamed from: m */
    private ComponentCallbacks2C3436c.AbstractC3437a f13866m = new C3439a();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.d$a */
    /* loaded from: classes.dex */
    public class C3439a implements ComponentCallbacks2C3436c.AbstractC3437a {
        C3439a() {
            C3438d.this = r1;
        }

        @Override // com.bumptech.glide.ComponentCallbacks2C3436c.AbstractC3437a
        /* renamed from: a */
        public C3912f mo14162a() {
            return new C3912f();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.d$b */
    /* loaded from: classes.dex */
    public class C3440b implements ComponentCallbacks2C3436c.AbstractC3437a {

        /* renamed from: a */
        final /* synthetic */ C3912f f13872a;

        C3440b(C3912f c3912f) {
            C3438d.this = r1;
            this.f13872a = c3912f;
        }

        @Override // com.bumptech.glide.ComponentCallbacks2C3436c.AbstractC3437a
        /* renamed from: a */
        public C3912f mo14162a() {
            C3912f c3912f = this.f13872a;
            return c3912f != null ? c3912f : new C3912f();
        }
    }

    /* renamed from: com.bumptech.glide.d$c */
    /* loaded from: classes.dex */
    public static final class C3441c {
        C3441c() {
        }
    }

    /* renamed from: com.bumptech.glide.d$d */
    /* loaded from: classes.dex */
    public static final class C3442d {
    }

    /* renamed from: com.bumptech.glide.d$e */
    /* loaded from: classes.dex */
    public static final class C3443e {
        private C3443e() {
        }
    }

    /* renamed from: a */
    public ComponentCallbacks2C3436c m14169a(Context context) {
        if (this.f13860g == null) {
            this.f13860g = ExecutorServiceC3601a.m13801g();
        }
        if (this.f13861h == null) {
            this.f13861h = ExecutorServiceC3601a.m13803e();
        }
        if (this.f13868o == null) {
            this.f13868o = ExecutorServiceC3601a.m13805c();
        }
        if (this.f13863j == null) {
            this.f13863j = new C3593i.C3594a(context).m13814a();
        }
        if (this.f13864k == null) {
            this.f13864k = new C3861f();
        }
        if (this.f13857d == null) {
            int m13819b = this.f13863j.m13819b();
            if (m13819b > 0) {
                this.f13857d = new C3568k(m13819b);
            } else {
                this.f13857d = new C3560f();
            }
        }
        if (this.f13858e == null) {
            this.f13858e = new C3565j(this.f13863j.m13820a());
        }
        if (this.f13859f == null) {
            this.f13859f = new C3590g(this.f13863j.m13817d());
        }
        if (this.f13862i == null) {
            this.f13862i = new C3588f(context);
        }
        if (this.f13856c == null) {
            this.f13856c = new C3633k(this.f13859f, this.f13862i, this.f13861h, this.f13860g, ExecutorServiceC3601a.m13800h(), this.f13868o, this.f13869p);
        }
        List<AbstractC3911e<Object>> list = this.f13870q;
        this.f13870q = list == null ? Collections.emptyList() : Collections.unmodifiableList(list);
        C3445f m14150b = this.f13855b.m14150b();
        return new ComponentCallbacks2C3436c(context, this.f13856c, this.f13859f, this.f13857d, this.f13858e, new C3872p(this.f13867n, m14150b), this.f13864k, this.f13865l, this.f13866m, this.f13854a, this.f13870q, m14150b);
    }

    /* renamed from: b */
    public C3438d m14168b(ExecutorServiceC3601a executorServiceC3601a) {
        this.f13868o = executorServiceC3601a;
        return this;
    }

    /* renamed from: c */
    public C3438d m14167c(AbstractC3559e abstractC3559e) {
        this.f13857d = abstractC3559e;
        return this;
    }

    /* renamed from: d */
    public C3438d m14166d(ComponentCallbacks2C3436c.AbstractC3437a abstractC3437a) {
        this.f13866m = (ComponentCallbacks2C3436c.AbstractC3437a) C3956j.m12961d(abstractC3437a);
        return this;
    }

    /* renamed from: e */
    public C3438d m14165e(C3912f c3912f) {
        return m14166d(new C3440b(c3912f));
    }

    /* renamed from: f */
    public C3438d m14164f(AbstractC3591h abstractC3591h) {
        this.f13859f = abstractC3591h;
        return this;
    }

    /* renamed from: g */
    public void m14163g(C3872p.AbstractC3874b abstractC3874b) {
        this.f13867n = abstractC3874b;
    }
}

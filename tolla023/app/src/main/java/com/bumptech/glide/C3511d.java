package com.bumptech.glide;

import android.content.Context;
import com.bumptech.glide.C3518f;
import com.bumptech.glide.ComponentCallbacks2C3509c;
import com.bumptech.glide.load.p279o.C3706k;
import com.bumptech.glide.load.p279o.p280a0.AbstractC3627b;
import com.bumptech.glide.load.p279o.p280a0.AbstractC3632e;
import com.bumptech.glide.load.p279o.p280a0.C3633f;
import com.bumptech.glide.load.p279o.p280a0.C3638j;
import com.bumptech.glide.load.p279o.p280a0.C3641k;
import com.bumptech.glide.load.p279o.p281b0.AbstractC3651a;
import com.bumptech.glide.load.p279o.p281b0.AbstractC3664h;
import com.bumptech.glide.load.p279o.p281b0.C3661f;
import com.bumptech.glide.load.p279o.p281b0.C3663g;
import com.bumptech.glide.load.p279o.p281b0.C3666i;
import com.bumptech.glide.load.p279o.p282c0.ExecutorServiceC3674a;
import com.bumptech.glide.manager.AbstractC3931d;
import com.bumptech.glide.manager.C3934f;
import com.bumptech.glide.manager.C3945p;
import com.bumptech.glide.p296r.AbstractC3984e;
import com.bumptech.glide.p296r.C3985f;
import com.bumptech.glide.p300t.C4029j;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p006b.p020d.C0934a;

/* renamed from: com.bumptech.glide.d */
/* loaded from: classes.dex */
public final class C3511d {

    /* renamed from: c */
    private C3706k f14029c;

    /* renamed from: d */
    private AbstractC3632e f14030d;

    /* renamed from: e */
    private AbstractC3627b f14031e;

    /* renamed from: f */
    private AbstractC3664h f14032f;

    /* renamed from: g */
    private ExecutorServiceC3674a f14033g;

    /* renamed from: h */
    private ExecutorServiceC3674a f14034h;

    /* renamed from: i */
    private AbstractC3651a.AbstractC3652a f14035i;

    /* renamed from: j */
    private C3666i f14036j;

    /* renamed from: k */
    private AbstractC3931d f14037k;

    /* renamed from: n */
    private C3945p.AbstractC3947b f14040n;

    /* renamed from: o */
    private ExecutorServiceC3674a f14041o;

    /* renamed from: p */
    private boolean f14042p;

    /* renamed from: q */
    private List<AbstractC3984e<Object>> f14043q;

    /* renamed from: a */
    private final Map<Class<?>, AbstractC3925m<?, ?>> f14027a = new C0934a();

    /* renamed from: b */
    private final C3518f.C3519a f14028b = new C3518f.C3519a();

    /* renamed from: l */
    private int f14038l = 4;

    /* renamed from: m */
    private ComponentCallbacks2C3509c.AbstractC3510a f14039m = new C3512a();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.d$a */
    /* loaded from: classes.dex */
    public class C3512a implements ComponentCallbacks2C3509c.AbstractC3510a {
        C3512a() {
            C3511d.this = r1;
        }

        @Override // com.bumptech.glide.ComponentCallbacks2C3509c.AbstractC3510a
        /* renamed from: a */
        public C3985f mo15073a() {
            return new C3985f();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.d$b */
    /* loaded from: classes.dex */
    public class C3513b implements ComponentCallbacks2C3509c.AbstractC3510a {

        /* renamed from: a */
        final /* synthetic */ C3985f f14045a;

        C3513b(C3985f c3985f) {
            C3511d.this = r1;
            this.f14045a = c3985f;
        }

        @Override // com.bumptech.glide.ComponentCallbacks2C3509c.AbstractC3510a
        /* renamed from: a */
        public C3985f mo15073a() {
            C3985f c3985f = this.f14045a;
            return c3985f != null ? c3985f : new C3985f();
        }
    }

    /* renamed from: com.bumptech.glide.d$c */
    /* loaded from: classes.dex */
    public static final class C3514c {
        C3514c() {
        }
    }

    /* renamed from: com.bumptech.glide.d$d */
    /* loaded from: classes.dex */
    public static final class C3515d {
    }

    /* renamed from: com.bumptech.glide.d$e */
    /* loaded from: classes.dex */
    public static final class C3516e {
        private C3516e() {
        }
    }

    /* renamed from: a */
    public ComponentCallbacks2C3509c m15080a(Context context) {
        if (this.f14033g == null) {
            this.f14033g = ExecutorServiceC3674a.m14712g();
        }
        if (this.f14034h == null) {
            this.f14034h = ExecutorServiceC3674a.m14714e();
        }
        if (this.f14041o == null) {
            this.f14041o = ExecutorServiceC3674a.m14716c();
        }
        if (this.f14036j == null) {
            this.f14036j = new C3666i.C3667a(context).m14725a();
        }
        if (this.f14037k == null) {
            this.f14037k = new C3934f();
        }
        if (this.f14030d == null) {
            int m14730b = this.f14036j.m14730b();
            if (m14730b > 0) {
                this.f14030d = new C3641k(m14730b);
            } else {
                this.f14030d = new C3633f();
            }
        }
        if (this.f14031e == null) {
            this.f14031e = new C3638j(this.f14036j.m14731a());
        }
        if (this.f14032f == null) {
            this.f14032f = new C3663g(this.f14036j.m14728d());
        }
        if (this.f14035i == null) {
            this.f14035i = new C3661f(context);
        }
        if (this.f14029c == null) {
            this.f14029c = new C3706k(this.f14032f, this.f14035i, this.f14034h, this.f14033g, ExecutorServiceC3674a.m14711h(), this.f14041o, this.f14042p);
        }
        List<AbstractC3984e<Object>> list = this.f14043q;
        this.f14043q = list == null ? Collections.emptyList() : Collections.unmodifiableList(list);
        C3518f m15061b = this.f14028b.m15061b();
        return new ComponentCallbacks2C3509c(context, this.f14029c, this.f14032f, this.f14030d, this.f14031e, new C3945p(this.f14040n, m15061b), this.f14037k, this.f14038l, this.f14039m, this.f14027a, this.f14043q, m15061b);
    }

    /* renamed from: b */
    public C3511d m15079b(ExecutorServiceC3674a executorServiceC3674a) {
        this.f14041o = executorServiceC3674a;
        return this;
    }

    /* renamed from: c */
    public C3511d m15078c(AbstractC3632e abstractC3632e) {
        this.f14030d = abstractC3632e;
        return this;
    }

    /* renamed from: d */
    public C3511d m15077d(ComponentCallbacks2C3509c.AbstractC3510a abstractC3510a) {
        this.f14039m = (ComponentCallbacks2C3509c.AbstractC3510a) C4029j.m13872d(abstractC3510a);
        return this;
    }

    /* renamed from: e */
    public C3511d m15076e(C3985f c3985f) {
        return m15077d(new C3513b(c3985f));
    }

    /* renamed from: f */
    public C3511d m15075f(AbstractC3664h abstractC3664h) {
        this.f14032f = abstractC3664h;
        return this;
    }

    /* renamed from: g */
    public void m15074g(C3945p.AbstractC3947b abstractC3947b) {
        this.f14040n = abstractC3947b;
    }
}

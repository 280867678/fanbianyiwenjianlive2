package com.bumptech.glide;

import android.content.Context;
import com.bumptech.glide.C3427f;
import com.bumptech.glide.ComponentCallbacks2C3418c;
import com.bumptech.glide.load.p275o.C3615k;
import com.bumptech.glide.load.p275o.p276a0.AbstractC3536b;
import com.bumptech.glide.load.p275o.p276a0.AbstractC3541e;
import com.bumptech.glide.load.p275o.p276a0.C3542f;
import com.bumptech.glide.load.p275o.p276a0.C3547j;
import com.bumptech.glide.load.p275o.p276a0.C3550k;
import com.bumptech.glide.load.p275o.p277b0.AbstractC3560a;
import com.bumptech.glide.load.p275o.p277b0.AbstractC3573h;
import com.bumptech.glide.load.p275o.p277b0.C3570f;
import com.bumptech.glide.load.p275o.p277b0.C3572g;
import com.bumptech.glide.load.p275o.p277b0.C3575i;
import com.bumptech.glide.load.p275o.p278c0.ExecutorServiceC3583a;
import com.bumptech.glide.manager.AbstractC3840d;
import com.bumptech.glide.manager.C3843f;
import com.bumptech.glide.manager.C3854p;
import com.bumptech.glide.p292r.AbstractC3893e;
import com.bumptech.glide.p292r.C3894f;
import com.bumptech.glide.p296t.C3938j;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p006b.p020d.C0908a;

/* renamed from: com.bumptech.glide.d */
/* loaded from: classes.dex */
public final class C3420d {

    /* renamed from: c */
    private C3615k f13850c;

    /* renamed from: d */
    private AbstractC3541e f13851d;

    /* renamed from: e */
    private AbstractC3536b f13852e;

    /* renamed from: f */
    private AbstractC3573h f13853f;

    /* renamed from: g */
    private ExecutorServiceC3583a f13854g;

    /* renamed from: h */
    private ExecutorServiceC3583a f13855h;

    /* renamed from: i */
    private AbstractC3560a.AbstractC3561a f13856i;

    /* renamed from: j */
    private C3575i f13857j;

    /* renamed from: k */
    private AbstractC3840d f13858k;

    /* renamed from: n */
    private C3854p.AbstractC3856b f13861n;

    /* renamed from: o */
    private ExecutorServiceC3583a f13862o;

    /* renamed from: p */
    private boolean f13863p;

    /* renamed from: q */
    private List<AbstractC3893e<Object>> f13864q;

    /* renamed from: a */
    private final Map<Class<?>, AbstractC3834m<?, ?>> f13848a = new C0908a();

    /* renamed from: b */
    private final C3427f.C3428a f13849b = new C3427f.C3428a();

    /* renamed from: l */
    private int f13859l = 4;

    /* renamed from: m */
    private ComponentCallbacks2C3418c.AbstractC3419a f13860m = new C3421a();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.d$a */
    /* loaded from: classes.dex */
    public class C3421a implements ComponentCallbacks2C3418c.AbstractC3419a {
        C3421a() {
            C3420d.this = r1;
        }

        @Override // com.bumptech.glide.ComponentCallbacks2C3418c.AbstractC3419a
        /* renamed from: a */
        public C3894f mo12728a() {
            return new C3894f();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.d$b */
    /* loaded from: classes.dex */
    public class C3422b implements ComponentCallbacks2C3418c.AbstractC3419a {

        /* renamed from: a */
        final /* synthetic */ C3894f f13866a;

        C3422b(C3894f c3894f) {
            C3420d.this = r1;
            this.f13866a = c3894f;
        }

        @Override // com.bumptech.glide.ComponentCallbacks2C3418c.AbstractC3419a
        /* renamed from: a */
        public C3894f mo12728a() {
            C3894f c3894f = this.f13866a;
            return c3894f != null ? c3894f : new C3894f();
        }
    }

    /* renamed from: com.bumptech.glide.d$c */
    /* loaded from: classes.dex */
    public static final class C3423c {
        C3423c() {
        }
    }

    /* renamed from: com.bumptech.glide.d$d */
    /* loaded from: classes.dex */
    public static final class C3424d {
    }

    /* renamed from: com.bumptech.glide.d$e */
    /* loaded from: classes.dex */
    public static final class C3425e {
        private C3425e() {
        }
    }

    /* renamed from: a */
    public ComponentCallbacks2C3418c mo12729a(Context context) {
        if (this.f13854g == null) {
            this.f13854g = ExecutorServiceC3583a.m16219g();
        }
        if (this.f13855h == null) {
            this.f13855h = ExecutorServiceC3583a.m16217e();
        }
        if (this.f13862o == null) {
            this.f13862o = ExecutorServiceC3583a.m16215c();
        }
        if (this.f13857j == null) {
            this.f13857j = new C3575i.C3576a(context).mo13099a();
        }
        if (this.f13858k == null) {
            this.f13858k = new C3843f();
        }
        if (this.f13851d == null) {
            int mo13097b = this.f13857j.mo13097b();
            if (mo13097b > 0) {
                this.f13851d = new C3550k(mo13097b);
            } else {
                this.f13851d = new C3542f();
            }
        }
        if (this.f13852e == null) {
            this.f13852e = new C3547j(this.f13857j.mo13096a());
        }
        if (this.f13853f == null) {
            this.f13853f = new C3572g(this.f13857j.mo13098d());
        }
        if (this.f13856i == null) {
            this.f13856i = new C3570f(context);
        }
        if (this.f13850c == null) {
            this.f13850c = new C3615k(this.f13853f, this.f13856i, this.f13855h, this.f13854g, ExecutorServiceC3583a.m16220h(), this.f13862o, this.f13863p);
        }
        List<AbstractC3893e<Object>> list = this.f13864q;
        this.f13864q = list == null ? Collections.emptyList() : Collections.unmodifiableList(list);
        C3427f mo12746b = this.f13849b.mo12746b();
        return new ComponentCallbacks2C3418c(context, this.f13850c, this.f13853f, this.f13851d, this.f13852e, new C3854p(this.f13861n, mo12746b), this.f13858k, this.f13859l, this.f13860m, this.f13848a, this.f13864q, mo12746b);
    }

    /* renamed from: b */
    public C3420d mo12730b(ExecutorServiceC3583a executorServiceC3583a) {
        this.f13862o = executorServiceC3583a;
        return this;
    }

    /* renamed from: c */
    public C3420d mo12731c(AbstractC3541e abstractC3541e) {
        this.f13851d = abstractC3541e;
        return this;
    }

    /* renamed from: d */
    public C3420d mo12732d(ComponentCallbacks2C3418c.AbstractC3419a abstractC3419a) {
        this.f13860m = (ComponentCallbacks2C3418c.AbstractC3419a) C3938j.m17439d(abstractC3419a);
        return this;
    }

    /* renamed from: e */
    public C3420d mo12733e(C3894f c3894f) {
        return mo12732d(new C3422b(c3894f));
    }

    /* renamed from: f */
    public C3420d mo12734f(AbstractC3573h abstractC3573h) {
        this.f13853f = abstractC3573h;
        return this;
    }

    /* renamed from: g */
    public void mo12735g(C3854p.AbstractC3856b abstractC3856b) {
        this.f13861n = abstractC3856b;
    }
}

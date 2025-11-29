package com.bumptech.glide.load.p275o;

import android.util.Log;
import com.bumptech.glide.load.AbstractC3480d;
import com.bumptech.glide.load.AbstractC3519g;
import com.bumptech.glide.load.EnumC3477a;
import com.bumptech.glide.load.data.AbstractC3485d;
import com.bumptech.glide.load.p275o.AbstractC3595f;
import com.bumptech.glide.load.p279p.AbstractC3689n;
import com.bumptech.glide.p296t.C3933f;
import java.util.Collections;
import java.util.List;

/* renamed from: com.bumptech.glide.load.o.z */
/* loaded from: classes.dex */
class C3645z implements AbstractC3595f, AbstractC3595f.AbstractC3596a {

    /* renamed from: a */
    private final C3597g<?> f14401a;

    /* renamed from: b */
    private final AbstractC3595f.AbstractC3596a f14402b;

    /* renamed from: c */
    private int f14403c;

    /* renamed from: d */
    private C3582c f14404d;

    /* renamed from: e */
    private Object f14405e;

    /* renamed from: f */
    private volatile AbstractC3689n.C3690a<?> f14406f;

    /* renamed from: g */
    private C3593d f14407g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.load.o.z$a */
    /* loaded from: classes.dex */
    public class C3646a implements AbstractC3485d.AbstractC3486a<Object> {

        /* renamed from: a */
        final /* synthetic */ AbstractC3689n.C3690a f14408a;

        C3646a(AbstractC3689n.C3690a c3690a) {
            this.f14408a = c3690a;
        }

        @Override // com.bumptech.glide.load.data.AbstractC3485d.AbstractC3486a
        /* renamed from: c */
        public void mo12965c(Exception exc) {
            if (C3645z.this.mo13252g(this.f14408a)) {
                C3645z.this.mo13254i(this.f14408a, exc);
            }
        }

        @Override // com.bumptech.glide.load.data.AbstractC3485d.AbstractC3486a
        /* renamed from: d */
        public void mo12966d(Object obj) {
            if (C3645z.this.mo13252g(this.f14408a)) {
                C3645z.this.mo13253h(this.f14408a, obj);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3645z(C3597g<?> c3597g, AbstractC3595f.AbstractC3596a abstractC3596a) {
        this.f14401a = c3597g;
        this.f14402b = abstractC3596a;
    }

    /* renamed from: e */
    private void m16416e(Object obj) {
        long m17423b = C3933f.m17423b();
        try {
            AbstractC3480d<X> mo13149p = this.f14401a.mo13149p(obj);
            C3594e c3594e = new C3594e(mo13149p, obj, this.f14401a.mo13144k());
            this.f14407g = new C3593d(this.f14406f.f14453a, this.f14401a.mo13148o());
            this.f14401a.mo13137d().mo13076a(this.f14407g, c3594e);
            if (Log.isLoggable("SourceGenerator", 2)) {
                Log.v("SourceGenerator", "Finished encoding source to cache, key: " + this.f14407g + ", data: " + obj + ", encoder: " + mo13149p + ", duration: " + C3933f.m17422a(m17423b));
            }
            this.f14406f.f14455c.mo12954b();
            this.f14404d = new C3582c(Collections.singletonList(this.f14406f.f14453a), this.f14401a, this);
        } catch (Throwable th) {
            this.f14406f.f14455c.mo12954b();
            throw th;
        }
    }

    /* renamed from: f */
    private boolean m16417f() {
        return this.f14403c < this.f14401a.mo13140g().size();
    }

    /* renamed from: j */
    private void m16418j(AbstractC3689n.C3690a<?> c3690a) {
        this.f14406f.f14455c.mo12958e(this.f14401a.mo13145l(), new C3646a(c3690a));
    }

    @Override // com.bumptech.glide.load.p275o.AbstractC3595f.AbstractC3596a
    /* renamed from: a */
    public void mo13131a(AbstractC3519g abstractC3519g, Exception exc, AbstractC3485d<?> abstractC3485d, EnumC3477a enumC3477a) {
        this.f14402b.mo13131a(abstractC3519g, exc, abstractC3485d, this.f14406f.f14455c.getDataSource());
    }

    @Override // com.bumptech.glide.load.p275o.AbstractC3595f
    /* renamed from: b */
    public boolean mo13106b() {
        Object obj = this.f14405e;
        if (obj != null) {
            this.f14405e = null;
            m16416e(obj);
        }
        C3582c c3582c = this.f14404d;
        if (c3582c == null || !c3582c.mo13106b()) {
            this.f14404d = null;
            this.f14406f = null;
            boolean z = false;
            while (!z && m16417f()) {
                List<AbstractC3689n.C3690a<?>> mo13140g = this.f14401a.mo13140g();
                int i = this.f14403c;
                this.f14403c = i + 1;
                this.f14406f = mo13140g.get(i);
                if (this.f14406f != null && (this.f14401a.mo13138e().mo13183c(this.f14406f.f14455c.getDataSource()) || this.f14401a.mo13153t(this.f14406f.f14455c.mo12949a()))) {
                    m16418j(this.f14406f);
                    z = true;
                }
            }
            return z;
        }
        return true;
    }

    @Override // com.bumptech.glide.load.p275o.AbstractC3595f.AbstractC3596a
    /* renamed from: c */
    public void mo13132c() {
        throw new UnsupportedOperationException();
    }

    @Override // com.bumptech.glide.load.p275o.AbstractC3595f
    public void cancel() {
        AbstractC3689n.C3690a<?> c3690a = this.f14406f;
        if (c3690a != null) {
            c3690a.f14455c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.p275o.AbstractC3595f.AbstractC3596a
    /* renamed from: d */
    public void mo13133d(AbstractC3519g abstractC3519g, Object obj, AbstractC3485d<?> abstractC3485d, EnumC3477a enumC3477a, AbstractC3519g abstractC3519g2) {
        this.f14402b.mo13133d(abstractC3519g, obj, abstractC3485d, this.f14406f.f14455c.getDataSource(), abstractC3519g);
    }

    /* renamed from: g */
    boolean mo13252g(AbstractC3689n.C3690a<?> c3690a) {
        AbstractC3689n.C3690a<?> c3690a2 = this.f14406f;
        return c3690a2 != null && c3690a2 == c3690a;
    }

    /* renamed from: h */
    void mo13253h(AbstractC3689n.C3690a<?> c3690a, Object obj) {
        AbstractC3609j mo13138e = this.f14401a.mo13138e();
        if (obj != null && mo13138e.mo13183c(c3690a.f14455c.getDataSource())) {
            this.f14405e = obj;
            this.f14402b.mo13132c();
            return;
        }
        AbstractC3595f.AbstractC3596a abstractC3596a = this.f14402b;
        AbstractC3519g abstractC3519g = c3690a.f14453a;
        AbstractC3485d<?> abstractC3485d = c3690a.f14455c;
        abstractC3596a.mo13133d(abstractC3519g, obj, abstractC3485d, abstractC3485d.getDataSource(), this.f14407g);
    }

    /* renamed from: i */
    void mo13254i(AbstractC3689n.C3690a<?> c3690a, Exception exc) {
        AbstractC3595f.AbstractC3596a abstractC3596a = this.f14402b;
        C3593d c3593d = this.f14407g;
        AbstractC3485d<?> abstractC3485d = c3690a.f14455c;
        abstractC3596a.mo13131a(c3593d, exc, abstractC3485d, abstractC3485d.getDataSource());
    }
}

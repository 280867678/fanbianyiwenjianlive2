package com.bumptech.glide.load.p279o;

import android.util.Log;
import com.bumptech.glide.load.AbstractC3571d;
import com.bumptech.glide.load.AbstractC3610g;
import com.bumptech.glide.load.EnumC3568a;
import com.bumptech.glide.load.data.AbstractC3576d;
import com.bumptech.glide.load.p279o.AbstractC3686f;
import com.bumptech.glide.load.p283p.AbstractC3780n;
import com.bumptech.glide.p300t.C4024f;
import java.util.Collections;
import java.util.List;

/* renamed from: com.bumptech.glide.load.o.z */
/* loaded from: classes.dex */
class C3736z implements AbstractC3686f, AbstractC3686f.AbstractC3687a {

    /* renamed from: a */
    private final C3688g<?> f14580a;

    /* renamed from: b */
    private final AbstractC3686f.AbstractC3687a f14581b;

    /* renamed from: c */
    private int f14582c;

    /* renamed from: d */
    private C3673c f14583d;

    /* renamed from: e */
    private Object f14584e;

    /* renamed from: f */
    private volatile AbstractC3780n.C3781a<?> f14585f;

    /* renamed from: g */
    private C3684d f14586g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.load.o.z$a */
    /* loaded from: classes.dex */
    public class C3737a implements AbstractC3576d.AbstractC3577a<Object> {

        /* renamed from: a */
        final /* synthetic */ AbstractC3780n.C3781a f14587a;

        C3737a(AbstractC3780n.C3781a c3781a) {
            this.f14587a = c3781a;
        }

        @Override // com.bumptech.glide.load.data.AbstractC3576d.AbstractC3577a
        /* renamed from: c */
        public void mo14503c(Exception exc) {
            if (C3736z.this.m14557g(this.f14587a)) {
                C3736z.this.m14555i(this.f14587a, exc);
            }
        }

        @Override // com.bumptech.glide.load.data.AbstractC3576d.AbstractC3577a
        /* renamed from: d */
        public void mo14502d(Object obj) {
            if (C3736z.this.m14557g(this.f14587a)) {
                C3736z.this.m14556h(this.f14587a, obj);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3736z(C3688g<?> c3688g, AbstractC3686f.AbstractC3687a abstractC3687a) {
        this.f14580a = c3688g;
        this.f14581b = abstractC3687a;
    }

    /* renamed from: e */
    private void m14559e(Object obj) {
        long m13888b = C4024f.m13888b();
        try {
            AbstractC3571d<X> m14687p = this.f14580a.m14687p(obj);
            C3685e c3685e = new C3685e(m14687p, obj, this.f14580a.m14692k());
            this.f14586g = new C3684d(this.f14585f.f14632a, this.f14580a.m14688o());
            this.f14580a.m14699d().mo14744a(this.f14586g, c3685e);
            if (Log.isLoggable("SourceGenerator", 2)) {
                Log.v("SourceGenerator", "Finished encoding source to cache, key: " + this.f14586g + ", data: " + obj + ", encoder: " + m14687p + ", duration: " + C4024f.m13889a(m13888b));
            }
            this.f14585f.f14634c.mo8355b();
            this.f14583d = new C3673c(Collections.singletonList(this.f14585f.f14632a), this.f14580a, this);
        } catch (Throwable th) {
            this.f14585f.f14634c.mo8355b();
            throw th;
        }
    }

    /* renamed from: f */
    private boolean m14558f() {
        return this.f14582c < this.f14580a.m14696g().size();
    }

    /* renamed from: j */
    private void m14554j(AbstractC3780n.C3781a<?> c3781a) {
        this.f14585f.f14634c.mo8354e(this.f14580a.m14691l(), new C3737a(c3781a));
    }

    @Override // com.bumptech.glide.load.p279o.AbstractC3686f.AbstractC3687a
    /* renamed from: a */
    public void mo14563a(AbstractC3610g abstractC3610g, Exception exc, AbstractC3576d<?> abstractC3576d, EnumC3568a enumC3568a) {
        this.f14581b.mo14563a(abstractC3610g, exc, abstractC3576d, this.f14585f.f14634c.getDataSource());
    }

    @Override // com.bumptech.glide.load.p279o.AbstractC3686f
    /* renamed from: b */
    public boolean mo14562b() {
        Object obj = this.f14584e;
        if (obj != null) {
            this.f14584e = null;
            m14559e(obj);
        }
        C3673c c3673c = this.f14583d;
        if (c3673c == null || !c3673c.mo14562b()) {
            this.f14583d = null;
            this.f14585f = null;
            boolean z = false;
            while (!z && m14558f()) {
                List<AbstractC3780n.C3781a<?>> m14696g = this.f14580a.m14696g();
                int i = this.f14582c;
                this.f14582c = i + 1;
                this.f14585f = m14696g.get(i);
                if (this.f14585f != null && (this.f14580a.m14698e().mo14639c(this.f14585f.f14634c.getDataSource()) || this.f14580a.m14683t(this.f14585f.f14634c.mo8356a()))) {
                    m14554j(this.f14585f);
                    z = true;
                }
            }
            return z;
        }
        return true;
    }

    @Override // com.bumptech.glide.load.p279o.AbstractC3686f.AbstractC3687a
    /* renamed from: c */
    public void mo14561c() {
        throw new UnsupportedOperationException();
    }

    @Override // com.bumptech.glide.load.p279o.AbstractC3686f
    public void cancel() {
        AbstractC3780n.C3781a<?> c3781a = this.f14585f;
        if (c3781a != null) {
            c3781a.f14634c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.p279o.AbstractC3686f.AbstractC3687a
    /* renamed from: d */
    public void mo14560d(AbstractC3610g abstractC3610g, Object obj, AbstractC3576d<?> abstractC3576d, EnumC3568a enumC3568a, AbstractC3610g abstractC3610g2) {
        this.f14581b.mo14560d(abstractC3610g, obj, abstractC3576d, this.f14585f.f14634c.getDataSource(), abstractC3610g);
    }

    /* renamed from: g */
    boolean m14557g(AbstractC3780n.C3781a<?> c3781a) {
        AbstractC3780n.C3781a<?> c3781a2 = this.f14585f;
        return c3781a2 != null && c3781a2 == c3781a;
    }

    /* renamed from: h */
    void m14556h(AbstractC3780n.C3781a<?> c3781a, Object obj) {
        AbstractC3700j m14698e = this.f14580a.m14698e();
        if (obj != null && m14698e.mo14639c(c3781a.f14634c.getDataSource())) {
            this.f14584e = obj;
            this.f14581b.mo14561c();
            return;
        }
        AbstractC3686f.AbstractC3687a abstractC3687a = this.f14581b;
        AbstractC3610g abstractC3610g = c3781a.f14632a;
        AbstractC3576d<?> abstractC3576d = c3781a.f14634c;
        abstractC3687a.mo14560d(abstractC3610g, obj, abstractC3576d, abstractC3576d.getDataSource(), this.f14586g);
    }

    /* renamed from: i */
    void m14555i(AbstractC3780n.C3781a<?> c3781a, Exception exc) {
        AbstractC3686f.AbstractC3687a abstractC3687a = this.f14581b;
        C3684d c3684d = this.f14586g;
        AbstractC3576d<?> abstractC3576d = c3781a.f14634c;
        abstractC3687a.mo14563a(c3684d, exc, abstractC3576d, abstractC3576d.getDataSource());
    }
}

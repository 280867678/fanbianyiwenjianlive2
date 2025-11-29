package com.bumptech.glide.load.p274o;

import android.util.Log;
import com.bumptech.glide.load.AbstractC3498d;
import com.bumptech.glide.load.AbstractC3537g;
import com.bumptech.glide.load.EnumC3495a;
import com.bumptech.glide.load.data.AbstractC3503d;
import com.bumptech.glide.load.p274o.AbstractC3613f;
import com.bumptech.glide.load.p278p.AbstractC3707n;
import com.bumptech.glide.p295t.C3951f;
import java.util.Collections;
import java.util.List;

/* renamed from: com.bumptech.glide.load.o.z */
/* loaded from: classes.dex */
class C3663z implements AbstractC3613f, AbstractC3613f.AbstractC3614a {

    /* renamed from: a */
    private final C3615g<?> f14407a;

    /* renamed from: b */
    private final AbstractC3613f.AbstractC3614a f14408b;

    /* renamed from: c */
    private int f14409c;

    /* renamed from: d */
    private C3600c f14410d;

    /* renamed from: e */
    private Object f14411e;

    /* renamed from: f */
    private volatile AbstractC3707n.C3708a<?> f14412f;

    /* renamed from: g */
    private C3611d f14413g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.load.o.z$a */
    /* loaded from: classes.dex */
    public class C3664a implements AbstractC3503d.AbstractC3504a<Object> {

        /* renamed from: a */
        final /* synthetic */ AbstractC3707n.C3708a f14414a;

        C3664a(AbstractC3707n.C3708a c3708a) {
            this.f14414a = c3708a;
        }

        @Override // com.bumptech.glide.load.data.AbstractC3503d.AbstractC3504a
        /* renamed from: c */
        public void mo13592c(Exception exc) {
            if (C3663z.this.m13646g(this.f14414a)) {
                C3663z.this.m13644i(this.f14414a, exc);
            }
        }

        @Override // com.bumptech.glide.load.data.AbstractC3503d.AbstractC3504a
        /* renamed from: d */
        public void mo13591d(Object obj) {
            if (C3663z.this.m13646g(this.f14414a)) {
                C3663z.this.m13645h(this.f14414a, obj);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3663z(C3615g<?> c3615g, AbstractC3613f.AbstractC3614a abstractC3614a) {
        this.f14407a = c3615g;
        this.f14408b = abstractC3614a;
    }

    /* renamed from: e */
    private void m13648e(Object obj) {
        long m12977b = C3951f.m12977b();
        try {
            AbstractC3498d<X> m13776p = this.f14407a.m13776p(obj);
            C3612e c3612e = new C3612e(m13776p, obj, this.f14407a.m13781k());
            this.f14413g = new C3611d(this.f14412f.f14459a, this.f14407a.m13777o());
            this.f14407a.m13788d().mo13833a(this.f14413g, c3612e);
            if (Log.isLoggable("SourceGenerator", 2)) {
                Log.v("SourceGenerator", "Finished encoding source to cache, key: " + this.f14413g + ", data: " + obj + ", encoder: " + m13776p + ", duration: " + C3951f.m12978a(m12977b));
            }
            this.f14412f.f14461c.mo7546b();
            this.f14410d = new C3600c(Collections.singletonList(this.f14412f.f14459a), this.f14407a, this);
        } catch (Throwable th) {
            this.f14412f.f14461c.mo7546b();
            throw th;
        }
    }

    /* renamed from: f */
    private boolean m13647f() {
        return this.f14409c < this.f14407a.m13785g().size();
    }

    /* renamed from: j */
    private void m13643j(AbstractC3707n.C3708a<?> c3708a) {
        this.f14412f.f14461c.mo7545e(this.f14407a.m13780l(), new C3664a(c3708a));
    }

    @Override // com.bumptech.glide.load.p274o.AbstractC3613f.AbstractC3614a
    /* renamed from: a */
    public void mo13652a(AbstractC3537g abstractC3537g, Exception exc, AbstractC3503d<?> abstractC3503d, EnumC3495a enumC3495a) {
        this.f14408b.mo13652a(abstractC3537g, exc, abstractC3503d, this.f14412f.f14461c.getDataSource());
    }

    @Override // com.bumptech.glide.load.p274o.AbstractC3613f
    /* renamed from: b */
    public boolean mo13651b() {
        Object obj = this.f14411e;
        if (obj != null) {
            this.f14411e = null;
            m13648e(obj);
        }
        C3600c c3600c = this.f14410d;
        if (c3600c == null || !c3600c.mo13651b()) {
            this.f14410d = null;
            this.f14412f = null;
            boolean z = false;
            while (!z && m13647f()) {
                List<AbstractC3707n.C3708a<?>> m13785g = this.f14407a.m13785g();
                int i = this.f14409c;
                this.f14409c = i + 1;
                this.f14412f = m13785g.get(i);
                if (this.f14412f != null && (this.f14407a.m13787e().mo13728c(this.f14412f.f14461c.getDataSource()) || this.f14407a.m13772t(this.f14412f.f14461c.mo7547a()))) {
                    m13643j(this.f14412f);
                    z = true;
                }
            }
            return z;
        }
        return true;
    }

    @Override // com.bumptech.glide.load.p274o.AbstractC3613f.AbstractC3614a
    /* renamed from: c */
    public void mo13650c() {
        throw new UnsupportedOperationException();
    }

    @Override // com.bumptech.glide.load.p274o.AbstractC3613f
    public void cancel() {
        AbstractC3707n.C3708a<?> c3708a = this.f14412f;
        if (c3708a != null) {
            c3708a.f14461c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.p274o.AbstractC3613f.AbstractC3614a
    /* renamed from: d */
    public void mo13649d(AbstractC3537g abstractC3537g, Object obj, AbstractC3503d<?> abstractC3503d, EnumC3495a enumC3495a, AbstractC3537g abstractC3537g2) {
        this.f14408b.mo13649d(abstractC3537g, obj, abstractC3503d, this.f14412f.f14461c.getDataSource(), abstractC3537g);
    }

    /* renamed from: g */
    boolean m13646g(AbstractC3707n.C3708a<?> c3708a) {
        AbstractC3707n.C3708a<?> c3708a2 = this.f14412f;
        return c3708a2 != null && c3708a2 == c3708a;
    }

    /* renamed from: h */
    void m13645h(AbstractC3707n.C3708a<?> c3708a, Object obj) {
        AbstractC3627j m13787e = this.f14407a.m13787e();
        if (obj != null && m13787e.mo13728c(c3708a.f14461c.getDataSource())) {
            this.f14411e = obj;
            this.f14408b.mo13650c();
            return;
        }
        AbstractC3613f.AbstractC3614a abstractC3614a = this.f14408b;
        AbstractC3537g abstractC3537g = c3708a.f14459a;
        AbstractC3503d<?> abstractC3503d = c3708a.f14461c;
        abstractC3614a.mo13649d(abstractC3537g, obj, abstractC3503d, abstractC3503d.getDataSource(), this.f14413g);
    }

    /* renamed from: i */
    void m13644i(AbstractC3707n.C3708a<?> c3708a, Exception exc) {
        AbstractC3613f.AbstractC3614a abstractC3614a = this.f14408b;
        C3611d c3611d = this.f14413g;
        AbstractC3503d<?> abstractC3503d = c3708a.f14461c;
        abstractC3614a.mo13652a(c3611d, exc, abstractC3503d, abstractC3503d.getDataSource());
    }
}

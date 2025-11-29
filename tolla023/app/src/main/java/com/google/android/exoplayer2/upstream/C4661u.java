package com.google.android.exoplayer2.upstream;

import android.content.Context;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p121a.p122a.p167p2.C2509u;

/* renamed from: com.google.android.exoplayer2.upstream.u */
/* loaded from: classes.dex */
public final class C4661u implements AbstractC4649o {

    /* renamed from: b */
    private final Context f17773b;

    /* renamed from: c */
    private final List<AbstractC4612l0> f17774c = new ArrayList();

    /* renamed from: d */
    private final AbstractC4649o f17775d;

    /* renamed from: e */
    private AbstractC4649o f17776e;

    /* renamed from: f */
    private AbstractC4649o f17777f;

    /* renamed from: g */
    private AbstractC4649o f17778g;

    /* renamed from: h */
    private AbstractC4649o f17779h;

    /* renamed from: i */
    private AbstractC4649o f17780i;

    /* renamed from: j */
    private AbstractC4649o f17781j;

    /* renamed from: k */
    private AbstractC4649o f17782k;

    /* renamed from: l */
    private AbstractC4649o f17783l;

    public C4661u(Context context, AbstractC4649o abstractC4649o) {
        this.f17773b = context.getApplicationContext();
        this.f17775d = (AbstractC4649o) C2469f.m18567e(abstractC4649o);
    }

    /* renamed from: p */
    private void m11885p(AbstractC4649o abstractC4649o) {
        for (int i = 0; i < this.f17774c.size(); i++) {
            abstractC4649o.mo11857d(this.f17774c.get(i));
        }
    }

    /* renamed from: q */
    private AbstractC4649o m11884q() {
        if (this.f17777f == null) {
            C4594g c4594g = new C4594g(this.f17773b);
            this.f17777f = c4594g;
            m11885p(c4594g);
        }
        return this.f17777f;
    }

    /* renamed from: r */
    private AbstractC4649o m11883r() {
        if (this.f17778g == null) {
            C4606j c4606j = new C4606j(this.f17773b);
            this.f17778g = c4606j;
            m11885p(c4606j);
        }
        return this.f17778g;
    }

    /* renamed from: s */
    private AbstractC4649o m11882s() {
        if (this.f17781j == null) {
            C4611l c4611l = new C4611l();
            this.f17781j = c4611l;
            m11885p(c4611l);
        }
        return this.f17781j;
    }

    /* renamed from: t */
    private AbstractC4649o m11881t() {
        if (this.f17776e == null) {
            C4565a0 c4565a0 = new C4565a0();
            this.f17776e = c4565a0;
            m11885p(c4565a0);
        }
        return this.f17776e;
    }

    /* renamed from: u */
    private AbstractC4649o m11880u() {
        if (this.f17782k == null) {
            RawResourceDataSource rawResourceDataSource = new RawResourceDataSource(this.f17773b);
            this.f17782k = rawResourceDataSource;
            m11885p(rawResourceDataSource);
        }
        return this.f17782k;
    }

    /* renamed from: v */
    private AbstractC4649o m11879v() {
        if (this.f17779h == null) {
            try {
                AbstractC4649o abstractC4649o = (AbstractC4649o) Class.forName("c.j.a.a.h2.a.a").getConstructor(new Class[0]).newInstance(new Object[0]);
                this.f17779h = abstractC4649o;
                m11885p(abstractC4649o);
            } catch (ClassNotFoundException unused) {
                C2509u.m18303h("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
            } catch (Exception e) {
                throw new RuntimeException("Error instantiating RTMP extension", e);
            }
            if (this.f17779h == null) {
                this.f17779h = this.f17775d;
            }
        }
        return this.f17779h;
    }

    /* renamed from: w */
    private AbstractC4649o m11878w() {
        if (this.f17780i == null) {
            C4615m0 c4615m0 = new C4615m0();
            this.f17780i = c4615m0;
            m11885p(c4615m0);
        }
        return this.f17780i;
    }

    /* renamed from: x */
    private void m11877x(AbstractC4649o abstractC4649o, AbstractC4612l0 abstractC4612l0) {
        if (abstractC4649o != null) {
            abstractC4649o.mo11857d(abstractC4612l0);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4649o
    /* renamed from: a */
    public long mo7986a(C4653r c4653r) {
        AbstractC4649o m11883r;
        C2469f.m18566f(this.f17783l == null);
        String scheme = c4653r.f17714a.getScheme();
        if (C2500p0.m18375r0(c4653r.f17714a)) {
            String path = c4653r.f17714a.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                m11883r = m11881t();
            }
            m11883r = m11884q();
        } else {
            if (!"asset".equals(scheme)) {
                m11883r = "content".equals(scheme) ? m11883r() : "rtmp".equals(scheme) ? m11879v() : "udp".equals(scheme) ? m11878w() : "data".equals(scheme) ? m11882s() : ("rawresource".equals(scheme) || "android.resource".equals(scheme)) ? m11880u() : this.f17775d;
            }
            m11883r = m11884q();
        }
        this.f17783l = m11883r;
        return this.f17783l.mo7986a(c4653r);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4649o
    public void close() {
        AbstractC4649o abstractC4649o = this.f17783l;
        if (abstractC4649o != null) {
            try {
                abstractC4649o.close();
            } finally {
                this.f17783l = null;
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4649o
    /* renamed from: d */
    public void mo11857d(AbstractC4612l0 abstractC4612l0) {
        C2469f.m18567e(abstractC4612l0);
        this.f17775d.mo11857d(abstractC4612l0);
        this.f17774c.add(abstractC4612l0);
        m11877x(this.f17776e, abstractC4612l0);
        m11877x(this.f17777f, abstractC4612l0);
        m11877x(this.f17778g, abstractC4612l0);
        m11877x(this.f17779h, abstractC4612l0);
        m11877x(this.f17780i, abstractC4612l0);
        m11877x(this.f17781j, abstractC4612l0);
        m11877x(this.f17782k, abstractC4612l0);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4649o
    /* renamed from: j */
    public Map<String, List<String>> mo7985j() {
        AbstractC4649o abstractC4649o = this.f17783l;
        return abstractC4649o == null ? Collections.emptyMap() : abstractC4649o.mo7985j();
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4649o
    /* renamed from: n */
    public Uri mo7984n() {
        AbstractC4649o abstractC4649o = this.f17783l;
        if (abstractC4649o == null) {
            return null;
        }
        return abstractC4649o.mo7984n();
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4609k
    public int read(byte[] bArr, int i, int i2) {
        return ((AbstractC4649o) C2469f.m18567e(this.f17783l)).read(bArr, i, i2);
    }
}

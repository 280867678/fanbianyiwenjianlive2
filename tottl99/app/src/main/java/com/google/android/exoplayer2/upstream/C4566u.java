package com.google.android.exoplayer2.upstream;

import android.content.Context;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p119a.p120a.p165p2.C2467u;

/* renamed from: com.google.android.exoplayer2.upstream.u */
/* loaded from: classes.dex */
public final class C4566u implements AbstractC4554o {

    /* renamed from: b */
    private final Context f17587b;

    /* renamed from: c */
    private final List<AbstractC4517l0> f17588c = new ArrayList();

    /* renamed from: d */
    private final AbstractC4554o f17589d;

    /* renamed from: e */
    private AbstractC4554o f17590e;

    /* renamed from: f */
    private AbstractC4554o f17591f;

    /* renamed from: g */
    private AbstractC4554o f17592g;

    /* renamed from: h */
    private AbstractC4554o f17593h;

    /* renamed from: i */
    private AbstractC4554o f17594i;

    /* renamed from: j */
    private AbstractC4554o f17595j;

    /* renamed from: k */
    private AbstractC4554o f17596k;

    /* renamed from: l */
    private AbstractC4554o f17597l;

    public C4566u(Context context, AbstractC4554o abstractC4554o) {
        this.f17587b = context.getApplicationContext();
        this.f17589d = (AbstractC4554o) C2427f.m11766e(abstractC4554o);
    }

    /* renamed from: p */
    private void m19794p(AbstractC4554o abstractC4554o) {
        for (int i = 0; i < this.f17588c.size(); i++) {
            abstractC4554o.mo8484d(this.f17588c.get(i));
        }
    }

    /* renamed from: q */
    private AbstractC4554o m19795q() {
        if (this.f17591f == null) {
            C4499g c4499g = new C4499g(this.f17587b);
            this.f17591f = c4499g;
            m19794p(c4499g);
        }
        return this.f17591f;
    }

    /* renamed from: r */
    private AbstractC4554o m19796r() {
        if (this.f17592g == null) {
            C4511j c4511j = new C4511j(this.f17587b);
            this.f17592g = c4511j;
            m19794p(c4511j);
        }
        return this.f17592g;
    }

    /* renamed from: s */
    private AbstractC4554o m19797s() {
        if (this.f17595j == null) {
            C4516l c4516l = new C4516l();
            this.f17595j = c4516l;
            m19794p(c4516l);
        }
        return this.f17595j;
    }

    /* renamed from: t */
    private AbstractC4554o m19798t() {
        if (this.f17590e == null) {
            C4470a0 c4470a0 = new C4470a0();
            this.f17590e = c4470a0;
            m19794p(c4470a0);
        }
        return this.f17590e;
    }

    /* renamed from: u */
    private AbstractC4554o m19799u() {
        if (this.f17596k == null) {
            RawResourceDataSource rawResourceDataSource = new RawResourceDataSource(this.f17587b);
            this.f17596k = rawResourceDataSource;
            m19794p(rawResourceDataSource);
        }
        return this.f17596k;
    }

    /* renamed from: v */
    private AbstractC4554o m19800v() {
        if (this.f17593h == null) {
            try {
                AbstractC4554o abstractC4554o = (AbstractC4554o) Class.forName("c.i.a.a.h2.a.a").getConstructor(new Class[0]).newInstance(new Object[0]);
                this.f17593h = abstractC4554o;
                m19794p(abstractC4554o);
            } catch (ClassNotFoundException unused) {
                C2467u.m12054h("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
            } catch (Exception e) {
                throw new RuntimeException("Error instantiating RTMP extension", e);
            }
            if (this.f17593h == null) {
                this.f17593h = this.f17589d;
            }
        }
        return this.f17593h;
    }

    /* renamed from: w */
    private AbstractC4554o m19801w() {
        if (this.f17594i == null) {
            C4520m0 c4520m0 = new C4520m0();
            this.f17594i = c4520m0;
            m19794p(c4520m0);
        }
        return this.f17594i;
    }

    /* renamed from: x */
    private void m19802x(AbstractC4554o abstractC4554o, AbstractC4517l0 abstractC4517l0) {
        if (abstractC4554o != null) {
            abstractC4554o.mo8484d(abstractC4517l0);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4554o
    /* renamed from: a */
    public long mo7588a(C4558r c4558r) {
        AbstractC4554o m19796r;
        C2427f.m11767f(this.f17597l == null);
        String scheme = c4558r.f17528a.getScheme();
        if (C2458p0.m11981r0(c4558r.f17528a)) {
            String path = c4558r.f17528a.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                m19796r = m19798t();
            }
            m19796r = m19795q();
        } else {
            if (!"asset".equals(scheme)) {
                m19796r = "content".equals(scheme) ? m19796r() : "rtmp".equals(scheme) ? m19800v() : "udp".equals(scheme) ? m19801w() : "data".equals(scheme) ? m19797s() : ("rawresource".equals(scheme) || "android.resource".equals(scheme)) ? m19799u() : this.f17589d;
            }
            m19796r = m19795q();
        }
        this.f17597l = m19796r;
        return this.f17597l.mo7588a(c4558r);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4554o
    public void close() {
        AbstractC4554o abstractC4554o = this.f17597l;
        if (abstractC4554o != null) {
            try {
                abstractC4554o.close();
            } finally {
                this.f17597l = null;
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4554o
    /* renamed from: d */
    public void mo8484d(AbstractC4517l0 abstractC4517l0) {
        C2427f.m11766e(abstractC4517l0);
        this.f17589d.mo8484d(abstractC4517l0);
        this.f17588c.add(abstractC4517l0);
        m19802x(this.f17590e, abstractC4517l0);
        m19802x(this.f17591f, abstractC4517l0);
        m19802x(this.f17592g, abstractC4517l0);
        m19802x(this.f17593h, abstractC4517l0);
        m19802x(this.f17594i, abstractC4517l0);
        m19802x(this.f17595j, abstractC4517l0);
        m19802x(this.f17596k, abstractC4517l0);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4554o
    /* renamed from: j */
    public Map<String, List<String>> mo8485j() {
        AbstractC4554o abstractC4554o = this.f17597l;
        return abstractC4554o == null ? Collections.emptyMap() : abstractC4554o.mo8485j();
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4554o
    /* renamed from: n */
    public Uri mo7590n() {
        AbstractC4554o abstractC4554o = this.f17597l;
        if (abstractC4554o == null) {
            return null;
        }
        return abstractC4554o.mo7590n();
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4514k
    public int read(byte[] bArr, int i, int i2) {
        return ((AbstractC4554o) C2427f.m11766e(this.f17597l)).read(bArr, i, i2);
    }
}

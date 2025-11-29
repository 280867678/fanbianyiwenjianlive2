package com.google.android.exoplayer2.upstream;

import android.content.Context;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p119a.p120a.p165p2.C2485u;

/* renamed from: com.google.android.exoplayer2.upstream.u */
/* loaded from: classes.dex */
public final class C4588u implements AbstractC4576o {

    /* renamed from: b */
    private final Context f17600b;

    /* renamed from: c */
    private final List<AbstractC4539l0> f17601c = new ArrayList();

    /* renamed from: d */
    private final AbstractC4576o f17602d;

    /* renamed from: e */
    private AbstractC4576o f17603e;

    /* renamed from: f */
    private AbstractC4576o f17604f;

    /* renamed from: g */
    private AbstractC4576o f17605g;

    /* renamed from: h */
    private AbstractC4576o f17606h;

    /* renamed from: i */
    private AbstractC4576o f17607i;

    /* renamed from: j */
    private AbstractC4576o f17608j;

    /* renamed from: k */
    private AbstractC4576o f17609k;

    /* renamed from: l */
    private AbstractC4576o f17610l;

    public C4588u(Context context, AbstractC4576o abstractC4576o) {
        this.f17600b = context.getApplicationContext();
        this.f17602d = (AbstractC4576o) C2445f.m17560e(abstractC4576o);
    }

    /* renamed from: p */
    private void m10975p(AbstractC4576o abstractC4576o) {
        for (int i = 0; i < this.f17601c.size(); i++) {
            abstractC4576o.mo10947d(this.f17601c.get(i));
        }
    }

    /* renamed from: q */
    private AbstractC4576o m10974q() {
        if (this.f17604f == null) {
            C4521g c4521g = new C4521g(this.f17600b);
            this.f17604f = c4521g;
            m10975p(c4521g);
        }
        return this.f17604f;
    }

    /* renamed from: r */
    private AbstractC4576o m10973r() {
        if (this.f17605g == null) {
            C4533j c4533j = new C4533j(this.f17600b);
            this.f17605g = c4533j;
            m10975p(c4533j);
        }
        return this.f17605g;
    }

    /* renamed from: s */
    private AbstractC4576o m10972s() {
        if (this.f17608j == null) {
            C4538l c4538l = new C4538l();
            this.f17608j = c4538l;
            m10975p(c4538l);
        }
        return this.f17608j;
    }

    /* renamed from: t */
    private AbstractC4576o m10971t() {
        if (this.f17603e == null) {
            C4492a0 c4492a0 = new C4492a0();
            this.f17603e = c4492a0;
            m10975p(c4492a0);
        }
        return this.f17603e;
    }

    /* renamed from: u */
    private AbstractC4576o m10970u() {
        if (this.f17609k == null) {
            RawResourceDataSource rawResourceDataSource = new RawResourceDataSource(this.f17600b);
            this.f17609k = rawResourceDataSource;
            m10975p(rawResourceDataSource);
        }
        return this.f17609k;
    }

    /* renamed from: v */
    private AbstractC4576o m10969v() {
        if (this.f17606h == null) {
            try {
                AbstractC4576o abstractC4576o = (AbstractC4576o) Class.forName("c.i.a.a.h2.a.a").getConstructor(new Class[0]).newInstance(new Object[0]);
                this.f17606h = abstractC4576o;
                m10975p(abstractC4576o);
            } catch (ClassNotFoundException unused) {
                C2485u.m17296h("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
            } catch (Exception e) {
                throw new RuntimeException("Error instantiating RTMP extension", e);
            }
            if (this.f17606h == null) {
                this.f17606h = this.f17602d;
            }
        }
        return this.f17606h;
    }

    /* renamed from: w */
    private AbstractC4576o m10968w() {
        if (this.f17607i == null) {
            C4542m0 c4542m0 = new C4542m0();
            this.f17607i = c4542m0;
            m10975p(c4542m0);
        }
        return this.f17607i;
    }

    /* renamed from: x */
    private void m10967x(AbstractC4576o abstractC4576o, AbstractC4539l0 abstractC4539l0) {
        if (abstractC4576o != null) {
            abstractC4576o.mo10947d(abstractC4539l0);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4576o
    /* renamed from: a */
    public long mo7225a(C4580r c4580r) {
        AbstractC4576o m10973r;
        C2445f.m17559f(this.f17610l == null);
        String scheme = c4580r.f17541a.getScheme();
        if (C2476p0.m17368r0(c4580r.f17541a)) {
            String path = c4580r.f17541a.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                m10973r = m10971t();
            }
            m10973r = m10974q();
        } else {
            if (!"asset".equals(scheme)) {
                m10973r = "content".equals(scheme) ? m10973r() : "rtmp".equals(scheme) ? m10969v() : "udp".equals(scheme) ? m10968w() : "data".equals(scheme) ? m10972s() : ("rawresource".equals(scheme) || "android.resource".equals(scheme)) ? m10970u() : this.f17602d;
            }
            m10973r = m10974q();
        }
        this.f17610l = m10973r;
        return this.f17610l.mo7225a(c4580r);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4576o
    public void close() {
        AbstractC4576o abstractC4576o = this.f17610l;
        if (abstractC4576o != null) {
            try {
                abstractC4576o.close();
            } finally {
                this.f17610l = null;
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4576o
    /* renamed from: d */
    public void mo10947d(AbstractC4539l0 abstractC4539l0) {
        C2445f.m17560e(abstractC4539l0);
        this.f17602d.mo10947d(abstractC4539l0);
        this.f17601c.add(abstractC4539l0);
        m10967x(this.f17603e, abstractC4539l0);
        m10967x(this.f17604f, abstractC4539l0);
        m10967x(this.f17605g, abstractC4539l0);
        m10967x(this.f17606h, abstractC4539l0);
        m10967x(this.f17607i, abstractC4539l0);
        m10967x(this.f17608j, abstractC4539l0);
        m10967x(this.f17609k, abstractC4539l0);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4576o
    /* renamed from: j */
    public Map<String, List<String>> mo7224j() {
        AbstractC4576o abstractC4576o = this.f17610l;
        return abstractC4576o == null ? Collections.emptyMap() : abstractC4576o.mo7224j();
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4576o
    /* renamed from: n */
    public Uri mo7223n() {
        AbstractC4576o abstractC4576o = this.f17610l;
        if (abstractC4576o == null) {
            return null;
        }
        return abstractC4576o.mo7223n();
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4536k
    public int read(byte[] bArr, int i, int i2) {
        return ((AbstractC4576o) C2445f.m17560e(this.f17610l)).read(bArr, i, i2);
    }
}

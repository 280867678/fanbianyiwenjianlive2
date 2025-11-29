package com.google.android.exoplayer2.source.dash;

import android.os.Handler;
import android.os.Message;
import com.google.android.exoplayer2.source.dash.p320l.C4261b;
import com.google.android.exoplayer2.upstream.AbstractC4489f;
import com.google.android.exoplayer2.upstream.AbstractC4514k;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import p063c.p118i.p119a.p120a.C1834h1;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.C2508w0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1849b0;
import p063c.p118i.p119a.p120a.p129i2.C1841a0;
import p063c.p118i.p119a.p120a.p142k2.C2092a;
import p063c.p118i.p119a.p120a.p142k2.C2099e;
import p063c.p118i.p119a.p120a.p142k2.p144j.C2106a;
import p063c.p118i.p119a.p120a.p142k2.p144j.C2108b;
import p063c.p118i.p119a.p120a.p151m2.C2226m0;
import p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2264e;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: com.google.android.exoplayer2.source.dash.k */
/* loaded from: classes.dex */
public final class C4256k implements Handler.Callback {

    /* renamed from: a */
    private final AbstractC4489f f16017a;

    /* renamed from: b */
    private final AbstractC4258b f16018b;

    /* renamed from: f */
    private C4261b f16022f;

    /* renamed from: g */
    private long f16023g;

    /* renamed from: h */
    private boolean f16024h;

    /* renamed from: i */
    private boolean f16025i;

    /* renamed from: j */
    private boolean f16026j;

    /* renamed from: e */
    private final TreeMap<Long, Long> f16021e = new TreeMap<>();

    /* renamed from: d */
    private final Handler f16020d = C2458p0.m11992x(this);

    /* renamed from: c */
    private final C2108b f16019c = new C2108b();

    /* renamed from: com.google.android.exoplayer2.source.dash.k$a */
    /* loaded from: classes.dex */
    public static final class C4257a {

        /* renamed from: a */
        public final long f16027a;

        /* renamed from: b */
        public final long f16028b;

        public C4257a(long j, long j2) {
            this.f16027a = j;
            this.f16028b = j2;
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.dash.k$b */
    /* loaded from: classes.dex */
    public interface AbstractC4258b {
        /* renamed from: a */
        void mo15036a();

        /* renamed from: b */
        void mo15037b(long j);
    }

    /* renamed from: com.google.android.exoplayer2.source.dash.k$c */
    /* loaded from: classes.dex */
    public final class C4259c implements AbstractC1849b0 {

        /* renamed from: a */
        private final C2226m0 f16029a;

        /* renamed from: b */
        private final C2508w0 f16030b = new C2508w0();

        /* renamed from: c */
        private final C2099e f16031c = new C2099e();

        /* renamed from: d */
        private long f16032d = -9223372036854775807L;

        C4259c(AbstractC4489f abstractC4489f) {
            C4256k.this = r1;
            this.f16029a = C2226m0.m10685k(abstractC4489f);
        }

        /* renamed from: g */
        private C2099e m18388g() {
            this.f16031c.mo7377f();
            if (this.f16029a.mo8410Q(this.f16030b, this.f16031c, false, false) == -4) {
                this.f16031c.mo7396p();
                return this.f16031c;
            }
            return null;
        }

        /* renamed from: k */
        private void m18389k(long j, long j2) {
            C4256k.this.f16020d.sendMessage(C4256k.this.f16020d.obtainMessage(1, new C4257a(j, j2)));
        }

        /* renamed from: l */
        private void m18390l() {
            while (this.f16029a.mo8406J(false)) {
                C2099e m18388g = m18388g();
                if (m18388g != null) {
                    long j = m18388g.f7725e;
                    C2092a mo7983a = C4256k.this.f16019c.mo7983a(m18388g);
                    if (mo7983a != null) {
                        C2106a c2106a = (C2106a) mo7983a.mo7969D(0);
                        if (C4256k.m18376h(c2106a.f9220c, c2106a.f9221d)) {
                            m18391m(j, c2106a);
                        }
                    }
                }
            }
            this.f16029a.mo8425r();
        }

        /* renamed from: m */
        private void m18391m(long j, C2106a c2106a) {
            long m18374f = C4256k.m18374f(c2106a);
            if (m18374f == -9223372036854775807L) {
                return;
            }
            m18389k(j, m18374f);
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1849b0
        /* renamed from: a */
        public int mo7622a(AbstractC4514k abstractC4514k, int i, boolean z, int i2) {
            return this.f16029a.mo7623b(abstractC4514k, i, z);
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1849b0
        /* renamed from: b */
        public /* synthetic */ int mo7623b(AbstractC4514k abstractC4514k, int i, boolean z) {
            return C1841a0.m8833a(this, abstractC4514k, i, z);
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1849b0
        /* renamed from: c */
        public /* synthetic */ void mo7624c(C2419b0 c2419b0, int i) {
            C1841a0.m8834b(this, c2419b0, i);
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1849b0
        /* renamed from: d */
        public void mo7625d(long j, int i, int i2, int i3, AbstractC1849b0.C1850a c1850a) {
            this.f16029a.mo7625d(j, i, i2, i3, c1850a);
            m18390l();
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1849b0
        /* renamed from: e */
        public void mo7626e(C2503v0 c2503v0) {
            this.f16029a.mo7626e(c2503v0);
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1849b0
        /* renamed from: f */
        public void mo7627f(C2419b0 c2419b0, int i, int i2) {
            this.f16029a.mo7624c(c2419b0, i);
        }

        /* renamed from: h */
        public boolean mo15088h(long j) {
            return C4256k.this.mo15082j(j);
        }

        /* renamed from: i */
        public void mo15089i(AbstractC2264e abstractC2264e) {
            long j = this.f16032d;
            if (j == -9223372036854775807L || abstractC2264e.f9691h > j) {
                this.f16032d = abstractC2264e.f9691h;
            }
            C4256k.this.mo15084m(abstractC2264e);
        }

        /* renamed from: j */
        public boolean mo15090j(AbstractC2264e abstractC2264e) {
            long j = this.f16032d;
            return C4256k.this.mo15085n(j != -9223372036854775807L && j < abstractC2264e.f9690g);
        }

        /* renamed from: n */
        public void mo15091n() {
            this.f16029a.mo8411R();
        }
    }

    public C4256k(C4261b c4261b, AbstractC4258b abstractC4258b, AbstractC4489f abstractC4489f) {
        this.f16022f = c4261b;
        this.f16018b = abstractC4258b;
        this.f16017a = abstractC4489f;
    }

    /* renamed from: e */
    private Map.Entry<Long, Long> m18373e(long j) {
        return this.f16021e.ceilingEntry(Long.valueOf(j));
    }

    /* renamed from: f */
    public static long m18374f(C2106a c2106a) {
        try {
            return C2458p0.m11901D0(C2458p0.m11900D(c2106a.f9224g));
        } catch (C1834h1 unused) {
            return -9223372036854775807L;
        }
    }

    /* renamed from: g */
    private void m18375g(long j, long j2) {
        Long l = this.f16021e.get(Long.valueOf(j2));
        if (l != null && l.longValue() <= j) {
            return;
        }
        this.f16021e.put(Long.valueOf(j2), Long.valueOf(j));
    }

    /* renamed from: h */
    public static boolean m18376h(String str, String str2) {
        return "urn:mpeg:dash:event:2012".equals(str) && (SdkVersion.MINI_VERSION.equals(str2) || "2".equals(str2) || "3".equals(str2));
    }

    /* renamed from: i */
    private void m18377i() {
        if (!this.f16024h) {
            return;
        }
        this.f16025i = true;
        this.f16024h = false;
        this.f16018b.mo15036a();
    }

    /* renamed from: l */
    private void m18378l() {
        this.f16018b.mo15037b(this.f16023g);
    }

    /* renamed from: p */
    private void m18379p() {
        Iterator<Map.Entry<Long, Long>> it = this.f16021e.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getKey().longValue() < this.f16022f.f16047h) {
                it.remove();
            }
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (this.f16026j) {
            return true;
        }
        if (message.what != 1) {
            return false;
        }
        C4257a c4257a = (C4257a) message.obj;
        m18375g(c4257a.f16027a, c4257a.f16028b);
        return true;
    }

    /* renamed from: j */
    boolean mo15082j(long j) {
        C4261b c4261b = this.f16022f;
        boolean z = false;
        if (!c4261b.f16043d) {
            return false;
        }
        if (this.f16025i) {
            return true;
        }
        Map.Entry<Long, Long> m18373e = m18373e(c4261b.f16047h);
        if (m18373e != null && m18373e.getValue().longValue() < j) {
            this.f16023g = m18373e.getKey().longValue();
            m18378l();
            z = true;
        }
        if (z) {
            m18377i();
        }
        return z;
    }

    /* renamed from: k */
    public C4259c mo15083k() {
        return new C4259c(this.f16017a);
    }

    /* renamed from: m */
    void mo15084m(AbstractC2264e abstractC2264e) {
        this.f16024h = true;
    }

    /* renamed from: n */
    boolean mo15085n(boolean z) {
        if (!this.f16022f.f16043d) {
            return false;
        }
        if (this.f16025i) {
            return true;
        }
        if (!z) {
            return false;
        }
        m18377i();
        return true;
    }

    /* renamed from: o */
    public void mo15086o() {
        this.f16026j = true;
        this.f16020d.removeCallbacksAndMessages(null);
    }

    /* renamed from: q */
    public void mo15087q(C4261b c4261b) {
        this.f16025i = false;
        this.f16023g = -9223372036854775807L;
        this.f16022f = c4261b;
        m18379p();
    }
}

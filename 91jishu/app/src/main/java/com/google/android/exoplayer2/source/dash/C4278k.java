package com.google.android.exoplayer2.source.dash;

import android.os.Handler;
import android.os.Message;
import com.google.android.exoplayer2.source.dash.p319l.C4283b;
import com.google.android.exoplayer2.upstream.AbstractC4511f;
import com.google.android.exoplayer2.upstream.AbstractC4536k;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import p063c.p118i.p119a.p120a.C1852h1;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.C2526w0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1867b0;
import p063c.p118i.p119a.p120a.p129i2.C1859a0;
import p063c.p118i.p119a.p120a.p142k2.C2110a;
import p063c.p118i.p119a.p120a.p142k2.C2117e;
import p063c.p118i.p119a.p120a.p142k2.p144j.C2124a;
import p063c.p118i.p119a.p120a.p142k2.p144j.C2126b;
import p063c.p118i.p119a.p120a.p151m2.C2244m0;
import p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2282e;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: com.google.android.exoplayer2.source.dash.k */
/* loaded from: classes.dex */
public final class C4278k implements Handler.Callback {

    /* renamed from: a */
    private final AbstractC4511f f16030a;

    /* renamed from: b */
    private final AbstractC4280b f16031b;

    /* renamed from: f */
    private C4283b f16035f;

    /* renamed from: g */
    private long f16036g;

    /* renamed from: h */
    private boolean f16037h;

    /* renamed from: i */
    private boolean f16038i;

    /* renamed from: j */
    private boolean f16039j;

    /* renamed from: e */
    private final TreeMap<Long, Long> f16034e = new TreeMap<>();

    /* renamed from: d */
    private final Handler f16033d = C2476p0.m17357x(this);

    /* renamed from: c */
    private final C2126b f16032c = new C2126b();

    /* renamed from: com.google.android.exoplayer2.source.dash.k$a */
    /* loaded from: classes.dex */
    public static final class C4279a {

        /* renamed from: a */
        public final long f16040a;

        /* renamed from: b */
        public final long f16041b;

        public C4279a(long j, long j2) {
            this.f16040a = j;
            this.f16041b = j2;
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.dash.k$b */
    /* loaded from: classes.dex */
    public interface AbstractC4280b {
        /* renamed from: a */
        void mo12140a();

        /* renamed from: b */
        void mo12139b(long j);
    }

    /* renamed from: com.google.android.exoplayer2.source.dash.k$c */
    /* loaded from: classes.dex */
    public final class C4281c implements AbstractC1867b0 {

        /* renamed from: a */
        private final C2244m0 f16042a;

        /* renamed from: b */
        private final C2526w0 f16043b = new C2526w0();

        /* renamed from: c */
        private final C2117e f16044c = new C2117e();

        /* renamed from: d */
        private long f16045d = -9223372036854775807L;

        C4281c(AbstractC4511f abstractC4511f) {
            C4278k.this = r1;
            this.f16042a = C2244m0.m18310k(abstractC4511f);
        }

        /* renamed from: g */
        private C2117e m12138g() {
            this.f16044c.mo18113f();
            if (this.f16042a.m18329Q(this.f16043b, this.f16044c, false, false) == -4) {
                this.f16044c.m19830p();
                return this.f16044c;
            }
            return null;
        }

        /* renamed from: k */
        private void m12134k(long j, long j2) {
            C4278k.this.f16033d.sendMessage(C4278k.this.f16033d.obtainMessage(1, new C4279a(j, j2)));
        }

        /* renamed from: l */
        private void m12133l() {
            while (this.f16042a.m18336J(false)) {
                C2117e m12138g = m12138g();
                if (m12138g != null) {
                    long j = m12138g.f7731e;
                    C2110a mo18626a = C4278k.this.f16032c.mo18626a(m12138g);
                    if (mo18626a != null) {
                        C2124a c2124a = (C2124a) mo18626a.m18639D(0);
                        if (C4278k.m12150h(c2124a.f9226c, c2124a.f9227d)) {
                            m12132m(j, c2124a);
                        }
                    }
                }
            }
            this.f16042a.m18303r();
        }

        /* renamed from: m */
        private void m12132m(long j, C2124a c2124a) {
            long m12152f = C4278k.m12152f(c2124a);
            if (m12152f == -9223372036854775807L) {
                return;
            }
            m12134k(j, m12152f);
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1867b0
        /* renamed from: a */
        public int mo11883a(AbstractC4536k abstractC4536k, int i, boolean z, int i2) {
            return this.f16042a.mo11882b(abstractC4536k, i, z);
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1867b0
        /* renamed from: b */
        public /* synthetic */ int mo11882b(AbstractC4536k abstractC4536k, int i, boolean z) {
            return C1859a0.m19585a(this, abstractC4536k, i, z);
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1867b0
        /* renamed from: c */
        public /* synthetic */ void mo11881c(C2437b0 c2437b0, int i) {
            C1859a0.m19584b(this, c2437b0, i);
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1867b0
        /* renamed from: d */
        public void mo11875d(long j, int i, int i2, int i3, AbstractC1867b0.C1868a c1868a) {
            this.f16042a.mo11875d(j, i, i2, i3, c1868a);
            m12133l();
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1867b0
        /* renamed from: e */
        public void mo11880e(C2521v0 c2521v0) {
            this.f16042a.mo11880e(c2521v0);
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1867b0
        /* renamed from: f */
        public void mo11879f(C2437b0 c2437b0, int i, int i2) {
            this.f16042a.mo11881c(c2437b0, i);
        }

        /* renamed from: h */
        public boolean m12137h(long j) {
            return C4278k.this.m12148j(j);
        }

        /* renamed from: i */
        public void m12136i(AbstractC2282e abstractC2282e) {
            long j = this.f16045d;
            if (j == -9223372036854775807L || abstractC2282e.f9697h > j) {
                this.f16045d = abstractC2282e.f9697h;
            }
            C4278k.this.m12145m(abstractC2282e);
        }

        /* renamed from: j */
        public boolean m12135j(AbstractC2282e abstractC2282e) {
            long j = this.f16045d;
            return C4278k.this.m12144n(j != -9223372036854775807L && j < abstractC2282e.f9696g);
        }

        /* renamed from: n */
        public void m12131n() {
            this.f16042a.m18328R();
        }
    }

    public C4278k(C4283b c4283b, AbstractC4280b abstractC4280b, AbstractC4511f abstractC4511f) {
        this.f16035f = c4283b;
        this.f16031b = abstractC4280b;
        this.f16030a = abstractC4511f;
    }

    /* renamed from: e */
    private Map.Entry<Long, Long> m12153e(long j) {
        return this.f16034e.ceilingEntry(Long.valueOf(j));
    }

    /* renamed from: f */
    public static long m12152f(C2124a c2124a) {
        try {
            return C2476p0.m17448D0(C2476p0.m17449D(c2124a.f9230g));
        } catch (C1852h1 unused) {
            return -9223372036854775807L;
        }
    }

    /* renamed from: g */
    private void m12151g(long j, long j2) {
        Long l = this.f16034e.get(Long.valueOf(j2));
        if (l != null && l.longValue() <= j) {
            return;
        }
        this.f16034e.put(Long.valueOf(j2), Long.valueOf(j));
    }

    /* renamed from: h */
    public static boolean m12150h(String str, String str2) {
        return "urn:mpeg:dash:event:2012".equals(str) && (SdkVersion.MINI_VERSION.equals(str2) || "2".equals(str2) || "3".equals(str2));
    }

    /* renamed from: i */
    private void m12149i() {
        if (!this.f16037h) {
            return;
        }
        this.f16038i = true;
        this.f16037h = false;
        this.f16031b.mo12140a();
    }

    /* renamed from: l */
    private void m12146l() {
        this.f16031b.mo12139b(this.f16036g);
    }

    /* renamed from: p */
    private void m12142p() {
        Iterator<Map.Entry<Long, Long>> it = this.f16034e.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getKey().longValue() < this.f16035f.f16060h) {
                it.remove();
            }
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (this.f16039j) {
            return true;
        }
        if (message.what != 1) {
            return false;
        }
        C4279a c4279a = (C4279a) message.obj;
        m12151g(c4279a.f16040a, c4279a.f16041b);
        return true;
    }

    /* renamed from: j */
    boolean m12148j(long j) {
        C4283b c4283b = this.f16035f;
        boolean z = false;
        if (!c4283b.f16056d) {
            return false;
        }
        if (this.f16038i) {
            return true;
        }
        Map.Entry<Long, Long> m12153e = m12153e(c4283b.f16060h);
        if (m12153e != null && m12153e.getValue().longValue() < j) {
            this.f16036g = m12153e.getKey().longValue();
            m12146l();
            z = true;
        }
        if (z) {
            m12149i();
        }
        return z;
    }

    /* renamed from: k */
    public C4281c m12147k() {
        return new C4281c(this.f16030a);
    }

    /* renamed from: m */
    void m12145m(AbstractC2282e abstractC2282e) {
        this.f16037h = true;
    }

    /* renamed from: n */
    boolean m12144n(boolean z) {
        if (!this.f16035f.f16056d) {
            return false;
        }
        if (this.f16038i) {
            return true;
        }
        if (!z) {
            return false;
        }
        m12149i();
        return true;
    }

    /* renamed from: o */
    public void m12143o() {
        this.f16039j = true;
        this.f16033d.removeCallbacksAndMessages(null);
    }

    /* renamed from: q */
    public void m12141q(C4283b c4283b) {
        this.f16038i = false;
        this.f16036g = -9223372036854775807L;
        this.f16035f = c4283b;
        m12142p();
    }
}

package com.google.android.exoplayer2.source.dash;

import android.os.Handler;
import android.os.Message;
import com.google.android.exoplayer2.source.dash.p324l.C4356b;
import com.google.android.exoplayer2.upstream.AbstractC4584f;
import com.google.android.exoplayer2.upstream.AbstractC4609k;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import p063c.p120j.p121a.p122a.C1876h1;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.C2550w0;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1891b0;
import p063c.p120j.p121a.p122a.p131i2.C1883a0;
import p063c.p120j.p121a.p122a.p144k2.C2134a;
import p063c.p120j.p121a.p122a.p144k2.C2141e;
import p063c.p120j.p121a.p122a.p144k2.p146j.C2148a;
import p063c.p120j.p121a.p122a.p144k2.p146j.C2150b;
import p063c.p120j.p121a.p122a.p153m2.C2268m0;
import p063c.p120j.p121a.p122a.p153m2.p155v0.AbstractC2306e;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: com.google.android.exoplayer2.source.dash.k */
/* loaded from: classes.dex */
public final class C4351k implements Handler.Callback {

    /* renamed from: a */
    private final AbstractC4584f f16203a;

    /* renamed from: b */
    private final AbstractC4353b f16204b;

    /* renamed from: f */
    private C4356b f16208f;

    /* renamed from: g */
    private long f16209g;

    /* renamed from: h */
    private boolean f16210h;

    /* renamed from: i */
    private boolean f16211i;

    /* renamed from: j */
    private boolean f16212j;

    /* renamed from: e */
    private final TreeMap<Long, Long> f16207e = new TreeMap<>();

    /* renamed from: d */
    private final Handler f16206d = C2500p0.m18364x(this);

    /* renamed from: c */
    private final C2150b f16205c = new C2150b();

    /* renamed from: com.google.android.exoplayer2.source.dash.k$a */
    /* loaded from: classes.dex */
    public static final class C4352a {

        /* renamed from: a */
        public final long f16213a;

        /* renamed from: b */
        public final long f16214b;

        public C4352a(long j, long j2) {
            this.f16213a = j;
            this.f16214b = j2;
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.dash.k$b */
    /* loaded from: classes.dex */
    public interface AbstractC4353b {
        /* renamed from: a */
        void mo13050a();

        /* renamed from: b */
        void mo13049b(long j);
    }

    /* renamed from: com.google.android.exoplayer2.source.dash.k$c */
    /* loaded from: classes.dex */
    public final class C4354c implements AbstractC1891b0 {

        /* renamed from: a */
        private final C2268m0 f16215a;

        /* renamed from: b */
        private final C2550w0 f16216b = new C2550w0();

        /* renamed from: c */
        private final C2141e f16217c = new C2141e();

        /* renamed from: d */
        private long f16218d = -9223372036854775807L;

        C4354c(AbstractC4584f abstractC4584f) {
            C4351k.this = r1;
            this.f16215a = C2268m0.m19317k(abstractC4584f);
        }

        /* renamed from: g */
        private C2141e m13048g() {
            this.f16217c.mo19120f();
            if (this.f16215a.m19336Q(this.f16216b, this.f16217c, false, false) == -4) {
                this.f16217c.m20837p();
                return this.f16217c;
            }
            return null;
        }

        /* renamed from: k */
        private void m13044k(long j, long j2) {
            C4351k.this.f16206d.sendMessage(C4351k.this.f16206d.obtainMessage(1, new C4352a(j, j2)));
        }

        /* renamed from: l */
        private void m13043l() {
            while (this.f16215a.m19343J(false)) {
                C2141e m13048g = m13048g();
                if (m13048g != null) {
                    long j = m13048g.f7759e;
                    C2134a mo19633a = C4351k.this.f16205c.mo19633a(m13048g);
                    if (mo19633a != null) {
                        C2148a c2148a = (C2148a) mo19633a.m19646D(0);
                        if (C4351k.m13060h(c2148a.f9254c, c2148a.f9255d)) {
                            m13042m(j, c2148a);
                        }
                    }
                }
            }
            this.f16215a.m19310r();
        }

        /* renamed from: m */
        private void m13042m(long j, C2148a c2148a) {
            long m13062f = C4351k.m13062f(c2148a);
            if (m13062f == -9223372036854775807L) {
                return;
            }
            m13044k(j, m13062f);
        }

        @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1891b0
        /* renamed from: a */
        public int mo12793a(AbstractC4609k abstractC4609k, int i, boolean z, int i2) {
            return this.f16215a.mo12792b(abstractC4609k, i, z);
        }

        @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1891b0
        /* renamed from: b */
        public /* synthetic */ int mo12792b(AbstractC4609k abstractC4609k, int i, boolean z) {
            return C1883a0.m20592a(this, abstractC4609k, i, z);
        }

        @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1891b0
        /* renamed from: c */
        public /* synthetic */ void mo12791c(C2461b0 c2461b0, int i) {
            C1883a0.m20591b(this, c2461b0, i);
        }

        @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1891b0
        /* renamed from: d */
        public void mo12785d(long j, int i, int i2, int i3, AbstractC1891b0.C1892a c1892a) {
            this.f16215a.mo12785d(j, i, i2, i3, c1892a);
            m13043l();
        }

        @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1891b0
        /* renamed from: e */
        public void mo12790e(C2545v0 c2545v0) {
            this.f16215a.mo12790e(c2545v0);
        }

        @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1891b0
        /* renamed from: f */
        public void mo12789f(C2461b0 c2461b0, int i, int i2) {
            this.f16215a.mo12791c(c2461b0, i);
        }

        /* renamed from: h */
        public boolean m13047h(long j) {
            return C4351k.this.m13058j(j);
        }

        /* renamed from: i */
        public void m13046i(AbstractC2306e abstractC2306e) {
            long j = this.f16218d;
            if (j == -9223372036854775807L || abstractC2306e.f9725h > j) {
                this.f16218d = abstractC2306e.f9725h;
            }
            C4351k.this.m13055m(abstractC2306e);
        }

        /* renamed from: j */
        public boolean m13045j(AbstractC2306e abstractC2306e) {
            long j = this.f16218d;
            return C4351k.this.m13054n(j != -9223372036854775807L && j < abstractC2306e.f9724g);
        }

        /* renamed from: n */
        public void m13041n() {
            this.f16215a.m19335R();
        }
    }

    public C4351k(C4356b c4356b, AbstractC4353b abstractC4353b, AbstractC4584f abstractC4584f) {
        this.f16208f = c4356b;
        this.f16204b = abstractC4353b;
        this.f16203a = abstractC4584f;
    }

    /* renamed from: e */
    private Map.Entry<Long, Long> m13063e(long j) {
        return this.f16207e.ceilingEntry(Long.valueOf(j));
    }

    /* renamed from: f */
    public static long m13062f(C2148a c2148a) {
        try {
            return C2500p0.m18455D0(C2500p0.m18456D(c2148a.f9258g));
        } catch (C1876h1 unused) {
            return -9223372036854775807L;
        }
    }

    /* renamed from: g */
    private void m13061g(long j, long j2) {
        Long l = this.f16207e.get(Long.valueOf(j2));
        if (l != null && l.longValue() <= j) {
            return;
        }
        this.f16207e.put(Long.valueOf(j2), Long.valueOf(j));
    }

    /* renamed from: h */
    public static boolean m13060h(String str, String str2) {
        return "urn:mpeg:dash:event:2012".equals(str) && (SdkVersion.MINI_VERSION.equals(str2) || "2".equals(str2) || "3".equals(str2));
    }

    /* renamed from: i */
    private void m13059i() {
        if (!this.f16210h) {
            return;
        }
        this.f16211i = true;
        this.f16210h = false;
        this.f16204b.mo13050a();
    }

    /* renamed from: l */
    private void m13056l() {
        this.f16204b.mo13049b(this.f16209g);
    }

    /* renamed from: p */
    private void m13052p() {
        Iterator<Map.Entry<Long, Long>> it = this.f16207e.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getKey().longValue() < this.f16208f.f16233h) {
                it.remove();
            }
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (this.f16212j) {
            return true;
        }
        if (message.what != 1) {
            return false;
        }
        C4352a c4352a = (C4352a) message.obj;
        m13061g(c4352a.f16213a, c4352a.f16214b);
        return true;
    }

    /* renamed from: j */
    boolean m13058j(long j) {
        C4356b c4356b = this.f16208f;
        boolean z = false;
        if (!c4356b.f16229d) {
            return false;
        }
        if (this.f16211i) {
            return true;
        }
        Map.Entry<Long, Long> m13063e = m13063e(c4356b.f16233h);
        if (m13063e != null && m13063e.getValue().longValue() < j) {
            this.f16209g = m13063e.getKey().longValue();
            m13056l();
            z = true;
        }
        if (z) {
            m13059i();
        }
        return z;
    }

    /* renamed from: k */
    public C4354c m13057k() {
        return new C4354c(this.f16203a);
    }

    /* renamed from: m */
    void m13055m(AbstractC2306e abstractC2306e) {
        this.f16210h = true;
    }

    /* renamed from: n */
    boolean m13054n(boolean z) {
        if (!this.f16208f.f16229d) {
            return false;
        }
        if (this.f16211i) {
            return true;
        }
        if (!z) {
            return false;
        }
        m13059i();
        return true;
    }

    /* renamed from: o */
    public void m13053o() {
        this.f16212j = true;
        this.f16206d.removeCallbacksAndMessages(null);
    }

    /* renamed from: q */
    public void m13051q(C4356b c4356b) {
        this.f16211i = false;
        this.f16209g = -9223372036854775807L;
        this.f16208f = c4356b;
        m13052p();
    }
}

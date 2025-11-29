package com.google.android.exoplayer2.source.dash;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import com.google.android.exoplayer2.source.dash.AbstractC4338c;
import com.google.android.exoplayer2.source.dash.C4346i;
import com.google.android.exoplayer2.source.dash.C4351k;
import com.google.android.exoplayer2.source.dash.p324l.AbstractC4364i;
import com.google.android.exoplayer2.source.dash.p324l.C4355a;
import com.google.android.exoplayer2.source.dash.p324l.C4356b;
import com.google.android.exoplayer2.source.dash.p324l.C4357c;
import com.google.android.exoplayer2.source.dash.p324l.C4361f;
import com.google.android.exoplayer2.source.dash.p324l.C4374k;
import com.google.android.exoplayer2.source.dash.p324l.C4377n;
import com.google.android.exoplayer2.upstream.AbstractC4582e0;
import com.google.android.exoplayer2.upstream.AbstractC4584f;
import com.google.android.exoplayer2.upstream.AbstractC4596g0;
import com.google.android.exoplayer2.upstream.AbstractC4612l0;
import com.google.android.exoplayer2.upstream.AbstractC4649o;
import com.google.android.exoplayer2.upstream.C4585f0;
import com.google.android.exoplayer2.upstream.C4602h0;
import com.google.android.exoplayer2.upstream.C4667y;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.RoundingMode;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p063c.p120j.p121a.p122a.AbstractC2563y1;
import p063c.p120j.p121a.p122a.C1627a1;
import p063c.p120j.p121a.p122a.C1876h1;
import p063c.p120j.p121a.p122a.C1880i0;
import p063c.p120j.p121a.p122a.C2539t0;
import p063c.p120j.p121a.p122a.p128g2.AbstractC1871y;
import p063c.p120j.p121a.p122a.p128g2.AbstractC1873z;
import p063c.p120j.p121a.p122a.p128g2.C1859s;
import p063c.p120j.p121a.p122a.p152l2.C2220b;
import p063c.p120j.p121a.p122a.p152l2.C2221c;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2240e0;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2246g0;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2250h0;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2260k;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2283q;
import p063c.p120j.p121a.p122a.p153m2.C2231a0;
import p063c.p120j.p121a.p122a.p153m2.C2285r;
import p063c.p120j.p121a.p122a.p153m2.C2321w;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2477h0;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p121a.p122a.p167p2.C2509u;
import p063c.p120j.p184b.p185a.C2665c;
import p063c.p120j.p184b.p187c.C2783a;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* loaded from: classes.dex */
public final class DashMediaSource extends AbstractC2260k {

    /* renamed from: A */
    private IOException f16079A;

    /* renamed from: B */
    private Handler f16080B;

    /* renamed from: C */
    private C1627a1.C1633f f16081C;

    /* renamed from: D */
    private Uri f16082D;

    /* renamed from: G */
    private Uri f16083G;

    /* renamed from: H */
    private C4356b f16084H;

    /* renamed from: I */
    private boolean f16085I;

    /* renamed from: J */
    private long f16086J;

    /* renamed from: K */
    private long f16087K;

    /* renamed from: L */
    private long f16088L;

    /* renamed from: M */
    private int f16089M;

    /* renamed from: N */
    private long f16090N;

    /* renamed from: O */
    private int f16091O;

    /* renamed from: g */
    private final C1627a1 f16092g;

    /* renamed from: h */
    private final boolean f16093h;

    /* renamed from: i */
    private final AbstractC4649o.AbstractC4650a f16094i;

    /* renamed from: j */
    private final AbstractC4338c.AbstractC4339a f16095j;

    /* renamed from: k */
    private final AbstractC2283q f16096k;

    /* renamed from: l */
    private final AbstractC1871y f16097l;

    /* renamed from: m */
    private final AbstractC4582e0 f16098m;

    /* renamed from: n */
    private final long f16099n;

    /* renamed from: o */
    private final AbstractC2246g0.C2247a f16100o;

    /* renamed from: p */
    private final C4602h0.AbstractC4603a<? extends C4356b> f16101p;

    /* renamed from: q */
    private final C4332e f16102q;

    /* renamed from: r */
    private final Object f16103r;

    /* renamed from: s */
    private final SparseArray<C4341e> f16104s;

    /* renamed from: t */
    private final Runnable f16105t;

    /* renamed from: u */
    private final Runnable f16106u;

    /* renamed from: v */
    private final C4351k.AbstractC4353b f16107v;

    /* renamed from: w */
    private final AbstractC4596g0 f16108w;

    /* renamed from: x */
    private AbstractC4649o f16109x;

    /* renamed from: y */
    private C4585f0 f16110y;

    /* renamed from: z */
    private AbstractC4612l0 f16111z;

    /* loaded from: classes.dex */
    public static final class Factory implements AbstractC2250h0 {

        /* renamed from: a */
        private final AbstractC4338c.AbstractC4339a f16112a;

        /* renamed from: b */
        private final AbstractC4649o.AbstractC4650a f16113b;

        /* renamed from: c */
        private AbstractC1873z f16114c;

        /* renamed from: d */
        private AbstractC2283q f16115d;

        /* renamed from: e */
        private AbstractC4582e0 f16116e;

        /* renamed from: f */
        private long f16117f;

        /* renamed from: g */
        private long f16118g;

        /* renamed from: h */
        private C4602h0.AbstractC4603a<? extends C4356b> f16119h;

        /* renamed from: i */
        private List<C2221c> f16120i;

        /* renamed from: j */
        private Object f16121j;

        public Factory(AbstractC4338c.AbstractC4339a abstractC4339a, AbstractC4649o.AbstractC4650a abstractC4650a) {
            this.f16112a = (AbstractC4338c.AbstractC4339a) C2469f.m18567e(abstractC4339a);
            this.f16113b = abstractC4650a;
            this.f16114c = new C1859s();
            this.f16116e = new C4667y();
            this.f16117f = -9223372036854775807L;
            this.f16118g = 30000L;
            this.f16115d = new C2285r();
            this.f16120i = Collections.emptyList();
        }

        public Factory(AbstractC4649o.AbstractC4650a abstractC4650a) {
            this(new C4346i.C4347a(abstractC4650a), abstractC4650a);
        }

        /* renamed from: a */
        public DashMediaSource m13139a(C1627a1 c1627a1) {
            C1627a1 c1627a12 = c1627a1;
            C2469f.m18567e(c1627a12.f7166b);
            C4602h0.AbstractC4603a abstractC4603a = this.f16119h;
            if (abstractC4603a == null) {
                abstractC4603a = new C4357c();
            }
            List<C2221c> list = c1627a12.f7166b.f7223e.isEmpty() ? this.f16120i : c1627a12.f7166b.f7223e;
            C2220b c2220b = !list.isEmpty() ? new C2220b(abstractC4603a, list) : abstractC4603a;
            C1627a1.C1634g c1634g = c1627a12.f7166b;
            boolean z = true;
            boolean z2 = c1634g.f7226h == null && this.f16121j != null;
            boolean z3 = c1634g.f7223e.isEmpty() && !list.isEmpty();
            if (c1627a12.f7167c.f7214b != -9223372036854775807L || this.f16117f == -9223372036854775807L) {
                z = false;
            }
            if (z2 || z3 || z) {
                C1627a1.C1630c m21358a = c1627a1.m21358a();
                if (z2) {
                    m21358a.m21351f(this.f16121j);
                }
                if (z3) {
                    m21358a.m21352e(list);
                }
                if (z) {
                    m21358a.m21354c(this.f16117f);
                }
                c1627a12 = m21358a.m21356a();
            }
            C1627a1 c1627a13 = c1627a12;
            return new DashMediaSource(c1627a13, null, this.f16113b, c2220b, this.f16112a, this.f16115d, this.f16114c.mo20619a(c1627a13), this.f16116e, this.f16118g, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.exoplayer2.source.dash.DashMediaSource$a */
    /* loaded from: classes.dex */
    public class C4328a implements C2477h0.AbstractC2479b {
        C4328a() {
        }

        @Override // p063c.p120j.p121a.p122a.p167p2.C2477h0.AbstractC2479b
        /* renamed from: a */
        public void mo13138a(IOException iOException) {
            DashMediaSource.this.m13149Y(iOException);
        }

        @Override // p063c.p120j.p121a.p122a.p167p2.C2477h0.AbstractC2479b
        /* renamed from: b */
        public void mo13137b() {
            DashMediaSource.this.m13148Z(C2477h0.m18541h());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.source.dash.DashMediaSource$b */
    /* loaded from: classes.dex */
    public static final class C4329b extends AbstractC2563y1 {

        /* renamed from: b */
        private final long f16123b;

        /* renamed from: c */
        private final long f16124c;

        /* renamed from: d */
        private final long f16125d;

        /* renamed from: e */
        private final int f16126e;

        /* renamed from: f */
        private final long f16127f;

        /* renamed from: g */
        private final long f16128g;

        /* renamed from: h */
        private final long f16129h;

        /* renamed from: i */
        private final C4356b f16130i;

        /* renamed from: j */
        private final C1627a1 f16131j;

        /* renamed from: k */
        private final C1627a1.C1633f f16132k;

        public C4329b(long j, long j2, long j3, int i, long j4, long j5, long j6, C4356b c4356b, C1627a1 c1627a1, C1627a1.C1633f c1633f) {
            C2469f.m18566f(c4356b.f16229d != (c1633f != null) ? false : true);
            this.f16123b = j;
            this.f16124c = j2;
            this.f16125d = j3;
            this.f16126e = i;
            this.f16127f = j4;
            this.f16128g = j5;
            this.f16129h = j6;
            this.f16130i = c4356b;
            this.f16131j = c1627a1;
            this.f16132k = c1633f;
        }

        /* renamed from: s */
        private long m13130s(long j) {
            AbstractC4343f mo12958l;
            long j2 = this.f16129h;
            if (!m13129t(this.f16130i)) {
                return j2;
            }
            if (j > 0) {
                j2 += j;
                if (j2 > this.f16128g) {
                    return -9223372036854775807L;
                }
            }
            long j3 = this.f16127f + j2;
            long m13035g = this.f16130i.m13035g(0);
            int i = 0;
            while (i < this.f16130i.m13037e() - 1 && j3 >= m13035g) {
                j3 -= m13035g;
                i++;
                m13035g = this.f16130i.m13035g(i);
            }
            C4361f m13038d = this.f16130i.m13038d(i);
            int m12966a = m13038d.m12966a(2);
            return (m12966a == -1 || (mo12958l = m13038d.f16261c.get(m12966a).f16222c.get(0).mo12958l()) == null || mo12958l.mo12935i(m13035g) == 0) ? j2 : (j2 + mo12958l.mo12943a(mo12958l.mo12938f(j3, m13035g))) - j3;
        }

        /* renamed from: t */
        private static boolean m13129t(C4356b c4356b) {
            return c4356b.f16229d && c4356b.f16230e != -9223372036854775807L && c4356b.f16227b == -9223372036854775807L;
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2563y1
        /* renamed from: b */
        public int mo13136b(Object obj) {
            int intValue;
            if ((obj instanceof Integer) && (intValue = ((Integer) obj).intValue() - this.f16126e) >= 0 && intValue < mo13134i()) {
                return intValue;
            }
            return -1;
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2563y1
        /* renamed from: g */
        public AbstractC2563y1.C2565b mo13135g(int i, AbstractC2563y1.C2565b c2565b, boolean z) {
            C2469f.m18569c(i, 0, mo13134i());
            Integer num = null;
            String str = z ? this.f16130i.m13038d(i).f16259a : null;
            if (z) {
                num = Integer.valueOf(this.f16126e + i);
            }
            return c2565b.m17813o(str, num, 0, this.f16130i.m13035g(i), C1880i0.m20606c(this.f16130i.m13038d(i).f16260b - this.f16130i.m13038d(0).f16260b) - this.f16127f);
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2563y1
        /* renamed from: i */
        public int mo13134i() {
            return this.f16130i.m13037e();
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2563y1
        /* renamed from: m */
        public Object mo13133m(int i) {
            C2469f.m18569c(i, 0, mo13134i());
            return Integer.valueOf(this.f16126e + i);
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2563y1
        /* renamed from: o */
        public AbstractC2563y1.C2566c mo13132o(int i, AbstractC2563y1.C2566c c2566c, long j) {
            C2469f.m18569c(i, 0, 1);
            long m13130s = m13130s(j);
            Object obj = AbstractC2563y1.C2566c.f10838a;
            C1627a1 c1627a1 = this.f16131j;
            C4356b c4356b = this.f16130i;
            return c2566c.m17805g(obj, c1627a1, c4356b, this.f16123b, this.f16124c, this.f16125d, true, m13129t(c4356b), this.f16132k, m13130s, this.f16128g, 0, mo13134i() - 1, this.f16127f);
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2563y1
        /* renamed from: p */
        public int mo13131p() {
            return 1;
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.dash.DashMediaSource$c */
    /* loaded from: classes.dex */
    private final class C4330c implements C4351k.AbstractC4353b {
        private C4330c() {
        }

        /* synthetic */ C4330c(DashMediaSource dashMediaSource, C4328a c4328a) {
            this();
        }

        @Override // com.google.android.exoplayer2.source.dash.C4351k.AbstractC4353b
        /* renamed from: a */
        public void mo13050a() {
            DashMediaSource.this.m13155S();
        }

        @Override // com.google.android.exoplayer2.source.dash.C4351k.AbstractC4353b
        /* renamed from: b */
        public void mo13049b(long j) {
            DashMediaSource.this.m13156R(j);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.exoplayer2.source.dash.DashMediaSource$d */
    /* loaded from: classes.dex */
    public static final class C4331d implements C4602h0.AbstractC4603a<Long> {

        /* renamed from: a */
        private static final Pattern f16134a = Pattern.compile("(.+?)(Z|((\\+|-|−)(\\d\\d)(:?(\\d\\d))?))");

        C4331d() {
        }

        @Override // com.google.android.exoplayer2.upstream.C4602h0.AbstractC4603a
        /* renamed from: b */
        public Long mo12103a(Uri uri, InputStream inputStream) {
            String readLine = new BufferedReader(new InputStreamReader(inputStream, C2665c.f12016c)).readLine();
            try {
                Matcher matcher = f16134a.matcher(readLine);
                if (!matcher.matches()) {
                    String valueOf = String.valueOf(readLine);
                    throw new C1876h1(valueOf.length() != 0 ? "Couldn't parse timestamp: ".concat(valueOf) : new String("Couldn't parse timestamp: "));
                }
                String group = matcher.group(1);
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US);
                simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
                long time = simpleDateFormat.parse(group).getTime();
                if (!"Z".equals(matcher.group(2))) {
                    long j = "+".equals(matcher.group(4)) ? 1L : -1L;
                    long parseLong = Long.parseLong(matcher.group(5));
                    String group2 = matcher.group(7);
                    time -= j * ((((parseLong * 60) + (TextUtils.isEmpty(group2) ? 0L : Long.parseLong(group2))) * 60) * 1000);
                }
                return Long.valueOf(time);
            } catch (ParseException e) {
                throw new C1876h1(e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.source.dash.DashMediaSource$e */
    /* loaded from: classes.dex */
    public final class C4332e implements C4585f0.AbstractC4587b<C4602h0<C4356b>> {
        private C4332e() {
        }

        /* synthetic */ C4332e(DashMediaSource dashMediaSource, C4328a c4328a) {
            this();
        }

        @Override // com.google.android.exoplayer2.upstream.C4585f0.AbstractC4587b
        /* renamed from: a */
        public void mo12131k(C4602h0<C4356b> c4602h0, long j, long j2, boolean z) {
            DashMediaSource.this.m13154T(c4602h0, j, j2);
        }

        @Override // com.google.android.exoplayer2.upstream.C4585f0.AbstractC4587b
        /* renamed from: b */
        public void mo12130l(C4602h0<C4356b> c4602h0, long j, long j2) {
            DashMediaSource.this.m13153U(c4602h0, j, j2);
        }

        @Override // com.google.android.exoplayer2.upstream.C4585f0.AbstractC4587b
        /* renamed from: c */
        public C4585f0.C4588c mo12129t(C4602h0<C4356b> c4602h0, long j, long j2, IOException iOException, int i) {
            return DashMediaSource.this.m13152V(c4602h0, j, j2, iOException, i);
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.dash.DashMediaSource$f */
    /* loaded from: classes.dex */
    final class C4333f implements AbstractC4596g0 {
        C4333f() {
        }

        /* renamed from: b */
        private void m13124b() {
            if (DashMediaSource.this.f16079A == null) {
                return;
            }
            throw DashMediaSource.this.f16079A;
        }

        @Override // com.google.android.exoplayer2.upstream.AbstractC4596g0
        /* renamed from: a */
        public void mo12118a() {
            DashMediaSource.this.f16110y.mo12118a();
            m13124b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.source.dash.DashMediaSource$g */
    /* loaded from: classes.dex */
    public final class C4334g implements C4585f0.AbstractC4587b<C4602h0<Long>> {
        private C4334g() {
        }

        /* synthetic */ C4334g(DashMediaSource dashMediaSource, C4328a c4328a) {
            this();
        }

        @Override // com.google.android.exoplayer2.upstream.C4585f0.AbstractC4587b
        /* renamed from: a */
        public void mo12131k(C4602h0<Long> c4602h0, long j, long j2, boolean z) {
            DashMediaSource.this.m13154T(c4602h0, j, j2);
        }

        @Override // com.google.android.exoplayer2.upstream.C4585f0.AbstractC4587b
        /* renamed from: b */
        public void mo12130l(C4602h0<Long> c4602h0, long j, long j2) {
            DashMediaSource.this.m13151W(c4602h0, j, j2);
        }

        @Override // com.google.android.exoplayer2.upstream.C4585f0.AbstractC4587b
        /* renamed from: c */
        public C4585f0.C4588c mo12129t(C4602h0<Long> c4602h0, long j, long j2, IOException iOException, int i) {
            return DashMediaSource.this.m13150X(c4602h0, j, j2, iOException);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.source.dash.DashMediaSource$h */
    /* loaded from: classes.dex */
    public static final class C4335h implements C4602h0.AbstractC4603a<Long> {
        private C4335h() {
        }

        /* synthetic */ C4335h(C4328a c4328a) {
            this();
        }

        @Override // com.google.android.exoplayer2.upstream.C4602h0.AbstractC4603a
        /* renamed from: b */
        public Long mo12103a(Uri uri, InputStream inputStream) {
            return Long.valueOf(C2500p0.m18455D0(new BufferedReader(new InputStreamReader(inputStream)).readLine()));
        }
    }

    static {
        C2539t0.m18061a("goog.exo.dash");
    }

    private DashMediaSource(C1627a1 c1627a1, C4356b c4356b, AbstractC4649o.AbstractC4650a abstractC4650a, C4602h0.AbstractC4603a<? extends C4356b> abstractC4603a, AbstractC4338c.AbstractC4339a abstractC4339a, AbstractC2283q abstractC2283q, AbstractC1871y abstractC1871y, AbstractC4582e0 abstractC4582e0, long j) {
        this.f16092g = c1627a1;
        this.f16081C = c1627a1.f7167c;
        this.f16082D = ((C1627a1.C1634g) C2469f.m18567e(c1627a1.f7166b)).f7219a;
        this.f16083G = c1627a1.f7166b.f7219a;
        this.f16084H = c4356b;
        this.f16094i = abstractC4650a;
        this.f16101p = abstractC4603a;
        this.f16095j = abstractC4339a;
        this.f16097l = abstractC1871y;
        this.f16098m = abstractC4582e0;
        this.f16099n = j;
        this.f16096k = abstractC2283q;
        boolean z = c4356b != null;
        this.f16093h = z;
        this.f16100o = m19382v(null);
        this.f16103r = new Object();
        this.f16104s = new SparseArray<>();
        this.f16107v = new C4330c(this, null);
        this.f16090N = -9223372036854775807L;
        this.f16088L = -9223372036854775807L;
        if (!z) {
            this.f16102q = new C4332e(this, null);
            this.f16108w = new C4333f();
            this.f16105t = new Runnable() { // from class: com.google.android.exoplayer2.source.dash.a
                @Override // java.lang.Runnable
                public final void run() {
                    DashMediaSource.this.m13141g0();
                }
            };
            this.f16106u = new Runnable() { // from class: com.google.android.exoplayer2.source.dash.b
                @Override // java.lang.Runnable
                public final void run() {
                    DashMediaSource.this.m13158P();
                }
            };
            return;
        }
        C2469f.m18566f(true ^ c4356b.f16229d);
        this.f16102q = null;
        this.f16105t = null;
        this.f16106u = null;
        this.f16108w = new AbstractC4596g0.C4597a();
    }

    /* synthetic */ DashMediaSource(C1627a1 c1627a1, C4356b c4356b, AbstractC4649o.AbstractC4650a abstractC4650a, C4602h0.AbstractC4603a abstractC4603a, AbstractC4338c.AbstractC4339a abstractC4339a, AbstractC2283q abstractC2283q, AbstractC1871y abstractC1871y, AbstractC4582e0 abstractC4582e0, long j, C4328a c4328a) {
        this(c1627a1, c4356b, abstractC4650a, abstractC4603a, abstractC4339a, abstractC2283q, abstractC1871y, abstractC4582e0, j);
    }

    /* renamed from: H */
    private static long m13166H(C4361f c4361f, long j, long j2) {
        long m20606c = C1880i0.m20606c(c4361f.f16260b);
        boolean m13162L = m13162L(c4361f);
        int i = 0;
        long j3 = Long.MAX_VALUE;
        int i2 = 0;
        while (i2 < c4361f.f16261c.size()) {
            C4355a c4355a = c4361f.f16261c.get(i2);
            List<AbstractC4364i> list = c4355a.f16222c;
            if ((!m13162L || c4355a.f16221b != 3) && !list.isEmpty()) {
                AbstractC4343f mo12958l = list.get(i).mo12958l();
                if (mo12958l == null) {
                    return m20606c + j;
                }
                int mo12934j = mo12958l.mo12934j(j, j2);
                if (mo12934j == 0) {
                    return m20606c;
                }
                long mo12941c = (mo12958l.mo12941c(j, j2) + mo12934j) - 1;
                j3 = Math.min(j3, mo12958l.mo12943a(mo12941c) + m20606c + mo12958l.mo12942b(mo12941c, j));
            }
            i2++;
            i = 0;
        }
        return j3;
    }

    /* renamed from: I */
    private static long m13165I(C4361f c4361f, long j, long j2) {
        long m20606c = C1880i0.m20606c(c4361f.f16260b);
        boolean m13162L = m13162L(c4361f);
        long j3 = m20606c;
        for (int i = 0; i < c4361f.f16261c.size(); i++) {
            C4355a c4355a = c4361f.f16261c.get(i);
            List<AbstractC4364i> list = c4355a.f16222c;
            if ((!m13162L || c4355a.f16221b != 3) && !list.isEmpty()) {
                AbstractC4343f mo12958l = list.get(0).mo12958l();
                if (mo12958l == null || mo12958l.mo12934j(j, j2) == 0) {
                    return m20606c;
                }
                j3 = Math.max(j3, mo12958l.mo12943a(mo12958l.mo12941c(j, j2)) + m20606c);
            }
        }
        return j3;
    }

    /* renamed from: J */
    private static long m13164J(C4356b c4356b, long j) {
        AbstractC4343f mo12958l;
        int m13037e = c4356b.m13037e() - 1;
        C4361f m13038d = c4356b.m13038d(m13037e);
        long m20606c = C1880i0.m20606c(m13038d.f16260b);
        long m13035g = c4356b.m13035g(m13037e);
        long m20606c2 = C1880i0.m20606c(j);
        long m20606c3 = C1880i0.m20606c(c4356b.f16226a);
        long m20606c4 = C1880i0.m20606c(5000L);
        for (int i = 0; i < m13038d.f16261c.size(); i++) {
            List<AbstractC4364i> list = m13038d.f16261c.get(i).f16222c;
            if (!list.isEmpty() && (mo12958l = list.get(0).mo12958l()) != null) {
                long mo12940d = ((m20606c3 + m20606c) + mo12958l.mo12940d(m13035g, m20606c2)) - m20606c2;
                if (mo12940d < m20606c4 - 100000 || (mo12940d > m20606c4 && mo12940d < m20606c4 + 100000)) {
                    m20606c4 = mo12940d;
                }
            }
        }
        return C2783a.m17119a(m20606c4, 1000L, RoundingMode.CEILING);
    }

    /* renamed from: K */
    private long m13163K() {
        return Math.min((this.f16089M - 1) * IjkMediaCodecInfo.RANK_MAX, 5000);
    }

    /* renamed from: L */
    private static boolean m13162L(C4361f c4361f) {
        for (int i = 0; i < c4361f.f16261c.size(); i++) {
            int i2 = c4361f.f16261c.get(i).f16221b;
            if (i2 == 1 || i2 == 2) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: M */
    private static boolean m13161M(C4361f c4361f) {
        for (int i = 0; i < c4361f.f16261c.size(); i++) {
            AbstractC4343f mo12958l = c4361f.f16261c.get(i).f16222c.get(0).mo12958l();
            if (mo12958l == null || mo12958l.mo12937g()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O */
    public /* synthetic */ void m13158P() {
        m13147a0(false);
    }

    /* renamed from: Q */
    private void m13157Q() {
        C2477h0.m18539j(this.f16110y, new C4328a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Y */
    public void m13149Y(IOException iOException) {
        C2509u.m18307d("DashMediaSource", "Failed to resolve time offset.", iOException);
        m13147a0(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Z */
    public void m13148Z(long j) {
        this.f16088L = j;
        m13147a0(true);
    }

    /* renamed from: a0 */
    private void m13147a0(boolean z) {
        C4361f c4361f;
        long j;
        long j2;
        for (int i = 0; i < this.f16104s.size(); i++) {
            int keyAt = this.f16104s.keyAt(i);
            if (keyAt >= this.f16091O) {
                this.f16104s.valueAt(i).m13108L(this.f16084H, keyAt - this.f16091O);
            }
        }
        C4361f m13038d = this.f16084H.m13038d(0);
        int m13037e = this.f16084H.m13037e() - 1;
        C4361f m13038d2 = this.f16084H.m13038d(m13037e);
        long m13035g = this.f16084H.m13035g(m13037e);
        long m20606c = C1880i0.m20606c(C2500p0.m18416X(this.f16088L));
        long m13165I = m13165I(m13038d, this.f16084H.m13035g(0), m20606c);
        long m13166H = m13166H(m13038d2, m13035g, m20606c);
        boolean z2 = this.f16084H.f16229d && !m13161M(m13038d2);
        if (z2) {
            long j3 = this.f16084H.f16231f;
            if (j3 != -9223372036854775807L) {
                m13165I = Math.max(m13165I, m13166H - C1880i0.m20606c(j3));
            }
        }
        long j4 = m13166H - m13165I;
        C4356b c4356b = this.f16084H;
        if (c4356b.f16229d) {
            C2469f.m18566f(c4356b.f16226a != -9223372036854775807L);
            long m20606c2 = (m20606c - C1880i0.m20606c(this.f16084H.f16226a)) - m13165I;
            m13140h0(m20606c2, j4);
            long m20605d = this.f16084H.f16226a + C1880i0.m20605d(m13165I);
            long m20606c3 = m20606c2 - C1880i0.m20606c(this.f16081C.f7214b);
            long min = Math.min(5000000L, j4 / 2);
            j = m20605d;
            j2 = m20606c3 < min ? min : m20606c3;
            c4361f = m13038d;
        } else {
            c4361f = m13038d;
            j = -9223372036854775807L;
            j2 = 0;
        }
        long m20606c4 = m13165I - C1880i0.m20606c(c4361f.f16260b);
        C4356b c4356b2 = this.f16084H;
        m19393B(new C4329b(c4356b2.f16226a, j, this.f16088L, this.f16091O, m20606c4, j4, j2, c4356b2, this.f16092g, c4356b2.f16229d ? this.f16081C : null));
        if (!this.f16093h) {
            this.f16080B.removeCallbacks(this.f16106u);
            if (z2) {
                this.f16080B.postDelayed(this.f16106u, m13164J(this.f16084H, C2500p0.m18416X(this.f16088L)));
            }
            if (this.f16085I) {
                m13141g0();
            } else if (z) {
                C4356b c4356b3 = this.f16084H;
                if (!c4356b3.f16229d) {
                    return;
                }
                long j5 = c4356b3.f16230e;
                if (j5 == -9223372036854775807L) {
                    return;
                }
                if (j5 == 0) {
                    j5 = 5000;
                }
                m13143e0(Math.max(0L, (this.f16086J + j5) - SystemClock.elapsedRealtime()));
            }
        }
    }

    /* renamed from: b0 */
    private void m13146b0(C4377n c4377n) {
        C4602h0.AbstractC4603a<Long> c4331d;
        String str = c4377n.f16312a;
        if (C2500p0.m18408b(str, "urn:mpeg:dash:utc:direct:2014") || C2500p0.m18408b(str, "urn:mpeg:dash:utc:direct:2012")) {
            m13145c0(c4377n);
            return;
        }
        if (C2500p0.m18408b(str, "urn:mpeg:dash:utc:http-iso:2014") || C2500p0.m18408b(str, "urn:mpeg:dash:utc:http-iso:2012")) {
            c4331d = new C4331d();
        } else if (!C2500p0.m18408b(str, "urn:mpeg:dash:utc:http-xsdate:2014") && !C2500p0.m18408b(str, "urn:mpeg:dash:utc:http-xsdate:2012")) {
            if (C2500p0.m18408b(str, "urn:mpeg:dash:utc:ntp:2014") || C2500p0.m18408b(str, "urn:mpeg:dash:utc:ntp:2012")) {
                m13157Q();
                return;
            } else {
                m13149Y(new IOException("Unsupported UTC timing scheme"));
                return;
            }
        } else {
            c4331d = new C4335h(null);
        }
        m13144d0(c4377n, c4331d);
    }

    /* renamed from: c0 */
    private void m13145c0(C4377n c4377n) {
        try {
            m13148Z(C2500p0.m18455D0(c4377n.f16313b) - this.f16087K);
        } catch (C1876h1 e) {
            m13149Y(e);
        }
    }

    /* renamed from: d0 */
    private void m13144d0(C4377n c4377n, C4602h0.AbstractC4603a<Long> abstractC4603a) {
        m13142f0(new C4602h0(this.f16109x, Uri.parse(c4377n.f16313b), 5, abstractC4603a), new C4334g(this, null), 1);
    }

    /* renamed from: e0 */
    private void m13143e0(long j) {
        this.f16080B.postDelayed(this.f16105t, j);
    }

    /* renamed from: f0 */
    private <T> void m13142f0(C4602h0<T> c4602h0, C4585f0.AbstractC4587b<C4602h0<T>> abstractC4587b, int i) {
        this.f16100o.m19442z(new C2321w(c4602h0.f17562a, c4602h0.f17563b, this.f16110y.m12132n(c4602h0, abstractC4587b, i)), c4602h0.f17564c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g0 */
    public void m13141g0() {
        Uri uri;
        this.f16080B.removeCallbacks(this.f16105t);
        if (this.f16110y.m12137i()) {
            return;
        }
        if (this.f16110y.m12136j()) {
            this.f16085I = true;
            return;
        }
        synchronized (this.f16103r) {
            uri = this.f16082D;
        }
        this.f16085I = false;
        m13142f0(new C4602h0(this.f16109x, uri, 4, this.f16101p), this.f16102q, this.f16098m.mo11858d(4));
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x0038, code lost:
        if (r5 != (-9223372036854775807L)) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x001b, code lost:
        if (r1 != (-9223372036854775807L)) goto L8;
     */
    /* renamed from: h0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m13140h0(long j, long j2) {
        float f;
        long j3 = this.f16092g.f7167c.f7216d;
        if (j3 == -9223372036854775807L) {
            C4374k c4374k = this.f16084H.f16235j;
            if (c4374k != null) {
                j3 = c4374k.f16304c;
            }
            j3 = C1880i0.m20605d(j);
        }
        long j4 = this.f16092g.f7167c.f7215c;
        if (j4 == -9223372036854775807L) {
            C4374k c4374k2 = this.f16084H.f16235j;
            if (c4374k2 != null) {
                j4 = c4374k2.f16303b;
            }
            j4 = C1880i0.m20605d(j - j2);
            if (j4 < 0 && j3 > 0) {
                j4 = 0;
            }
            long j5 = this.f16084H.f16228c;
            if (j5 != -9223372036854775807L) {
                j4 = Math.min(j4 + j5, j3);
            }
        }
        long j6 = j4;
        long j7 = this.f16081C.f7214b;
        if (j7 == -9223372036854775807L) {
            C4356b c4356b = this.f16084H;
            C4374k c4374k3 = c4356b.f16235j;
            if (c4374k3 != null) {
                long j8 = c4374k3.f16302a;
                if (j8 != -9223372036854775807L) {
                    j7 = j8;
                }
            }
            j7 = c4356b.f16232g;
            if (j7 == -9223372036854775807L) {
                j7 = this.f16099n;
            }
        }
        if (j7 < j6) {
            j7 = j6;
        }
        long m18376r = j7 > j3 ? C2500p0.m18376r(C1880i0.m20605d(j - Math.min(5000000L, j2 / 2)), j6, j3) : j7;
        C1627a1.C1633f c1633f = this.f16092g.f7167c;
        float f2 = c1633f.f7217e;
        if (f2 == -3.4028235E38f) {
            C4374k c4374k4 = this.f16084H.f16235j;
            f2 = c4374k4 != null ? c4374k4.f16305d : -3.4028235E38f;
        }
        float f3 = c1633f.f7218f;
        if (f3 == -3.4028235E38f) {
            C4374k c4374k5 = this.f16084H.f16235j;
            if (c4374k5 == null) {
                f = -3.4028235E38f;
                this.f16081C = new C1627a1.C1633f(m18376r, j6, j3, f2, f);
            }
            f3 = c4374k5.f16306e;
        }
        f = f3;
        this.f16081C = new C1627a1.C1633f(m18376r, j6, j3, f2, f);
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2260k
    /* renamed from: A */
    protected void mo12661A(AbstractC4612l0 abstractC4612l0) {
        this.f16111z = abstractC4612l0;
        this.f16097l.mo20620e();
        if (this.f16093h) {
            m13147a0(false);
            return;
        }
        this.f16109x = this.f16094i.mo27661createDataSource();
        this.f16110y = new C4585f0("Loader:DashMediaSource");
        this.f16080B = C2500p0.m18366w();
        m13141g0();
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2260k
    /* renamed from: C */
    protected void mo12660C() {
        this.f16085I = false;
        this.f16109x = null;
        C4585f0 c4585f0 = this.f16110y;
        if (c4585f0 != null) {
            c4585f0.m12134l();
            this.f16110y = null;
        }
        this.f16086J = 0L;
        this.f16087K = 0L;
        this.f16084H = this.f16093h ? this.f16084H : null;
        this.f16082D = this.f16083G;
        this.f16079A = null;
        Handler handler = this.f16080B;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f16080B = null;
        }
        this.f16088L = -9223372036854775807L;
        this.f16089M = 0;
        this.f16090N = -9223372036854775807L;
        this.f16091O = 0;
        this.f16104s.clear();
        this.f16097l.release();
    }

    /* renamed from: R */
    void m13156R(long j) {
        long j2 = this.f16090N;
        if (j2 == -9223372036854775807L || j2 < j) {
            this.f16090N = j;
        }
    }

    /* renamed from: S */
    void m13155S() {
        this.f16080B.removeCallbacks(this.f16106u);
        m13141g0();
    }

    /* renamed from: T */
    void m13154T(C4602h0<?> c4602h0, long j, long j2) {
        C2321w c2321w = new C2321w(c4602h0.f17562a, c4602h0.f17563b, c4602h0.m12104f(), c4602h0.m12106d(), j, j2, c4602h0.m12108b());
        this.f16098m.mo11860b(c4602h0.f17562a);
        this.f16100o.m19451q(c2321w, c4602h0.f17564c);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00c6  */
    /* renamed from: U */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void m13153U(C4602h0<C4356b> c4602h0, long j, long j2) {
        boolean z;
        String str;
        String sb;
        C2321w c2321w = new C2321w(c4602h0.f17562a, c4602h0.f17563b, c4602h0.m12104f(), c4602h0.m12106d(), j, j2, c4602h0.m12108b());
        this.f16098m.mo11860b(c4602h0.f17562a);
        this.f16100o.m19448t(c2321w, c4602h0.f17564c);
        C4356b m12105e = c4602h0.m12105e();
        C4356b c4356b = this.f16084H;
        boolean z2 = false;
        int m13037e = c4356b == null ? 0 : c4356b.m13037e();
        long j3 = m12105e.m13038d(0).f16260b;
        int i = 0;
        while (i < m13037e && this.f16084H.m13038d(i).f16260b < j3) {
            i++;
        }
        if (m12105e.f16229d) {
            if (m13037e - i > m12105e.m13037e()) {
                str = "DashMediaSource";
                sb = "Loaded out of sync manifest";
            } else {
                long j4 = this.f16090N;
                if (j4 != -9223372036854775807L) {
                    long j5 = m12105e.f16233h;
                    if (1000 * j5 <= j4) {
                        str = "DashMediaSource";
                        StringBuilder sb2 = new StringBuilder(73);
                        sb2.append("Loaded stale dynamic manifest: ");
                        sb2.append(j5);
                        sb2.append(", ");
                        sb2.append(j4);
                        sb = sb2.toString();
                    }
                }
                z = false;
                if (!z) {
                    int i2 = this.f16089M;
                    this.f16089M = i2 + 1;
                    if (i2 < this.f16098m.mo11858d(c4602h0.f17564c)) {
                        m13143e0(m13163K());
                        return;
                    } else {
                        this.f16079A = new C4340d();
                        return;
                    }
                }
                this.f16089M = 0;
            }
            C2509u.m18303h(str, sb);
            z = true;
            if (!z) {
            }
        }
        this.f16084H = m12105e;
        this.f16085I = m12105e.f16229d & this.f16085I;
        this.f16086J = j - j2;
        this.f16087K = j;
        synchronized (this.f16103r) {
            if (c4602h0.f17563b.f17714a == this.f16082D) {
                z2 = true;
            }
            if (z2) {
                Uri uri = this.f16084H.f16236k;
                if (uri == null) {
                    uri = c4602h0.m12104f();
                }
                this.f16082D = uri;
            }
        }
        if (m13037e == 0) {
            C4356b c4356b2 = this.f16084H;
            if (c4356b2.f16229d) {
                C4377n c4377n = c4356b2.f16234i;
                if (c4377n != null) {
                    m13146b0(c4377n);
                    return;
                } else {
                    m13157Q();
                    return;
                }
            }
        } else {
            this.f16091O += i;
        }
        m13147a0(true);
    }

    /* renamed from: V */
    C4585f0.C4588c m13152V(C4602h0<C4356b> c4602h0, long j, long j2, IOException iOException, int i) {
        C2321w c2321w = new C2321w(c4602h0.f17562a, c4602h0.f17563b, c4602h0.m12104f(), c4602h0.m12106d(), j, j2, c4602h0.m12108b());
        long mo11861a = this.f16098m.mo11861a(new AbstractC4582e0.C4583a(c2321w, new C2231a0(c4602h0.f17564c), iOException, i));
        C4585f0.C4588c m12138h = mo11861a == -9223372036854775807L ? C4585f0.f17536d : C4585f0.m12138h(false, mo11861a);
        boolean z = !m12138h.m12126c();
        this.f16100o.m19444x(c2321w, c4602h0.f17564c, iOException, z);
        if (z) {
            this.f16098m.mo11860b(c4602h0.f17562a);
        }
        return m12138h;
    }

    /* renamed from: W */
    void m13151W(C4602h0<Long> c4602h0, long j, long j2) {
        C2321w c2321w = new C2321w(c4602h0.f17562a, c4602h0.f17563b, c4602h0.m12104f(), c4602h0.m12106d(), j, j2, c4602h0.m12108b());
        this.f16098m.mo11860b(c4602h0.f17562a);
        this.f16100o.m19448t(c2321w, c4602h0.f17564c);
        m13148Z(c4602h0.m12105e().longValue() - j);
    }

    /* renamed from: X */
    C4585f0.C4588c m13150X(C4602h0<Long> c4602h0, long j, long j2, IOException iOException) {
        this.f16100o.m19444x(new C2321w(c4602h0.f17562a, c4602h0.f17563b, c4602h0.m12104f(), c4602h0.m12106d(), j, j2, c4602h0.m12108b()), c4602h0.f17564c, iOException, true);
        this.f16098m.mo11860b(c4602h0.f17562a);
        m13149Y(iOException);
        return C4585f0.f17535c;
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2240e0
    /* renamed from: a */
    public AbstractC2233b0 mo12652a(AbstractC2240e0.C2241a c2241a, AbstractC4584f abstractC4584f, long j) {
        int intValue = ((Integer) c2241a.f9447a).intValue() - this.f16091O;
        AbstractC2246g0.C2247a m19381w = m19381w(c2241a, this.f16084H.m13038d(intValue).f16260b);
        C4341e c4341e = new C4341e(this.f16091O + intValue, this.f16084H, intValue, this.f16095j, this.f16111z, this.f16097l, m19384s(c2241a), this.f16098m, m19381w, this.f16088L, this.f16108w, abstractC4584f, this.f16096k, this.f16107v);
        this.f16104s.put(c4341e.f16142c, c4341e);
        return c4341e;
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2240e0
    /* renamed from: h */
    public C1627a1 mo12651h() {
        return this.f16092g;
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2240e0
    /* renamed from: j */
    public void mo12650j() {
        this.f16108w.mo12118a();
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2240e0
    /* renamed from: n */
    public void mo12649n(AbstractC2233b0 abstractC2233b0) {
        C4341e c4341e = (C4341e) abstractC2233b0;
        c4341e.m13112H();
        this.f16104s.remove(c4341e.f16142c);
    }
}

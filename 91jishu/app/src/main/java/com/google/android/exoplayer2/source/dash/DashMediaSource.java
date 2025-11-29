package com.google.android.exoplayer2.source.dash;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import com.google.android.exoplayer2.source.dash.AbstractC4265c;
import com.google.android.exoplayer2.source.dash.C4273i;
import com.google.android.exoplayer2.source.dash.C4278k;
import com.google.android.exoplayer2.source.dash.p319l.AbstractC4291i;
import com.google.android.exoplayer2.source.dash.p319l.C4282a;
import com.google.android.exoplayer2.source.dash.p319l.C4283b;
import com.google.android.exoplayer2.source.dash.p319l.C4284c;
import com.google.android.exoplayer2.source.dash.p319l.C4288f;
import com.google.android.exoplayer2.source.dash.p319l.C4301k;
import com.google.android.exoplayer2.source.dash.p319l.C4304n;
import com.google.android.exoplayer2.upstream.AbstractC4509e0;
import com.google.android.exoplayer2.upstream.AbstractC4511f;
import com.google.android.exoplayer2.upstream.AbstractC4523g0;
import com.google.android.exoplayer2.upstream.AbstractC4539l0;
import com.google.android.exoplayer2.upstream.AbstractC4576o;
import com.google.android.exoplayer2.upstream.C4512f0;
import com.google.android.exoplayer2.upstream.C4529h0;
import com.google.android.exoplayer2.upstream.C4594y;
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
import p063c.p118i.p119a.p120a.AbstractC2539y1;
import p063c.p118i.p119a.p120a.C1603a1;
import p063c.p118i.p119a.p120a.C1852h1;
import p063c.p118i.p119a.p120a.C1856i0;
import p063c.p118i.p119a.p120a.C2515t0;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1847y;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1849z;
import p063c.p118i.p119a.p120a.p126g2.C1835s;
import p063c.p118i.p119a.p120a.p150l2.C2196b;
import p063c.p118i.p119a.p120a.p150l2.C2197c;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2216e0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2222g0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2226h0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2236k;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2259q;
import p063c.p118i.p119a.p120a.p151m2.C2207a0;
import p063c.p118i.p119a.p120a.p151m2.C2261r;
import p063c.p118i.p119a.p120a.p151m2.C2297w;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2453h0;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p119a.p120a.p165p2.C2485u;
import p063c.p118i.p182b.p183a.C2641c;
import p063c.p118i.p182b.p185c.C2759a;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* loaded from: classes.dex */
public final class DashMediaSource extends AbstractC2236k {

    /* renamed from: A */
    private IOException f15906A;

    /* renamed from: B */
    private Handler f15907B;

    /* renamed from: C */
    private C1603a1.C1609f f15908C;

    /* renamed from: D */
    private Uri f15909D;

    /* renamed from: G */
    private Uri f15910G;

    /* renamed from: H */
    private C4283b f15911H;

    /* renamed from: I */
    private boolean f15912I;

    /* renamed from: J */
    private long f15913J;

    /* renamed from: K */
    private long f15914K;

    /* renamed from: L */
    private long f15915L;

    /* renamed from: M */
    private int f15916M;

    /* renamed from: N */
    private long f15917N;

    /* renamed from: O */
    private int f15918O;

    /* renamed from: g */
    private final C1603a1 f15919g;

    /* renamed from: h */
    private final boolean f15920h;

    /* renamed from: i */
    private final AbstractC4576o.AbstractC4577a f15921i;

    /* renamed from: j */
    private final AbstractC4265c.AbstractC4266a f15922j;

    /* renamed from: k */
    private final AbstractC2259q f15923k;

    /* renamed from: l */
    private final AbstractC1847y f15924l;

    /* renamed from: m */
    private final AbstractC4509e0 f15925m;

    /* renamed from: n */
    private final long f15926n;

    /* renamed from: o */
    private final AbstractC2222g0.C2223a f15927o;

    /* renamed from: p */
    private final C4529h0.AbstractC4530a<? extends C4283b> f15928p;

    /* renamed from: q */
    private final C4259e f15929q;

    /* renamed from: r */
    private final Object f15930r;

    /* renamed from: s */
    private final SparseArray<C4268e> f15931s;

    /* renamed from: t */
    private final Runnable f15932t;

    /* renamed from: u */
    private final Runnable f15933u;

    /* renamed from: v */
    private final C4278k.AbstractC4280b f15934v;

    /* renamed from: w */
    private final AbstractC4523g0 f15935w;

    /* renamed from: x */
    private AbstractC4576o f15936x;

    /* renamed from: y */
    private C4512f0 f15937y;

    /* renamed from: z */
    private AbstractC4539l0 f15938z;

    /* loaded from: classes.dex */
    public static final class Factory implements AbstractC2226h0 {

        /* renamed from: a */
        private final AbstractC4265c.AbstractC4266a f15939a;

        /* renamed from: b */
        private final AbstractC4576o.AbstractC4577a f15940b;

        /* renamed from: c */
        private AbstractC1849z f15941c;

        /* renamed from: d */
        private AbstractC2259q f15942d;

        /* renamed from: e */
        private AbstractC4509e0 f15943e;

        /* renamed from: f */
        private long f15944f;

        /* renamed from: g */
        private long f15945g;

        /* renamed from: h */
        private C4529h0.AbstractC4530a<? extends C4283b> f15946h;

        /* renamed from: i */
        private List<C2197c> f15947i;

        /* renamed from: j */
        private Object f15948j;

        public Factory(AbstractC4265c.AbstractC4266a abstractC4266a, AbstractC4576o.AbstractC4577a abstractC4577a) {
            this.f15939a = (AbstractC4265c.AbstractC4266a) C2445f.m17560e(abstractC4266a);
            this.f15940b = abstractC4577a;
            this.f15941c = new C1835s();
            this.f15943e = new C4594y();
            this.f15944f = -9223372036854775807L;
            this.f15945g = 30000L;
            this.f15942d = new C2261r();
            this.f15947i = Collections.emptyList();
        }

        public Factory(AbstractC4576o.AbstractC4577a abstractC4577a) {
            this(new C4273i.C4274a(abstractC4577a), abstractC4577a);
        }

        /* renamed from: a */
        public DashMediaSource m12229a(C1603a1 c1603a1) {
            C1603a1 c1603a12 = c1603a1;
            C2445f.m17560e(c1603a12.f7138b);
            C4529h0.AbstractC4530a abstractC4530a = this.f15946h;
            if (abstractC4530a == null) {
                abstractC4530a = new C4284c();
            }
            List<C2197c> list = c1603a12.f7138b.f7195e.isEmpty() ? this.f15947i : c1603a12.f7138b.f7195e;
            C2196b c2196b = !list.isEmpty() ? new C2196b(abstractC4530a, list) : abstractC4530a;
            C1603a1.C1610g c1610g = c1603a12.f7138b;
            boolean z = true;
            boolean z2 = c1610g.f7198h == null && this.f15948j != null;
            boolean z3 = c1610g.f7195e.isEmpty() && !list.isEmpty();
            if (c1603a12.f7139c.f7186b != -9223372036854775807L || this.f15944f == -9223372036854775807L) {
                z = false;
            }
            if (z2 || z3 || z) {
                C1603a1.C1606c m20351a = c1603a1.m20351a();
                if (z2) {
                    m20351a.m20344f(this.f15948j);
                }
                if (z3) {
                    m20351a.m20345e(list);
                }
                if (z) {
                    m20351a.m20347c(this.f15944f);
                }
                c1603a12 = m20351a.m20349a();
            }
            C1603a1 c1603a13 = c1603a12;
            return new DashMediaSource(c1603a13, null, this.f15940b, c2196b, this.f15939a, this.f15942d, this.f15941c.mo19612a(c1603a13), this.f15943e, this.f15945g, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.exoplayer2.source.dash.DashMediaSource$a */
    /* loaded from: classes.dex */
    public class C4255a implements C2453h0.AbstractC2455b {
        C4255a() {
        }

        @Override // p063c.p118i.p119a.p120a.p165p2.C2453h0.AbstractC2455b
        /* renamed from: a */
        public void mo12228a(IOException iOException) {
            DashMediaSource.this.m12239Y(iOException);
        }

        @Override // p063c.p118i.p119a.p120a.p165p2.C2453h0.AbstractC2455b
        /* renamed from: b */
        public void mo12227b() {
            DashMediaSource.this.m12238Z(C2453h0.m17534h());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.source.dash.DashMediaSource$b */
    /* loaded from: classes.dex */
    public static final class C4256b extends AbstractC2539y1 {

        /* renamed from: b */
        private final long f15950b;

        /* renamed from: c */
        private final long f15951c;

        /* renamed from: d */
        private final long f15952d;

        /* renamed from: e */
        private final int f15953e;

        /* renamed from: f */
        private final long f15954f;

        /* renamed from: g */
        private final long f15955g;

        /* renamed from: h */
        private final long f15956h;

        /* renamed from: i */
        private final C4283b f15957i;

        /* renamed from: j */
        private final C1603a1 f15958j;

        /* renamed from: k */
        private final C1603a1.C1609f f15959k;

        public C4256b(long j, long j2, long j3, int i, long j4, long j5, long j6, C4283b c4283b, C1603a1 c1603a1, C1603a1.C1609f c1609f) {
            C2445f.m17559f(c4283b.f16056d != (c1609f != null) ? false : true);
            this.f15950b = j;
            this.f15951c = j2;
            this.f15952d = j3;
            this.f15953e = i;
            this.f15954f = j4;
            this.f15955g = j5;
            this.f15956h = j6;
            this.f15957i = c4283b;
            this.f15958j = c1603a1;
            this.f15959k = c1609f;
        }

        /* renamed from: s */
        private long m12220s(long j) {
            AbstractC4270f mo12048l;
            long j2 = this.f15956h;
            if (!m12219t(this.f15957i)) {
                return j2;
            }
            if (j > 0) {
                j2 += j;
                if (j2 > this.f15955g) {
                    return -9223372036854775807L;
                }
            }
            long j3 = this.f15954f + j2;
            long m12125g = this.f15957i.m12125g(0);
            int i = 0;
            while (i < this.f15957i.m12127e() - 1 && j3 >= m12125g) {
                j3 -= m12125g;
                i++;
                m12125g = this.f15957i.m12125g(i);
            }
            C4288f m12128d = this.f15957i.m12128d(i);
            int m12056a = m12128d.m12056a(2);
            return (m12056a == -1 || (mo12048l = m12128d.f16088c.get(m12056a).f16049c.get(0).mo12048l()) == null || mo12048l.mo12025i(m12125g) == 0) ? j2 : (j2 + mo12048l.mo12033a(mo12048l.mo12028f(j3, m12125g))) - j3;
        }

        /* renamed from: t */
        private static boolean m12219t(C4283b c4283b) {
            return c4283b.f16056d && c4283b.f16057e != -9223372036854775807L && c4283b.f16054b == -9223372036854775807L;
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2539y1
        /* renamed from: b */
        public int mo12226b(Object obj) {
            int intValue;
            if ((obj instanceof Integer) && (intValue = ((Integer) obj).intValue() - this.f15953e) >= 0 && intValue < mo12224i()) {
                return intValue;
            }
            return -1;
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2539y1
        /* renamed from: g */
        public AbstractC2539y1.C2541b mo12225g(int i, AbstractC2539y1.C2541b c2541b, boolean z) {
            C2445f.m17562c(i, 0, mo12224i());
            Integer num = null;
            String str = z ? this.f15957i.m12128d(i).f16086a : null;
            if (z) {
                num = Integer.valueOf(this.f15953e + i);
            }
            return c2541b.m16806o(str, num, 0, this.f15957i.m12125g(i), C1856i0.m19599c(this.f15957i.m12128d(i).f16087b - this.f15957i.m12128d(0).f16087b) - this.f15954f);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2539y1
        /* renamed from: i */
        public int mo12224i() {
            return this.f15957i.m12127e();
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2539y1
        /* renamed from: m */
        public Object mo12223m(int i) {
            C2445f.m17562c(i, 0, mo12224i());
            return Integer.valueOf(this.f15953e + i);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2539y1
        /* renamed from: o */
        public AbstractC2539y1.C2542c mo12222o(int i, AbstractC2539y1.C2542c c2542c, long j) {
            C2445f.m17562c(i, 0, 1);
            long m12220s = m12220s(j);
            Object obj = AbstractC2539y1.C2542c.f10810a;
            C1603a1 c1603a1 = this.f15958j;
            C4283b c4283b = this.f15957i;
            return c2542c.m16798g(obj, c1603a1, c4283b, this.f15950b, this.f15951c, this.f15952d, true, m12219t(c4283b), this.f15959k, m12220s, this.f15955g, 0, mo12224i() - 1, this.f15954f);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2539y1
        /* renamed from: p */
        public int mo12221p() {
            return 1;
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.dash.DashMediaSource$c */
    /* loaded from: classes.dex */
    private final class C4257c implements C4278k.AbstractC4280b {
        private C4257c() {
        }

        /* synthetic */ C4257c(DashMediaSource dashMediaSource, C4255a c4255a) {
            this();
        }

        @Override // com.google.android.exoplayer2.source.dash.C4278k.AbstractC4280b
        /* renamed from: a */
        public void mo12140a() {
            DashMediaSource.this.m12245S();
        }

        @Override // com.google.android.exoplayer2.source.dash.C4278k.AbstractC4280b
        /* renamed from: b */
        public void mo12139b(long j) {
            DashMediaSource.this.m12246R(j);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.exoplayer2.source.dash.DashMediaSource$d */
    /* loaded from: classes.dex */
    public static final class C4258d implements C4529h0.AbstractC4530a<Long> {

        /* renamed from: a */
        private static final Pattern f15961a = Pattern.compile("(.+?)(Z|((\\+|-|−)(\\d\\d)(:?(\\d\\d))?))");

        C4258d() {
        }

        @Override // com.google.android.exoplayer2.upstream.C4529h0.AbstractC4530a
        /* renamed from: b */
        public Long mo11193a(Uri uri, InputStream inputStream) {
            String readLine = new BufferedReader(new InputStreamReader(inputStream, C2641c.f11988c)).readLine();
            try {
                Matcher matcher = f15961a.matcher(readLine);
                if (!matcher.matches()) {
                    String valueOf = String.valueOf(readLine);
                    throw new C1852h1(valueOf.length() != 0 ? "Couldn't parse timestamp: ".concat(valueOf) : new String("Couldn't parse timestamp: "));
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
                throw new C1852h1(e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.source.dash.DashMediaSource$e */
    /* loaded from: classes.dex */
    public final class C4259e implements C4512f0.AbstractC4514b<C4529h0<C4283b>> {
        private C4259e() {
        }

        /* synthetic */ C4259e(DashMediaSource dashMediaSource, C4255a c4255a) {
            this();
        }

        @Override // com.google.android.exoplayer2.upstream.C4512f0.AbstractC4514b
        /* renamed from: a */
        public void mo11221k(C4529h0<C4283b> c4529h0, long j, long j2, boolean z) {
            DashMediaSource.this.m12244T(c4529h0, j, j2);
        }

        @Override // com.google.android.exoplayer2.upstream.C4512f0.AbstractC4514b
        /* renamed from: b */
        public void mo11220l(C4529h0<C4283b> c4529h0, long j, long j2) {
            DashMediaSource.this.m12243U(c4529h0, j, j2);
        }

        @Override // com.google.android.exoplayer2.upstream.C4512f0.AbstractC4514b
        /* renamed from: c */
        public C4512f0.C4515c mo11219t(C4529h0<C4283b> c4529h0, long j, long j2, IOException iOException, int i) {
            return DashMediaSource.this.m12242V(c4529h0, j, j2, iOException, i);
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.dash.DashMediaSource$f */
    /* loaded from: classes.dex */
    final class C4260f implements AbstractC4523g0 {
        C4260f() {
        }

        /* renamed from: b */
        private void m12214b() {
            if (DashMediaSource.this.f15906A == null) {
                return;
            }
            throw DashMediaSource.this.f15906A;
        }

        @Override // com.google.android.exoplayer2.upstream.AbstractC4523g0
        /* renamed from: a */
        public void mo11208a() {
            DashMediaSource.this.f15937y.mo11208a();
            m12214b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.source.dash.DashMediaSource$g */
    /* loaded from: classes.dex */
    public final class C4261g implements C4512f0.AbstractC4514b<C4529h0<Long>> {
        private C4261g() {
        }

        /* synthetic */ C4261g(DashMediaSource dashMediaSource, C4255a c4255a) {
            this();
        }

        @Override // com.google.android.exoplayer2.upstream.C4512f0.AbstractC4514b
        /* renamed from: a */
        public void mo11221k(C4529h0<Long> c4529h0, long j, long j2, boolean z) {
            DashMediaSource.this.m12244T(c4529h0, j, j2);
        }

        @Override // com.google.android.exoplayer2.upstream.C4512f0.AbstractC4514b
        /* renamed from: b */
        public void mo11220l(C4529h0<Long> c4529h0, long j, long j2) {
            DashMediaSource.this.m12241W(c4529h0, j, j2);
        }

        @Override // com.google.android.exoplayer2.upstream.C4512f0.AbstractC4514b
        /* renamed from: c */
        public C4512f0.C4515c mo11219t(C4529h0<Long> c4529h0, long j, long j2, IOException iOException, int i) {
            return DashMediaSource.this.m12240X(c4529h0, j, j2, iOException);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.source.dash.DashMediaSource$h */
    /* loaded from: classes.dex */
    public static final class C4262h implements C4529h0.AbstractC4530a<Long> {
        private C4262h() {
        }

        /* synthetic */ C4262h(C4255a c4255a) {
            this();
        }

        @Override // com.google.android.exoplayer2.upstream.C4529h0.AbstractC4530a
        /* renamed from: b */
        public Long mo11193a(Uri uri, InputStream inputStream) {
            return Long.valueOf(C2476p0.m17448D0(new BufferedReader(new InputStreamReader(inputStream)).readLine()));
        }
    }

    static {
        C2515t0.m17054a("goog.exo.dash");
    }

    private DashMediaSource(C1603a1 c1603a1, C4283b c4283b, AbstractC4576o.AbstractC4577a abstractC4577a, C4529h0.AbstractC4530a<? extends C4283b> abstractC4530a, AbstractC4265c.AbstractC4266a abstractC4266a, AbstractC2259q abstractC2259q, AbstractC1847y abstractC1847y, AbstractC4509e0 abstractC4509e0, long j) {
        this.f15919g = c1603a1;
        this.f15908C = c1603a1.f7139c;
        this.f15909D = ((C1603a1.C1610g) C2445f.m17560e(c1603a1.f7138b)).f7191a;
        this.f15910G = c1603a1.f7138b.f7191a;
        this.f15911H = c4283b;
        this.f15921i = abstractC4577a;
        this.f15928p = abstractC4530a;
        this.f15922j = abstractC4266a;
        this.f15924l = abstractC1847y;
        this.f15925m = abstractC4509e0;
        this.f15926n = j;
        this.f15923k = abstractC2259q;
        boolean z = c4283b != null;
        this.f15920h = z;
        this.f15927o = m18375v(null);
        this.f15930r = new Object();
        this.f15931s = new SparseArray<>();
        this.f15934v = new C4257c(this, null);
        this.f15917N = -9223372036854775807L;
        this.f15915L = -9223372036854775807L;
        if (!z) {
            this.f15929q = new C4259e(this, null);
            this.f15935w = new C4260f();
            this.f15932t = new Runnable() { // from class: com.google.android.exoplayer2.source.dash.a
                @Override // java.lang.Runnable
                public final void run() {
                    DashMediaSource.this.m12231g0();
                }
            };
            this.f15933u = new Runnable() { // from class: com.google.android.exoplayer2.source.dash.b
                @Override // java.lang.Runnable
                public final void run() {
                    DashMediaSource.this.m12248P();
                }
            };
            return;
        }
        C2445f.m17559f(true ^ c4283b.f16056d);
        this.f15929q = null;
        this.f15932t = null;
        this.f15933u = null;
        this.f15935w = new AbstractC4523g0.C4524a();
    }

    /* synthetic */ DashMediaSource(C1603a1 c1603a1, C4283b c4283b, AbstractC4576o.AbstractC4577a abstractC4577a, C4529h0.AbstractC4530a abstractC4530a, AbstractC4265c.AbstractC4266a abstractC4266a, AbstractC2259q abstractC2259q, AbstractC1847y abstractC1847y, AbstractC4509e0 abstractC4509e0, long j, C4255a c4255a) {
        this(c1603a1, c4283b, abstractC4577a, abstractC4530a, abstractC4266a, abstractC2259q, abstractC1847y, abstractC4509e0, j);
    }

    /* renamed from: H */
    private static long m12256H(C4288f c4288f, long j, long j2) {
        long m19599c = C1856i0.m19599c(c4288f.f16087b);
        boolean m12252L = m12252L(c4288f);
        int i = 0;
        long j3 = Long.MAX_VALUE;
        int i2 = 0;
        while (i2 < c4288f.f16088c.size()) {
            C4282a c4282a = c4288f.f16088c.get(i2);
            List<AbstractC4291i> list = c4282a.f16049c;
            if ((!m12252L || c4282a.f16048b != 3) && !list.isEmpty()) {
                AbstractC4270f mo12048l = list.get(i).mo12048l();
                if (mo12048l == null) {
                    return m19599c + j;
                }
                int mo12024j = mo12048l.mo12024j(j, j2);
                if (mo12024j == 0) {
                    return m19599c;
                }
                long mo12031c = (mo12048l.mo12031c(j, j2) + mo12024j) - 1;
                j3 = Math.min(j3, mo12048l.mo12033a(mo12031c) + m19599c + mo12048l.mo12032b(mo12031c, j));
            }
            i2++;
            i = 0;
        }
        return j3;
    }

    /* renamed from: I */
    private static long m12255I(C4288f c4288f, long j, long j2) {
        long m19599c = C1856i0.m19599c(c4288f.f16087b);
        boolean m12252L = m12252L(c4288f);
        long j3 = m19599c;
        for (int i = 0; i < c4288f.f16088c.size(); i++) {
            C4282a c4282a = c4288f.f16088c.get(i);
            List<AbstractC4291i> list = c4282a.f16049c;
            if ((!m12252L || c4282a.f16048b != 3) && !list.isEmpty()) {
                AbstractC4270f mo12048l = list.get(0).mo12048l();
                if (mo12048l == null || mo12048l.mo12024j(j, j2) == 0) {
                    return m19599c;
                }
                j3 = Math.max(j3, mo12048l.mo12033a(mo12048l.mo12031c(j, j2)) + m19599c);
            }
        }
        return j3;
    }

    /* renamed from: J */
    private static long m12254J(C4283b c4283b, long j) {
        AbstractC4270f mo12048l;
        int m12127e = c4283b.m12127e() - 1;
        C4288f m12128d = c4283b.m12128d(m12127e);
        long m19599c = C1856i0.m19599c(m12128d.f16087b);
        long m12125g = c4283b.m12125g(m12127e);
        long m19599c2 = C1856i0.m19599c(j);
        long m19599c3 = C1856i0.m19599c(c4283b.f16053a);
        long m19599c4 = C1856i0.m19599c(5000L);
        for (int i = 0; i < m12128d.f16088c.size(); i++) {
            List<AbstractC4291i> list = m12128d.f16088c.get(i).f16049c;
            if (!list.isEmpty() && (mo12048l = list.get(0).mo12048l()) != null) {
                long mo12030d = ((m19599c3 + m19599c) + mo12048l.mo12030d(m12125g, m19599c2)) - m19599c2;
                if (mo12030d < m19599c4 - 100000 || (mo12030d > m19599c4 && mo12030d < m19599c4 + 100000)) {
                    m19599c4 = mo12030d;
                }
            }
        }
        return C2759a.m16112a(m19599c4, 1000L, RoundingMode.CEILING);
    }

    /* renamed from: K */
    private long m12253K() {
        return Math.min((this.f15916M - 1) * IjkMediaCodecInfo.RANK_MAX, 5000);
    }

    /* renamed from: L */
    private static boolean m12252L(C4288f c4288f) {
        for (int i = 0; i < c4288f.f16088c.size(); i++) {
            int i2 = c4288f.f16088c.get(i).f16048b;
            if (i2 == 1 || i2 == 2) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: M */
    private static boolean m12251M(C4288f c4288f) {
        for (int i = 0; i < c4288f.f16088c.size(); i++) {
            AbstractC4270f mo12048l = c4288f.f16088c.get(i).f16049c.get(0).mo12048l();
            if (mo12048l == null || mo12048l.mo12027g()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O */
    public /* synthetic */ void m12248P() {
        m12237a0(false);
    }

    /* renamed from: Q */
    private void m12247Q() {
        C2453h0.m17532j(this.f15937y, new C4255a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Y */
    public void m12239Y(IOException iOException) {
        C2485u.m17300d("DashMediaSource", "Failed to resolve time offset.", iOException);
        m12237a0(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Z */
    public void m12238Z(long j) {
        this.f15915L = j;
        m12237a0(true);
    }

    /* renamed from: a0 */
    private void m12237a0(boolean z) {
        C4288f c4288f;
        long j;
        long j2;
        for (int i = 0; i < this.f15931s.size(); i++) {
            int keyAt = this.f15931s.keyAt(i);
            if (keyAt >= this.f15918O) {
                this.f15931s.valueAt(i).m12198L(this.f15911H, keyAt - this.f15918O);
            }
        }
        C4288f m12128d = this.f15911H.m12128d(0);
        int m12127e = this.f15911H.m12127e() - 1;
        C4288f m12128d2 = this.f15911H.m12128d(m12127e);
        long m12125g = this.f15911H.m12125g(m12127e);
        long m19599c = C1856i0.m19599c(C2476p0.m17409X(this.f15915L));
        long m12255I = m12255I(m12128d, this.f15911H.m12125g(0), m19599c);
        long m12256H = m12256H(m12128d2, m12125g, m19599c);
        boolean z2 = this.f15911H.f16056d && !m12251M(m12128d2);
        if (z2) {
            long j3 = this.f15911H.f16058f;
            if (j3 != -9223372036854775807L) {
                m12255I = Math.max(m12255I, m12256H - C1856i0.m19599c(j3));
            }
        }
        long j4 = m12256H - m12255I;
        C4283b c4283b = this.f15911H;
        if (c4283b.f16056d) {
            C2445f.m17559f(c4283b.f16053a != -9223372036854775807L);
            long m19599c2 = (m19599c - C1856i0.m19599c(this.f15911H.f16053a)) - m12255I;
            m12230h0(m19599c2, j4);
            long m19598d = this.f15911H.f16053a + C1856i0.m19598d(m12255I);
            long m19599c3 = m19599c2 - C1856i0.m19599c(this.f15908C.f7186b);
            long min = Math.min(5000000L, j4 / 2);
            j = m19598d;
            j2 = m19599c3 < min ? min : m19599c3;
            c4288f = m12128d;
        } else {
            c4288f = m12128d;
            j = -9223372036854775807L;
            j2 = 0;
        }
        long m19599c4 = m12255I - C1856i0.m19599c(c4288f.f16087b);
        C4283b c4283b2 = this.f15911H;
        m18386B(new C4256b(c4283b2.f16053a, j, this.f15915L, this.f15918O, m19599c4, j4, j2, c4283b2, this.f15919g, c4283b2.f16056d ? this.f15908C : null));
        if (!this.f15920h) {
            this.f15907B.removeCallbacks(this.f15933u);
            if (z2) {
                this.f15907B.postDelayed(this.f15933u, m12254J(this.f15911H, C2476p0.m17409X(this.f15915L)));
            }
            if (this.f15912I) {
                m12231g0();
            } else if (z) {
                C4283b c4283b3 = this.f15911H;
                if (!c4283b3.f16056d) {
                    return;
                }
                long j5 = c4283b3.f16057e;
                if (j5 == -9223372036854775807L) {
                    return;
                }
                if (j5 == 0) {
                    j5 = 5000;
                }
                m12233e0(Math.max(0L, (this.f15913J + j5) - SystemClock.elapsedRealtime()));
            }
        }
    }

    /* renamed from: b0 */
    private void m12236b0(C4304n c4304n) {
        C4529h0.AbstractC4530a<Long> c4258d;
        String str = c4304n.f16139a;
        if (C2476p0.m17401b(str, "urn:mpeg:dash:utc:direct:2014") || C2476p0.m17401b(str, "urn:mpeg:dash:utc:direct:2012")) {
            m12235c0(c4304n);
            return;
        }
        if (C2476p0.m17401b(str, "urn:mpeg:dash:utc:http-iso:2014") || C2476p0.m17401b(str, "urn:mpeg:dash:utc:http-iso:2012")) {
            c4258d = new C4258d();
        } else if (!C2476p0.m17401b(str, "urn:mpeg:dash:utc:http-xsdate:2014") && !C2476p0.m17401b(str, "urn:mpeg:dash:utc:http-xsdate:2012")) {
            if (C2476p0.m17401b(str, "urn:mpeg:dash:utc:ntp:2014") || C2476p0.m17401b(str, "urn:mpeg:dash:utc:ntp:2012")) {
                m12247Q();
                return;
            } else {
                m12239Y(new IOException("Unsupported UTC timing scheme"));
                return;
            }
        } else {
            c4258d = new C4262h(null);
        }
        m12234d0(c4304n, c4258d);
    }

    /* renamed from: c0 */
    private void m12235c0(C4304n c4304n) {
        try {
            m12238Z(C2476p0.m17448D0(c4304n.f16140b) - this.f15914K);
        } catch (C1852h1 e) {
            m12239Y(e);
        }
    }

    /* renamed from: d0 */
    private void m12234d0(C4304n c4304n, C4529h0.AbstractC4530a<Long> abstractC4530a) {
        m12232f0(new C4529h0(this.f15936x, Uri.parse(c4304n.f16140b), 5, abstractC4530a), new C4261g(this, null), 1);
    }

    /* renamed from: e0 */
    private void m12233e0(long j) {
        this.f15907B.postDelayed(this.f15932t, j);
    }

    /* renamed from: f0 */
    private <T> void m12232f0(C4529h0<T> c4529h0, C4512f0.AbstractC4514b<C4529h0<T>> abstractC4514b, int i) {
        this.f15927o.m18435z(new C2297w(c4529h0.f17389a, c4529h0.f17390b, this.f15937y.m11222n(c4529h0, abstractC4514b, i)), c4529h0.f17391c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g0 */
    public void m12231g0() {
        Uri uri;
        this.f15907B.removeCallbacks(this.f15932t);
        if (this.f15937y.m11227i()) {
            return;
        }
        if (this.f15937y.m11226j()) {
            this.f15912I = true;
            return;
        }
        synchronized (this.f15930r) {
            uri = this.f15909D;
        }
        this.f15912I = false;
        m12232f0(new C4529h0(this.f15936x, uri, 4, this.f15928p), this.f15929q, this.f15925m.mo10948d(4));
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
    private void m12230h0(long j, long j2) {
        float f;
        long j3 = this.f15919g.f7139c.f7188d;
        if (j3 == -9223372036854775807L) {
            C4301k c4301k = this.f15911H.f16062j;
            if (c4301k != null) {
                j3 = c4301k.f16131c;
            }
            j3 = C1856i0.m19598d(j);
        }
        long j4 = this.f15919g.f7139c.f7187c;
        if (j4 == -9223372036854775807L) {
            C4301k c4301k2 = this.f15911H.f16062j;
            if (c4301k2 != null) {
                j4 = c4301k2.f16130b;
            }
            j4 = C1856i0.m19598d(j - j2);
            if (j4 < 0 && j3 > 0) {
                j4 = 0;
            }
            long j5 = this.f15911H.f16055c;
            if (j5 != -9223372036854775807L) {
                j4 = Math.min(j4 + j5, j3);
            }
        }
        long j6 = j4;
        long j7 = this.f15908C.f7186b;
        if (j7 == -9223372036854775807L) {
            C4283b c4283b = this.f15911H;
            C4301k c4301k3 = c4283b.f16062j;
            if (c4301k3 != null) {
                long j8 = c4301k3.f16129a;
                if (j8 != -9223372036854775807L) {
                    j7 = j8;
                }
            }
            j7 = c4283b.f16059g;
            if (j7 == -9223372036854775807L) {
                j7 = this.f15926n;
            }
        }
        if (j7 < j6) {
            j7 = j6;
        }
        long m17369r = j7 > j3 ? C2476p0.m17369r(C1856i0.m19598d(j - Math.min(5000000L, j2 / 2)), j6, j3) : j7;
        C1603a1.C1609f c1609f = this.f15919g.f7139c;
        float f2 = c1609f.f7189e;
        if (f2 == -3.4028235E38f) {
            C4301k c4301k4 = this.f15911H.f16062j;
            f2 = c4301k4 != null ? c4301k4.f16132d : -3.4028235E38f;
        }
        float f3 = c1609f.f7190f;
        if (f3 == -3.4028235E38f) {
            C4301k c4301k5 = this.f15911H.f16062j;
            if (c4301k5 == null) {
                f = -3.4028235E38f;
                this.f15908C = new C1603a1.C1609f(m17369r, j6, j3, f2, f);
            }
            f3 = c4301k5.f16133e;
        }
        f = f3;
        this.f15908C = new C1603a1.C1609f(m17369r, j6, j3, f2, f);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2236k
    /* renamed from: A */
    protected void mo11751A(AbstractC4539l0 abstractC4539l0) {
        this.f15938z = abstractC4539l0;
        this.f15924l.mo19613e();
        if (this.f15920h) {
            m12237a0(false);
            return;
        }
        this.f15936x = this.f15921i.mo26626createDataSource();
        this.f15937y = new C4512f0("Loader:DashMediaSource");
        this.f15907B = C2476p0.m17359w();
        m12231g0();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2236k
    /* renamed from: C */
    protected void mo11750C() {
        this.f15912I = false;
        this.f15936x = null;
        C4512f0 c4512f0 = this.f15937y;
        if (c4512f0 != null) {
            c4512f0.m11224l();
            this.f15937y = null;
        }
        this.f15913J = 0L;
        this.f15914K = 0L;
        this.f15911H = this.f15920h ? this.f15911H : null;
        this.f15909D = this.f15910G;
        this.f15906A = null;
        Handler handler = this.f15907B;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f15907B = null;
        }
        this.f15915L = -9223372036854775807L;
        this.f15916M = 0;
        this.f15917N = -9223372036854775807L;
        this.f15918O = 0;
        this.f15931s.clear();
        this.f15924l.release();
    }

    /* renamed from: R */
    void m12246R(long j) {
        long j2 = this.f15917N;
        if (j2 == -9223372036854775807L || j2 < j) {
            this.f15917N = j;
        }
    }

    /* renamed from: S */
    void m12245S() {
        this.f15907B.removeCallbacks(this.f15933u);
        m12231g0();
    }

    /* renamed from: T */
    void m12244T(C4529h0<?> c4529h0, long j, long j2) {
        C2297w c2297w = new C2297w(c4529h0.f17389a, c4529h0.f17390b, c4529h0.m11194f(), c4529h0.m11196d(), j, j2, c4529h0.m11198b());
        this.f15925m.mo10950b(c4529h0.f17389a);
        this.f15927o.m18444q(c2297w, c4529h0.f17391c);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00c6  */
    /* renamed from: U */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void m12243U(C4529h0<C4283b> c4529h0, long j, long j2) {
        boolean z;
        String str;
        String sb;
        C2297w c2297w = new C2297w(c4529h0.f17389a, c4529h0.f17390b, c4529h0.m11194f(), c4529h0.m11196d(), j, j2, c4529h0.m11198b());
        this.f15925m.mo10950b(c4529h0.f17389a);
        this.f15927o.m18441t(c2297w, c4529h0.f17391c);
        C4283b m11195e = c4529h0.m11195e();
        C4283b c4283b = this.f15911H;
        boolean z2 = false;
        int m12127e = c4283b == null ? 0 : c4283b.m12127e();
        long j3 = m11195e.m12128d(0).f16087b;
        int i = 0;
        while (i < m12127e && this.f15911H.m12128d(i).f16087b < j3) {
            i++;
        }
        if (m11195e.f16056d) {
            if (m12127e - i > m11195e.m12127e()) {
                str = "DashMediaSource";
                sb = "Loaded out of sync manifest";
            } else {
                long j4 = this.f15917N;
                if (j4 != -9223372036854775807L) {
                    long j5 = m11195e.f16060h;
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
                    int i2 = this.f15916M;
                    this.f15916M = i2 + 1;
                    if (i2 < this.f15925m.mo10948d(c4529h0.f17391c)) {
                        m12233e0(m12253K());
                        return;
                    } else {
                        this.f15906A = new C4267d();
                        return;
                    }
                }
                this.f15916M = 0;
            }
            C2485u.m17296h(str, sb);
            z = true;
            if (!z) {
            }
        }
        this.f15911H = m11195e;
        this.f15912I = m11195e.f16056d & this.f15912I;
        this.f15913J = j - j2;
        this.f15914K = j;
        synchronized (this.f15930r) {
            if (c4529h0.f17390b.f17541a == this.f15909D) {
                z2 = true;
            }
            if (z2) {
                Uri uri = this.f15911H.f16063k;
                if (uri == null) {
                    uri = c4529h0.m11194f();
                }
                this.f15909D = uri;
            }
        }
        if (m12127e == 0) {
            C4283b c4283b2 = this.f15911H;
            if (c4283b2.f16056d) {
                C4304n c4304n = c4283b2.f16061i;
                if (c4304n != null) {
                    m12236b0(c4304n);
                    return;
                } else {
                    m12247Q();
                    return;
                }
            }
        } else {
            this.f15918O += i;
        }
        m12237a0(true);
    }

    /* renamed from: V */
    C4512f0.C4515c m12242V(C4529h0<C4283b> c4529h0, long j, long j2, IOException iOException, int i) {
        C2297w c2297w = new C2297w(c4529h0.f17389a, c4529h0.f17390b, c4529h0.m11194f(), c4529h0.m11196d(), j, j2, c4529h0.m11198b());
        long mo10951a = this.f15925m.mo10951a(new AbstractC4509e0.C4510a(c2297w, new C2207a0(c4529h0.f17391c), iOException, i));
        C4512f0.C4515c m11228h = mo10951a == -9223372036854775807L ? C4512f0.f17363d : C4512f0.m11228h(false, mo10951a);
        boolean z = !m11228h.m11216c();
        this.f15927o.m18437x(c2297w, c4529h0.f17391c, iOException, z);
        if (z) {
            this.f15925m.mo10950b(c4529h0.f17389a);
        }
        return m11228h;
    }

    /* renamed from: W */
    void m12241W(C4529h0<Long> c4529h0, long j, long j2) {
        C2297w c2297w = new C2297w(c4529h0.f17389a, c4529h0.f17390b, c4529h0.m11194f(), c4529h0.m11196d(), j, j2, c4529h0.m11198b());
        this.f15925m.mo10950b(c4529h0.f17389a);
        this.f15927o.m18441t(c2297w, c4529h0.f17391c);
        m12238Z(c4529h0.m11195e().longValue() - j);
    }

    /* renamed from: X */
    C4512f0.C4515c m12240X(C4529h0<Long> c4529h0, long j, long j2, IOException iOException) {
        this.f15927o.m18437x(new C2297w(c4529h0.f17389a, c4529h0.f17390b, c4529h0.m11194f(), c4529h0.m11196d(), j, j2, c4529h0.m11198b()), c4529h0.f17391c, iOException, true);
        this.f15925m.mo10950b(c4529h0.f17389a);
        m12239Y(iOException);
        return C4512f0.f17362c;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2216e0
    /* renamed from: a */
    public AbstractC2209b0 mo11742a(AbstractC2216e0.C2217a c2217a, AbstractC4511f abstractC4511f, long j) {
        int intValue = ((Integer) c2217a.f9419a).intValue() - this.f15918O;
        AbstractC2222g0.C2223a m18374w = m18374w(c2217a, this.f15911H.m12128d(intValue).f16087b);
        C4268e c4268e = new C4268e(this.f15918O + intValue, this.f15911H, intValue, this.f15922j, this.f15938z, this.f15924l, m18377s(c2217a), this.f15925m, m18374w, this.f15915L, this.f15935w, abstractC4511f, this.f15923k, this.f15934v);
        this.f15931s.put(c4268e.f15969c, c4268e);
        return c4268e;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2216e0
    /* renamed from: h */
    public C1603a1 mo11741h() {
        return this.f15919g;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2216e0
    /* renamed from: j */
    public void mo11740j() {
        this.f15935w.mo11208a();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2216e0
    /* renamed from: n */
    public void mo11739n(AbstractC2209b0 abstractC2209b0) {
        C4268e c4268e = (C4268e) abstractC2209b0;
        c4268e.m12202H();
        this.f15931s.remove(c4268e.f15969c);
    }
}

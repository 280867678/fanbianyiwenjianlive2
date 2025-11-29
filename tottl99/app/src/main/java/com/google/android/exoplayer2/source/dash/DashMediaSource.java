package com.google.android.exoplayer2.source.dash;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import com.google.android.exoplayer2.source.dash.AbstractC4243c;
import com.google.android.exoplayer2.source.dash.C4251i;
import com.google.android.exoplayer2.source.dash.C4256k;
import com.google.android.exoplayer2.source.dash.p320l.AbstractC4269i;
import com.google.android.exoplayer2.source.dash.p320l.C4260a;
import com.google.android.exoplayer2.source.dash.p320l.C4261b;
import com.google.android.exoplayer2.source.dash.p320l.C4262c;
import com.google.android.exoplayer2.source.dash.p320l.C4266f;
import com.google.android.exoplayer2.source.dash.p320l.C4279k;
import com.google.android.exoplayer2.source.dash.p320l.C4282n;
import com.google.android.exoplayer2.upstream.AbstractC4487e0;
import com.google.android.exoplayer2.upstream.AbstractC4489f;
import com.google.android.exoplayer2.upstream.AbstractC4501g0;
import com.google.android.exoplayer2.upstream.AbstractC4517l0;
import com.google.android.exoplayer2.upstream.AbstractC4554o;
import com.google.android.exoplayer2.upstream.C4490f0;
import com.google.android.exoplayer2.upstream.C4507h0;
import com.google.android.exoplayer2.upstream.C4572y;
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
import p063c.p118i.p119a.p120a.AbstractC2521y1;
import p063c.p118i.p119a.p120a.C1585a1;
import p063c.p118i.p119a.p120a.C1834h1;
import p063c.p118i.p119a.p120a.C1838i0;
import p063c.p118i.p119a.p120a.C2497t0;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1829y;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1831z;
import p063c.p118i.p119a.p120a.p126g2.C1817s;
import p063c.p118i.p119a.p120a.p150l2.C2178b;
import p063c.p118i.p119a.p120a.p150l2.C2179c;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2198e0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2204g0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2208h0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2218k;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2241q;
import p063c.p118i.p119a.p120a.p151m2.C2189a0;
import p063c.p118i.p119a.p120a.p151m2.C2243r;
import p063c.p118i.p119a.p120a.p151m2.C2279w;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2435h0;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p119a.p120a.p165p2.C2467u;
import p063c.p118i.p182b.p183a.C2623c;
import p063c.p118i.p182b.p185c.C2741a;
import p485tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* loaded from: classes.dex */
public final class DashMediaSource extends AbstractC2218k {

    /* renamed from: A */
    private IOException f15893A;

    /* renamed from: B */
    private Handler f15894B;

    /* renamed from: C */
    private C1585a1.C1591f f15895C;

    /* renamed from: D */
    private Uri f15896D;

    /* renamed from: G */
    private Uri f15897G;

    /* renamed from: H */
    private C4261b f15898H;

    /* renamed from: I */
    private boolean f15899I;

    /* renamed from: J */
    private long f15900J;

    /* renamed from: K */
    private long f15901K;

    /* renamed from: L */
    private long f15902L;

    /* renamed from: M */
    private int f15903M;

    /* renamed from: N */
    private long f15904N;

    /* renamed from: O */
    private int f15905O;

    /* renamed from: g */
    private final C1585a1 f15906g;

    /* renamed from: h */
    private final boolean f15907h;

    /* renamed from: i */
    private final AbstractC4554o.AbstractC4555a f15908i;

    /* renamed from: j */
    private final AbstractC4243c.AbstractC4244a f15909j;

    /* renamed from: k */
    private final AbstractC2241q f15910k;

    /* renamed from: l */
    private final AbstractC1829y f15911l;

    /* renamed from: m */
    private final AbstractC4487e0 f15912m;

    /* renamed from: n */
    private final long f15913n;

    /* renamed from: o */
    private final AbstractC2204g0.C2205a f15914o;

    /* renamed from: p */
    private final C4507h0.AbstractC4508a<? extends C4261b> f15915p;

    /* renamed from: q */
    private final C4237e f15916q;

    /* renamed from: r */
    private final Object f15917r;

    /* renamed from: s */
    private final SparseArray<C4246e> f15918s;

    /* renamed from: t */
    private final Runnable f15919t;

    /* renamed from: u */
    private final Runnable f15920u;

    /* renamed from: v */
    private final C4256k.AbstractC4258b f15921v;

    /* renamed from: w */
    private final AbstractC4501g0 f15922w;

    /* renamed from: x */
    private AbstractC4554o f15923x;

    /* renamed from: y */
    private C4490f0 f15924y;

    /* renamed from: z */
    private AbstractC4517l0 f15925z;

    /* loaded from: classes.dex */
    public static final class Factory implements AbstractC2208h0 {

        /* renamed from: a */
        private final AbstractC4243c.AbstractC4244a f15926a;

        /* renamed from: b */
        private final AbstractC4554o.AbstractC4555a f15927b;

        /* renamed from: c */
        private AbstractC1831z f15928c;

        /* renamed from: d */
        private AbstractC2241q f15929d;

        /* renamed from: e */
        private AbstractC4487e0 f15930e;

        /* renamed from: f */
        private long f15931f;

        /* renamed from: g */
        private long f15932g;

        /* renamed from: h */
        private C4507h0.AbstractC4508a<? extends C4261b> f15933h;

        /* renamed from: i */
        private List<C2179c> f15934i;

        /* renamed from: j */
        private Object f15935j;

        public Factory(AbstractC4243c.AbstractC4244a abstractC4244a, AbstractC4554o.AbstractC4555a abstractC4555a) {
            this.f15926a = (AbstractC4243c.AbstractC4244a) C2427f.m11766e(abstractC4244a);
            this.f15927b = abstractC4555a;
            this.f15928c = new C1817s();
            this.f15930e = new C4572y();
            this.f15931f = -9223372036854775807L;
            this.f15932g = 30000L;
            this.f15929d = new C2243r();
            this.f15934i = Collections.emptyList();
        }

        public Factory(AbstractC4554o.AbstractC4555a abstractC4555a) {
            this(new C4251i.C4252a(abstractC4555a), abstractC4555a);
        }

        /* renamed from: a */
        public DashMediaSource mo15035a(C1585a1 c1585a1) {
            C1585a1 c1585a12 = c1585a1;
            C2427f.m11766e(c1585a12.f7132b);
            C4507h0.AbstractC4508a abstractC4508a = this.f15933h;
            if (abstractC4508a == null) {
                abstractC4508a = new C4262c();
            }
            List<C2179c> list = c1585a12.f7132b.f7189e.isEmpty() ? this.f15934i : c1585a12.f7132b.f7189e;
            C2178b c2178b = !list.isEmpty() ? new C2178b(abstractC4508a, list) : abstractC4508a;
            C1585a1.C1592g c1592g = c1585a12.f7132b;
            boolean z = true;
            boolean z2 = c1592g.f7192h == null && this.f15935j != null;
            boolean z3 = c1592g.f7189e.isEmpty() && !list.isEmpty();
            if (c1585a12.f7133c.f7180b != -9223372036854775807L || this.f15931f == -9223372036854775807L) {
                z = false;
            }
            if (z2 || z3 || z) {
                C1585a1.C1588c mo6962a = c1585a1.mo6962a();
                if (z2) {
                    mo6962a.mo6972f(this.f15935j);
                }
                if (z3) {
                    mo6962a.mo6971e(list);
                }
                if (z) {
                    mo6962a.mo6969c(this.f15931f);
                }
                c1585a12 = mo6962a.mo6967a();
            }
            C1585a1 c1585a13 = c1585a12;
            return new DashMediaSource(c1585a13, null, this.f15927b, c2178b, this.f15926a, this.f15929d, this.f15928c.mo7519a(c1585a13), this.f15930e, this.f15932g, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.exoplayer2.source.dash.DashMediaSource$a */
    /* loaded from: classes.dex */
    public class C4233a implements C2435h0.AbstractC2437b {
        C4233a() {
        }

        @Override // p063c.p118i.p119a.p120a.p165p2.C2435h0.AbstractC2437b
        /* renamed from: a */
        public void mo8926a(IOException iOException) {
            DashMediaSource.this.m18215Y(iOException);
        }

        @Override // p063c.p118i.p119a.p120a.p165p2.C2435h0.AbstractC2437b
        /* renamed from: b */
        public void mo8927b() {
            DashMediaSource.this.m18216Z(C2435h0.m11795h());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.source.dash.DashMediaSource$b */
    /* loaded from: classes.dex */
    public static final class C4234b extends AbstractC2521y1 {

        /* renamed from: b */
        private final long f15937b;

        /* renamed from: c */
        private final long f15938c;

        /* renamed from: d */
        private final long f15939d;

        /* renamed from: e */
        private final int f15940e;

        /* renamed from: f */
        private final long f15941f;

        /* renamed from: g */
        private final long f15942g;

        /* renamed from: h */
        private final long f15943h;

        /* renamed from: i */
        private final C4261b f15944i;

        /* renamed from: j */
        private final C1585a1 f15945j;

        /* renamed from: k */
        private final C1585a1.C1591f f15946k;

        public C4234b(long j, long j2, long j3, int i, long j4, long j5, long j6, C4261b c4261b, C1585a1 c1585a1, C1585a1.C1591f c1591f) {
            C2427f.m11767f(c4261b.f16043d != (c1591f != null) ? false : true);
            this.f15937b = j;
            this.f15938c = j2;
            this.f15939d = j3;
            this.f15940e = i;
            this.f15941f = j4;
            this.f15942g = j5;
            this.f15943h = j6;
            this.f15944i = c4261b;
            this.f15945j = c1585a1;
            this.f15946k = c1591f;
        }

        /* renamed from: s */
        private long m18242s(long j) {
            AbstractC4248f mo15155l;
            long j2 = this.f15943h;
            if (!m18243t(this.f15944i)) {
                return j2;
            }
            if (j > 0) {
                j2 += j;
                if (j2 > this.f15942g) {
                    return -9223372036854775807L;
                }
            }
            long j3 = this.f15941f + j2;
            long mo15096g = this.f15944i.mo15096g(0);
            int i = 0;
            while (i < this.f15944i.mo15094e() - 1 && j3 >= mo15096g) {
                j3 -= mo15096g;
                i++;
                mo15096g = this.f15944i.mo15096g(i);
            }
            C4266f mo15093d = this.f15944i.mo15093d(i);
            int mo15145a = mo15093d.mo15145a(2);
            return (mo15145a == -1 || (mo15155l = mo15093d.f16075c.get(mo15145a).f16036c.get(0).mo15155l()) == null || mo15155l.mo15063i(mo15096g) == 0) ? j2 : (j2 + mo15155l.mo15055a(mo15155l.mo15060f(j3, mo15096g))) - j3;
        }

        /* renamed from: t */
        private static boolean m18243t(C4261b c4261b) {
            return c4261b.f16043d && c4261b.f16044e != -9223372036854775807L && c4261b.f16041b == -9223372036854775807L;
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2521y1
        /* renamed from: b */
        public int mo7335b(Object obj) {
            int intValue;
            if ((obj instanceof Integer) && (intValue = ((Integer) obj).intValue() - this.f15940e) >= 0 && intValue < mo8451i()) {
                return intValue;
            }
            return -1;
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2521y1
        /* renamed from: g */
        public AbstractC2521y1.C2523b mo7338g(int i, AbstractC2521y1.C2523b c2523b, boolean z) {
            C2427f.m11764c(i, 0, mo8451i());
            Integer num = null;
            String str = z ? this.f15944i.mo15093d(i).f16073a : null;
            if (z) {
                num = Integer.valueOf(this.f15940e + i);
            }
            return c2523b.mo9140o(str, num, 0, this.f15944i.mo15096g(i), C1838i0.m8817c(this.f15944i.mo15093d(i).f16074b - this.f15944i.mo15093d(0).f16074b) - this.f15941f);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2521y1
        /* renamed from: i */
        public int mo8451i() {
            return this.f15944i.mo15094e();
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2521y1
        /* renamed from: m */
        public Object mo7341m(int i) {
            C2427f.m11764c(i, 0, mo8451i());
            return Integer.valueOf(this.f15940e + i);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2521y1
        /* renamed from: o */
        public AbstractC2521y1.C2524c mo7342o(int i, AbstractC2521y1.C2524c c2524c, long j) {
            C2427f.m11764c(i, 0, 1);
            long m18242s = m18242s(j);
            Object obj = AbstractC2521y1.C2524c.f10804a;
            C1585a1 c1585a1 = this.f15945j;
            C4261b c4261b = this.f15944i;
            return c2524c.mo9149g(obj, c1585a1, c4261b, this.f15937b, this.f15938c, this.f15939d, true, m18243t(c4261b), this.f15946k, m18242s, this.f15942g, 0, mo8451i() - 1, this.f15941f);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2521y1
        /* renamed from: p */
        public int mo8452p() {
            return 1;
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.dash.DashMediaSource$c */
    /* loaded from: classes.dex */
    private final class C4235c implements C4256k.AbstractC4258b {
        private C4235c() {
        }

        /* synthetic */ C4235c(DashMediaSource dashMediaSource, C4233a c4233a) {
            this();
        }

        @Override // com.google.android.exoplayer2.source.dash.C4256k.AbstractC4258b
        /* renamed from: a */
        public void mo15036a() {
            DashMediaSource.this.mo15029S();
        }

        @Override // com.google.android.exoplayer2.source.dash.C4256k.AbstractC4258b
        /* renamed from: b */
        public void mo15037b(long j) {
            DashMediaSource.this.mo15028R(j);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.exoplayer2.source.dash.DashMediaSource$d */
    /* loaded from: classes.dex */
    public static final class C4236d implements C4507h0.AbstractC4508a<Long> {

        /* renamed from: a */
        private static final Pattern f15948a = Pattern.compile("(.+?)(Z|((\\+|-|−)(\\d\\d)(:?(\\d\\d))?))");

        C4236d() {
        }

        @Override // com.google.android.exoplayer2.upstream.C4507h0.AbstractC4508a
        /* renamed from: b */
        public Long mo8204a(Uri uri, InputStream inputStream) {
            String readLine = new BufferedReader(new InputStreamReader(inputStream, C2623c.f11982c)).readLine();
            try {
                Matcher matcher = f15948a.matcher(readLine);
                if (!matcher.matches()) {
                    String valueOf = String.valueOf(readLine);
                    throw new C1834h1(valueOf.length() != 0 ? "Couldn't parse timestamp: ".concat(valueOf) : new String("Couldn't parse timestamp: "));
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
                throw new C1834h1(e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.source.dash.DashMediaSource$e */
    /* loaded from: classes.dex */
    public final class C4237e implements C4490f0.AbstractC4492b<C4507h0<C4261b>> {
        private C4237e() {
        }

        /* synthetic */ C4237e(DashMediaSource dashMediaSource, C4233a c4233a) {
            this();
        }

        @Override // com.google.android.exoplayer2.upstream.C4490f0.AbstractC4492b
        /* renamed from: a */
        public void mo8364k(C4507h0<C4261b> c4507h0, long j, long j2, boolean z) {
            DashMediaSource.this.mo15030T(c4507h0, j, j2);
        }

        @Override // com.google.android.exoplayer2.upstream.C4490f0.AbstractC4492b
        /* renamed from: b */
        public void mo8365l(C4507h0<C4261b> c4507h0, long j, long j2) {
            DashMediaSource.this.mo15031U(c4507h0, j, j2);
        }

        @Override // com.google.android.exoplayer2.upstream.C4490f0.AbstractC4492b
        /* renamed from: c */
        public C4490f0.C4493c mo8366t(C4507h0<C4261b> c4507h0, long j, long j2, IOException iOException, int i) {
            return DashMediaSource.this.mo15032V(c4507h0, j, j2, iOException, i);
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.dash.DashMediaSource$f */
    /* loaded from: classes.dex */
    final class C4238f implements AbstractC4501g0 {
        C4238f() {
        }

        /* renamed from: b */
        private void m18260b() {
            if (DashMediaSource.this.f15893A == null) {
                return;
            }
            throw DashMediaSource.this.f15893A;
        }

        @Override // com.google.android.exoplayer2.upstream.AbstractC4501g0
        /* renamed from: a */
        public void mo15042a() {
            DashMediaSource.this.f15924y.mo15042a();
            m18260b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.source.dash.DashMediaSource$g */
    /* loaded from: classes.dex */
    public final class C4239g implements C4490f0.AbstractC4492b<C4507h0<Long>> {
        private C4239g() {
        }

        /* synthetic */ C4239g(DashMediaSource dashMediaSource, C4233a c4233a) {
            this();
        }

        @Override // com.google.android.exoplayer2.upstream.C4490f0.AbstractC4492b
        /* renamed from: a */
        public void mo8364k(C4507h0<Long> c4507h0, long j, long j2, boolean z) {
            DashMediaSource.this.mo15030T(c4507h0, j, j2);
        }

        @Override // com.google.android.exoplayer2.upstream.C4490f0.AbstractC4492b
        /* renamed from: b */
        public void mo8365l(C4507h0<Long> c4507h0, long j, long j2) {
            DashMediaSource.this.mo15033W(c4507h0, j, j2);
        }

        @Override // com.google.android.exoplayer2.upstream.C4490f0.AbstractC4492b
        /* renamed from: c */
        public C4490f0.C4493c mo8366t(C4507h0<Long> c4507h0, long j, long j2, IOException iOException, int i) {
            return DashMediaSource.this.mo15034X(c4507h0, j, j2, iOException);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.source.dash.DashMediaSource$h */
    /* loaded from: classes.dex */
    public static final class C4240h implements C4507h0.AbstractC4508a<Long> {
        private C4240h() {
        }

        /* synthetic */ C4240h(C4233a c4233a) {
            this();
        }

        @Override // com.google.android.exoplayer2.upstream.C4507h0.AbstractC4508a
        /* renamed from: b */
        public Long mo8204a(Uri uri, InputStream inputStream) {
            return Long.valueOf(C2458p0.m11901D0(new BufferedReader(new InputStreamReader(inputStream)).readLine()));
        }
    }

    static {
        C2497t0.m12341a("goog.exo.dash");
    }

    private DashMediaSource(C1585a1 c1585a1, C4261b c4261b, AbstractC4554o.AbstractC4555a abstractC4555a, C4507h0.AbstractC4508a<? extends C4261b> abstractC4508a, AbstractC4243c.AbstractC4244a abstractC4244a, AbstractC2241q abstractC2241q, AbstractC1829y abstractC1829y, AbstractC4487e0 abstractC4487e0, long j) {
        this.f15906g = c1585a1;
        this.f15895C = c1585a1.f7133c;
        this.f15896D = ((C1585a1.C1592g) C2427f.m11766e(c1585a1.f7132b)).f7185a;
        this.f15897G = c1585a1.f7132b.f7185a;
        this.f15898H = c4261b;
        this.f15908i = abstractC4555a;
        this.f15915p = abstractC4508a;
        this.f15909j = abstractC4244a;
        this.f15911l = abstractC1829y;
        this.f15912m = abstractC4487e0;
        this.f15913n = j;
        this.f15910k = abstractC2241q;
        boolean z = c4261b != null;
        this.f15907h = z;
        this.f15914o = mo8383v(null);
        this.f15917r = new Object();
        this.f15918s = new SparseArray<>();
        this.f15921v = new C4235c(this, null);
        this.f15904N = -9223372036854775807L;
        this.f15902L = -9223372036854775807L;
        if (!z) {
            this.f15916q = new C4237e(this, null);
            this.f15922w = new C4238f();
            this.f15919t = new Runnable() { // from class: com.google.android.exoplayer2.source.dash.a
                @Override // java.lang.Runnable
                public final void run() {
                    DashMediaSource.this.m18223g0();
                }
            };
            this.f15920u = new Runnable() { // from class: com.google.android.exoplayer2.source.dash.b
                @Override // java.lang.Runnable
                public final void run() {
                    DashMediaSource.this.mo15027P();
                }
            };
            return;
        }
        C2427f.m11767f(true ^ c4261b.f16043d);
        this.f15916q = null;
        this.f15919t = null;
        this.f15920u = null;
        this.f15922w = new AbstractC4501g0.C4502a();
    }

    /* synthetic */ DashMediaSource(C1585a1 c1585a1, C4261b c4261b, AbstractC4554o.AbstractC4555a abstractC4555a, C4507h0.AbstractC4508a abstractC4508a, AbstractC4243c.AbstractC4244a abstractC4244a, AbstractC2241q abstractC2241q, AbstractC1829y abstractC1829y, AbstractC4487e0 abstractC4487e0, long j, C4233a c4233a) {
        this(c1585a1, c4261b, abstractC4555a, abstractC4508a, abstractC4244a, abstractC2241q, abstractC1829y, abstractC4487e0, j);
    }

    /* renamed from: H */
    private static long m18206H(C4266f c4266f, long j, long j2) {
        long m8817c = C1838i0.m8817c(c4266f.f16074b);
        boolean m18210L = m18210L(c4266f);
        int i = 0;
        long j3 = Long.MAX_VALUE;
        int i2 = 0;
        while (i2 < c4266f.f16075c.size()) {
            C4260a c4260a = c4266f.f16075c.get(i2);
            List<AbstractC4269i> list = c4260a.f16036c;
            if ((!m18210L || c4260a.f16035b != 3) && !list.isEmpty()) {
                AbstractC4248f mo15155l = list.get(i).mo15155l();
                if (mo15155l == null) {
                    return m8817c + j;
                }
                int mo15064j = mo15155l.mo15064j(j, j2);
                if (mo15064j == 0) {
                    return m8817c;
                }
                long mo15057c = (mo15155l.mo15057c(j, j2) + mo15064j) - 1;
                j3 = Math.min(j3, mo15155l.mo15055a(mo15057c) + m8817c + mo15155l.mo15056b(mo15057c, j));
            }
            i2++;
            i = 0;
        }
        return j3;
    }

    /* renamed from: I */
    private static long m18207I(C4266f c4266f, long j, long j2) {
        long m8817c = C1838i0.m8817c(c4266f.f16074b);
        boolean m18210L = m18210L(c4266f);
        long j3 = m8817c;
        for (int i = 0; i < c4266f.f16075c.size(); i++) {
            C4260a c4260a = c4266f.f16075c.get(i);
            List<AbstractC4269i> list = c4260a.f16036c;
            if ((!m18210L || c4260a.f16035b != 3) && !list.isEmpty()) {
                AbstractC4248f mo15155l = list.get(0).mo15155l();
                if (mo15155l == null || mo15155l.mo15064j(j, j2) == 0) {
                    return m8817c;
                }
                j3 = Math.max(j3, mo15155l.mo15055a(mo15155l.mo15057c(j, j2)) + m8817c);
            }
        }
        return j3;
    }

    /* renamed from: J */
    private static long m18208J(C4261b c4261b, long j) {
        AbstractC4248f mo15155l;
        int mo15094e = c4261b.mo15094e() - 1;
        C4266f mo15093d = c4261b.mo15093d(mo15094e);
        long m8817c = C1838i0.m8817c(mo15093d.f16074b);
        long mo15096g = c4261b.mo15096g(mo15094e);
        long m8817c2 = C1838i0.m8817c(j);
        long m8817c3 = C1838i0.m8817c(c4261b.f16040a);
        long m8817c4 = C1838i0.m8817c(5000L);
        for (int i = 0; i < mo15093d.f16075c.size(); i++) {
            List<AbstractC4269i> list = mo15093d.f16075c.get(i).f16036c;
            if (!list.isEmpty() && (mo15155l = list.get(0).mo15155l()) != null) {
                long mo15058d = ((m8817c3 + m8817c) + mo15155l.mo15058d(mo15096g, m8817c2)) - m8817c2;
                if (mo15058d < m8817c4 - 100000 || (mo15058d > m8817c4 && mo15058d < m8817c4 + 100000)) {
                    m8817c4 = mo15058d;
                }
            }
        }
        return C2741a.m13428a(m8817c4, 1000L, RoundingMode.CEILING);
    }

    /* renamed from: K */
    private long m18209K() {
        return Math.min((this.f15903M - 1) * IjkMediaCodecInfo.RANK_MAX, 5000);
    }

    /* renamed from: L */
    private static boolean m18210L(C4266f c4266f) {
        for (int i = 0; i < c4266f.f16075c.size(); i++) {
            int i2 = c4266f.f16075c.get(i).f16035b;
            if (i2 == 1 || i2 == 2) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: M */
    private static boolean m18211M(C4266f c4266f) {
        for (int i = 0; i < c4266f.f16075c.size(); i++) {
            AbstractC4248f mo15155l = c4266f.f16075c.get(i).f16036c.get(0).mo15155l();
            if (mo15155l == null || mo15155l.mo15061g()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O */
    public /* synthetic */ void mo15027P() {
        m18217a0(false);
    }

    /* renamed from: Q */
    private void m18214Q() {
        C2435h0.m11797j(this.f15924y, new C4233a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Y */
    public void m18215Y(IOException iOException) {
        C2467u.m12050d("DashMediaSource", "Failed to resolve time offset.", iOException);
        m18217a0(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Z */
    public void m18216Z(long j) {
        this.f15902L = j;
        m18217a0(true);
    }

    /* renamed from: a0 */
    private void m18217a0(boolean z) {
        C4266f c4266f;
        long j;
        long j2;
        for (int i = 0; i < this.f15918s.size(); i++) {
            int keyAt = this.f15918s.keyAt(i);
            if (keyAt >= this.f15905O) {
                this.f15918s.valueAt(i).mo15054L(this.f15898H, keyAt - this.f15905O);
            }
        }
        C4266f mo15093d = this.f15898H.mo15093d(0);
        int mo15094e = this.f15898H.mo15094e() - 1;
        C4266f mo15093d2 = this.f15898H.mo15093d(mo15094e);
        long mo15096g = this.f15898H.mo15096g(mo15094e);
        long m8817c = C1838i0.m8817c(C2458p0.m11940X(this.f15902L));
        long m18207I = m18207I(mo15093d, this.f15898H.mo15096g(0), m8817c);
        long m18206H = m18206H(mo15093d2, mo15096g, m8817c);
        boolean z2 = this.f15898H.f16043d && !m18211M(mo15093d2);
        if (z2) {
            long j3 = this.f15898H.f16045f;
            if (j3 != -9223372036854775807L) {
                m18207I = Math.max(m18207I, m18206H - C1838i0.m8817c(j3));
            }
        }
        long j4 = m18206H - m18207I;
        C4261b c4261b = this.f15898H;
        if (c4261b.f16043d) {
            C2427f.m11767f(c4261b.f16040a != -9223372036854775807L);
            long m8817c2 = (m8817c - C1838i0.m8817c(this.f15898H.f16040a)) - m18207I;
            m18224h0(m8817c2, j4);
            long m8818d = this.f15898H.f16040a + C1838i0.m8818d(m18207I);
            long m8817c3 = m8817c2 - C1838i0.m8817c(this.f15895C.f7180b);
            long min = Math.min(5000000L, j4 / 2);
            j = m8818d;
            j2 = m8817c3 < min ? min : m8817c3;
            c4266f = mo15093d;
        } else {
            c4266f = mo15093d;
            j = -9223372036854775807L;
            j2 = 0;
        }
        long m8817c4 = m18207I - C1838i0.m8817c(c4266f.f16074b);
        C4261b c4261b2 = this.f15898H;
        mo8378B(new C4234b(c4261b2.f16040a, j, this.f15902L, this.f15905O, m8817c4, j4, j2, c4261b2, this.f15906g, c4261b2.f16043d ? this.f15895C : null));
        if (!this.f15907h) {
            this.f15894B.removeCallbacks(this.f15920u);
            if (z2) {
                this.f15894B.postDelayed(this.f15920u, m18208J(this.f15898H, C2458p0.m11940X(this.f15902L)));
            }
            if (this.f15899I) {
                m18223g0();
            } else if (z) {
                C4261b c4261b3 = this.f15898H;
                if (!c4261b3.f16043d) {
                    return;
                }
                long j5 = c4261b3.f16044e;
                if (j5 == -9223372036854775807L) {
                    return;
                }
                if (j5 == 0) {
                    j5 = 5000;
                }
                m18221e0(Math.max(0L, (this.f15900J + j5) - SystemClock.elapsedRealtime()));
            }
        }
    }

    /* renamed from: b0 */
    private void m18218b0(C4282n c4282n) {
        C4507h0.AbstractC4508a<Long> c4236d;
        String str = c4282n.f16126a;
        if (C2458p0.m11948b(str, "urn:mpeg:dash:utc:direct:2014") || C2458p0.m11948b(str, "urn:mpeg:dash:utc:direct:2012")) {
            m18219c0(c4282n);
            return;
        }
        if (C2458p0.m11948b(str, "urn:mpeg:dash:utc:http-iso:2014") || C2458p0.m11948b(str, "urn:mpeg:dash:utc:http-iso:2012")) {
            c4236d = new C4236d();
        } else if (!C2458p0.m11948b(str, "urn:mpeg:dash:utc:http-xsdate:2014") && !C2458p0.m11948b(str, "urn:mpeg:dash:utc:http-xsdate:2012")) {
            if (C2458p0.m11948b(str, "urn:mpeg:dash:utc:ntp:2014") || C2458p0.m11948b(str, "urn:mpeg:dash:utc:ntp:2012")) {
                m18214Q();
                return;
            } else {
                m18215Y(new IOException("Unsupported UTC timing scheme"));
                return;
            }
        } else {
            c4236d = new C4240h(null);
        }
        m18220d0(c4282n, c4236d);
    }

    /* renamed from: c0 */
    private void m18219c0(C4282n c4282n) {
        try {
            m18216Z(C2458p0.m11901D0(c4282n.f16127b) - this.f15901K);
        } catch (C1834h1 e) {
            m18215Y(e);
        }
    }

    /* renamed from: d0 */
    private void m18220d0(C4282n c4282n, C4507h0.AbstractC4508a<Long> abstractC4508a) {
        m18222f0(new C4507h0(this.f15923x, Uri.parse(c4282n.f16127b), 5, abstractC4508a), new C4239g(this, null), 1);
    }

    /* renamed from: e0 */
    private void m18221e0(long j) {
        this.f15894B.postDelayed(this.f15919t, j);
    }

    /* renamed from: f0 */
    private <T> void m18222f0(C4507h0<T> c4507h0, C4490f0.AbstractC4492b<C4507h0<T>> abstractC4492b, int i) {
        this.f15914o.mo8340z(new C2279w(c4507h0.f17376a, c4507h0.f17377b, this.f15924y.mo15733n(c4507h0, abstractC4492b, i)), c4507h0.f17378c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g0 */
    public void m18223g0() {
        Uri uri;
        this.f15894B.removeCallbacks(this.f15919t);
        if (this.f15924y.mo15728i()) {
            return;
        }
        if (this.f15924y.mo15729j()) {
            this.f15899I = true;
            return;
        }
        synchronized (this.f15917r) {
            uri = this.f15896D;
        }
        this.f15899I = false;
        m18222f0(new C4507h0(this.f15923x, uri, 4, this.f15915p), this.f15916q, this.f15912m.mo15720d(4));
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
    private void m18224h0(long j, long j2) {
        float f;
        long j3 = this.f15906g.f7133c.f7182d;
        if (j3 == -9223372036854775807L) {
            C4279k c4279k = this.f15898H.f16049j;
            if (c4279k != null) {
                j3 = c4279k.f16118c;
            }
            j3 = C1838i0.m8818d(j);
        }
        long j4 = this.f15906g.f7133c.f7181c;
        if (j4 == -9223372036854775807L) {
            C4279k c4279k2 = this.f15898H.f16049j;
            if (c4279k2 != null) {
                j4 = c4279k2.f16117b;
            }
            j4 = C1838i0.m8818d(j - j2);
            if (j4 < 0 && j3 > 0) {
                j4 = 0;
            }
            long j5 = this.f15898H.f16042c;
            if (j5 != -9223372036854775807L) {
                j4 = Math.min(j4 + j5, j3);
            }
        }
        long j6 = j4;
        long j7 = this.f15895C.f7180b;
        if (j7 == -9223372036854775807L) {
            C4261b c4261b = this.f15898H;
            C4279k c4279k3 = c4261b.f16049j;
            if (c4279k3 != null) {
                long j8 = c4279k3.f16116a;
                if (j8 != -9223372036854775807L) {
                    j7 = j8;
                }
            }
            j7 = c4261b.f16046g;
            if (j7 == -9223372036854775807L) {
                j7 = this.f15913n;
            }
        }
        if (j7 < j6) {
            j7 = j6;
        }
        long m11980r = j7 > j3 ? C2458p0.m11980r(C1838i0.m8818d(j - Math.min(5000000L, j2 / 2)), j6, j3) : j7;
        C1585a1.C1591f c1591f = this.f15906g.f7133c;
        float f2 = c1591f.f7183e;
        if (f2 == -3.4028235E38f) {
            C4279k c4279k4 = this.f15898H.f16049j;
            f2 = c4279k4 != null ? c4279k4.f16119d : -3.4028235E38f;
        }
        float f3 = c1591f.f7184f;
        if (f3 == -3.4028235E38f) {
            C4279k c4279k5 = this.f15898H.f16049j;
            if (c4279k5 == null) {
                f = -3.4028235E38f;
                this.f15895C = new C1585a1.C1591f(m11980r, j6, j3, f2, f);
            }
            f3 = c4279k5.f16120e;
        }
        f = f3;
        this.f15895C = new C1585a1.C1591f(m11980r, j6, j3, f2, f);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2218k
    /* renamed from: A */
    protected void mo8377A(AbstractC4517l0 abstractC4517l0) {
        this.f15925z = abstractC4517l0;
        this.f15911l.mo7510e();
        if (this.f15907h) {
            m18217a0(false);
            return;
        }
        this.f15923x = this.f15908i.mo33091createDataSource();
        this.f15924y = new C4490f0("Loader:DashMediaSource");
        this.f15894B = C2458p0.m11990w();
        m18223g0();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2218k
    /* renamed from: C */
    protected void mo8379C() {
        this.f15899I = false;
        this.f15923x = null;
        C4490f0 c4490f0 = this.f15924y;
        if (c4490f0 != null) {
            c4490f0.mo15731l();
            this.f15924y = null;
        }
        this.f15900J = 0L;
        this.f15901K = 0L;
        this.f15898H = this.f15907h ? this.f15898H : null;
        this.f15896D = this.f15897G;
        this.f15893A = null;
        Handler handler = this.f15894B;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f15894B = null;
        }
        this.f15902L = -9223372036854775807L;
        this.f15903M = 0;
        this.f15904N = -9223372036854775807L;
        this.f15905O = 0;
        this.f15918s.clear();
        this.f15911l.release();
    }

    /* renamed from: R */
    void mo15028R(long j) {
        long j2 = this.f15904N;
        if (j2 == -9223372036854775807L || j2 < j) {
            this.f15904N = j;
        }
    }

    /* renamed from: S */
    void mo15029S() {
        this.f15894B.removeCallbacks(this.f15920u);
        m18223g0();
    }

    /* renamed from: T */
    void mo15030T(C4507h0<?> c4507h0, long j, long j2) {
        C2279w c2279w = new C2279w(c4507h0.f17376a, c4507h0.f17377b, c4507h0.mo15752f(), c4507h0.mo15750d(), j, j2, c4507h0.mo15749b());
        this.f15912m.mo15718b(c4507h0.f17376a);
        this.f15914o.mo8331q(c2279w, c4507h0.f17378c);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00c6  */
    /* renamed from: U */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void mo15031U(C4507h0<C4261b> c4507h0, long j, long j2) {
        boolean z;
        String str;
        String sb;
        C2279w c2279w = new C2279w(c4507h0.f17376a, c4507h0.f17377b, c4507h0.mo15752f(), c4507h0.mo15750d(), j, j2, c4507h0.mo15749b());
        this.f15912m.mo15718b(c4507h0.f17376a);
        this.f15914o.mo8334t(c2279w, c4507h0.f17378c);
        C4261b mo15751e = c4507h0.mo15751e();
        C4261b c4261b = this.f15898H;
        boolean z2 = false;
        int mo15094e = c4261b == null ? 0 : c4261b.mo15094e();
        long j3 = mo15751e.mo15093d(0).f16074b;
        int i = 0;
        while (i < mo15094e && this.f15898H.mo15093d(i).f16074b < j3) {
            i++;
        }
        if (mo15751e.f16043d) {
            if (mo15094e - i > mo15751e.mo15094e()) {
                str = "DashMediaSource";
                sb = "Loaded out of sync manifest";
            } else {
                long j4 = this.f15904N;
                if (j4 != -9223372036854775807L) {
                    long j5 = mo15751e.f16047h;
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
                    int i2 = this.f15903M;
                    this.f15903M = i2 + 1;
                    if (i2 < this.f15912m.mo15720d(c4507h0.f17378c)) {
                        m18221e0(m18209K());
                        return;
                    } else {
                        this.f15893A = new C4245d();
                        return;
                    }
                }
                this.f15903M = 0;
            }
            C2467u.m12054h(str, sb);
            z = true;
            if (!z) {
            }
        }
        this.f15898H = mo15751e;
        this.f15899I = mo15751e.f16043d & this.f15899I;
        this.f15900J = j - j2;
        this.f15901K = j;
        synchronized (this.f15917r) {
            if (c4507h0.f17377b.f17528a == this.f15896D) {
                z2 = true;
            }
            if (z2) {
                Uri uri = this.f15898H.f16050k;
                if (uri == null) {
                    uri = c4507h0.mo15752f();
                }
                this.f15896D = uri;
            }
        }
        if (mo15094e == 0) {
            C4261b c4261b2 = this.f15898H;
            if (c4261b2.f16043d) {
                C4282n c4282n = c4261b2.f16048i;
                if (c4282n != null) {
                    m18218b0(c4282n);
                    return;
                } else {
                    m18214Q();
                    return;
                }
            }
        } else {
            this.f15905O += i;
        }
        m18217a0(true);
    }

    /* renamed from: V */
    C4490f0.C4493c mo15032V(C4507h0<C4261b> c4507h0, long j, long j2, IOException iOException, int i) {
        C2279w c2279w = new C2279w(c4507h0.f17376a, c4507h0.f17377b, c4507h0.mo15752f(), c4507h0.mo15750d(), j, j2, c4507h0.mo15749b());
        long mo15717a = this.f15912m.mo15717a(new AbstractC4487e0.C4488a(c2279w, new C2189a0(c4507h0.f17378c), iOException, i));
        C4490f0.C4493c m19458h = mo15717a == -9223372036854775807L ? C4490f0.f17350d : C4490f0.m19458h(false, mo15717a);
        boolean z = !m19458h.mo15734c();
        this.f15914o.mo8338x(c2279w, c4507h0.f17378c, iOException, z);
        if (z) {
            this.f15912m.mo15718b(c4507h0.f17376a);
        }
        return m19458h;
    }

    /* renamed from: W */
    void mo15033W(C4507h0<Long> c4507h0, long j, long j2) {
        C2279w c2279w = new C2279w(c4507h0.f17376a, c4507h0.f17377b, c4507h0.mo15752f(), c4507h0.mo15750d(), j, j2, c4507h0.mo15749b());
        this.f15912m.mo15718b(c4507h0.f17376a);
        this.f15914o.mo8334t(c2279w, c4507h0.f17378c);
        m18216Z(c4507h0.mo15751e().longValue() - j);
    }

    /* renamed from: X */
    C4490f0.C4493c mo15034X(C4507h0<Long> c4507h0, long j, long j2, IOException iOException) {
        this.f15914o.mo8338x(new C2279w(c4507h0.f17376a, c4507h0.f17377b, c4507h0.mo15752f(), c4507h0.mo15750d(), j, j2, c4507h0.mo15749b()), c4507h0.f17378c, iOException, true);
        this.f15912m.mo15718b(c4507h0.f17376a);
        m18215Y(iOException);
        return C4490f0.f17349c;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2198e0
    /* renamed from: a */
    public AbstractC2191b0 mo8300a(AbstractC2198e0.C2199a c2199a, AbstractC4489f abstractC4489f, long j) {
        int intValue = ((Integer) c2199a.f9413a).intValue() - this.f15905O;
        AbstractC2204g0.C2205a mo8384w = mo8384w(c2199a, this.f15898H.mo15093d(intValue).f16074b);
        C4246e c4246e = new C4246e(this.f15905O + intValue, this.f15898H, intValue, this.f15909j, this.f15925z, this.f15911l, mo8381s(c2199a), this.f15912m, mo8384w, this.f15902L, this.f15922w, abstractC4489f, this.f15910k, this.f15921v);
        this.f15918s.put(c4246e.f15956c, c4246e);
        return c4246e;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2198e0
    /* renamed from: h */
    public C1585a1 mo8305h() {
        return this.f15906g;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2198e0
    /* renamed from: j */
    public void mo8307j() {
        this.f15922w.mo15042a();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2198e0
    /* renamed from: n */
    public void mo8309n(AbstractC2191b0 abstractC2191b0) {
        C4246e c4246e = (C4246e) abstractC2191b0;
        c4246e.mo15053H();
        this.f15918s.remove(c4246e.f15956c);
    }
}

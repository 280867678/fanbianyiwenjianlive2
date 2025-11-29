package com.google.android.exoplayer2.source.dash;

import android.net.Uri;
import android.os.Handler;
import android.text.TextUtils;
import android.util.SparseArray;
import com.google.android.exoplayer2.source.dash.DashMediaSource;
import com.umeng.commonsdk.proguard.UMSysLocationCache;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import tencent.p026a6.AdPlaybackState;
import tencent.p056b5.DefaultDrmSessionManagerProvider;
import tencent.p056b5.DrmSessionEventListener;
import tencent.p056b5.DrmSessionManager;
import tencent.p056b5.DrmSessionManagerProvider;
import tencent.p057b6.ChunkSampleStream;
import tencent.p060b9.C1048c;
import tencent.p089c6.DashChunkSource;
import tencent.p089c6.DashMediaPeriod;
import tencent.p089c6.DashSegmentIndex;
import tencent.p089c6.DefaultDashChunkSource;
import tencent.p089c6.PlayerEmsgHandler;
import tencent.p121d6.DashManifest;
import tencent.p121d6.DashManifestParser;
import tencent.p121d6.Period;
import tencent.p121d6.UtcTimingElement;
import tencent.p583s1.outline;
import tencent.p679v4.C;
import tencent.p679v4.ExoPlayerLibraryInfo;
import tencent.p679v4.MediaItem;
import tencent.p679v4.ParserException;
import tencent.p679v4.Timeline;
import tencent.p681v6.C5817h0;
import tencent.p712w6.AbstractC6127k;
import tencent.p712w6.DataSpec;
import tencent.p712w6.DefaultAllocator;
import tencent.p712w6.DefaultLoadErrorHandlingPolicy;
import tencent.p712w6.HttpDataSource;
import tencent.p712w6.LoadErrorHandlingPolicy;
import tencent.p712w6.Loader;
import tencent.p712w6.LoaderErrorThrower;
import tencent.p712w6.ParsingLoadable;
import tencent.p712w6.StatsDataSource;
import tencent.p712w6.TransferListener;
import tencent.p773y5.FilteringManifestParser;
import tencent.p773y5.StreamKey;
import tencent.p774y6.C6958m0;
import tencent.p774y6.Log;
import tencent.p774y6.SntpClient;
import tencent.p804z5.AbstractC7134d0;
import tencent.p804z5.BaseMediaSource;
import tencent.p804z5.DefaultCompositeSequenceableLoaderFactory;
import tencent.p804z5.LoadEventInfo;
import tencent.p804z5.MediaPeriod;
import tencent.p804z5.MediaSourceEventListener;
import tencent.p804z5.MediaSourceFactory;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* loaded from: classes.dex */
public final class DashMediaSource extends BaseMediaSource {

    /* renamed from: A */
    public IOException f1463A;

    /* renamed from: B */
    public Handler f1464B;

    /* renamed from: C */
    public MediaItem.C5724f f1465C;

    /* renamed from: D */
    public Uri f1466D;

    /* renamed from: O */
    public Uri f1467O;

    /* renamed from: Q */
    public boolean f1469Q;

    /* renamed from: R */
    public long f1470R;

    /* renamed from: S */
    public long f1471S;

    /* renamed from: U */
    public int f1473U;

    /* renamed from: W */
    public int f1475W;

    /* renamed from: g */
    public final MediaItem f1476g;

    /* renamed from: i */
    public final AbstractC6127k.AbstractC6128a f1478i;

    /* renamed from: j */
    public final DashChunkSource.AbstractC1245a f1479j;

    /* renamed from: k */
    public final DefaultCompositeSequenceableLoaderFactory f1480k;

    /* renamed from: l */
    public final DrmSessionManager f1481l;

    /* renamed from: m */
    public final LoadErrorHandlingPolicy f1482m;

    /* renamed from: n */
    public final long f1483n;

    /* renamed from: p */
    public final ParsingLoadable.AbstractC6151a<? extends DashManifest> f1485p;

    /* renamed from: x */
    public AbstractC6127k f1493x;

    /* renamed from: y */
    public Loader f1494y;

    /* renamed from: z */
    public TransferListener f1495z;

    /* renamed from: P */
    public DashManifest f1468P = null;

    /* renamed from: h */
    public final boolean f1477h = false;

    /* renamed from: o */
    public final MediaSourceEventListener.C7138a f1484o = m265t(null);

    /* renamed from: r */
    public final Object f1487r = new Object();

    /* renamed from: s */
    public final SparseArray<DashMediaPeriod> f1488s = new SparseArray<>();

    /* renamed from: v */
    public final PlayerEmsgHandler.AbstractC1251b f1491v = new C0294c(null);

    /* renamed from: V */
    public long f1474V = -9223372036854775807L;

    /* renamed from: T */
    public long f1472T = -9223372036854775807L;

    /* renamed from: q */
    public final C0296e f1486q = new C0296e(null);

    /* renamed from: w */
    public final LoaderErrorThrower f1492w = new C0297f();

    /* renamed from: t */
    public final Runnable f1489t = new Runnable() { // from class: tencent.c6.a
        @Override // java.lang.Runnable
        public final void run() {
            DashMediaSource.this.m12018H();
        }
    };

    /* renamed from: u */
    public final Runnable f1490u = new Runnable() { // from class: tencent.c6.b
        @Override // java.lang.Runnable
        public final void run() {
            DashMediaSource.this.m12021E(false);
        }
    };

    /* loaded from: classes.dex */
    public static final class Factory implements MediaSourceFactory {

        /* renamed from: a */
        public final DashChunkSource.AbstractC1245a f1496a;

        /* renamed from: b */
        public final AbstractC6127k.AbstractC6128a f1497b;

        /* renamed from: c */
        public DrmSessionManagerProvider f1498c;

        /* renamed from: d */
        public DefaultCompositeSequenceableLoaderFactory f1499d;

        /* renamed from: e */
        public LoadErrorHandlingPolicy f1500e;

        /* renamed from: f */
        public long f1501f;

        /* renamed from: g */
        public long f1502g;

        /* renamed from: h */
        public List<StreamKey> f1503h;

        public Factory(AbstractC6127k.AbstractC6128a aVar) {
            this(new DefaultDashChunkSource.C1247a(aVar), aVar);
        }

        /* renamed from: a */
        public DashMediaSource m12016a(MediaItem d1Var) {
            List<StreamKey> list;
            MediaItem d1Var2 = d1Var;
            Objects.requireNonNull(d1Var2.f21719b);
            ParsingLoadable.AbstractC6151a cVar = new DashManifestParser();
            if (d1Var2.f21719b.f21775e.isEmpty()) {
                list = this.f1503h;
            } else {
                list = d1Var2.f21719b.f21775e;
            }
            ParsingLoadable.AbstractC6151a bVar = !list.isEmpty() ? new FilteringManifestParser(cVar, list) : cVar;
            MediaItem.C5725g gVar = d1Var2.f21719b;
            Object obj = gVar.f21778h;
            boolean z = true;
            boolean z2 = gVar.f21775e.isEmpty() && !list.isEmpty();
            if (d1Var2.f21720c.f21766a != -9223372036854775807L || this.f1501f == -9223372036854775807L) {
                z = false;
            }
            if (z2 || z) {
                MediaItem.C5721c a = d1Var.m2846a();
                if (z2) {
                    a.m2843b(list);
                }
                if (z) {
                    a.f21748w = this.f1501f;
                }
                d1Var2 = a.m2844a();
            }
            MediaItem d1Var3 = d1Var2;
            return new DashMediaSource(d1Var3, null, this.f1497b, bVar, this.f1496a, this.f1499d, ((DefaultDrmSessionManagerProvider) this.f1498c).m9769b(d1Var3), this.f1500e, this.f1502g, null);
        }

        public Factory(DashChunkSource.AbstractC1245a aVar, AbstractC6127k.AbstractC6128a aVar2) {
            this.f1496a = aVar;
            this.f1497b = aVar2;
            this.f1498c = new DefaultDrmSessionManagerProvider();
            this.f1500e = new DefaultLoadErrorHandlingPolicy();
            this.f1501f = -9223372036854775807L;
            this.f1502g = UMSysLocationCache.f4302d;
            this.f1499d = new DefaultCompositeSequenceableLoaderFactory();
            this.f1503h = Collections.emptyList();
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.dash.DashMediaSource$a */
    /* loaded from: classes.dex */
    public class C0292a implements SntpClient.AbstractC6950b {
        public C0292a() {
        }

        /* renamed from: a */
        public void m12015a() {
            long j;
            DashMediaSource dashMediaSource = DashMediaSource.this;
            synchronized (SntpClient.f26312b) {
                j = SntpClient.f26313c ? SntpClient.f26314d : -9223372036854775807L;
            }
            dashMediaSource.f1472T = j;
            dashMediaSource.m12021E(true);
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.dash.DashMediaSource$b */
    /* loaded from: classes.dex */
    public static final class C0293b extends Timeline {

        /* renamed from: b */
        public final long f1504b;

        /* renamed from: c */
        public final long f1505c;

        /* renamed from: d */
        public final long f1506d;

        /* renamed from: e */
        public final int f1507e;

        /* renamed from: f */
        public final long f1508f;

        /* renamed from: g */
        public final long f1509g;

        /* renamed from: h */
        public final long f1510h;

        /* renamed from: i */
        public final DashManifest f1511i;

        /* renamed from: j */
        public final MediaItem f1512j;

        /* renamed from: k */
        public final MediaItem.C5724f f1513k;

        public C0293b(long j, long j2, long j3, int i, long j4, long j5, long j6, DashManifest bVar, MediaItem d1Var, MediaItem.C5724f fVar) {
            C5817h0.m2426r(bVar.f7323d != (fVar != null) ? false : true);
            this.f1504b = j;
            this.f1505c = j2;
            this.f1506d = j3;
            this.f1507e = i;
            this.f1508f = j4;
            this.f1509g = j5;
            this.f1510h = j6;
            this.f1511i = bVar;
            this.f1512j = d1Var;
            this.f1513k = fVar;
        }

        /* renamed from: r */
        public static boolean m12014r(DashManifest bVar) {
            return bVar.f7323d && bVar.f7324e != -9223372036854775807L && bVar.f7321b == -9223372036854775807L;
        }

        @Override // tencent.p679v4.Timeline
        /* renamed from: b */
        public int mo196b(Object obj) {
            int intValue;
            if ((obj instanceof Integer) && (intValue = ((Integer) obj).intValue() - this.f1507e) >= 0 && intValue < mo194i()) {
                return intValue;
            }
            return -1;
        }

        @Override // tencent.p679v4.Timeline
        /* renamed from: g */
        public Timeline.C5790b mo195g(int i, Timeline.C5790b bVar, boolean z) {
            C5817h0.m2445k(i, 0, mo194i());
            Integer num = null;
            String str = z ? this.f1511i.f7332m.get(i).f7352a : null;
            if (z) {
                num = Integer.valueOf(this.f1507e + i);
            }
            Objects.requireNonNull(bVar);
            bVar.m2561e(str, num, 0, C.m2788b(this.f1511i.m9205d(i)), C.m2788b(this.f1511i.f7332m.get(i).f7353b - this.f1511i.m9207b(0).f7353b) - this.f1508f, AdPlaybackState.f5340g, false);
            return bVar;
        }

        @Override // tencent.p679v4.Timeline
        /* renamed from: i */
        public int mo194i() {
            return this.f1511i.m9206c();
        }

        @Override // tencent.p679v4.Timeline
        /* renamed from: m */
        public Object mo193m(int i) {
            C5817h0.m2445k(i, 0, mo194i());
            return Integer.valueOf(this.f1507e + i);
        }

        @Override // tencent.p679v4.Timeline
        /* renamed from: o */
        public Timeline.C5791c mo192o(int i, Timeline.C5791c cVar, long j) {
            DashSegmentIndex l;
            C5817h0.m2445k(i, 0, 1);
            long j2 = this.f1510h;
            if (m12014r(this.f1511i)) {
                if (j > 0) {
                    j2 += j;
                    if (j2 > this.f1509g) {
                        j2 = -9223372036854775807L;
                    }
                }
                long j3 = this.f1508f + j2;
                long e = this.f1511i.m9204e(0);
                int i2 = 0;
                while (i2 < this.f1511i.m9206c() - 1 && j3 >= e) {
                    j3 -= e;
                    i2++;
                    e = this.f1511i.m9204e(i2);
                }
                Period b = this.f1511i.m9207b(i2);
                int size = b.f7354c.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size) {
                        i3 = -1;
                        break;
                    } else if (b.f7354c.get(i3).f7315b == 2) {
                        break;
                    } else {
                        i3++;
                    }
                }
                if (!(i3 == -1 || (l = b.f7354c.get(i3).f7316c.get(0).mo9176l()) == null || l.mo9157i(e) == 0)) {
                    j2 = (l.mo9164b(l.mo9165a(j3, e)) + j2) - j3;
                }
            }
            long j4 = j2;
            Object obj = Timeline.C5791c.f22269r;
            MediaItem d1Var = this.f1512j;
            DashManifest bVar = this.f1511i;
            cVar.m2557d(obj, d1Var, bVar, this.f1504b, this.f1505c, this.f1506d, true, m12014r(bVar), this.f1513k, j4, this.f1509g, 0, mo194i() - 1, this.f1508f);
            return cVar;
        }

        @Override // tencent.p679v4.Timeline
        /* renamed from: p */
        public int mo191p() {
            return 1;
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.dash.DashMediaSource$c */
    /* loaded from: classes.dex */
    public final class C0294c implements PlayerEmsgHandler.AbstractC1251b {
        public C0294c(C0292a aVar) {
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.dash.DashMediaSource$d */
    /* loaded from: classes.dex */
    public static final class C0295d implements ParsingLoadable.AbstractC6151a<Long> {

        /* renamed from: a */
        public static final Pattern f1514a = Pattern.compile("(.+?)(Z|((\\+|-|−)(\\d\\d)(:?(\\d\\d))?))");

        @Override // tencent.p712w6.ParsingLoadable.AbstractC6151a
        /* renamed from: a */
        public Long mo752a(Uri uri, InputStream inputStream) {
            String readLine = new BufferedReader(new InputStreamReader(inputStream, C1048c.f5976c)).readLine();
            try {
                Matcher matcher = f1514a.matcher(readLine);
                if (!matcher.matches()) {
                    String valueOf = String.valueOf(readLine);
                    throw new ParserException(valueOf.length() != 0 ? "Couldn't parse timestamp: ".concat(valueOf) : new String("Couldn't parse timestamp: "));
                }
                String group = matcher.group(1);
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US);
                simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
                long time = simpleDateFormat.parse(group).getTime();
                if (!"Z".equals(matcher.group(2))) {
                    long j = "+".equals(matcher.group(4)) ? 1L : -1L;
                    long parseLong = Long.parseLong(matcher.group(5));
                    String group2 = matcher.group(7);
                    time -= ((((parseLong * 60) + (TextUtils.isEmpty(group2) ? 0L : Long.parseLong(group2))) * 60) * 1000) * j;
                }
                return Long.valueOf(time);
            } catch (ParseException e) {
                throw new ParserException(e);
            }
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.dash.DashMediaSource$e */
    /* loaded from: classes.dex */
    public final class C0296e implements Loader.AbstractC6143b<ParsingLoadable<DashManifest>> {
        public C0296e(C0292a aVar) {
        }

        @Override // tencent.p712w6.Loader.AbstractC6143b
        /* renamed from: k */
        public void mo330k(ParsingLoadable<DashManifest> zVar, long j, long j2, boolean z) {
            DashMediaSource.this.m12024B(zVar, j, j2);
        }

        @Override // tencent.p712w6.Loader.AbstractC6143b
        /* renamed from: p */
        public Loader.C6144c mo329p(ParsingLoadable<DashManifest> zVar, long j, long j2, IOException iOException, int i) {
            Loader.C6144c cVar;
            ParsingLoadable<DashManifest> zVar2 = zVar;
            DashMediaSource dashMediaSource = DashMediaSource.this;
            Objects.requireNonNull(dashMediaSource);
            long j3 = zVar2.f23569a;
            DataSpec mVar = zVar2.f23570b;
            StatsDataSource b0Var = zVar2.f23572d;
            LoadEventInfo xVar = new LoadEventInfo(j3, mVar, b0Var.f23433c, b0Var.f23434d, j, j2, b0Var.f23432b);
            DefaultLoadErrorHandlingPolicy rVar = (DefaultLoadErrorHandlingPolicy) dashMediaSource.f1482m;
            long m = ((iOException instanceof ParserException) || (iOException instanceof FileNotFoundException) || (iOException instanceof HttpDataSource.C6136b) || (iOException instanceof Loader.C6149h)) ? -9223372036854775807L : outline.m3615m(i, -1, IjkMediaCodecInfo.RANK_MAX, 5000);
            if (m == -9223372036854775807L) {
                cVar = Loader.f23553f;
            } else {
                cVar = Loader.m1852c(false, m);
            }
            boolean z = !cVar.m1846a();
            dashMediaSource.f1484o.m346k(xVar, zVar2.f23571c, iOException, z);
            if (z) {
                Objects.requireNonNull(dashMediaSource.f1482m);
            }
            return cVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x00a0  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x00d0  */
        @Override // tencent.p712w6.Loader.AbstractC6143b
        /* renamed from: r */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void mo327r(tencent.p712w6.ParsingLoadable<tencent.p121d6.DashManifest> r19, long r20, long r22) {
            /*
                Method dump skipped, instructions count: 409
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.dash.DashMediaSource.C0296e.mo327r(tencent.w6.x$e, long, long):void");
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.dash.DashMediaSource$f */
    /* loaded from: classes.dex */
    public final class C0297f implements LoaderErrorThrower {
        public C0297f() {
        }

        @Override // tencent.p712w6.LoaderErrorThrower
        /* renamed from: a */
        public void mo1843a() {
            DashMediaSource.this.f1494y.m1849f(Integer.MIN_VALUE);
            IOException iOException = DashMediaSource.this.f1463A;
            if (iOException != null) {
                throw iOException;
            }
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.dash.DashMediaSource$g */
    /* loaded from: classes.dex */
    public final class C0298g implements Loader.AbstractC6143b<ParsingLoadable<Long>> {
        public C0298g(C0292a aVar) {
        }

        @Override // tencent.p712w6.Loader.AbstractC6143b
        /* renamed from: k */
        public void mo330k(ParsingLoadable<Long> zVar, long j, long j2, boolean z) {
            DashMediaSource.this.m12024B(zVar, j, j2);
        }

        @Override // tencent.p712w6.Loader.AbstractC6143b
        /* renamed from: p */
        public Loader.C6144c mo329p(ParsingLoadable<Long> zVar, long j, long j2, IOException iOException, int i) {
            ParsingLoadable<Long> zVar2 = zVar;
            DashMediaSource dashMediaSource = DashMediaSource.this;
            MediaSourceEventListener.C7138a aVar = dashMediaSource.f1484o;
            long j3 = zVar2.f23569a;
            DataSpec mVar = zVar2.f23570b;
            StatsDataSource b0Var = zVar2.f23572d;
            aVar.m346k(new LoadEventInfo(j3, mVar, b0Var.f23433c, b0Var.f23434d, j, j2, b0Var.f23432b), zVar2.f23571c, iOException, true);
            Objects.requireNonNull(dashMediaSource.f1482m);
            dashMediaSource.m12023C(iOException);
            return Loader.f23552e;
        }

        @Override // tencent.p712w6.Loader.AbstractC6143b
        /* renamed from: r */
        public void mo327r(ParsingLoadable<Long> zVar, long j, long j2) {
            ParsingLoadable<Long> zVar2 = zVar;
            DashMediaSource dashMediaSource = DashMediaSource.this;
            Objects.requireNonNull(dashMediaSource);
            long j3 = zVar2.f23569a;
            DataSpec mVar = zVar2.f23570b;
            StatsDataSource b0Var = zVar2.f23572d;
            LoadEventInfo xVar = new LoadEventInfo(j3, mVar, b0Var.f23433c, b0Var.f23434d, j, j2, b0Var.f23432b);
            Objects.requireNonNull(dashMediaSource.f1482m);
            dashMediaSource.f1484o.m350g(xVar, zVar2.f23571c);
            dashMediaSource.m12022D(zVar2.f23574f.longValue() - j);
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.dash.DashMediaSource$h */
    /* loaded from: classes.dex */
    public static final class C0299h implements ParsingLoadable.AbstractC6151a<Long> {
        public C0299h(C0292a aVar) {
        }

        @Override // tencent.p712w6.ParsingLoadable.AbstractC6151a
        /* renamed from: a */
        public Long mo752a(Uri uri, InputStream inputStream) {
            return Long.valueOf(C6958m0.m640M(new BufferedReader(new InputStreamReader(inputStream)).readLine()));
        }
    }

    static {
        ExoPlayerLibraryInfo.m2647a("goog.exo.dash");
    }

    public DashMediaSource(MediaItem d1Var, DashManifest bVar, AbstractC6127k.AbstractC6128a aVar, ParsingLoadable.AbstractC6151a aVar2, DashChunkSource.AbstractC1245a aVar3, DefaultCompositeSequenceableLoaderFactory sVar, DrmSessionManager xVar, LoadErrorHandlingPolicy wVar, long j, C0292a aVar4) {
        this.f1476g = d1Var;
        this.f1465C = d1Var.f21720c;
        MediaItem.C5725g gVar = d1Var.f21719b;
        Objects.requireNonNull(gVar);
        this.f1466D = gVar.f21771a;
        this.f1467O = d1Var.f21719b.f21771a;
        this.f1478i = aVar;
        this.f1485p = aVar2;
        this.f1479j = aVar3;
        this.f1481l = xVar;
        this.f1482m = wVar;
        this.f1483n = j;
        this.f1480k = sVar;
    }

    /* renamed from: z */
    public static boolean m12017z(Period fVar) {
        for (int i = 0; i < fVar.f7354c.size(); i++) {
            int i2 = fVar.f7354c.get(i).f7315b;
            if (i2 == 1 || i2 == 2) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: A */
    public final void m12025A() {
        boolean z;
        Loader xVar = this.f1494y;
        C0292a aVar = new C0292a();
        synchronized (SntpClient.f26312b) {
            z = SntpClient.f26313c;
        }
        if (z) {
            aVar.m12015a();
            return;
        }
        if (xVar == null) {
            xVar = new Loader("SntpClient");
        }
        xVar.m1847h(new SntpClient.C6952d(null), new SntpClient.C6951c(aVar), 1);
    }

    /* renamed from: B */
    public void m12024B(ParsingLoadable<?> zVar, long j, long j2) {
        long j3 = zVar.f23569a;
        DataSpec mVar = zVar.f23570b;
        StatsDataSource b0Var = zVar.f23572d;
        LoadEventInfo xVar = new LoadEventInfo(j3, mVar, b0Var.f23433c, b0Var.f23434d, j, j2, b0Var.f23432b);
        Objects.requireNonNull(this.f1482m);
        this.f1484o.m353d(xVar, zVar.f23571c);
    }

    /* renamed from: C */
    public final void m12023C(IOException iOException) {
        Log.m585b("DashMediaSource", "Failed to resolve time offset.", iOException);
        m12021E(true);
    }

    /* renamed from: D */
    public final void m12022D(long j) {
        this.f1472T = j;
        m12021E(true);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x046b, code lost:
        if (r9 > 0) goto L200;
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x046e, code lost:
        if (r11 > 0) goto L200;
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x0471, code lost:
        if (r11 < 0) goto L200;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0255, code lost:
        if (r3 != (-9223372036854775807L)) goto L101;
     */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:255:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0220  */
    /* renamed from: E */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m12021E(boolean r40) {
        /*
            Method dump skipped, instructions count: 1240
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.dash.DashMediaSource.m12021E(boolean):void");
    }

    /* renamed from: F */
    public final void m12020F(UtcTimingElement nVar, ParsingLoadable.AbstractC6151a<Long> aVar) {
        m12019G(new ParsingLoadable(this.f1493x, Uri.parse(nVar.f7402b), 5, aVar), new C0298g(null), 1);
    }

    /* renamed from: G */
    public final <T> void m12019G(ParsingLoadable<T> zVar, Loader.AbstractC6143b<ParsingLoadable<T>> bVar, int i) {
        this.f1484o.m344m(new LoadEventInfo(zVar.f23569a, zVar.f23570b, this.f1494y.m1847h(zVar, bVar, i)), zVar.f23571c);
    }

    /* renamed from: H */
    public final void m12018H() {
        Uri uri;
        this.f1464B.removeCallbacks(this.f1489t);
        if (!this.f1494y.m1851d()) {
            if (this.f1494y.m1850e()) {
                this.f1469Q = true;
                return;
            }
            synchronized (this.f1487r) {
                uri = this.f1466D;
            }
            this.f1469Q = false;
            m12019G(new ParsingLoadable(this.f1493x, uri, 4, this.f1485p), this.f1486q, ((DefaultLoadErrorHandlingPolicy) this.f1482m).m1860a(4));
        }
    }

    @Override // tencent.p804z5.AbstractC7134d0
    /* renamed from: a */
    public MediaItem mo202a() {
        return this.f1476g;
    }

    @Override // tencent.p804z5.AbstractC7134d0
    /* renamed from: d */
    public void mo201d() {
        this.f1492w.mo1843a();
    }

    @Override // tencent.p804z5.AbstractC7134d0
    /* renamed from: f */
    public void mo200f(MediaPeriod b0Var) {
        DashMediaPeriod eVar = (DashMediaPeriod) b0Var;
        PlayerEmsgHandler jVar = eVar.f6522l;
        jVar.f6581j = true;
        jVar.f6575d.removeCallbacksAndMessages(null);
        for (ChunkSampleStream<DashChunkSource> iVar : eVar.f6527q) {
            iVar.m9728B(eVar);
        }
        eVar.f6526p = null;
        this.f1488s.remove(eVar.f6511a);
    }

    @Override // tencent.p804z5.AbstractC7134d0
    /* renamed from: o */
    public MediaPeriod mo199o(AbstractC7134d0.C7135a aVar, DefaultAllocator nVar, long j) {
        int intValue = ((Integer) aVar.f26999a).intValue() - this.f1475W;
        MediaSourceEventListener.C7138a r = this.f27162c.m339r(0, aVar, this.f1468P.m9207b(intValue).f7353b);
        DrmSessionEventListener.C1030a g = this.f27163d.m9752g(0, aVar);
        int i = this.f1475W + intValue;
        DashMediaPeriod eVar = new DashMediaPeriod(i, this.f1468P, intValue, this.f1479j, this.f1495z, this.f1481l, g, this.f1482m, r, this.f1472T, this.f1492w, nVar, this.f1480k, this.f1491v);
        this.f1488s.put(i, eVar);
        return eVar;
    }

    @Override // tencent.p804z5.BaseMediaSource
    /* renamed from: w */
    public void mo198w(TransferListener d0Var) {
        this.f1495z = d0Var;
        this.f1481l.mo9750e();
        if (this.f1477h) {
            m12021E(false);
            return;
        }
        this.f1493x = this.f1478i.createDataSource();
        this.f1494y = new Loader("DashMediaSource");
        this.f1464B = C6958m0.m617l();
        m12018H();
    }

    @Override // tencent.p804z5.BaseMediaSource
    /* renamed from: y */
    public void mo197y() {
        this.f1469Q = false;
        this.f1493x = null;
        Loader xVar = this.f1494y;
        if (xVar != null) {
            xVar.m1848g(null);
            this.f1494y = null;
        }
        this.f1470R = 0L;
        this.f1471S = 0L;
        this.f1468P = this.f1477h ? this.f1468P : null;
        this.f1466D = this.f1467O;
        this.f1463A = null;
        Handler handler = this.f1464B;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f1464B = null;
        }
        this.f1472T = -9223372036854775807L;
        this.f1473U = 0;
        this.f1474V = -9223372036854775807L;
        this.f1475W = 0;
        this.f1488s.clear();
        this.f1481l.release();
    }
}

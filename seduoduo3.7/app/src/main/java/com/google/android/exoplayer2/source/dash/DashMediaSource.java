package com.google.android.exoplayer2.source.dash;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2980C;
import com.google.android.exoplayer2.ExoPlayerLibraryInfo;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.drm.DefaultDrmSessionManagerProvider;
import com.google.android.exoplayer2.drm.DrmSessionManager;
import com.google.android.exoplayer2.drm.DrmSessionManagerProvider;
import com.google.android.exoplayer2.offline.FilteringManifestParser;
import com.google.android.exoplayer2.offline.StreamKey;
import com.google.android.exoplayer2.source.BaseMediaSource;
import com.google.android.exoplayer2.source.CompositeSequenceableLoaderFactory;
import com.google.android.exoplayer2.source.DefaultCompositeSequenceableLoaderFactory;
import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.source.MediaLoadData;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.source.MediaSourceFactory;
import com.google.android.exoplayer2.source.dash.DashChunkSource;
import com.google.android.exoplayer2.source.dash.DashMediaSource;
import com.google.android.exoplayer2.source.dash.DefaultDashChunkSource;
import com.google.android.exoplayer2.source.dash.PlayerEmsgHandler;
import com.google.android.exoplayer2.source.dash.manifest.AdaptationSet;
import com.google.android.exoplayer2.source.dash.manifest.DashManifest;
import com.google.android.exoplayer2.source.dash.manifest.DashManifestParser;
import com.google.android.exoplayer2.source.dash.manifest.Period;
import com.google.android.exoplayer2.source.dash.manifest.Representation;
import com.google.android.exoplayer2.source.dash.manifest.UtcTimingElement;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DefaultLoadErrorHandlingPolicy;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.upstream.LoaderErrorThrower;
import com.google.android.exoplayer2.upstream.ParsingLoadable;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.SntpClient;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Charsets;
import com.google.common.math.LongMath;
import com.tencent.smtt.sdk.TbsReaderView;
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

/* loaded from: classes.dex */
public final class DashMediaSource extends BaseMediaSource {

    /* renamed from: A */
    public IOException f17044A;

    /* renamed from: B */
    public Handler f17045B;

    /* renamed from: C */
    public MediaItem.LiveConfiguration f17046C;

    /* renamed from: D */
    public Uri f17047D;

    /* renamed from: E */
    public Uri f17048E;

    /* renamed from: F */
    public DashManifest f17049F;

    /* renamed from: G */
    public boolean f17050G;

    /* renamed from: H */
    public long f17051H;

    /* renamed from: I */
    public long f17052I;

    /* renamed from: J */
    public long f17053J;

    /* renamed from: K */
    public int f17054K;

    /* renamed from: L */
    public long f17055L;

    /* renamed from: M */
    public int f17056M;

    /* renamed from: g */
    public final MediaItem f17057g;

    /* renamed from: h */
    public final boolean f17058h;

    /* renamed from: i */
    public final DataSource.Factory f17059i;

    /* renamed from: j */
    public final DashChunkSource.Factory f17060j;

    /* renamed from: k */
    public final CompositeSequenceableLoaderFactory f17061k;

    /* renamed from: l */
    public final DrmSessionManager f17062l;

    /* renamed from: m */
    public final LoadErrorHandlingPolicy f17063m;

    /* renamed from: n */
    public final long f17064n;

    /* renamed from: o */
    public final MediaSourceEventListener.EventDispatcher f17065o;

    /* renamed from: p */
    public final ParsingLoadable.Parser<? extends DashManifest> f17066p;

    /* renamed from: q */
    public final ManifestCallback f17067q;

    /* renamed from: r */
    public final Object f17068r;

    /* renamed from: s */
    public final SparseArray<DashMediaPeriod> f17069s;

    /* renamed from: t */
    public final Runnable f17070t;

    /* renamed from: u */
    public final Runnable f17071u;

    /* renamed from: v */
    public final PlayerEmsgHandler.PlayerEmsgCallback f17072v;

    /* renamed from: w */
    public final LoaderErrorThrower f17073w;

    /* renamed from: x */
    public DataSource f17074x;

    /* renamed from: y */
    public Loader f17075y;
    @Nullable

    /* renamed from: z */
    public TransferListener f17076z;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class DashTimeline extends Timeline {

        /* renamed from: c */
        public final long f17077c;

        /* renamed from: d */
        public final long f17078d;

        /* renamed from: e */
        public final long f17079e;

        /* renamed from: f */
        public final int f17080f;

        /* renamed from: g */
        public final long f17081g;

        /* renamed from: h */
        public final long f17082h;

        /* renamed from: i */
        public final long f17083i;

        /* renamed from: j */
        public final DashManifest f17084j;

        /* renamed from: k */
        public final MediaItem f17085k;
        @Nullable

        /* renamed from: l */
        public final MediaItem.LiveConfiguration f17086l;

        public DashTimeline(long j, long j2, long j3, int i, long j4, long j5, long j6, DashManifest dashManifest, MediaItem mediaItem, @Nullable MediaItem.LiveConfiguration liveConfiguration) {
            Assertions.m25710b(dashManifest.f17156d != (liveConfiguration != null) ? false : true);
            this.f17077c = j;
            this.f17078d = j2;
            this.f17079e = j3;
            this.f17080f = i;
            this.f17081g = j4;
            this.f17082h = j5;
            this.f17083i = j6;
            this.f17084j = dashManifest;
            this.f17085k = mediaItem;
            this.f17086l = liveConfiguration;
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* renamed from: a */
        public int mo27798a() {
            return this.f17084j.m27729a();
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* renamed from: b */
        public int mo27793b() {
            return 1;
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* renamed from: a */
        public Timeline.Period mo27152a(int i, Timeline.Period period, boolean z) {
            Assertions.m25718a(i, 0, mo27798a());
            Integer num = null;
            String str = z ? this.f17084j.m27728a(i).f17186a : null;
            if (z) {
                num = Integer.valueOf(this.f17080f + i);
            }
            return period.m30075a(str, num, 0, this.f17084j.m27725c(i), C2980C.m30775a(this.f17084j.m27728a(i).f17187b - this.f17084j.m27728a(0).f17187b) - this.f17081g);
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* renamed from: a */
        public Timeline.Window mo27151a(int i, Timeline.Window window, long j) {
            Assertions.m25718a(i, 0, 1);
            long a = m27796a(j);
            Object obj = Timeline.Window.f14338a;
            MediaItem mediaItem = this.f17085k;
            DashManifest dashManifest = this.f17084j;
            return window.m30062a(obj, mediaItem, dashManifest, this.f17077c, this.f17078d, this.f17079e, true, m27795a(dashManifest), this.f17086l, a, this.f17082h, 0, mo27798a() - 1, this.f17081g);
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* renamed from: a */
        public int mo27794a(Object obj) {
            int intValue;
            if ((obj instanceof Integer) && (intValue = ((Integer) obj).intValue() - this.f17080f) >= 0 && intValue < mo27798a()) {
                return intValue;
            }
            return -1;
        }

        /* renamed from: a */
        public final long m27796a(long j) {
            DashSegmentIndex d;
            long j2 = this.f17083i;
            if (!m27795a(this.f17084j)) {
                return j2;
            }
            if (j > 0) {
                j2 += j;
                if (j2 > this.f17082h) {
                    return -9223372036854775807L;
                }
            }
            long j3 = this.f17081g + j2;
            long c = this.f17084j.m27725c(0);
            int i = 0;
            while (i < this.f17084j.m27729a() - 1 && j3 >= c) {
                j3 -= c;
                i++;
                c = this.f17084j.m27725c(i);
            }
            Period a = this.f17084j.m27728a(i);
            int a2 = a.m27656a(2);
            return (a2 == -1 || (d = a.f17188c.get(a2).f17149c.get(0).mo27648d()) == null || d.mo27627c(c) == 0) ? j2 : (j2 + d.mo27632a(d.mo27625d(j3, c))) - j3;
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* renamed from: a */
        public Object mo27797a(int i) {
            Assertions.m25718a(i, 0, mo27798a());
            return Integer.valueOf(this.f17080f + i);
        }

        /* renamed from: a */
        public static boolean m27795a(DashManifest dashManifest) {
            return dashManifest.f17156d && dashManifest.f17157e != -9223372036854775807L && dashManifest.f17154b == -9223372036854775807L;
        }
    }

    /* loaded from: classes.dex */
    private final class DefaultPlayerEmsgCallback implements PlayerEmsgHandler.PlayerEmsgCallback {
        public DefaultPlayerEmsgCallback() {
        }

        @Override // com.google.android.exoplayer2.source.dash.PlayerEmsgHandler.PlayerEmsgCallback
        /* renamed from: a */
        public void mo27739a() {
            DashMediaSource.this.m27800l();
        }

        @Override // com.google.android.exoplayer2.source.dash.PlayerEmsgHandler.PlayerEmsgCallback
        /* renamed from: a */
        public void mo27738a(long j) {
            DashMediaSource.this.m27827a(j);
        }
    }

    /* loaded from: classes.dex */
    public static final class Factory implements MediaSourceFactory {

        /* renamed from: a */
        public final DashChunkSource.Factory f17087a;
        @Nullable

        /* renamed from: b */
        public final DataSource.Factory f17088b;

        /* renamed from: c */
        public DrmSessionManagerProvider f17089c;

        /* renamed from: d */
        public CompositeSequenceableLoaderFactory f17090d;

        /* renamed from: e */
        public LoadErrorHandlingPolicy f17091e;

        /* renamed from: f */
        public long f17092f;

        /* renamed from: g */
        public long f17093g;
        @Nullable

        /* renamed from: h */
        public ParsingLoadable.Parser<? extends DashManifest> f17094h;

        /* renamed from: i */
        public List<StreamKey> f17095i;
        @Nullable

        /* renamed from: j */
        public Object f17096j;

        public Factory(DataSource.Factory factory) {
            this(new DefaultDashChunkSource.Factory(factory), factory);
        }

        public Factory(DashChunkSource.Factory factory, @Nullable DataSource.Factory factory2) {
            Assertions.m25717a(factory);
            this.f17087a = factory;
            this.f17088b = factory2;
            this.f17089c = new DefaultDrmSessionManagerProvider();
            this.f17091e = new DefaultLoadErrorHandlingPolicy();
            this.f17092f = -9223372036854775807L;
            this.f17093g = 30000L;
            this.f17090d = new DefaultCompositeSequenceableLoaderFactory();
            this.f17095i = Collections.emptyList();
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceFactory
        /* renamed from: a */
        public DashMediaSource mo12155a(MediaItem mediaItem) {
            List<StreamKey> list;
            MediaItem mediaItem2 = mediaItem;
            Assertions.m25717a(mediaItem2.f13987c);
            ParsingLoadable.Parser parser = this.f17094h;
            if (parser == null) {
                parser = new DashManifestParser();
            }
            if (mediaItem2.f13987c.f14046e.isEmpty()) {
                list = this.f17095i;
            } else {
                list = mediaItem2.f13987c.f14046e;
            }
            FilteringManifestParser filteringManifestParser = !list.isEmpty() ? new FilteringManifestParser(parser, list) : parser;
            boolean z = true;
            boolean z2 = mediaItem2.f13987c.f14049h == null && this.f17096j != null;
            boolean z3 = mediaItem2.f13987c.f14046e.isEmpty() && !list.isEmpty();
            if (mediaItem2.f13988d.f14037c != -9223372036854775807L || this.f17092f == -9223372036854775807L) {
                z = false;
            }
            if (z2 || z3 || z) {
                MediaItem.Builder a = mediaItem.m30459a();
                if (z2) {
                    a.m30453a(this.f17096j);
                }
                if (z3) {
                    a.m30442b(list);
                }
                if (z) {
                    a.m30440c(this.f17092f);
                }
                mediaItem2 = a.m30457a();
            }
            MediaItem mediaItem3 = mediaItem2;
            return new DashMediaSource(mediaItem3, null, this.f17088b, filteringManifestParser, this.f17087a, this.f17090d, this.f17089c.mo29465a(mediaItem3), this.f17091e, this.f17093g);
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceFactory
        /* renamed from: a */
        public int[] mo12157a() {
            return new int[]{0};
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class Iso8601Parser implements ParsingLoadable.Parser<Long> {

        /* renamed from: a */
        public static final Pattern f17097a = Pattern.compile("(.+?)(Z|((\\+|-|−)(\\d\\d)(:?(\\d\\d))?))");

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.android.exoplayer2.upstream.ParsingLoadable.Parser
        /* renamed from: a */
        public Long mo12153a(Uri uri, InputStream inputStream) throws IOException {
            String readLine = new BufferedReader(new InputStreamReader(inputStream, Charsets.f24390c)).readLine();
            try {
                Matcher matcher = f17097a.matcher(readLine);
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
                    time -= j * ((((parseLong * 60) + (TextUtils.isEmpty(group2) ? 0L : Long.parseLong(group2))) * 60) * 1000);
                }
                return Long.valueOf(time);
            } catch (ParseException e) {
                throw new ParserException(e);
            }
        }
    }

    /* loaded from: classes.dex */
    final class ManifestLoadErrorThrower implements LoaderErrorThrower {
        public ManifestLoadErrorThrower() {
        }

        @Override // com.google.android.exoplayer2.upstream.LoaderErrorThrower
        /* renamed from: a */
        public void mo25917a() throws IOException {
            DashMediaSource.this.f17075y.mo25917a();
            m27789b();
        }

        /* renamed from: b */
        public final void m27789b() throws IOException {
            if (DashMediaSource.this.f17044A != null) {
                throw DashMediaSource.this.f17044A;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class XsDateTimeParser implements ParsingLoadable.Parser<Long> {
        public XsDateTimeParser() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.android.exoplayer2.upstream.ParsingLoadable.Parser
        /* renamed from: a */
        public Long mo12153a(Uri uri, InputStream inputStream) throws IOException {
            return Long.valueOf(Util.m25265h(new BufferedReader(new InputStreamReader(inputStream)).readLine()));
        }
    }

    static {
        ExoPlayerLibraryInfo.m30543a("goog.exo.dash");
    }

    /* renamed from: c */
    public void m27804c(ParsingLoadable<Long> parsingLoadable, long j, long j2) {
        LoadEventInfo loadEventInfo = new LoadEventInfo(parsingLoadable.f19248a, parsingLoadable.f19249b, parsingLoadable.m25912f(), parsingLoadable.m25914d(), j, j2, parsingLoadable.m25915c());
        this.f17063m.mo25943a(parsingLoadable.f19248a);
        this.f17065o.m28147b(loadEventInfo, parsingLoadable.f19250c);
        m27811b(parsingLoadable.m25913e().longValue() - j);
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: h */
    public void mo12158h() {
        this.f17050G = false;
        this.f17074x = null;
        Loader loader = this.f17075y;
        if (loader != null) {
            loader.m25928f();
            this.f17075y = null;
        }
        this.f17051H = 0L;
        this.f17052I = 0L;
        this.f17049F = this.f17058h ? this.f17049F : null;
        this.f17047D = this.f17048E;
        this.f17044A = null;
        Handler handler = this.f17045B;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f17045B = null;
        }
        this.f17053J = -9223372036854775807L;
        this.f17054K = 0;
        this.f17055L = -9223372036854775807L;
        this.f17056M = 0;
        this.f17069s.clear();
        this.f17062l.release();
    }

    /* renamed from: i */
    public final long m27803i() {
        return Math.min((this.f17054K - 1) * 1000, (int) TbsReaderView.ReaderCallback.GET_BAR_ANIMATING);
    }

    /* renamed from: j */
    public /* synthetic */ void m27802j() {
        m27812a(false);
    }

    /* renamed from: k */
    public final void m27801k() {
        SntpClient.m25443a(this.f17075y, new SntpClient.InitializationCallback() { // from class: com.google.android.exoplayer2.source.dash.DashMediaSource.1
            @Override // com.google.android.exoplayer2.util.SntpClient.InitializationCallback
            /* renamed from: a */
            public void mo25431a() {
                DashMediaSource.this.m27811b(SntpClient.m25435e());
            }

            @Override // com.google.android.exoplayer2.util.SntpClient.InitializationCallback
            /* renamed from: a */
            public void mo25430a(IOException iOException) {
                DashMediaSource.this.m27813a(iOException);
            }
        });
    }

    /* renamed from: l */
    public void m27800l() {
        this.f17045B.removeCallbacks(this.f17071u);
        m27799m();
    }

    /* renamed from: m */
    public final void m27799m() {
        Uri uri;
        this.f17045B.removeCallbacks(this.f17070t);
        if (!this.f17075y.m25930d()) {
            if (this.f17075y.m25929e()) {
                this.f17050G = true;
                return;
            }
            synchronized (this.f17068r) {
                uri = this.f17047D;
            }
            this.f17050G = false;
            m27814a(new ParsingLoadable(this.f17074x, uri, 4, this.f17066p), this.f17067q, this.f17063m.mo25944a(4));
        }
    }

    public DashMediaSource(MediaItem mediaItem, @Nullable DashManifest dashManifest, @Nullable DataSource.Factory factory, @Nullable ParsingLoadable.Parser<? extends DashManifest> parser, DashChunkSource.Factory factory2, CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory, DrmSessionManager drmSessionManager, LoadErrorHandlingPolicy loadErrorHandlingPolicy, long j) {
        this.f17057g = mediaItem;
        this.f17046C = mediaItem.f13988d;
        MediaItem.PlaybackProperties playbackProperties = mediaItem.f13987c;
        Assertions.m25717a(playbackProperties);
        this.f17047D = playbackProperties.f14042a;
        this.f17048E = mediaItem.f13987c.f14042a;
        this.f17049F = dashManifest;
        this.f17059i = factory;
        this.f17066p = parser;
        this.f17060j = factory2;
        this.f17062l = drmSessionManager;
        this.f17063m = loadErrorHandlingPolicy;
        this.f17064n = j;
        this.f17061k = compositeSequenceableLoaderFactory;
        this.f17058h = dashManifest != null;
        this.f17065o = m28269b((MediaSource.MediaPeriodId) null);
        this.f17068r = new Object();
        this.f17069s = new SparseArray<>();
        this.f17072v = new DefaultPlayerEmsgCallback();
        this.f17055L = -9223372036854775807L;
        this.f17053J = -9223372036854775807L;
        if (this.f17058h) {
            Assertions.m25710b(true ^ dashManifest.f17156d);
            this.f17067q = null;
            this.f17070t = null;
            this.f17071u = null;
            this.f17073w = new LoaderErrorThrower.Dummy();
            return;
        }
        this.f17067q = new ManifestCallback();
        this.f17073w = new ManifestLoadErrorThrower();
        this.f17070t = new Runnable() { // from class: c.b.a.a.j.c.b
            @Override // java.lang.Runnable
            public final void run() {
                DashMediaSource.this.m27799m();
            }
        };
        this.f17071u = new Runnable() { // from class: c.b.a.a.j.c.a
            @Override // java.lang.Runnable
            public final void run() {
                DashMediaSource.this.m27802j();
            }
        };
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: b */
    public void mo12161b() throws IOException {
        this.f17073w.mo25917a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class ManifestCallback implements Loader.Callback<ParsingLoadable<DashManifest>> {
        public ManifestCallback() {
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo25429a(ParsingLoadable<DashManifest> parsingLoadable, long j, long j2) {
            DashMediaSource.this.m27806b(parsingLoadable, j, j2);
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo25427a(ParsingLoadable<DashManifest> parsingLoadable, long j, long j2, boolean z) {
            DashMediaSource.this.m27817a(parsingLoadable, j, j2);
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public Loader.LoadErrorAction mo25428a(ParsingLoadable<DashManifest> parsingLoadable, long j, long j2, IOException iOException, int i) {
            return DashMediaSource.this.m27815a(parsingLoadable, j, j2, iOException, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class UtcTimestampCallback implements Loader.Callback<ParsingLoadable<Long>> {
        public UtcTimestampCallback() {
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo25429a(ParsingLoadable<Long> parsingLoadable, long j, long j2) {
            DashMediaSource.this.m27804c(parsingLoadable, j, j2);
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo25427a(ParsingLoadable<Long> parsingLoadable, long j, long j2, boolean z) {
            DashMediaSource.this.m27817a(parsingLoadable, j, j2);
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public Loader.LoadErrorAction mo25428a(ParsingLoadable<Long> parsingLoadable, long j, long j2, IOException iOException, int i) {
            return DashMediaSource.this.m27816a(parsingLoadable, j, j2, iOException);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00c9  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m27806b(com.google.android.exoplayer2.upstream.ParsingLoadable<com.google.android.exoplayer2.source.dash.manifest.DashManifest> r19, long r20, long r22) {
        /*
            Method dump skipped, instructions count: 290
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.dash.DashMediaSource.m27806b(com.google.android.exoplayer2.upstream.ParsingLoadable, long, long):void");
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public MediaItem mo12168a() {
        return this.f17057g;
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: a */
    public void mo12162a(@Nullable TransferListener transferListener) {
        this.f17076z = transferListener;
        this.f17062l.prepare();
        if (this.f17058h) {
            m27812a(false);
            return;
        }
        this.f17074x = this.f17059i.createDataSource();
        this.f17075y = new Loader("DashMediaSource");
        this.f17045B = Util.m25365a();
        m27799m();
    }

    /* renamed from: c */
    public final void m27805c(long j) {
        this.f17045B.postDelayed(this.f17070t, j);
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public MediaPeriod mo12165a(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j) {
        int intValue = ((Integer) mediaPeriodId.f16640a).intValue() - this.f17056M;
        MediaSourceEventListener.EventDispatcher a = m28270a(mediaPeriodId, this.f17049F.m27728a(intValue).f17187b);
        DashMediaPeriod dashMediaPeriod = new DashMediaPeriod(this.f17056M + intValue, this.f17049F, intValue, this.f17060j, this.f17076z, this.f17062l, m28271a(mediaPeriodId), this.f17063m, a, this.f17053J, this.f17073w, allocator, this.f17061k, this.f17072v);
        this.f17069s.put(dashMediaPeriod.f17015c, dashMediaPeriod);
        return dashMediaPeriod;
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public void mo12166a(MediaPeriod mediaPeriod) {
        DashMediaPeriod dashMediaPeriod = (DashMediaPeriod) mediaPeriod;
        dashMediaPeriod.m27853a();
        this.f17069s.remove(dashMediaPeriod.f17015c);
    }

    /* renamed from: a */
    public void m27827a(long j) {
        long j2 = this.f17055L;
        if (j2 == -9223372036854775807L || j2 < j) {
            this.f17055L = j;
        }
    }

    /* renamed from: a */
    public Loader.LoadErrorAction m27815a(ParsingLoadable<DashManifest> parsingLoadable, long j, long j2, IOException iOException, int i) {
        Loader.LoadErrorAction loadErrorAction;
        LoadEventInfo loadEventInfo = new LoadEventInfo(parsingLoadable.f19248a, parsingLoadable.f19249b, parsingLoadable.m25912f(), parsingLoadable.m25914d(), j, j2, parsingLoadable.m25915c());
        long a = this.f17063m.mo25942a(new LoadErrorHandlingPolicy.LoadErrorInfo(loadEventInfo, new MediaLoadData(parsingLoadable.f19250c), iOException, i));
        if (a == -9223372036854775807L) {
            loadErrorAction = Loader.f19232d;
        } else {
            loadErrorAction = Loader.m25934a(false, a);
        }
        boolean z = !loadErrorAction.m25927a();
        this.f17065o.m28156a(loadEventInfo, parsingLoadable.f19250c, iOException, z);
        if (z) {
            this.f17063m.mo25943a(parsingLoadable.f19248a);
        }
        return loadErrorAction;
    }

    /* renamed from: a */
    public Loader.LoadErrorAction m27816a(ParsingLoadable<Long> parsingLoadable, long j, long j2, IOException iOException) {
        this.f17065o.m28156a(new LoadEventInfo(parsingLoadable.f19248a, parsingLoadable.f19249b, parsingLoadable.m25912f(), parsingLoadable.m25914d(), j, j2, parsingLoadable.m25915c()), parsingLoadable.f19250c, iOException, true);
        this.f17063m.mo25943a(parsingLoadable.f19248a);
        m27813a(iOException);
        return Loader.f19231c;
    }

    /* renamed from: b */
    public final void m27807b(UtcTimingElement utcTimingElement) {
        try {
            m27811b(Util.m25265h(utcTimingElement.f17240b) - this.f17052I);
        } catch (ParserException e) {
            m27813a(e);
        }
    }

    /* renamed from: b */
    public final void m27811b(long j) {
        this.f17053J = j;
        m27812a(true);
    }

    /* renamed from: a */
    public void m27817a(ParsingLoadable<?> parsingLoadable, long j, long j2) {
        LoadEventInfo loadEventInfo = new LoadEventInfo(parsingLoadable.f19248a, parsingLoadable.f19249b, parsingLoadable.m25912f(), parsingLoadable.m25914d(), j, j2, parsingLoadable.m25915c());
        this.f17063m.mo25943a(parsingLoadable.f19248a);
        this.f17065o.m28159a(loadEventInfo, parsingLoadable.f19250c);
    }

    /* renamed from: b */
    public static long m27808b(Period period, long j, long j2) {
        long a = C2980C.m30775a(period.f17187b);
        boolean a2 = m27821a(period);
        long j3 = a;
        for (int i = 0; i < period.f17188c.size(); i++) {
            AdaptationSet adaptationSet = period.f17188c.get(i);
            List<Representation> list = adaptationSet.f17149c;
            if ((!a2 || adaptationSet.f17148b != 3) && !list.isEmpty()) {
                DashSegmentIndex d = list.get(0).mo27648d();
                if (d == null || d.mo27624e(j, j2) == 0) {
                    return a;
                }
                j3 = Math.max(j3, d.mo27632a(d.mo27628b(j, j2)) + a);
            }
        }
        return j3;
    }

    /* renamed from: a */
    public final void m27819a(UtcTimingElement utcTimingElement) {
        String str = utcTimingElement.f17239a;
        if (Util.m25334a((Object) str, (Object) "urn:mpeg:dash:utc:direct:2014") || Util.m25334a((Object) str, (Object) "urn:mpeg:dash:utc:direct:2012")) {
            m27807b(utcTimingElement);
        } else if (Util.m25334a((Object) str, (Object) "urn:mpeg:dash:utc:http-iso:2014") || Util.m25334a((Object) str, (Object) "urn:mpeg:dash:utc:http-iso:2012")) {
            m27818a(utcTimingElement, new Iso8601Parser());
        } else if (Util.m25334a((Object) str, (Object) "urn:mpeg:dash:utc:http-xsdate:2014") || Util.m25334a((Object) str, (Object) "urn:mpeg:dash:utc:http-xsdate:2012")) {
            m27818a(utcTimingElement, new XsDateTimeParser());
        } else if (Util.m25334a((Object) str, (Object) "urn:mpeg:dash:utc:ntp:2014") || Util.m25334a((Object) str, (Object) "urn:mpeg:dash:utc:ntp:2012")) {
            m27801k();
        } else {
            m27813a(new IOException("Unsupported UTC timing scheme"));
        }
    }

    /* renamed from: b */
    public static boolean m27809b(Period period) {
        for (int i = 0; i < period.f17188c.size(); i++) {
            DashSegmentIndex d = period.f17188c.get(i).f17149c.get(0).mo27648d();
            if (d == null || d.mo27633a()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public final void m27818a(UtcTimingElement utcTimingElement, ParsingLoadable.Parser<Long> parser) {
        m27814a(new ParsingLoadable(this.f17074x, Uri.parse(utcTimingElement.f17240b), 5, parser), new UtcTimestampCallback(), 1);
    }

    /* renamed from: a */
    public final void m27813a(IOException iOException) {
        Log.m25599a("DashMediaSource", "Failed to resolve time offset.", iOException);
        m27812a(true);
    }

    /* renamed from: a */
    public final void m27812a(boolean z) {
        long j;
        long j2;
        Period period;
        for (int i = 0; i < this.f17069s.size(); i++) {
            int keyAt = this.f17069s.keyAt(i);
            if (keyAt >= this.f17056M) {
                this.f17069s.valueAt(i).m27845a(this.f17049F, keyAt - this.f17056M);
            }
        }
        Period a = this.f17049F.m27728a(0);
        int a2 = this.f17049F.m27729a() - 1;
        Period a3 = this.f17049F.m27728a(a2);
        long c = this.f17049F.m27725c(a2);
        long a4 = C2980C.m30775a(Util.m25360a(this.f17053J));
        long b = m27808b(a, this.f17049F.m27725c(0), a4);
        long a5 = m27820a(a3, c, a4);
        boolean z2 = this.f17049F.f17156d && !m27809b(a3);
        if (z2) {
            long j3 = this.f17049F.f17158f;
            if (j3 != -9223372036854775807L) {
                b = Math.max(b, a5 - C2980C.m30775a(j3));
            }
        }
        long j4 = a5 - b;
        DashManifest dashManifest = this.f17049F;
        if (dashManifest.f17156d) {
            Assertions.m25710b(dashManifest.f17153a != -9223372036854775807L);
            long a6 = (a4 - C2980C.m30775a(this.f17049F.f17153a)) - b;
            m27826a(a6, j4);
            long b2 = this.f17049F.f17153a + C2980C.m30773b(b);
            long a7 = a6 - C2980C.m30775a(this.f17046C.f14037c);
            long min = Math.min(5000000L, j4 / 2);
            if (a7 < min) {
                j2 = b2;
                j = min;
            } else {
                j2 = b2;
                j = a7;
            }
            period = a;
        } else {
            period = a;
            j2 = -9223372036854775807L;
            j = 0;
        }
        long a8 = b - C2980C.m30775a(period.f17187b);
        DashManifest dashManifest2 = this.f17049F;
        m28272a(new DashTimeline(dashManifest2.f17153a, j2, this.f17053J, this.f17056M, a8, j4, j, dashManifest2, this.f17057g, dashManifest2.f17156d ? this.f17046C : null));
        if (!this.f17058h) {
            this.f17045B.removeCallbacks(this.f17071u);
            if (z2) {
                this.f17045B.postDelayed(this.f17071u, m27822a(this.f17049F, Util.m25360a(this.f17053J)));
            }
            if (this.f17050G) {
                m27799m();
            } else if (z) {
                DashManifest dashManifest3 = this.f17049F;
                if (dashManifest3.f17156d) {
                    long j5 = dashManifest3.f17157e;
                    if (j5 != -9223372036854775807L) {
                        if (j5 == 0) {
                            j5 = 5000;
                        }
                        m27805c(Math.max(0L, (this.f17051H + j5) - SystemClock.elapsedRealtime()));
                    }
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0038, code lost:
        if (r5 != (-9223372036854775807L)) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006d, code lost:
        if (r5 != (-9223372036854775807L)) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x001b, code lost:
        if (r1 != (-9223372036854775807L)) goto L9;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m27826a(long r15, long r17) {
        /*
            Method dump skipped, instructions count: 222
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.dash.DashMediaSource.m27826a(long, long):void");
    }

    /* renamed from: a */
    public final <T> void m27814a(ParsingLoadable<T> parsingLoadable, Loader.Callback<ParsingLoadable<T>> callback, int i) {
        this.f17065o.m28142c(new LoadEventInfo(parsingLoadable.f19248a, parsingLoadable.f19249b, this.f17075y.m25939a(parsingLoadable, callback, i)), parsingLoadable.f19250c);
    }

    /* renamed from: a */
    public static long m27822a(DashManifest dashManifest, long j) {
        DashSegmentIndex d;
        int a = dashManifest.m27729a() - 1;
        Period a2 = dashManifest.m27728a(a);
        long a3 = C2980C.m30775a(a2.f17187b);
        long c = dashManifest.m27725c(a);
        long a4 = C2980C.m30775a(j);
        long a5 = C2980C.m30775a(dashManifest.f17153a);
        long a6 = C2980C.m30775a(5000L);
        for (int i = 0; i < a2.f17188c.size(); i++) {
            List<Representation> list = a2.f17188c.get(i).f17149c;
            if (!list.isEmpty() && (d = list.get(0).mo27648d()) != null) {
                long c2 = ((a5 + a3) + d.mo27626c(c, a4)) - a4;
                if (c2 < a6 - 100000 || (c2 > a6 && c2 < a6 + 100000)) {
                    a6 = c2;
                }
            }
        }
        return LongMath.m17234a(a6, 1000L, RoundingMode.CEILING);
    }

    /* renamed from: a */
    public static long m27820a(Period period, long j, long j2) {
        long a = C2980C.m30775a(period.f17187b);
        boolean a2 = m27821a(period);
        long j3 = Long.MAX_VALUE;
        for (int i = 0; i < period.f17188c.size(); i++) {
            AdaptationSet adaptationSet = period.f17188c.get(i);
            List<Representation> list = adaptationSet.f17149c;
            if ((!a2 || adaptationSet.f17148b != 3) && !list.isEmpty()) {
                DashSegmentIndex d = list.get(0).mo27648d();
                if (d == null) {
                    return a + j;
                }
                long e = d.mo27624e(j, j2);
                if (e == 0) {
                    return a;
                }
                long b = (d.mo27628b(j, j2) + e) - 1;
                j3 = Math.min(j3, d.mo27631a(b, j) + d.mo27632a(b) + a);
            }
        }
        return j3;
    }

    /* renamed from: a */
    public static boolean m27821a(Period period) {
        for (int i = 0; i < period.f17188c.size(); i++) {
            int i2 = period.f17188c.get(i).f17148b;
            if (i2 == 1 || i2 == 2) {
                return true;
            }
        }
        return false;
    }
}

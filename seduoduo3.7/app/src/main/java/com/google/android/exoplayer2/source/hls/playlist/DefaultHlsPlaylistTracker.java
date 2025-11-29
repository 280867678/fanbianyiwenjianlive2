package com.google.android.exoplayer2.source.hls.playlist;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2980C;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.source.MediaLoadData;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.source.hls.HlsDataSourceFactory;
import com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker;
import com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist;
import com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.upstream.ParsingLoadable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.Iterables;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import p013c.p017b.p018a.p019a.p040j.p044d.p045a.C0931b;

/* loaded from: classes.dex */
public final class DefaultHlsPlaylistTracker implements HlsPlaylistTracker, Loader.Callback<ParsingLoadable<HlsPlaylist>> {

    /* renamed from: a */
    public static final HlsPlaylistTracker.Factory f17460a = C0931b.f6831a;

    /* renamed from: b */
    public final HlsDataSourceFactory f17461b;

    /* renamed from: c */
    public final HlsPlaylistParserFactory f17462c;

    /* renamed from: d */
    public final LoadErrorHandlingPolicy f17463d;

    /* renamed from: e */
    public final HashMap<Uri, MediaPlaylistBundle> f17464e;

    /* renamed from: f */
    public final List<HlsPlaylistTracker.PlaylistEventListener> f17465f;

    /* renamed from: g */
    public final double f17466g;
    @Nullable

    /* renamed from: h */
    public MediaSourceEventListener.EventDispatcher f17467h;
    @Nullable

    /* renamed from: i */
    public Loader f17468i;
    @Nullable

    /* renamed from: j */
    public Handler f17469j;
    @Nullable

    /* renamed from: k */
    public HlsPlaylistTracker.PrimaryPlaylistListener f17470k;
    @Nullable

    /* renamed from: l */
    public HlsMasterPlaylist f17471l;
    @Nullable

    /* renamed from: m */
    public Uri f17472m;
    @Nullable

    /* renamed from: n */
    public HlsMediaPlaylist f17473n;

    /* renamed from: o */
    public boolean f17474o;

    /* renamed from: p */
    public long f17475p;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class MediaPlaylistBundle implements Loader.Callback<ParsingLoadable<HlsPlaylist>> {

        /* renamed from: a */
        public final Uri f17476a;

        /* renamed from: b */
        public final Loader f17477b = new Loader("DefaultHlsPlaylistTracker:MediaPlaylist");

        /* renamed from: c */
        public final DataSource f17478c;
        @Nullable

        /* renamed from: d */
        public HlsMediaPlaylist f17479d;

        /* renamed from: e */
        public long f17480e;

        /* renamed from: f */
        public long f17481f;

        /* renamed from: g */
        public long f17482g;

        /* renamed from: h */
        public long f17483h;

        /* renamed from: i */
        public boolean f17484i;
        @Nullable

        /* renamed from: j */
        public IOException f17485j;

        public MediaPlaylistBundle(Uri uri) {
            this.f17476a = uri;
            this.f17478c = DefaultHlsPlaylistTracker.this.f17461b.mo27582a(4);
        }

        /* renamed from: d */
        public void m27420d() {
            m27422c(this.f17476a);
        }

        /* renamed from: e */
        public void m27419e() throws IOException {
            this.f17477b.mo25917a();
            IOException iOException = this.f17485j;
            if (iOException != null) {
                throw iOException;
            }
        }

        /* renamed from: f */
        public void m27418f() {
            this.f17477b.m25928f();
        }

        @Nullable
        /* renamed from: b */
        public HlsMediaPlaylist m27426b() {
            return this.f17479d;
        }

        /* renamed from: c */
        public boolean m27423c() {
            int i;
            if (this.f17479d == null) {
                return false;
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long max = Math.max(30000L, C2980C.m30773b(this.f17479d.f17526u));
            HlsMediaPlaylist hlsMediaPlaylist = this.f17479d;
            return hlsMediaPlaylist.f17520o || (i = hlsMediaPlaylist.f17509d) == 2 || i == 1 || this.f17480e + max > elapsedRealtime;
        }

        /* renamed from: b */
        public final void m27425b(Uri uri) {
            ParsingLoadable parsingLoadable = new ParsingLoadable(this.f17478c, uri, 4, DefaultHlsPlaylistTracker.this.f17462c.mo12124a(DefaultHlsPlaylistTracker.this.f17471l, this.f17479d));
            DefaultHlsPlaylistTracker.this.f17467h.m28142c(new LoadEventInfo(parsingLoadable.f19248a, parsingLoadable.f19249b, this.f17477b.m25939a(parsingLoadable, this, DefaultHlsPlaylistTracker.this.f17463d.mo25944a(parsingLoadable.f19250c))), parsingLoadable.f19250c);
        }

        /* renamed from: c */
        public final void m27422c(final Uri uri) {
            this.f17483h = 0L;
            if (!this.f17484i && !this.f17477b.m25929e() && !this.f17477b.m25930d()) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (elapsedRealtime < this.f17482g) {
                    this.f17484i = true;
                    DefaultHlsPlaylistTracker.this.f17469j.postDelayed(new Runnable() { // from class: c.b.a.a.j.d.a.a
                        @Override // java.lang.Runnable
                        public final void run() {
                            DefaultHlsPlaylistTracker.MediaPlaylistBundle.this.m27434a(uri);
                        }
                    }, this.f17482g - elapsedRealtime);
                    return;
                }
                m27425b(uri);
            }
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo25429a(ParsingLoadable<HlsPlaylist> parsingLoadable, long j, long j2) {
            HlsPlaylist e = parsingLoadable.m25913e();
            LoadEventInfo loadEventInfo = new LoadEventInfo(parsingLoadable.f19248a, parsingLoadable.f19249b, parsingLoadable.m25912f(), parsingLoadable.m25914d(), j, j2, parsingLoadable.m25915c());
            if (e instanceof HlsMediaPlaylist) {
                m27430a((HlsMediaPlaylist) e, loadEventInfo);
                DefaultHlsPlaylistTracker.this.f17467h.m28147b(loadEventInfo, 4);
            } else {
                this.f17485j = new ParserException("Loaded playlist has unexpected type.");
                DefaultHlsPlaylistTracker.this.f17467h.m28156a(loadEventInfo, 4, this.f17485j, true);
            }
            DefaultHlsPlaylistTracker.this.f17463d.mo25943a(parsingLoadable.f19248a);
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo25427a(ParsingLoadable<HlsPlaylist> parsingLoadable, long j, long j2, boolean z) {
            LoadEventInfo loadEventInfo = new LoadEventInfo(parsingLoadable.f19248a, parsingLoadable.f19249b, parsingLoadable.m25912f(), parsingLoadable.m25914d(), j, j2, parsingLoadable.m25915c());
            DefaultHlsPlaylistTracker.this.f17463d.mo25943a(parsingLoadable.f19248a);
            DefaultHlsPlaylistTracker.this.f17467h.m28159a(loadEventInfo, 4);
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public Loader.LoadErrorAction mo25428a(ParsingLoadable<HlsPlaylist> parsingLoadable, long j, long j2, IOException iOException, int i) {
            Loader.LoadErrorAction loadErrorAction;
            LoadEventInfo loadEventInfo = new LoadEventInfo(parsingLoadable.f19248a, parsingLoadable.f19249b, parsingLoadable.m25912f(), parsingLoadable.m25914d(), j, j2, parsingLoadable.m25915c());
            boolean z = iOException instanceof HlsPlaylistParser.DeltaUpdateException;
            if ((parsingLoadable.m25912f().getQueryParameter("_HLS_msn") != null) || z) {
                int i2 = Integer.MAX_VALUE;
                if (iOException instanceof HttpDataSource.InvalidResponseCodeException) {
                    i2 = ((HttpDataSource.InvalidResponseCodeException) iOException).f19217c;
                }
                if (z || i2 == 400 || i2 == 503) {
                    this.f17482g = SystemClock.elapsedRealtime();
                    m27420d();
                    MediaSourceEventListener.EventDispatcher eventDispatcher = DefaultHlsPlaylistTracker.this.f17467h;
                    Util.m25335a(eventDispatcher);
                    eventDispatcher.m28156a(loadEventInfo, parsingLoadable.f19250c, iOException, true);
                    return Loader.f19231c;
                }
            }
            LoadErrorHandlingPolicy.LoadErrorInfo loadErrorInfo = new LoadErrorHandlingPolicy.LoadErrorInfo(loadEventInfo, new MediaLoadData(parsingLoadable.f19250c), iOException, i);
            long b = DefaultHlsPlaylistTracker.this.f17463d.mo25941b(loadErrorInfo);
            boolean z2 = b != -9223372036854775807L;
            boolean z3 = DefaultHlsPlaylistTracker.this.m27462a(this.f17476a, b) || !z2;
            if (z2) {
                z3 |= m27435a(b);
            }
            if (z3) {
                long a = DefaultHlsPlaylistTracker.this.f17463d.mo25942a(loadErrorInfo);
                if (a != -9223372036854775807L) {
                    loadErrorAction = Loader.m25934a(false, a);
                } else {
                    loadErrorAction = Loader.f19232d;
                }
            } else {
                loadErrorAction = Loader.f19231c;
            }
            boolean z4 = !loadErrorAction.m25927a();
            DefaultHlsPlaylistTracker.this.f17467h.m28156a(loadEventInfo, parsingLoadable.f19250c, iOException, z4);
            if (z4) {
                DefaultHlsPlaylistTracker.this.f17463d.mo25943a(parsingLoadable.f19248a);
            }
            return loadErrorAction;
        }

        /* renamed from: a */
        public /* synthetic */ void m27434a(Uri uri) {
            this.f17484i = false;
            m27425b(uri);
        }

        /* renamed from: a */
        public final void m27430a(HlsMediaPlaylist hlsMediaPlaylist, LoadEventInfo loadEventInfo) {
            HlsMediaPlaylist hlsMediaPlaylist2 = this.f17479d;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            this.f17480e = elapsedRealtime;
            this.f17479d = DefaultHlsPlaylistTracker.this.m27450b(hlsMediaPlaylist2, hlsMediaPlaylist);
            HlsMediaPlaylist hlsMediaPlaylist3 = this.f17479d;
            boolean z = true;
            if (hlsMediaPlaylist3 != hlsMediaPlaylist2) {
                this.f17485j = null;
                this.f17481f = elapsedRealtime;
                DefaultHlsPlaylistTracker.this.m27461a(this.f17476a, hlsMediaPlaylist3);
            } else if (!hlsMediaPlaylist3.f17520o) {
                HlsMediaPlaylist hlsMediaPlaylist4 = this.f17479d;
                if (hlsMediaPlaylist.f17516k + hlsMediaPlaylist.f17523r.size() < hlsMediaPlaylist4.f17516k) {
                    this.f17485j = new HlsPlaylistTracker.PlaylistResetException(this.f17476a);
                    DefaultHlsPlaylistTracker.this.m27462a(this.f17476a, -9223372036854775807L);
                } else if (elapsedRealtime - this.f17481f > C2980C.m30773b(hlsMediaPlaylist4.f17518m) * DefaultHlsPlaylistTracker.this.f17466g) {
                    this.f17485j = new HlsPlaylistTracker.PlaylistStuckException(this.f17476a);
                    long b = DefaultHlsPlaylistTracker.this.f17463d.mo25941b(new LoadErrorHandlingPolicy.LoadErrorInfo(loadEventInfo, new MediaLoadData(4), this.f17485j, 1));
                    DefaultHlsPlaylistTracker.this.m27462a(this.f17476a, b);
                    if (b != -9223372036854775807L) {
                        m27435a(b);
                    }
                }
            }
            long j = 0;
            HlsMediaPlaylist hlsMediaPlaylist5 = this.f17479d;
            if (!hlsMediaPlaylist5.f17527v.f17550e) {
                if (hlsMediaPlaylist5 != hlsMediaPlaylist2) {
                    j = hlsMediaPlaylist5.f17518m;
                } else {
                    j = hlsMediaPlaylist5.f17518m / 2;
                }
            }
            this.f17482g = elapsedRealtime + C2980C.m30773b(j);
            if (this.f17479d.f17519n == -9223372036854775807L && !this.f17476a.equals(DefaultHlsPlaylistTracker.this.f17472m)) {
                z = false;
            }
            if (z && !this.f17479d.f17520o) {
                m27422c(m27436a());
            }
        }

        /* renamed from: a */
        public final Uri m27436a() {
            HlsMediaPlaylist hlsMediaPlaylist = this.f17479d;
            if (hlsMediaPlaylist != null) {
                HlsMediaPlaylist.ServerControl serverControl = hlsMediaPlaylist.f17527v;
                if (serverControl.f17546a != -9223372036854775807L || serverControl.f17550e) {
                    Uri.Builder buildUpon = this.f17476a.buildUpon();
                    HlsMediaPlaylist hlsMediaPlaylist2 = this.f17479d;
                    if (hlsMediaPlaylist2.f17527v.f17550e) {
                        buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(hlsMediaPlaylist2.f17516k + hlsMediaPlaylist2.f17523r.size()));
                        HlsMediaPlaylist hlsMediaPlaylist3 = this.f17479d;
                        if (hlsMediaPlaylist3.f17519n != -9223372036854775807L) {
                            List<HlsMediaPlaylist.Part> list = hlsMediaPlaylist3.f17524s;
                            int size = list.size();
                            if (!list.isEmpty() && ((HlsMediaPlaylist.Part) Iterables.m18298b(list)).f17529m) {
                                size--;
                            }
                            buildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                        }
                    }
                    HlsMediaPlaylist.ServerControl serverControl2 = this.f17479d.f17527v;
                    if (serverControl2.f17546a != -9223372036854775807L) {
                        buildUpon.appendQueryParameter("_HLS_skip", serverControl2.f17547b ? "v2" : "YES");
                    }
                    return buildUpon.build();
                }
            }
            return this.f17476a;
        }

        /* renamed from: a */
        public final boolean m27435a(long j) {
            this.f17483h = SystemClock.elapsedRealtime() + j;
            return this.f17476a.equals(DefaultHlsPlaylistTracker.this.f17472m) && !DefaultHlsPlaylistTracker.this.m27444e();
        }
    }

    public DefaultHlsPlaylistTracker(HlsDataSourceFactory hlsDataSourceFactory, LoadErrorHandlingPolicy loadErrorHandlingPolicy, HlsPlaylistParserFactory hlsPlaylistParserFactory) {
        this(hlsDataSourceFactory, loadErrorHandlingPolicy, hlsPlaylistParserFactory, 3.5d);
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public void stop() {
        this.f17472m = null;
        this.f17473n = null;
        this.f17471l = null;
        this.f17475p = -9223372036854775807L;
        this.f17468i.m25928f();
        this.f17468i = null;
        for (MediaPlaylistBundle mediaPlaylistBundle : this.f17464e.values()) {
            mediaPlaylistBundle.m27418f();
        }
        this.f17469j.removeCallbacksAndMessages(null);
        this.f17469j = null;
        this.f17464e.clear();
    }

    public DefaultHlsPlaylistTracker(HlsDataSourceFactory hlsDataSourceFactory, LoadErrorHandlingPolicy loadErrorHandlingPolicy, HlsPlaylistParserFactory hlsPlaylistParserFactory, double d) {
        this.f17461b = hlsDataSourceFactory;
        this.f17462c = hlsPlaylistParserFactory;
        this.f17463d = loadErrorHandlingPolicy;
        this.f17466g = d;
        this.f17465f = new ArrayList();
        this.f17464e = new HashMap<>();
        this.f17475p = -9223372036854775807L;
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    /* renamed from: b */
    public void mo27369b(HlsPlaylistTracker.PlaylistEventListener playlistEventListener) {
        Assertions.m25717a(playlistEventListener);
        this.f17465f.add(playlistEventListener);
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    /* renamed from: c */
    public boolean mo27367c(Uri uri) {
        return this.f17464e.get(uri).m27423c();
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    /* renamed from: d */
    public void mo27366d() throws IOException {
        Loader loader = this.f17468i;
        if (loader != null) {
            loader.mo25917a();
        }
        Uri uri = this.f17472m;
        if (uri != null) {
            mo27375a(uri);
        }
    }

    /* renamed from: e */
    public final boolean m27444e() {
        List<HlsMasterPlaylist.Variant> list = this.f17471l.f17490f;
        int size = list.size();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i = 0; i < size; i++) {
            MediaPlaylistBundle mediaPlaylistBundle = this.f17464e.get(list.get(i).f17503a);
            Assertions.m25717a(mediaPlaylistBundle);
            MediaPlaylistBundle mediaPlaylistBundle2 = mediaPlaylistBundle;
            if (elapsedRealtime > mediaPlaylistBundle2.f17483h) {
                this.f17472m = mediaPlaylistBundle2.f17476a;
                mediaPlaylistBundle2.m27422c(m27447d(this.f17472m));
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public final void m27441f(Uri uri) {
        if (!uri.equals(this.f17472m) && m27443e(uri)) {
            HlsMediaPlaylist hlsMediaPlaylist = this.f17473n;
            if (hlsMediaPlaylist == null || !hlsMediaPlaylist.f17520o) {
                this.f17472m = uri;
                MediaPlaylistBundle mediaPlaylistBundle = this.f17464e.get(this.f17472m);
                HlsMediaPlaylist hlsMediaPlaylist2 = mediaPlaylistBundle.f17479d;
                if (hlsMediaPlaylist2 == null || !hlsMediaPlaylist2.f17520o) {
                    mediaPlaylistBundle.m27422c(m27447d(uri));
                    return;
                }
                this.f17473n = hlsMediaPlaylist2;
                this.f17470k.mo12164a(hlsMediaPlaylist2);
            }
        }
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    /* renamed from: c */
    public boolean mo27368c() {
        return this.f17474o;
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    @Nullable
    /* renamed from: b */
    public HlsMasterPlaylist mo27371b() {
        return this.f17471l;
    }

    /* renamed from: c */
    public final int m27448c(@Nullable HlsMediaPlaylist hlsMediaPlaylist, HlsMediaPlaylist hlsMediaPlaylist2) {
        HlsMediaPlaylist.Segment a;
        if (hlsMediaPlaylist2.f17514i) {
            return hlsMediaPlaylist2.f17515j;
        }
        HlsMediaPlaylist hlsMediaPlaylist3 = this.f17473n;
        int i = hlsMediaPlaylist3 != null ? hlsMediaPlaylist3.f17515j : 0;
        return (hlsMediaPlaylist == null || (a = m27456a(hlsMediaPlaylist, hlsMediaPlaylist2)) == null) ? i : (hlsMediaPlaylist.f17515j + a.f17538d) - hlsMediaPlaylist2.f17523r.get(0).f17538d;
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    /* renamed from: b */
    public void mo27370b(Uri uri) {
        this.f17464e.get(uri).m27420d();
    }

    /* renamed from: b */
    public final HlsMediaPlaylist m27450b(@Nullable HlsMediaPlaylist hlsMediaPlaylist, HlsMediaPlaylist hlsMediaPlaylist2) {
        if (!hlsMediaPlaylist2.m27409a(hlsMediaPlaylist)) {
            return hlsMediaPlaylist2.f17520o ? hlsMediaPlaylist.m27411a() : hlsMediaPlaylist;
        }
        return hlsMediaPlaylist2.m27410a(m27445d(hlsMediaPlaylist, hlsMediaPlaylist2), m27448c(hlsMediaPlaylist, hlsMediaPlaylist2));
    }

    /* renamed from: d */
    public final Uri m27447d(Uri uri) {
        HlsMediaPlaylist.RenditionReport renditionReport;
        HlsMediaPlaylist hlsMediaPlaylist = this.f17473n;
        if (hlsMediaPlaylist == null || !hlsMediaPlaylist.f17527v.f17550e || (renditionReport = hlsMediaPlaylist.f17525t.get(uri)) == null) {
            return uri;
        }
        Uri.Builder buildUpon = uri.buildUpon();
        buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(renditionReport.f17531b));
        int i = renditionReport.f17532c;
        if (i != -1) {
            buildUpon.appendQueryParameter("_HLS_part", String.valueOf(i));
        }
        return buildUpon.build();
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    /* renamed from: a */
    public void mo27374a(Uri uri, MediaSourceEventListener.EventDispatcher eventDispatcher, HlsPlaylistTracker.PrimaryPlaylistListener primaryPlaylistListener) {
        this.f17469j = Util.m25365a();
        this.f17467h = eventDispatcher;
        this.f17470k = primaryPlaylistListener;
        ParsingLoadable parsingLoadable = new ParsingLoadable(this.f17461b.mo27582a(4), uri, 4, this.f17462c.mo12125a());
        Assertions.m25710b(this.f17468i == null);
        this.f17468i = new Loader("DefaultHlsPlaylistTracker:MasterPlaylist");
        eventDispatcher.m28142c(new LoadEventInfo(parsingLoadable.f19248a, parsingLoadable.f19249b, this.f17468i.m25939a(parsingLoadable, this, this.f17463d.mo25944a(parsingLoadable.f19250c))), parsingLoadable.f19250c);
    }

    /* renamed from: e */
    public final boolean m27443e(Uri uri) {
        List<HlsMasterPlaylist.Variant> list = this.f17471l.f17490f;
        for (int i = 0; i < list.size(); i++) {
            if (uri.equals(list.get(i).f17503a)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: d */
    public final long m27445d(@Nullable HlsMediaPlaylist hlsMediaPlaylist, HlsMediaPlaylist hlsMediaPlaylist2) {
        if (hlsMediaPlaylist2.f17521p) {
            return hlsMediaPlaylist2.f17513h;
        }
        HlsMediaPlaylist hlsMediaPlaylist3 = this.f17473n;
        long j = hlsMediaPlaylist3 != null ? hlsMediaPlaylist3.f17513h : 0L;
        if (hlsMediaPlaylist == null) {
            return j;
        }
        int size = hlsMediaPlaylist.f17523r.size();
        HlsMediaPlaylist.Segment a = m27456a(hlsMediaPlaylist, hlsMediaPlaylist2);
        if (a != null) {
            return hlsMediaPlaylist.f17513h + a.f17539e;
        }
        return ((long) size) == hlsMediaPlaylist2.f17516k - hlsMediaPlaylist.f17516k ? hlsMediaPlaylist.m27408b() : j;
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    /* renamed from: a */
    public void mo27372a(HlsPlaylistTracker.PlaylistEventListener playlistEventListener) {
        this.f17465f.remove(playlistEventListener);
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    @Nullable
    /* renamed from: a */
    public HlsMediaPlaylist mo27373a(Uri uri, boolean z) {
        HlsMediaPlaylist b = this.f17464e.get(uri).m27426b();
        if (b != null && z) {
            m27441f(uri);
        }
        return b;
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    /* renamed from: a */
    public long mo27376a() {
        return this.f17475p;
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    /* renamed from: a */
    public void mo27375a(Uri uri) throws IOException {
        this.f17464e.get(uri).m27419e();
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo25429a(ParsingLoadable<HlsPlaylist> parsingLoadable, long j, long j2) {
        HlsMasterPlaylist hlsMasterPlaylist;
        HlsPlaylist e = parsingLoadable.m25913e();
        boolean z = e instanceof HlsMediaPlaylist;
        if (z) {
            hlsMasterPlaylist = HlsMasterPlaylist.m27417a(e.f17551a);
        } else {
            hlsMasterPlaylist = (HlsMasterPlaylist) e;
        }
        this.f17471l = hlsMasterPlaylist;
        this.f17472m = hlsMasterPlaylist.f17490f.get(0).f17503a;
        m27452a(hlsMasterPlaylist.f17489e);
        LoadEventInfo loadEventInfo = new LoadEventInfo(parsingLoadable.f19248a, parsingLoadable.f19249b, parsingLoadable.m25912f(), parsingLoadable.m25914d(), j, j2, parsingLoadable.m25915c());
        MediaPlaylistBundle mediaPlaylistBundle = this.f17464e.get(this.f17472m);
        if (z) {
            mediaPlaylistBundle.m27430a((HlsMediaPlaylist) e, loadEventInfo);
        } else {
            mediaPlaylistBundle.m27420d();
        }
        this.f17463d.mo25943a(parsingLoadable.f19248a);
        this.f17467h.m28147b(loadEventInfo, 4);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo25427a(ParsingLoadable<HlsPlaylist> parsingLoadable, long j, long j2, boolean z) {
        LoadEventInfo loadEventInfo = new LoadEventInfo(parsingLoadable.f19248a, parsingLoadable.f19249b, parsingLoadable.m25912f(), parsingLoadable.m25914d(), j, j2, parsingLoadable.m25915c());
        this.f17463d.mo25943a(parsingLoadable.f19248a);
        this.f17467h.m28159a(loadEventInfo, 4);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Loader.LoadErrorAction mo25428a(ParsingLoadable<HlsPlaylist> parsingLoadable, long j, long j2, IOException iOException, int i) {
        LoadEventInfo loadEventInfo = new LoadEventInfo(parsingLoadable.f19248a, parsingLoadable.f19249b, parsingLoadable.m25912f(), parsingLoadable.m25914d(), j, j2, parsingLoadable.m25915c());
        long a = this.f17463d.mo25942a(new LoadErrorHandlingPolicy.LoadErrorInfo(loadEventInfo, new MediaLoadData(parsingLoadable.f19250c), iOException, i));
        boolean z = a == -9223372036854775807L;
        this.f17467h.m28156a(loadEventInfo, parsingLoadable.f19250c, iOException, z);
        if (z) {
            this.f17463d.mo25943a(parsingLoadable.f19248a);
        }
        if (z) {
            return Loader.f19232d;
        }
        return Loader.m25934a(false, a);
    }

    /* renamed from: a */
    public final void m27452a(List<Uri> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Uri uri = list.get(i);
            this.f17464e.put(uri, new MediaPlaylistBundle(uri));
        }
    }

    /* renamed from: a */
    public final void m27461a(Uri uri, HlsMediaPlaylist hlsMediaPlaylist) {
        if (uri.equals(this.f17472m)) {
            if (this.f17473n == null) {
                this.f17474o = !hlsMediaPlaylist.f17520o;
                this.f17475p = hlsMediaPlaylist.f17513h;
            }
            this.f17473n = hlsMediaPlaylist;
            this.f17470k.mo12164a(hlsMediaPlaylist);
        }
        int size = this.f17465f.size();
        for (int i = 0; i < size; i++) {
            this.f17465f.get(i).mo27364a();
        }
    }

    /* renamed from: a */
    public final boolean m27462a(Uri uri, long j) {
        int size = this.f17465f.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            z |= !this.f17465f.get(i).mo27363a(uri, j);
        }
        return z;
    }

    /* renamed from: a */
    public static HlsMediaPlaylist.Segment m27456a(HlsMediaPlaylist hlsMediaPlaylist, HlsMediaPlaylist hlsMediaPlaylist2) {
        int i = (int) (hlsMediaPlaylist2.f17516k - hlsMediaPlaylist.f17516k);
        List<HlsMediaPlaylist.Segment> list = hlsMediaPlaylist.f17523r;
        if (i < list.size()) {
            return list.get(i);
        }
        return null;
    }
}

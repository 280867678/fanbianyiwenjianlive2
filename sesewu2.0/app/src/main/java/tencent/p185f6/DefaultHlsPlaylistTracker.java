package tencent.p185f6;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import com.umeng.commonsdk.proguard.UMSysLocationCache;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import tencent.p153e6.HlsDataSourceFactory;
import tencent.p185f6.DefaultHlsPlaylistTracker;
import tencent.p185f6.HlsMasterPlaylist;
import tencent.p185f6.HlsMediaPlaylist;
import tencent.p185f6.HlsPlaylistParser;
import tencent.p185f6.HlsPlaylistTracker;
import tencent.p583s1.outline;
import tencent.p679v4.C;
import tencent.p679v4.Format;
import tencent.p679v4.ParserException;
import tencent.p681v6.C5817h0;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p712w6.AbstractC6127k;
import tencent.p712w6.DataSpec;
import tencent.p712w6.DefaultLoadErrorHandlingPolicy;
import tencent.p712w6.HttpDataSource;
import tencent.p712w6.LoadErrorHandlingPolicy;
import tencent.p712w6.Loader;
import tencent.p712w6.ParsingLoadable;
import tencent.p712w6.StatsDataSource;
import tencent.p774y6.C6958m0;
import tencent.p804z5.LoadEventInfo;
import tencent.p804z5.MediaSourceEventListener;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: tencent.f6.d */
/* loaded from: classes.dex */
public final class DefaultHlsPlaylistTracker implements HlsPlaylistTracker, Loader.AbstractC6143b<ParsingLoadable<HlsPlaylist>> {

    /* renamed from: p */
    public static final /* synthetic */ int f8794p = 0;

    /* renamed from: a */
    public final HlsDataSourceFactory f8795a;

    /* renamed from: b */
    public final HlsPlaylistParserFactory f8796b;

    /* renamed from: c */
    public final LoadErrorHandlingPolicy f8797c;

    /* renamed from: g */
    public MediaSourceEventListener.C7138a f8801g;

    /* renamed from: h */
    public Loader f8802h;

    /* renamed from: i */
    public Handler f8803i;

    /* renamed from: j */
    public HlsPlaylistTracker.AbstractC1861e f8804j;

    /* renamed from: k */
    public HlsMasterPlaylist f8805k;

    /* renamed from: l */
    public Uri f8806l;

    /* renamed from: m */
    public HlsMediaPlaylist f8807m;

    /* renamed from: n */
    public boolean f8808n;

    /* renamed from: f */
    public final double f8800f = 3.5d;

    /* renamed from: e */
    public final List<HlsPlaylistTracker.AbstractC1858b> f8799e = new ArrayList();

    /* renamed from: d */
    public final HashMap<Uri, C1846a> f8798d = new HashMap<>();

    /* renamed from: o */
    public long f8809o = -9223372036854775807L;

    /* compiled from: DefaultHlsPlaylistTracker.java */
    /* renamed from: tencent.f6.d$a */
    /* loaded from: classes.dex */
    public final class C1846a implements Loader.AbstractC6143b<ParsingLoadable<HlsPlaylist>> {

        /* renamed from: a */
        public final Uri f8810a;

        /* renamed from: b */
        public final Loader f8811b = new Loader("DefaultHlsPlaylistTracker:MediaPlaylist");

        /* renamed from: c */
        public final AbstractC6127k f8812c;

        /* renamed from: d */
        public HlsMediaPlaylist f8813d;

        /* renamed from: e */
        public long f8814e;

        /* renamed from: f */
        public long f8815f;

        /* renamed from: g */
        public long f8816g;

        /* renamed from: h */
        public long f8817h;

        /* renamed from: i */
        public boolean f8818i;

        /* renamed from: j */
        public IOException f8819j;

        public C1846a(Uri uri) {
            this.f8810a = uri;
            this.f8812c = DefaultHlsPlaylistTracker.this.f8795a.mo8930a(4);
        }

        /* renamed from: a */
        public final boolean m8714a(long j) {
            boolean z;
            this.f8817h = SystemClock.elapsedRealtime() + j;
            if (this.f8810a.equals(DefaultHlsPlaylistTracker.this.f8806l)) {
                DefaultHlsPlaylistTracker dVar = DefaultHlsPlaylistTracker.this;
                List<HlsMasterPlaylist.C1848b> list = dVar.f8805k.f8824e;
                int size = list.size();
                long elapsedRealtime = SystemClock.elapsedRealtime();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        z = false;
                        break;
                    }
                    C1846a aVar = dVar.f8798d.get(list.get(i).f8836a);
                    Objects.requireNonNull(aVar);
                    if (elapsedRealtime > aVar.f8817h) {
                        Uri uri = aVar.f8810a;
                        dVar.f8806l = uri;
                        aVar.m8712c(dVar.m8720d(uri));
                        z = true;
                        break;
                    }
                    i++;
                }
                if (!z) {
                    return true;
                }
            }
            return false;
        }

        /* renamed from: b */
        public final void m8713b(Uri uri) {
            DefaultHlsPlaylistTracker dVar = DefaultHlsPlaylistTracker.this;
            ParsingLoadable zVar = new ParsingLoadable(this.f8812c, uri, 4, dVar.f8796b.mo3041a(dVar.f8805k, this.f8813d));
            DefaultHlsPlaylistTracker.this.f8801g.m344m(new LoadEventInfo(zVar.f23569a, zVar.f23570b, this.f8811b.m1847h(zVar, this, ((DefaultLoadErrorHandlingPolicy) DefaultHlsPlaylistTracker.this.f8797c).m1860a(zVar.f23571c))), zVar.f23571c);
        }

        /* renamed from: c */
        public final void m8712c(final Uri uri) {
            this.f8817h = 0L;
            if (!this.f8818i && !this.f8811b.m1850e() && !this.f8811b.m1851d()) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long j = this.f8816g;
                if (elapsedRealtime < j) {
                    this.f8818i = true;
                    DefaultHlsPlaylistTracker.this.f8803i.postDelayed(new Runnable() { // from class: tencent.f6.a
                        @Override // java.lang.Runnable
                        public final void run() {
                            DefaultHlsPlaylistTracker.C1846a aVar = DefaultHlsPlaylistTracker.C1846a.this;
                            Uri uri2 = uri;
                            aVar.f8818i = false;
                            aVar.m8713b(uri2);
                        }
                    }, j - elapsedRealtime);
                    return;
                }
                m8713b(uri);
            }
        }

        /* renamed from: d */
        public final void m8711d(HlsMediaPlaylist gVar, LoadEventInfo xVar) {
            HlsMediaPlaylist gVar2;
            long j;
            Uri uri;
            HlsMediaPlaylist gVar3;
            int i;
            long j2;
            int i2;
            HlsMediaPlaylist.C1852d b;
            int i3;
            int size;
            int size2;
            int size3;
            HlsMediaPlaylist gVar4 = this.f8813d;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            this.f8814e = elapsedRealtime;
            DefaultHlsPlaylistTracker dVar = DefaultHlsPlaylistTracker.this;
            int i4 = DefaultHlsPlaylistTracker.f8794p;
            Objects.requireNonNull(dVar);
            Objects.requireNonNull(gVar);
            boolean z = true;
            if (!(gVar4 == null || gVar.f8849k > gVar4.f8849k || (i3 >= 0 && ((size = gVar.f8856r.size() - gVar4.f8856r.size()) == 0 ? (size2 = gVar.f8857s.size()) > (size3 = gVar4.f8857s.size()) || (size2 == size3 && gVar.f8853o && !gVar4.f8853o) : size > 0)))) {
                gVar2 = (!gVar.f8853o || gVar4.f8853o) ? gVar4 : new HlsMediaPlaylist(gVar4.f8842d, gVar4.f8883a, gVar4.f8884b, gVar4.f8843e, gVar4.f8845g, gVar4.f8846h, gVar4.f8847i, gVar4.f8848j, gVar4.f8849k, gVar4.f8850l, gVar4.f8851m, gVar4.f8852n, gVar4.f8885c, true, gVar4.f8854p, gVar4.f8855q, gVar4.f8856r, gVar4.f8857s, gVar4.f8860v, gVar4.f8858t);
            } else {
                if (gVar.f8854p) {
                    j2 = gVar.f8846h;
                } else {
                    HlsMediaPlaylist gVar5 = dVar.f8807m;
                    j2 = gVar5 != null ? gVar5.f8846h : 0L;
                    if (gVar4 != null) {
                        int size4 = gVar4.f8856r.size();
                        HlsMediaPlaylist.C1852d b2 = DefaultHlsPlaylistTracker.m8722b(gVar4, gVar);
                        if (b2 != null) {
                            j2 = gVar4.f8846h + b2.f8871e;
                        } else if (size4 == gVar.f8849k - gVar4.f8849k) {
                            j2 = gVar4.m8707b();
                        }
                    }
                }
                long j3 = j2;
                if (gVar.f8847i) {
                    i2 = gVar.f8848j;
                } else {
                    HlsMediaPlaylist gVar6 = dVar.f8807m;
                    i2 = gVar6 != null ? gVar6.f8848j : 0;
                    if (!(gVar4 == null || (b = DefaultHlsPlaylistTracker.m8722b(gVar4, gVar)) == null)) {
                        i2 = (gVar4.f8848j + b.f8870d) - gVar.f8856r.get(0).f8870d;
                    }
                }
                gVar2 = new HlsMediaPlaylist(gVar.f8842d, gVar.f8883a, gVar.f8884b, gVar.f8843e, gVar.f8845g, j3, true, i2, gVar.f8849k, gVar.f8850l, gVar.f8851m, gVar.f8852n, gVar.f8885c, gVar.f8853o, gVar.f8854p, gVar.f8855q, gVar.f8856r, gVar.f8857s, gVar.f8860v, gVar.f8858t);
            }
            this.f8813d = gVar2;
            if (gVar2 != gVar4) {
                this.f8819j = null;
                this.f8815f = elapsedRealtime;
                DefaultHlsPlaylistTracker dVar2 = DefaultHlsPlaylistTracker.this;
                if (this.f8810a.equals(dVar2.f8806l)) {
                    if (dVar2.f8807m == null) {
                        dVar2.f8808n = !gVar2.f8853o;
                        dVar2.f8809o = gVar2.f8846h;
                    }
                    dVar2.f8807m = gVar2;
                    dVar2.f8804j.mo3039l(gVar2);
                }
                int size5 = dVar2.f8799e.size();
                for (int i5 = 0; i5 < size5; i5++) {
                    dVar2.f8799e.get(i5).mo8685a();
                }
            } else if (!gVar2.f8853o) {
                if (gVar.f8849k + gVar.f8856r.size() < this.f8813d.f8849k) {
                    this.f8819j = new HlsPlaylistTracker.C1859c(this.f8810a);
                    DefaultHlsPlaylistTracker.m8723a(DefaultHlsPlaylistTracker.this, this.f8810a, -9223372036854775807L);
                } else if (elapsedRealtime - this.f8815f > C.m2787c(gVar3.f8851m) * DefaultHlsPlaylistTracker.this.f8800f) {
                    HlsPlaylistTracker.C1860d dVar3 = new HlsPlaylistTracker.C1860d(this.f8810a);
                    this.f8819j = dVar3;
                    DefaultHlsPlaylistTracker dVar4 = DefaultHlsPlaylistTracker.this;
                    DefaultLoadErrorHandlingPolicy rVar = (DefaultLoadErrorHandlingPolicy) dVar4.f8797c;
                    long j4 = (!(dVar3 instanceof HttpDataSource.C6140f) || !((i = ((HttpDataSource.C6140f) dVar3).responseCode) == 403 || i == 404 || i == 410 || i == 416 || i == 500 || i == 503)) ? -9223372036854775807L : 60000L;
                    DefaultHlsPlaylistTracker.m8723a(dVar4, this.f8810a, j4);
                    if (j4 != -9223372036854775807L) {
                        m8714a(j4);
                    }
                }
            }
            HlsMediaPlaylist gVar7 = this.f8813d;
            if (gVar7.f8860v.f8882e) {
                j = 0;
            } else if (gVar7 != gVar4) {
                j = gVar7.f8851m;
            } else {
                j = gVar7.f8851m / 2;
            }
            this.f8816g = C.m2787c(j) + elapsedRealtime;
            if (this.f8813d.f8852n == -9223372036854775807L && !this.f8810a.equals(DefaultHlsPlaylistTracker.this.f8806l)) {
                z = false;
            }
            if (z) {
                HlsMediaPlaylist gVar8 = this.f8813d;
                if (!gVar8.f8853o) {
                    HlsMediaPlaylist.C1854f fVar = gVar8.f8860v;
                    if (fVar.f8878a != -9223372036854775807L || fVar.f8882e) {
                        Uri.Builder buildUpon = this.f8810a.buildUpon();
                        HlsMediaPlaylist gVar9 = this.f8813d;
                        if (gVar9.f8860v.f8882e) {
                            buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(gVar9.f8849k + gVar9.f8856r.size()));
                            HlsMediaPlaylist gVar10 = this.f8813d;
                            if (gVar10.f8852n != -9223372036854775807L) {
                                List<HlsMediaPlaylist.C1850b> list = gVar10.f8857s;
                                int size6 = list.size();
                                if (!list.isEmpty() && ((HlsMediaPlaylist.C1850b) AnimatorSetCompat.m2361T(list)).f8862m) {
                                    size6--;
                                }
                                buildUpon.appendQueryParameter("_HLS_part", String.valueOf(size6));
                            }
                        }
                        HlsMediaPlaylist.C1854f fVar2 = this.f8813d.f8860v;
                        if (fVar2.f8878a != -9223372036854775807L) {
                            buildUpon.appendQueryParameter("_HLS_skip", fVar2.f8879b ? "v2" : "YES");
                        }
                        uri = buildUpon.build();
                    } else {
                        uri = this.f8810a;
                    }
                    m8712c(uri);
                }
            }
        }

        @Override // tencent.p712w6.Loader.AbstractC6143b
        /* renamed from: k */
        public void mo330k(ParsingLoadable<HlsPlaylist> zVar, long j, long j2, boolean z) {
            ParsingLoadable<HlsPlaylist> zVar2 = zVar;
            long j3 = zVar2.f23569a;
            DataSpec mVar = zVar2.f23570b;
            StatsDataSource b0Var = zVar2.f23572d;
            LoadEventInfo xVar = new LoadEventInfo(j3, mVar, b0Var.f23433c, b0Var.f23434d, j, j2, b0Var.f23432b);
            Objects.requireNonNull(DefaultHlsPlaylistTracker.this.f8797c);
            DefaultHlsPlaylistTracker.this.f8801g.m353d(xVar, 4);
        }

        @Override // tencent.p712w6.Loader.AbstractC6143b
        /* renamed from: p */
        public Loader.C6144c mo329p(ParsingLoadable<HlsPlaylist> zVar, long j, long j2, IOException iOException, int i) {
            Loader.C6144c cVar;
            int i2;
            ParsingLoadable<HlsPlaylist> zVar2 = zVar;
            long j3 = zVar2.f23569a;
            DataSpec mVar = zVar2.f23570b;
            StatsDataSource b0Var = zVar2.f23572d;
            Uri uri = b0Var.f23433c;
            LoadEventInfo xVar = new LoadEventInfo(j3, mVar, uri, b0Var.f23434d, j, j2, b0Var.f23432b);
            boolean z = iOException instanceof HlsPlaylistParser.C1855a;
            if ((uri.getQueryParameter("_HLS_msn") != null) || z) {
                int i3 = Integer.MAX_VALUE;
                if (iOException instanceof HttpDataSource.C6140f) {
                    i3 = ((HttpDataSource.C6140f) iOException).responseCode;
                }
                if (z || i3 == 400 || i3 == 503) {
                    this.f8816g = SystemClock.elapsedRealtime();
                    m8712c(this.f8810a);
                    MediaSourceEventListener.C7138a aVar = DefaultHlsPlaylistTracker.this.f8801g;
                    int i4 = C6958m0.f26345a;
                    aVar.m346k(xVar, zVar2.f23571c, iOException, true);
                    return Loader.f23552e;
                }
            }
            DefaultHlsPlaylistTracker dVar = DefaultHlsPlaylistTracker.this;
            DefaultLoadErrorHandlingPolicy rVar = (DefaultLoadErrorHandlingPolicy) dVar.f8797c;
            long j4 = (!(iOException instanceof HttpDataSource.C6140f) || !((i2 = ((HttpDataSource.C6140f) iOException).responseCode) == 403 || i2 == 404 || i2 == 410 || i2 == 416 || i2 == 500 || i2 == 503)) ? -9223372036854775807L : 60000L;
            boolean z2 = j4 != -9223372036854775807L;
            boolean z3 = DefaultHlsPlaylistTracker.m8723a(dVar, this.f8810a, j4) || !z2;
            if (z2) {
                z3 |= m8714a(j4);
            }
            if (z3) {
                DefaultLoadErrorHandlingPolicy rVar2 = (DefaultLoadErrorHandlingPolicy) DefaultHlsPlaylistTracker.this.f8797c;
                long m = ((iOException instanceof ParserException) || (iOException instanceof FileNotFoundException) || (iOException instanceof HttpDataSource.C6136b) || (iOException instanceof Loader.C6149h)) ? -9223372036854775807L : outline.m3615m(i, -1, IjkMediaCodecInfo.RANK_MAX, 5000);
                if (m != -9223372036854775807L) {
                    cVar = Loader.m1852c(false, m);
                } else {
                    cVar = Loader.f23553f;
                }
            } else {
                cVar = Loader.f23552e;
            }
            boolean a = true ^ cVar.m1846a();
            DefaultHlsPlaylistTracker.this.f8801g.m346k(xVar, zVar2.f23571c, iOException, a);
            if (!a) {
                return cVar;
            }
            Objects.requireNonNull(DefaultHlsPlaylistTracker.this.f8797c);
            return cVar;
        }

        @Override // tencent.p712w6.Loader.AbstractC6143b
        /* renamed from: r */
        public void mo327r(ParsingLoadable<HlsPlaylist> zVar, long j, long j2) {
            ParsingLoadable<HlsPlaylist> zVar2 = zVar;
            HlsPlaylist hVar = zVar2.f23574f;
            long j3 = zVar2.f23569a;
            DataSpec mVar = zVar2.f23570b;
            StatsDataSource b0Var = zVar2.f23572d;
            LoadEventInfo xVar = new LoadEventInfo(j3, mVar, b0Var.f23433c, b0Var.f23434d, j, j2, b0Var.f23432b);
            if (hVar instanceof HlsMediaPlaylist) {
                m8711d((HlsMediaPlaylist) hVar, xVar);
                DefaultHlsPlaylistTracker.this.f8801g.m350g(xVar, 4);
            } else {
                ParserException k1Var = new ParserException("Loaded playlist has unexpected type.");
                this.f8819j = k1Var;
                DefaultHlsPlaylistTracker.this.f8801g.m346k(xVar, 4, k1Var, true);
            }
            Objects.requireNonNull(DefaultHlsPlaylistTracker.this.f8797c);
        }
    }

    public DefaultHlsPlaylistTracker(HlsDataSourceFactory jVar, LoadErrorHandlingPolicy wVar, HlsPlaylistParserFactory jVar2) {
        this.f8795a = jVar;
        this.f8796b = jVar2;
        this.f8797c = wVar;
    }

    /* renamed from: a */
    public static boolean m8723a(DefaultHlsPlaylistTracker dVar, Uri uri, long j) {
        int size = dVar.f8799e.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            z |= !dVar.f8799e.get(i).mo8684g(uri, j);
        }
        return z;
    }

    /* renamed from: b */
    public static HlsMediaPlaylist.C1852d m8722b(HlsMediaPlaylist gVar, HlsMediaPlaylist gVar2) {
        int i = (int) (gVar2.f8849k - gVar.f8849k);
        List<HlsMediaPlaylist.C1852d> list = gVar.f8856r;
        if (i < list.size()) {
            return list.get(i);
        }
        return null;
    }

    /* renamed from: c */
    public HlsMediaPlaylist m8721c(Uri uri, boolean z) {
        HlsMediaPlaylist gVar;
        HlsMediaPlaylist gVar2 = this.f8798d.get(uri).f8813d;
        if (gVar2 != null && z && !uri.equals(this.f8806l)) {
            List<HlsMasterPlaylist.C1848b> list = this.f8805k.f8824e;
            boolean z2 = false;
            int i = 0;
            while (true) {
                if (i >= list.size()) {
                    break;
                } else if (uri.equals(list.get(i).f8836a)) {
                    z2 = true;
                    break;
                } else {
                    i++;
                }
            }
            if (z2 && ((gVar = this.f8807m) == null || !gVar.f8853o)) {
                this.f8806l = uri;
                C1846a aVar = this.f8798d.get(uri);
                HlsMediaPlaylist gVar3 = aVar.f8813d;
                if (gVar3 == null || !gVar3.f8853o) {
                    aVar.m8712c(m8720d(uri));
                } else {
                    this.f8807m = gVar3;
                    this.f8804j.mo3039l(gVar3);
                }
            }
        }
        return gVar2;
    }

    /* renamed from: d */
    public final Uri m8720d(Uri uri) {
        HlsMediaPlaylist.C1851c cVar;
        HlsMediaPlaylist gVar = this.f8807m;
        if (gVar == null || !gVar.f8860v.f8882e || (cVar = gVar.f8858t.get(uri)) == null) {
            return uri;
        }
        Uri.Builder buildUpon = uri.buildUpon();
        buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(cVar.f8863a));
        int i = cVar.f8864b;
        if (i != -1) {
            buildUpon.appendQueryParameter("_HLS_part", String.valueOf(i));
        }
        return buildUpon.build();
    }

    /* renamed from: e */
    public boolean m8719e(Uri uri) {
        int i;
        C1846a aVar = this.f8798d.get(uri);
        if (aVar.f8813d == null) {
            return false;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long max = Math.max((long) UMSysLocationCache.f4302d, C.m2787c(aVar.f8813d.f8859u));
        HlsMediaPlaylist gVar = aVar.f8813d;
        return gVar.f8853o || (i = gVar.f8842d) == 2 || i == 1 || aVar.f8814e + max > elapsedRealtime;
    }

    /* renamed from: f */
    public void m8718f(Uri uri) {
        C1846a aVar = this.f8798d.get(uri);
        aVar.f8811b.m1849f(Integer.MIN_VALUE);
        IOException iOException = aVar.f8819j;
        if (iOException != null) {
            throw iOException;
        }
    }

    /* renamed from: g */
    public void m8717g() {
        Loader xVar = this.f8802h;
        if (xVar != null) {
            xVar.m1849f(Integer.MIN_VALUE);
        }
        Uri uri = this.f8806l;
        if (uri != null) {
            m8718f(uri);
        }
    }

    /* renamed from: h */
    public void m8716h(Uri uri, MediaSourceEventListener.C7138a aVar, HlsPlaylistTracker.AbstractC1861e eVar) {
        this.f8803i = C6958m0.m617l();
        this.f8801g = aVar;
        this.f8804j = eVar;
        ParsingLoadable zVar = new ParsingLoadable(this.f8795a.mo8930a(4), uri, 4, this.f8796b.mo3040b());
        C5817h0.m2426r(this.f8802h == null);
        Loader xVar = new Loader("DefaultHlsPlaylistTracker:MasterPlaylist");
        this.f8802h = xVar;
        aVar.m344m(new LoadEventInfo(zVar.f23569a, zVar.f23570b, xVar.m1847h(zVar, this, ((DefaultLoadErrorHandlingPolicy) this.f8797c).m1860a(zVar.f23571c))), zVar.f23571c);
    }

    /* renamed from: i */
    public void m8715i() {
        this.f8806l = null;
        this.f8807m = null;
        this.f8805k = null;
        this.f8809o = -9223372036854775807L;
        this.f8802h.m1848g(null);
        this.f8802h = null;
        for (C1846a aVar : this.f8798d.values()) {
            aVar.f8811b.m1848g(null);
        }
        this.f8803i.removeCallbacksAndMessages(null);
        this.f8803i = null;
        this.f8798d.clear();
    }

    @Override // tencent.p712w6.Loader.AbstractC6143b
    /* renamed from: k */
    public void mo330k(ParsingLoadable<HlsPlaylist> zVar, long j, long j2, boolean z) {
        ParsingLoadable<HlsPlaylist> zVar2 = zVar;
        long j3 = zVar2.f23569a;
        DataSpec mVar = zVar2.f23570b;
        StatsDataSource b0Var = zVar2.f23572d;
        LoadEventInfo xVar = new LoadEventInfo(j3, mVar, b0Var.f23433c, b0Var.f23434d, j, j2, b0Var.f23432b);
        Objects.requireNonNull(this.f8797c);
        this.f8801g.m353d(xVar, 4);
    }

    @Override // tencent.p712w6.Loader.AbstractC6143b
    /* renamed from: p */
    public Loader.C6144c mo329p(ParsingLoadable<HlsPlaylist> zVar, long j, long j2, IOException iOException, int i) {
        ParsingLoadable<HlsPlaylist> zVar2 = zVar;
        long j3 = zVar2.f23569a;
        DataSpec mVar = zVar2.f23570b;
        StatsDataSource b0Var = zVar2.f23572d;
        LoadEventInfo xVar = new LoadEventInfo(j3, mVar, b0Var.f23433c, b0Var.f23434d, j, j2, b0Var.f23432b);
        DefaultLoadErrorHandlingPolicy rVar = (DefaultLoadErrorHandlingPolicy) this.f8797c;
        long m = ((iOException instanceof ParserException) || (iOException instanceof FileNotFoundException) || (iOException instanceof HttpDataSource.C6136b) || (iOException instanceof Loader.C6149h)) ? -9223372036854775807L : outline.m3615m(i, -1, IjkMediaCodecInfo.RANK_MAX, 5000);
        boolean z = m == -9223372036854775807L;
        this.f8801g.m346k(xVar, zVar2.f23571c, iOException, z);
        if (z) {
            Objects.requireNonNull(this.f8797c);
        }
        if (z) {
            return Loader.f23553f;
        }
        return Loader.m1852c(false, m);
    }

    @Override // tencent.p712w6.Loader.AbstractC6143b
    /* renamed from: r */
    public void mo327r(ParsingLoadable<HlsPlaylist> zVar, long j, long j2) {
        HlsMasterPlaylist fVar;
        ParsingLoadable<HlsPlaylist> zVar2 = zVar;
        HlsPlaylist hVar = zVar2.f23574f;
        boolean z = hVar instanceof HlsMediaPlaylist;
        if (z) {
            String str = hVar.f8883a;
            HlsMasterPlaylist fVar2 = HlsMasterPlaylist.f8822n;
            Uri parse = Uri.parse(str);
            Format.C5784b bVar = new Format.C5784b();
            bVar.f22224a = "0";
            bVar.f22233j = "application/x-mpegURL";
            fVar = new HlsMasterPlaylist("", Collections.emptyList(), Collections.singletonList(new HlsMasterPlaylist.C1848b(parse, bVar.m2579a(), null, null, null, null)), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), null, null, false, Collections.emptyMap(), Collections.emptyList());
        } else {
            fVar = (HlsMasterPlaylist) hVar;
        }
        this.f8805k = fVar;
        this.f8806l = fVar.f8824e.get(0).f8836a;
        List<Uri> list = fVar.f8823d;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Uri uri = list.get(i);
            this.f8798d.put(uri, new C1846a(uri));
        }
        long j3 = zVar2.f23569a;
        DataSpec mVar = zVar2.f23570b;
        StatsDataSource b0Var = zVar2.f23572d;
        LoadEventInfo xVar = new LoadEventInfo(j3, mVar, b0Var.f23433c, b0Var.f23434d, j, j2, b0Var.f23432b);
        C1846a aVar = this.f8798d.get(this.f8806l);
        if (z) {
            aVar.m8711d((HlsMediaPlaylist) hVar, xVar);
        } else {
            aVar.m8712c(aVar.f8810a);
        }
        Objects.requireNonNull(this.f8797c);
        this.f8801g.m350g(xVar, 4);
    }
}

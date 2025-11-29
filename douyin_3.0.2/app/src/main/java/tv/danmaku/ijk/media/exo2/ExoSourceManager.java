package tv.danmaku.ijk.media.exo2;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.extractor.DefaultExtractorsFactory;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.p162c.p163a.RtmpDataSourceFactory;
import com.google.android.exoplayer2.source.ExtractorMediaSource;
import com.google.android.exoplayer2.source.LoopingMediaSource;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.dash.DashMediaSource;
import com.google.android.exoplayer2.source.dash.DefaultDashChunkSource;
import com.google.android.exoplayer2.source.hls.HlsMediaSource;
import com.google.android.exoplayer2.source.smoothstreaming.DefaultSsChunkSource;
import com.google.android.exoplayer2.source.smoothstreaming.SsMediaSource;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DefaultBandwidthMeter;
import com.google.android.exoplayer2.upstream.DefaultDataSourceFactory;
import com.google.android.exoplayer2.upstream.DefaultHttpDataSourceFactory;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.exoplayer2.upstream.cache.CacheDataSourceFactory;
import com.google.android.exoplayer2.upstream.cache.CacheSpan;
import com.google.android.exoplayer2.upstream.cache.CacheUtil;
import com.google.android.exoplayer2.upstream.cache.LeastRecentlyUsedCacheEvictor;
import com.google.android.exoplayer2.upstream.cache.SimpleCache;
import com.google.android.exoplayer2.util.C2493ab;
import java.io.File;
import java.util.Map;
import java.util.NavigableSet;

/* renamed from: tv.danmaku.ijk.media.exo2.e */
/* loaded from: classes2.dex */
public class ExoSourceManager {

    /* renamed from: a */
    public static final int f34153a = 4;

    /* renamed from: b */
    private static final String f34154b = "ExoSourceManager";

    /* renamed from: c */
    private static final long f34155c = 536870912;

    /* renamed from: d */
    private static Cache f34156d;

    /* renamed from: h */
    private static ExoMediaSourceInterceptListener f34157h;

    /* renamed from: e */
    private Context f34158e;

    /* renamed from: f */
    private Map<String, String> f34159f;

    /* renamed from: g */
    private String f34160g;

    /* renamed from: i */
    private boolean f34161i = false;

    /* renamed from: a */
    public static ExoSourceManager m367a(Context context, @Nullable Map<String, String> map) {
        return new ExoSourceManager(context, map);
    }

    private ExoSourceManager(Context context, Map<String, String> map) {
        this.f34158e = context.getApplicationContext();
        this.f34159f = map;
    }

    /* renamed from: a */
    public MediaSource m362a(String str, boolean z, boolean z2, boolean z3, File file) {
        MediaSource sVar;
        ExoMediaSourceInterceptListener cVar = f34157h;
        MediaSource a = cVar != null ? cVar.m377a(str, z, z2, z3, file) : null;
        if (a != null) {
            return a;
        }
        this.f34160g = str;
        Uri parse = Uri.parse(str);
        int a2 = m363a(str);
        if (a2 != 4) {
            switch (a2) {
                case 0:
                    DefaultDashChunkSource.C2320a aVar = new DefaultDashChunkSource.C2320a(m365a(this.f34158e, z2, z, file));
                    Context context = this.f34158e;
                    sVar = new DashMediaSource.C2313c(aVar, new DefaultDataSourceFactory(context, (TransferListener<? super DataSource>) null, m358b(context, z))).mo21484b(parse);
                    break;
                case 1:
                    DefaultSsChunkSource.C2371a aVar2 = new DefaultSsChunkSource.C2371a(m365a(this.f34158e, z2, z, file));
                    Context context2 = this.f34158e;
                    sVar = new SsMediaSource.C2375a(aVar2, new DefaultDataSourceFactory(context2, (TransferListener<? super DataSource>) null, m358b(context2, z))).mo21484b(parse);
                    break;
                case 2:
                    sVar = new HlsMediaSource.C2342a(m365a(this.f34158e, z2, z, file)).mo21484b(parse);
                    break;
                default:
                    sVar = new ExtractorMediaSource.C2363c(m365a(this.f34158e, z2, z, file)).m21573a((ExtractorsFactory) new DefaultExtractorsFactory()).mo21484b(parse);
                    break;
            }
        } else {
            sVar = new ExtractorMediaSource.C2363c(new RtmpDataSourceFactory(null)).m21573a((ExtractorsFactory) new DefaultExtractorsFactory()).mo21484b(parse);
        }
        return z3 ? new LoopingMediaSource(sVar) : sVar;
    }

    /* renamed from: a */
    public static void m361a(ExoMediaSourceInterceptListener cVar) {
        f34157h = cVar;
    }

    /* renamed from: a */
    public static void m370a() {
        f34157h = null;
    }

    /* renamed from: b */
    public static ExoMediaSourceInterceptListener m360b() {
        return f34157h;
    }

    /* renamed from: a */
    public static int m363a(String str) {
        String d = C2493ab.m20329d(str);
        if (d.endsWith(".mpd")) {
            return 0;
        }
        if (d.endsWith(".m3u8")) {
            return 2;
        }
        if (d.endsWith(".ism") || d.endsWith(".isml") || d.endsWith(".ism/manifest") || d.endsWith(".isml/manifest")) {
            return 1;
        }
        return d.startsWith("rtmp:") ? 4 : 3;
    }

    /* renamed from: a */
    public static synchronized Cache m369a(Context context, File file) {
        Cache cache;
        synchronized (ExoSourceManager.class) {
            String absolutePath = context.getCacheDir().getAbsolutePath();
            if (file != null) {
                absolutePath = file.getAbsolutePath();
            }
            if (f34156d == null) {
                String str = absolutePath + File.separator + "exo";
                if (!SimpleCache.m20507b(new File(str))) {
                    f34156d = new SimpleCache(new File(str), new LeastRecentlyUsedCacheEvictor(536870912L));
                }
            }
            cache = f34156d;
        }
        return cache;
    }

    /* renamed from: c */
    public void m357c() {
        this.f34161i = false;
        Cache cache = f34156d;
        if (cache != null) {
            try {
                cache.mo20523a();
                f34156d = null;
            } catch (Cache.CacheException e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public static void m368a(Context context, File file, String str) {
        try {
            Cache a = m369a(context, file);
            if (!TextUtils.isEmpty(str)) {
                if (a != null) {
                    CacheUtil.m20594a(a, CacheUtil.m20600a(Uri.parse(str)));
                }
            } else if (a != null) {
                for (String str2 : a.mo20511b()) {
                    CacheUtil.m20594a(a, str2);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: b */
    public static boolean m359b(Context context, File file, String str) {
        return m364a(m369a(context, file), str);
    }

    /* renamed from: d */
    public boolean m356d() {
        return this.f34161i;
    }

    /* renamed from: a */
    private DataSource.AbstractC2486a m365a(Context context, boolean z, boolean z2, File file) {
        Cache a;
        if (!z || (a = m369a(context, file)) == null) {
            return m366a(context, z2);
        }
        this.f34161i = m364a(a, this.f34160g);
        return new CacheDataSourceFactory(a, m366a(context, z2), 2);
    }

    /* renamed from: a */
    private DataSource.AbstractC2486a m366a(Context context, boolean z) {
        return new DefaultDataSourceFactory(context, z ? null : new DefaultBandwidthMeter(), m358b(context, z));
    }

    /* renamed from: b */
    private DataSource.AbstractC2486a m358b(Context context, boolean z) {
        DefaultHttpDataSourceFactory oVar = new DefaultHttpDataSourceFactory(C2493ab.m20380a(context, f34154b), z ? null : new DefaultBandwidthMeter());
        Map<String, String> map = this.f34159f;
        if (map != null && map.size() > 0) {
            for (Map.Entry<String, String> entry : this.f34159f.entrySet()) {
                oVar.mo20655c().m20651a(entry.getKey(), entry.getValue());
            }
        }
        return oVar;
    }

    /* renamed from: a */
    private static boolean m364a(Cache cache, String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        String a = CacheUtil.m20600a(Uri.parse(str));
        if (TextUtils.isEmpty(a)) {
            return false;
        }
        NavigableSet<CacheSpan> a2 = cache.mo20516a(a);
        if (a2.size() == 0) {
            return false;
        }
        long b = cache.mo20506b(a);
        long j = 0;
        for (CacheSpan dVar : a2) {
            j += cache.mo20497c(a, dVar.f18128b, dVar.f18129c);
        }
        return j >= b;
    }
}

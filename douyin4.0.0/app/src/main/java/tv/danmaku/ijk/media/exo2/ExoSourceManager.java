package tv.danmaku.ijk.media.exo2;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.extractor.DefaultExtractorsFactory;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.p182c.p183a.RtmpDataSourceFactory;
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
import com.google.android.exoplayer2.util.C2855ab;
import java.io.File;
import java.util.Map;
import java.util.NavigableSet;

/* renamed from: tv.danmaku.ijk.media.exo2.e */
/* loaded from: classes2.dex */
public class ExoSourceManager {

    /* renamed from: a */
    public static final int f37671a = 4;

    /* renamed from: b */
    private static final String f37672b = "ExoSourceManager";

    /* renamed from: c */
    private static final long f37673c = 536870912;

    /* renamed from: d */
    private static Cache f37674d;

    /* renamed from: h */
    private static ExoMediaSourceInterceptListener f37675h;

    /* renamed from: e */
    private Context f37676e;

    /* renamed from: f */
    private Map<String, String> f37677f;

    /* renamed from: g */
    private String f37678g;

    /* renamed from: i */
    private boolean f37679i = false;

    /* renamed from: a */
    public static ExoSourceManager m367a(Context context, @Nullable Map<String, String> map) {
        return new ExoSourceManager(context, map);
    }

    private ExoSourceManager(Context context, Map<String, String> map) {
        this.f37676e = context.getApplicationContext();
        this.f37677f = map;
    }

    /* renamed from: a */
    public MediaSource m362a(String str, boolean z, boolean z2, boolean z3, File file) {
        MediaSource sVar;
        ExoMediaSourceInterceptListener cVar = f37675h;
        MediaSource a = cVar != null ? cVar.m377a(str, z, z2, z3, file) : null;
        if (a != null) {
            return a;
        }
        this.f37678g = str;
        Uri parse = Uri.parse(str);
        int a2 = m363a(str);
        if (a2 != 4) {
            switch (a2) {
                case 0:
                    DefaultDashChunkSource.C2682a aVar = new DefaultDashChunkSource.C2682a(m365a(this.f37676e, z2, z, file));
                    Context context = this.f37676e;
                    sVar = new DashMediaSource.C2675c(aVar, new DefaultDataSourceFactory(context, (TransferListener<? super DataSource>) null, m358b(context, z))).mo24069b(parse);
                    break;
                case 1:
                    DefaultSsChunkSource.C2733a aVar2 = new DefaultSsChunkSource.C2733a(m365a(this.f37676e, z2, z, file));
                    Context context2 = this.f37676e;
                    sVar = new SsMediaSource.C2737a(aVar2, new DefaultDataSourceFactory(context2, (TransferListener<? super DataSource>) null, m358b(context2, z))).mo24069b(parse);
                    break;
                case 2:
                    sVar = new HlsMediaSource.C2704a(m365a(this.f37676e, z2, z, file)).mo24069b(parse);
                    break;
                default:
                    sVar = new ExtractorMediaSource.C2725c(m365a(this.f37676e, z2, z, file)).m24158a((ExtractorsFactory) new DefaultExtractorsFactory()).mo24069b(parse);
                    break;
            }
        } else {
            sVar = new ExtractorMediaSource.C2725c(new RtmpDataSourceFactory(null)).m24158a((ExtractorsFactory) new DefaultExtractorsFactory()).mo24069b(parse);
        }
        return z3 ? new LoopingMediaSource(sVar) : sVar;
    }

    /* renamed from: a */
    public static void m361a(ExoMediaSourceInterceptListener cVar) {
        f37675h = cVar;
    }

    /* renamed from: a */
    public static void m370a() {
        f37675h = null;
    }

    /* renamed from: b */
    public static ExoMediaSourceInterceptListener m360b() {
        return f37675h;
    }

    /* renamed from: a */
    public static int m363a(String str) {
        String d = C2855ab.m22914d(str);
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
            if (f37674d == null) {
                String str = absolutePath + File.separator + "exo";
                if (!SimpleCache.m23092b(new File(str))) {
                    f37674d = new SimpleCache(new File(str), new LeastRecentlyUsedCacheEvictor(536870912L));
                }
            }
            cache = f37674d;
        }
        return cache;
    }

    /* renamed from: c */
    public void m357c() {
        this.f37679i = false;
        Cache cache = f37674d;
        if (cache != null) {
            try {
                cache.mo23108a();
                f37674d = null;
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
                    CacheUtil.m23179a(a, CacheUtil.m23185a(Uri.parse(str)));
                }
            } else if (a != null) {
                for (String str2 : a.mo23096b()) {
                    CacheUtil.m23179a(a, str2);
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
        return this.f37679i;
    }

    /* renamed from: a */
    private DataSource.AbstractC2848a m365a(Context context, boolean z, boolean z2, File file) {
        Cache a;
        if (!z || (a = m369a(context, file)) == null) {
            return m366a(context, z2);
        }
        this.f37679i = m364a(a, this.f37678g);
        return new CacheDataSourceFactory(a, m366a(context, z2), 2);
    }

    /* renamed from: a */
    private DataSource.AbstractC2848a m366a(Context context, boolean z) {
        return new DefaultDataSourceFactory(context, z ? null : new DefaultBandwidthMeter(), m358b(context, z));
    }

    /* renamed from: b */
    private DataSource.AbstractC2848a m358b(Context context, boolean z) {
        DefaultHttpDataSourceFactory oVar = new DefaultHttpDataSourceFactory(C2855ab.m22965a(context, f37672b), z ? null : new DefaultBandwidthMeter());
        Map<String, String> map = this.f37677f;
        if (map != null && map.size() > 0) {
            for (Map.Entry<String, String> entry : this.f37677f.entrySet()) {
                oVar.mo23240c().m23236a(entry.getKey(), entry.getValue());
            }
        }
        return oVar;
    }

    /* renamed from: a */
    private static boolean m364a(Cache cache, String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        String a = CacheUtil.m23185a(Uri.parse(str));
        if (TextUtils.isEmpty(a)) {
            return false;
        }
        NavigableSet<CacheSpan> a2 = cache.mo23101a(a);
        if (a2.size() == 0) {
            return false;
        }
        long b = cache.mo23091b(a);
        long j = 0;
        for (CacheSpan dVar : a2) {
            j += cache.mo23082c(a, dVar.f20154b, dVar.f20155c);
        }
        return j >= b;
    }
}

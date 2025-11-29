package com.niming.weipa.p271c;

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
import tv.danmaku.ijk.media.exo2.ExoMediaSourceInterceptListener;

/* renamed from: com.niming.weipa.c.e */
/* loaded from: classes2.dex */
public class MyExoSourceManager {

    /* renamed from: a */
    public static final int f26954a = 4;

    /* renamed from: b */
    private static final String f26955b = "ExoSourceManager";

    /* renamed from: c */
    private static final long f26956c = 536870912;

    /* renamed from: d */
    private static Cache f26957d;

    /* renamed from: h */
    private static ExoMediaSourceInterceptListener f26958h;

    /* renamed from: e */
    private Context f26959e;

    /* renamed from: f */
    private Map<String, String> f26960f;

    /* renamed from: g */
    private String f26961g;

    /* renamed from: i */
    private boolean f26962i = false;

    /* renamed from: a */
    public static MyExoSourceManager m9065a(Context context, @Nullable Map<String, String> map) {
        return new MyExoSourceManager(context, map);
    }

    private MyExoSourceManager(Context context, Map<String, String> map) {
        this.f26959e = context.getApplicationContext();
        this.f26960f = map;
    }

    /* renamed from: a */
    public MediaSource m9060a(String str, boolean z, boolean z2, boolean z3, File file) {
        MediaSource sVar;
        ExoMediaSourceInterceptListener cVar = f26958h;
        MediaSource a = cVar != null ? cVar.m377a(str, z, z2, z3, file) : null;
        if (a != null) {
            return a;
        }
        this.f26961g = str;
        Uri parse = Uri.parse(str);
        int a2 = m9061a(str);
        if (a2 != 4) {
            switch (a2) {
                case 0:
                    DefaultDashChunkSource.C2320a aVar = new DefaultDashChunkSource.C2320a(m9063a(this.f26959e, z2, z, file));
                    Context context = this.f26959e;
                    sVar = new DashMediaSource.C2313c(aVar, new DefaultDataSourceFactory(context, (TransferListener<? super DataSource>) null, m9056b(context, z))).mo21484b(parse);
                    break;
                case 1:
                    DefaultSsChunkSource.C2371a aVar2 = new DefaultSsChunkSource.C2371a(m9063a(this.f26959e, z2, z, file));
                    Context context2 = this.f26959e;
                    sVar = new SsMediaSource.C2375a(aVar2, new DefaultDataSourceFactory(context2, (TransferListener<? super DataSource>) null, m9056b(context2, z))).mo21484b(parse);
                    break;
                case 2:
                    sVar = new HlsMediaSource.C2342a(m9063a(this.f26959e, z2, z, file)).mo21484b(parse);
                    break;
                default:
                    sVar = new ExtractorMediaSource.C2363c(m9063a(this.f26959e, z2, z, file)).m21573a((ExtractorsFactory) new DefaultExtractorsFactory()).mo21484b(parse);
                    break;
            }
        } else {
            sVar = new ExtractorMediaSource.C2363c(new RtmpDataSourceFactory(null)).m21573a((ExtractorsFactory) new DefaultExtractorsFactory()).mo21484b(parse);
        }
        return z3 ? new LoopingMediaSource(sVar) : sVar;
    }

    /* renamed from: a */
    public static void m9059a(ExoMediaSourceInterceptListener cVar) {
        f26958h = cVar;
    }

    /* renamed from: a */
    public static void m9068a() {
        f26958h = null;
    }

    /* renamed from: b */
    public static ExoMediaSourceInterceptListener m9058b() {
        return f26958h;
    }

    /* renamed from: a */
    public static int m9061a(String str) {
        String d = C2493ab.m20329d(str);
        if (d.endsWith(".mpd")) {
            return 0;
        }
        if (d.endsWith(".m3u8") || d.contains(".m3u8?")) {
            return 2;
        }
        if (d.endsWith(".ism") || d.endsWith(".isml") || d.endsWith(".ism/manifest") || d.endsWith(".isml/manifest")) {
            return 1;
        }
        return d.startsWith("rtmp:") ? 4 : 3;
    }

    /* renamed from: a */
    public static synchronized Cache m9067a(Context context, File file) {
        Cache cache;
        synchronized (MyExoSourceManager.class) {
            String absolutePath = context.getCacheDir().getAbsolutePath();
            if (file != null) {
                absolutePath = file.getAbsolutePath();
            }
            if (f26957d == null) {
                String str = absolutePath + File.separator + "exo";
                if (!SimpleCache.m20507b(new File(str))) {
                    f26957d = new SimpleCache(new File(str), new LeastRecentlyUsedCacheEvictor(536870912L));
                }
            }
            cache = f26957d;
        }
        return cache;
    }

    /* renamed from: c */
    public void m9055c() {
        this.f26962i = false;
        Cache cache = f26957d;
        if (cache != null) {
            try {
                cache.mo20523a();
                f26957d = null;
            } catch (Cache.CacheException e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public static void m9066a(Context context, File file, String str) {
        try {
            Cache a = m9067a(context, file);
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
    public static boolean m9057b(Context context, File file, String str) {
        return m9062a(m9067a(context, file), str);
    }

    /* renamed from: d */
    public boolean m9054d() {
        return this.f26962i;
    }

    /* renamed from: a */
    private DataSource.AbstractC2486a m9063a(Context context, boolean z, boolean z2, File file) {
        Cache a;
        if (!z || (a = m9067a(context, file)) == null) {
            return m9064a(context, z2);
        }
        this.f26962i = m9062a(a, this.f26961g);
        return new CacheDataSourceFactory(a, m9064a(context, z2), 2);
    }

    /* renamed from: a */
    private DataSource.AbstractC2486a m9064a(Context context, boolean z) {
        return new DefaultDataSourceFactory(context, z ? null : new DefaultBandwidthMeter(), m9056b(context, z));
    }

    /* renamed from: b */
    private DataSource.AbstractC2486a m9056b(Context context, boolean z) {
        MyDefaultHttpDataSourceFactory bVar = new MyDefaultHttpDataSourceFactory(C2493ab.m20380a(context, f26955b), z ? null : new DefaultBandwidthMeter(), 8000, 8000, true);
        Map<String, String> map = this.f26960f;
        if (map != null && map.size() > 0) {
            for (Map.Entry<String, String> entry : this.f26960f.entrySet()) {
                bVar.mo20655c().m20651a(entry.getKey(), entry.getValue());
            }
        }
        return bVar;
    }

    /* renamed from: a */
    private static boolean m9062a(Cache cache, String str) {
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

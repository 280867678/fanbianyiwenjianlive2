package tv.danmaku.ijk.media.exo2;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import com.google.android.exoplayer2.upstream.cache.Cache;
import java.io.File;
import java.util.Map;
import java.util.NavigableSet;
import p067e.p170j.p171a.p172a.p177l0.p178a.RtmpDataSourceFactory;
import p067e.p170j.p171a.p172a.p179m0.DefaultExtractorsFactory;
import p067e.p170j.p171a.p172a.p196r0.ExtractorMediaSource;
import p067e.p170j.p171a.p172a.p196r0.LoopingMediaSource;
import p067e.p170j.p171a.p172a.p196r0.MediaSource;
import p067e.p170j.p171a.p172a.p196r0.p199j0.DashMediaSource;
import p067e.p170j.p171a.p172a.p196r0.p199j0.DefaultDashChunkSource;
import p067e.p170j.p171a.p172a.p196r0.p201k0.HlsMediaSource;
import p067e.p170j.p171a.p172a.p196r0.p203l0.DefaultSsChunkSource;
import p067e.p170j.p171a.p172a.p196r0.p203l0.SsMediaSource;
import p067e.p170j.p171a.p172a.p217v0.AbstractC4625j;
import p067e.p170j.p171a.p172a.p217v0.DefaultBandwidthMeter;
import p067e.p170j.p171a.p172a.p217v0.DefaultDataSourceFactory;
import p067e.p170j.p171a.p172a.p217v0.DefaultHttpDataSourceFactory;
import p067e.p170j.p171a.p172a.p217v0.p218b0.C4621h;
import p067e.p170j.p171a.p172a.p217v0.p218b0.CacheDataSourceFactory;
import p067e.p170j.p171a.p172a.p217v0.p218b0.CacheSpan;
import p067e.p170j.p171a.p172a.p217v0.p218b0.LeastRecentlyUsedCacheEvictor;
import p067e.p170j.p171a.p172a.p217v0.p218b0.SimpleCache;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;

/* loaded from: classes.dex */
public class ExoSourceManager {
    public static final long DEFAULT_MAX_SIZE = 536870912;
    public static final String TAG = "ExoSourceManager";
    public static final int TYPE_RTMP = 4;
    public static Cache mCache;
    public static ExoMediaSourceInterceptListener sExoMediaSourceInterceptListener;
    public boolean isCached = false;
    public Context mAppContext;
    public String mDataSource;
    public Map<String, String> mMapHeadData;

    public ExoSourceManager(Context context, Map<String, String> map) {
        this.mAppContext = context.getApplicationContext();
        this.mMapHeadData = map;
    }

    public static boolean cachePreView(Context context, File file, String str) {
        return resolveCacheState(getCacheSingleInstance(context, file), str);
    }

    public static void clearCache(Context context, File file, String str) {
        try {
            Cache cacheSingleInstance = getCacheSingleInstance(context, file);
            if (!TextUtils.isEmpty(str)) {
                if (cacheSingleInstance != null) {
                    C4621h.m6567a(cacheSingleInstance, C4621h.m6568a(Uri.parse(str)));
                }
            } else if (cacheSingleInstance != null) {
                for (String str2 : cacheSingleInstance.mo6505a()) {
                    C4621h.m6567a(cacheSingleInstance, str2);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static synchronized Cache getCacheSingleInstance(Context context, File file) {
        Cache cache;
        synchronized (ExoSourceManager.class) {
            String absolutePath = context.getCacheDir().getAbsolutePath();
            if (file != null) {
                absolutePath = file.getAbsolutePath();
            }
            if (mCache == null) {
                String str = absolutePath + File.separator + "exo";
                if (!SimpleCache.m6491b(new File(str))) {
                    mCache = new SimpleCache(new File(str), new LeastRecentlyUsedCacheEvictor(536870912L));
                }
            }
            cache = mCache;
        }
        return cache;
    }

    private AbstractC4625j.AbstractC4626a getDataSourceFactory(Context context, boolean z) {
        return new DefaultDataSourceFactory(context, z ? null : new DefaultBandwidthMeter(), getHttpDataSourceFactory(context, z));
    }

    private AbstractC4625j.AbstractC4626a getDataSourceFactoryCache(Context context, boolean z, boolean z2, File file) {
        Cache cacheSingleInstance;
        if (!z || (cacheSingleInstance = getCacheSingleInstance(context, file)) == null) {
            return getDataSourceFactory(context, z2);
        }
        this.isCached = resolveCacheState(cacheSingleInstance, this.mDataSource);
        return new CacheDataSourceFactory(cacheSingleInstance, getDataSourceFactory(context, z2), 2);
    }

    public static ExoMediaSourceInterceptListener getExoMediaSourceInterceptListener() {
        return sExoMediaSourceInterceptListener;
    }

    private AbstractC4625j.AbstractC4626a getHttpDataSourceFactory(Context context, boolean z) {
        DefaultHttpDataSourceFactory rVar = new DefaultHttpDataSourceFactory(C4643i0.m6276a(context, TAG), z ? null : new DefaultBandwidthMeter());
        Map<String, String> map = this.mMapHeadData;
        if (map != null && map.size() > 0) {
            for (Map.Entry<String, String> entry : this.mMapHeadData.entrySet()) {
                rVar.m18900b().m18898a(entry.getKey(), entry.getValue());
            }
        }
        return rVar;
    }

    @SuppressLint({"WrongConstant"})
    public static int inferContentType(String str, @Nullable String str2) {
        String j = C4643i0.m6219j(str);
        if (j.startsWith("rtmp:")) {
            return 4;
        }
        return inferContentType(Uri.parse(j), str2);
    }

    public static ExoSourceManager newInstance(Context context, @Nullable Map<String, String> map) {
        return new ExoSourceManager(context, map);
    }

    public static void resetExoMediaSourceInterceptListener() {
        sExoMediaSourceInterceptListener = null;
    }

    public static boolean resolveCacheState(Cache cache, String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        String a = C4621h.m6568a(Uri.parse(str));
        if (!TextUtils.isEmpty(a)) {
            NavigableSet<CacheSpan> c = cache.mo6484c(a);
            if (c.size() != 0) {
                long b = cache.mo6490b(a);
                long j = 0;
                for (CacheSpan gVar : c) {
                    j += cache.mo6488b(a, gVar.f16239c, gVar.f16240d);
                }
                if (j >= b) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void setExoMediaSourceInterceptListener(ExoMediaSourceInterceptListener exoMediaSourceInterceptListener) {
        sExoMediaSourceInterceptListener = exoMediaSourceInterceptListener;
    }

    public MediaSource getMediaSource(String str, boolean z, boolean z2, boolean z3, File file, @Nullable String str2) {
        MediaSource zVar;
        ExoMediaSourceInterceptListener exoMediaSourceInterceptListener = sExoMediaSourceInterceptListener;
        MediaSource mediaSource = exoMediaSourceInterceptListener != null ? exoMediaSourceInterceptListener.getMediaSource(str, z, z2, z3, file) : null;
        if (mediaSource != null) {
            return mediaSource;
        }
        this.mDataSource = str;
        Uri parse = Uri.parse(str);
        int inferContentType = inferContentType(str, str2);
        if (inferContentType == 0) {
            DefaultDashChunkSource.C4521a aVar = new DefaultDashChunkSource.C4521a(getDataSourceFactoryCache(this.mAppContext, z2, z, file));
            Context context = this.mAppContext;
            zVar = new DashMediaSource.C4514d(aVar, new DefaultDataSourceFactory(context, null, getHttpDataSourceFactory(context, z))).m7481a(parse);
        } else if (inferContentType == 1) {
            DefaultSsChunkSource.C4554a aVar2 = new DefaultSsChunkSource.C4554a(getDataSourceFactoryCache(this.mAppContext, z2, z, file));
            Context context2 = this.mAppContext;
            zVar = new SsMediaSource.C4558b(aVar2, new DefaultDataSourceFactory(context2, null, getHttpDataSourceFactory(context2, z))).m7131a(parse);
        } else if (inferContentType == 2) {
            zVar = new HlsMediaSource.C4544b(getDataSourceFactoryCache(this.mAppContext, z2, z, file)).m7283a(parse);
        } else if (inferContentType != 4) {
            ExtractorMediaSource.C4570b bVar = new ExtractorMediaSource.C4570b(getDataSourceFactoryCache(this.mAppContext, z2, z, file));
            bVar.m7051a(new DefaultExtractorsFactory());
            zVar = bVar.m7052a(parse);
        } else {
            ExtractorMediaSource.C4570b bVar2 = new ExtractorMediaSource.C4570b(new RtmpDataSourceFactory(null));
            bVar2.m7051a(new DefaultExtractorsFactory());
            zVar = bVar2.m7052a(parse);
        }
        return z3 ? new LoopingMediaSource(zVar) : zVar;
    }

    public boolean hadCached() {
        return this.isCached;
    }

    public void release() {
        this.isCached = false;
        Cache cache = mCache;
        if (cache != null) {
            try {
                cache.release();
                mCache = null;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static int inferContentType(Uri uri, @Nullable String str) {
        return C4643i0.m6273a(uri, str);
    }
}

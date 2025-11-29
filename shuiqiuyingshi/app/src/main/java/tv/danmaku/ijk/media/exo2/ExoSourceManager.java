package tv.danmaku.ijk.media.exo2;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.ext.rtmp.RtmpDataSourceFactory;
import com.google.android.exoplayer2.extractor.DefaultExtractorsFactory;
import com.google.android.exoplayer2.source.LoopingMediaSource;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.ProgressiveMediaSource;
import com.google.android.exoplayer2.source.dash.DashMediaSource;
import com.google.android.exoplayer2.source.dash.DefaultDashChunkSource;
import com.google.android.exoplayer2.source.hls.HlsMediaSource;
import com.google.android.exoplayer2.source.smoothstreaming.DefaultSsChunkSource;
import com.google.android.exoplayer2.source.smoothstreaming.SsMediaSource;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.DefaultBandwidthMeter;
import com.google.android.exoplayer2.upstream.DefaultDataSourceFactory;
import com.google.android.exoplayer2.upstream.DefaultHttpDataSourceFactory;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import com.google.android.exoplayer2.upstream.RawResourceDataSource;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.exoplayer2.upstream.cache.CacheDataSourceFactory;
import com.google.android.exoplayer2.upstream.cache.CacheKeyFactory;
import com.google.android.exoplayer2.upstream.cache.CacheSpan;
import com.google.android.exoplayer2.upstream.cache.ContentMetadata;
import com.google.android.exoplayer2.upstream.cache.LeastRecentlyUsedCacheEvictor;
import com.google.android.exoplayer2.upstream.cache.SimpleCache;
import com.google.android.exoplayer2.util.Util;
import java.io.File;
import java.util.Map;
import java.util.NavigableSet;

/* loaded from: classes5.dex */
public class ExoSourceManager {
    private static final long DEFAULT_MAX_SIZE = 536870912;
    private static final String TAG = "ExoSourceManager";
    public static final int TYPE_RTMP = 4;
    private static Cache mCache = null;
    private static boolean s = false;
    private static ExoMediaSourceInterceptListener sExoMediaSourceInterceptListener = null;
    private static int sHttpConnectTimeout = -1;
    private static int sHttpReadTimeout = -1;
    @Deprecated
    private static boolean sSkipSSLChain;
    private boolean isCached = false;
    private Context mAppContext;
    private String mDataSource;
    private Map<String, String> mMapHeadData;

    public static ExoSourceManager newInstance(Context context, Map<String, String> map) {
        return new ExoSourceManager(context, map);
    }

    private ExoSourceManager(Context context, Map<String, String> map) {
        this.mAppContext = context.getApplicationContext();
        this.mMapHeadData = map;
    }

    public MediaSource getMediaSource(String str, boolean z, boolean z2, boolean z3, File file, String str2) {
        MediaSource mo378createMediaSource;
        ExoMediaSourceInterceptListener exoMediaSourceInterceptListener = sExoMediaSourceInterceptListener;
        MediaSource mediaSource = exoMediaSourceInterceptListener != null ? exoMediaSourceInterceptListener.getMediaSource(str, z, z2, z3, file) : null;
        if (mediaSource != null) {
            return mediaSource;
        }
        this.mDataSource = str;
        Uri parse = Uri.parse(str);
        MediaItem fromUri = MediaItem.fromUri(parse);
        int inferContentType = inferContentType(str, str2);
        Map<String, String> map = this.mMapHeadData;
        String str3 = map != null ? map.get("User-Agent") : null;
        if ("android.resource".equals(parse.getScheme())) {
            DataSpec dataSpec = new DataSpec(parse);
            final RawResourceDataSource rawResourceDataSource = new RawResourceDataSource(this.mAppContext);
            try {
                rawResourceDataSource.open(dataSpec);
            } catch (RawResourceDataSource.RawResourceDataSourceException e) {
                e.printStackTrace();
            }
            return new ProgressiveMediaSource.Factory(new DataSource.Factory() { // from class: tv.danmaku.ijk.media.exo2.ExoSourceManager.1
                {
                    ExoSourceManager.this = this;
                }

                @Override // com.google.android.exoplayer2.upstream.DataSource.Factory
                /* renamed from: createDataSource */
                public DataSource mo421createDataSource() {
                    return rawResourceDataSource;
                }
            }).mo378createMediaSource(fromUri);
        }
        if (inferContentType == 0) {
            DefaultDashChunkSource.Factory factory = new DefaultDashChunkSource.Factory(getDataSourceFactoryCache(this.mAppContext, z2, z, file, str3));
            Context context = this.mAppContext;
            mo378createMediaSource = new DashMediaSource.Factory(factory, new DefaultDataSourceFactory(context, (TransferListener) null, getHttpDataSourceFactory(context, z, str3))).mo378createMediaSource(fromUri);
        } else if (inferContentType == 1) {
            DefaultSsChunkSource.Factory factory2 = new DefaultSsChunkSource.Factory(getDataSourceFactoryCache(this.mAppContext, z2, z, file, str3));
            Context context2 = this.mAppContext;
            mo378createMediaSource = new SsMediaSource.Factory(factory2, new DefaultDataSourceFactory(context2, (TransferListener) null, getHttpDataSourceFactory(context2, z, str3))).mo378createMediaSource(fromUri);
        } else if (inferContentType == 2) {
            mo378createMediaSource = new HlsMediaSource.Factory(getDataSourceFactoryCache(this.mAppContext, z2, z, file, str3)).mo378createMediaSource(fromUri);
        } else if (inferContentType == 4) {
            mo378createMediaSource = new ProgressiveMediaSource.Factory(new RtmpDataSourceFactory(null), new DefaultExtractorsFactory()).mo378createMediaSource(fromUri);
        } else {
            mo378createMediaSource = new ProgressiveMediaSource.Factory(getDataSourceFactoryCache(this.mAppContext, z2, z, file, str3), new DefaultExtractorsFactory()).mo378createMediaSource(fromUri);
        }
        return z3 ? new LoopingMediaSource(mo378createMediaSource) : mo378createMediaSource;
    }

    public static void setExoMediaSourceInterceptListener(ExoMediaSourceInterceptListener exoMediaSourceInterceptListener) {
        sExoMediaSourceInterceptListener = exoMediaSourceInterceptListener;
    }

    public static void resetExoMediaSourceInterceptListener() {
        sExoMediaSourceInterceptListener = null;
    }

    public static ExoMediaSourceInterceptListener getExoMediaSourceInterceptListener() {
        return sExoMediaSourceInterceptListener;
    }

    public static int inferContentType(String str, String str2) {
        String lowerInvariant = Util.toLowerInvariant(str);
        if (lowerInvariant.startsWith("rtmp:")) {
            return 4;
        }
        return inferContentType(Uri.parse(lowerInvariant), str2);
    }

    public static int inferContentType(Uri uri, String str) {
        return Util.inferContentType(uri, str);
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
                if (!SimpleCache.isCacheFolderLocked(new File(str))) {
                    mCache = new SimpleCache(new File(str), new LeastRecentlyUsedCacheEvictor(536870912L));
                }
            }
            cache = mCache;
        }
        return cache;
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

    public static void clearCache(Context context, File file, String str) {
        try {
            Cache cacheSingleInstance = getCacheSingleInstance(context, file);
            if (!TextUtils.isEmpty(str)) {
                if (cacheSingleInstance == null) {
                    return;
                }
                removeCache(cacheSingleInstance, str);
            } else if (cacheSingleInstance != null) {
                for (String str2 : cacheSingleInstance.getKeys()) {
                    removeCache(cacheSingleInstance, str2);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void removeCache(Cache cache, String str) {
        for (CacheSpan cacheSpan : cache.getCachedSpans(buildCacheKey(str))) {
            try {
                cache.removeSpan(cacheSpan);
            } catch (Exception unused) {
            }
        }
    }

    public static String buildCacheKey(String str) {
        return CacheKeyFactory.DEFAULT.buildCacheKey(new DataSpec(Uri.parse(str)));
    }

    public static boolean cachePreView(Context context, File file, String str) {
        return resolveCacheState(getCacheSingleInstance(context, file), str);
    }

    public boolean hadCached() {
        return this.isCached;
    }

    @Deprecated
    public static boolean isSkipSSLChain() {
        return sSkipSSLChain;
    }

    @Deprecated
    public static void setSkipSSLChain(boolean z) {
        sSkipSSLChain = z;
    }

    public static int getHttpReadTimeout() {
        return sHttpReadTimeout;
    }

    public static void setHttpReadTimeout(int i) {
        sHttpReadTimeout = i;
    }

    public static int getHttpConnectTimeout() {
        return sHttpConnectTimeout;
    }

    public static void setHttpConnectTimeout(int i) {
        sHttpConnectTimeout = i;
    }

    private DataSource.Factory getDataSourceFactoryCache(Context context, boolean z, boolean z2, File file, String str) {
        Cache cacheSingleInstance;
        if (z && (cacheSingleInstance = getCacheSingleInstance(context, file)) != null) {
            this.isCached = resolveCacheState(cacheSingleInstance, this.mDataSource);
            return new CacheDataSourceFactory(cacheSingleInstance, getDataSourceFactory(context, z2, str), 2);
        }
        return getDataSourceFactory(context, z2, str);
    }

    private DataSource.Factory getDataSourceFactory(Context context, boolean z, String str) {
        return new DefaultDataSourceFactory(context, z ? null : new DefaultBandwidthMeter.Builder(context).build(), getHttpDataSourceFactory(context, z, str));
    }

    private DataSource.Factory getHttpDataSourceFactory(Context context, boolean z, String str) {
        HttpDataSource.BaseFactory defaultHttpDataSourceFactory;
        if (str == null) {
            str = Util.getUserAgent(context, TAG);
        }
        String str2 = str;
        int i = sHttpConnectTimeout;
        int i2 = i > 0 ? i : 8000;
        int i3 = sHttpReadTimeout;
        int i4 = i3 > 0 ? i3 : 8000;
        Map<String, String> map = this.mMapHeadData;
        boolean equals = (map == null || map.size() <= 0) ? false : "true".equals(this.mMapHeadData.get("allowCrossProtocolRedirects"));
        ExoMediaSourceInterceptListener exoMediaSourceInterceptListener = sExoMediaSourceInterceptListener;
        DefaultBandwidthMeter defaultBandwidthMeter = null;
        if (exoMediaSourceInterceptListener != null) {
            if (!z) {
                defaultBandwidthMeter = new DefaultBandwidthMeter.Builder(this.mAppContext).build();
            }
            defaultHttpDataSourceFactory = exoMediaSourceInterceptListener.getHttpDataSourceFactory(str2, defaultBandwidthMeter, i2, i4, equals);
        } else {
            if (!z) {
                defaultBandwidthMeter = new DefaultBandwidthMeter.Builder(this.mAppContext).build();
            }
            defaultHttpDataSourceFactory = new DefaultHttpDataSourceFactory(str2, defaultBandwidthMeter, i2, i4, equals);
        }
        Map<String, String> map2 = this.mMapHeadData;
        if (map2 != null && map2.size() > 0) {
            for (Map.Entry<String, String> entry : this.mMapHeadData.entrySet()) {
                defaultHttpDataSourceFactory.getDefaultRequestProperties().set(entry.getKey(), entry.getValue());
            }
        }
        return defaultHttpDataSourceFactory;
    }

    private static boolean resolveCacheState(Cache cache, String str) {
        if (!TextUtils.isEmpty(str)) {
            String buildCacheKey = buildCacheKey(str);
            if (!TextUtils.isEmpty(buildCacheKey)) {
                NavigableSet<CacheSpan> cachedSpans = cache.getCachedSpans(buildCacheKey);
                if (cachedSpans.size() != 0) {
                    long j = cache.getContentMetadata(buildCacheKey).get(ContentMetadata.KEY_CONTENT_LENGTH, -1L);
                    long j2 = 0;
                    for (CacheSpan cacheSpan : cachedSpans) {
                        j2 += cache.getCachedLength(buildCacheKey, cacheSpan.position, cacheSpan.length);
                    }
                    if (j2 >= j) {
                        return true;
                    }
                }
            }
            return false;
        }
        return true;
    }
}

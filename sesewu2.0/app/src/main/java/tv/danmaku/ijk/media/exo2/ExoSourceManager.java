package tv.danmaku.ijk.media.exo2;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.exoplayer2.source.dash.DashMediaSource;
import com.google.android.exoplayer2.source.hls.HlsMediaSource;
import com.google.android.exoplayer2.source.smoothstreaming.SsMediaSource;
import com.google.android.exoplayer2.upstream.DefaultHttpDataSource;
import java.io.File;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.NavigableSet;
import java.util.Objects;
import tencent.p056b5.DefaultDrmSessionManagerProvider;
import tencent.p088c5.RtmpDataSourceFactory;
import tencent.p089c6.DefaultDashChunkSource;
import tencent.p120d5.DefaultExtractorsFactory;
import tencent.p278i6.DefaultSsChunkSource;
import tencent.p309j6.SsManifestParser;
import tencent.p583s1.outline;
import tencent.p679v4.MediaItem;
import tencent.p681v6.C5817h0;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p712w6.AbstractC6127k;
import tencent.p712w6.DataSpec;
import tencent.p712w6.DefaultBandwidthMeter;
import tencent.p712w6.DefaultDataSourceFactory;
import tencent.p712w6.DefaultLoadErrorHandlingPolicy;
import tencent.p712w6.ParsingLoadable;
import tencent.p712w6.RawResourceDataSource;
import tencent.p712w6.TransferListener;
import tencent.p743x6.AbstractC6734c;
import tencent.p743x6.C6732a;
import tencent.p743x6.C6745r;
import tencent.p743x6.CacheDataSource;
import tencent.p743x6.CacheKeyFactory;
import tencent.p743x6.CacheSpan;
import tencent.p743x6.DefaultContentMetadata;
import tencent.p743x6.LeastRecentlyUsedCacheEvictor;
import tencent.p772y4.DatabaseProvider;
import tencent.p773y5.FilteringManifestParser;
import tencent.p773y5.StreamKey;
import tencent.p774y6.C6958m0;
import tencent.p804z5.AbstractC7134d0;
import tencent.p804z5.C7154k;
import tencent.p804z5.ProgressiveMediaSource;

/* loaded from: classes.dex */
public class ExoSourceManager {
    private static final long DEFAULT_MAX_SIZE = 536870912;
    private static final String TAG = "ExoSourceManager";
    public static final int TYPE_RTMP = 14;
    private static AbstractC6734c mCache = null;
    private static DatabaseProvider sDatabaseProvider = null;
    private static ExoMediaSourceInterceptListener sExoMediaSourceInterceptListener = null;
    private static int sHttpConnectTimeout = -1;
    private static int sHttpReadTimeout = -1;
    @Deprecated
    private static boolean sSkipSSLChain = false;
    private boolean isCached = false;
    private Context mAppContext;
    private String mDataSource;
    private Map<String, String> mMapHeadData;

    private ExoSourceManager(Context context, Map<String, String> map) {
        this.mAppContext = context.getApplicationContext();
        this.mMapHeadData = map;
    }

    public static String buildCacheKey(String str) {
        Uri parse = Uri.parse(str);
        Map emptyMap = Collections.emptyMap();
        C5817h0.m2460f(true);
        C5817h0.m2460f(true);
        C5817h0.m2460f(true);
        Collections.unmodifiableMap(new HashMap(emptyMap));
        int i = CacheKeyFactory.f25265a;
        C6732a aVar = C6732a.f25222b;
        return parse.toString();
    }

    public static boolean cachePreView(Context context, File file, String str) {
        return resolveCacheState(getCacheSingleInstance(context, file), str);
    }

    public static void clearCache(Context context, File file, String str) {
        try {
            AbstractC6734c cacheSingleInstance = getCacheSingleInstance(context, file);
            if (!TextUtils.isEmpty(str)) {
                if (cacheSingleInstance != null) {
                    removeCache(cacheSingleInstance, str);
                }
            } else if (cacheSingleInstance != null) {
                for (String str2 : cacheSingleInstance.mo1288l()) {
                    removeCache(cacheSingleInstance, str2);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static synchronized AbstractC6734c getCacheSingleInstance(Context context, File file) {
        AbstractC6734c cVar;
        boolean contains;
        synchronized (ExoSourceManager.class) {
            String absolutePath = context.getCacheDir().getAbsolutePath();
            if (file != null) {
                absolutePath = file.getAbsolutePath();
            }
            if (mCache == null) {
                String str = absolutePath + File.separator + "exo";
                File file2 = new File(str);
                HashSet<File> hashSet = C6745r.f25305l;
                synchronized (C6745r.class) {
                    contains = C6745r.f25305l.contains(file2.getAbsoluteFile());
                }
                if (!contains) {
                    mCache = new C6745r(new File(str), new LeastRecentlyUsedCacheEvictor(536870912L), sDatabaseProvider);
                }
            }
            cVar = mCache;
        }
        return cVar;
    }

    private AbstractC6127k.AbstractC6128a getDataSourceFactory(Context context, boolean z, String str) {
        return new DefaultDataSourceFactory(context, z ? null : new DefaultBandwidthMeter.C6132b(context).m1862a(), getHttpDataSourceFactory(context, z, str));
    }

    private AbstractC6127k.AbstractC6128a getDataSourceFactoryCache(Context context, boolean z, boolean z2, File file, String str) {
        AbstractC6734c cacheSingleInstance;
        if (!z || (cacheSingleInstance = getCacheSingleInstance(context, file)) == null) {
            return getDataSourceFactory(context, z2, str);
        }
        this.isCached = resolveCacheState(cacheSingleInstance, this.mDataSource);
        CacheDataSource.C6740c cVar = new CacheDataSource.C6740c();
        cVar.f25255a = cacheSingleInstance;
        cVar.f25256b = getDataSourceFactory(context, z2, str);
        cVar.f25259e = 2;
        cVar.f25258d = getHttpDataSourceFactory(context, z2, str);
        return cVar;
    }

    public static DatabaseProvider getDatabaseProvider() {
        return sDatabaseProvider;
    }

    public static ExoMediaSourceInterceptListener getExoMediaSourceInterceptListener() {
        return sExoMediaSourceInterceptListener;
    }

    public static int getHttpConnectTimeout() {
        return sHttpConnectTimeout;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14 */
    private AbstractC6127k.AbstractC6128a getHttpDataSourceFactory(Context context, boolean z, String str) {
        DefaultHttpDataSource.Factory factory;
        if (str == null) {
            str = C6958m0.m650C(context, TAG);
        }
        String str2 = str;
        int i = sHttpConnectTimeout;
        int i2 = 8000;
        if (i <= 0) {
            i = 8000;
        }
        int i3 = sHttpReadTimeout;
        if (i3 > 0) {
            i2 = i3;
        }
        boolean z2 = false;
        Map<String, String> map = this.mMapHeadData;
        if (map != null && map.size() > 0) {
            z2 = "true".equals(this.mMapHeadData.get("allowCrossProtocolRedirects"));
        }
        boolean z3 = z2;
        ExoMediaSourceInterceptListener exoMediaSourceInterceptListener = sExoMediaSourceInterceptListener;
        DefaultBandwidthMeter oVar = null;
        if (exoMediaSourceInterceptListener != null) {
            factory = exoMediaSourceInterceptListener.getHttpDataSourceFactory(str2, z ? null : new DefaultBandwidthMeter.C6132b(this.mAppContext).m1862a(), i, i2, this.mMapHeadData, z3);
        } else {
            factory = null;
        }
        if (factory == null) {
            DefaultHttpDataSource.Factory readTimeoutMs = new DefaultHttpDataSource.Factory().setAllowCrossProtocolRedirects(z3).setConnectTimeoutMs(i).setReadTimeoutMs(i2);
            if (!z) {
                oVar = new DefaultBandwidthMeter.C6132b(this.mAppContext).m1862a();
            }
            factory = readTimeoutMs.setTransferListener(oVar);
            Map<String, String> map2 = this.mMapHeadData;
            if (map2 != null && map2.size() > 0) {
                factory.setDefaultRequestProperties(this.mMapHeadData);
            }
        }
        return factory;
    }

    public static int getHttpReadTimeout() {
        return sHttpReadTimeout;
    }

    public static int inferContentType(Uri uri, String str) {
        int i = C6958m0.f26345a;
        if (TextUtils.isEmpty(str)) {
            String scheme = uri.getScheme();
            if (scheme != null && AnimatorSetCompat.m2378C("rtsp", scheme)) {
                return 3;
            }
            String path = uri.getPath();
            if (path == null) {
                return 4;
            }
            return C6958m0.m648E(path);
        }
        String valueOf = String.valueOf(str);
        return C6958m0.m648E(valueOf.length() != 0 ? ".".concat(valueOf) : new String("."));
    }

    @Deprecated
    public static boolean isSkipSSLChain() {
        return sSkipSSLChain;
    }

    public static ExoSourceManager newInstance(Context context, Map<String, String> map) {
        return new ExoSourceManager(context, map);
    }

    public static void removeCache(AbstractC6734c cVar, String str) {
        for (CacheSpan jVar : cVar.mo1291i(buildCacheKey(str))) {
            try {
                cVar.mo1295e(jVar);
            } catch (Exception unused) {
            }
        }
    }

    public static void resetExoMediaSourceInterceptListener() {
        sExoMediaSourceInterceptListener = null;
    }

    private static boolean resolveCacheState(AbstractC6734c cVar, String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        String buildCacheKey = buildCacheKey(str);
        if (!TextUtils.isEmpty(buildCacheKey)) {
            NavigableSet<CacheSpan> i = cVar.mo1291i(buildCacheKey);
            if (i.size() != 0) {
                long c = ((DefaultContentMetadata) cVar.mo1297c(buildCacheKey)).m1305c("exo_len", -1L);
                long j = 0;
                for (CacheSpan jVar : i) {
                    j += cVar.mo1290j(buildCacheKey, jVar.f25267b, jVar.f25268c);
                }
                if (j >= c) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void setDatabaseProvider(DatabaseProvider bVar) {
        sDatabaseProvider = bVar;
    }

    public static void setExoMediaSourceInterceptListener(ExoMediaSourceInterceptListener exoMediaSourceInterceptListener) {
        sExoMediaSourceInterceptListener = exoMediaSourceInterceptListener;
    }

    public static void setHttpConnectTimeout(int i) {
        sHttpConnectTimeout = i;
    }

    public static void setHttpReadTimeout(int i) {
        sHttpReadTimeout = i;
    }

    @Deprecated
    public static void setSkipSSLChain(boolean z) {
        sSkipSSLChain = z;
    }

    public AbstractC7134d0 getMediaSource(String str, boolean z, boolean z2, boolean z3, File file, String str2) {
        List<StreamKey> list;
        ExoMediaSourceInterceptListener exoMediaSourceInterceptListener = sExoMediaSourceInterceptListener;
        AbstractC7134d0 mediaSource = exoMediaSourceInterceptListener != null ? exoMediaSourceInterceptListener.getMediaSource(str, z, z2, z3, file) : null;
        if (mediaSource != null) {
            return mediaSource;
        }
        this.mDataSource = str;
        Uri parse = Uri.parse(str);
        MediaItem b = MediaItem.m2845b(parse);
        int inferContentType = inferContentType(str, str2);
        Map<String, String> map = this.mMapHeadData;
        String str3 = map != null ? map.get("User-Agent") : null;
        if ("android.resource".equals(parse.getScheme())) {
            DataSpec mVar = new DataSpec(parse, 0L, -1L);
            final RawResourceDataSource a0Var = new RawResourceDataSource(this.mAppContext);
            try {
                a0Var.mo226a(mVar);
            } catch (RawResourceDataSource.C6119a e) {
                e.printStackTrace();
            }
            AbstractC6127k.AbstractC6128a aVar = new AbstractC6127k.AbstractC6128a() { // from class: tv.danmaku.ijk.media.exo2.ExoSourceManager.1
                @Override // tencent.p712w6.AbstractC6127k.AbstractC6128a
                public AbstractC6127k createDataSource() {
                    return a0Var;
                }
            };
            C7154k kVar = new C7154k(new DefaultExtractorsFactory());
            DefaultDrmSessionManagerProvider tVar = new DefaultDrmSessionManagerProvider();
            DefaultLoadErrorHandlingPolicy rVar = new DefaultLoadErrorHandlingPolicy();
            Objects.requireNonNull(b.f21719b);
            Object obj = b.f21719b.f21778h;
            return new ProgressiveMediaSource(b, aVar, kVar, tVar.m9769b(b), rVar, 1048576, null);
        } else if (inferContentType != 0) {
            boolean z4 = true;
            if (inferContentType == 1) {
                DefaultSsChunkSource.C2379a aVar2 = new DefaultSsChunkSource.C2379a(getDataSourceFactoryCache(this.mAppContext, z2, z, file, str3));
                Context context = this.mAppContext;
                SsMediaSource.Factory factory = new SsMediaSource.Factory(aVar2, new DefaultDataSourceFactory(context, (TransferListener) null, getHttpDataSourceFactory(context, z, str3)));
                Objects.requireNonNull(b.f21719b);
                ParsingLoadable.AbstractC6151a bVar = new SsManifestParser();
                if (!b.f21719b.f21775e.isEmpty()) {
                    list = b.f21719b.f21775e;
                } else {
                    list = factory.f1576g;
                }
                ParsingLoadable.AbstractC6151a bVar2 = !list.isEmpty() ? new FilteringManifestParser(bVar, list) : bVar;
                MediaItem.C5725g gVar = b.f21719b;
                Object obj2 = gVar.f21778h;
                if (!gVar.f21775e.isEmpty() || list.isEmpty()) {
                    z4 = false;
                }
                if (z4) {
                    b = outline.m3621j(b, list);
                }
                MediaItem d1Var = b;
                return new SsMediaSource(d1Var, null, factory.f1571b, bVar2, factory.f1570a, factory.f1572c, ((DefaultDrmSessionManagerProvider) factory.f1573d).m9769b(d1Var), factory.f1574e, factory.f1575f, null);
            } else if (inferContentType == 2) {
                HlsMediaSource.Factory factory2 = new HlsMediaSource.Factory(getDataSourceFactoryCache(this.mAppContext, z2, z, file, str3));
                factory2.f1536h = true;
                return factory2.m12012a(b);
            } else if (inferContentType != 14) {
                AbstractC6127k.AbstractC6128a dataSourceFactoryCache = getDataSourceFactoryCache(this.mAppContext, z2, z, file, str3);
                C7154k kVar2 = new C7154k(new DefaultExtractorsFactory());
                DefaultDrmSessionManagerProvider tVar2 = new DefaultDrmSessionManagerProvider();
                DefaultLoadErrorHandlingPolicy rVar2 = new DefaultLoadErrorHandlingPolicy();
                Objects.requireNonNull(b.f21719b);
                Object obj3 = b.f21719b.f21778h;
                return new ProgressiveMediaSource(b, dataSourceFactoryCache, kVar2, tVar2.m9769b(b), rVar2, 1048576, null);
            } else {
                RtmpDataSourceFactory bVar3 = new RtmpDataSourceFactory(null);
                C7154k kVar3 = new C7154k(new DefaultExtractorsFactory());
                DefaultDrmSessionManagerProvider tVar3 = new DefaultDrmSessionManagerProvider();
                DefaultLoadErrorHandlingPolicy rVar3 = new DefaultLoadErrorHandlingPolicy();
                Objects.requireNonNull(b.f21719b);
                Object obj4 = b.f21719b.f21778h;
                return new ProgressiveMediaSource(b, bVar3, kVar3, tVar3.m9769b(b), rVar3, 1048576, null);
            }
        } else {
            DefaultDashChunkSource.C1247a aVar3 = new DefaultDashChunkSource.C1247a(getDataSourceFactoryCache(this.mAppContext, z2, z, file, str3));
            Context context2 = this.mAppContext;
            return new DashMediaSource.Factory(aVar3, new DefaultDataSourceFactory(context2, (TransferListener) null, getHttpDataSourceFactory(context2, z, str3))).m12016a(b);
        }
    }

    public boolean hadCached() {
        return this.isCached;
    }

    public void release() {
        this.isCached = false;
        AbstractC6734c cVar = mCache;
        if (cVar != null) {
            try {
                cVar.release();
                mCache = null;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @SuppressLint({"WrongConstant"})
    public static int inferContentType(String str, String str2) {
        String w0 = AnimatorSetCompat.m2309w0(str);
        if (w0.startsWith("rtmp:")) {
            return 14;
        }
        return inferContentType(Uri.parse(w0), str2);
    }
}

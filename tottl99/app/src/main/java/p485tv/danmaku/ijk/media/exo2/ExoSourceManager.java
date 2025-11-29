package p485tv.danmaku.ijk.media.exo2;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.exoplayer2.source.dash.C4251i;
import com.google.android.exoplayer2.source.dash.DashMediaSource;
import com.google.android.exoplayer2.source.hls.HlsMediaSource;
import com.google.android.exoplayer2.source.smoothstreaming.C4347b;
import com.google.android.exoplayer2.source.smoothstreaming.SsMediaSource;
import com.google.android.exoplayer2.upstream.AbstractC4476c0;
import com.google.android.exoplayer2.upstream.AbstractC4517l0;
import com.google.android.exoplayer2.upstream.AbstractC4554o;
import com.google.android.exoplayer2.upstream.C4558r;
import com.google.android.exoplayer2.upstream.C4562t;
import com.google.android.exoplayer2.upstream.C4567v;
import com.google.android.exoplayer2.upstream.C4571x;
import com.google.android.exoplayer2.upstream.RawResourceDataSource;
import com.google.android.exoplayer2.upstream.p324n0.AbstractC4525c;
import com.google.android.exoplayer2.upstream.p324n0.AbstractC4538k;
import com.google.android.exoplayer2.upstream.p324n0.C4533f;
import com.google.android.exoplayer2.upstream.p324n0.C4539l;
import com.google.android.exoplayer2.upstream.p324n0.C4550s;
import com.google.android.exoplayer2.upstream.p324n0.C4551t;
import com.just.agentweb.WebIndicator;
import java.io.File;
import java.util.Map;
import java.util.NavigableSet;
import p063c.p118i.p119a.p120a.C1585a1;
import p063c.p118i.p119a.p120a.p127h2.p128a.C1836b;
import p063c.p118i.p119a.p120a.p129i2.C1877h;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2198e0;
import p063c.p118i.p119a.p120a.p151m2.C2219k0;
import p063c.p118i.p119a.p120a.p151m2.C2280x;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: tv.danmaku.ijk.media.exo2.ExoSourceManager */
/* loaded from: classes2.dex */
public class ExoSourceManager {
    private static final long DEFAULT_MAX_SIZE = 536870912;
    private static final String TAG = "ExoSourceManager";
    public static final int TYPE_RTMP = 4;
    private static AbstractC4525c mCache = null;

    /* renamed from: s */
    private static boolean f28091s = false;

    /* renamed from: sExoMediaSourceInterceptListener */
    private static AbstractC7864xc9807453 f30971xf72d2580 = null;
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
        return AbstractC4538k.f17464a.mo15769a(new C4558r(Uri.parse(str)));
    }

    public static boolean cachePreView(Context context, File file, String str) {
        return resolveCacheState(getCacheSingleInstance(context, file), str);
    }

    public static void clearCache(Context context, File file, String str) {
        try {
            AbstractC4525c cacheSingleInstance = getCacheSingleInstance(context, file);
            if (!TextUtils.isEmpty(str)) {
                if (cacheSingleInstance == null) {
                    return;
                }
                removeCache(cacheSingleInstance, str);
            } else if (cacheSingleInstance != null) {
                for (String str2 : cacheSingleInstance.mo15778h()) {
                    removeCache(cacheSingleInstance, str2);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static synchronized AbstractC4525c getCacheSingleInstance(Context context, File file) {
        AbstractC4525c abstractC4525c;
        synchronized (ExoSourceManager.class) {
            String absolutePath = context.getCacheDir().getAbsolutePath();
            if (file != null) {
                absolutePath = file.getAbsolutePath();
            }
            if (mCache == null) {
                String str = absolutePath + File.separator + "exo";
                if (!C4551t.m19712u(new File(str))) {
                    mCache = new C4551t(new File(str), new C4550s(536870912L));
                }
            }
            abstractC4525c = mCache;
        }
        return abstractC4525c;
    }

    private AbstractC4554o.AbstractC4555a getDataSourceFactory(Context context, boolean z, String str) {
        return new C4567v(context, z ? null : new C4562t.C4564b(context).mo15880a(), getHttpDataSourceFactory(context, z, str));
    }

    private AbstractC4554o.AbstractC4555a getDataSourceFactoryCache(Context context, boolean z, boolean z2, File file, String str) {
        AbstractC4525c cacheSingleInstance;
        if (!z || (cacheSingleInstance = getCacheSingleInstance(context, file)) == null) {
            return getDataSourceFactory(context, z2, str);
        }
        this.isCached = resolveCacheState(cacheSingleInstance, this.mDataSource);
        return new C4533f(cacheSingleInstance, getDataSourceFactory(context, z2, str), 2);
    }

    /* renamed from: getExoMediaSourceInterceptListener */
    public static AbstractC7864xc9807453 m32900xbd427a3d() {
        return f30971xf72d2580;
    }

    public static int getHttpConnectTimeout() {
        return sHttpConnectTimeout;
    }

    private AbstractC4554o.AbstractC4555a getHttpDataSourceFactory(Context context, boolean z, String str) {
        AbstractC4476c0.AbstractC4477a c4571x;
        if (str == null) {
            str = C2458p0.m11963i0(context, TAG);
        }
        String str2 = str;
        int i = sHttpConnectTimeout;
        int i2 = i > 0 ? i : WebIndicator.MAX_UNIFORM_SPEED_DURATION;
        int i3 = sHttpReadTimeout;
        int i4 = i3 > 0 ? i3 : WebIndicator.MAX_UNIFORM_SPEED_DURATION;
        Map<String, String> map = this.mMapHeadData;
        boolean equals = (map == null || map.size() <= 0) ? false : "true".equals(this.mMapHeadData.get("allowCrossProtocolRedirects"));
        AbstractC7864xc9807453 abstractC7864xc9807453 = f30971xf72d2580;
        C4562t c4562t = null;
        if (abstractC7864xc9807453 != null) {
            if (!z) {
                c4562t = new C4562t.C4564b(this.mAppContext).mo15880a();
            }
            c4571x = abstractC7864xc9807453.getHttpDataSourceFactory(str2, c4562t, i2, i4, equals);
        } else {
            if (!z) {
                c4562t = new C4562t.C4564b(this.mAppContext).mo15880a();
            }
            c4571x = new C4571x(str2, c4562t, i2, i4, equals);
        }
        Map<String, String> map2 = this.mMapHeadData;
        if (map2 != null && map2.size() > 0) {
            for (Map.Entry<String, String> entry : this.mMapHeadData.entrySet()) {
                c4571x.mo15714b().mo15716b(entry.getKey(), entry.getValue());
            }
        }
        return c4571x;
    }

    public static int getHttpReadTimeout() {
        return sHttpReadTimeout;
    }

    public static int inferContentType(Uri uri, String str) {
        return C2458p0.m11969l0(uri, str);
    }

    @SuppressLint({"WrongConstant"})
    public static int inferContentType(String str, String str2) {
        String m11935U0 = C2458p0.m11935U0(str);
        if (m11935U0.startsWith("rtmp:")) {
            return 4;
        }
        return inferContentType(Uri.parse(m11935U0), str2);
    }

    @Deprecated
    public static boolean isSkipSSLChain() {
        return sSkipSSLChain;
    }

    public static ExoSourceManager newInstance(Context context, Map<String, String> map) {
        return new ExoSourceManager(context, map);
    }

    public static void removeCache(AbstractC4525c abstractC4525c, String str) {
        for (C4539l c4539l : abstractC4525c.mo15782l(buildCacheKey(str))) {
            try {
                abstractC4525c.mo15774d(c4539l);
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: resetExoMediaSourceInterceptListener */
    public static void m32899xf26a6d24() {
        f30971xf72d2580 = null;
    }

    private static boolean resolveCacheState(AbstractC4525c abstractC4525c, String str) {
        if (!TextUtils.isEmpty(str)) {
            String buildCacheKey = buildCacheKey(str);
            if (!TextUtils.isEmpty(buildCacheKey)) {
                NavigableSet<C4539l> mo15782l = abstractC4525c.mo15782l(buildCacheKey);
                if (mo15782l.size() != 0) {
                    long mo15842b = abstractC4525c.mo15772b(buildCacheKey).mo15842b("exo_len", -1L);
                    long j = 0;
                    for (C4539l c4539l : mo15782l) {
                        j += abstractC4525c.mo15776f(buildCacheKey, c4539l.f17466b, c4539l.f17467c);
                    }
                    if (j >= mo15842b) {
                        return true;
                    }
                }
            }
            return false;
        }
        return true;
    }

    /* renamed from: setExoMediaSourceInterceptListener */
    public static void m32898x9abfabb1(AbstractC7864xc9807453 abstractC7864xc9807453) {
        f30971xf72d2580 = abstractC7864xc9807453;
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

    public AbstractC2198e0 getMediaSource(String str, boolean z, boolean z2, boolean z3, File file, String str2) {
        AbstractC2198e0 mo15035a;
        AbstractC7864xc9807453 abstractC7864xc9807453 = f30971xf72d2580;
        AbstractC2198e0 mediaSource = abstractC7864xc9807453 != null ? abstractC7864xc9807453.getMediaSource(str, z, z2, z3, file) : null;
        if (mediaSource != null) {
            return mediaSource;
        }
        this.mDataSource = str;
        Uri parse = Uri.parse(str);
        C1585a1 m7766b = C1585a1.m7766b(parse);
        int inferContentType = inferContentType(str, str2);
        Map<String, String> map = this.mMapHeadData;
        String str3 = map != null ? map.get("User-Agent") : null;
        if ("android.resource".equals(parse.getScheme())) {
            C4558r c4558r = new C4558r(parse);
            final RawResourceDataSource rawResourceDataSource = new RawResourceDataSource(this.mAppContext);
            try {
                rawResourceDataSource.mo7588a(c4558r);
            } catch (RawResourceDataSource.C4468a e) {
                e.printStackTrace();
            }
            return new C2219k0.C2221b(new AbstractC4554o.AbstractC4555a() { // from class: tv.danmaku.ijk.media.exo2.ExoSourceManager.1
                {
                    ExoSourceManager.this = this;
                }

                @Override // com.google.android.exoplayer2.upstream.AbstractC4554o.AbstractC4555a
                /* renamed from: createDataSource */
                public AbstractC4554o mo33091createDataSource() {
                    return rawResourceDataSource;
                }
            }).mo8388a(m7766b);
        }
        if (inferContentType == 0) {
            C4251i.C4252a c4252a = new C4251i.C4252a(getDataSourceFactoryCache(this.mAppContext, z2, z, file, str3));
            Context context = this.mAppContext;
            mo15035a = new DashMediaSource.Factory(c4252a, new C4567v(context, (AbstractC4517l0) null, getHttpDataSourceFactory(context, z, str3))).mo15035a(m7766b);
        } else if (inferContentType != 1) {
            mo15035a = inferContentType != 2 ? inferContentType != 4 ? new C2219k0.C2221b(getDataSourceFactoryCache(this.mAppContext, z2, z, file, str3), new C1877h()).mo8388a(m7766b) : new C2219k0.C2221b(new C1836b(null), new C1877h()).mo8388a(m7766b) : new HlsMediaSource.Factory(getDataSourceFactoryCache(this.mAppContext, z2, z, file, str3)).mo15176a(m7766b);
        } else {
            C4347b.C4348a c4348a = new C4347b.C4348a(getDataSourceFactoryCache(this.mAppContext, z2, z, file, str3));
            Context context2 = this.mAppContext;
            mo15035a = new SsMediaSource.Factory(c4348a, new C4567v(context2, (AbstractC4517l0) null, getHttpDataSourceFactory(context2, z, str3))).mo15313a(m7766b);
        }
        return z3 ? new C2280x(mo15035a) : mo15035a;
    }

    public boolean hadCached() {
        return this.isCached;
    }

    public void release() {
        this.isCached = false;
        AbstractC4525c abstractC4525c = mCache;
        if (abstractC4525c != null) {
            try {
                abstractC4525c.release();
                mCache = null;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}

package tv.danmaku.ijk.media.exo2;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.exoplayer2.source.dash.C4273i;
import com.google.android.exoplayer2.source.dash.DashMediaSource;
import com.google.android.exoplayer2.source.hls.HlsMediaSource;
import com.google.android.exoplayer2.source.smoothstreaming.C4369b;
import com.google.android.exoplayer2.source.smoothstreaming.SsMediaSource;
import com.google.android.exoplayer2.upstream.AbstractC4498c0;
import com.google.android.exoplayer2.upstream.AbstractC4539l0;
import com.google.android.exoplayer2.upstream.AbstractC4576o;
import com.google.android.exoplayer2.upstream.C4580r;
import com.google.android.exoplayer2.upstream.C4584t;
import com.google.android.exoplayer2.upstream.C4589v;
import com.google.android.exoplayer2.upstream.C4593x;
import com.google.android.exoplayer2.upstream.RawResourceDataSource;
import com.google.android.exoplayer2.upstream.p323n0.AbstractC4547c;
import com.google.android.exoplayer2.upstream.p323n0.AbstractC4560k;
import com.google.android.exoplayer2.upstream.p323n0.C4555f;
import com.google.android.exoplayer2.upstream.p323n0.C4561l;
import com.google.android.exoplayer2.upstream.p323n0.C4572s;
import com.google.android.exoplayer2.upstream.p323n0.C4573t;
import com.just.agentweb.WebIndicator;
import java.io.File;
import java.util.Map;
import java.util.NavigableSet;
import p063c.p118i.p119a.p120a.C1603a1;
import p063c.p118i.p119a.p120a.p127h2.p128a.C1854b;
import p063c.p118i.p119a.p120a.p129i2.C1895h;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2216e0;
import p063c.p118i.p119a.p120a.p151m2.C2237k0;
import p063c.p118i.p119a.p120a.p151m2.C2298x;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* loaded from: classes2.dex */
public class ExoSourceManager {
    private static final long DEFAULT_MAX_SIZE = 536870912;
    private static final String TAG = "ExoSourceManager";
    public static final int TYPE_RTMP = 4;
    private static AbstractC4547c mCache = null;

    /* renamed from: s */
    private static boolean f30942s = false;

    /* renamed from: sExoMediaSourceInterceptListener */
    private static AbstractC7833xc9807453 f30943xf72d2580 = null;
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
        return AbstractC4560k.f17477a.mo11154a(new C4580r(Uri.parse(str)));
    }

    public static boolean cachePreView(Context context, File file, String str) {
        return resolveCacheState(getCacheSingleInstance(context, file), str);
    }

    public static void clearCache(Context context, File file, String str) {
        try {
            AbstractC4547c cacheSingleInstance = getCacheSingleInstance(context, file);
            if (!TextUtils.isEmpty(str)) {
                if (cacheSingleInstance == null) {
                    return;
                }
                removeCache(cacheSingleInstance, str);
            } else if (cacheSingleInstance != null) {
                for (String str2 : cacheSingleInstance.mo11053h()) {
                    removeCache(cacheSingleInstance, str2);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static synchronized AbstractC4547c getCacheSingleInstance(Context context, File file) {
        AbstractC4547c abstractC4547c;
        synchronized (ExoSourceManager.class) {
            String absolutePath = context.getCacheDir().getAbsolutePath();
            if (file != null) {
                absolutePath = file.getAbsolutePath();
            }
            if (mCache == null) {
                String str = absolutePath + File.separator + "exo";
                if (!C4573t.m11040u(new File(str))) {
                    mCache = new C4573t(new File(str), new C4572s(536870912L));
                }
            }
            abstractC4547c = mCache;
        }
        return abstractC4547c;
    }

    private AbstractC4576o.AbstractC4577a getDataSourceFactory(Context context, boolean z, String str) {
        return new C4589v(context, z ? null : new C4584t.C4586b(context).m10984a(), getHttpDataSourceFactory(context, z, str));
    }

    private AbstractC4576o.AbstractC4577a getDataSourceFactoryCache(Context context, boolean z, boolean z2, File file, String str) {
        AbstractC4547c cacheSingleInstance;
        if (!z || (cacheSingleInstance = getCacheSingleInstance(context, file)) == null) {
            return getDataSourceFactory(context, z2, str);
        }
        this.isCached = resolveCacheState(cacheSingleInstance, this.mDataSource);
        return new C4555f(cacheSingleInstance, getDataSourceFactory(context, z2, str), 2);
    }

    /* renamed from: getExoMediaSourceInterceptListener */
    public static AbstractC7833xc9807453 m16xbd427a3d() {
        return f30943xf72d2580;
    }

    public static int getHttpConnectTimeout() {
        return sHttpConnectTimeout;
    }

    private AbstractC4576o.AbstractC4577a getHttpDataSourceFactory(Context context, boolean z, String str) {
        AbstractC4498c0.AbstractC4499a c4593x;
        if (str == null) {
            str = C2476p0.m17386i0(context, TAG);
        }
        String str2 = str;
        int i = sHttpConnectTimeout;
        int i2 = i > 0 ? i : WebIndicator.MAX_UNIFORM_SPEED_DURATION;
        int i3 = sHttpReadTimeout;
        int i4 = i3 > 0 ? i3 : WebIndicator.MAX_UNIFORM_SPEED_DURATION;
        Map<String, String> map = this.mMapHeadData;
        boolean equals = (map == null || map.size() <= 0) ? false : "true".equals(this.mMapHeadData.get("allowCrossProtocolRedirects"));
        AbstractC7833xc9807453 abstractC7833xc9807453 = f30943xf72d2580;
        C4584t c4584t = null;
        if (abstractC7833xc9807453 != null) {
            if (!z) {
                c4584t = new C4584t.C4586b(this.mAppContext).m10984a();
            }
            c4593x = abstractC7833xc9807453.getHttpDataSourceFactory(str2, c4584t, i2, i4, equals);
        } else {
            if (!z) {
                c4584t = new C4584t.C4586b(this.mAppContext).m10984a();
            }
            c4593x = new C4593x(str2, c4584t, i2, i4, equals);
        }
        Map<String, String> map2 = this.mMapHeadData;
        if (map2 != null && map2.size() > 0) {
            for (Map.Entry<String, String> entry : this.mMapHeadData.entrySet()) {
                c4593x.m11238b().m11236b(entry.getKey(), entry.getValue());
            }
        }
        return c4593x;
    }

    public static int getHttpReadTimeout() {
        return sHttpReadTimeout;
    }

    public static int inferContentType(Uri uri, String str) {
        return C2476p0.m17380l0(uri, str);
    }

    @SuppressLint({"WrongConstant"})
    public static int inferContentType(String str, String str2) {
        String m17414U0 = C2476p0.m17414U0(str);
        if (m17414U0.startsWith("rtmp:")) {
            return 4;
        }
        return inferContentType(Uri.parse(m17414U0), str2);
    }

    @Deprecated
    public static boolean isSkipSSLChain() {
        return sSkipSSLChain;
    }

    public static ExoSourceManager newInstance(Context context, Map<String, String> map) {
        return new ExoSourceManager(context, map);
    }

    public static void removeCache(AbstractC4547c abstractC4547c, String str) {
        for (C4561l c4561l : abstractC4547c.mo11049l(buildCacheKey(str))) {
            try {
                abstractC4547c.mo11057d(c4561l);
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: resetExoMediaSourceInterceptListener */
    public static void m15xf26a6d24() {
        f30943xf72d2580 = null;
    }

    private static boolean resolveCacheState(AbstractC4547c abstractC4547c, String str) {
        if (!TextUtils.isEmpty(str)) {
            String buildCacheKey = buildCacheKey(str);
            if (!TextUtils.isEmpty(buildCacheKey)) {
                NavigableSet<C4561l> mo11049l = abstractC4547c.mo11049l(buildCacheKey);
                if (mo11049l.size() != 0) {
                    long mo11083b = abstractC4547c.mo11059b(buildCacheKey).mo11083b("exo_len", -1L);
                    long j = 0;
                    for (C4561l c4561l : mo11049l) {
                        j += abstractC4547c.mo11055f(buildCacheKey, c4561l.f17479b, c4561l.f17480c);
                    }
                    if (j >= mo11083b) {
                        return true;
                    }
                }
            }
            return false;
        }
        return true;
    }

    /* renamed from: setExoMediaSourceInterceptListener */
    public static void m14x9abfabb1(AbstractC7833xc9807453 abstractC7833xc9807453) {
        f30943xf72d2580 = abstractC7833xc9807453;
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

    public AbstractC2216e0 getMediaSource(String str, boolean z, boolean z2, boolean z3, File file, String str2) {
        AbstractC2216e0 m12229a;
        AbstractC7833xc9807453 abstractC7833xc9807453 = f30943xf72d2580;
        AbstractC2216e0 mediaSource = abstractC7833xc9807453 != null ? abstractC7833xc9807453.getMediaSource(str, z, z2, z3, file) : null;
        if (mediaSource != null) {
            return mediaSource;
        }
        this.mDataSource = str;
        Uri parse = Uri.parse(str);
        C1603a1 m20350b = C1603a1.m20350b(parse);
        int inferContentType = inferContentType(str, str2);
        Map<String, String> map = this.mMapHeadData;
        String str3 = map != null ? map.get("User-Agent") : null;
        if ("android.resource".equals(parse.getScheme())) {
            C4580r c4580r = new C4580r(parse);
            final RawResourceDataSource rawResourceDataSource = new RawResourceDataSource(this.mAppContext);
            try {
                rawResourceDataSource.mo7225a(c4580r);
            } catch (RawResourceDataSource.C4490a e) {
                e.printStackTrace();
            }
            return new C2237k0.C2239b(new AbstractC4576o.AbstractC4577a() { // from class: tv.danmaku.ijk.media.exo2.ExoSourceManager.1
                {
                    ExoSourceManager.this = this;
                }

                @Override // com.google.android.exoplayer2.upstream.AbstractC4576o.AbstractC4577a
                /* renamed from: createDataSource */
                public AbstractC4576o mo26626createDataSource() {
                    return rawResourceDataSource;
                }
            }).m18370a(m20350b);
        }
        if (inferContentType == 0) {
            C4273i.C4274a c4274a = new C4273i.C4274a(getDataSourceFactoryCache(this.mAppContext, z2, z, file, str3));
            Context context = this.mAppContext;
            m12229a = new DashMediaSource.Factory(c4274a, new C4589v(context, (AbstractC4539l0) null, getHttpDataSourceFactory(context, z, str3))).m12229a(m20350b);
        } else if (inferContentType != 1) {
            m12229a = inferContentType != 2 ? inferContentType != 4 ? new C2237k0.C2239b(getDataSourceFactoryCache(this.mAppContext, z2, z, file, str3), new C1895h()).m18370a(m20350b) : new C2237k0.C2239b(new C1854b(null), new C1895h()).m18370a(m20350b) : new HlsMediaSource.Factory(getDataSourceFactoryCache(this.mAppContext, z2, z, file, str3)).m12016a(m20350b);
        } else {
            C4369b.C4370a c4370a = new C4369b.C4370a(getDataSourceFactoryCache(this.mAppContext, z2, z, file, str3));
            Context context2 = this.mAppContext;
            m12229a = new SsMediaSource.Factory(c4370a, new C4589v(context2, (AbstractC4539l0) null, getHttpDataSourceFactory(context2, z, str3))).m11738a(m20350b);
        }
        return z3 ? new C2298x(m12229a) : m12229a;
    }

    public boolean hadCached() {
        return this.isCached;
    }

    public void release() {
        this.isCached = false;
        AbstractC4547c abstractC4547c = mCache;
        if (abstractC4547c != null) {
            try {
                abstractC4547c.release();
                mCache = null;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}

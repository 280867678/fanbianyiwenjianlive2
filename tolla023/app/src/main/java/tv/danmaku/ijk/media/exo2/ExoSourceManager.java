package tv.danmaku.ijk.media.exo2;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.exoplayer2.source.dash.C4346i;
import com.google.android.exoplayer2.source.dash.DashMediaSource;
import com.google.android.exoplayer2.source.hls.HlsMediaSource;
import com.google.android.exoplayer2.source.smoothstreaming.C4442b;
import com.google.android.exoplayer2.source.smoothstreaming.SsMediaSource;
import com.google.android.exoplayer2.upstream.AbstractC4571c0;
import com.google.android.exoplayer2.upstream.AbstractC4612l0;
import com.google.android.exoplayer2.upstream.AbstractC4649o;
import com.google.android.exoplayer2.upstream.C4653r;
import com.google.android.exoplayer2.upstream.C4657t;
import com.google.android.exoplayer2.upstream.C4662v;
import com.google.android.exoplayer2.upstream.C4666x;
import com.google.android.exoplayer2.upstream.RawResourceDataSource;
import com.google.android.exoplayer2.upstream.p328n0.AbstractC4620c;
import com.google.android.exoplayer2.upstream.p328n0.AbstractC4633k;
import com.google.android.exoplayer2.upstream.p328n0.C4628f;
import com.google.android.exoplayer2.upstream.p328n0.C4634l;
import com.google.android.exoplayer2.upstream.p328n0.C4645s;
import com.google.android.exoplayer2.upstream.p328n0.C4646t;
import com.just.agentweb.WebIndicator;
import java.io.File;
import java.util.Map;
import java.util.NavigableSet;
import p063c.p120j.p121a.p122a.C1627a1;
import p063c.p120j.p121a.p122a.p129h2.p130a.C1878b;
import p063c.p120j.p121a.p122a.p131i2.C1919h;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2240e0;
import p063c.p120j.p121a.p122a.p153m2.C2261k0;
import p063c.p120j.p121a.p122a.p153m2.C2322x;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* loaded from: classes2.dex */
public class ExoSourceManager {
    private static final long DEFAULT_MAX_SIZE = 536870912;
    private static final String TAG = "ExoSourceManager";
    public static final int TYPE_RTMP = 4;
    private static AbstractC4620c mCache = null;

    /* renamed from: s */
    private static boolean f31840s = false;

    /* renamed from: sExoMediaSourceInterceptListener */
    private static AbstractC8209xc9807453 f31841xf72d2580 = null;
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
        return AbstractC4633k.f17650a.mo12064a(new C4653r(Uri.parse(str)));
    }

    public static boolean cachePreView(Context context, File file, String str) {
        return resolveCacheState(getCacheSingleInstance(context, file), str);
    }

    public static void clearCache(Context context, File file, String str) {
        try {
            AbstractC4620c cacheSingleInstance = getCacheSingleInstance(context, file);
            if (!TextUtils.isEmpty(str)) {
                if (cacheSingleInstance == null) {
                    return;
                }
                removeCache(cacheSingleInstance, str);
            } else if (cacheSingleInstance != null) {
                for (String str2 : cacheSingleInstance.mo11963h()) {
                    removeCache(cacheSingleInstance, str2);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static synchronized AbstractC4620c getCacheSingleInstance(Context context, File file) {
        AbstractC4620c abstractC4620c;
        synchronized (ExoSourceManager.class) {
            String absolutePath = context.getCacheDir().getAbsolutePath();
            if (file != null) {
                absolutePath = file.getAbsolutePath();
            }
            if (mCache == null) {
                String str = absolutePath + File.separator + "exo";
                if (!C4646t.m11950u(new File(str))) {
                    mCache = new C4646t(new File(str), new C4645s(536870912L));
                }
            }
            abstractC4620c = mCache;
        }
        return abstractC4620c;
    }

    private AbstractC4649o.AbstractC4650a getDataSourceFactory(Context context, boolean z, String str) {
        return new C4662v(context, z ? null : new C4657t.C4659b(context).m11894a(), getHttpDataSourceFactory(context, z, str));
    }

    private AbstractC4649o.AbstractC4650a getDataSourceFactoryCache(Context context, boolean z, boolean z2, File file, String str) {
        AbstractC4620c cacheSingleInstance;
        if (!z || (cacheSingleInstance = getCacheSingleInstance(context, file)) == null) {
            return getDataSourceFactory(context, z2, str);
        }
        this.isCached = resolveCacheState(cacheSingleInstance, this.mDataSource);
        return new C4628f(cacheSingleInstance, getDataSourceFactory(context, z2, str), 2);
    }

    /* renamed from: getExoMediaSourceInterceptListener */
    public static AbstractC8209xc9807453 m16xbd427a3d() {
        return f31841xf72d2580;
    }

    public static int getHttpConnectTimeout() {
        return sHttpConnectTimeout;
    }

    private AbstractC4649o.AbstractC4650a getHttpDataSourceFactory(Context context, boolean z, String str) {
        AbstractC4571c0.AbstractC4572a c4666x;
        if (str == null) {
            str = C2500p0.m18393i0(context, TAG);
        }
        String str2 = str;
        int i = sHttpConnectTimeout;
        int i2 = i > 0 ? i : WebIndicator.MAX_UNIFORM_SPEED_DURATION;
        int i3 = sHttpReadTimeout;
        int i4 = i3 > 0 ? i3 : WebIndicator.MAX_UNIFORM_SPEED_DURATION;
        Map<String, String> map = this.mMapHeadData;
        boolean equals = (map == null || map.size() <= 0) ? false : "true".equals(this.mMapHeadData.get("allowCrossProtocolRedirects"));
        AbstractC8209xc9807453 abstractC8209xc9807453 = f31841xf72d2580;
        C4657t c4657t = null;
        if (abstractC8209xc9807453 != null) {
            if (!z) {
                c4657t = new C4657t.C4659b(this.mAppContext).m11894a();
            }
            c4666x = abstractC8209xc9807453.getHttpDataSourceFactory(str2, c4657t, i2, i4, equals);
        } else {
            if (!z) {
                c4657t = new C4657t.C4659b(this.mAppContext).m11894a();
            }
            c4666x = new C4666x(str2, c4657t, i2, i4, equals);
        }
        Map<String, String> map2 = this.mMapHeadData;
        if (map2 != null && map2.size() > 0) {
            for (Map.Entry<String, String> entry : this.mMapHeadData.entrySet()) {
                c4666x.m12148b().m12146b(entry.getKey(), entry.getValue());
            }
        }
        return c4666x;
    }

    public static int getHttpReadTimeout() {
        return sHttpReadTimeout;
    }

    public static int inferContentType(Uri uri, String str) {
        return C2500p0.m18387l0(uri, str);
    }

    @SuppressLint({"WrongConstant"})
    public static int inferContentType(String str, String str2) {
        String m18421U0 = C2500p0.m18421U0(str);
        if (m18421U0.startsWith("rtmp:")) {
            return 4;
        }
        return inferContentType(Uri.parse(m18421U0), str2);
    }

    @Deprecated
    public static boolean isSkipSSLChain() {
        return sSkipSSLChain;
    }

    public static ExoSourceManager newInstance(Context context, Map<String, String> map) {
        return new ExoSourceManager(context, map);
    }

    public static void removeCache(AbstractC4620c abstractC4620c, String str) {
        for (C4634l c4634l : abstractC4620c.mo11959l(buildCacheKey(str))) {
            try {
                abstractC4620c.mo11967d(c4634l);
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: resetExoMediaSourceInterceptListener */
    public static void m15xf26a6d24() {
        f31841xf72d2580 = null;
    }

    private static boolean resolveCacheState(AbstractC4620c abstractC4620c, String str) {
        if (!TextUtils.isEmpty(str)) {
            String buildCacheKey = buildCacheKey(str);
            if (!TextUtils.isEmpty(buildCacheKey)) {
                NavigableSet<C4634l> mo11959l = abstractC4620c.mo11959l(buildCacheKey);
                if (mo11959l.size() != 0) {
                    long mo11993b = abstractC4620c.mo11969b(buildCacheKey).mo11993b("exo_len", -1L);
                    long j = 0;
                    for (C4634l c4634l : mo11959l) {
                        j += abstractC4620c.mo11965f(buildCacheKey, c4634l.f17652b, c4634l.f17653c);
                    }
                    if (j >= mo11993b) {
                        return true;
                    }
                }
            }
            return false;
        }
        return true;
    }

    /* renamed from: setExoMediaSourceInterceptListener */
    public static void m14x9abfabb1(AbstractC8209xc9807453 abstractC8209xc9807453) {
        f31841xf72d2580 = abstractC8209xc9807453;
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

    public AbstractC2240e0 getMediaSource(String str, boolean z, boolean z2, boolean z3, File file, String str2) {
        AbstractC2240e0 m13139a;
        AbstractC8209xc9807453 abstractC8209xc9807453 = f31841xf72d2580;
        AbstractC2240e0 mediaSource = abstractC8209xc9807453 != null ? abstractC8209xc9807453.getMediaSource(str, z, z2, z3, file) : null;
        if (mediaSource != null) {
            return mediaSource;
        }
        this.mDataSource = str;
        Uri parse = Uri.parse(str);
        C1627a1 m21357b = C1627a1.m21357b(parse);
        int inferContentType = inferContentType(str, str2);
        Map<String, String> map = this.mMapHeadData;
        String str3 = map != null ? map.get("User-Agent") : null;
        if ("android.resource".equals(parse.getScheme())) {
            C4653r c4653r = new C4653r(parse);
            final RawResourceDataSource rawResourceDataSource = new RawResourceDataSource(this.mAppContext);
            try {
                rawResourceDataSource.mo7986a(c4653r);
            } catch (RawResourceDataSource.C4563a e) {
                e.printStackTrace();
            }
            return new C2261k0.C2263b(new AbstractC4649o.AbstractC4650a() { // from class: tv.danmaku.ijk.media.exo2.ExoSourceManager.1
                {
                    ExoSourceManager.this = this;
                }

                @Override // com.google.android.exoplayer2.upstream.AbstractC4649o.AbstractC4650a
                /* renamed from: createDataSource */
                public AbstractC4649o mo27661createDataSource() {
                    return rawResourceDataSource;
                }
            }).m19377a(m21357b);
        }
        if (inferContentType == 0) {
            C4346i.C4347a c4347a = new C4346i.C4347a(getDataSourceFactoryCache(this.mAppContext, z2, z, file, str3));
            Context context = this.mAppContext;
            m13139a = new DashMediaSource.Factory(c4347a, new C4662v(context, (AbstractC4612l0) null, getHttpDataSourceFactory(context, z, str3))).m13139a(m21357b);
        } else if (inferContentType != 1) {
            m13139a = inferContentType != 2 ? inferContentType != 4 ? new C2261k0.C2263b(getDataSourceFactoryCache(this.mAppContext, z2, z, file, str3), new C1919h()).m19377a(m21357b) : new C2261k0.C2263b(new C1878b(null), new C1919h()).m19377a(m21357b) : new HlsMediaSource.Factory(getDataSourceFactoryCache(this.mAppContext, z2, z, file, str3)).m12926a(m21357b);
        } else {
            C4442b.C4443a c4443a = new C4442b.C4443a(getDataSourceFactoryCache(this.mAppContext, z2, z, file, str3));
            Context context2 = this.mAppContext;
            m13139a = new SsMediaSource.Factory(c4443a, new C4662v(context2, (AbstractC4612l0) null, getHttpDataSourceFactory(context2, z, str3))).m12648a(m21357b);
        }
        return z3 ? new C2322x(m13139a) : m13139a;
    }

    public boolean hadCached() {
        return this.isCached;
    }

    public void release() {
        this.isCached = false;
        AbstractC4620c abstractC4620c = mCache;
        if (abstractC4620c != null) {
            try {
                abstractC4620c.release();
                mCache = null;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}

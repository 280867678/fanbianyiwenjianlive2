package tv.danmaku.ijk.media.exo2;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import com.google.android.exoplayer2.upstream.cache.Cache;
import e.j.a.a.r0.j0.e;
import e.j.a.a.r0.j0.h;
import e.j.a.a.r0.k0.l;
import e.j.a.a.r0.l0.b;
import e.j.a.a.r0.l0.e;
import e.j.a.a.r0.v;
import e.j.a.a.r0.x;
import e.j.a.a.r0.z;
import e.j.a.a.v0.b0.d;
import e.j.a.a.v0.b0.g;
import e.j.a.a.v0.b0.h;
import e.j.a.a.v0.b0.o;
import e.j.a.a.v0.b0.p;
import e.j.a.a.v0.j;
import e.j.a.a.v0.n;
import e.j.a.a.v0.r;
import e.j.a.a.w0.i0;
import java.io.File;
import java.util.Map;
import java.util.NavigableSet;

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
                    h.a(cacheSingleInstance, h.a(Uri.parse(str)));
                }
            } else if (cacheSingleInstance != null) {
                for (String str2 : cacheSingleInstance.a()) {
                    h.a(cacheSingleInstance, str2);
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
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
                if (!p.b(new File(str))) {
                    mCache = new p(new File(str), new o(536870912L));
                }
            }
            cache = mCache;
        }
        return cache;
    }

    private j.a getDataSourceFactory(Context context, boolean z) {
        return new e.j.a.a.v0.p(context, z ? null : new n(), getHttpDataSourceFactory(context, z));
    }

    private j.a getDataSourceFactoryCache(Context context, boolean z, boolean z2, File file) {
        Cache cacheSingleInstance;
        if (!z || (cacheSingleInstance = getCacheSingleInstance(context, file)) == null) {
            return getDataSourceFactory(context, z2);
        }
        this.isCached = resolveCacheState(cacheSingleInstance, this.mDataSource);
        return new d(cacheSingleInstance, getDataSourceFactory(context, z2), 2);
    }

    public static ExoMediaSourceInterceptListener getExoMediaSourceInterceptListener() {
        return sExoMediaSourceInterceptListener;
    }

    private j.a getHttpDataSourceFactory(Context context, boolean z) {
        r rVar = new r(i0.a(context, TAG), z ? null : new n());
        Map<String, String> map = this.mMapHeadData;
        if (map != null && map.size() > 0) {
            for (Map.Entry<String, String> entry : this.mMapHeadData.entrySet()) {
                rVar.b().a(entry.getKey(), entry.getValue());
            }
        }
        return rVar;
    }

    @SuppressLint({"WrongConstant"})
    public static int inferContentType(String str, @Nullable String str2) {
        String j = i0.j(str);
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
        String a2 = h.a(Uri.parse(str));
        if (!TextUtils.isEmpty(a2)) {
            NavigableSet<g> c2 = cache.c(a2);
            if (c2.size() != 0) {
                long b2 = cache.b(a2);
                long j = 0;
                for (g gVar : c2) {
                    j += cache.b(a2, gVar.f10695c, gVar.f10696d);
                }
                if (j >= b2) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void setExoMediaSourceInterceptListener(ExoMediaSourceInterceptListener exoMediaSourceInterceptListener) {
        sExoMediaSourceInterceptListener = exoMediaSourceInterceptListener;
    }

    public z getMediaSource(String str, boolean z, boolean z2, boolean z3, File file, @Nullable String str2) {
        z zVar;
        ExoMediaSourceInterceptListener exoMediaSourceInterceptListener = sExoMediaSourceInterceptListener;
        z mediaSource = exoMediaSourceInterceptListener != null ? exoMediaSourceInterceptListener.getMediaSource(str, z, z2, z3, file) : null;
        if (mediaSource != null) {
            return mediaSource;
        }
        this.mDataSource = str;
        Uri parse = Uri.parse(str);
        int inferContentType = inferContentType(str, str2);
        if (inferContentType == 0) {
            h.a aVar = new h.a(getDataSourceFactoryCache(this.mAppContext, z2, z, file));
            Context context = this.mAppContext;
            zVar = new e.d(aVar, new e.j.a.a.v0.p(context, null, getHttpDataSourceFactory(context, z))).a(parse);
        } else if (inferContentType == 1) {
            b.a aVar2 = new b.a(getDataSourceFactoryCache(this.mAppContext, z2, z, file));
            Context context2 = this.mAppContext;
            zVar = new e.b(aVar2, new e.j.a.a.v0.p(context2, null, getHttpDataSourceFactory(context2, z))).a(parse);
        } else if (inferContentType == 2) {
            zVar = new l.b(getDataSourceFactoryCache(this.mAppContext, z2, z, file)).a(parse);
        } else if (inferContentType != 4) {
            v.b bVar = new v.b(getDataSourceFactoryCache(this.mAppContext, z2, z, file));
            bVar.a(new e.j.a.a.m0.e());
            zVar = bVar.a(parse);
        } else {
            v.b bVar2 = new v.b(new e.j.a.a.l0.a.b(null));
            bVar2.a(new e.j.a.a.m0.e());
            zVar = bVar2.a(parse);
        }
        return z3 ? new x(zVar) : zVar;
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
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public static int inferContentType(Uri uri, @Nullable String str) {
        return i0.a(uri, str);
    }
}

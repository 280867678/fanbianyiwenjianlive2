package tv.danmaku.ijk.media.exo2;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.exoplayer2.extractor.AbstractC6193h;
import com.google.android.exoplayer2.extractor.C6106c;
import com.google.android.exoplayer2.p195d.p196a.C6043d;
import com.google.android.exoplayer2.source.AbstractC6541s;
import com.google.android.exoplayer2.source.C6530o;
import com.google.android.exoplayer2.source.C6536q;
import com.google.android.exoplayer2.source.dash.C6437d;
import com.google.android.exoplayer2.source.dash.C6452h;
import com.google.android.exoplayer2.source.hls.C6492k;
import com.google.android.exoplayer2.source.smoothstreaming.C6549b;
import com.google.android.exoplayer2.source.smoothstreaming.C6555f;
import com.google.android.exoplayer2.upstream.AbstractC6782h;
import com.google.android.exoplayer2.upstream.AbstractC6805x;
import com.google.android.exoplayer2.upstream.C6788l;
import com.google.android.exoplayer2.upstream.C6792n;
import com.google.android.exoplayer2.upstream.C6794p;
import com.google.android.exoplayer2.upstream.cache.C6759c;
import com.google.android.exoplayer2.upstream.cache.C6761e;
import com.google.android.exoplayer2.upstream.cache.C6762f;
import com.google.android.exoplayer2.upstream.cache.C6772n;
import com.google.android.exoplayer2.upstream.cache.C6774p;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.exoplayer2.util.C6812ad;
import java.io.File;
import java.util.Map;
import java.util.NavigableSet;

/* loaded from: classes.dex */
public class ExoSourceManager {
    private static final long DEFAULT_MAX_SIZE = 536870912;
    private static final String TAG = "ExoSourceManager";
    public static final int TYPE_RTMP = 4;
    protected static Cache mCache;
    private boolean isCached = false;
    protected Context mAppContext;
    protected String mDataSource;
    protected Map<String, String> mMapHeadData;

    public static ExoSourceManager newInstance(Context context, Map<String, String> map) {
        return new ExoSourceManager(context, map);
    }

    private ExoSourceManager(Context context, Map<String, String> map) {
        this.mAppContext = context.getApplicationContext();
        this.mMapHeadData = map;
    }

    public AbstractC6541s getMediaSource(String str, boolean z, boolean z2, boolean z3, File file) {
        AbstractC6541s sVar;
        this.mDataSource = str;
        Uri parse = Uri.parse(str);
        int inferContentType = inferContentType(str);
        if (inferContentType == 0) {
            C6452h.C6453a aVar = new C6452h.C6453a(getDataSourceFactoryCache(this.mAppContext, z2, z, file));
            Context context = this.mAppContext;
            sVar = new C6437d.C6442c(aVar, new C6792n(context, (AbstractC6805x<? super AbstractC6782h>) null, getHttpDataSourceFactory(context, z))).mo48909b(parse);
        } else if (inferContentType == 1) {
            C6549b.C6550a aVar2 = new C6549b.C6550a(getDataSourceFactoryCache(this.mAppContext, z2, z, file));
            Context context2 = this.mAppContext;
            sVar = new C6555f.C6557a(aVar2, new C6792n(context2, (AbstractC6805x<? super AbstractC6782h>) null, getHttpDataSourceFactory(context2, z))).mo48909b(parse);
        } else if (inferContentType == 2) {
            sVar = new C6492k.C6494a(getDataSourceFactoryCache(this.mAppContext, z2, z, file)).mo48909b(parse);
        } else if (inferContentType != 4) {
            sVar = new C6530o.C6534c(getDataSourceFactoryCache(this.mAppContext, z2, z, file)).m48998a((AbstractC6193h) new C6106c()).mo48909b(parse);
        } else {
            sVar = new C6530o.C6534c(new C6043d(null)).m48998a((AbstractC6193h) new C6106c()).mo48909b(parse);
        }
        return z3 ? new C6536q(sVar) : sVar;
    }

    public static int inferContentType(String str) {
        String d = C6812ad.m47737d(str);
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

    public static synchronized Cache getCacheSingleInstance(Context context, File file) {
        Cache cache;
        synchronized (ExoSourceManager.class) {
            String absolutePath = context.getCacheDir().getAbsolutePath();
            if (file != null) {
                absolutePath = file.getAbsolutePath();
            }
            if (mCache == null) {
                String str = absolutePath + File.separator + "exo";
                if (!C6774p.m47938b(new File(str))) {
                    mCache = new C6774p(new File(str), new C6772n(536870912L));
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
                cache.mo47954a();
                mCache = null;
            } catch (Cache.CacheException e) {
                e.printStackTrace();
            }
        }
    }

    public static void clearCache(Context context, File file, String str) {
        try {
            Cache cacheSingleInstance = getCacheSingleInstance(context, file);
            if (!TextUtils.isEmpty(str)) {
                if (cacheSingleInstance != null) {
                    C6762f.m48030a(cacheSingleInstance, C6762f.m48031a(Uri.parse(str)));
                }
            } else if (cacheSingleInstance != null) {
                for (String str2 : cacheSingleInstance.mo47942b()) {
                    C6762f.m48030a(cacheSingleInstance, str2);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static boolean cachePreView(Context context, File file, String str) {
        return resolveCacheState(getCacheSingleInstance(context, file), str);
    }

    public boolean hadCached() {
        return this.isCached;
    }

    private AbstractC6782h.AbstractC6783a getDataSourceFactoryCache(Context context, boolean z, boolean z2, File file) {
        Cache cacheSingleInstance;
        if (!z || (cacheSingleInstance = getCacheSingleInstance(context, file)) == null) {
            return getDataSourceFactory(context, z2);
        }
        this.isCached = resolveCacheState(cacheSingleInstance, this.mDataSource);
        return new C6759c(cacheSingleInstance, getDataSourceFactory(context, z2), 2);
    }

    private AbstractC6782h.AbstractC6783a getDataSourceFactory(Context context, boolean z) {
        return new C6792n(context, z ? null : new C6788l(), getHttpDataSourceFactory(context, z));
    }

    private AbstractC6782h.AbstractC6783a getHttpDataSourceFactory(Context context, boolean z) {
        C6794p pVar = new C6794p(C6812ad.m47788a(context, TAG), z ? null : new C6788l());
        Map<String, String> map = this.mMapHeadData;
        if (map != null && map.size() > 0) {
            for (Map.Entry<String, String> entry : this.mMapHeadData.entrySet()) {
                pVar.mo48086c().m48082a(entry.getKey(), entry.getValue());
            }
        }
        return pVar;
    }

    private static boolean resolveCacheState(Cache cache, String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        String a = C6762f.m48031a(Uri.parse(str));
        if (!TextUtils.isEmpty(a)) {
            NavigableSet<C6761e> a2 = cache.mo47947a(a);
            if (a2.size() != 0) {
                long b = cache.mo47937b(a);
                long j = 0;
                for (C6761e eVar : a2) {
                    j += cache.mo47928c(a, eVar.f22268b, eVar.f22269c);
                }
                if (j >= b) {
                    return true;
                }
            }
        }
        return false;
    }
}

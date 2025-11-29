package xyz.doikki.videoplayer.exo;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.exoplayer2.source.dash.DashMediaSource;
import com.google.android.exoplayer2.source.hls.HlsMediaSource;
import com.google.android.exoplayer2.source.rtsp.RtspMediaSource;
import com.google.android.exoplayer2.upstream.DefaultHttpDataSource;
import java.io.File;
import java.lang.reflect.Field;
import java.util.Map;
import java.util.Objects;
import tencent.p056b5.DefaultDrmSessionManagerProvider;
import tencent.p088c5.RtmpDataSourceFactory;
import tencent.p120d5.DefaultExtractorsFactory;
import tencent.p216g6.UdpDataSourceRtpDataChannelFactory;
import tencent.p679v4.MediaItem;
import tencent.p712w6.AbstractC6127k;
import tencent.p712w6.DefaultDataSourceFactory;
import tencent.p712w6.DefaultLoadErrorHandlingPolicy;
import tencent.p712w6.HttpDataSource;
import tencent.p743x6.AbstractC6734c;
import tencent.p743x6.C6745r;
import tencent.p743x6.CacheDataSource;
import tencent.p743x6.LeastRecentlyUsedCacheEvictor;
import tencent.p772y4.ExoDatabaseProvider;
import tencent.p774y6.C6958m0;
import tencent.p804z5.AbstractC7134d0;
import tencent.p804z5.C7154k;
import tencent.p804z5.ProgressiveMediaSource;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* loaded from: classes.dex */
public final class ExoMediaSourceHelper {
    private static ExoMediaSourceHelper sInstance;
    private final Context mAppContext;
    private AbstractC6734c mCache;
    private HttpDataSource.AbstractC6137c mHttpDataSourceFactory;
    private final String mUserAgent;

    private ExoMediaSourceHelper(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.mAppContext = applicationContext;
        this.mUserAgent = C6958m0.m650C(applicationContext, applicationContext.getApplicationInfo().name);
    }

    private AbstractC6127k.AbstractC6128a getCacheDataSourceFactory() {
        if (this.mCache == null) {
            this.mCache = newCache();
        }
        CacheDataSource.C6740c cVar = new CacheDataSource.C6740c();
        cVar.f25255a = this.mCache;
        cVar.f25258d = getDataSourceFactory();
        cVar.f25259e = 2;
        return cVar;
    }

    private AbstractC6127k.AbstractC6128a getDataSourceFactory() {
        return new DefaultDataSourceFactory(this.mAppContext, getHttpDataSourceFactory());
    }

    private AbstractC6127k.AbstractC6128a getHttpDataSourceFactory() {
        if (this.mHttpDataSourceFactory == null) {
            this.mHttpDataSourceFactory = new DefaultHttpDataSource.Factory().setUserAgent(this.mUserAgent).setAllowCrossProtocolRedirects(true);
        }
        return this.mHttpDataSourceFactory;
    }

    public static ExoMediaSourceHelper getInstance(Context context) {
        if (sInstance == null) {
            synchronized (ExoMediaSourceHelper.class) {
                if (sInstance == null) {
                    sInstance = new ExoMediaSourceHelper(context);
                }
            }
        }
        return sInstance;
    }

    private int inferContentType(String str) {
        String lowerCase = str.toLowerCase();
        if (lowerCase.contains(".mpd")) {
            return 0;
        }
        return lowerCase.contains(".m3u8") ? 2 : 4;
    }

    private AbstractC6734c newCache() {
        return new C6745r(new File(this.mAppContext.getExternalCacheDir(), "exo-video-cache"), new LeastRecentlyUsedCacheEvictor(IjkMediaMeta.AV_CH_STEREO_LEFT), new ExoDatabaseProvider(this.mAppContext));
    }

    private void setHeaders(Map<String, String> map) {
        if (map != null && map.size() > 0) {
            if (map.containsKey("User-Agent")) {
                String remove = map.remove("User-Agent");
                if (!TextUtils.isEmpty(remove)) {
                    try {
                        Field declaredField = this.mHttpDataSourceFactory.getClass().getDeclaredField("userAgent");
                        declaredField.setAccessible(true);
                        declaredField.set(this.mHttpDataSourceFactory, remove);
                    } catch (Exception unused) {
                    }
                }
            }
            this.mHttpDataSourceFactory.setDefaultRequestProperties(map);
        }
    }

    public AbstractC7134d0 getMediaSource(String str) {
        return getMediaSource(str, null, false);
    }

    public void setCache(AbstractC6734c cVar) {
        this.mCache = cVar;
    }

    public AbstractC7134d0 getMediaSource(String str, Map<String, String> map) {
        return getMediaSource(str, map, false);
    }

    public AbstractC7134d0 getMediaSource(String str, boolean z) {
        return getMediaSource(str, null, z);
    }

    public AbstractC7134d0 getMediaSource(String str, Map<String, String> map, boolean z) {
        AbstractC6127k.AbstractC6128a aVar;
        Uri parse = Uri.parse(str);
        if ("rtmp".equals(parse.getScheme())) {
            RtmpDataSourceFactory bVar = new RtmpDataSourceFactory(null);
            C7154k kVar = new C7154k(new DefaultExtractorsFactory());
            DefaultDrmSessionManagerProvider tVar = new DefaultDrmSessionManagerProvider();
            DefaultLoadErrorHandlingPolicy rVar = new DefaultLoadErrorHandlingPolicy();
            MediaItem b = MediaItem.m2845b(parse);
            Objects.requireNonNull(b.f21719b);
            Object obj = b.f21719b.f21778h;
            return new ProgressiveMediaSource(b, bVar, kVar, tVar.m9769b(b), rVar, 1048576, null);
        } else if ("rtsp".equals(parse.getScheme())) {
            RtspMediaSource.Factory factory = new RtspMediaSource.Factory();
            MediaItem b2 = MediaItem.m2845b(parse);
            Objects.requireNonNull(b2.f21719b);
            return new RtspMediaSource(b2, new UdpDataSourceRtpDataChannelFactory(factory.f1548a), factory.f1549b, null);
        } else {
            int inferContentType = inferContentType(str);
            if (z) {
                aVar = getCacheDataSourceFactory();
            } else {
                aVar = getDataSourceFactory();
            }
            AbstractC6127k.AbstractC6128a aVar2 = aVar;
            if (this.mHttpDataSourceFactory != null) {
                setHeaders(map);
            }
            if (inferContentType == 0) {
                return new DashMediaSource.Factory(aVar2).m12016a(MediaItem.m2845b(parse));
            }
            if (inferContentType == 2) {
                return new HlsMediaSource.Factory(aVar2).m12012a(MediaItem.m2845b(parse));
            }
            C7154k kVar2 = new C7154k(new DefaultExtractorsFactory());
            DefaultDrmSessionManagerProvider tVar2 = new DefaultDrmSessionManagerProvider();
            DefaultLoadErrorHandlingPolicy rVar2 = new DefaultLoadErrorHandlingPolicy();
            MediaItem b3 = MediaItem.m2845b(parse);
            Objects.requireNonNull(b3.f21719b);
            Object obj2 = b3.f21719b.f21778h;
            return new ProgressiveMediaSource(b3, aVar2, kVar2, tVar2.m9769b(b3), rVar2, 1048576, null);
        }
    }
}

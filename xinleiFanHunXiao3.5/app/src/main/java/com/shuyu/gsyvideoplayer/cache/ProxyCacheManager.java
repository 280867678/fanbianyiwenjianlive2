package com.shuyu.gsyvideoplayer.cache;

import android.content.Context;
import android.net.Uri;
import com.danikula.videocache.headers.HeaderInjector;
import com.danikula.videocache.proxy.ProxyCacheDefaultManager;
import com.danikula.videocache.server.CacheListener;
import com.danikula.videocache.server.HttpProxyCacheServer;
import com.shuyu.gsyvideoplayer.cache.ICacheManager;
import com.shuyu.gsyvideoplayer.utils.StorageUtils;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* loaded from: classes6.dex */
public class ProxyCacheManager implements ICacheManager, CacheListener {
    private static ProxyCacheManager proxyCacheManager;
    private ICacheManager.ICacheAvailableListener cacheAvailableListener;
    protected File mCacheDir;
    protected boolean mCacheFile;
    protected Map<String, String> mMapHeadData;

    private int onCacheAvailable(long j, long j2) {
        if (j2 == 0) {
            return 100;
        }
        return (int) ((((float) j) / ((float) j2)) * 100.0f);
    }

    @Override // com.shuyu.gsyvideoplayer.cache.ICacheManager
    public boolean cachePreview(Context context, File file, String str) {
        return false;
    }

    @Override // com.shuyu.gsyvideoplayer.cache.ICacheManager
    public void clearCache(Context context, File file, String str) {
    }

    public static synchronized ProxyCacheManager instance() {
        ProxyCacheManager proxyCacheManager2;
        synchronized (ProxyCacheManager.class) {
            if (proxyCacheManager == null) {
                proxyCacheManager = new ProxyCacheManager();
            }
            proxyCacheManager2 = proxyCacheManager;
        }
        return proxyCacheManager2;
    }

    @Override // com.danikula.videocache.server.CacheListener
    public void onCacheAvailable(File file, String str, int i) {
        if (this.cacheAvailableListener == null) {
        }
    }

    @Override // com.danikula.videocache.server.CacheListener
    public void onFileLoadIsWrong(int i, String str) {
        ICacheManager.ICacheAvailableListener iCacheAvailableListener = this.cacheAvailableListener;
        if (iCacheAvailableListener != null) {
            iCacheAvailableListener.onFileLoadWrong(i, str);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.cache.ICacheManager
    public void doCacheLogic(Context context, IMediaPlayer iMediaPlayer, String str, Map<String, String> map, File file) {
        int i = HttpProxyCacheServer.port;
        boolean z = i != 0 && str.contains(String.valueOf(i));
        if (str.startsWith("http") && !str.contains(HttpProxyCacheServer.PROXY_HOST) && !z) {
            str = ProxyCacheDefaultManager.getInstance().getProxyUrl(context, str, this);
            if (file == null) {
                ProxyCacheDefaultManager.getInstance().useCacheCheck();
                ProxyCacheDefaultManager.getInstance().setDownloadPlay(false);
                ProxyCacheDefaultManager.getInstance().changeCachePath(StorageUtils.getIndividualCacheDirectory(context));
            } else {
                ProxyCacheDefaultManager.getInstance().dontUseCacheCheck();
                ProxyCacheDefaultManager.getInstance().setDownloadPlay(true);
                ProxyCacheDefaultManager.getInstance().changeCachePath(file);
            }
        } else if (!str.startsWith("http") && !str.startsWith("rtmp") && !str.startsWith("rtsp")) {
            this.mCacheFile = true;
        }
        try {
            iMediaPlayer.setDataSource(context, Uri.parse(str), map);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.cache.ICacheManager
    public void release() {
        ProxyCacheDefaultManager.getInstance().clearMemCache();
    }

    @Override // com.shuyu.gsyvideoplayer.cache.ICacheManager
    public boolean hadCached() {
        return this.mCacheFile;
    }

    @Override // com.shuyu.gsyvideoplayer.cache.ICacheManager
    public void setCacheAvailableListener(ICacheManager.ICacheAvailableListener iCacheAvailableListener) {
        this.cacheAvailableListener = iCacheAvailableListener;
    }

    public HttpProxyCacheServer newProxy(Context context) {
        return new HttpProxyCacheServer.Builder(context.getApplicationContext()).headerInjector(new UserAgentHeadersInjector()).build();
    }

    /* loaded from: classes6.dex */
    private class UserAgentHeadersInjector implements HeaderInjector {
        private UserAgentHeadersInjector() {
        }

        @Override // com.danikula.videocache.headers.HeaderInjector
        public Map<String, String> addHeaders(String str) {
            Map<String, String> map = ProxyCacheManager.this.mMapHeadData;
            return map == null ? new HashMap() : map;
        }
    }
}

package com.danikula.videocache.proxy;

import android.content.Context;
import android.text.TextUtils;
import android.util.ArrayMap;
import com.danikula.videocache.net.NetworkUtils;
import com.danikula.videocache.server.CacheListener;
import com.danikula.videocache.server.HttpProxyCacheServer;
import java.io.File;
import java.util.List;
import java.util.Map;
import timber.log.Timber;

/* loaded from: classes7.dex */
public class ProxyCacheDefaultManager implements CacheListener {
    private static ProxyCacheDefaultManager instance;
    private CacheListener cacheListener;
    private HttpProxyCacheServer mHttpProxyCacheServer;
    private ProxyCacheStrategy proxyCacheStrategy;
    private boolean isDownloadPlay = false;
    private Map<String, List<String>> mVideoDomainMap = new ArrayMap();
    private Map<String, List<String>> mVideoTsDomainMap = new ArrayMap();

    @Override // com.danikula.videocache.server.CacheListener
    public void onCacheAvailable(File file, String str, int i) {
    }

    private ProxyCacheDefaultManager() {
    }

    public static ProxyCacheDefaultManager getInstance() {
        if (instance == null) {
            synchronized (ProxyCacheDefaultManager.class) {
                if (instance == null) {
                    instance = new ProxyCacheDefaultManager();
                }
            }
        }
        return instance;
    }

    public void init(Context context) {
        if (this.mHttpProxyCacheServer == null) {
            this.mHttpProxyCacheServer = newProxy(context, "");
        }
    }

    public void initParam(String str, int i, int i2) {
        this.proxyCacheStrategy = new ProxyCacheStrategy(str, i, i2);
    }

    public void initDomain(Map<String, List<String>> map, Map<String, List<String>> map2) {
        if (map != null && map.size() == 0) {
            this.mVideoDomainMap.clear();
            this.mVideoDomainMap.putAll(map);
        }
        if (map2 != null && map2.size() == 0) {
            map2.clear();
            map2.putAll(map2);
        }
    }

    public ProxyCacheStrategy getProxyCacheStrategy() {
        if (this.proxyCacheStrategy == null) {
            this.proxyCacheStrategy = new ProxyCacheStrategy("", 0, 0);
        }
        return this.proxyCacheStrategy;
    }

    public String getProxyUrlForIP(Context context, String str) {
        String proxyUrl = getProxyUrl(context, str);
        String iPAddress = NetworkUtils.getIPAddress(true);
        if (iPAddress == null || "".equals(iPAddress)) {
            iPAddress = "127.0.0.1";
        }
        return proxyUrl.replace(HttpProxyCacheServer.PROXY_HOST, iPAddress);
    }

    public String getProxyUrl(String str) {
        HttpProxyCacheServer httpProxyCacheServer = this.mHttpProxyCacheServer;
        if (httpProxyCacheServer != null) {
            httpProxyCacheServer.registerCacheListener(this, str);
            return this.mHttpProxyCacheServer.getProxyUrl(str);
        }
        throw new RuntimeException("not invoke init method !!");
    }

    public String getProxyUrl(Context context, String str) {
        return TextUtils.isEmpty(str) ? "" : getProxyUrl(context, str, "");
    }

    public String getProxyUrl(Context context, String str, String str2) {
        if (this.mHttpProxyCacheServer == null) {
            this.mHttpProxyCacheServer = newProxy(context, str2);
        }
        this.mHttpProxyCacheServer.registerCacheListener(this, str);
        return this.mHttpProxyCacheServer.getProxyUrl(str);
    }

    private HttpProxyCacheServer newProxy(Context context, String str) {
        if ("".equals(str)) {
            return new HttpProxyCacheServer.Builder(context.getApplicationContext()).build();
        }
        return new HttpProxyCacheServer.Builder(context.getApplicationContext()).build(str);
    }

    public String getProxyUrl(Context context, String str, CacheListener cacheListener) {
        return getProxyUrl(context, str, "", cacheListener);
    }

    public String getProxyUrl(Context context, String str, String str2, CacheListener cacheListener) {
        if (this.mHttpProxyCacheServer == null) {
            this.mHttpProxyCacheServer = newProxy(context, str2);
        }
        this.mHttpProxyCacheServer.registerCacheListener(cacheListener, str);
        return this.mHttpProxyCacheServer.getProxyUrl(str);
    }

    public void changeCachePath(String str) {
        if (this.mHttpProxyCacheServer != null && !TextUtils.isEmpty(str)) {
            this.mHttpProxyCacheServer.config.cacheRoot = new File(str);
        }
    }

    public void changeCachePath(File file) {
        HttpProxyCacheServer httpProxyCacheServer = this.mHttpProxyCacheServer;
        if (httpProxyCacheServer != null && file != null) {
            httpProxyCacheServer.config.cacheRoot = file;
        }
    }

    public void dontUseCacheCheck() {
        this.mHttpProxyCacheServer.setCheckCache(false);
    }

    public void useCacheCheck() {
        this.mHttpProxyCacheServer.setCheckCache(true);
    }

    public void clearMemCache() {
        HttpProxyCacheServer httpProxyCacheServer = this.mHttpProxyCacheServer;
        if (httpProxyCacheServer != null) {
            httpProxyCacheServer.clearMemCache();
        }
    }

    public void removeCacheListener(CacheListener cacheListener) {
        HttpProxyCacheServer httpProxyCacheServer;
        if (cacheListener != null && (httpProxyCacheServer = this.mHttpProxyCacheServer) != null) {
            httpProxyCacheServer.unregisterCacheListener(cacheListener);
        }
    }

    @Override // com.danikula.videocache.server.CacheListener
    public void onFileLoadIsWrong(int i, String str) {
        Timber.Tree tag = Timber.tag("TTT");
        tag.mo21e("onFileLoadIsWrong errorCode :" + i + " errorMsg :" + str, new Object[0]);
    }

    public Map<String, List<String>> getVideoDomainMap() {
        return this.mVideoDomainMap;
    }

    public Map<String, List<String>> getVideoTsDomainMap() {
        return this.mVideoTsDomainMap;
    }

    public boolean isDownloadPlay() {
        return this.isDownloadPlay;
    }

    public void setDownloadPlay(boolean z) {
        this.isDownloadPlay = z;
    }
}

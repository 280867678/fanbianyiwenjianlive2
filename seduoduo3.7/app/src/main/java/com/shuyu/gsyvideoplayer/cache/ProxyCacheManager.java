package com.shuyu.gsyvideoplayer.cache;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.danikula.videocache.CacheListener;
import com.danikula.videocache.HttpProxyCacheServer;
import com.danikula.videocache.StorageUtils;
import com.danikula.videocache.file.FileNameGenerator;
import com.danikula.videocache.file.Md5FileNameGenerator;
import com.shuyu.gsyvideoplayer.cache.ICacheManager;
import com.shuyu.gsyvideoplayer.utils.CommonUtil;
import com.shuyu.gsyvideoplayer.utils.FileUtils;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.TrustManager;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* loaded from: classes2.dex */
public class ProxyCacheManager implements ICacheManager, CacheListener {

    /* renamed from: a */
    public static int f32940a = 536870912;

    /* renamed from: b */
    public static int f32941b = -1;

    /* renamed from: c */
    public static ProxyCacheManager f32942c;

    /* renamed from: d */
    public static FileNameGenerator f32943d;

    /* renamed from: e */
    public HttpProxyCacheServer f32944e;

    /* renamed from: f */
    public File f32945f;

    /* renamed from: g */
    public boolean f32946g;

    /* renamed from: h */
    public ICacheManager.ICacheAvailableListener f32947h;

    /* renamed from: i */
    public ProxyCacheUserAgentHeadersInjector f32948i = new ProxyCacheUserAgentHeadersInjector();

    /* renamed from: j */
    public HostnameVerifier f32949j;

    /* renamed from: k */
    public TrustManager[] f32950k;

    /* renamed from: a */
    public static synchronized ProxyCacheManager m8431a() {
        ProxyCacheManager proxyCacheManager;
        synchronized (ProxyCacheManager.class) {
            if (f32942c == null) {
                f32942c = new ProxyCacheManager();
            }
            proxyCacheManager = f32942c;
        }
        return proxyCacheManager;
    }

    /* renamed from: b */
    public HttpProxyCacheServer m8426b(Context context, File file) {
        if (!file.exists()) {
            file.mkdirs();
        }
        HttpProxyCacheServer.Builder builder = new HttpProxyCacheServer.Builder(context);
        builder.m31741a(file);
        int i = f32941b;
        if (i > 0) {
            builder.m31745a(i);
        } else {
            builder.m31744a(f32940a);
        }
        builder.m31742a(this.f32948i);
        builder.m31740a(this.f32949j);
        builder.m31739a(this.f32950k);
        FileNameGenerator fileNameGenerator = f32943d;
        if (fileNameGenerator != null) {
            builder.m31743a(fileNameGenerator);
        }
        this.f32945f = file;
        return builder.m31746a();
    }

    @Override // com.shuyu.gsyvideoplayer.cache.ICacheManager
    public boolean cachePreview(Context context, File file, String str) {
        HttpProxyCacheServer a = m8429a(context.getApplicationContext(), file);
        if (a != null) {
            str = a.m31751d(str);
        }
        return !str.startsWith("http");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.danikula.videocache.file.FileNameGenerator] */
    @Override // com.shuyu.gsyvideoplayer.cache.ICacheManager
    public void clearCache(Context context, File file, String str) {
        if (TextUtils.isEmpty(str)) {
            FileUtils.deleteFiles(new File(StorageUtils.m31684b(context.getApplicationContext()).getAbsolutePath()));
            return;
        }
        Md5FileNameGenerator md5FileNameGenerator = new Md5FileNameGenerator();
        ?? r1 = f32943d;
        if (r1 != 0) {
            md5FileNameGenerator = r1;
        }
        String a = md5FileNameGenerator.mo31667a(str);
        if (file != null) {
            String str2 = file.getAbsolutePath() + File.separator + a + ".download";
            CommonUtil.deleteFile(str2);
            CommonUtil.deleteFile(file.getAbsolutePath() + File.separator + a);
            return;
        }
        String str3 = StorageUtils.m31684b(context.getApplicationContext()).getAbsolutePath() + File.separator + a + ".download";
        CommonUtil.deleteFile(str3);
        CommonUtil.deleteFile(StorageUtils.m31684b(context.getApplicationContext()).getAbsolutePath() + File.separator + a);
    }

    @Override // com.shuyu.gsyvideoplayer.cache.ICacheManager
    public void doCacheLogic(Context context, IMediaPlayer iMediaPlayer, String str, Map<String, String> map, File file) {
        ProxyCacheUserAgentHeadersInjector proxyCacheUserAgentHeadersInjector = this.f32948i;
        ProxyCacheUserAgentHeadersInjector.f32951a.clear();
        if (map != null) {
            ProxyCacheUserAgentHeadersInjector proxyCacheUserAgentHeadersInjector2 = this.f32948i;
            ProxyCacheUserAgentHeadersInjector.f32951a.putAll(map);
        }
        if (str.startsWith("http") && !str.contains("127.0.0.1") && !str.contains(".m3u8")) {
            HttpProxyCacheServer a = m8429a(context.getApplicationContext(), file);
            if (a != null) {
                String d = a.m31751d(str);
                this.f32946g = !d.startsWith("http");
                if (!this.f32946g) {
                    a.m31766a(this, str);
                }
                str = d;
            }
        } else if (!str.startsWith("http") && !str.startsWith("rtmp") && !str.startsWith("rtsp") && !str.contains(".m3u8")) {
            this.f32946g = true;
        }
        try {
            iMediaPlayer.setDataSource(context, Uri.parse(str), map);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.cache.ICacheManager
    public boolean hadCached() {
        return this.f32946g;
    }

    @Override // com.shuyu.gsyvideoplayer.cache.ICacheManager
    public void release() {
        HttpProxyCacheServer httpProxyCacheServer = this.f32944e;
        if (httpProxyCacheServer != null) {
            try {
                httpProxyCacheServer.m31767a(this);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.shuyu.gsyvideoplayer.cache.ICacheManager
    public void setCacheAvailableListener(ICacheManager.ICacheAvailableListener iCacheAvailableListener) {
        this.f32947h = iCacheAvailableListener;
    }

    @Override // com.danikula.videocache.CacheListener
    /* renamed from: a */
    public void mo8428a(File file, String str, int i) {
        ICacheManager.ICacheAvailableListener iCacheAvailableListener = this.f32947h;
        if (iCacheAvailableListener != null) {
            iCacheAvailableListener.mo8432a(file, str, i);
        }
    }

    /* renamed from: a */
    public static HttpProxyCacheServer m8430a(Context context) {
        HttpProxyCacheServer httpProxyCacheServer = m8431a().f32944e;
        if (httpProxyCacheServer != null) {
            return httpProxyCacheServer;
        }
        ProxyCacheManager a = m8431a();
        HttpProxyCacheServer b = m8431a().m8427b(context);
        a.f32944e = b;
        return b;
    }

    /* renamed from: a */
    public static HttpProxyCacheServer m8429a(Context context, File file) {
        if (file == null) {
            return m8430a(context);
        }
        if (m8431a().f32945f == null || m8431a().f32945f.getAbsolutePath().equals(file.getAbsolutePath())) {
            HttpProxyCacheServer httpProxyCacheServer = m8431a().f32944e;
            if (httpProxyCacheServer != null) {
                return httpProxyCacheServer;
            }
            ProxyCacheManager a = m8431a();
            HttpProxyCacheServer b = m8431a().m8426b(context, file);
            a.f32944e = b;
            return b;
        }
        HttpProxyCacheServer httpProxyCacheServer2 = m8431a().f32944e;
        if (httpProxyCacheServer2 != null) {
            httpProxyCacheServer2.m31755c();
        }
        ProxyCacheManager a2 = m8431a();
        HttpProxyCacheServer b2 = m8431a().m8426b(context, file);
        a2.f32944e = b2;
        return b2;
    }

    /* renamed from: b */
    public HttpProxyCacheServer m8427b(Context context) {
        HttpProxyCacheServer.Builder a = new HttpProxyCacheServer.Builder(context.getApplicationContext()).m31742a(this.f32948i);
        int i = f32941b;
        if (i > 0) {
            a.m31745a(i);
        } else {
            a.m31744a(f32940a);
        }
        a.m31740a(this.f32949j);
        a.m31739a(this.f32950k);
        return a.m31746a();
    }
}

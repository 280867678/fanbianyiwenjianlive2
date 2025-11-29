package tencent.p732wq;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.shuyu.gsyvideoplayer.utils.CommonUtil;
import com.shuyu.gsyvideoplayer.utils.FileUtils;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executors;
import tencent.p306j3.CacheListener;
import tencent.p306j3.Config;
import tencent.p306j3.HttpProxyCacheDebuger;
import tencent.p306j3.HttpProxyCacheServer;
import tencent.p306j3.HttpProxyCacheServerClients;
import tencent.p306j3.ProxyCacheException;
import tencent.p337k3.Md5FileNameGenerator;
import tencent.p337k3.TotalSizeLruDiskUsage;
import tencent.p399m3.DatabaseSourceInfoStorage;
import tencent.p583s1.outline;
import tencent.p670uq.GSYVideoBaseManager;
import tencent.p676v1.C5708a;
import tencent.p732wq.ICacheManager;
import tv.danmaku.ijk.media.player.IMediaPlayer;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: tencent.wq.b */
/* loaded from: classes.dex */
public class ProxyCacheManager implements ICacheManager, CacheListener {

    /* renamed from: f */
    public static ProxyCacheManager f23929f;

    /* renamed from: a */
    public HttpProxyCacheServer f23930a;

    /* renamed from: b */
    public File f23931b;

    /* renamed from: c */
    public boolean f23932c;

    /* renamed from: d */
    public ICacheManager.AbstractC6303a f23933d;

    /* renamed from: e */
    public ProxyCacheUserAgentHeadersInjector f23934e = new ProxyCacheUserAgentHeadersInjector();

    /* renamed from: b */
    public static HttpProxyCacheServer m1740b(Context context, File file) {
        if (file == null) {
            HttpProxyCacheServer gVar = m1739c().f23930a;
            if (gVar != null) {
                return gVar;
            }
            ProxyCacheManager c = m1739c();
            ProxyCacheManager c2 = m1739c();
            Objects.requireNonNull(c2);
            Context applicationContext = context.getApplicationContext();
            DatabaseSourceInfoStorage aVar = new DatabaseSourceInfoStorage(applicationContext);
            File T = C5708a.m2914T(applicationContext);
            Executors.newSingleThreadExecutor();
            Md5FileNameGenerator gVar2 = new Md5FileNameGenerator();
            ProxyCacheUserAgentHeadersInjector cVar = c2.f23934e;
            Objects.requireNonNull(cVar);
            HttpProxyCacheServer gVar3 = new HttpProxyCacheServer(new Config(T, gVar2, new TotalSizeLruDiskUsage(536870912), aVar, cVar, null, null), null);
            c.f23930a = gVar3;
            return gVar3;
        } else if (m1739c().f23931b == null || m1739c().f23931b.getAbsolutePath().equals(file.getAbsolutePath())) {
            HttpProxyCacheServer gVar4 = m1739c().f23930a;
            if (gVar4 != null) {
                return gVar4;
            }
            ProxyCacheManager c3 = m1739c();
            HttpProxyCacheServer d = m1739c().m1738d(context, file);
            c3.f23930a = d;
            return d;
        } else {
            HttpProxyCacheServer gVar5 = m1739c().f23930a;
            if (gVar5 != null) {
                HttpProxyCacheDebuger.m7884b("Shutdown proxy server");
                synchronized (gVar5.f11378a) {
                    for (HttpProxyCacheServerClients hVar : gVar5.f11380c.values()) {
                        hVar.f11390c.clear();
                        if (hVar.f11393f != null) {
                            hVar.f11393f.f11377k = null;
                            hVar.f11393f.m7863f();
                            hVar.f11393f = null;
                        }
                        hVar.f11388a.set(0);
                    }
                    gVar5.f11380c.clear();
                }
                gVar5.f11384g.f11366d.release();
                gVar5.f11383f.interrupt();
                try {
                    if (!gVar5.f11381d.isClosed()) {
                        gVar5.f11381d.close();
                    }
                } catch (IOException e) {
                    gVar5.m7878e(new ProxyCacheException("Error shutting down proxy server", e));
                }
            }
            ProxyCacheManager c4 = m1739c();
            HttpProxyCacheServer d2 = m1739c().m1738d(context, file);
            c4.f23930a = d2;
            return d2;
        }
    }

    /* renamed from: c */
    public static synchronized ProxyCacheManager m1739c() {
        ProxyCacheManager bVar;
        synchronized (ProxyCacheManager.class) {
            if (f23929f == null) {
                f23929f = new ProxyCacheManager();
            }
            bVar = f23929f;
        }
        return bVar;
    }

    @Override // tencent.p306j3.CacheListener
    /* renamed from: a */
    public void mo1741a(File file, String str, int i) {
        ICacheManager.AbstractC6303a aVar = this.f23933d;
        if (aVar != null) {
            ((GSYVideoBaseManager) aVar).f21561m = i;
        }
    }

    @Override // tencent.p732wq.ICacheManager
    public boolean cachePreview(Context context, File file, String str) {
        return !m1740b(context.getApplicationContext(), file).m7880c(str).startsWith("http");
    }

    @Override // tencent.p732wq.ICacheManager
    public void clearCache(Context context, File file, String str) {
        if (TextUtils.isEmpty(str)) {
            FileUtils.deleteFiles(new File(C5708a.m2914T(context.getApplicationContext()).getAbsolutePath()));
            return;
        }
        String a = new Md5FileNameGenerator().mo7507a(str);
        if (file != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(file.getAbsolutePath());
            String str2 = File.separator;
            CommonUtil.deleteFile(outline.m3652N(sb, str2, a, ".download"));
            CommonUtil.deleteFile(file.getAbsolutePath() + str2 + a);
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(C5708a.m2914T(context.getApplicationContext()).getAbsolutePath());
        String str3 = File.separator;
        CommonUtil.deleteFile(outline.m3652N(sb2, str3, a, ".download"));
        CommonUtil.deleteFile(C5708a.m2914T(context.getApplicationContext()).getAbsolutePath() + str3 + a);
    }

    /* renamed from: d */
    public HttpProxyCacheServer m1738d(Context context, File file) {
        if (!file.exists()) {
            file.mkdirs();
        }
        DatabaseSourceInfoStorage aVar = new DatabaseSourceInfoStorage(context);
        C5708a.m2914T(context);
        Executors.newSingleThreadExecutor();
        if (IjkMediaMeta.AV_CH_STEREO_LEFT > 0) {
            Md5FileNameGenerator gVar = new Md5FileNameGenerator();
            TotalSizeLruDiskUsage hVar = new TotalSizeLruDiskUsage(536870912);
            ProxyCacheUserAgentHeadersInjector cVar = this.f23934e;
            Objects.requireNonNull(cVar);
            this.f23931b = file;
            return new HttpProxyCacheServer(new Config(file, gVar, hVar, aVar, cVar, null, null), null);
        }
        throw new IllegalArgumentException("Max size must be positive number!");
    }

    @Override // tencent.p732wq.ICacheManager
    public void doCacheLogic(Context context, IMediaPlayer iMediaPlayer, String str, Map<String, String> map, File file) {
        Map<String, String> map2 = ProxyCacheUserAgentHeadersInjector.f23935a;
        map2.clear();
        if (map != null) {
            map2.putAll(map);
        }
        if (str.startsWith("http") && !str.contains("127.0.0.1") && !str.contains(".m3u8")) {
            HttpProxyCacheServer b = m1740b(context.getApplicationContext(), file);
            String c = b.m7880c(str);
            boolean z = !c.startsWith("http");
            this.f23932c = z;
            if (!z) {
                Object[] objArr = {this, str};
                for (int i = 0; i < 2; i++) {
                    Objects.requireNonNull(objArr[i]);
                }
                synchronized (b.f11378a) {
                    try {
                        b.m7882a(str).f11390c.add(this);
                    } catch (ProxyCacheException e) {
                        HttpProxyCacheDebuger.m7883c("Error registering cache listener", e.getMessage());
                    }
                }
            }
            str = c;
        } else if (!str.startsWith("http") && !str.startsWith("rtmp") && !str.startsWith("rtsp") && !str.contains(".m3u8")) {
            this.f23932c = true;
        }
        try {
            iMediaPlayer.setDataSource(context, Uri.parse(str), map);
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    @Override // tencent.p732wq.ICacheManager
    public boolean hadCached() {
        return this.f23932c;
    }

    @Override // tencent.p732wq.ICacheManager
    public void release() {
        HttpProxyCacheServer gVar = this.f23930a;
        if (gVar != null) {
            try {
                gVar.m7876g(this);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // tencent.p732wq.ICacheManager
    public void setCacheAvailableListener(ICacheManager.AbstractC6303a aVar) {
        this.f23933d = aVar;
    }
}

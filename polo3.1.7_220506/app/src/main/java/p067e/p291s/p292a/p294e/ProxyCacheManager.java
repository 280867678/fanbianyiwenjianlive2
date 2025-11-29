package p067e.p291s.p292a.p294e;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.shuyu.gsyvideoplayer.utils.CommonUtil;
import com.shuyu.gsyvideoplayer.utils.FileUtils;
import com.shuyu.gsyvideoplayer.utils.StorageUtils;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import p067e.p157g.p158a.CacheListener;
import p067e.p157g.p158a.HttpProxyCacheServer;
import p067e.p157g.p158a.p159r.Md5FileNameGenerator;
import p067e.p291s.p292a.p294e.ICacheManager;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* renamed from: e.s.a.e.c */
/* loaded from: classes.dex */
public class ProxyCacheManager implements ICacheManager, CacheListener {

    /* renamed from: g */
    public static ProxyCacheManager f17451g;

    /* renamed from: b */
    public HttpProxyCacheServer f17452b;

    /* renamed from: c */
    public File f17453c;

    /* renamed from: d */
    public boolean f17454d;

    /* renamed from: e */
    public ICacheManager.AbstractC4777a f17455e;

    /* renamed from: f */
    public ProxyCacheUserAgentHeadersInjector f17456f = new ProxyCacheUserAgentHeadersInjector();

    /* renamed from: a */
    public static synchronized ProxyCacheManager m4681a() {
        ProxyCacheManager cVar;
        synchronized (ProxyCacheManager.class) {
            if (f17451g == null) {
                f17451g = new ProxyCacheManager();
            }
            cVar = f17451g;
        }
        return cVar;
    }

    /* renamed from: b */
    public static HttpProxyCacheServer m4677b(Context context) {
        HttpProxyCacheServer gVar = m4681a().f17452b;
        if (gVar != null) {
            return gVar;
        }
        ProxyCacheManager a = m4681a();
        HttpProxyCacheServer a2 = m4681a().m4680a(context);
        a.f17452b = a2;
        return a2;
    }

    @Override // p067e.p291s.p292a.p294e.ICacheManager
    public boolean cachePreview(Context context, File file, String str) {
        HttpProxyCacheServer b = m4676b(context.getApplicationContext(), file);
        if (b != null) {
            str = b.m8937d(str);
        }
        return !str.startsWith("http");
    }

    @Override // p067e.p291s.p292a.p294e.ICacheManager
    public void clearCache(Context context, File file, String str) {
        if (TextUtils.isEmpty(str)) {
            FileUtils.deleteFiles(new File(StorageUtils.getIndividualCacheDirectory(context.getApplicationContext()).getAbsolutePath()));
            return;
        }
        String a = new Md5FileNameGenerator().mo8858a(str);
        if (file != null) {
            String str2 = file.getAbsolutePath() + File.separator + a + ".download";
            CommonUtil.deleteFile(str2);
            CommonUtil.deleteFile(file.getAbsolutePath() + File.separator + a);
            return;
        }
        String str3 = StorageUtils.getIndividualCacheDirectory(context.getApplicationContext()).getAbsolutePath() + File.separator + a + ".download";
        CommonUtil.deleteFile(str3);
        CommonUtil.deleteFile(StorageUtils.getIndividualCacheDirectory(context.getApplicationContext()).getAbsolutePath() + File.separator + a);
    }

    @Override // p067e.p291s.p292a.p294e.ICacheManager
    public void doCacheLogic(Context context, IMediaPlayer iMediaPlayer, String str, Map<String, String> map, File file) {
        ProxyCacheUserAgentHeadersInjector.f17457a.clear();
        if (map != null) {
            ProxyCacheUserAgentHeadersInjector.f17457a.putAll(map);
        }
        if (str.startsWith("http") && !str.contains("127.0.0.1") && !str.contains(".m3u8")) {
            HttpProxyCacheServer b = m4676b(context.getApplicationContext(), file);
            if (b != null) {
                String d = b.m8937d(str);
                this.f17454d = !d.startsWith("http");
                if (!this.f17454d) {
                    b.m8952a(this, str);
                }
                str = d;
            }
        } else if (!str.startsWith("http") && !str.startsWith("rtmp") && !str.startsWith("rtsp") && !str.contains(".m3u8")) {
            this.f17454d = true;
        }
        try {
            iMediaPlayer.setDataSource(context, Uri.parse(str), map);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override // p067e.p291s.p292a.p294e.ICacheManager
    public boolean hadCached() {
        return this.f17454d;
    }

    @Override // p067e.p291s.p292a.p294e.ICacheManager
    public void release() {
        HttpProxyCacheServer gVar = this.f17452b;
        if (gVar != null) {
            try {
                gVar.m8953a(this);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // p067e.p291s.p292a.p294e.ICacheManager
    public void setCacheAvailableListener(ICacheManager.AbstractC4777a aVar) {
        this.f17455e = aVar;
    }

    /* renamed from: b */
    public static HttpProxyCacheServer m4676b(Context context, File file) {
        if (file == null) {
            return m4677b(context);
        }
        if (m4681a().f17453c == null || m4681a().f17453c.getAbsolutePath().equals(file.getAbsolutePath())) {
            HttpProxyCacheServer gVar = m4681a().f17452b;
            if (gVar != null) {
                return gVar;
            }
            ProxyCacheManager a = m4681a();
            HttpProxyCacheServer a2 = m4681a().m4679a(context, file);
            a.f17452b = a2;
            return a2;
        }
        HttpProxyCacheServer gVar2 = m4681a().f17452b;
        if (gVar2 != null) {
            gVar2.m8941c();
        }
        ProxyCacheManager a3 = m4681a();
        HttpProxyCacheServer a4 = m4681a().m4679a(context, file);
        a3.f17452b = a4;
        return a4;
    }

    @Override // p067e.p157g.p158a.CacheListener
    /* renamed from: a */
    public void mo4678a(File file, String str, int i) {
        ICacheManager.AbstractC4777a aVar = this.f17455e;
        if (aVar != null) {
            aVar.mo4682a(file, str, i);
        }
    }

    /* renamed from: a */
    public HttpProxyCacheServer m4679a(Context context, File file) {
        if (!file.exists()) {
            file.mkdirs();
        }
        HttpProxyCacheServer.C4337b bVar = new HttpProxyCacheServer.C4337b(context);
        bVar.m8930a(file);
        bVar.m8931a(this.f17456f);
        this.f17453c = file;
        return bVar.m8932a();
    }

    /* renamed from: a */
    public HttpProxyCacheServer m4680a(Context context) {
        HttpProxyCacheServer.C4337b bVar = new HttpProxyCacheServer.C4337b(context.getApplicationContext());
        bVar.m8931a(this.f17456f);
        return bVar.m8932a();
    }
}

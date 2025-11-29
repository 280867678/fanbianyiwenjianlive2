package com.shuyu.gsyvideoplayer.p292b;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.danikula.videocache.CacheListener;
import com.danikula.videocache.HttpProxyCacheServer;
import com.danikula.videocache.p152a.Md5FileNameGenerator;
import com.shuyu.gsyvideoplayer.p292b.ICacheManager;
import com.shuyu.gsyvideoplayer.p296f.C5649d;
import com.shuyu.gsyvideoplayer.p296f.C5675p;
import com.shuyu.gsyvideoplayer.p296f.CommonUtil;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* renamed from: com.shuyu.gsyvideoplayer.b.c */
/* loaded from: classes2.dex */
public class ProxyCacheManager implements CacheListener, ICacheManager {

    /* renamed from: e */
    private static ProxyCacheManager f30034e;

    /* renamed from: a */
    protected HttpProxyCacheServer f30035a;

    /* renamed from: b */
    protected File f30036b;

    /* renamed from: c */
    protected boolean f30037c;

    /* renamed from: d */
    protected ProxyCacheUserAgentHeadersInjector f30038d = new ProxyCacheUserAgentHeadersInjector();

    /* renamed from: f */
    private ICacheManager.AbstractC5638a f30039f;

    /* renamed from: c */
    public static synchronized ProxyCacheManager m5718c() {
        ProxyCacheManager cVar;
        synchronized (ProxyCacheManager.class) {
            if (f30034e == null) {
                f30034e = new ProxyCacheManager();
            }
            cVar = f30034e;
        }
        return cVar;
    }

    @Override // com.danikula.videocache.CacheListener
    /* renamed from: a */
    public void mo5721a(File file, String str, int i) {
        ICacheManager.AbstractC5638a aVar = this.f30039f;
        if (aVar != null) {
            aVar.mo5704a(file, str, i);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p292b.ICacheManager
    /* renamed from: a */
    public void mo374a(Context context, IMediaPlayer dVar, String str, Map<String, String> map, File file) {
        ProxyCacheUserAgentHeadersInjector dVar2 = this.f30038d;
        ProxyCacheUserAgentHeadersInjector.f30040a.clear();
        if (map != null) {
            ProxyCacheUserAgentHeadersInjector dVar3 = this.f30038d;
            ProxyCacheUserAgentHeadersInjector.f30040a.putAll(map);
        }
        if (str.startsWith("http") && !str.contains("127.0.0.1") && !str.contains(".m3u8")) {
            HttpProxyCacheServer b = m5719b(context.getApplicationContext(), file);
            if (b != null) {
                String a = b.m24012a(str);
                this.f30037c = true ^ a.startsWith("http");
                if (!this.f30037c) {
                    b.m24016a(this, str);
                }
                str = a;
            }
        } else if (!str.startsWith("http") && !str.startsWith("rtmp") && !str.startsWith("rtsp") && !str.contains(".m3u8")) {
            this.f30037c = true;
        }
        try {
            dVar.mo150a(context, Uri.parse(str), map);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p292b.ICacheManager
    /* renamed from: a */
    public void mo375a(Context context, File file, String str) {
        if (TextUtils.isEmpty(str)) {
            C5649d.m5567a(new File(C5675p.m5296a(context.getApplicationContext()).getAbsolutePath()));
            return;
        }
        String a = new Md5FileNameGenerator().mo24057a(str);
        if (file != null) {
            String str2 = file.getAbsolutePath() + File.separator + a + ".download";
            CommonUtil.m5591a(str2);
            CommonUtil.m5591a(file.getAbsolutePath() + File.separator + a);
            return;
        }
        String str3 = C5675p.m5296a(context.getApplicationContext()).getAbsolutePath() + File.separator + a + ".download";
        CommonUtil.m5591a(str3);
        CommonUtil.m5591a(C5675p.m5296a(context.getApplicationContext()).getAbsolutePath() + File.separator + a);
    }

    @Override // com.shuyu.gsyvideoplayer.p292b.ICacheManager
    /* renamed from: a */
    public void mo376a() {
        HttpProxyCacheServer iVar = this.f30035a;
        if (iVar != null) {
            try {
                iVar.m24017a(this);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p292b.ICacheManager
    /* renamed from: b */
    public boolean mo371b(Context context, File file, String str) {
        HttpProxyCacheServer b = m5719b(context.getApplicationContext(), file);
        if (b != null) {
            str = b.m24012a(str);
        }
        return !str.startsWith("http");
    }

    @Override // com.shuyu.gsyvideoplayer.p292b.ICacheManager
    /* renamed from: b */
    public boolean mo372b() {
        return this.f30037c;
    }

    @Override // com.shuyu.gsyvideoplayer.p292b.ICacheManager
    /* renamed from: a */
    public void mo373a(ICacheManager.AbstractC5638a aVar) {
        this.f30039f = aVar;
    }

    /* renamed from: a */
    public HttpProxyCacheServer m5723a(Context context, File file) {
        if (!file.exists()) {
            file.mkdirs();
        }
        HttpProxyCacheServer.C2026a aVar = new HttpProxyCacheServer.C2026a(context);
        aVar.m23988a(file);
        aVar.m23990a(this.f30038d);
        this.f30036b = file;
        return aVar.m23995a();
    }

    /* renamed from: a */
    public void m5722a(HttpProxyCacheServer iVar) {
        this.f30035a = iVar;
    }

    /* renamed from: a */
    public HttpProxyCacheServer m5724a(Context context) {
        return new HttpProxyCacheServer.C2026a(context.getApplicationContext()).m23990a(this.f30038d).m23995a();
    }

    /* renamed from: b */
    protected static HttpProxyCacheServer m5720b(Context context) {
        HttpProxyCacheServer iVar = m5718c().f30035a;
        if (iVar != null) {
            return iVar;
        }
        ProxyCacheManager c = m5718c();
        HttpProxyCacheServer a = m5718c().m5724a(context);
        c.f30035a = a;
        return a;
    }

    /* renamed from: b */
    public static HttpProxyCacheServer m5719b(Context context, File file) {
        if (file == null) {
            return m5720b(context);
        }
        if (m5718c().f30036b == null || m5718c().f30036b.getAbsolutePath().equals(file.getAbsolutePath())) {
            HttpProxyCacheServer iVar = m5718c().f30035a;
            if (iVar != null) {
                return iVar;
            }
            ProxyCacheManager c = m5718c();
            HttpProxyCacheServer a = m5718c().m5723a(context, file);
            c.f30035a = a;
            return a;
        }
        HttpProxyCacheServer iVar2 = m5718c().f30035a;
        if (iVar2 != null) {
            iVar2.m24018a();
        }
        ProxyCacheManager c2 = m5718c();
        HttpProxyCacheServer a2 = m5718c().m5723a(context, file);
        c2.f30035a = a2;
        return a2;
    }
}

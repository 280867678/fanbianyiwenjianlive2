package com.shuyu.gsyvideoplayer.p321b;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.danikula.videocache.CacheListener;
import com.danikula.videocache.HttpProxyCacheServer;
import com.danikula.videocache.p171a.Md5FileNameGenerator;
import com.shuyu.gsyvideoplayer.p321b.ICacheManager;
import com.shuyu.gsyvideoplayer.p325f.C6721d;
import com.shuyu.gsyvideoplayer.p325f.C6747p;
import com.shuyu.gsyvideoplayer.p325f.CommonUtil;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* renamed from: com.shuyu.gsyvideoplayer.b.c */
/* loaded from: classes2.dex */
public class ProxyCacheManager implements CacheListener, ICacheManager {

    /* renamed from: e */
    private static ProxyCacheManager f33667e;

    /* renamed from: a */
    protected HttpProxyCacheServer f33668a;

    /* renamed from: b */
    protected File f33669b;

    /* renamed from: c */
    protected boolean f33670c;

    /* renamed from: d */
    protected ProxyCacheUserAgentHeadersInjector f33671d = new ProxyCacheUserAgentHeadersInjector();

    /* renamed from: f */
    private ICacheManager.AbstractC6710a f33672f;

    /* renamed from: c */
    public static synchronized ProxyCacheManager m5639c() {
        ProxyCacheManager cVar;
        synchronized (ProxyCacheManager.class) {
            if (f33667e == null) {
                f33667e = new ProxyCacheManager();
            }
            cVar = f33667e;
        }
        return cVar;
    }

    @Override // com.danikula.videocache.CacheListener
    /* renamed from: a */
    public void mo5642a(File file, String str, int i) {
        ICacheManager.AbstractC6710a aVar = this.f33672f;
        if (aVar != null) {
            aVar.mo5625a(file, str, i);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p321b.ICacheManager
    /* renamed from: a */
    public void mo374a(Context context, IMediaPlayer dVar, String str, Map<String, String> map, File file) {
        ProxyCacheUserAgentHeadersInjector dVar2 = this.f33671d;
        ProxyCacheUserAgentHeadersInjector.f33673a.clear();
        if (map != null) {
            ProxyCacheUserAgentHeadersInjector dVar3 = this.f33671d;
            ProxyCacheUserAgentHeadersInjector.f33673a.putAll(map);
        }
        if (str.startsWith("http") && !str.contains("127.0.0.1") && !str.contains(".m3u8")) {
            HttpProxyCacheServer b = m5640b(context.getApplicationContext(), file);
            if (b != null) {
                String a = b.m26695a(str);
                this.f33670c = true ^ a.startsWith("http");
                if (!this.f33670c) {
                    b.m26699a(this, str);
                }
                str = a;
            }
        } else if (!str.startsWith("http") && !str.startsWith("rtmp") && !str.startsWith("rtsp") && !str.contains(".m3u8")) {
            this.f33670c = true;
        }
        try {
            dVar.mo150a(context, Uri.parse(str), map);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p321b.ICacheManager
    /* renamed from: a */
    public void mo375a(Context context, File file, String str) {
        if (TextUtils.isEmpty(str)) {
            C6721d.m5488a(new File(C6747p.m5217a(context.getApplicationContext()).getAbsolutePath()));
            return;
        }
        String a = new Md5FileNameGenerator().mo26740a(str);
        if (file != null) {
            String str2 = file.getAbsolutePath() + File.separator + a + ".download";
            CommonUtil.m5512a(str2);
            CommonUtil.m5512a(file.getAbsolutePath() + File.separator + a);
            return;
        }
        String str3 = C6747p.m5217a(context.getApplicationContext()).getAbsolutePath() + File.separator + a + ".download";
        CommonUtil.m5512a(str3);
        CommonUtil.m5512a(C6747p.m5217a(context.getApplicationContext()).getAbsolutePath() + File.separator + a);
    }

    @Override // com.shuyu.gsyvideoplayer.p321b.ICacheManager
    /* renamed from: a */
    public void mo376a() {
        HttpProxyCacheServer iVar = this.f33668a;
        if (iVar != null) {
            try {
                iVar.m26700a(this);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p321b.ICacheManager
    /* renamed from: b */
    public boolean mo371b(Context context, File file, String str) {
        HttpProxyCacheServer b = m5640b(context.getApplicationContext(), file);
        if (b != null) {
            str = b.m26695a(str);
        }
        return !str.startsWith("http");
    }

    @Override // com.shuyu.gsyvideoplayer.p321b.ICacheManager
    /* renamed from: b */
    public boolean mo372b() {
        return this.f33670c;
    }

    @Override // com.shuyu.gsyvideoplayer.p321b.ICacheManager
    /* renamed from: a */
    public void mo373a(ICacheManager.AbstractC6710a aVar) {
        this.f33672f = aVar;
    }

    /* renamed from: a */
    public HttpProxyCacheServer m5644a(Context context, File file) {
        if (!file.exists()) {
            file.mkdirs();
        }
        HttpProxyCacheServer.C2374a aVar = new HttpProxyCacheServer.C2374a(context);
        aVar.m26671a(file);
        aVar.m26673a(this.f33671d);
        this.f33669b = file;
        return aVar.m26678a();
    }

    /* renamed from: a */
    public void m5643a(HttpProxyCacheServer iVar) {
        this.f33668a = iVar;
    }

    /* renamed from: a */
    public HttpProxyCacheServer m5645a(Context context) {
        return new HttpProxyCacheServer.C2374a(context.getApplicationContext()).m26673a(this.f33671d).m26678a();
    }

    /* renamed from: b */
    protected static HttpProxyCacheServer m5641b(Context context) {
        HttpProxyCacheServer iVar = m5639c().f33668a;
        if (iVar != null) {
            return iVar;
        }
        ProxyCacheManager c = m5639c();
        HttpProxyCacheServer a = m5639c().m5645a(context);
        c.f33668a = a;
        return a;
    }

    /* renamed from: b */
    public static HttpProxyCacheServer m5640b(Context context, File file) {
        if (file == null) {
            return m5641b(context);
        }
        if (m5639c().f33669b == null || m5639c().f33669b.getAbsolutePath().equals(file.getAbsolutePath())) {
            HttpProxyCacheServer iVar = m5639c().f33668a;
            if (iVar != null) {
                return iVar;
            }
            ProxyCacheManager c = m5639c();
            HttpProxyCacheServer a = m5639c().m5644a(context, file);
            c.f33668a = a;
            return a;
        }
        HttpProxyCacheServer iVar2 = m5639c().f33668a;
        if (iVar2 != null) {
            iVar2.m26701a();
        }
        ProxyCacheManager c2 = m5639c();
        HttpProxyCacheServer a2 = m5639c().m5644a(context, file);
        c2.f33668a = a2;
        return a2;
    }
}

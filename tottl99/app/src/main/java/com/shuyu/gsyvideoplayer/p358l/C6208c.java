package com.shuyu.gsyvideoplayer.p358l;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.shuyu.gsyvideoplayer.p358l.AbstractC6206b;
import com.shuyu.gsyvideoplayer.utils.CommonUtil;
import com.shuyu.gsyvideoplayer.utils.FileUtils;
import com.shuyu.gsyvideoplayer.utils.StorageUtils;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.TrustManager;
import p063c.p099g.p100a.AbstractC1472b;
import p063c.p099g.p100a.C1477g;
import p063c.p099g.p100a.p101t.AbstractC1501c;
import p063c.p099g.p100a.p101t.C1507f;
import p485tv.danmaku.ijk.media.player.IMediaPlayer;

/* renamed from: com.shuyu.gsyvideoplayer.l.c */
/* loaded from: classes.dex */
public class C6208c implements AbstractC6206b, AbstractC1472b {

    /* renamed from: a */
    public static int f23132a = 536870912;

    /* renamed from: b */
    public static int f23133b = -1;

    /* renamed from: c */
    private static C6208c f23134c;

    /* renamed from: d */
    private static AbstractC1501c f23135d;

    /* renamed from: e */
    protected C1477g f23136e;

    /* renamed from: f */
    protected File f23137f;

    /* renamed from: g */
    protected boolean f23138g;

    /* renamed from: h */
    private AbstractC6206b.AbstractC6207a f23139h;

    /* renamed from: i */
    protected C6209d f23140i = new C6209d();

    /* renamed from: j */
    private HostnameVerifier f23141j;

    /* renamed from: k */
    private TrustManager[] f23142k;

    /* renamed from: b */
    protected static C1477g m27004b(Context context) {
        C1477g c1477g = m27006d().f23136e;
        if (c1477g == null) {
            C6208c m27006d = m27006d();
            C1477g mo22581e = m27006d().mo22581e(context);
            m27006d.f23136e = mo22581e;
            return mo22581e;
        }
        return c1477g;
    }

    /* renamed from: c */
    public static C1477g m27005c(Context context, File file) {
        if (file == null) {
            return m27004b(context);
        }
        if (m27006d().f23137f == null || m27006d().f23137f.getAbsolutePath().equals(file.getAbsolutePath())) {
            C1477g c1477g = m27006d().f23136e;
            if (c1477g != null) {
                return c1477g;
            }
            C6208c m27006d = m27006d();
            C1477g mo22582f = m27006d().mo22582f(context, file);
            m27006d.f23136e = mo22582f;
            return mo22582f;
        }
        C1477g c1477g2 = m27006d().f23136e;
        if (c1477g2 != null) {
            c1477g2.mo6812r();
        }
        C6208c m27006d2 = m27006d();
        C1477g mo22582f2 = m27006d().mo22582f(context, file);
        m27006d2.f23136e = mo22582f2;
        return mo22582f2;
    }

    /* renamed from: d */
    public static synchronized C6208c m27006d() {
        C6208c c6208c;
        synchronized (C6208c.class) {
            if (f23134c == null) {
                f23134c = new C6208c();
            }
            c6208c = f23134c;
        }
        return c6208c;
    }

    @Override // p063c.p099g.p100a.AbstractC1472b
    /* renamed from: a */
    public void mo6802a(File file, String str, int i) {
        AbstractC6206b.AbstractC6207a abstractC6207a = this.f23139h;
        if (abstractC6207a != null) {
            abstractC6207a.mo22462a(file, str, i);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p358l.AbstractC6206b
    public boolean cachePreview(Context context, File file, String str) {
        C1477g m27005c = m27005c(context.getApplicationContext(), file);
        if (m27005c != null) {
            str = m27005c.mo6808j(str);
        }
        return !str.startsWith("http");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [c.g.a.t.c] */
    @Override // com.shuyu.gsyvideoplayer.p358l.AbstractC6206b
    public void clearCache(Context context, File file, String str) {
        if (TextUtils.isEmpty(str)) {
            FileUtils.deleteFiles(new File(StorageUtils.getIndividualCacheDirectory(context.getApplicationContext()).getAbsolutePath()));
            return;
        }
        C1507f c1507f = new C1507f();
        ?? r1 = f23135d;
        if (r1 != 0) {
            c1507f = r1;
        }
        String mo6851a = c1507f.mo6851a(str);
        if (file != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(file.getAbsolutePath());
            String str2 = File.separator;
            sb.append(str2);
            sb.append(mo6851a);
            sb.append(".download");
            CommonUtil.deleteFile(sb.toString());
            CommonUtil.deleteFile(file.getAbsolutePath() + str2 + mo6851a);
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(StorageUtils.getIndividualCacheDirectory(context.getApplicationContext()).getAbsolutePath());
        String str3 = File.separator;
        sb2.append(str3);
        sb2.append(mo6851a);
        sb2.append(".download");
        CommonUtil.deleteFile(sb2.toString());
        CommonUtil.deleteFile(StorageUtils.getIndividualCacheDirectory(context.getApplicationContext()).getAbsolutePath() + str3 + mo6851a);
    }

    @Override // com.shuyu.gsyvideoplayer.p358l.AbstractC6206b
    public void doCacheLogic(Context context, IMediaPlayer iMediaPlayer, String str, Map<String, String> map, File file) {
        Map<String, String> map2 = C6209d.f23143a;
        map2.clear();
        if (map != null) {
            map2.putAll(map);
        }
        if (str.startsWith("http") && !str.contains("127.0.0.1") && !str.contains(".m3u8")) {
            C1477g m27005c = m27005c(context.getApplicationContext(), file);
            if (m27005c != null) {
                String mo6808j = m27005c.mo6808j(str);
                boolean z = !mo6808j.startsWith("http");
                this.f23138g = z;
                if (!z) {
                    m27005c.mo6811p(this, str);
                }
                str = mo6808j;
            }
        } else if (!str.startsWith("http") && !str.startsWith("rtmp") && !str.startsWith("rtsp") && !str.contains(".m3u8")) {
            this.f23138g = true;
        }
        try {
            iMediaPlayer.setDataSource(context, Uri.parse(str), map);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /* renamed from: e */
    public C1477g mo22581e(Context context) {
        C1477g.C1479b mo6817e = new C1477g.C1479b(context.getApplicationContext()).mo6817e(this.f23140i);
        int i = f23133b;
        if (i > 0) {
            mo6817e.mo6819g(i);
        } else {
            mo6817e.mo6820h(f23132a);
        }
        mo6817e.mo6818f(this.f23141j);
        mo6817e.mo6821i(this.f23142k);
        return mo6817e.mo6814a();
    }

    /* renamed from: f */
    public C1477g mo22582f(Context context, File file) {
        if (!file.exists()) {
            file.mkdirs();
        }
        C1477g.C1479b c1479b = new C1477g.C1479b(context);
        c1479b.mo6815c(file);
        int i = f23133b;
        if (i > 0) {
            c1479b.mo6819g(i);
        } else {
            c1479b.mo6820h(f23132a);
        }
        c1479b.mo6817e(this.f23140i);
        c1479b.mo6818f(this.f23141j);
        c1479b.mo6821i(this.f23142k);
        AbstractC1501c abstractC1501c = f23135d;
        if (abstractC1501c != null) {
            c1479b.mo6816d(abstractC1501c);
        }
        this.f23137f = file;
        return c1479b.mo6814a();
    }

    @Override // com.shuyu.gsyvideoplayer.p358l.AbstractC6206b
    public boolean hadCached() {
        return this.f23138g;
    }

    @Override // com.shuyu.gsyvideoplayer.p358l.AbstractC6206b
    public void release() {
        C1477g c1477g = this.f23136e;
        if (c1477g != null) {
            try {
                c1477g.mo6813u(this);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p358l.AbstractC6206b
    public void setCacheAvailableListener(AbstractC6206b.AbstractC6207a abstractC6207a) {
        this.f23139h = abstractC6207a;
    }
}

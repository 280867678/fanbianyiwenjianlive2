package com.shuyu.gsyvideoplayer.p362l;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.shuyu.gsyvideoplayer.p362l.AbstractC6575b;
import com.shuyu.gsyvideoplayer.utils.CommonUtil;
import com.shuyu.gsyvideoplayer.utils.FileUtils;
import com.shuyu.gsyvideoplayer.utils.StorageUtils;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.TrustManager;
import p063c.p099g.p100a.AbstractC1505b;
import p063c.p099g.p100a.C1510g;
import p063c.p099g.p100a.p101t.AbstractC1534c;
import p063c.p099g.p100a.p101t.C1540f;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* renamed from: com.shuyu.gsyvideoplayer.l.c */
/* loaded from: classes.dex */
public class C6577c implements AbstractC6575b, AbstractC1505b {

    /* renamed from: a */
    public static int f26044a = 536870912;

    /* renamed from: b */
    public static int f26045b = -1;

    /* renamed from: c */
    private static C6577c f26046c;

    /* renamed from: d */
    private static AbstractC1534c f26047d;

    /* renamed from: e */
    protected C1510g f26048e;

    /* renamed from: f */
    protected File f26049f;

    /* renamed from: g */
    protected boolean f26050g;

    /* renamed from: h */
    private AbstractC6575b.AbstractC6576a f26051h;

    /* renamed from: i */
    protected C6578d f26052i = new C6578d();

    /* renamed from: j */
    private HostnameVerifier f26053j;

    /* renamed from: k */
    private TrustManager[] f26054k;

    /* renamed from: b */
    protected static C1510g m5135b(Context context) {
        C1510g c1510g = m5133d().f26048e;
        if (c1510g == null) {
            C6577c m5133d = m5133d();
            C1510g m5132e = m5133d().m5132e(context);
            m5133d.f26048e = m5132e;
            return m5132e;
        }
        return c1510g;
    }

    /* renamed from: c */
    public static C1510g m5134c(Context context, File file) {
        if (file == null) {
            return m5135b(context);
        }
        if (m5133d().f26049f == null || m5133d().f26049f.getAbsolutePath().equals(file.getAbsolutePath())) {
            C1510g c1510g = m5133d().f26048e;
            if (c1510g != null) {
                return c1510g;
            }
            C6577c m5133d = m5133d();
            C1510g m5131f = m5133d().m5131f(context, file);
            m5133d.f26048e = m5131f;
            return m5131f;
        }
        C1510g c1510g2 = m5133d().f26048e;
        if (c1510g2 != null) {
            c1510g2.m21573r();
        }
        C6577c m5133d2 = m5133d();
        C1510g m5131f2 = m5133d().m5131f(context, file);
        m5133d2.f26048e = m5131f2;
        return m5131f2;
    }

    /* renamed from: d */
    public static synchronized C6577c m5133d() {
        C6577c c6577c;
        synchronized (C6577c.class) {
            if (f26046c == null) {
                f26046c = new C6577c();
            }
            c6577c = f26046c;
        }
        return c6577c;
    }

    @Override // p063c.p099g.p100a.AbstractC1505b
    /* renamed from: a */
    public void mo5136a(File file, String str, int i) {
        AbstractC6575b.AbstractC6576a abstractC6576a = this.f26051h;
        if (abstractC6576a != null) {
            abstractC6576a.mo5137a(file, str, i);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p362l.AbstractC6575b
    public boolean cachePreview(Context context, File file, String str) {
        C1510g m5134c = m5134c(context.getApplicationContext(), file);
        if (m5134c != null) {
            str = m5134c.m21581j(str);
        }
        return !str.startsWith("http");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [c.g.a.t.c] */
    @Override // com.shuyu.gsyvideoplayer.p362l.AbstractC6575b
    public void clearCache(Context context, File file, String str) {
        if (TextUtils.isEmpty(str)) {
            FileUtils.deleteFiles(new File(StorageUtils.getIndividualCacheDirectory(context.getApplicationContext()).getAbsolutePath()));
            return;
        }
        C1540f c1540f = new C1540f();
        ?? r1 = f26047d;
        if (r1 != 0) {
            c1540f = r1;
        }
        String mo21485a = c1540f.mo21485a(str);
        if (file != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(file.getAbsolutePath());
            String str2 = File.separator;
            sb.append(str2);
            sb.append(mo21485a);
            sb.append(".download");
            CommonUtil.deleteFile(sb.toString());
            CommonUtil.deleteFile(file.getAbsolutePath() + str2 + mo21485a);
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(StorageUtils.getIndividualCacheDirectory(context.getApplicationContext()).getAbsolutePath());
        String str3 = File.separator;
        sb2.append(str3);
        sb2.append(mo21485a);
        sb2.append(".download");
        CommonUtil.deleteFile(sb2.toString());
        CommonUtil.deleteFile(StorageUtils.getIndividualCacheDirectory(context.getApplicationContext()).getAbsolutePath() + str3 + mo21485a);
    }

    @Override // com.shuyu.gsyvideoplayer.p362l.AbstractC6575b
    public void doCacheLogic(Context context, IMediaPlayer iMediaPlayer, String str, Map<String, String> map, File file) {
        Map<String, String> map2 = C6578d.f26055a;
        map2.clear();
        if (map != null) {
            map2.putAll(map);
        }
        if (str.startsWith("http") && !str.contains("127.0.0.1") && !str.contains(".m3u8")) {
            C1510g m5134c = m5134c(context.getApplicationContext(), file);
            if (m5134c != null) {
                String m21581j = m5134c.m21581j(str);
                boolean z = !m21581j.startsWith("http");
                this.f26050g = z;
                if (!z) {
                    m5134c.m21575p(this, str);
                }
                str = m21581j;
            }
        } else if (!str.startsWith("http") && !str.startsWith("rtmp") && !str.startsWith("rtsp") && !str.contains(".m3u8")) {
            this.f26050g = true;
        }
        try {
            iMediaPlayer.setDataSource(context, Uri.parse(str), map);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /* renamed from: e */
    public C1510g m5132e(Context context) {
        C1510g.C1512b m21564e = new C1510g.C1512b(context.getApplicationContext()).m21564e(this.f26052i);
        int i = f26045b;
        if (i > 0) {
            m21564e.m21562g(i);
        } else {
            m21564e.m21561h(f26044a);
        }
        m21564e.m21563f(this.f26053j);
        m21564e.m21560i(this.f26054k);
        return m21564e.m21568a();
    }

    /* renamed from: f */
    public C1510g m5131f(Context context, File file) {
        if (!file.exists()) {
            file.mkdirs();
        }
        C1510g.C1512b c1512b = new C1510g.C1512b(context);
        c1512b.m21566c(file);
        int i = f26045b;
        if (i > 0) {
            c1512b.m21562g(i);
        } else {
            c1512b.m21561h(f26044a);
        }
        c1512b.m21564e(this.f26052i);
        c1512b.m21563f(this.f26053j);
        c1512b.m21560i(this.f26054k);
        AbstractC1534c abstractC1534c = f26047d;
        if (abstractC1534c != null) {
            c1512b.m21565d(abstractC1534c);
        }
        this.f26049f = file;
        return c1512b.m21568a();
    }

    @Override // com.shuyu.gsyvideoplayer.p362l.AbstractC6575b
    public boolean hadCached() {
        return this.f26050g;
    }

    @Override // com.shuyu.gsyvideoplayer.p362l.AbstractC6575b
    public void release() {
        C1510g c1510g = this.f26048e;
        if (c1510g != null) {
            try {
                c1510g.m21570u(this);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p362l.AbstractC6575b
    public void setCacheAvailableListener(AbstractC6575b.AbstractC6576a abstractC6576a) {
        this.f26051h = abstractC6576a;
    }
}

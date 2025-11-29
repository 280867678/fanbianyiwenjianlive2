package com.shuyu.gsyvideoplayer.p357l;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.shuyu.gsyvideoplayer.p357l.AbstractC6233b;
import com.shuyu.gsyvideoplayer.utils.CommonUtil;
import com.shuyu.gsyvideoplayer.utils.FileUtils;
import com.shuyu.gsyvideoplayer.utils.StorageUtils;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.TrustManager;
import p063c.p099g.p100a.AbstractC1490b;
import p063c.p099g.p100a.C1495g;
import p063c.p099g.p100a.p101t.AbstractC1519c;
import p063c.p099g.p100a.p101t.C1525f;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* renamed from: com.shuyu.gsyvideoplayer.l.c */
/* loaded from: classes.dex */
public class C6235c implements AbstractC6233b, AbstractC1490b {

    /* renamed from: a */
    public static int f25286a = 536870912;

    /* renamed from: b */
    public static int f25287b = -1;

    /* renamed from: c */
    private static C6235c f25288c;

    /* renamed from: d */
    private static AbstractC1519c f25289d;

    /* renamed from: e */
    protected C1495g f25290e;

    /* renamed from: f */
    protected File f25291f;

    /* renamed from: g */
    protected boolean f25292g;

    /* renamed from: h */
    private AbstractC6233b.AbstractC6234a f25293h;

    /* renamed from: i */
    protected C6236d f25294i = new C6236d();

    /* renamed from: j */
    private HostnameVerifier f25295j;

    /* renamed from: k */
    private TrustManager[] f25296k;

    /* renamed from: b */
    protected static C1495g m5008b(Context context) {
        C1495g c1495g = m5006d().f25290e;
        if (c1495g == null) {
            C6235c m5006d = m5006d();
            C1495g m5005e = m5006d().m5005e(context);
            m5006d.f25290e = m5005e;
            return m5005e;
        }
        return c1495g;
    }

    /* renamed from: c */
    public static C1495g m5007c(Context context, File file) {
        if (file == null) {
            return m5008b(context);
        }
        if (m5006d().f25291f == null || m5006d().f25291f.getAbsolutePath().equals(file.getAbsolutePath())) {
            C1495g c1495g = m5006d().f25290e;
            if (c1495g != null) {
                return c1495g;
            }
            C6235c m5006d = m5006d();
            C1495g m5004f = m5006d().m5004f(context, file);
            m5006d.f25290e = m5004f;
            return m5004f;
        }
        C1495g c1495g2 = m5006d().f25290e;
        if (c1495g2 != null) {
            c1495g2.m20543r();
        }
        C6235c m5006d2 = m5006d();
        C1495g m5004f2 = m5006d().m5004f(context, file);
        m5006d2.f25290e = m5004f2;
        return m5004f2;
    }

    /* renamed from: d */
    public static synchronized C6235c m5006d() {
        C6235c c6235c;
        synchronized (C6235c.class) {
            if (f25288c == null) {
                f25288c = new C6235c();
            }
            c6235c = f25288c;
        }
        return c6235c;
    }

    @Override // p063c.p099g.p100a.AbstractC1490b
    /* renamed from: a */
    public void mo5009a(File file, String str, int i) {
        AbstractC6233b.AbstractC6234a abstractC6234a = this.f25293h;
        if (abstractC6234a != null) {
            abstractC6234a.mo5010a(file, str, i);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p357l.AbstractC6233b
    public boolean cachePreview(Context context, File file, String str) {
        C1495g m5007c = m5007c(context.getApplicationContext(), file);
        if (m5007c != null) {
            str = m5007c.m20551j(str);
        }
        return !str.startsWith("http");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [c.g.a.t.c] */
    @Override // com.shuyu.gsyvideoplayer.p357l.AbstractC6233b
    public void clearCache(Context context, File file, String str) {
        if (TextUtils.isEmpty(str)) {
            FileUtils.deleteFiles(new File(StorageUtils.getIndividualCacheDirectory(context.getApplicationContext()).getAbsolutePath()));
            return;
        }
        C1525f c1525f = new C1525f();
        ?? r1 = f25289d;
        if (r1 != 0) {
            c1525f = r1;
        }
        String mo20455a = c1525f.mo20455a(str);
        if (file != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(file.getAbsolutePath());
            String str2 = File.separator;
            sb.append(str2);
            sb.append(mo20455a);
            sb.append(".download");
            CommonUtil.deleteFile(sb.toString());
            CommonUtil.deleteFile(file.getAbsolutePath() + str2 + mo20455a);
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(StorageUtils.getIndividualCacheDirectory(context.getApplicationContext()).getAbsolutePath());
        String str3 = File.separator;
        sb2.append(str3);
        sb2.append(mo20455a);
        sb2.append(".download");
        CommonUtil.deleteFile(sb2.toString());
        CommonUtil.deleteFile(StorageUtils.getIndividualCacheDirectory(context.getApplicationContext()).getAbsolutePath() + str3 + mo20455a);
    }

    @Override // com.shuyu.gsyvideoplayer.p357l.AbstractC6233b
    public void doCacheLogic(Context context, IMediaPlayer iMediaPlayer, String str, Map<String, String> map, File file) {
        Map<String, String> map2 = C6236d.f25297a;
        map2.clear();
        if (map != null) {
            map2.putAll(map);
        }
        if (str.startsWith("http") && !str.contains("127.0.0.1") && !str.contains(".m3u8")) {
            C1495g m5007c = m5007c(context.getApplicationContext(), file);
            if (m5007c != null) {
                String m20551j = m5007c.m20551j(str);
                boolean z = !m20551j.startsWith("http");
                this.f25292g = z;
                if (!z) {
                    m5007c.m20545p(this, str);
                }
                str = m20551j;
            }
        } else if (!str.startsWith("http") && !str.startsWith("rtmp") && !str.startsWith("rtsp") && !str.contains(".m3u8")) {
            this.f25292g = true;
        }
        try {
            iMediaPlayer.setDataSource(context, Uri.parse(str), map);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /* renamed from: e */
    public C1495g m5005e(Context context) {
        C1495g.C1497b m20534e = new C1495g.C1497b(context.getApplicationContext()).m20534e(this.f25294i);
        int i = f25287b;
        if (i > 0) {
            m20534e.m20532g(i);
        } else {
            m20534e.m20531h(f25286a);
        }
        m20534e.m20533f(this.f25295j);
        m20534e.m20530i(this.f25296k);
        return m20534e.m20538a();
    }

    /* renamed from: f */
    public C1495g m5004f(Context context, File file) {
        if (!file.exists()) {
            file.mkdirs();
        }
        C1495g.C1497b c1497b = new C1495g.C1497b(context);
        c1497b.m20536c(file);
        int i = f25287b;
        if (i > 0) {
            c1497b.m20532g(i);
        } else {
            c1497b.m20531h(f25286a);
        }
        c1497b.m20534e(this.f25294i);
        c1497b.m20533f(this.f25295j);
        c1497b.m20530i(this.f25296k);
        AbstractC1519c abstractC1519c = f25289d;
        if (abstractC1519c != null) {
            c1497b.m20535d(abstractC1519c);
        }
        this.f25291f = file;
        return c1497b.m20538a();
    }

    @Override // com.shuyu.gsyvideoplayer.p357l.AbstractC6233b
    public boolean hadCached() {
        return this.f25292g;
    }

    @Override // com.shuyu.gsyvideoplayer.p357l.AbstractC6233b
    public void release() {
        C1495g c1495g = this.f25290e;
        if (c1495g != null) {
            try {
                c1495g.m20540u(this);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p357l.AbstractC6233b
    public void setCacheAvailableListener(AbstractC6233b.AbstractC6234a abstractC6234a) {
        this.f25293h = abstractC6234a;
    }
}

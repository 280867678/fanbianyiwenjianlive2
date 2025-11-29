package com.one.cucumber.video.p303c;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.alipay.sdk.util.C2789f;
import com.danikula.videocache.AbstractC4442e;
import com.danikula.videocache.C4462i;
import com.danikula.videocache.p149b.C4402b;
import com.danikula.videocache.p149b.C4403c;
import com.danikula.videocache.p150c.C4428d;
import com.danikula.videocache.p150c.C4434g;
import com.danikula.videocache.p152d.AbstractC4441b;
import com.one.cucumber.utils.C10624ag;
import com.shuyu.gsyvideoplayer.p323b.AbstractC11638c;
import com.shuyu.gsyvideoplayer.utils.CommonUtil;
import com.shuyu.gsyvideoplayer.utils.FileUtils;
import com.shuyu.gsyvideoplayer.utils.StorageUtils;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* renamed from: com.one.cucumber.video.c.a */
/* loaded from: classes4.dex */
public class C10820a implements AbstractC4442e, AbstractC11638c {

    /* renamed from: e */
    private static C10820a f36866e;

    /* renamed from: a */
    protected C4462i f36867a;

    /* renamed from: b */
    protected Map<String, String> f36868b;

    /* renamed from: c */
    protected File f36869c;

    /* renamed from: d */
    protected boolean f36870d;

    /* renamed from: f */
    private AbstractC11638c.AbstractC11639a f36871f;

    /* renamed from: a */
    private int m35690a(long j, long j2) {
        if (j2 == 0) {
            return 100;
        }
        return (int) ((((float) j) / ((float) j2)) * 100.0f);
    }

    /* renamed from: b */
    public static synchronized C10820a m35686b() {
        C10820a aVar;
        synchronized (C10820a.class) {
            if (f36866e == null) {
                f36866e = new C10820a();
            }
            aVar = f36866e;
        }
        return aVar;
    }

    @Override // com.danikula.videocache.AbstractC4442e
    /* renamed from: a */
    public void mo33121a(File file, String str, int i) {
        if (this.f36871f != null && !TextUtils.isEmpty(str) && str.toLowerCase().endsWith("ts") && i == 100) {
            Map<String, Object> b = m35686b().f36867a.m55669b();
            String b2 = C4428d.m55826b(str);
            C4403c.m55921c(b);
            C4402b c = C4403c.m55920c(b, b2);
            if (c != null) {
                int c2 = C4403c.m55921c(b);
                int i2 = c.f12870a;
                C10624ag.m36660a("TTT", "onCacheAvailable: totalPercent: " + c2 + " currentNum:" + i2);
                this.f36871f.mo33074a(file, str, m35690a((long) i2, (long) c2));
            }
        }
    }

    @Override // com.danikula.videocache.AbstractC4442e
    /* renamed from: a */
    public void mo33128a() {
        C10624ag.m36660a("jinmu", C2789f.f5748a);
    }

    @Override // com.shuyu.gsyvideoplayer.p323b.AbstractC11638c
    /* renamed from: a */
    public void mo33124a(Context context, IMediaPlayer iMediaPlayer, String str, Map<String, String> map, File file) {
        if (str.startsWith("http") && !str.contains("127.0.0.1")) {
            C4462i b = m35684b(context.getApplicationContext(), file);
            if (b != null) {
                String a = b.m55678a(str);
                this.f36870d = !a.startsWith("http");
                if (!this.f36870d) {
                    b.m55682a(this, str);
                }
                if (file == null) {
                    b.f13015a.f12955a = StorageUtils.getIndividualCacheDirectory(context);
                } else {
                    b.f13015a.f12955a = file;
                }
                str = a;
            }
        } else if (!str.startsWith("http") && !str.startsWith("rtmp") && !str.startsWith("rtsp")) {
            this.f36870d = true;
        }
        try {
            iMediaPlayer.setDataSource(context, Uri.parse(str), map);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p323b.AbstractC11638c
    /* renamed from: a */
    public void mo33125a(Context context, File file, String str) {
        if (TextUtils.isEmpty(str)) {
            FileUtils.deleteFiles(new File(StorageUtils.getIndividualCacheDirectory(context.getApplicationContext()).getAbsolutePath()));
            return;
        }
        String a = new C4434g().mo55805a(str);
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

    @Override // com.shuyu.gsyvideoplayer.p323b.AbstractC11638c
    /* renamed from: c */
    public void mo33116c() {
        C4462i iVar = this.f36867a;
        if (iVar != null) {
            try {
                iVar.m55683a(this);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p323b.AbstractC11638c
    /* renamed from: b */
    public boolean mo33117b(Context context, File file, String str) {
        C4462i b = m35684b(context.getApplicationContext(), file);
        if (b != null) {
            str = b.m55678a(str);
        }
        return !str.startsWith("http");
    }

    @Override // com.shuyu.gsyvideoplayer.p323b.AbstractC11638c
    /* renamed from: d */
    public boolean mo33115d() {
        return this.f36870d;
    }

    @Override // com.shuyu.gsyvideoplayer.p323b.AbstractC11638c
    /* renamed from: a */
    public void mo33122a(AbstractC11638c.AbstractC11639a aVar) {
        this.f36871f = aVar;
    }

    /* renamed from: a */
    public C4462i m35688a(Context context, File file) {
        if (!file.exists()) {
            file.mkdirs();
        }
        C4462i.C4464a aVar = new C4462i.C4464a(context);
        aVar.m55645a(file);
        aVar.m55647a(new C10822a());
        this.f36869c = file;
        return aVar.m55652a();
    }

    /* renamed from: a */
    public void m35687a(C4462i iVar) {
        this.f36867a = iVar;
    }

    /* renamed from: a */
    public C4462i m35689a(Context context) {
        return new C4462i.C4464a(context.getApplicationContext()).m55647a(new C10822a()).m55652a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.one.cucumber.video.c.a$a */
    /* loaded from: classes4.dex */
    public class C10822a implements AbstractC4441b {
        private C10822a() {
        }

        @Override // com.danikula.videocache.p152d.AbstractC4441b
        /* renamed from: a */
        public Map<String, String> mo33114a(String str) {
            return C10820a.this.f36868b == null ? new HashMap() : C10820a.this.f36868b;
        }
    }

    /* renamed from: b */
    public static C4462i m35685b(Context context) {
        C4462i iVar = m35686b().f36867a;
        if (iVar != null) {
            return iVar;
        }
        C10820a b = m35686b();
        C4462i a = m35686b().m35689a(context);
        b.f36867a = a;
        return a;
    }

    /* renamed from: b */
    public static C4462i m35684b(Context context, File file) {
        return m35685b(context);
    }
}

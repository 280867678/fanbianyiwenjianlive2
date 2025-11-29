package com.shuyu.gsyvideoplayer.p323b;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.danikula.videocache.AbstractC4442e;
import com.danikula.videocache.C4462i;
import com.danikula.videocache.p150c.C4434g;
import com.danikula.videocache.p152d.AbstractC4441b;
import com.shuyu.gsyvideoplayer.p323b.AbstractC11638c;
import com.shuyu.gsyvideoplayer.utils.CommonUtil;
import com.shuyu.gsyvideoplayer.utils.FileUtils;
import com.shuyu.gsyvideoplayer.utils.StorageUtils;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* renamed from: com.shuyu.gsyvideoplayer.b.d */
/* loaded from: classes4.dex */
public class C11640d implements AbstractC4442e, AbstractC11638c {

    /* renamed from: e */
    private static C11640d f39748e;

    /* renamed from: a */
    protected C4462i f39749a;

    /* renamed from: b */
    protected Map<String, String> f39750b;

    /* renamed from: c */
    protected File f39751c;

    /* renamed from: d */
    protected boolean f39752d;

    /* renamed from: f */
    private AbstractC11638c.AbstractC11639a f39753f;

    @Override // com.danikula.videocache.AbstractC4442e
    /* renamed from: a */
    public void mo33128a() {
    }

    /* renamed from: b */
    public static synchronized C11640d m33120b() {
        C11640d dVar;
        synchronized (C11640d.class) {
            if (f39748e == null) {
                f39748e = new C11640d();
            }
            dVar = f39748e;
        }
        return dVar;
    }

    @Override // com.danikula.videocache.AbstractC4442e
    /* renamed from: a */
    public void mo33121a(File file, String str, int i) {
        AbstractC11638c.AbstractC11639a aVar = this.f39753f;
        if (aVar != null) {
            aVar.mo33074a(file, str, i);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p323b.AbstractC11638c
    /* renamed from: a */
    public void mo33124a(Context context, IMediaPlayer iMediaPlayer, String str, Map<String, String> map, File file) {
        if (str.startsWith("http") && !str.contains("127.0.0.1") && !str.contains(".m3u8")) {
            C4462i b = m33118b(context.getApplicationContext(), file);
            if (b != null) {
                String a = b.m55678a(str);
                this.f39752d = !a.startsWith("http");
                if (!this.f39752d) {
                    b.m55682a(this, str);
                }
                str = a;
            }
        } else if (!str.startsWith("http") && !str.startsWith("rtmp") && !str.startsWith("rtsp") && !str.contains(".m3u8")) {
            this.f39752d = true;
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
        C4462i iVar = this.f39749a;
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
        C4462i b = m33118b(context.getApplicationContext(), file);
        if (b != null) {
            str = b.m55678a(str);
        }
        return !str.startsWith("http");
    }

    @Override // com.shuyu.gsyvideoplayer.p323b.AbstractC11638c
    /* renamed from: d */
    public boolean mo33115d() {
        return this.f39752d;
    }

    @Override // com.shuyu.gsyvideoplayer.p323b.AbstractC11638c
    /* renamed from: a */
    public void mo33122a(AbstractC11638c.AbstractC11639a aVar) {
        this.f39753f = aVar;
    }

    /* renamed from: a */
    public C4462i m33126a(Context context, File file) {
        if (!file.exists()) {
            file.mkdirs();
        }
        C4462i.C4464a aVar = new C4462i.C4464a(context);
        aVar.m55645a(file);
        aVar.m55647a(new C11642a());
        this.f39751c = file;
        return aVar.m55652a();
    }

    /* renamed from: a */
    public void m33123a(C4462i iVar) {
        this.f39749a = iVar;
    }

    /* renamed from: a */
    public C4462i m33127a(Context context) {
        return new C4462i.C4464a(context.getApplicationContext()).m55647a(new C11642a()).m55652a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.shuyu.gsyvideoplayer.b.d$a */
    /* loaded from: classes4.dex */
    public class C11642a implements AbstractC4441b {
        private C11642a() {
        }

        @Override // com.danikula.videocache.p152d.AbstractC4441b
        /* renamed from: a */
        public Map<String, String> mo33114a(String str) {
            return C11640d.this.f39750b == null ? new HashMap() : C11640d.this.f39750b;
        }
    }

    /* renamed from: b */
    protected static C4462i m33119b(Context context) {
        C4462i iVar = m33120b().f39749a;
        if (iVar != null) {
            return iVar;
        }
        C11640d b = m33120b();
        C4462i a = m33120b().m33127a(context);
        b.f39749a = a;
        return a;
    }

    /* renamed from: b */
    public static C4462i m33118b(Context context, File file) {
        if (file == null) {
            return m33119b(context);
        }
        if (m33120b().f39751c == null || m33120b().f39751c.getAbsolutePath().equals(file.getAbsolutePath())) {
            C4462i iVar = m33120b().f39749a;
            if (iVar != null) {
                return iVar;
            }
            C11640d b = m33120b();
            C4462i a = m33120b().m33126a(context, file);
            b.f39749a = a;
            return a;
        }
        C4462i iVar2 = m33120b().f39749a;
        if (iVar2 != null) {
            iVar2.m55685a();
        }
        C11640d b2 = m33120b();
        C4462i a2 = m33120b().m33126a(context, file);
        b2.f39749a = a2;
        return a2;
    }
}

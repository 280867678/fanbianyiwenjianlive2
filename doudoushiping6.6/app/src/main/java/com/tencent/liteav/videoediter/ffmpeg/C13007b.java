package com.tencent.liteav.videoediter.ffmpeg;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.text.TextUtils;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.videoediter.ffmpeg.jni.TXFFQuickJointerJNI;
import java.io.File;
import java.io.IOException;
import java.util.List;

/* renamed from: com.tencent.liteav.videoediter.ffmpeg.b */
/* loaded from: classes5.dex */
public class C13007b implements TXFFQuickJointerJNI.AbstractC13014a {

    /* renamed from: a */
    private volatile boolean f45514a;

    /* renamed from: b */
    private volatile boolean f45515b;

    /* renamed from: c */
    private volatile boolean f45516c;

    /* renamed from: g */
    private Handler f45520g;

    /* renamed from: h */
    private HandlerThread f45521h;

    /* renamed from: i */
    private volatile AbstractC13012a f45522i;

    /* renamed from: e */
    private TXFFQuickJointerJNI f45518e = new TXFFQuickJointerJNI();

    /* renamed from: f */
    private Handler f45519f = new Handler(Looper.getMainLooper());

    /* renamed from: d */
    private volatile boolean f45517d = false;

    /* renamed from: com.tencent.liteav.videoediter.ffmpeg.b$a */
    /* loaded from: classes5.dex */
    public interface AbstractC13012a {
        /* renamed from: a */
        void mo26399a(C13007b bVar, float f);

        /* renamed from: a */
        void mo26398a(C13007b bVar, int i, String str);
    }

    public C13007b() {
        this.f45518e.setOnJoinerCallback(this);
    }

    /* renamed from: g */
    private void m27473g() {
        HandlerThread handlerThread = this.f45521h;
        if (handlerThread == null || !handlerThread.isAlive() || this.f45521h.isInterrupted()) {
            this.f45521h = new HandlerThread("Quick Jointer Thread");
            this.f45521h.start();
            this.f45520g = new Handler(this.f45521h.getLooper());
        }
    }

    /* renamed from: h */
    private void m27472h() {
        if (this.f45521h != null) {
            this.f45520g.post(new Runnable() { // from class: com.tencent.liteav.videoediter.ffmpeg.b.1
                @Override // java.lang.Runnable
                public void run() {
                    C13007b.this.f45521h.quit();
                    C13007b.this.f45521h = null;
                    C13007b.this.f45520g.removeCallbacksAndMessages(null);
                    C13007b.this.f45520g = null;
                }
            });
        }
    }

    /* renamed from: a */
    public int m27484a(String str) {
        if (this.f45516c) {
            TXCLog.m29916e("TXFFQuickJointerWrapper", "quick jointer is started, you must stop first!");
            return -1;
        } else if (TextUtils.isEmpty(str)) {
            TXCLog.m29916e("TXFFQuickJointerWrapper", "quick jointer setDstPath empty！！！");
            return -1;
        } else {
            File file = new File(str);
            if (file.exists()) {
                file.delete();
            }
            try {
                if (!file.createNewFile()) {
                    this.f45514a = false;
                    return -1;
                }
                this.f45518e.setDstPath(str);
                this.f45514a = !TextUtils.isEmpty(str);
                return 0;
            } catch (IOException e) {
                e.printStackTrace();
                this.f45514a = false;
                return -1;
            }
        }
    }

    /* renamed from: a */
    public boolean m27492a() {
        return this.f45518e.verify() == 0;
    }

    /* renamed from: a */
    public int m27483a(List<String> list) {
        if (this.f45516c) {
            TXCLog.m29916e("TXFFQuickJointerWrapper", "qucik jointer is started, you must stop frist!");
            return -1;
        }
        this.f45518e.setSrcPaths(list);
        this.f45515b = true;
        return 0;
    }

    /* renamed from: b */
    public int m27482b() {
        if (!this.f45515b || !this.f45514a) {
            return -1;
        }
        if (this.f45516c) {
            TXCLog.m29916e("TXFFQuickJointerWrapper", "qucik jointer is started, you must stop frist!");
            return -1;
        }
        m27473g();
        this.f45520g.post(new Runnable() { // from class: com.tencent.liteav.videoediter.ffmpeg.b.2
            @Override // java.lang.Runnable
            public void run() {
                C13007b.this.f45516c = true;
                if (C13007b.this.f45518e.verify() != 0) {
                    C13007b.this.m27491a(-1, "不符合快速合成的要求");
                    return;
                }
                int start = C13007b.this.f45518e.start();
                if (C13007b.this.f45516c) {
                    if (start < 0) {
                        C13007b.this.m27491a(-2, "合成失败");
                    } else {
                        C13007b.this.m27491a(0, "合成成功");
                    }
                    C13007b.this.f45516c = false;
                    return;
                }
                C13007b.this.m27491a(1, "取消合成");
            }
        });
        return 0;
    }

    /* renamed from: c */
    public int m27480c() {
        if (!this.f45516c) {
            return -1;
        }
        this.f45518e.stop();
        m27472h();
        this.f45516c = false;
        return 0;
    }

    /* renamed from: d */
    public void m27478d() {
        if (!this.f45517d) {
            m27480c();
            this.f45518e.setOnJoinerCallback(null);
            this.f45518e.destroy();
            this.f45522i = null;
            this.f45518e = null;
            this.f45517d = true;
        }
    }

    /* renamed from: e */
    public int m27476e() {
        TXFFQuickJointerJNI tXFFQuickJointerJNI = this.f45518e;
        if (tXFFQuickJointerJNI != null) {
            return tXFFQuickJointerJNI.getVideoWidth();
        }
        return 0;
    }

    /* renamed from: f */
    public int m27474f() {
        TXFFQuickJointerJNI tXFFQuickJointerJNI = this.f45518e;
        if (tXFFQuickJointerJNI != null) {
            return tXFFQuickJointerJNI.getVideoHeight();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m27491a(final int i, final String str) {
        if (this.f45522i != null) {
            this.f45519f.post(new Runnable() { // from class: com.tencent.liteav.videoediter.ffmpeg.b.3
                @Override // java.lang.Runnable
                public void run() {
                    if (C13007b.this.f45522i != null) {
                        C13007b.this.f45522i.mo26398a(C13007b.this, i, str);
                    }
                }
            });
        }
    }

    /* renamed from: a */
    public void m27490a(AbstractC13012a aVar) {
        this.f45522i = aVar;
    }

    @Override // com.tencent.liteav.videoediter.ffmpeg.jni.TXFFQuickJointerJNI.AbstractC13014a
    /* renamed from: a */
    public void mo27461a(final float f) {
        if (this.f45522i != null) {
            this.f45519f.post(new Runnable() { // from class: com.tencent.liteav.videoediter.ffmpeg.b.4
                @Override // java.lang.Runnable
                public void run() {
                    if (C13007b.this.f45522i != null) {
                        C13007b.this.f45522i.mo26399a(C13007b.this, f);
                    }
                }
            });
        }
    }
}

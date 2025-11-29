package com.tencent.liteav;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.app.NotificationManagerCompat;
import android.view.Surface;
import com.tencent.avroom.TXCAVRoomConstants;
import com.tencent.liteav.a;
import com.tencent.liteav.audio.TXCLiveBGMPlayer;
import com.tencent.liteav.audio.TXEAudioDef;
import com.tencent.liteav.audio.d;
import com.tencent.liteav.audio.e;
import com.tencent.liteav.basic.datareport.TXCDRApi;
import com.tencent.liteav.basic.e.l;
import com.tencent.liteav.basic.e.n;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.util.TXCTimeUtil;
import com.tencent.liteav.beauty.f;
import com.tencent.liteav.renderer.TXCGLSurfaceView;
import com.tencent.liteav.videoencoder.TXSVideoEncoderParam;
import com.tencent.liteav.videoencoder.b;
import com.tencent.rtmp.TXLiveConstants;
import com.tencent.rtmp.TXLivePusher;
import com.tencent.rtmp.TXLog;
import com.tencent.rtmp.ui.TXCloudVideoView;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLContext;

/* compiled from: TXCCaptureAndEnc.java */
/* loaded from: classes3.dex */
public class c extends com.tencent.liteav.basic.module.a implements a.b, d, com.tencent.liteav.basic.d.a, f, q, com.tencent.liteav.videoencoder.d {
    private static final String d = "c";
    private WeakReference<com.tencent.liteav.basic.d.a> A;
    private WeakReference<r> B;
    private com.tencent.liteav.beauty.d f;
    private TXSVideoEncoderParam h;
    private b i;
    private Context j;
    private h k;
    private com.tencent.liteav.basic.g.c x;
    private p e = null;
    private int g = -1;
    private int l = 0;
    private int m = 0;
    private int n = 0;

    /* renamed from: b  reason: collision with root package name */
    e f938b = null;
    TXLivePusher.OnBGMNotify c = null;
    private float o = 1.0f;
    private int p = 0;
    private float q = 0.0f;
    private TXCloudVideoView r = null;
    private Surface s = null;
    private int t = 0;
    private int u = 0;
    private com.tencent.liteav.basic.e.d v = null;
    private int w = 0;
    private long y = 0;
    private a z = null;
    private boolean C = false;
    private int D = -1;
    private int E = -1;

    /* renamed from: a  reason: collision with root package name */
    com.tencent.liteav.a f937a = new com.tencent.liteav.a(this);

    /* compiled from: TXCCaptureAndEnc.java */
    /* loaded from: classes3.dex */
    public interface a {
        void onEncAudio(byte[] bArr, long j, int i, int i2);

        void onEncVideo(com.tencent.liteav.basic.g.b bVar);

        void onEncVideoFormat(MediaFormat mediaFormat);

        void onRecordPcm(byte[] bArr, long j, int i, int i2, int i3);

        void onRecordRawPcm(byte[] bArr, long j, int i, int i2, int i3, boolean z);
    }

    @Override // com.tencent.liteav.beauty.f
    public void a(byte[] bArr, int i, int i2, int i3, long j) {
    }

    public c(Context context) {
        this.f = null;
        this.h = null;
        this.i = null;
        this.j = null;
        this.k = null;
        this.j = context.getApplicationContext();
        this.k = new h();
        this.f = new com.tencent.liteav.beauty.d(this.j, true);
        this.f.a((f) this);
        this.f.a((com.tencent.liteav.basic.d.a) this);
        this.h = new TXSVideoEncoderParam();
        this.i = null;
        com.tencent.liteav.basic.f.b.a().a(this.j);
    }

    public void a(long j) {
        this.y = j;
        setID("" + this.y);
    }

    public void a(a aVar) {
        this.z = aVar;
    }

    public void a(h hVar) {
        h hVar2 = this.k;
        int i = hVar2.k;
        boolean z = (hVar == null || (hVar2.x == hVar.x && hVar2.y == hVar.y && hVar2.z == hVar.z && hVar2.C == hVar.C && hVar2.A == hVar.A && hVar2.B == hVar.B)) ? false : true;
        if (hVar != null) {
            try {
                this.k = (h) hVar.clone();
            } catch (CloneNotSupportedException e) {
                this.k = new h();
                e.printStackTrace();
            }
        } else {
            this.k = new h();
        }
        k(i);
        if (i()) {
            u();
            w();
            p pVar = this.e;
            if (pVar != null) {
                pVar.c(this.k.l);
            }
            if (z) {
                v();
            }
        }
    }

    public void a(com.tencent.liteav.basic.d.a aVar) {
        this.A = new WeakReference<>(aVar);
    }

    public void a(byte[] bArr) {
        com.tencent.liteav.audio.b.a().a(bArr);
    }

    public void a(r rVar) {
        this.B = new WeakReference<>(rVar);
    }

    public int b() {
        return this.h.width;
    }

    public int c() {
        return this.h.height;
    }

    @Override // com.tencent.liteav.basic.module.a
    public void setID(String str) {
        super.setID(str);
        b bVar = this.i;
        if (bVar != null) {
            bVar.setID(str);
        }
        com.tencent.liteav.beauty.d dVar = this.f;
        if (dVar != null) {
            dVar.setID(str);
        }
    }

    public String d() {
        return com.tencent.liteav.audio.b.a().f() + " | " + com.tencent.liteav.audio.b.a().e() + "," + com.tencent.liteav.audio.b.a().d();
    }

    public int e() {
        p pVar;
        if (i()) {
            String str = d;
            TXCLog.w(str, "ignore startPush when pushing, status:" + this.m);
            return -2;
        }
        TXCDRApi.initCrashReport(this.j);
        this.m = 1;
        TXCLog.d(d, "startPusher");
        u();
        com.tencent.liteav.audio.b.a().a(this);
        h hVar = this.k;
        if ((hVar == null || !hVar.F) && this.l != 1 && (pVar = this.e) != null && !pVar.d()) {
            p pVar2 = this.e;
            if (pVar2 != null) {
                pVar2.e(true);
            }
        } else {
            com.tencent.liteav.audio.b.a().a(this.j);
        }
        w();
        TXCDRApi.txReportDAU(this.j, com.tencent.liteav.basic.datareport.a.br);
        return 0;
    }

    public void f() {
        if (!i()) {
            String str = d;
            TXCLog.w(str, "ignore stopPush when not pushing, status:" + this.m);
            return;
        }
        TXCLog.d(d, "stopPusher");
        this.m = 0;
        com.tencent.liteav.audio.b.a().b();
        com.tencent.liteav.audio.b.a().a((d) null);
        s();
        this.q = 0.0f;
        this.k.I = false;
        com.tencent.liteav.a aVar = this.f937a;
        if (aVar != null) {
            aVar.a();
        }
        this.x = null;
    }

    public void g() {
        if (this.m != 1) {
            String str = d;
            TXCLog.w(str, "ignore pause push when is not pushing, status:" + this.m);
            return;
        }
        this.m = 2;
        TXCLog.d(d, "pausePusher");
        h hVar = this.k;
        if ((hVar.w & 1) == 1) {
            com.tencent.liteav.a aVar = this.f937a;
            if (!(aVar == null || hVar.F || this.e == null)) {
                int i = hVar.v;
                int i2 = hVar.u;
                Bitmap bitmap = hVar.t;
                TXSVideoEncoderParam tXSVideoEncoderParam = this.h;
                aVar.a(i, i2, bitmap, tXSVideoEncoderParam.width, tXSVideoEncoderParam.height);
            }
            p pVar = this.e;
            if (pVar != null) {
                pVar.c();
            }
        }
        if ((this.k.w & 2) == 2) {
            com.tencent.liteav.audio.b.a().c(true);
        }
    }

    public void h() {
        if (this.m != 2) {
            String str = d;
            TXCLog.w(str, "ignore resume push when is not pause, status:" + this.m);
            return;
        }
        this.m = 1;
        TXCLog.d(d, "resumePusher");
        h hVar = this.k;
        if ((hVar.w & 1) == 1) {
            com.tencent.liteav.a aVar = this.f937a;
            if (aVar != null && !hVar.F) {
                aVar.a();
            }
            p pVar = this.e;
            if (pVar != null) {
                pVar.b();
            }
            v();
        }
        if ((this.k.w & 2) == 2) {
            com.tencent.liteav.audio.b.a().c(this.C);
            if ((1 & this.k.K) == 0) {
                com.tencent.liteav.audio.b.a().b();
                com.tencent.liteav.audio.b.a().a(this.k.q);
                com.tencent.liteav.audio.b.a().a(this.k.s, this.j);
                com.tencent.liteav.audio.b.a().d(this.p);
                com.tencent.liteav.audio.b.a().a(this.D, this.E);
                com.tencent.liteav.audio.b.a().a(this.o);
                com.tencent.liteav.audio.b.a().c(this.C);
                com.tencent.liteav.audio.b.a().a(this);
                com.tencent.liteav.audio.b.a().a(this.j);
            }
        }
    }

    public void a(final int i, final int i2, final int i3) {
        p pVar = this.e;
        if (pVar != null) {
            pVar.a(new Runnable() { // from class: com.tencent.liteav.c.1
                @Override // java.lang.Runnable
                public void run() {
                    if (!(i2 == 0 || i3 == 0)) {
                        c.this.k.f1192a = i2;
                        c.this.k.f1193b = i3;
                        if (c.this.e != null) {
                            c.this.e.a(i2, i3);
                        }
                    }
                    if (i != 0 && c.this.i != null) {
                        c.this.k.c = i;
                        c.this.i.a(i);
                    }
                }
            });
        }
    }

    public boolean i() {
        return this.m != 0;
    }

    public void j() {
        p pVar = this.e;
        if (pVar != null) {
            pVar.a(new Runnable() { // from class: com.tencent.liteav.c.5
                @Override // java.lang.Runnable
                public void run() {
                    if (c.this.e != null) {
                        c.this.e.b(true);
                    }
                    c cVar = c.this;
                    cVar.c(cVar.h.width, c.this.h.height);
                }
            });
        }
    }

    public void a(TXCloudVideoView tXCloudVideoView) {
        l lVar;
        if (this.k.F) {
            TXCLog.e(d, "enable pure audio push , so can not start preview!");
            return;
        }
        if (tXCloudVideoView != null) {
            l gLSurfaceView = tXCloudVideoView.getGLSurfaceView();
            lVar = gLSurfaceView;
            if (gLSurfaceView == null) {
                TXCGLSurfaceView tXCGLSurfaceView = new TXCGLSurfaceView(tXCloudVideoView.getContext());
                tXCloudVideoView.addVideoView(tXCGLSurfaceView);
                lVar = tXCGLSurfaceView;
            }
        } else {
            lVar = new com.tencent.liteav.basic.e.e();
        }
        this.l = 0;
        this.e = new b(this.j, this.k, lVar);
        this.e.a((q) this);
        this.e.a((com.tencent.liteav.basic.d.a) this);
        this.e.a();
        this.e.b(this.n);
        this.r = tXCloudVideoView;
        TXCloudVideoView tXCloudVideoView2 = this.r;
        if (tXCloudVideoView2 != null) {
            h hVar = this.k;
            tXCloudVideoView2.start(hVar.D, hVar.E, this.e);
        }
    }

    public void a(boolean z) {
        p pVar = this.e;
        if (pVar != null) {
            pVar.a(z);
            this.e = null;
            TXCloudVideoView tXCloudVideoView = this.r;
            if (tXCloudVideoView != null) {
                tXCloudVideoView.stop(z);
                this.r = null;
            }
            this.s = null;
            com.tencent.liteav.basic.e.d dVar = this.v;
            if (dVar != null) {
                dVar.a();
                this.v = null;
            }
        }
    }

    public void a(Surface surface) {
        if (this.r != null) {
            TXCLog.w(d, "camera preview view is not null, can't set surface");
        } else {
            this.s = surface;
        }
    }

    public void a(final int i, final int i2) {
        com.tencent.liteav.basic.e.d dVar = this.v;
        if (dVar != null) {
            dVar.a(new Runnable() { // from class: com.tencent.liteav.c.6
                @Override // java.lang.Runnable
                public void run() {
                    c.this.t = i;
                    c.this.u = i2;
                    if (c.this.x != null && c.this.v != null) {
                        c cVar = c.this;
                        cVar.a(cVar.x, true);
                    }
                }
            });
            return;
        }
        this.t = i;
        this.u = i2;
    }

    public void a(final n nVar) {
        TXCloudVideoView tXCloudVideoView = this.r;
        if (tXCloudVideoView != null) {
            TXCGLSurfaceView gLSurfaceView = tXCloudVideoView.getGLSurfaceView();
            if (gLSurfaceView != null) {
                gLSurfaceView.a(new n() { // from class: com.tencent.liteav.c.7
                    @Override // com.tencent.liteav.basic.e.n
                    public void onTakePhotoComplete(Bitmap bitmap) {
                        n nVar2 = nVar;
                        if (nVar2 != null) {
                            nVar2.onTakePhotoComplete(bitmap);
                        }
                    }
                });
                return;
            }
            return;
        }
        com.tencent.liteav.basic.e.d dVar = this.v;
        if (dVar != null) {
            dVar.a(new n() { // from class: com.tencent.liteav.c.8
                @Override // com.tencent.liteav.basic.e.n
                public void onTakePhotoComplete(Bitmap bitmap) {
                    n nVar2 = nVar;
                    if (nVar2 != null) {
                        nVar2.onTakePhotoComplete(bitmap);
                    }
                }
            });
        }
    }

    public void k() {
        if (Build.VERSION.SDK_INT < 21) {
            Bundle bundle = new Bundle();
            bundle.putString("EVT_MSG", "录屏失败,不支持的Android系统版本,需要5.0以上的系统");
            onNotifyEvent(TXLiveConstants.PUSH_ERR_SCREEN_CAPTURE_UNSURPORT, bundle);
            String str = d;
            TXLog.e(str, "Screen capture need running on Android Lollipop or higher version, current:" + Build.VERSION.SDK_INT);
            return;
        }
        this.l = 1;
        this.e = new l(this.j, this.k);
        this.e.a((com.tencent.liteav.basic.d.a) this);
        this.e.a((q) this);
        this.e.a();
        TXCDRApi.txReportDAU(this.j, com.tencent.liteav.basic.datareport.a.aG);
    }

    public void l() {
        if (this.e != null) {
            s();
            this.e.a(false);
            this.e = null;
        }
    }

    public void a(int i) {
        this.n = i;
        p pVar = this.e;
        if (pVar != null) {
            pVar.b(i);
        }
    }

    public boolean b(boolean z) {
        p pVar = this.e;
        if (pVar == null) {
            return false;
        }
        return pVar.d(z);
    }

    public boolean b(int i, int i2, int i3) {
        com.tencent.liteav.beauty.d dVar = this.f;
        if (dVar == null) {
            return true;
        }
        dVar.c(i);
        this.f.d(i2);
        this.f.e(i3);
        return true;
    }

    public void b(int i) {
        com.tencent.liteav.beauty.d dVar = this.f;
        if (dVar != null) {
            dVar.b(i);
        }
    }

    public void a(Bitmap bitmap) {
        com.tencent.liteav.beauty.d dVar = this.f;
        if (dVar != null) {
            dVar.a(bitmap);
        }
    }

    public void a(String str) {
        com.tencent.liteav.beauty.d dVar = this.f;
        if (dVar != null) {
            dVar.a(str);
        }
    }

    public void c(boolean z) {
        com.tencent.liteav.beauty.d dVar = this.f;
        if (dVar != null) {
            dVar.b(z);
        }
    }

    @TargetApi(18)
    public boolean b(String str) {
        com.tencent.liteav.beauty.d dVar = this.f;
        if (dVar != null) {
            return dVar.a(str, true);
        }
        return false;
    }

    public void c(int i) {
        com.tencent.liteav.beauty.d dVar = this.f;
        if (dVar != null) {
            dVar.g(i);
        }
    }

    public void d(int i) {
        com.tencent.liteav.beauty.d dVar = this.f;
        if (dVar != null) {
            dVar.h(i);
        }
    }

    public void a(float f) {
        com.tencent.liteav.beauty.d dVar = this.f;
        if (dVar != null) {
            dVar.a(f);
        }
    }

    public void e(int i) {
        com.tencent.liteav.beauty.d dVar = this.f;
        if (dVar != null) {
            dVar.i(i);
        }
    }

    public void f(int i) {
        com.tencent.liteav.beauty.d dVar = this.f;
        if (dVar != null) {
            dVar.j(i);
        }
    }

    public void g(int i) {
        com.tencent.liteav.beauty.d dVar = this.f;
        if (dVar != null) {
            dVar.k(i);
        }
    }

    public void h(int i) {
        com.tencent.liteav.beauty.d dVar = this.f;
        if (dVar != null) {
            dVar.l(i);
        }
    }

    public void d(boolean z) {
        this.C = z;
        com.tencent.liteav.audio.b.a().c(z);
    }

    public boolean m() {
        return this.C;
    }

    public void b(int i, int i2) {
        this.D = i;
        this.E = i2;
        com.tencent.liteav.audio.b.a().a(i, i2);
    }

    public void b(float f) {
        this.q = f;
        TXCLiveBGMPlayer.getInstance().setPitch(f);
    }

    public int n() {
        p pVar = this.e;
        if (pVar == null) {
            return 0;
        }
        return pVar.e();
    }

    public boolean i(int i) {
        p pVar = this.e;
        if (pVar == null) {
            return false;
        }
        return pVar.a(i);
    }

    public boolean e(boolean z) {
        p pVar = this.e;
        if (pVar == null) {
            return false;
        }
        pVar.c(z);
        return true;
    }

    public void c(float f) {
        p pVar = this.e;
        if (pVar != null) {
            pVar.a(f);
        }
    }

    public void j(int i) {
        this.p = i;
        com.tencent.liteav.audio.b.a().d(i);
        TXCDRApi.txReportDAU(this.j, com.tencent.liteav.basic.datareport.a.az);
    }

    private void a(int i, String str) {
        Bundle bundle = new Bundle();
        bundle.putLong(TXCAVRoomConstants.EVT_USERID, this.y);
        bundle.putInt(TXCAVRoomConstants.EVT_ID, i);
        bundle.putLong("EVT_TIME", TXCTimeUtil.getTimeTick());
        if (str != null) {
            bundle.putCharSequence("EVT_MSG", str);
        }
        com.tencent.liteav.basic.util.b.a(this.A, i, bundle);
    }

    public boolean c(String str) {
        if (!com.tencent.liteav.audio.b.a().c()) {
            return false;
        }
        TXCDRApi.txReportDAU(this.j, com.tencent.liteav.basic.datareport.a.aA);
        return TXCLiveBGMPlayer.getInstance().startPlay(str, com.tencent.liteav.audio.b.a().f());
    }

    public boolean o() {
        TXCLiveBGMPlayer.getInstance().stopPlay();
        return true;
    }

    public boolean p() {
        TXCLiveBGMPlayer.getInstance().pause();
        return true;
    }

    public boolean q() {
        TXCLiveBGMPlayer.getInstance().resume();
        return true;
    }

    public boolean d(float f) {
        this.o = f;
        com.tencent.liteav.audio.b.a().a(f);
        return true;
    }

    public boolean e(float f) {
        TXCLiveBGMPlayer.getInstance().setVolume(f);
        return true;
    }

    public int d(String str) {
        return (int) TXCLiveBGMPlayer.getInstance().getMusicDuration(str);
    }

    public void a(TXLivePusher.OnBGMNotify onBGMNotify) {
        if (onBGMNotify == null) {
            this.f938b = null;
            this.c = null;
            TXCLiveBGMPlayer.getInstance().setOnPlayListener(null);
            return;
        }
        this.c = onBGMNotify;
        if (this.f938b == null) {
            this.f938b = new e() { // from class: com.tencent.liteav.c.9
                @Override // com.tencent.liteav.audio.e
                public void a() {
                    TXLivePusher.OnBGMNotify onBGMNotify2 = c.this.c;
                    if (onBGMNotify2 != null) {
                        onBGMNotify2.onBGMStart();
                    }
                }

                @Override // com.tencent.liteav.audio.e
                public void a(int i) {
                    TXLivePusher.OnBGMNotify onBGMNotify2 = c.this.c;
                    if (onBGMNotify2 != null) {
                        onBGMNotify2.onBGMComplete(i);
                    }
                }

                @Override // com.tencent.liteav.audio.e
                public void a(long j, long j2) {
                    TXLivePusher.OnBGMNotify onBGMNotify2 = c.this.c;
                    if (onBGMNotify2 != null) {
                        onBGMNotify2.onBGMProgress(j, j2);
                    }
                }
            };
        }
        TXCLiveBGMPlayer.getInstance().setOnPlayListener(this.f938b);
    }

    public int a(byte[] bArr, int i, int i2, int i3) {
        int a2 = a(i2, i3, (EGLContext) null);
        if (a2 != 0) {
            return a2;
        }
        b bVar = this.i;
        if (bVar == null) {
            return 0;
        }
        bVar.a(bArr, i, i2, i3, TXCTimeUtil.getTimeTick());
        return 0;
    }

    public int c(int i, int i2, int i3) {
        int a2 = a(i2, i3, ((EGL10) EGLContext.getEGL()).eglGetCurrentContext());
        if (a2 != 0) {
            return a2;
        }
        b bVar = this.i;
        if (bVar == null) {
            return 0;
        }
        bVar.a(i, i2, i3, TXCTimeUtil.getTimeTick());
        return 0;
    }

    @Override // com.tencent.liteav.audio.d
    public void onRecordRawPcmData(byte[] bArr, long j, int i, int i2, int i3, boolean z) {
        a aVar = this.z;
        if (aVar != null) {
            aVar.onRecordRawPcm(bArr, j, i, i2, i3, z);
        }
    }

    @Override // com.tencent.liteav.audio.d
    public void onRecordPcmData(byte[] bArr, long j, int i, int i2, int i3) {
        a aVar = this.z;
        if (aVar != null) {
            aVar.onRecordPcm(bArr, j, i, i2, i3);
        }
    }

    @Override // com.tencent.liteav.audio.d
    public void onRecordEncData(byte[] bArr, long j, int i, int i2, int i3) {
        a aVar = this.z;
        if (aVar != null) {
            aVar.onEncAudio(bArr, j, i, i2);
        }
    }

    @Override // com.tencent.liteav.audio.d
    public void onRecordError(int i, String str) {
        String str2 = d;
        TXCLog.e(str2, "onRecordError code = " + i + ":" + str);
        if (i == TXEAudioDef.TXE_AUDIO_RECORD_ERR_NO_MIC_PERMIT) {
            a(TXLiveConstants.PUSH_ERR_OPEN_MIC_FAIL, "打开麦克风失败");
        }
    }

    @Override // com.tencent.liteav.beauty.f
    public int a(com.tencent.liteav.basic.g.c cVar) {
        r rVar;
        WeakReference<r> weakReference = this.B;
        if (!(weakReference == null || (rVar = weakReference.get()) == null)) {
            cVar.f854a = rVar.onTextureCustomProcess(cVar.f854a, cVar.d, cVar.e);
        }
        a(cVar, false);
        return cVar.f854a;
    }

    @Override // com.tencent.liteav.beauty.f
    public void a(com.tencent.liteav.basic.g.c cVar, long j) {
        d(cVar.f854a, cVar.d, cVar.e);
    }

    @Override // com.tencent.liteav.videoencoder.d
    public void onEncodeNAL(com.tencent.liteav.basic.g.b bVar, int i) {
        if (i == 0) {
            a aVar = this.z;
            if (aVar != null && bVar != null) {
                aVar.onEncVideo(bVar);
            }
        } else if (i == 10000004 && this.g == 1) {
            this.k.j = 0;
            a(TXLiveConstants.PUSH_WARNING_HW_ACCELERATION_FAIL, "硬编码启动失败,采用软编码");
        }
    }

    @Override // com.tencent.liteav.videoencoder.d
    public void onEncodeFormat(MediaFormat mediaFormat) {
        a aVar = this.z;
        if (aVar != null) {
            aVar.onEncVideoFormat(mediaFormat);
        }
    }

    @Override // com.tencent.liteav.basic.d.a
    public void onNotifyEvent(int i, Bundle bundle) {
        if (bundle != null) {
            bundle.putLong(TXCAVRoomConstants.EVT_USERID, this.y);
        }
        com.tencent.liteav.basic.util.b.a(this.A, i, bundle);
    }

    @Override // com.tencent.liteav.a.b
    public void a(final Bitmap bitmap, final ByteBuffer byteBuffer, final int i, final int i2) {
        p pVar = this.e;
        if (pVar != null) {
            pVar.a(new Runnable() { // from class: com.tencent.liteav.c.10
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        int width = bitmap.getWidth();
                        int height = bitmap.getHeight();
                        c.this.f.a(com.tencent.liteav.basic.util.b.a(width, height, i, i2));
                        c.this.f.a(false);
                        c.this.f.a(i, i2);
                        c.this.f.a(0);
                        c.this.f.a(byteBuffer.array(), width, height, 0, 2, 0);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });
        }
    }

    @Override // com.tencent.liteav.a.b
    public void a(final b bVar) {
        p pVar = this.e;
        if (pVar != null) {
            pVar.a(new Runnable() { // from class: com.tencent.liteav.c.11
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (bVar != null) {
                            bVar.a();
                            bVar.a((com.tencent.liteav.videoencoder.d) null);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });
        } else if (bVar != null) {
            try {
                bVar.a();
                bVar.a((com.tencent.liteav.videoencoder.d) null);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.tencent.liteav.a.b
    public void a() {
        com.tencent.liteav.audio.b.a().b();
        com.tencent.liteav.audio.b.a().a((d) null);
    }

    @Override // com.tencent.liteav.q
    public void a(SurfaceTexture surfaceTexture) {
        com.tencent.liteav.beauty.d dVar = this.f;
        if (dVar != null) {
            dVar.a();
        }
    }

    @Override // com.tencent.liteav.q
    public void b(com.tencent.liteav.basic.g.c cVar) {
        if (this.f != null && !this.k.F && this.e != null) {
            TXSVideoEncoderParam tXSVideoEncoderParam = this.h;
            if (!(tXSVideoEncoderParam.height == cVar.g && tXSVideoEncoderParam.width == cVar.f)) {
                d(cVar.f, cVar.g);
            }
            this.w = cVar.j;
            this.f.a(cVar, cVar.f855b, 0);
        }
    }

    @Override // com.tencent.liteav.q
    public void r() {
        r rVar;
        com.tencent.liteav.beauty.d dVar = this.f;
        if (dVar != null) {
            dVar.a();
        }
        t();
        WeakReference<r> weakReference = this.B;
        if (weakReference != null && (rVar = weakReference.get()) != null) {
            rVar.onTextureDestoryed();
        }
    }

    private void a(int i, int i2, int i3, EGLContext eGLContext) {
        String str = d;
        TXCLog.d(str, "New encode size width = " + i + " height = " + i2 + " encType = " + i3);
        t();
        this.g = i3;
        this.i = new b(this.g);
        if ((this.k.K & 2) != 2) {
            p pVar = this.e;
            eGLContext = pVar != null ? pVar.f() : null;
        } else if (eGLContext == null) {
            eGLContext = this.i.a(i, i2);
        }
        TXSVideoEncoderParam tXSVideoEncoderParam = this.h;
        tXSVideoEncoderParam.width = i;
        tXSVideoEncoderParam.height = i2;
        h hVar = this.k;
        tXSVideoEncoderParam.fps = hVar.h;
        tXSVideoEncoderParam.gop = hVar.i;
        tXSVideoEncoderParam.encoderProfile = hVar.n ? 3 : 1;
        TXSVideoEncoderParam tXSVideoEncoderParam2 = this.h;
        tXSVideoEncoderParam2.encoderMode = 1;
        tXSVideoEncoderParam2.glContext = eGLContext;
        tXSVideoEncoderParam2.realTime = this.k.I;
        this.i.a((com.tencent.liteav.videoencoder.d) this);
        this.i.a((com.tencent.liteav.basic.d.a) this);
        this.i.a(this.h);
        this.i.a(this.k.c);
        this.i.setID(getID());
    }

    private void d(int i, int i2, int i3) {
        b(i2, i3, (EGLContext) null);
        b bVar = this.i;
        if (bVar != null) {
            bVar.a(i, i2, i3, TXCTimeUtil.getTimeTick());
        }
    }

    private int a(int i, int i2, EGLContext eGLContext) {
        h hVar = this.k;
        if (hVar == null) {
            return -5;
        }
        int i3 = hVar.k;
        int i4 = 1280;
        int i5 = 720;
        if (i3 == 0) {
            i4 = 368;
            i5 = 640;
        } else if (i3 == 1) {
            i4 = 544;
            i5 = 960;
        } else if (i3 == 2) {
            i4 = 720;
            i5 = 1280;
        } else if (i3 == 3) {
            i4 = 640;
            i5 = 368;
        } else if (i3 == 4) {
            i4 = 960;
            i5 = 544;
        } else if (i3 != 5) {
            TXCLog.e(d, "sendCustomYUVData: invalid video_resolution");
            return -1;
        }
        if (i4 > i || i5 > i2) {
            return -4;
        }
        if (this.k.F) {
            t();
            return NotificationManagerCompat.IMPORTANCE_UNSPECIFIED;
        }
        b(i4, i5, eGLContext);
        return 0;
    }

    private void b(int i, int i2, EGLContext eGLContext) {
        int i3 = this.k.j;
        int i4 = 2;
        if (i3 != 0) {
            if (i3 == 1) {
                i4 = 1;
            } else if (i3 == 2) {
                i4 = 3;
            }
        }
        if (this.l == 1) {
            i4 = 1;
        }
        int i5 = this.k.i;
        if (this.i != null) {
            TXSVideoEncoderParam tXSVideoEncoderParam = this.h;
            if (tXSVideoEncoderParam.width == i && tXSVideoEncoderParam.height == i2 && this.g == i4 && tXSVideoEncoderParam.gop == i5) {
                return;
            }
        }
        a(i, i2, i4, eGLContext);
    }

    public void s() {
        if (this.i != null) {
            p pVar = this.e;
            if (pVar != null) {
                pVar.a(new Runnable() { // from class: com.tencent.liteav.c.12
                    @Override // java.lang.Runnable
                    public void run() {
                        c.this.t();
                    }
                });
            } else {
                t();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t() {
        try {
            if (this.i != null) {
                this.i.a();
                this.i.a((com.tencent.liteav.videoencoder.d) null);
                this.i = null;
            }
            this.h.width = 0;
            this.h.height = 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void u() {
        if ((this.k.K & 1) != 0) {
            com.tencent.liteav.audio.b.a().a(true);
            com.tencent.liteav.audio.b.a().c(this.k.r);
            com.tencent.liteav.audio.b.a().a(this.k.q);
        } else {
            com.tencent.liteav.audio.b.a().c(1);
            com.tencent.liteav.audio.b.a().a(this.k.q);
        }
        com.tencent.liteav.audio.b.a().a(this.k.s, this.j);
        com.tencent.liteav.audio.b.a().c(this.C);
        TXCLiveBGMPlayer.getInstance().switchAecType(com.tencent.liteav.audio.b.a().f());
        TXCLiveBGMPlayer.getInstance().setPitch(this.q);
    }

    private void k(int i) {
        p pVar = this.e;
        if (pVar != null && pVar.d()) {
            h hVar = this.k;
            if (i != hVar.k && !hVar.M && this.l == 0) {
                this.e.a(new Runnable() { // from class: com.tencent.liteav.c.2
                    @Override // java.lang.Runnable
                    public void run() {
                        c.this.k.a();
                        if (c.this.e != null) {
                            c.this.e.d(c.this.k.k);
                            c.this.e.b(false);
                        }
                    }
                });
                return;
            }
        }
        this.k.a();
        p pVar2 = this.e;
        if (pVar2 != null && pVar2.d()) {
            this.e.a(new Runnable() { // from class: com.tencent.liteav.c.3
                @Override // java.lang.Runnable
                public void run() {
                    if (c.this.e != null) {
                        c.this.e.a(c.this.k.f1192a, c.this.k.f1193b);
                        c.this.e.d(c.this.k.k);
                    }
                }
            });
        }
    }

    private void v() {
        p pVar = this.e;
        if (pVar != null) {
            pVar.a(new Runnable() { // from class: com.tencent.liteav.c.4
                @Override // java.lang.Runnable
                public void run() {
                    c cVar = c.this;
                    cVar.c(cVar.h.width, c.this.h.height);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(int i, int i2) {
        h hVar = this.k;
        float f = hVar.C;
        if (f != -1.0f) {
            com.tencent.liteav.beauty.d dVar = this.f;
            if (dVar != null) {
                dVar.a(hVar.x, hVar.A, hVar.B, f);
                return;
            }
            return;
        }
        com.tencent.liteav.beauty.d dVar2 = this.f;
        if (dVar2 != null && i != 0 && i2 != 0) {
            Bitmap bitmap = hVar.x;
            float f2 = i;
            dVar2.a(bitmap, hVar.y / f2, hVar.z / i2, bitmap == null ? 0.0f : bitmap.getWidth() / f2);
        }
    }

    private void w() {
        com.tencent.liteav.beauty.d dVar = this.f;
        if (dVar == null) {
            return;
        }
        if (this.k.I) {
            dVar.f(0);
        } else {
            dVar.f(3);
        }
    }

    private void d(int i, int i2) {
        c(i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.tencent.liteav.basic.g.c cVar, boolean z) {
        p pVar;
        this.x = cVar;
        if (this.r != null) {
            p pVar2 = this.e;
            if (pVar2 != null) {
                pVar2.a(cVar);
                return;
            }
            return;
        }
        if (this.s != null) {
            com.tencent.liteav.basic.e.d dVar = this.v;
            if (!(dVar == null || dVar.b() == this.s)) {
                this.v.a();
                this.v = null;
            }
            if (!(this.v != null || (pVar = this.e) == null || pVar.f() == null)) {
                this.v = new com.tencent.liteav.basic.e.d();
                this.v.a(this.e.f(), this.s);
            }
        } else {
            com.tencent.liteav.basic.e.d dVar2 = this.v;
            if (dVar2 != null) {
                dVar2.a();
                this.v = null;
            }
        }
        com.tencent.liteav.basic.e.d dVar3 = this.v;
        if (dVar3 != null) {
            dVar3.a(cVar.f854a, cVar.h, this.w, this.t, this.u, cVar.d, cVar.e, z);
        }
    }

    public void a(float f, float f2) {
        p pVar = this.e;
        if (pVar != null && this.k.D) {
            pVar.a(f, f2);
        }
    }
}

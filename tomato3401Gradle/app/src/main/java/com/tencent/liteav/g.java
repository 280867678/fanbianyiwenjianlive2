package com.tencent.liteav;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.Matrix;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import android.view.TextureView;
import com.tencent.liteav.basic.d.a;
import com.tencent.liteav.basic.datareport.TXCDRApi;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.module.TXCStatus;
import com.tencent.liteav.basic.util.TXCTimeUtil;
import com.tencent.liteav.basic.util.b;
import com.tencent.liteav.h.a;
import com.tencent.liteav.k;
import com.tencent.liteav.network.TXCStreamDownloader;
import com.tencent.liteav.network.h;
import com.tencent.liteav.renderer.a;
import com.tencent.liteav.renderer.f;
import com.tencent.liteav.renderer.i;
import com.tencent.rtmp.TXLiveConstants;
import com.tencent.rtmp.TXLivePlayer;
import com.tencent.rtmp.ui.TXCloudVideoView;
import com.tencent.ugc.TXRecordCommon;

/* compiled from: TXCLivePlayer.java */
/* loaded from: classes3.dex */
public class g extends s implements a, k.a, h, a.AbstractC0088a, com.tencent.liteav.renderer.h {
    private TXLivePlayer.ITXAudioRawDataListener A;
    private com.tencent.liteav.renderer.a f;
    private TextureView i;
    private com.tencent.liteav.h.a p;
    private TXRecordCommon.ITXVideoRecordListener q;
    private d r;
    private int z;

    /* renamed from: a  reason: collision with root package name */
    private k f1114a = null;
    private TXCStreamDownloader g = null;
    private boolean j = false;
    private boolean k = false;
    private int l = 0;
    private int m = 0;
    private int n = 16;
    private boolean o = false;
    private int s = 0;
    private int t = 0;
    private i u = null;
    private i v = null;
    private float[] w = {1.0f, 0.0f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f, 1.0f};
    private float[] x = new float[16];
    private String y = "";
    private String B = "";
    private boolean C = false;
    private long D = 0;
    private long E = 0;
    private boolean F = false;
    private Handler h = new Handler(Looper.getMainLooper());

    @Override // com.tencent.liteav.k.a
    public void a(long j) {
    }

    @Override // com.tencent.liteav.s
    public boolean f() {
        return true;
    }

    public g(Context context) {
        super(context);
        this.f = null;
        this.f = new com.tencent.liteav.renderer.a();
        this.f.a((com.tencent.liteav.basic.d.a) this);
    }

    @Override // com.tencent.liteav.s
    public void a(TXCloudVideoView tXCloudVideoView) {
        TextureView videoView;
        TXCloudVideoView tXCloudVideoView2 = this.d;
        if (!(tXCloudVideoView2 == null || tXCloudVideoView2 == tXCloudVideoView || (videoView = tXCloudVideoView2.getVideoView()) == null)) {
            this.d.removeView(videoView);
        }
        super.a(tXCloudVideoView);
        TXCloudVideoView tXCloudVideoView3 = this.d;
        if (tXCloudVideoView3 != null) {
            this.i = tXCloudVideoView3.getVideoView();
            if (this.i == null) {
                this.i = new TextureView(this.d.getContext());
            }
            this.d.addVideoView(this.i);
        }
        com.tencent.liteav.renderer.a aVar = this.f;
        if (aVar != null) {
            aVar.a(this.i);
        }
    }

    @Override // com.tencent.liteav.s
    public void a(Surface surface) {
        com.tencent.liteav.renderer.a aVar = this.f;
        if (aVar != null) {
            aVar.a(surface);
        }
    }

    @Override // com.tencent.liteav.s
    public void a(int i, int i2) {
        com.tencent.liteav.renderer.a aVar = this.f;
        if (aVar != null) {
            aVar.c(i, i2);
        }
    }

    @Override // com.tencent.liteav.s
    public void a(i iVar) {
        super.a(iVar);
        k kVar = this.f1114a;
        if (kVar != null) {
            kVar.a(iVar);
        }
    }

    @Override // com.tencent.liteav.s
    public int a(String str, int i) {
        if (c()) {
            TXCLog.w("TXCLivePlayer", "play: ignore start play when is playing");
            return -2;
        }
        this.y = str;
        this.z = i;
        b(str);
        this.k = true;
        e(i);
        int b2 = b(str, i);
        if (b2 != 0) {
            this.k = false;
            l();
            k();
            TextureView textureView = this.i;
            if (textureView != null) {
                textureView.setVisibility(8);
            }
        } else {
            m();
            r();
            TXCDRApi.txReportDAU(this.c, com.tencent.liteav.basic.datareport.a.bq);
            try {
                if (Class.forName("com.tencent.liteav.demo.play.SuperPlayerView") != null) {
                    TXCDRApi.txReportDAU(this.c, com.tencent.liteav.basic.datareport.a.bB);
                }
            } catch (Exception unused) {
            }
        }
        return b2;
    }

    @Override // com.tencent.liteav.s
    public int a(boolean z) {
        if (!c()) {
            TXCLog.w("TXCLivePlayer", "play: ignore stop play when not started");
            return -2;
        }
        TXCLog.v("TXCLivePlayer", "play: stop");
        this.k = false;
        l();
        k();
        TextureView textureView = this.i;
        if (textureView != null && z) {
            textureView.setVisibility(8);
        }
        n();
        s();
        o();
        return 0;
    }

    @Override // com.tencent.liteav.s
    public int a(String str) {
        TXCStreamDownloader tXCStreamDownloader;
        if (!c() || (tXCStreamDownloader = this.g) == null) {
            return -1;
        }
        boolean switchStream = tXCStreamDownloader.switchStream(str);
        if (this.f1114a != null) {
            TXCLog.w("TXCLivePlayer", " stream_switch video cache " + this.f1114a.e() + " audio cache " + this.f1114a.d());
        }
        if (!switchStream) {
            return -2;
        }
        this.y = str;
        return 0;
    }

    @Override // com.tencent.liteav.s
    public void a() {
        a(false);
    }

    @Override // com.tencent.liteav.s
    public void b() {
        a(this.y, this.z);
    }

    @Override // com.tencent.liteav.s
    public boolean c() {
        return this.k;
    }

    @Override // com.tencent.liteav.s
    public void a(int i) {
        k kVar = this.f1114a;
        if (kVar != null) {
            kVar.a(i);
        }
    }

    @Override // com.tencent.liteav.s
    public void b(int i) {
        k kVar = this.f1114a;
        if (kVar != null) {
            kVar.b(i);
        }
    }

    @Override // com.tencent.liteav.s
    public void b(boolean z) {
        this.j = z;
        k kVar = this.f1114a;
        if (kVar != null) {
            kVar.c(this.j);
        }
    }

    @Override // com.tencent.liteav.s
    public void a(Context context, int i) {
        k.a(context, i);
    }

    @Override // com.tencent.liteav.s
    public void a(TXRecordCommon.ITXVideoRecordListener iTXVideoRecordListener) {
        this.q = iTXVideoRecordListener;
    }

    @Override // com.tencent.liteav.s
    public int c(int i) {
        if (this.o) {
            TXCLog.e("TXCLivePlayer", "startRecord: there is existing uncompleted record task");
            return -1;
        }
        this.o = true;
        this.f.a((com.tencent.liteav.renderer.h) this);
        this.f.a((a.AbstractC0088a) this);
        TXCDRApi.txReportDAU(this.c, com.tencent.liteav.basic.datareport.a.av);
        return 0;
    }

    @Override // com.tencent.liteav.s
    public TextureView d() {
        return this.i;
    }

    @Override // com.tencent.liteav.s
    public void a(TXLivePlayer.ITXAudioRawDataListener iTXAudioRawDataListener) {
        this.A = iTXAudioRawDataListener;
    }

    @Override // com.tencent.liteav.s
    public int e() {
        if (!this.o) {
            TXCLog.w("TXCLivePlayer", "stopRecord: no recording task exist");
            return -1;
        }
        this.o = false;
        com.tencent.liteav.h.a aVar = this.p;
        if (aVar != null) {
            aVar.a();
            this.p = null;
        }
        return 0;
    }

    @Override // com.tencent.liteav.s
    public boolean a(byte[] bArr) {
        k kVar = this.f1114a;
        if (kVar != null) {
            return kVar.a(bArr);
        }
        return false;
    }

    @Override // com.tencent.liteav.s
    public void a(t tVar) {
        k kVar = this.f1114a;
        if (kVar != null) {
            kVar.a(tVar);
        }
    }

    private void h() {
        if (this.p == null) {
            this.s = this.f.m();
            this.t = this.f.n();
            a.C0082a j = j();
            this.p = new com.tencent.liteav.h.a(this.c);
            this.p.a(j);
            this.p.a(new a.b() { // from class: com.tencent.liteav.g.1
                @Override // com.tencent.liteav.h.a.b
                public void a(int i, String str, String str2, String str3) {
                    if (g.this.q != null) {
                        TXRecordCommon.TXRecordResult tXRecordResult = new TXRecordCommon.TXRecordResult();
                        if (i == 0) {
                            tXRecordResult.retCode = 0;
                        } else {
                            tXRecordResult.retCode = -1;
                        }
                        tXRecordResult.descMsg = str;
                        tXRecordResult.videoPath = str2;
                        tXRecordResult.coverPath = str3;
                        g.this.q.onRecordComplete(tXRecordResult);
                    }
                    g.this.f.a((com.tencent.liteav.renderer.h) null);
                    g.this.f.a((a.AbstractC0088a) null);
                }

                @Override // com.tencent.liteav.h.a.b
                public void a(long j2) {
                    if (g.this.q != null) {
                        g.this.q.onRecordProgress(j2);
                    }
                }
            });
        }
        if (this.u == null) {
            this.u = new i(true);
            this.u.b();
            this.u.b(this.s, this.t);
            this.u.a(this.s, this.t);
        }
        if (this.v == null) {
            this.v = new i(false);
            this.v.b();
            this.v.b(this.f.k(), this.f.l());
            this.v.a(this.f.k(), this.f.l());
            Matrix.setIdentityM(this.x, 0);
        }
    }

    private void i() {
        i iVar = this.u;
        if (iVar != null) {
            iVar.c();
            this.u = null;
        }
        i iVar2 = this.v;
        if (iVar2 != null) {
            iVar2.c();
            this.v = null;
        }
    }

    private a.C0082a j() {
        int i;
        int i2 = this.s;
        if (i2 <= 0 || (i = this.t) <= 0) {
            i2 = 480;
            i = 640;
        }
        a.C0082a aVar = new a.C0082a();
        aVar.f1197a = i2;
        aVar.f1198b = i;
        aVar.c = 20;
        aVar.d = (int) (Math.sqrt((i2 * i2 * 1.0d) + (i * i)) * 1.2d);
        aVar.h = this.l;
        aVar.i = this.m;
        aVar.j = this.n;
        aVar.f = com.tencent.liteav.h.a.a(this.c, ".mp4");
        aVar.g = com.tencent.liteav.h.a.a(this.c, ".jpg");
        aVar.e = this.f.b();
        TXCLog.d("TXCLivePlayer", "record config: " + aVar);
        return aVar;
    }

    private void e(int i) {
        TextureView textureView = this.i;
        boolean z = false;
        if (textureView != null) {
            textureView.setVisibility(0);
        }
        this.f1114a = new k(this.c, 1);
        this.f1114a.a((com.tencent.liteav.basic.d.a) this);
        this.f1114a.a(this.f);
        this.f1114a.a((k.a) this);
        this.f1114a.a(this.f1424b);
        this.f1114a.setID(this.B);
        k kVar = this.f1114a;
        if (i == 5) {
            z = true;
        }
        kVar.b(z);
        this.f1114a.c(this.j);
    }

    private void k() {
        k kVar = this.f1114a;
        if (kVar != null) {
            kVar.c();
            this.f1114a.a((f) null);
            this.f1114a.a((k.a) null);
            this.f1114a.a((com.tencent.liteav.basic.d.a) null);
            this.f1114a = null;
        }
    }

    private int b(String str, int i) {
        boolean z = false;
        if (i == 0) {
            this.g = new TXCStreamDownloader(this.c, 1);
        } else if (i == 5) {
            this.g = new TXCStreamDownloader(this.c, 4);
        } else {
            this.g = new TXCStreamDownloader(this.c, 0);
        }
        this.g.setID(this.B);
        this.g.setListener(this);
        this.g.setNotifyListener(this);
        this.g.setHeaders(this.f1424b.p);
        if (i == 5) {
            z = true;
        }
        if (z) {
            this.g.setRetryTimes(5);
            this.g.setRetryInterval(1);
        } else {
            this.g.setRetryTimes(this.f1424b.e);
            this.g.setRetryInterval(this.f1424b.f);
        }
        TXCStreamDownloader tXCStreamDownloader = this.g;
        i iVar = this.f1424b;
        return tXCStreamDownloader.start(str, iVar.j, iVar.l, iVar.k);
    }

    private void l() {
        TXCStreamDownloader tXCStreamDownloader = this.g;
        if (tXCStreamDownloader != null) {
            tXCStreamDownloader.setListener(null);
            this.g.setNotifyListener(null);
            this.g.stop();
            this.g = null;
        }
    }

    private void m() {
        this.r = new d(this.c);
        this.r.a(this.y);
        this.r.a(this.z == 5);
        this.r.d(this.B);
        this.r.a();
    }

    private void n() {
        d dVar = this.r;
        if (dVar != null) {
            dVar.c();
            this.r = null;
        }
    }

    private void b(String str) {
        this.B = String.format("%s-%d", str, Long.valueOf(TXCTimeUtil.getTimeTick() % 10000));
        k kVar = this.f1114a;
        if (kVar != null) {
            kVar.setID(this.B);
        }
        com.tencent.liteav.renderer.a aVar = this.f;
        if (aVar != null) {
            aVar.setID(this.B);
        }
        TXCStreamDownloader tXCStreamDownloader = this.g;
        if (tXCStreamDownloader != null) {
            tXCStreamDownloader.setID(this.B);
        }
        d dVar = this.r;
        if (dVar != null) {
            dVar.d(this.B);
        }
    }

    @Override // com.tencent.liteav.s
    public void g() {
        this.E = 0L;
        if (!this.C) {
            this.C = true;
            Handler handler = this.h;
            if (handler != null) {
                handler.postDelayed(new Runnable() { // from class: com.tencent.liteav.g.2
                    @Override // java.lang.Runnable
                    public void run() {
                        if (g.this.C) {
                            g.this.q();
                        }
                    }
                }, 1000L);
            }
        }
    }

    private void o() {
        this.C = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q() {
        if (this.D > 0) {
            Bundle bundle = new Bundle();
            bundle.putInt(TXLiveConstants.EVT_PLAY_PROGRESS, (int) (this.D / 1000));
            bundle.putInt(TXLiveConstants.EVT_PLAY_PROGRESS_MS, (int) this.D);
            onNotifyEvent(TXLiveConstants.PLAY_EVT_PLAY_PROGRESS, bundle);
        }
        Handler handler = this.h;
        if (handler != null && this.C) {
            handler.postDelayed(new Runnable() { // from class: com.tencent.liteav.g.3
                @Override // java.lang.Runnable
                public void run() {
                    if (g.this.C) {
                        g.this.q();
                    }
                }
            }, 1000L);
        }
    }

    private void r() {
        this.F = true;
        Handler handler = this.h;
        if (handler != null) {
            handler.postDelayed(new Runnable() { // from class: com.tencent.liteav.g.4
                @Override // java.lang.Runnable
                public void run() {
                    if (g.this.F) {
                        g.this.t();
                    }
                }
            }, 2000L);
        }
    }

    private void s() {
        this.F = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t() {
        int[] a2 = b.a();
        String str = (a2[0] / 10) + "/" + (a2[1] / 10) + "%";
        int d = TXCStatus.d(this.B, 7102);
        int d2 = TXCStatus.d(this.B, 7101);
        String c = TXCStatus.c(this.B, 7110);
        int e = (int) TXCStatus.e(this.B, 6002);
        Bundle bundle = new Bundle();
        com.tencent.liteav.renderer.a aVar = this.f;
        if (aVar != null) {
            bundle.putInt("VIDEO_WIDTH", aVar.m());
            bundle.putInt("VIDEO_HEIGHT", this.f.n());
        }
        k kVar = this.f1114a;
        if (kVar != null) {
            bundle.putInt("CACHE_SIZE", (int) kVar.e());
            bundle.putInt("CODEC_CACHE", (int) this.f1114a.d());
            bundle.putInt(TXLiveConstants.NET_STATUS_VIDEO_CACHE_SIZE, (int) this.f1114a.f());
            bundle.putInt(TXLiveConstants.NET_STATUS_V_DEC_CACHE_SIZE, this.f1114a.g());
            bundle.putInt(TXLiveConstants.NET_STATUS_AV_PLAY_INTERVAL, (int) this.f1114a.h());
            bundle.putString(TXLiveConstants.NET_STATUS_AUDIO_INFO, this.f1114a.m());
            bundle.putInt("NET_JITTER", this.f1114a.i());
            bundle.putInt(TXLiveConstants.NET_STATUS_AV_RECV_INTERVAL, (int) this.f1114a.j());
            bundle.putFloat(TXLiveConstants.NET_STATUS_AUDIO_PLAY_SPEED, this.f1114a.k());
            bundle.putInt(TXLiveConstants.NET_STATUS_VIDEO_GOP, (int) ((((this.f1114a.l() * 10) / (e == 0 ? 15 : e)) / 10.0f) + 0.5d));
        }
        bundle.putInt("NET_SPEED", d2 + d);
        bundle.putInt("VIDEO_FPS", e);
        bundle.putInt("VIDEO_BITRATE", d2);
        bundle.putInt("AUDIO_BITRATE", d);
        bundle.putCharSequence("SERVER_IP", c);
        bundle.putCharSequence("CPU_USAGE", str);
        b.a(this.e, 15001, bundle);
        k kVar2 = this.f1114a;
        if (kVar2 != null) {
            kVar2.n();
        }
        d dVar = this.r;
        if (dVar != null) {
            dVar.f();
        }
        Handler handler = this.h;
        if (handler != null && this.F) {
            handler.postDelayed(new Runnable() { // from class: com.tencent.liteav.g.5
                @Override // java.lang.Runnable
                public void run() {
                    if (g.this.F) {
                        g.this.t();
                    }
                }
            }, 2000L);
        }
    }

    @Override // com.tencent.liteav.network.h
    public void onPullAudio(com.tencent.liteav.basic.g.a aVar) {
        k kVar;
        if (this.k && (kVar = this.f1114a) != null) {
            kVar.a(aVar);
        }
    }

    @Override // com.tencent.liteav.network.h
    public void onPullNAL(com.tencent.liteav.basic.g.b bVar) {
        if (this.k) {
            try {
                if (this.f1114a != null) {
                    this.f1114a.a(bVar);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.tencent.liteav.basic.d.a
    public void onNotifyEvent(final int i, final Bundle bundle) {
        k kVar;
        if (-2302 == i && (kVar = this.f1114a) != null) {
            kVar.c((int) com.tencent.liteav.basic.f.b.a().a("Audio", "SmoothModeAdjust"));
        }
        Handler handler = this.h;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.tencent.liteav.g.6
                @Override // java.lang.Runnable
                public void run() {
                    b.a(g.this.e, i, bundle);
                    if (i == 2103 && g.this.f1114a != null) {
                        g.this.f1114a.r();
                    }
                }
            });
        }
    }

    @Override // com.tencent.liteav.renderer.h
    public int a(int i, float[] fArr) {
        i iVar;
        com.tencent.liteav.h.a aVar = this.p;
        if (!(!this.o || aVar == null || (iVar = this.u) == null)) {
            int d = iVar.d(i);
            aVar.a(d, TXCTimeUtil.getTimeTick());
            this.f.a(d, this.s, this.t, false, 0);
        }
        if (this.o) {
            h();
        } else {
            i();
        }
        return i;
    }

    @Override // com.tencent.liteav.renderer.a.AbstractC0088a
    public void d(int i) {
        i iVar;
        com.tencent.liteav.h.a aVar = this.p;
        if (!(!this.o || aVar == null || (iVar = this.v) == null)) {
            iVar.a(this.w);
            aVar.a(this.v.d(i), TXCTimeUtil.getTimeTick());
            this.v.a(this.x);
            this.v.c(i);
        }
        if (this.o) {
            h();
        } else {
            i();
        }
    }

    @Override // com.tencent.liteav.k.a
    public void a(SurfaceTexture surfaceTexture) {
        i();
        e();
    }

    @Override // com.tencent.liteav.k.a
    public void a(byte[] bArr, long j) {
        if (this.p != null) {
            if (j <= 0) {
                j = TXCTimeUtil.getTimeTick();
            }
            this.p.a(bArr, j);
        }
        TXLivePlayer.ITXAudioRawDataListener iTXAudioRawDataListener = this.A;
        if (iTXAudioRawDataListener != null) {
            iTXAudioRawDataListener.onPcmDataAvailable(bArr, j);
        }
        long j2 = this.E;
        if (j2 <= 0) {
            this.E = j;
        } else {
            this.D = j - j2;
        }
    }

    @Override // com.tencent.liteav.k.a
    public void a(com.tencent.liteav.basic.g.a aVar) {
        TXCLog.d("TXCLivePlayer", "onPlayAudioInfoChanged, samplerate=" + aVar.sampleRate + ", channels=" + aVar.channelsPerSample + ", bits=" + aVar.bitsPerChannel);
        this.l = aVar.channelsPerSample;
        this.m = aVar.sampleRate;
        int i = aVar.bitsPerChannel;
        if (i > 1) {
            this.n = i;
        }
        TXLivePlayer.ITXAudioRawDataListener iTXAudioRawDataListener = this.A;
        if (iTXAudioRawDataListener != null) {
            iTXAudioRawDataListener.onAudioInfoChanged(aVar.sampleRate, aVar.channelsPerSample, aVar.bitsPerChannel);
        }
    }
}

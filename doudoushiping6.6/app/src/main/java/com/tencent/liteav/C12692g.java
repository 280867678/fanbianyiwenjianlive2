package com.tencent.liteav;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.Matrix;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import android.view.TextureView;
import com.google.android.exoplayer2.trackselection.C6676a;
import com.one.cucumber.utils.C10723w;
import com.tencent.liteav.C12785k;
import com.tencent.liteav.basic.datareport.C12415a;
import com.tencent.liteav.basic.datareport.TXCDRApi;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.module.TXCStatus;
import com.tencent.liteav.basic.p362d.AbstractC12414a;
import com.tencent.liteav.basic.p364f.C12451b;
import com.tencent.liteav.basic.p365g.C12454a;
import com.tencent.liteav.basic.p365g.C12455b;
import com.tencent.liteav.basic.util.C12462b;
import com.tencent.liteav.basic.util.TXCTimeUtil;
import com.tencent.liteav.network.AbstractC12874h;
import com.tencent.liteav.network.TXCStreamDownloader;
import com.tencent.liteav.p377h.C12752a;
import com.tencent.liteav.renderer.AbstractC12931h;
import com.tencent.liteav.renderer.C12918a;
import com.tencent.liteav.renderer.C12932i;
import com.tencent.liteav.renderer.TextureView$SurfaceTextureListenerC12927f;
import com.tencent.rtmp.TXLiveConstants;
import com.tencent.rtmp.TXLivePlayer;
import com.tencent.rtmp.p392ui.TXCloudVideoView;
import com.tencent.ugc.TXRecordCommon;

/* renamed from: com.tencent.liteav.g */
/* loaded from: classes5.dex */
public class C12692g extends AbstractC12933s implements AbstractC12414a, C12785k.AbstractC12786a, AbstractC12874h, C12918a.AbstractC12919a, AbstractC12931h {

    /* renamed from: A */
    private TXLivePlayer.ITXAudioRawDataListener f44012A;

    /* renamed from: f */
    private C12918a f44019f;

    /* renamed from: i */
    private TextureView f44022i;

    /* renamed from: p */
    private C12752a f44029p;

    /* renamed from: q */
    private TXRecordCommon.ITXVideoRecordListener f44030q;

    /* renamed from: r */
    private C12579d f44031r;

    /* renamed from: z */
    private int f44039z;

    /* renamed from: a */
    private C12785k f44018a = null;

    /* renamed from: g */
    private TXCStreamDownloader f44020g = null;

    /* renamed from: j */
    private boolean f44023j = false;

    /* renamed from: k */
    private boolean f44024k = false;

    /* renamed from: l */
    private int f44025l = 0;

    /* renamed from: m */
    private int f44026m = 0;

    /* renamed from: n */
    private int f44027n = 16;

    /* renamed from: o */
    private boolean f44028o = false;

    /* renamed from: s */
    private int f44032s = 0;

    /* renamed from: t */
    private int f44033t = 0;

    /* renamed from: u */
    private C12932i f44034u = null;

    /* renamed from: v */
    private C12932i f44035v = null;

    /* renamed from: w */
    private float[] f44036w = {1.0f, 0.0f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f, 1.0f};

    /* renamed from: x */
    private float[] f44037x = new float[16];

    /* renamed from: y */
    private String f44038y = "";

    /* renamed from: B */
    private String f44013B = "";

    /* renamed from: C */
    private boolean f44014C = false;

    /* renamed from: D */
    private long f44015D = 0;

    /* renamed from: E */
    private long f44016E = 0;

    /* renamed from: F */
    private boolean f44017F = false;

    /* renamed from: h */
    private Handler f44021h = new Handler(Looper.getMainLooper());

    @Override // com.tencent.liteav.C12785k.AbstractC12786a
    /* renamed from: a */
    public void mo28377a(long j) {
    }

    @Override // com.tencent.liteav.AbstractC12933s
    /* renamed from: f */
    public boolean mo27819f() {
        return true;
    }

    public C12692g(Context context) {
        super(context);
        this.f44019f = null;
        this.f44019f = new C12918a();
        this.f44019f.m27889a((AbstractC12414a) this);
    }

    @Override // com.tencent.liteav.AbstractC12933s
    /* renamed from: a */
    public void mo27835a(TXCloudVideoView tXCloudVideoView) {
        TextureView videoView;
        if (!(this.f45192d == null || this.f45192d == tXCloudVideoView || (videoView = this.f45192d.getVideoView()) == null)) {
            this.f45192d.removeView(videoView);
        }
        super.mo27835a(tXCloudVideoView);
        if (this.f45192d != null) {
            this.f44022i = this.f45192d.getVideoView();
            if (this.f44022i == null) {
                this.f44022i = new TextureView(this.f45192d.getContext());
            }
            this.f45192d.addVideoView(this.f44022i);
        }
        C12918a aVar = this.f44019f;
        if (aVar != null) {
            aVar.m27890a(this.f44022i);
        }
    }

    @Override // com.tencent.liteav.AbstractC12933s
    /* renamed from: a */
    public void mo27840a(Surface surface) {
        C12918a aVar = this.f44019f;
        if (aVar != null) {
            aVar.m27891a(surface);
        }
    }

    @Override // com.tencent.liteav.AbstractC12933s
    /* renamed from: a */
    public void mo27842a(int i, int i2) {
        C12918a aVar = this.f44019f;
        if (aVar != null) {
            aVar.m27876c(i, i2);
        }
    }

    @Override // com.tencent.liteav.AbstractC12933s
    /* renamed from: a */
    public void mo27838a(C12756i iVar) {
        super.mo27838a(iVar);
        C12785k kVar = this.f44018a;
        if (kVar != null) {
            kVar.m28413a(iVar);
        }
    }

    @Override // com.tencent.liteav.AbstractC12933s
    /* renamed from: a */
    public int mo27832a(String str, int i) {
        if (mo27824c()) {
            TXCLog.m29913w("TXCLivePlayer", "play: ignore start play when is playing");
            return -2;
        }
        this.f44038y = str;
        this.f44039z = i;
        m28769b(str);
        this.f44024k = true;
        m28765e(i);
        int b = m28768b(str, i);
        if (b != 0) {
            this.f44024k = false;
            m28757l();
            m28758k();
            TextureView textureView = this.f44022i;
            if (textureView != null) {
                textureView.setVisibility(8);
            }
        } else {
            m28756m();
            m28752r();
            TXCDRApi.txReportDAU(this.f45191c, C12415a.f42487bq);
            try {
                if (Class.forName("com.tencent.liteav.demo.play.SuperPlayerView") != null) {
                    TXCDRApi.txReportDAU(this.f45191c, C12415a.f42466bB);
                }
            } catch (Exception unused) {
            }
        }
        return b;
    }

    @Override // com.tencent.liteav.AbstractC12933s
    /* renamed from: a */
    public int mo27831a(boolean z) {
        if (!mo27824c()) {
            TXCLog.m29913w("TXCLivePlayer", "play: ignore stop play when not started");
            return -2;
        }
        TXCLog.m29914v("TXCLivePlayer", "play: stop");
        this.f44024k = false;
        m28757l();
        m28758k();
        TextureView textureView = this.f44022i;
        if (textureView != null && z) {
            textureView.setVisibility(8);
        }
        m28755n();
        m28751s();
        m28754o();
        return 0;
    }

    @Override // com.tencent.liteav.AbstractC12933s
    /* renamed from: a */
    public int mo27833a(String str) {
        TXCStreamDownloader tXCStreamDownloader;
        if (!mo27824c() || (tXCStreamDownloader = this.f44020g) == null) {
            return -1;
        }
        boolean switchStream = tXCStreamDownloader.switchStream(str);
        if (this.f44018a != null) {
            TXCLog.m29913w("TXCLivePlayer", " stream_switch video cache " + this.f44018a.m28396e() + " audio cache " + this.f44018a.m28398d());
        }
        if (!switchStream) {
            return -2;
        }
        this.f44038y = str;
        return 0;
    }

    @Override // com.tencent.liteav.AbstractC12933s
    /* renamed from: a */
    public void mo27844a() {
        mo27831a(false);
    }

    @Override // com.tencent.liteav.AbstractC12933s
    /* renamed from: b */
    public void mo27828b() {
        mo27832a(this.f44038y, this.f44039z);
    }

    @Override // com.tencent.liteav.AbstractC12933s
    /* renamed from: c */
    public boolean mo27824c() {
        return this.f44024k;
    }

    @Override // com.tencent.liteav.AbstractC12933s
    /* renamed from: a */
    public void mo27843a(int i) {
        C12785k kVar = this.f44018a;
        if (kVar != null) {
            kVar.m28420a(i);
        }
    }

    @Override // com.tencent.liteav.AbstractC12933s
    /* renamed from: b */
    public void mo27826b(int i) {
        C12785k kVar = this.f44018a;
        if (kVar != null) {
            kVar.m28406b(i);
        }
    }

    @Override // com.tencent.liteav.AbstractC12933s
    /* renamed from: b */
    public void mo27825b(boolean z) {
        this.f44023j = z;
        C12785k kVar = this.f44018a;
        if (kVar != null) {
            kVar.m28399c(this.f44023j);
        }
    }

    @Override // com.tencent.liteav.AbstractC12933s
    /* renamed from: a */
    public void mo27841a(Context context, int i) {
        C12785k.m28417a(context, i);
    }

    @Override // com.tencent.liteav.AbstractC12933s
    /* renamed from: a */
    public void mo27834a(TXRecordCommon.ITXVideoRecordListener iTXVideoRecordListener) {
        this.f44030q = iTXVideoRecordListener;
    }

    @Override // com.tencent.liteav.AbstractC12933s
    /* renamed from: c */
    public int mo27823c(int i) {
        if (this.f44028o) {
            TXCLog.m29916e("TXCLivePlayer", "startRecord: there is existing uncompleted record task");
            return -1;
        }
        this.f44028o = true;
        this.f44019f.m27946a((AbstractC12931h) this);
        this.f44019f.m27947a((C12918a.AbstractC12919a) this);
        TXCDRApi.txReportDAU(this.f45191c, C12415a.f42459av);
        return 0;
    }

    @Override // com.tencent.liteav.AbstractC12933s
    /* renamed from: d */
    public TextureView mo27821d() {
        return this.f44022i;
    }

    @Override // com.tencent.liteav.AbstractC12933s
    /* renamed from: a */
    public void mo27836a(TXLivePlayer.ITXAudioRawDataListener iTXAudioRawDataListener) {
        this.f44012A = iTXAudioRawDataListener;
    }

    @Override // com.tencent.liteav.AbstractC12933s
    /* renamed from: e */
    public int mo27820e() {
        if (!this.f44028o) {
            TXCLog.m29913w("TXCLivePlayer", "stopRecord: no recording task exist");
            return -1;
        }
        this.f44028o = false;
        C12752a aVar = this.f44029p;
        if (aVar != null) {
            aVar.m28466a();
            this.f44029p = null;
        }
        return 0;
    }

    @Override // com.tencent.liteav.AbstractC12933s
    /* renamed from: a */
    public boolean mo27830a(byte[] bArr) {
        C12785k kVar = this.f44018a;
        if (kVar != null) {
            return kVar.m28408a(bArr);
        }
        return false;
    }

    @Override // com.tencent.liteav.AbstractC12933s
    /* renamed from: a */
    public void mo27837a(AbstractC12953t tVar) {
        C12785k kVar = this.f44018a;
        if (kVar != null) {
            kVar.m28410a(tVar);
        }
    }

    /* renamed from: h */
    private void m28761h() {
        if (this.f44029p == null) {
            this.f44032s = this.f44019f.m27869m();
            this.f44033t = this.f44019f.m27868n();
            C12752a.C12754a j = m28759j();
            this.f44029p = new C12752a(this.f45191c);
            this.f44029p.m28461a(j);
            this.f44029p.m28460a(new C12752a.AbstractC12755b() { // from class: com.tencent.liteav.g.1
                @Override // com.tencent.liteav.p377h.C12752a.AbstractC12755b
                /* renamed from: a */
                public void mo28456a(int i, String str, String str2, String str3) {
                    if (C12692g.this.f44030q != null) {
                        TXRecordCommon.TXRecordResult tXRecordResult = new TXRecordCommon.TXRecordResult();
                        if (i == 0) {
                            tXRecordResult.retCode = 0;
                        } else {
                            tXRecordResult.retCode = -1;
                        }
                        tXRecordResult.descMsg = str;
                        tXRecordResult.videoPath = str2;
                        tXRecordResult.coverPath = str3;
                        C12692g.this.f44030q.onRecordComplete(tXRecordResult);
                    }
                    C12692g.this.f44019f.m27946a((AbstractC12931h) null);
                    C12692g.this.f44019f.m27947a((C12918a.AbstractC12919a) null);
                }

                @Override // com.tencent.liteav.p377h.C12752a.AbstractC12755b
                /* renamed from: a */
                public void mo28455a(long j2) {
                    if (C12692g.this.f44030q != null) {
                        C12692g.this.f44030q.onRecordProgress(j2);
                    }
                }
            });
        }
        if (this.f44034u == null) {
            this.f44034u = new C12932i(true);
            this.f44034u.m27853b();
            this.f44034u.m27851b(this.f44032s, this.f44033t);
            this.f44034u.m27858a(this.f44032s, this.f44033t);
        }
        if (this.f44035v == null) {
            this.f44035v = new C12932i(false);
            this.f44035v.m27853b();
            this.f44035v.m27851b(this.f44019f.m27871k(), this.f44019f.m27870l());
            this.f44035v.m27858a(this.f44019f.m27871k(), this.f44019f.m27870l());
            Matrix.setIdentityM(this.f44037x, 0);
        }
    }

    /* renamed from: i */
    private void m28760i() {
        C12932i iVar = this.f44034u;
        if (iVar != null) {
            iVar.m27849c();
            this.f44034u = null;
        }
        C12932i iVar2 = this.f44035v;
        if (iVar2 != null) {
            iVar2.m27849c();
            this.f44035v = null;
        }
    }

    /* renamed from: j */
    private C12752a.C12754a m28759j() {
        int i;
        int i2 = this.f44032s;
        if (i2 <= 0 || (i = this.f44033t) <= 0) {
            i2 = 480;
            i = 640;
        }
        C12752a.C12754a aVar = new C12752a.C12754a();
        aVar.f44317a = i2;
        aVar.f44318b = i;
        aVar.f44319c = 20;
        double d = i2 * i2;
        Double.isNaN(d);
        double d2 = i * i;
        Double.isNaN(d2);
        aVar.f44320d = (int) (Math.sqrt((d * 1.0d) + d2) * 1.2d);
        aVar.f44324h = this.f44025l;
        aVar.f44325i = this.f44026m;
        aVar.f44326j = this.f44027n;
        aVar.f44322f = C12752a.m28462a(this.f45191c, ".mp4");
        aVar.f44323g = C12752a.m28462a(this.f45191c, C10723w.f36402a);
        aVar.f44321e = this.f44019f.m27944b();
        TXCLog.m29917d("TXCLivePlayer", "record config: " + aVar);
        return aVar;
    }

    /* renamed from: e */
    private void m28765e(int i) {
        TextureView textureView = this.f44022i;
        boolean z = false;
        if (textureView != null) {
            textureView.setVisibility(0);
        }
        this.f44018a = new C12785k(this.f45191c, 1);
        this.f44018a.m28416a((AbstractC12414a) this);
        this.f44018a.m28411a(this.f44019f);
        this.f44018a.m28412a((C12785k.AbstractC12786a) this);
        this.f44018a.m28413a(this.f45190b);
        this.f44018a.setID(this.f44013B);
        C12785k kVar = this.f44018a;
        if (i == 5) {
            z = true;
        }
        kVar.m28404b(z);
        this.f44018a.m28399c(this.f44023j);
    }

    /* renamed from: k */
    private void m28758k() {
        C12785k kVar = this.f44018a;
        if (kVar != null) {
            kVar.m28403c();
            this.f44018a.m28411a((TextureView$SurfaceTextureListenerC12927f) null);
            this.f44018a.m28412a((C12785k.AbstractC12786a) null);
            this.f44018a.m28416a((AbstractC12414a) null);
            this.f44018a = null;
        }
    }

    /* renamed from: b */
    private int m28768b(String str, int i) {
        boolean z = false;
        if (i == 0) {
            this.f44020g = new TXCStreamDownloader(this.f45191c, 1);
        } else if (i == 5) {
            this.f44020g = new TXCStreamDownloader(this.f45191c, 4);
        } else {
            this.f44020g = new TXCStreamDownloader(this.f45191c, 0);
        }
        this.f44020g.setID(this.f44013B);
        this.f44020g.setListener(this);
        this.f44020g.setNotifyListener(this);
        this.f44020g.setHeaders(this.f45190b.f44342p);
        if (i == 5) {
            z = true;
        }
        if (z) {
            this.f44020g.setRetryTimes(5);
            this.f44020g.setRetryInterval(1);
        } else {
            this.f44020g.setRetryTimes(this.f45190b.f44331e);
            this.f44020g.setRetryInterval(this.f45190b.f44332f);
        }
        return this.f44020g.start(str, this.f45190b.f44336j, this.f45190b.f44338l, this.f45190b.f44337k);
    }

    /* renamed from: l */
    private void m28757l() {
        TXCStreamDownloader tXCStreamDownloader = this.f44020g;
        if (tXCStreamDownloader != null) {
            tXCStreamDownloader.setListener(null);
            this.f44020g.setNotifyListener(null);
            this.f44020g.stop();
            this.f44020g = null;
        }
    }

    /* renamed from: m */
    private void m28756m() {
        this.f44031r = new C12579d(this.f45191c);
        this.f44031r.m29384a(this.f44038y);
        this.f44031r.m29383a(this.f44039z == 5);
        this.f44031r.m29375d(this.f44013B);
        this.f44031r.m29387a();
    }

    /* renamed from: n */
    private void m28755n() {
        C12579d dVar = this.f44031r;
        if (dVar != null) {
            dVar.m29378c();
            this.f44031r = null;
        }
    }

    /* renamed from: b */
    private void m28769b(String str) {
        this.f44013B = String.format("%s-%d", str, Long.valueOf(TXCTimeUtil.getTimeTick() % 10000));
        C12785k kVar = this.f44018a;
        if (kVar != null) {
            kVar.setID(this.f44013B);
        }
        C12918a aVar = this.f44019f;
        if (aVar != null) {
            aVar.setID(this.f44013B);
        }
        TXCStreamDownloader tXCStreamDownloader = this.f44020g;
        if (tXCStreamDownloader != null) {
            tXCStreamDownloader.setID(this.f44013B);
        }
        C12579d dVar = this.f44031r;
        if (dVar != null) {
            dVar.m29375d(this.f44013B);
        }
    }

    @Override // com.tencent.liteav.AbstractC12933s
    /* renamed from: g */
    public void mo27818g() {
        this.f44016E = 0L;
        if (!this.f44014C) {
            this.f44014C = true;
            Handler handler = this.f44021h;
            if (handler != null) {
                handler.postDelayed(new Runnable() { // from class: com.tencent.liteav.g.2
                    @Override // java.lang.Runnable
                    public void run() {
                        if (C12692g.this.f44014C) {
                            C12692g.this.m28753q();
                        }
                    }
                }, 1000L);
            }
        }
    }

    /* renamed from: o */
    private void m28754o() {
        this.f44014C = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public void m28753q() {
        if (this.f44015D > 0) {
            Bundle bundle = new Bundle();
            bundle.putInt(TXLiveConstants.EVT_PLAY_PROGRESS, (int) (this.f44015D / 1000));
            bundle.putInt(TXLiveConstants.EVT_PLAY_PROGRESS_MS, (int) this.f44015D);
            onNotifyEvent(TXLiveConstants.PLAY_EVT_PLAY_PROGRESS, bundle);
        }
        Handler handler = this.f44021h;
        if (handler != null && this.f44014C) {
            handler.postDelayed(new Runnable() { // from class: com.tencent.liteav.g.3
                @Override // java.lang.Runnable
                public void run() {
                    if (C12692g.this.f44014C) {
                        C12692g.this.m28753q();
                    }
                }
            }, 1000L);
        }
    }

    /* renamed from: r */
    private void m28752r() {
        this.f44017F = true;
        Handler handler = this.f44021h;
        if (handler != null) {
            handler.postDelayed(new Runnable() { // from class: com.tencent.liteav.g.4
                @Override // java.lang.Runnable
                public void run() {
                    if (C12692g.this.f44017F) {
                        C12692g.this.m28750t();
                    }
                }
            }, C6676a.f21793f);
        }
    }

    /* renamed from: s */
    private void m28751s() {
        this.f44017F = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t */
    public void m28750t() {
        int[] a = C12462b.m29896a();
        String str = (a[0] / 10) + "/" + (a[1] / 10) + "%";
        int d = TXCStatus.m29906d(this.f44013B, 7102);
        int d2 = TXCStatus.m29906d(this.f44013B, 7101);
        String c = TXCStatus.m29907c(this.f44013B, 7110);
        int e = (int) TXCStatus.m29905e(this.f44013B, 6002);
        Bundle bundle = new Bundle();
        C12918a aVar = this.f44019f;
        if (aVar != null) {
            bundle.putInt("VIDEO_WIDTH", aVar.m27869m());
            bundle.putInt("VIDEO_HEIGHT", this.f44019f.m27868n());
        }
        C12785k kVar = this.f44018a;
        if (kVar != null) {
            bundle.putInt("CACHE_SIZE", (int) kVar.m28396e());
            bundle.putInt("CODEC_CACHE", (int) this.f44018a.m28398d());
            bundle.putInt(TXLiveConstants.NET_STATUS_VIDEO_CACHE_SIZE, (int) this.f44018a.m28395f());
            bundle.putInt(TXLiveConstants.NET_STATUS_V_DEC_CACHE_SIZE, this.f44018a.m28394g());
            bundle.putInt(TXLiveConstants.NET_STATUS_AV_PLAY_INTERVAL, (int) this.f44018a.m28393h());
            bundle.putString(TXLiveConstants.NET_STATUS_AUDIO_INFO, this.f44018a.m28388m());
            bundle.putInt("NET_JITTER", this.f44018a.m28392i());
            bundle.putInt(TXLiveConstants.NET_STATUS_AV_RECV_INTERVAL, (int) this.f44018a.m28391j());
            bundle.putFloat(TXLiveConstants.NET_STATUS_AUDIO_PLAY_SPEED, this.f44018a.m28390k());
            double l = ((this.f44018a.m28389l() * 10) / (e == 0 ? 15 : e)) / 10.0f;
            Double.isNaN(l);
            bundle.putInt(TXLiveConstants.NET_STATUS_VIDEO_GOP, (int) (l + 0.5d));
        }
        bundle.putInt("NET_SPEED", d2 + d);
        bundle.putInt("VIDEO_FPS", e);
        bundle.putInt("VIDEO_BITRATE", d2);
        bundle.putInt("AUDIO_BITRATE", d);
        bundle.putCharSequence("SERVER_IP", c);
        bundle.putCharSequence("CPU_USAGE", str);
        C12462b.m29888a(this.f45193e, 15001, bundle);
        C12785k kVar2 = this.f44018a;
        if (kVar2 != null) {
            kVar2.m28387n();
        }
        C12579d dVar = this.f44031r;
        if (dVar != null) {
            dVar.m29372f();
        }
        Handler handler = this.f44021h;
        if (handler != null && this.f44017F) {
            handler.postDelayed(new Runnable() { // from class: com.tencent.liteav.g.5
                @Override // java.lang.Runnable
                public void run() {
                    if (C12692g.this.f44017F) {
                        C12692g.this.m28750t();
                    }
                }
            }, C6676a.f21793f);
        }
    }

    @Override // com.tencent.liteav.network.AbstractC12874h
    public void onPullAudio(C12454a aVar) {
        C12785k kVar;
        if (this.f44024k && (kVar = this.f44018a) != null) {
            kVar.m28415a(aVar);
        }
    }

    @Override // com.tencent.liteav.network.AbstractC12874h
    public void onPullNAL(C12455b bVar) {
        if (this.f44024k) {
            try {
                if (this.f44018a != null) {
                    this.f44018a.m28414a(bVar);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.tencent.liteav.basic.p362d.AbstractC12414a
    public void onNotifyEvent(final int i, final Bundle bundle) {
        C12785k kVar;
        if (-2302 == i && (kVar = this.f44018a) != null) {
            kVar.m28402c((int) C12451b.m29990a().m29981a("Audio", "SmoothModeAdjust"));
        }
        Handler handler = this.f44021h;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.tencent.liteav.g.6
                @Override // java.lang.Runnable
                public void run() {
                    C12462b.m29888a(C12692g.this.f45193e, i, bundle);
                    if (i == 2103 && C12692g.this.f44018a != null) {
                        C12692g.this.f44018a.m28383r();
                    }
                }
            });
        }
    }

    @Override // com.tencent.liteav.renderer.AbstractC12931h
    /* renamed from: a */
    public int mo27861a(int i, float[] fArr) {
        C12932i iVar;
        C12752a aVar = this.f44029p;
        if (!(!this.f44028o || aVar == null || (iVar = this.f44034u) == null)) {
            int d = iVar.m27846d(i);
            aVar.m28464a(d, TXCTimeUtil.getTimeTick());
            this.f44019f.mo27896a(d, this.f44032s, this.f44033t, false, 0);
        }
        if (this.f44028o) {
            m28761h();
        } else {
            m28760i();
        }
        return i;
    }

    @Override // com.tencent.liteav.renderer.C12918a.AbstractC12919a
    /* renamed from: d */
    public void mo27937d(int i) {
        C12932i iVar;
        C12752a aVar = this.f44029p;
        if (!(!this.f44028o || aVar == null || (iVar = this.f44035v) == null)) {
            iVar.m27854a(this.f44036w);
            aVar.m28464a(this.f44035v.m27846d(i), TXCTimeUtil.getTimeTick());
            this.f44035v.m27854a(this.f44037x);
            this.f44035v.m27848c(i);
        }
        if (this.f44028o) {
            m28761h();
        } else {
            m28760i();
        }
    }

    @Override // com.tencent.liteav.C12785k.AbstractC12786a
    /* renamed from: a */
    public void mo28376a(SurfaceTexture surfaceTexture) {
        m28760i();
        mo27820e();
    }

    @Override // com.tencent.liteav.C12785k.AbstractC12786a
    /* renamed from: a */
    public void mo28373a(byte[] bArr, long j) {
        if (this.f44029p != null) {
            if (j <= 0) {
                j = TXCTimeUtil.getTimeTick();
            }
            this.f44029p.m28458a(bArr, j);
        }
        TXLivePlayer.ITXAudioRawDataListener iTXAudioRawDataListener = this.f44012A;
        if (iTXAudioRawDataListener != null) {
            iTXAudioRawDataListener.onPcmDataAvailable(bArr, j);
        }
        long j2 = this.f44016E;
        if (j2 <= 0) {
            this.f44016E = j;
        } else {
            this.f44015D = j - j2;
        }
    }

    @Override // com.tencent.liteav.C12785k.AbstractC12786a
    /* renamed from: a */
    public void mo28375a(C12454a aVar) {
        TXCLog.m29917d("TXCLivePlayer", "onPlayAudioInfoChanged, samplerate=" + aVar.sampleRate + ", channels=" + aVar.channelsPerSample + ", bits=" + aVar.bitsPerChannel);
        this.f44025l = aVar.channelsPerSample;
        this.f44026m = aVar.sampleRate;
        if (aVar.bitsPerChannel > 1) {
            this.f44027n = aVar.bitsPerChannel;
        }
        TXLivePlayer.ITXAudioRawDataListener iTXAudioRawDataListener = this.f44012A;
        if (iTXAudioRawDataListener != null) {
            iTXAudioRawDataListener.onAudioInfoChanged(aVar.sampleRate, aVar.channelsPerSample, aVar.bitsPerChannel);
        }
    }
}

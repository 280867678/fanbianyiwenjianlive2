package com.tencent.liteav;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.view.Surface;
import com.one.cucumber.utils.C10678bc;
import com.tencent.avroom.TXCAVRoomConstants;
import com.tencent.liteav.C12326a;
import com.tencent.liteav.audio.AbstractC12335d;
import com.tencent.liteav.audio.AbstractC12336e;
import com.tencent.liteav.audio.C12333b;
import com.tencent.liteav.audio.TXCLiveBGMPlayer;
import com.tencent.liteav.audio.TXEAudioDef;
import com.tencent.liteav.basic.datareport.C12415a;
import com.tencent.liteav.basic.datareport.TXCDRApi;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.module.C12460a;
import com.tencent.liteav.basic.p362d.AbstractC12414a;
import com.tencent.liteav.basic.p363e.AbstractC12447l;
import com.tencent.liteav.basic.p363e.AbstractC12449n;
import com.tencent.liteav.basic.p363e.C12419d;
import com.tencent.liteav.basic.p363e.C12422e;
import com.tencent.liteav.basic.p364f.C12451b;
import com.tencent.liteav.basic.p365g.C12455b;
import com.tencent.liteav.basic.p365g.C12456c;
import com.tencent.liteav.basic.util.C12462b;
import com.tencent.liteav.basic.util.TXCTimeUtil;
import com.tencent.liteav.beauty.AbstractC12549f;
import com.tencent.liteav.beauty.C12542d;
import com.tencent.liteav.renderer.TXCGLSurfaceView;
import com.tencent.liteav.videoencoder.AbstractC13034d;
import com.tencent.liteav.videoencoder.C13025b;
import com.tencent.liteav.videoencoder.TXSVideoEncoderParam;
import com.tencent.rtmp.TXLiveConstants;
import com.tencent.rtmp.TXLivePusher;
import com.tencent.rtmp.TXLog;
import com.tencent.rtmp.p392ui.TXCloudVideoView;
import com.xiaomi.mipush.sdk.C16737c;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLContext;

/* renamed from: com.tencent.liteav.c */
/* loaded from: classes5.dex */
public class C12550c extends C12460a implements C12326a.AbstractC12328b, AbstractC12335d, AbstractC12414a, AbstractC12549f, AbstractC12893q, AbstractC13034d {

    /* renamed from: d */
    private static final String f43251d = "c";

    /* renamed from: A */
    private WeakReference<AbstractC12414a> f43252A;

    /* renamed from: B */
    private WeakReference<AbstractC12896r> f43253B;

    /* renamed from: f */
    private C12542d f43261f;

    /* renamed from: h */
    private TXSVideoEncoderParam f43263h;

    /* renamed from: i */
    private C13025b f43264i;

    /* renamed from: j */
    private Context f43265j;

    /* renamed from: k */
    private C12751h f43266k;

    /* renamed from: x */
    private C12456c f43279x;

    /* renamed from: e */
    private AbstractC12892p f43260e = null;

    /* renamed from: g */
    private int f43262g = -1;

    /* renamed from: l */
    private int f43267l = 0;

    /* renamed from: m */
    private int f43268m = 0;

    /* renamed from: n */
    private int f43269n = 0;

    /* renamed from: b */
    AbstractC12336e f43258b = null;

    /* renamed from: c */
    TXLivePusher.OnBGMNotify f43259c = null;

    /* renamed from: o */
    private float f43270o = 1.0f;

    /* renamed from: p */
    private int f43271p = 0;

    /* renamed from: q */
    private float f43272q = 0.0f;

    /* renamed from: r */
    private TXCloudVideoView f43273r = null;

    /* renamed from: s */
    private Surface f43274s = null;

    /* renamed from: t */
    private int f43275t = 0;

    /* renamed from: u */
    private int f43276u = 0;

    /* renamed from: v */
    private C12419d f43277v = null;

    /* renamed from: w */
    private int f43278w = 0;

    /* renamed from: y */
    private long f43280y = 0;

    /* renamed from: z */
    private AbstractC12563a f43281z = null;

    /* renamed from: C */
    private boolean f43254C = false;

    /* renamed from: D */
    private int f43255D = -1;

    /* renamed from: E */
    private int f43256E = -1;

    /* renamed from: a */
    C12326a f43257a = new C12326a(this);

    /* renamed from: com.tencent.liteav.c$a */
    /* loaded from: classes5.dex */
    public interface AbstractC12563a {
        void onEncAudio(byte[] bArr, long j, int i, int i2);

        void onEncVideo(C12455b bVar);

        void onEncVideoFormat(MediaFormat mediaFormat);

        void onRecordPcm(byte[] bArr, long j, int i, int i2, int i3);

        void onRecordRawPcm(byte[] bArr, long j, int i, int i2, int i3, boolean z);
    }

    @Override // com.tencent.liteav.beauty.AbstractC12549f
    /* renamed from: a */
    public void mo29565a(byte[] bArr, int i, int i2, int i3, long j) {
    }

    public C12550c(Context context) {
        this.f43261f = null;
        this.f43263h = null;
        this.f43264i = null;
        this.f43265j = null;
        this.f43266k = null;
        this.f43265j = context.getApplicationContext();
        this.f43266k = new C12751h();
        this.f43261f = new C12542d(this.f43265j, true);
        this.f43261f.m29621a((AbstractC12549f) this);
        this.f43261f.m29626a((AbstractC12414a) this);
        this.f43263h = new TXSVideoEncoderParam();
        this.f43264i = null;
        C12451b.m29990a().m29987a(this.f43265j);
    }

    /* renamed from: a */
    public void m29588a(long j) {
        this.f43280y = j;
        setID("" + this.f43280y);
    }

    /* renamed from: a */
    public void m29579a(AbstractC12563a aVar) {
        this.f43281z = aVar;
    }

    /* renamed from: a */
    public void m29574a(C12751h hVar) {
        int i = this.f43266k.f44291k;
        boolean z = (hVar == null || (this.f43266k.f44304x == hVar.f44304x && this.f43266k.f44305y == hVar.f44305y && this.f43266k.f44306z == hVar.f44306z && this.f43266k.f44269C == hVar.f44269C && this.f43266k.f44267A == hVar.f44267A && this.f43266k.f44268B == hVar.f44268B)) ? false : true;
        if (hVar != null) {
            try {
                this.f43266k = (C12751h) hVar.clone();
            } catch (CloneNotSupportedException e) {
                this.f43266k = new C12751h();
                e.printStackTrace();
            }
        } else {
            this.f43266k = new C12751h();
        }
        m29519k(i);
        if (m29524i()) {
            m29510u();
            m29508w();
            AbstractC12892p pVar = this.f43260e;
            if (pVar != null) {
                pVar.mo28039c(this.f43266k.f44292l);
            }
            if (z) {
                m29509v();
            }
        }
    }

    /* renamed from: a */
    public void m29584a(AbstractC12414a aVar) {
        this.f43252A = new WeakReference<>(aVar);
    }

    /* renamed from: a */
    public void m29567a(byte[] bArr) {
        C12333b.m30458a().m30449a(bArr);
    }

    /* renamed from: a */
    public void m29573a(AbstractC12896r rVar) {
        this.f43253B = new WeakReference<>(rVar);
    }

    /* renamed from: b */
    public int m29564b() {
        return this.f43263h.width;
    }

    /* renamed from: c */
    public int m29554c() {
        return this.f43263h.height;
    }

    @Override // com.tencent.liteav.basic.module.C12460a
    public void setID(String str) {
        super.setID(str);
        C13025b bVar = this.f43264i;
        if (bVar != null) {
            bVar.setID(str);
        }
        C12542d dVar = this.f43261f;
        if (dVar != null) {
            dVar.setID(str);
        }
    }

    /* renamed from: d */
    public String m29546d() {
        return C12333b.m30458a().m30440f() + " | " + C12333b.m30458a().m30441e() + C16737c.f52602r + C12333b.m30458a().m30443d();
    }

    /* renamed from: e */
    public int m29538e() {
        AbstractC12892p pVar;
        if (m29524i()) {
            String str = f43251d;
            TXCLog.m29913w(str, "ignore startPush when pushing, status:" + this.f43268m);
            return -2;
        }
        TXCDRApi.initCrashReport(this.f43265j);
        this.f43268m = 1;
        TXCLog.m29917d(f43251d, "startPusher");
        m29510u();
        C12333b.m30458a().m30452a(this);
        C12751h hVar = this.f43266k;
        if ((hVar == null || !hVar.f44272F) && this.f43267l != 1 && (pVar = this.f43260e) != null && !pVar.mo28037d()) {
            AbstractC12892p pVar2 = this.f43260e;
            if (pVar2 != null) {
                pVar2.mo28033e(true);
            }
        } else {
            C12333b.m30458a().m30453a(this.f43265j);
        }
        m29508w();
        TXCDRApi.txReportDAU(this.f43265j, C12415a.f42488br);
        return 0;
    }

    /* renamed from: f */
    public void m29533f() {
        if (!m29524i()) {
            String str = f43251d;
            TXCLog.m29913w(str, "ignore stopPush when not pushing, status:" + this.f43268m);
            return;
        }
        TXCLog.m29917d(f43251d, "stopPusher");
        this.f43268m = 0;
        C12333b.m30458a().m30448b();
        C12333b.m30458a().m30452a((AbstractC12335d) null);
        m29512s();
        this.f43272q = 0.0f;
        this.f43266k.f44275I = false;
        C12326a aVar = this.f43257a;
        if (aVar != null) {
            aVar.m30494a();
        }
        this.f43279x = null;
    }

    /* renamed from: g */
    public void m29530g() {
        if (this.f43268m != 1) {
            String str = f43251d;
            TXCLog.m29913w(str, "ignore pause push when is not pushing, status:" + this.f43268m);
            return;
        }
        this.f43268m = 2;
        TXCLog.m29917d(f43251d, "pausePusher");
        if ((this.f43266k.f44303w & 1) == 1) {
            if (!(this.f43257a == null || this.f43266k.f44272F || this.f43260e == null)) {
                this.f43257a.m30492a(this.f43266k.f44302v, this.f43266k.f44301u, this.f43266k.f44300t, this.f43263h.width, this.f43263h.height);
            }
            AbstractC12892p pVar = this.f43260e;
            if (pVar != null) {
                pVar.mo28040c();
            }
        }
        if ((this.f43266k.f44303w & 2) == 2) {
            C12333b.m30458a().m30444c(true);
        }
    }

    /* renamed from: h */
    public void m29527h() {
        if (this.f43268m != 2) {
            String str = f43251d;
            TXCLog.m29913w(str, "ignore resume push when is not pause, status:" + this.f43268m);
            return;
        }
        this.f43268m = 1;
        TXCLog.m29917d(f43251d, "resumePusher");
        if ((this.f43266k.f44303w & 1) == 1) {
            if (this.f43257a != null && !this.f43266k.f44272F) {
                this.f43257a.m30494a();
            }
            AbstractC12892p pVar = this.f43260e;
            if (pVar != null) {
                pVar.mo28043b();
            }
            m29509v();
        }
        if ((this.f43266k.f44303w & 2) == 2) {
            C12333b.m30458a().m30444c(this.f43254C);
            if ((1 & this.f43266k.f44277K) == 0) {
                C12333b.m30458a().m30448b();
                C12333b.m30458a().m30456a(this.f43266k.f44297q);
                C12333b.m30458a().m30450a(this.f43266k.f44299s, this.f43265j);
                C12333b.m30458a().m30442d(this.f43271p);
                C12333b.m30458a().m30455a(this.f43255D, this.f43256E);
                C12333b.m30458a().m30457a(this.f43270o);
                C12333b.m30458a().m30444c(this.f43254C);
                C12333b.m30458a().m30452a(this);
                C12333b.m30458a().m30453a(this.f43265j);
            }
        }
    }

    /* renamed from: a */
    public void m29592a(final int i, final int i2, final int i3) {
        AbstractC12892p pVar = this.f43260e;
        if (pVar != null) {
            pVar.mo28045a(new Runnable() { // from class: com.tencent.liteav.c.1
                @Override // java.lang.Runnable
                public void run() {
                    if (!(i2 == 0 || i3 == 0)) {
                        C12550c.this.f43266k.f44281a = i2;
                        C12550c.this.f43266k.f44282b = i3;
                        if (C12550c.this.f43260e != null) {
                            C12550c.this.f43260e.mo28049a(i2, i3);
                        }
                    }
                    if (i != 0 && C12550c.this.f43264i != null) {
                        C12550c.this.f43266k.f44283c = i;
                        C12550c.this.f43264i.m27435a(i);
                    }
                }
            });
        }
    }

    /* renamed from: i */
    public boolean m29524i() {
        return this.f43268m != 0;
    }

    /* renamed from: j */
    public void m29522j() {
        AbstractC12892p pVar = this.f43260e;
        if (pVar != null) {
            pVar.mo28045a(new Runnable() { // from class: com.tencent.liteav.c.5
                @Override // java.lang.Runnable
                public void run() {
                    if (C12550c.this.f43260e != null) {
                        C12550c.this.f43260e.mo28041b(true);
                    }
                    C12550c cVar = C12550c.this;
                    cVar.m29551c(cVar.f43263h.width, C12550c.this.f43263h.height);
                }
            });
        }
    }

    /* renamed from: a */
    public void m29570a(TXCloudVideoView tXCloudVideoView) {
        AbstractC12447l lVar;
        if (this.f43266k.f44272F) {
            TXCLog.m29916e(f43251d, "enable pure audio push , so can not start preview!");
            return;
        }
        if (tXCloudVideoView != null) {
            AbstractC12447l gLSurfaceView = tXCloudVideoView.getGLSurfaceView();
            lVar = gLSurfaceView;
            if (gLSurfaceView == null) {
                TXCGLSurfaceView tXCGLSurfaceView = new TXCGLSurfaceView(tXCloudVideoView.getContext());
                tXCloudVideoView.addVideoView(tXCGLSurfaceView);
                lVar = tXCGLSurfaceView;
            }
        } else {
            lVar = new C12422e();
        }
        this.f43267l = 0;
        this.f43260e = new C12365b(this.f43265j, this.f43266k, lVar);
        this.f43260e.mo28046a((AbstractC12893q) this);
        this.f43260e.mo28048a((AbstractC12414a) this);
        this.f43260e.mo28053a();
        this.f43260e.mo28042b(this.f43269n);
        this.f43273r = tXCloudVideoView;
        TXCloudVideoView tXCloudVideoView2 = this.f43273r;
        if (tXCloudVideoView2 != null) {
            tXCloudVideoView2.start(this.f43266k.f44270D, this.f43266k.f44271E, this.f43260e);
        }
    }

    /* renamed from: a */
    public void m29568a(boolean z) {
        AbstractC12892p pVar = this.f43260e;
        if (pVar != null) {
            pVar.mo28044a(z);
            this.f43260e = null;
            TXCloudVideoView tXCloudVideoView = this.f43273r;
            if (tXCloudVideoView != null) {
                tXCloudVideoView.stop(z);
                this.f43273r = null;
            }
            this.f43274s = null;
            C12419d dVar = this.f43277v;
            if (dVar != null) {
                dVar.m30073a();
                this.f43277v = null;
            }
        }
    }

    /* renamed from: a */
    public void m29585a(Surface surface) {
        if (this.f43273r != null) {
            TXCLog.m29913w(f43251d, "camera preview view is not null, can't set surface");
        } else {
            this.f43274s = surface;
        }
    }

    /* renamed from: a */
    public void m29593a(final int i, final int i2) {
        C12419d dVar = this.f43277v;
        if (dVar != null) {
            dVar.m30068a(new Runnable() { // from class: com.tencent.liteav.c.6
                @Override // java.lang.Runnable
                public void run() {
                    C12550c.this.f43275t = i;
                    C12550c.this.f43276u = i2;
                    if (C12550c.this.f43279x != null && C12550c.this.f43277v != null) {
                        C12550c cVar = C12550c.this;
                        cVar.m29580a(cVar.f43279x, true);
                    }
                }
            });
            return;
        }
        this.f43275t = i;
        this.f43276u = i2;
    }

    /* renamed from: a */
    public void m29583a(final AbstractC12449n nVar) {
        TXCloudVideoView tXCloudVideoView = this.f43273r;
        if (tXCloudVideoView != null) {
            TXCGLSurfaceView gLSurfaceView = tXCloudVideoView.getGLSurfaceView();
            if (gLSurfaceView != null) {
                gLSurfaceView.m28024a(new AbstractC12449n() { // from class: com.tencent.liteav.c.7
                    @Override // com.tencent.liteav.basic.p363e.AbstractC12449n
                    public void onTakePhotoComplete(Bitmap bitmap) {
                        AbstractC12449n nVar2 = nVar;
                        if (nVar2 != null) {
                            nVar2.onTakePhotoComplete(bitmap);
                        }
                    }
                });
                return;
            }
            return;
        }
        C12419d dVar = this.f43277v;
        if (dVar != null) {
            dVar.m30069a(new AbstractC12449n() { // from class: com.tencent.liteav.c.8
                @Override // com.tencent.liteav.basic.p363e.AbstractC12449n
                public void onTakePhotoComplete(Bitmap bitmap) {
                    AbstractC12449n nVar2 = nVar;
                    if (nVar2 != null) {
                        nVar2.onTakePhotoComplete(bitmap);
                    }
                }
            });
        }
    }

    /* renamed from: k */
    public void m29520k() {
        if (Build.VERSION.SDK_INT < 21) {
            Bundle bundle = new Bundle();
            bundle.putString("EVT_MSG", "录屏失败,不支持的Android系统版本,需要5.0以上的系统");
            onNotifyEvent(TXLiveConstants.PUSH_ERR_SCREEN_CAPTURE_UNSURPORT, bundle);
            String str = f43251d;
            TXLog.m27375e(str, "Screen capture need running on Android Lollipop or higher version, current:" + Build.VERSION.SDK_INT);
            return;
        }
        this.f43267l = 1;
        this.f43260e = new C12819l(this.f43265j, this.f43266k);
        this.f43260e.mo28048a((AbstractC12414a) this);
        this.f43260e.mo28046a((AbstractC12893q) this);
        this.f43260e.mo28053a();
        TXCDRApi.txReportDAU(this.f43265j, C12415a.f42418aG);
    }

    /* renamed from: l */
    public void m29518l() {
        if (this.f43260e != null) {
            m29512s();
            this.f43260e.mo28044a(false);
            this.f43260e = null;
        }
    }

    /* renamed from: a */
    public void m29594a(int i) {
        this.f43269n = i;
        AbstractC12892p pVar = this.f43260e;
        if (pVar != null) {
            pVar.mo28042b(i);
        }
    }

    /* renamed from: b */
    public boolean m29555b(boolean z) {
        AbstractC12892p pVar = this.f43260e;
        if (pVar == null) {
            return false;
        }
        return pVar.mo28035d(z);
    }

    /* renamed from: b */
    public boolean m29560b(int i, int i2, int i3) {
        C12542d dVar = this.f43261f;
        if (dVar == null) {
            return true;
        }
        dVar.m29610c(i);
        this.f43261f.m29609d(i2);
        this.f43261f.m29608e(i3);
        return true;
    }

    /* renamed from: b */
    public void m29562b(int i) {
        C12542d dVar = this.f43261f;
        if (dVar != null) {
            dVar.m29612b(i);
        }
    }

    /* renamed from: a */
    public void m29587a(Bitmap bitmap) {
        C12542d dVar = this.f43261f;
        if (dVar != null) {
            dVar.m29628a(bitmap);
        }
    }

    /* renamed from: a */
    public void m29569a(String str) {
        C12542d dVar = this.f43261f;
        if (dVar != null) {
            dVar.m29620a(str);
        }
    }

    /* renamed from: c */
    public void m29547c(boolean z) {
        C12542d dVar = this.f43261f;
        if (dVar != null) {
            dVar.m29611b(z);
        }
    }

    @TargetApi(18)
    /* renamed from: b */
    public boolean m29556b(String str) {
        C12542d dVar = this.f43261f;
        if (dVar != null) {
            return dVar.m29619a(str, true);
        }
        return false;
    }

    /* renamed from: c */
    public void m29552c(int i) {
        C12542d dVar = this.f43261f;
        if (dVar != null) {
            dVar.m29606g(i);
        }
    }

    /* renamed from: d */
    public void m29544d(int i) {
        C12542d dVar = this.f43261f;
        if (dVar != null) {
            dVar.m29605h(i);
        }
    }

    /* renamed from: a */
    public void m29596a(float f) {
        C12542d dVar = this.f43261f;
        if (dVar != null) {
            dVar.m29634a(f);
        }
    }

    /* renamed from: e */
    public void m29536e(int i) {
        C12542d dVar = this.f43261f;
        if (dVar != null) {
            dVar.m29604i(i);
        }
    }

    /* renamed from: f */
    public void m29532f(int i) {
        C12542d dVar = this.f43261f;
        if (dVar != null) {
            dVar.m29603j(i);
        }
    }

    /* renamed from: g */
    public void m29529g(int i) {
        C12542d dVar = this.f43261f;
        if (dVar != null) {
            dVar.m29602k(i);
        }
    }

    /* renamed from: h */
    public void m29526h(int i) {
        C12542d dVar = this.f43261f;
        if (dVar != null) {
            dVar.m29601l(i);
        }
    }

    /* renamed from: d */
    public void m29539d(boolean z) {
        this.f43254C = z;
        C12333b.m30458a().m30444c(z);
    }

    /* renamed from: m */
    public boolean m29517m() {
        return this.f43254C;
    }

    /* renamed from: b */
    public void m29561b(int i, int i2) {
        this.f43255D = i;
        this.f43256E = i2;
        C12333b.m30458a().m30455a(i, i2);
    }

    /* renamed from: b */
    public void m29563b(float f) {
        this.f43272q = f;
        TXCLiveBGMPlayer.getInstance().setPitch(f);
    }

    /* renamed from: n */
    public int m29516n() {
        AbstractC12892p pVar = this.f43260e;
        if (pVar == null) {
            return 0;
        }
        return pVar.mo28034e();
    }

    /* renamed from: i */
    public boolean m29523i(int i) {
        AbstractC12892p pVar = this.f43260e;
        if (pVar == null) {
            return false;
        }
        return pVar.mo28050a(i);
    }

    /* renamed from: e */
    public boolean m29534e(boolean z) {
        AbstractC12892p pVar = this.f43260e;
        if (pVar == null) {
            return false;
        }
        pVar.mo28038c(z);
        return true;
    }

    /* renamed from: c */
    public void m29553c(float f) {
        AbstractC12892p pVar = this.f43260e;
        if (pVar != null) {
            pVar.mo28052a(f);
        }
    }

    /* renamed from: j */
    public void m29521j(int i) {
        this.f43271p = i;
        C12333b.m30458a().m30442d(i);
        TXCDRApi.txReportDAU(this.f43265j, C12415a.f42463az);
    }

    /* renamed from: a */
    private void m29589a(int i, String str) {
        Bundle bundle = new Bundle();
        bundle.putLong(TXCAVRoomConstants.EVT_USERID, this.f43280y);
        bundle.putInt(TXCAVRoomConstants.EVT_ID, i);
        bundle.putLong("EVT_TIME", TXCTimeUtil.getTimeTick());
        if (str != null) {
            bundle.putCharSequence("EVT_MSG", str);
        }
        C12462b.m29888a(this.f43252A, i, bundle);
    }

    /* renamed from: c */
    public boolean m29548c(String str) {
        if (!C12333b.m30458a().m30446c()) {
            return false;
        }
        TXCDRApi.txReportDAU(this.f43265j, C12415a.f42412aA);
        return TXCLiveBGMPlayer.getInstance().startPlay(str, C12333b.m30458a().m30440f());
    }

    /* renamed from: o */
    public boolean m29515o() {
        TXCLiveBGMPlayer.getInstance().stopPlay();
        return true;
    }

    /* renamed from: p */
    public boolean m29514p() {
        TXCLiveBGMPlayer.getInstance().pause();
        return true;
    }

    /* renamed from: q */
    public boolean m29513q() {
        TXCLiveBGMPlayer.getInstance().resume();
        return true;
    }

    /* renamed from: d */
    public boolean m29545d(float f) {
        this.f43270o = f;
        C12333b.m30458a().m30457a(f);
        return true;
    }

    /* renamed from: e */
    public boolean m29537e(float f) {
        TXCLiveBGMPlayer.getInstance().setVolume(f);
        return true;
    }

    /* renamed from: d */
    public int m29540d(String str) {
        return (int) TXCLiveBGMPlayer.getInstance().getMusicDuration(str);
    }

    /* renamed from: a */
    public void m29571a(TXLivePusher.OnBGMNotify onBGMNotify) {
        if (onBGMNotify == null) {
            this.f43258b = null;
            this.f43259c = null;
            TXCLiveBGMPlayer.getInstance().setOnPlayListener(null);
            return;
        }
        this.f43259c = onBGMNotify;
        if (this.f43258b == null) {
            this.f43258b = new AbstractC12336e() { // from class: com.tencent.liteav.c.9
                @Override // com.tencent.liteav.audio.AbstractC12336e
                /* renamed from: a */
                public void mo26418a() {
                    if (C12550c.this.f43259c != null) {
                        C12550c.this.f43259c.onBGMStart();
                    }
                }

                @Override // com.tencent.liteav.audio.AbstractC12336e
                /* renamed from: a */
                public void mo26417a(int i) {
                    if (C12550c.this.f43259c != null) {
                        C12550c.this.f43259c.onBGMComplete(i);
                    }
                }

                @Override // com.tencent.liteav.audio.AbstractC12336e
                /* renamed from: a */
                public void mo26416a(long j, long j2) {
                    if (C12550c.this.f43259c != null) {
                        C12550c.this.f43259c.onBGMProgress(j, j2);
                    }
                }
            };
        }
        TXCLiveBGMPlayer.getInstance().setOnPlayListener(this.f43258b);
    }

    /* renamed from: a */
    public int m29566a(byte[] bArr, int i, int i2, int i3) {
        int a = m29590a(i2, i3, (EGLContext) null);
        if (a != 0) {
            return a;
        }
        C13025b bVar = this.f43264i;
        if (bVar == null) {
            return 0;
        }
        bVar.m27418a(bArr, i, i2, i3, TXCTimeUtil.getTimeTick());
        return 0;
    }

    /* renamed from: c */
    public int m29550c(int i, int i2, int i3) {
        int a = m29590a(i2, i3, ((EGL10) EGLContext.getEGL()).eglGetCurrentContext());
        if (a != 0) {
            return a;
        }
        C13025b bVar = this.f43264i;
        if (bVar == null) {
            return 0;
        }
        bVar.m27433a(i, i2, i3, TXCTimeUtil.getTimeTick());
        return 0;
    }

    @Override // com.tencent.liteav.audio.AbstractC12335d
    public void onRecordRawPcmData(byte[] bArr, long j, int i, int i2, int i3, boolean z) {
        AbstractC12563a aVar = this.f43281z;
        if (aVar != null) {
            aVar.onRecordRawPcm(bArr, j, i, i2, i3, z);
        }
    }

    @Override // com.tencent.liteav.audio.AbstractC12335d
    public void onRecordPcmData(byte[] bArr, long j, int i, int i2, int i3) {
        AbstractC12563a aVar = this.f43281z;
        if (aVar != null) {
            aVar.onRecordPcm(bArr, j, i, i2, i3);
        }
    }

    @Override // com.tencent.liteav.audio.AbstractC12335d
    public void onRecordEncData(byte[] bArr, long j, int i, int i2, int i3) {
        AbstractC12563a aVar = this.f43281z;
        if (aVar != null) {
            aVar.onEncAudio(bArr, j, i, i2);
        }
    }

    @Override // com.tencent.liteav.audio.AbstractC12335d
    public void onRecordError(int i, String str) {
        String str2 = f43251d;
        TXCLog.m29916e(str2, "onRecordError code = " + i + C16737c.f52579I + str);
        if (i == TXEAudioDef.TXE_AUDIO_RECORD_ERR_NO_MIC_PERMIT) {
            m29589a(TXLiveConstants.PUSH_ERR_OPEN_MIC_FAIL, "打开麦克风失败");
        }
    }

    @Override // com.tencent.liteav.beauty.AbstractC12549f
    /* renamed from: a */
    public int mo29582a(C12456c cVar) {
        AbstractC12896r rVar;
        WeakReference<AbstractC12896r> weakReference = this.f43253B;
        if (!(weakReference == null || (rVar = weakReference.get()) == null)) {
            cVar.f42702a = rVar.onTextureCustomProcess(cVar.f42702a, cVar.f42705d, cVar.f42706e);
        }
        m29580a(cVar, false);
        return cVar.f42702a;
    }

    @Override // com.tencent.liteav.beauty.AbstractC12549f
    /* renamed from: a */
    public void mo29581a(C12456c cVar, long j) {
        m29542d(cVar.f42702a, cVar.f42705d, cVar.f42706e);
    }

    @Override // com.tencent.liteav.videoencoder.AbstractC13034d
    public void onEncodeNAL(C12455b bVar, int i) {
        if (i == 0) {
            AbstractC12563a aVar = this.f43281z;
            if (aVar != null && bVar != null) {
                aVar.onEncVideo(bVar);
            }
        } else if (i == 10000004 && this.f43262g == 1) {
            this.f43266k.f44290j = 0;
            m29589a(TXLiveConstants.PUSH_WARNING_HW_ACCELERATION_FAIL, "硬编码启动失败,采用软编码");
        }
    }

    @Override // com.tencent.liteav.videoencoder.AbstractC13034d
    public void onEncodeFormat(MediaFormat mediaFormat) {
        AbstractC12563a aVar = this.f43281z;
        if (aVar != null) {
            aVar.onEncVideoFormat(mediaFormat);
        }
    }

    @Override // com.tencent.liteav.basic.p362d.AbstractC12414a
    public void onNotifyEvent(int i, Bundle bundle) {
        if (bundle != null) {
            bundle.putLong(TXCAVRoomConstants.EVT_USERID, this.f43280y);
        }
        C12462b.m29888a(this.f43252A, i, bundle);
    }

    @Override // com.tencent.liteav.C12326a.AbstractC12328b
    /* renamed from: a */
    public void mo29586a(final Bitmap bitmap, final ByteBuffer byteBuffer, final int i, final int i2) {
        AbstractC12892p pVar = this.f43260e;
        if (pVar != null) {
            pVar.mo28045a(new Runnable() { // from class: com.tencent.liteav.c.10
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        int width = bitmap.getWidth();
                        int height = bitmap.getHeight();
                        C12550c.this.f43261f.m29625a(C12462b.m29893a(width, height, i, i2));
                        C12550c.this.f43261f.m29617a(false);
                        C12550c.this.f43261f.m29631a(i, i2);
                        C12550c.this.f43261f.m29632a(0);
                        C12550c.this.f43261f.m29616a(byteBuffer.array(), width, height, 0, 2, 0);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });
        }
    }

    @Override // com.tencent.liteav.C12326a.AbstractC12328b
    /* renamed from: a */
    public void mo29572a(final C13025b bVar) {
        AbstractC12892p pVar = this.f43260e;
        if (pVar != null) {
            pVar.mo28045a(new Runnable() { // from class: com.tencent.liteav.c.11
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (bVar != null) {
                            bVar.m27436a();
                            bVar.m27421a((AbstractC13034d) null);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });
        } else if (bVar != null) {
            try {
                bVar.m27436a();
                bVar.m27421a((AbstractC13034d) null);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.tencent.liteav.C12326a.AbstractC12328b
    /* renamed from: a */
    public void mo29597a() {
        C12333b.m30458a().m30448b();
        C12333b.m30458a().m30452a((AbstractC12335d) null);
    }

    @Override // com.tencent.liteav.AbstractC12893q
    /* renamed from: a */
    public void mo28031a(SurfaceTexture surfaceTexture) {
        C12542d dVar = this.f43261f;
        if (dVar != null) {
            dVar.m29635a();
        }
    }

    @Override // com.tencent.liteav.AbstractC12893q
    /* renamed from: b */
    public void mo28030b(C12456c cVar) {
        if (this.f43261f != null && !this.f43266k.f44272F && this.f43260e != null) {
            if (!(this.f43263h.height == cVar.f42708g && this.f43263h.width == cVar.f42707f)) {
                m29543d(cVar.f42707f, cVar.f42708g);
            }
            this.f43278w = cVar.f42711j;
            this.f43261f.m29624a(cVar, cVar.f42703b, 0);
        }
    }

    @Override // com.tencent.liteav.AbstractC12893q
    /* renamed from: r */
    public void mo28029r() {
        AbstractC12896r rVar;
        C12542d dVar = this.f43261f;
        if (dVar != null) {
            dVar.m29635a();
        }
        m29511t();
        WeakReference<AbstractC12896r> weakReference = this.f43253B;
        if (weakReference != null && (rVar = weakReference.get()) != null) {
            rVar.onTextureDestoryed();
        }
    }

    /* renamed from: a */
    private void m29591a(int i, int i2, int i3, EGLContext eGLContext) {
        String str = f43251d;
        TXCLog.m29917d(str, "New encode size width = " + i + " height = " + i2 + " encType = " + i3);
        m29511t();
        this.f43262g = i3;
        this.f43264i = new C13025b(this.f43262g);
        if ((this.f43266k.f44277K & 2) != 2) {
            AbstractC12892p pVar = this.f43260e;
            eGLContext = pVar != null ? pVar.mo28032f() : null;
        } else if (eGLContext == null) {
            eGLContext = this.f43264i.m27434a(i, i2);
        }
        TXSVideoEncoderParam tXSVideoEncoderParam = this.f43263h;
        tXSVideoEncoderParam.width = i;
        tXSVideoEncoderParam.height = i2;
        tXSVideoEncoderParam.fps = this.f43266k.f44288h;
        this.f43263h.gop = this.f43266k.f44289i;
        this.f43263h.encoderProfile = this.f43266k.f44294n ? 3 : 1;
        TXSVideoEncoderParam tXSVideoEncoderParam2 = this.f43263h;
        tXSVideoEncoderParam2.encoderMode = 1;
        tXSVideoEncoderParam2.glContext = eGLContext;
        tXSVideoEncoderParam2.realTime = this.f43266k.f44275I;
        this.f43264i.m27421a((AbstractC13034d) this);
        this.f43264i.m27430a((AbstractC12414a) this);
        this.f43264i.m27429a(this.f43263h);
        this.f43264i.m27435a(this.f43266k.f44283c);
        this.f43264i.setID(getID());
    }

    /* renamed from: d */
    private void m29542d(int i, int i2, int i3) {
        m29559b(i2, i3, (EGLContext) null);
        C13025b bVar = this.f43264i;
        if (bVar != null) {
            bVar.m27433a(i, i2, i3, TXCTimeUtil.getTimeTick());
        }
    }

    /* renamed from: a */
    private int m29590a(int i, int i2, EGLContext eGLContext) {
        C12751h hVar = this.f43266k;
        if (hVar == null) {
            return -5;
        }
        int i3 = hVar.f44291k;
        int i4 = C10678bc.f36266a;
        int i5 = 720;
        if (i3 == 0) {
            i4 = 368;
            i5 = 640;
        } else if (i3 == 1) {
            i4 = 544;
            i5 = 960;
        } else if (i3 == 2) {
            i4 = 720;
            i5 = C10678bc.f36266a;
        } else if (i3 == 3) {
            i4 = 640;
            i5 = 368;
        } else if (i3 == 4) {
            i4 = 960;
            i5 = 544;
        } else if (i3 != 5) {
            TXCLog.m29916e(f43251d, "sendCustomYUVData: invalid video_resolution");
            return -1;
        }
        if (i4 > i || i5 > i2) {
            return -4;
        }
        if (this.f43266k.f44272F) {
            m29511t();
            return -1000;
        }
        m29559b(i4, i5, eGLContext);
        return 0;
    }

    /* renamed from: b */
    private void m29559b(int i, int i2, EGLContext eGLContext) {
        int i3 = this.f43266k.f44290j;
        int i4 = 2;
        if (i3 != 0) {
            if (i3 == 1) {
                i4 = 1;
            } else if (i3 == 2) {
                i4 = 3;
            }
        }
        if (this.f43267l == 1) {
            i4 = 1;
        }
        int i5 = this.f43266k.f44289i;
        if (this.f43264i == null || this.f43263h.width != i || this.f43263h.height != i2 || this.f43262g != i4 || this.f43263h.gop != i5) {
            m29591a(i, i2, i4, eGLContext);
        }
    }

    /* renamed from: s */
    public void m29512s() {
        if (this.f43264i != null) {
            AbstractC12892p pVar = this.f43260e;
            if (pVar != null) {
                pVar.mo28045a(new Runnable() { // from class: com.tencent.liteav.c.12
                    @Override // java.lang.Runnable
                    public void run() {
                        C12550c.this.m29511t();
                    }
                });
            } else {
                m29511t();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t */
    public void m29511t() {
        try {
            if (this.f43264i != null) {
                this.f43264i.m27436a();
                this.f43264i.m27421a((AbstractC13034d) null);
                this.f43264i = null;
            }
            this.f43263h.width = 0;
            this.f43263h.height = 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: u */
    private void m29510u() {
        if ((this.f43266k.f44277K & 1) != 0) {
            C12333b.m30458a().m30451a(true);
            C12333b.m30458a().m30445c(this.f43266k.f44298r);
            C12333b.m30458a().m30456a(this.f43266k.f44297q);
        } else {
            C12333b.m30458a().m30445c(1);
            C12333b.m30458a().m30456a(this.f43266k.f44297q);
        }
        C12333b.m30458a().m30450a(this.f43266k.f44299s, this.f43265j);
        C12333b.m30458a().m30444c(this.f43254C);
        TXCLiveBGMPlayer.getInstance().switchAecType(C12333b.m30458a().m30440f());
        TXCLiveBGMPlayer.getInstance().setPitch(this.f43272q);
    }

    /* renamed from: k */
    private void m29519k(int i) {
        AbstractC12892p pVar = this.f43260e;
        if (pVar == null || !pVar.mo28037d() || i == this.f43266k.f44291k || this.f43266k.f44279M || this.f43267l != 0) {
            this.f43266k.m28467a();
            AbstractC12892p pVar2 = this.f43260e;
            if (pVar2 != null && pVar2.mo28037d()) {
                this.f43260e.mo28045a(new Runnable() { // from class: com.tencent.liteav.c.3
                    @Override // java.lang.Runnable
                    public void run() {
                        if (C12550c.this.f43260e != null) {
                            C12550c.this.f43260e.mo28049a(C12550c.this.f43266k.f44281a, C12550c.this.f43266k.f44282b);
                            C12550c.this.f43260e.mo28036d(C12550c.this.f43266k.f44291k);
                        }
                    }
                });
                return;
            }
            return;
        }
        this.f43260e.mo28045a(new Runnable() { // from class: com.tencent.liteav.c.2
            @Override // java.lang.Runnable
            public void run() {
                C12550c.this.f43266k.m28467a();
                if (C12550c.this.f43260e != null) {
                    C12550c.this.f43260e.mo28036d(C12550c.this.f43266k.f44291k);
                    C12550c.this.f43260e.mo28041b(false);
                }
            }
        });
    }

    /* renamed from: v */
    private void m29509v() {
        AbstractC12892p pVar = this.f43260e;
        if (pVar != null) {
            pVar.mo28045a(new Runnable() { // from class: com.tencent.liteav.c.4
                @Override // java.lang.Runnable
                public void run() {
                    C12550c cVar = C12550c.this;
                    cVar.m29551c(cVar.f43263h.width, C12550c.this.f43263h.height);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m29551c(int i, int i2) {
        if (this.f43266k.f44269C != -1.0f) {
            C12542d dVar = this.f43261f;
            if (dVar != null) {
                dVar.m29627a(this.f43266k.f44304x, this.f43266k.f44267A, this.f43266k.f44268B, this.f43266k.f44269C);
                return;
            }
            return;
        }
        C12542d dVar2 = this.f43261f;
        if (dVar2 != null && i != 0 && i2 != 0) {
            float f = i;
            dVar2.m29627a(this.f43266k.f44304x, this.f43266k.f44305y / f, this.f43266k.f44306z / i2, this.f43266k.f44304x == null ? 0.0f : this.f43266k.f44304x.getWidth() / f);
        }
    }

    /* renamed from: w */
    private void m29508w() {
        if (this.f43261f == null) {
            return;
        }
        if (this.f43266k.f44275I) {
            this.f43261f.m29607f(0);
        } else {
            this.f43261f.m29607f(3);
        }
    }

    /* renamed from: d */
    private void m29543d(int i, int i2) {
        m29551c(i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m29580a(C12456c cVar, boolean z) {
        AbstractC12892p pVar;
        this.f43279x = cVar;
        if (this.f43273r != null) {
            AbstractC12892p pVar2 = this.f43260e;
            if (pVar2 != null) {
                pVar2.mo28047a(cVar);
                return;
            }
            return;
        }
        if (this.f43274s != null) {
            C12419d dVar = this.f43277v;
            if (!(dVar == null || dVar.m30066b() == this.f43274s)) {
                this.f43277v.m30073a();
                this.f43277v = null;
            }
            if (!(this.f43277v != null || (pVar = this.f43260e) == null || pVar.mo28032f() == null)) {
                this.f43277v = new C12419d();
                this.f43277v.m30067a(this.f43260e.mo28032f(), this.f43274s);
            }
        } else {
            C12419d dVar2 = this.f43277v;
            if (dVar2 != null) {
                dVar2.m30073a();
                this.f43277v = null;
            }
        }
        C12419d dVar3 = this.f43277v;
        if (dVar3 != null) {
            dVar3.m30071a(cVar.f42702a, cVar.f42709h, this.f43278w, this.f43275t, this.f43276u, cVar.f42705d, cVar.f42706e, z);
        }
    }

    /* renamed from: a */
    public void m29595a(float f, float f2) {
        if (this.f43260e != null && this.f43266k.f44270D) {
            this.f43260e.mo28051a(f, f2);
        }
    }
}

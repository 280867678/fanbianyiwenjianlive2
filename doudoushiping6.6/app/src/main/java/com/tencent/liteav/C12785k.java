package com.tencent.liteav;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.util.Log;
import com.tencent.avroom.TXCAVRoomConstants;
import com.tencent.liteav.audio.AbstractC12334c;
import com.tencent.liteav.audio.C12332a;
import com.tencent.liteav.audio.TXEAudioDef;
import com.tencent.liteav.audio.impl.Play.TXAudioJitterBufferReportInfo;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.module.C12460a;
import com.tencent.liteav.basic.p359a.C12398a;
import com.tencent.liteav.basic.p360b.AbstractC12405b;
import com.tencent.liteav.basic.p360b.C12399a;
import com.tencent.liteav.basic.p362d.AbstractC12414a;
import com.tencent.liteav.basic.p364f.C12451b;
import com.tencent.liteav.basic.p365g.C12454a;
import com.tencent.liteav.basic.p365g.C12455b;
import com.tencent.liteav.basic.util.TXCTimeUtil;
import com.tencent.liteav.renderer.AbstractC12930g;
import com.tencent.liteav.renderer.TextureView$SurfaceTextureListenerC12927f;
import com.tencent.liteav.videodecoder.AbstractC12989d;
import com.tencent.liteav.videodecoder.C12986b;
import com.tencent.rtmp.TXLiveConstants;
import com.tencent.smtt.sdk.TbsReaderView;
import com.xiaomi.mipush.sdk.C16737c;
import java.nio.ByteBuffer;

/* renamed from: com.tencent.liteav.k */
/* loaded from: classes5.dex */
public class C12785k extends C12460a implements AbstractC12334c, AbstractC12405b, AbstractC12414a, AbstractC12930g, AbstractC12989d {

    /* renamed from: a */
    private Context f44428a;

    /* renamed from: m */
    private int f44440m;

    /* renamed from: o */
    private String f44442o;

    /* renamed from: b */
    private C12756i f44429b = null;

    /* renamed from: c */
    private C12986b f44430c = null;

    /* renamed from: d */
    private TextureView$SurfaceTextureListenerC12927f f44431d = null;

    /* renamed from: e */
    private C12399a f44432e = null;

    /* renamed from: f */
    private C12332a f44433f = null;

    /* renamed from: g */
    private AbstractC12414a f44434g = null;

    /* renamed from: h */
    private boolean f44435h = false;

    /* renamed from: i */
    private int f44436i = 0;

    /* renamed from: j */
    private long f44437j = 0;

    /* renamed from: k */
    private byte[] f44438k = null;

    /* renamed from: l */
    private AbstractC12953t f44439l = null;

    /* renamed from: n */
    private boolean f44441n = false;

    /* renamed from: p */
    private final float f44443p = C12398a.f42316o;

    /* renamed from: q */
    private final float f44444q = C12398a.f42317p;

    /* renamed from: r */
    private final float f44445r = C12398a.f42318q;

    /* renamed from: s */
    private final float f44446s = 0.3f;

    /* renamed from: t */
    private boolean f44447t = false;

    /* renamed from: u */
    private AbstractC12786a f44448u = null;

    /* renamed from: com.tencent.liteav.k$a */
    /* loaded from: classes5.dex */
    public interface AbstractC12786a {
        /* renamed from: a */
        void mo28377a(long j);

        /* renamed from: a */
        void mo28376a(SurfaceTexture surfaceTexture);

        /* renamed from: a */
        void mo28375a(C12454a aVar);

        /* renamed from: a */
        void mo28373a(byte[] bArr, long j);
    }

    @Override // com.tencent.liteav.audio.AbstractC12334c
    public void onPlayError(int i, String str) {
    }

    public C12785k(Context context, int i) {
        this.f44428a = null;
        this.f44428a = context;
        this.f44440m = i;
        C12451b.m29990a().m29987a(this.f44428a);
    }

    /* renamed from: a */
    public void m28411a(TextureView$SurfaceTextureListenerC12927f fVar) {
        C12756i iVar;
        this.f44431d = fVar;
        TextureView$SurfaceTextureListenerC12927f fVar2 = this.f44431d;
        if (!(fVar2 == null || this.f44434g == null)) {
            fVar2.m27889a((AbstractC12414a) this);
        }
        TextureView$SurfaceTextureListenerC12927f fVar3 = this.f44431d;
        if (fVar3 != null && (iVar = this.f44429b) != null) {
            fVar3.m27899a(iVar.f44330d);
        }
    }

    /* renamed from: a */
    public void m28416a(AbstractC12414a aVar) {
        this.f44434g = aVar;
    }

    /* renamed from: a */
    public void m28413a(C12756i iVar) {
        this.f44429b = iVar;
        m28379v();
    }

    /* renamed from: a */
    public void m28418a(long j) {
        this.f44437j = j;
    }

    @Override // com.tencent.liteav.basic.module.C12460a
    public void setID(String str) {
        super.setID(str);
        TextureView$SurfaceTextureListenerC12927f fVar = this.f44431d;
        if (fVar != null) {
            fVar.setID(getID());
        }
    }

    /* renamed from: b */
    public boolean m28407b() {
        return this.f44447t;
    }

    /* renamed from: a */
    public void m28409a(boolean z) {
        this.f44447t = z;
    }

    /* renamed from: a */
    public void m28412a(AbstractC12786a aVar) {
        this.f44448u = aVar;
    }

    /* renamed from: b */
    public void m28404b(boolean z) {
        this.f44435h = z;
        this.f44441n = true;
        TextureView$SurfaceTextureListenerC12927f fVar = this.f44431d;
        if (fVar != null) {
            fVar.m27887a((AbstractC12930g) this);
            this.f44431d.m27873i();
            this.f44431d.setID(getID());
        }
        this.f44430c = new C12986b();
        this.f44430c.m27622a(this.f44437j);
        this.f44430c.m27617a((AbstractC12989d) this);
        this.f44430c.m27619a((AbstractC12414a) this);
        this.f44433f = new C12332a();
        this.f44433f.m30475a(this);
        m28397d(this.f44435h);
        this.f44433f.m30479a(this.f44436i);
        this.f44433f.m30477a(this.f44428a);
        this.f44432e = new C12399a();
        this.f44432e.m30168a(this);
        this.f44432e.m30176a();
        m28421a();
        m28379v();
    }

    /* renamed from: c */
    public void m28403c() {
        this.f44435h = false;
        this.f44436i = 0;
        C12986b bVar = this.f44430c;
        if (bVar != null) {
            bVar.m27617a((AbstractC12989d) null);
            this.f44430c.m27619a((AbstractC12414a) null);
            this.f44430c.m27611c();
        }
        C12332a aVar = this.f44433f;
        if (aVar != null) {
            aVar.m30475a((AbstractC12334c) null);
            this.f44433f.m30481a();
        }
        C12399a aVar2 = this.f44432e;
        if (aVar2 != null) {
            aVar2.m30168a((AbstractC12405b) null);
            this.f44432e.m30165b();
        }
        TextureView$SurfaceTextureListenerC12927f fVar = this.f44431d;
        if (fVar != null) {
            fVar.m27872j();
            this.f44431d.m27887a((AbstractC12930g) null);
        }
    }

    /* renamed from: a */
    public void m28415a(C12454a aVar) {
        C12332a aVar2 = this.f44433f;
        if (aVar2 != null) {
            aVar2.m30474a(aVar);
        } else {
            TXCLog.m29913w("TXCRenderAndDec", "decAudio fail which audio play hasn't been created!");
        }
    }

    /* renamed from: a */
    public void m28414a(C12455b bVar) {
        try {
            if (this.f44432e != null) {
                this.f44432e.m30167a(bVar);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public void m28420a(int i) {
        TextureView$SurfaceTextureListenerC12927f fVar = this.f44431d;
        if (fVar != null) {
            fVar.m27884b(i);
        }
    }

    /* renamed from: b */
    public void m28406b(int i) {
        TextureView$SurfaceTextureListenerC12927f fVar = this.f44431d;
        if (fVar != null) {
            fVar.m27877c(i);
        }
    }

    /* renamed from: c */
    public void m28399c(boolean z) {
        C12332a aVar = this.f44433f;
        if (aVar != null) {
            aVar.m30464d(z);
        }
    }

    /* renamed from: c */
    public void m28402c(int i) {
        this.f44436i = i;
        C12332a aVar = this.f44433f;
        if (aVar != null) {
            aVar.m30479a(this.f44436i);
        }
    }

    /* renamed from: a */
    public static void m28417a(Context context, int i) {
        C12332a.m30476a(context, i);
    }

    /* renamed from: d */
    public long m28398d() {
        C12332a aVar = this.f44433f;
        if (aVar != null) {
            return aVar.m30471b();
        }
        return 0L;
    }

    /* renamed from: e */
    public long m28396e() {
        C12399a aVar = this.f44432e;
        if (aVar != null) {
            return aVar.m30156d();
        }
        return 0L;
    }

    /* renamed from: f */
    public long m28395f() {
        C12399a aVar = this.f44432e;
        if (aVar != null) {
            return aVar.m30152e();
        }
        return 0L;
    }

    /* renamed from: g */
    public int m28394g() {
        C12986b bVar = this.f44430c;
        if (bVar != null) {
            return bVar.m27610d();
        }
        return 0;
    }

    /* renamed from: h */
    public long m28393h() {
        C12332a aVar;
        if (this.f44432e == null || (aVar = this.f44433f) == null) {
            return 0L;
        }
        return aVar.m30468c() - this.f44432e.m30148f();
    }

    /* renamed from: i */
    public int m28392i() {
        C12332a aVar = this.f44433f;
        if (aVar != null) {
            return aVar.m30465d();
        }
        return 0;
    }

    /* renamed from: j */
    public long m28391j() {
        C12332a aVar = this.f44433f;
        if (aVar == null || this.f44432e == null) {
            return 0L;
        }
        return aVar.m30463e() - this.f44432e.m30144g();
    }

    /* renamed from: k */
    public float m28390k() {
        C12332a aVar = this.f44433f;
        if (aVar != null) {
            return aVar.m30462f();
        }
        return 0.0f;
    }

    /* renamed from: l */
    public int m28389l() {
        C12399a aVar = this.f44432e;
        if (aVar != null) {
            return aVar.m30141h();
        }
        return 0;
    }

    /* renamed from: m */
    public String m28388m() {
        int i;
        C12332a aVar = this.f44433f;
        if (aVar != null) {
            i = aVar.m30460h();
        } else {
            i = TXEAudioDef.TXE_AEC_NONE;
        }
        return i + " | " + this.f44442o;
    }

    /* renamed from: n */
    public void m28387n() {
        TXAudioJitterBufferReportInfo i;
        C12332a aVar = this.f44433f;
        long j = 0;
        if (!(aVar == null || (i = aVar.m30459i()) == null)) {
            long j2 = i.mLoadCnt == 0 ? 0L : i.mLoadTime / i.mLoadCnt;
            long j3 = i.mTimeTotalCacheTimeCnt == 0 ? 0L : i.mTimeTotalCacheTime / i.mTimeTotalCacheTimeCnt;
            int i2 = i.mTimeTotalJittCnt == 0 ? 0 : i.mTimeTotalJitt / i.mTimeTotalJittCnt;
            setStatusValue(TXLiveConstants.PLAY_EVT_CONNECT_SUCC, Long.valueOf(j2));
            setStatusValue(TXLiveConstants.PLAY_EVT_RTMP_STREAM_BEGIN, Long.valueOf(i.mLoadCnt));
            setStatusValue(TXLiveConstants.PLAY_EVT_RCV_FIRST_I_FRAME, Long.valueOf(i.mLoadMaxTime));
            setStatusValue(TXLiveConstants.PLAY_EVT_PLAY_BEGIN, Long.valueOf(i.mSpeedCnt));
            setStatusValue(TXLiveConstants.PLAY_EVT_PLAY_PROGRESS, Long.valueOf(i.mNoDataCnt));
            setStatusValue(TXLiveConstants.PLAY_EVT_PLAY_LOADING, Long.valueOf(i.mAvgCacheTime));
            setStatusValue(TXLiveConstants.PLAY_EVT_START_VIDEO_DECODER, Long.valueOf(i.mIsRealTime));
            setStatusValue(TXLiveConstants.PLAY_EVT_GET_PLAYINFO_SUCC, Long.valueOf(j3));
            setStatusValue(TXLiveConstants.PLAY_EVT_CHANGE_ROTATION, Long.valueOf(i2));
            setStatusValue(TXLiveConstants.PLAY_EVT_VOD_LOADING_END, Long.valueOf(i.mTimeDropCnt));
        }
        if (this.f44432e != null) {
            setStatusValue(2006, Long.valueOf(m28395f()));
            setStatusValue(6007, Long.valueOf(this.f44432e.m30135k()));
            setStatusValue(6008, Long.valueOf(this.f44432e.m30137j()));
            setStatusValue(6009, Long.valueOf(this.f44432e.m30139i()));
        }
        C12986b bVar = this.f44430c;
        if (bVar != null) {
            if (bVar.m27623a()) {
                j = 1;
            }
            setStatusValue(TbsReaderView.ReaderCallback.SHOW_BAR, Long.valueOf(j));
        }
    }

    /* renamed from: o */
    public C12399a m28386o() {
        return this.f44432e;
    }

    /* renamed from: p */
    public C12332a m28385p() {
        return this.f44433f;
    }

    /* renamed from: q */
    public TextureView$SurfaceTextureListenerC12927f m28384q() {
        return this.f44431d;
    }

    /* renamed from: a */
    public boolean m28408a(byte[] bArr) {
        synchronized (this) {
            this.f44438k = bArr;
        }
        return true;
    }

    /* renamed from: a */
    public void m28410a(AbstractC12953t tVar) {
        synchronized (this) {
            this.f44439l = tVar;
        }
    }

    /* renamed from: c */
    private void m28401c(SurfaceTexture surfaceTexture) {
        C12986b bVar = this.f44430c;
        if (bVar != null) {
            bVar.m27611c();
            bVar.m27616a(this.f44429b.f44335i);
            if (surfaceTexture != null) {
                bVar.m27621a(surfaceTexture, (ByteBuffer) null, (ByteBuffer) null, !this.f44435h);
                bVar.m27614b();
            }
        }
    }

    /* renamed from: a */
    private void m28421a() {
        TextureView$SurfaceTextureListenerC12927f fVar = this.f44431d;
        m28401c(fVar != null ? fVar.mo27900a() : null);
    }

    /* renamed from: v */
    private void m28379v() {
        m28397d(this.f44435h);
        C12332a aVar = this.f44433f;
        if (aVar != null) {
            aVar.m30480a(this.f44429b.f44327a);
            this.f44433f.m30473a(this.f44429b.f44333g);
            this.f44433f.m30467c(this.f44429b.f44329c);
            this.f44433f.m30470b(this.f44429b.f44328b);
            setStatusValue(TXLiveConstants.PLAY_EVT_GET_MESSAGE, Long.valueOf(this.f44429b.f44329c * 1000.0f));
            setStatusValue(TXLiveConstants.PLAY_EVT_VOD_PLAY_PREPARED, Long.valueOf(this.f44429b.f44328b * 1000.0f));
            setStatusValue(TXLiveConstants.PLAY_EVT_STREAM_SWITCH_SUCC, 0L);
        }
        C12399a aVar2 = this.f44432e;
        if (aVar2 != null) {
            aVar2.m30175a(this.f44429b.f44329c);
        }
        C12986b bVar = this.f44430c;
        if (bVar != null && bVar.m27623a() && this.f44429b.f44329c < 0.3f && this.f44429b.f44328b < 0.3f) {
            this.f44429b.f44335i = false;
            this.f44430c.m27611c();
            m28421a();
        }
        TextureView$SurfaceTextureListenerC12927f fVar = this.f44431d;
        if (fVar != null) {
            fVar.m27899a(this.f44429b.f44330d);
        }
    }

    /* renamed from: d */
    private void m28397d(boolean z) {
        if (z) {
            float f = this.f44429b.f44327a;
            float f2 = this.f44429b.f44329c;
            float f3 = this.f44429b.f44328b;
            float f4 = this.f44444q;
            if (f2 > f4) {
                f2 = f4;
            }
            float f5 = this.f44445r;
            if (f3 > f5) {
                f3 = f5;
            }
            if (f2 >= f3) {
                f2 = this.f44444q;
                f3 = this.f44445r;
            }
            C12756i iVar = this.f44429b;
            iVar.f44333g = true;
            iVar.f44327a = f2;
            iVar.f44329c = f2;
            iVar.f44328b = f3;
            C12332a aVar = this.f44433f;
            if (aVar != null) {
                aVar.m30472a(true, this.f44428a);
                this.f44433f.m30466c(true);
            }
        } else {
            TXCLog.m29916e("TXCRenderAndDec", "setupRealTimePlayParams current cache time : min-cache[" + this.f44429b.f44329c + "], max-cache[" + this.f44429b.f44328b + "], org-cache[" + this.f44429b.f44327a + "]");
            if (this.f44433f != null) {
                C12756i iVar2 = this.f44429b;
                if (iVar2 == null || !iVar2.f44334h) {
                    this.f44433f.m30472a(false, this.f44428a);
                } else {
                    this.f44433f.m30472a(true, this.f44428a);
                }
                this.f44433f.m30466c(false);
            }
            if (this.f44429b.f44327a > this.f44429b.f44328b || this.f44429b.f44327a < this.f44429b.f44329c) {
                C12756i iVar3 = this.f44429b;
                iVar3.f44327a = iVar3.f44328b;
            }
        }
        C12399a aVar2 = this.f44432e;
        if (aVar2 != null) {
            aVar2.m30161b(z);
        }
    }

    /* renamed from: a */
    private void m28419a(int i, String str) {
        AbstractC12414a aVar = this.f44434g;
        if (aVar != null) {
            Bundle bundle = new Bundle();
            Log.i("TXCRenderAndDec", "TXCRenderAndDec notifyEvent: mUserID  " + this.f44437j);
            bundle.putLong(TXCAVRoomConstants.EVT_USERID, this.f44437j);
            bundle.putInt(TXCAVRoomConstants.EVT_ID, i);
            bundle.putLong("EVT_TIME", TXCTimeUtil.getTimeTick());
            if (str != null) {
                bundle.putCharSequence("EVT_MSG", str);
            }
            aVar.onNotifyEvent(i, bundle);
        }
    }

    /* renamed from: w */
    private void m28378w() {
        C12986b bVar = this.f44430c;
        if (bVar != null) {
            TXCLog.m29913w("TXCRenderAndDec", "switch to soft decoder when hw error");
            bVar.m27611c();
            this.f44429b.f44335i = false;
            m28397d(this.f44435h);
            m28421a();
        }
    }

    /* renamed from: r */
    public void m28383r() {
        C12986b bVar = this.f44430c;
        if (bVar != null && bVar.m27609e()) {
            bVar.m27612b(true);
        }
    }

    @Override // com.tencent.liteav.basic.p362d.AbstractC12414a
    public void onNotifyEvent(int i, Bundle bundle) {
        if (i == 2106) {
            m28378w();
        } else if (i == 2003 && this.f44441n) {
            m28419a(TXLiveConstants.PLAY_EVT_PLAY_BEGIN, "视频播放开始");
            this.f44441n = false;
        }
        AbstractC12414a aVar = this.f44434g;
        if (aVar != null) {
            aVar.onNotifyEvent(i, bundle);
        }
    }

    @Override // com.tencent.liteav.renderer.AbstractC12930g
    /* renamed from: a */
    public void mo27863a(SurfaceTexture surfaceTexture) {
        m28401c(surfaceTexture);
    }

    @Override // com.tencent.liteav.renderer.AbstractC12930g
    /* renamed from: b */
    public void mo27862b(SurfaceTexture surfaceTexture) {
        try {
            TXCLog.m29913w("TXCRenderAndDec", "play:stop decode when surface texture release");
            if (this.f44430c != null) {
                this.f44430c.m27611c();
            }
            if (this.f44448u != null) {
                this.f44448u.mo28376a(surfaceTexture);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.tencent.liteav.basic.p360b.AbstractC12405b
    /* renamed from: s */
    public long mo28382s() {
        try {
            if (this.f44433f != null) {
                return this.f44433f.m30471b();
            }
            return 0L;
        } catch (Exception e) {
            e.printStackTrace();
            return 0L;
        }
    }

    @Override // com.tencent.liteav.basic.p360b.AbstractC12405b
    /* renamed from: t */
    public long mo28381t() {
        try {
            if (this.f44433f != null) {
                return this.f44433f.m30468c();
            }
            return 0L;
        } catch (Exception e) {
            e.printStackTrace();
            return 0L;
        }
    }

    @Override // com.tencent.liteav.basic.p360b.AbstractC12405b
    /* renamed from: b */
    public void mo28405b(C12455b bVar) {
        try {
            if (this.f44430c != null) {
                this.f44430c.m27618a(bVar);
            } else if (this.f44432e != null) {
                this.f44432e.m30174a(bVar.pts);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.tencent.liteav.basic.p360b.AbstractC12405b
    /* renamed from: c */
    public void mo28400c(C12455b bVar) {
        Bundle bundle = new Bundle();
        bundle.putByteArray(TXLiveConstants.EVT_GET_MSG, bVar.nalData);
        onNotifyEvent(TXLiveConstants.PLAY_EVT_GET_MESSAGE, bundle);
    }

    @Override // com.tencent.liteav.basic.p360b.AbstractC12405b
    /* renamed from: u */
    public int mo28380u() {
        try {
            if (this.f44430c != null) {
                return this.f44430c.m27610d();
            }
            return 0;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    @Override // com.tencent.liteav.videodecoder.AbstractC12989d
    /* renamed from: a */
    public void mo27590a(SurfaceTexture surfaceTexture, int i, int i2, long j, long j2) {
        TextureView$SurfaceTextureListenerC12927f fVar = this.f44431d;
        if (fVar != null) {
            fVar.m27892a(surfaceTexture, i, i2);
            AbstractC12786a aVar = this.f44448u;
            if (aVar != null) {
                aVar.mo28377a(j);
            }
            C12399a aVar2 = this.f44432e;
            if (aVar2 != null) {
                aVar2.m30174a(j);
            }
        }
    }

    @Override // com.tencent.liteav.videodecoder.AbstractC12989d
    /* renamed from: a */
    public void mo27591a(long j, int i, int i2, long j2, long j3) {
        TextureView$SurfaceTextureListenerC12927f fVar;
        boolean z = false;
        if (!(this.f44439l == null || this.f44438k == null)) {
            synchronized (this) {
                byte[] bArr = this.f44438k;
                this.f44438k = null;
                if (!(this.f44439l == null || bArr == null || this.f44430c == null)) {
                    if (bArr.length <= ((i * i2) * 3) / 2) {
                        this.f44430c.m27615a(bArr, j, bArr.length);
                        this.f44439l.onVideoRawDataAvailable(bArr, i, i2, (int) j2);
                        z = true;
                    } else {
                        TXCLog.m29916e("TXCRenderAndDec", "raw data buffer length is too large");
                    }
                }
            }
        }
        if (!z) {
            if (j > 0 && (fVar = this.f44431d) != null) {
                fVar.mo27894a(j, i, i2);
            }
            C12399a aVar = this.f44432e;
            if (aVar != null) {
                aVar.m30174a(j2);
            }
        }
    }

    @Override // com.tencent.liteav.videodecoder.AbstractC12989d
    /* renamed from: a */
    public void mo27592a(int i, int i2) {
        TextureView$SurfaceTextureListenerC12927f fVar = this.f44431d;
        if (fVar != null) {
            fVar.m27883b(i, i2);
        }
        Bundle bundle = new Bundle();
        bundle.putCharSequence("EVT_MSG", "分辨率改变");
        bundle.putInt("EVT_PARAM1", i);
        bundle.putInt("EVT_PARAM2", i2);
        bundle.putLong("EVT_TIME", TXCTimeUtil.getTimeTick());
        onNotifyEvent(TXLiveConstants.PLAY_EVT_CHANGE_RESOLUTION, bundle);
    }

    @Override // com.tencent.liteav.audio.AbstractC12334c
    public void onPlayAudioInfoChanged(C12454a aVar, C12454a aVar2) {
        AbstractC12786a aVar3 = this.f44448u;
        if (aVar3 != null) {
            aVar3.mo28375a(aVar2);
        }
        if (aVar != null && aVar2 != null) {
            this.f44442o = aVar.sampleRate + C16737c.f52602r + aVar.channelsPerSample + " | " + aVar2.sampleRate + C16737c.f52602r + aVar2.channelsPerSample;
        }
    }

    @Override // com.tencent.liteav.audio.AbstractC12334c
    public void onPlayPcmData(byte[] bArr, long j) {
        AbstractC12786a aVar = this.f44448u;
        if (aVar != null) {
            aVar.mo28373a(bArr, j);
        }
    }

    @Override // com.tencent.liteav.audio.AbstractC12334c
    public void onPlayJitterStateNotify(int i) {
        if (i == TXEAudioDef.TXE_AUDIO_JITTER_STATE_LOADING) {
            C12399a aVar = this.f44432e;
            if (aVar != null && !this.f44435h) {
                aVar.m30166a(true);
            }
            m28419a(TXLiveConstants.PLAY_EVT_PLAY_LOADING, "视频缓冲中...");
        } else if (i == TXEAudioDef.TXE_AUDIO_JITTER_STATE_FIRST_LAODING) {
            m28419a(TXLiveConstants.PLAY_EVT_PLAY_LOADING, "视频缓冲中...");
        } else if (i == TXEAudioDef.TXE_AUDIO_JITTER_STATE_PLAYING) {
            C12399a aVar2 = this.f44432e;
            if (aVar2 != null) {
                aVar2.m30166a(false);
            }
            m28419a(TXLiveConstants.PLAY_EVT_PLAY_BEGIN, "视频播放开始");
        } else if (i == TXEAudioDef.TXE_AUDIO_JITTER_STATE_FIRST_PLAY) {
            C12399a aVar3 = this.f44432e;
            if (aVar3 != null) {
                aVar3.m30166a(false);
            }
            if (this.f44441n) {
                m28419a(TXLiveConstants.PLAY_EVT_PLAY_BEGIN, "视频播放开始");
                this.f44441n = false;
            }
        }
    }
}

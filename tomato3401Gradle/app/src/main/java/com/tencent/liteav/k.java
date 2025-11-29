package com.tencent.liteav;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.util.Log;
import com.tencent.avroom.TXCAVRoomConstants;
import com.tencent.liteav.audio.TXEAudioDef;
import com.tencent.liteav.audio.c;
import com.tencent.liteav.audio.impl.Play.TXAudioJitterBufferReportInfo;
import com.tencent.liteav.basic.b.b;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.util.TXCTimeUtil;
import com.tencent.liteav.renderer.f;
import com.tencent.liteav.renderer.g;
import com.tencent.liteav.videodecoder.d;
import com.tencent.rtmp.TXLiveConstants;
import com.tencent.smtt.sdk.TbsReaderView;
import java.nio.ByteBuffer;

/* compiled from: TXCRenderAndDec.java */
/* loaded from: classes3.dex */
public class k extends com.tencent.liteav.basic.module.a implements c, b, com.tencent.liteav.basic.d.a, g, d {

    /* renamed from: a  reason: collision with root package name */
    private Context f1231a;
    private int m;
    private String o;

    /* renamed from: b  reason: collision with root package name */
    private i f1232b = null;
    private com.tencent.liteav.videodecoder.b c = null;
    private f d = null;
    private com.tencent.liteav.basic.b.a e = null;
    private com.tencent.liteav.audio.a f = null;
    private com.tencent.liteav.basic.d.a g = null;
    private boolean h = false;
    private int i = 0;
    private long j = 0;
    private byte[] k = null;
    private t l = null;
    private boolean n = false;
    private final float p = com.tencent.liteav.basic.a.a.o;
    private final float q = com.tencent.liteav.basic.a.a.p;
    private final float r = com.tencent.liteav.basic.a.a.q;
    private final float s = 0.3f;
    private boolean t = false;
    private a u = null;

    /* compiled from: TXCRenderAndDec.java */
    /* loaded from: classes3.dex */
    public interface a {
        void a(long j);

        void a(SurfaceTexture surfaceTexture);

        void a(com.tencent.liteav.basic.g.a aVar);

        void a(byte[] bArr, long j);
    }

    @Override // com.tencent.liteav.audio.c
    public void onPlayError(int i, String str) {
    }

    public k(Context context, int i) {
        this.f1231a = null;
        this.f1231a = context;
        this.m = i;
        com.tencent.liteav.basic.f.b.a().a(this.f1231a);
    }

    public void a(f fVar) {
        i iVar;
        this.d = fVar;
        f fVar2 = this.d;
        if (!(fVar2 == null || this.g == null)) {
            fVar2.a((com.tencent.liteav.basic.d.a) this);
        }
        f fVar3 = this.d;
        if (fVar3 != null && (iVar = this.f1232b) != null) {
            fVar3.a(iVar.d);
        }
    }

    public void a(com.tencent.liteav.basic.d.a aVar) {
        this.g = aVar;
    }

    public void a(i iVar) {
        this.f1232b = iVar;
        v();
    }

    public void a(long j) {
        this.j = j;
    }

    @Override // com.tencent.liteav.basic.module.a
    public void setID(String str) {
        super.setID(str);
        f fVar = this.d;
        if (fVar != null) {
            fVar.setID(getID());
        }
    }

    public boolean b() {
        return this.t;
    }

    public void a(boolean z) {
        this.t = z;
    }

    public void a(a aVar) {
        this.u = aVar;
    }

    public void b(boolean z) {
        this.h = z;
        this.n = true;
        f fVar = this.d;
        if (fVar != null) {
            fVar.a((g) this);
            this.d.i();
            this.d.setID(getID());
        }
        this.c = new com.tencent.liteav.videodecoder.b();
        this.c.a(this.j);
        this.c.a((d) this);
        this.c.a((com.tencent.liteav.basic.d.a) this);
        this.f = new com.tencent.liteav.audio.a();
        this.f.a(this);
        d(this.h);
        this.f.a(this.i);
        this.f.a(this.f1231a);
        this.e = new com.tencent.liteav.basic.b.a();
        this.e.a(this);
        this.e.a();
        a();
        v();
    }

    public void c() {
        this.h = false;
        this.i = 0;
        com.tencent.liteav.videodecoder.b bVar = this.c;
        if (bVar != null) {
            bVar.a((d) null);
            this.c.a((com.tencent.liteav.basic.d.a) null);
            this.c.c();
        }
        com.tencent.liteav.audio.a aVar = this.f;
        if (aVar != null) {
            aVar.a((c) null);
            this.f.a();
        }
        com.tencent.liteav.basic.b.a aVar2 = this.e;
        if (aVar2 != null) {
            aVar2.a((b) null);
            this.e.b();
        }
        f fVar = this.d;
        if (fVar != null) {
            fVar.j();
            this.d.a((g) null);
        }
    }

    public void a(com.tencent.liteav.basic.g.a aVar) {
        com.tencent.liteav.audio.a aVar2 = this.f;
        if (aVar2 != null) {
            aVar2.a(aVar);
        } else {
            TXCLog.w("TXCRenderAndDec", "decAudio fail which audio play hasn't been created!");
        }
    }

    public void a(com.tencent.liteav.basic.g.b bVar) {
        try {
            if (this.e != null) {
                this.e.a(bVar);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void a(int i) {
        f fVar = this.d;
        if (fVar != null) {
            fVar.b(i);
        }
    }

    public void b(int i) {
        f fVar = this.d;
        if (fVar != null) {
            fVar.c(i);
        }
    }

    public void c(boolean z) {
        com.tencent.liteav.audio.a aVar = this.f;
        if (aVar != null) {
            aVar.d(z);
        }
    }

    public void c(int i) {
        this.i = i;
        com.tencent.liteav.audio.a aVar = this.f;
        if (aVar != null) {
            aVar.a(this.i);
        }
    }

    public static void a(Context context, int i) {
        com.tencent.liteav.audio.a.a(context, i);
    }

    public long d() {
        com.tencent.liteav.audio.a aVar = this.f;
        if (aVar != null) {
            return aVar.b();
        }
        return 0L;
    }

    public long e() {
        com.tencent.liteav.basic.b.a aVar = this.e;
        if (aVar != null) {
            return aVar.d();
        }
        return 0L;
    }

    public long f() {
        com.tencent.liteav.basic.b.a aVar = this.e;
        if (aVar != null) {
            return aVar.e();
        }
        return 0L;
    }

    public int g() {
        com.tencent.liteav.videodecoder.b bVar = this.c;
        if (bVar != null) {
            return bVar.d();
        }
        return 0;
    }

    public long h() {
        com.tencent.liteav.audio.a aVar;
        if (this.e == null || (aVar = this.f) == null) {
            return 0L;
        }
        return aVar.c() - this.e.f();
    }

    public int i() {
        com.tencent.liteav.audio.a aVar = this.f;
        if (aVar != null) {
            return aVar.d();
        }
        return 0;
    }

    public long j() {
        com.tencent.liteav.audio.a aVar = this.f;
        if (aVar == null || this.e == null) {
            return 0L;
        }
        return aVar.e() - this.e.g();
    }

    public float k() {
        com.tencent.liteav.audio.a aVar = this.f;
        if (aVar != null) {
            return aVar.f();
        }
        return 0.0f;
    }

    public int l() {
        com.tencent.liteav.basic.b.a aVar = this.e;
        if (aVar != null) {
            return aVar.h();
        }
        return 0;
    }

    public String m() {
        int i;
        com.tencent.liteav.audio.a aVar = this.f;
        if (aVar != null) {
            i = aVar.h();
        } else {
            i = TXEAudioDef.TXE_AEC_NONE;
        }
        return i + " | " + this.o;
    }

    public void n() {
        TXAudioJitterBufferReportInfo i;
        com.tencent.liteav.audio.a aVar = this.f;
        long j = 0;
        if (!(aVar == null || (i = aVar.i()) == null)) {
            int i2 = i.mLoadCnt;
            long j2 = i2 == 0 ? 0L : i.mLoadTime / i2;
            long j3 = i.mTimeTotalCacheTimeCnt;
            long j4 = j3 == 0 ? 0L : i.mTimeTotalCacheTime / j3;
            int i3 = i.mTimeTotalJittCnt;
            int i4 = i3 == 0 ? 0 : i.mTimeTotalJitt / i3;
            setStatusValue(2001, Long.valueOf(j2));
            setStatusValue(2002, Long.valueOf(i.mLoadCnt));
            setStatusValue(2003, Long.valueOf(i.mLoadMaxTime));
            setStatusValue(2004, Long.valueOf(i.mSpeedCnt));
            setStatusValue(TXLiveConstants.PLAY_EVT_PLAY_PROGRESS, Long.valueOf(i.mNoDataCnt));
            setStatusValue(TXLiveConstants.PLAY_EVT_PLAY_LOADING, Long.valueOf(i.mAvgCacheTime));
            setStatusValue(TXLiveConstants.PLAY_EVT_START_VIDEO_DECODER, Long.valueOf(i.mIsRealTime));
            setStatusValue(TXLiveConstants.PLAY_EVT_GET_PLAYINFO_SUCC, Long.valueOf(j4));
            setStatusValue(TXLiveConstants.PLAY_EVT_CHANGE_ROTATION, Long.valueOf(i4));
            setStatusValue(TXLiveConstants.PLAY_EVT_VOD_LOADING_END, Long.valueOf(i.mTimeDropCnt));
        }
        if (this.e != null) {
            setStatusValue(TXLiveConstants.PLAY_EVT_PLAY_END, Long.valueOf(f()));
            setStatusValue(6007, Long.valueOf(this.e.k()));
            setStatusValue(6008, Long.valueOf(this.e.j()));
            setStatusValue(6009, Long.valueOf(this.e.i()));
        }
        com.tencent.liteav.videodecoder.b bVar = this.c;
        if (bVar != null) {
            if (bVar.a()) {
                j = 1;
            }
            setStatusValue(TbsReaderView.ReaderCallback.SHOW_BAR, Long.valueOf(j));
        }
    }

    public com.tencent.liteav.basic.b.a o() {
        return this.e;
    }

    public com.tencent.liteav.audio.a p() {
        return this.f;
    }

    public f q() {
        return this.d;
    }

    public boolean a(byte[] bArr) {
        synchronized (this) {
            this.k = bArr;
        }
        return true;
    }

    public void a(t tVar) {
        synchronized (this) {
            this.l = tVar;
        }
    }

    private void c(SurfaceTexture surfaceTexture) {
        com.tencent.liteav.videodecoder.b bVar = this.c;
        if (bVar != null) {
            bVar.c();
            bVar.a(this.f1232b.i);
            if (surfaceTexture != null) {
                bVar.a(surfaceTexture, (ByteBuffer) null, (ByteBuffer) null, !this.h);
                bVar.b();
            }
        }
    }

    private void a() {
        f fVar = this.d;
        c(fVar != null ? fVar.a() : null);
    }

    private void v() {
        d(this.h);
        com.tencent.liteav.audio.a aVar = this.f;
        if (aVar != null) {
            aVar.a(this.f1232b.f1199a);
            this.f.a(this.f1232b.g);
            this.f.c(this.f1232b.c);
            this.f.b(this.f1232b.f1200b);
            setStatusValue(TXLiveConstants.PLAY_EVT_GET_MESSAGE, Long.valueOf(this.f1232b.c * 1000.0f));
            setStatusValue(TXLiveConstants.PLAY_EVT_VOD_PLAY_PREPARED, Long.valueOf(this.f1232b.f1200b * 1000.0f));
            setStatusValue(TXLiveConstants.PLAY_EVT_STREAM_SWITCH_SUCC, 0L);
        }
        com.tencent.liteav.basic.b.a aVar2 = this.e;
        if (aVar2 != null) {
            aVar2.a(this.f1232b.c);
        }
        com.tencent.liteav.videodecoder.b bVar = this.c;
        if (bVar != null && bVar.a()) {
            i iVar = this.f1232b;
            if (iVar.c < 0.3f && iVar.f1200b < 0.3f) {
                iVar.i = false;
                this.c.c();
                a();
            }
        }
        f fVar = this.d;
        if (fVar != null) {
            fVar.a(this.f1232b.d);
        }
    }

    private void d(boolean z) {
        if (z) {
            i iVar = this.f1232b;
            float f = iVar.f1199a;
            float f2 = iVar.c;
            float f3 = iVar.f1200b;
            float f4 = this.q;
            if (f2 > f4) {
                f2 = f4;
            }
            float f5 = this.r;
            if (f3 > f5) {
                f3 = f5;
            }
            if (f2 >= f3) {
                f2 = this.q;
                f3 = this.r;
            }
            i iVar2 = this.f1232b;
            iVar2.g = true;
            iVar2.f1199a = f2;
            iVar2.c = f2;
            iVar2.f1200b = f3;
            com.tencent.liteav.audio.a aVar = this.f;
            if (aVar != null) {
                aVar.a(true, this.f1231a);
                this.f.c(true);
            }
        } else {
            TXCLog.e("TXCRenderAndDec", "setupRealTimePlayParams current cache time : min-cache[" + this.f1232b.c + "], max-cache[" + this.f1232b.f1200b + "], org-cache[" + this.f1232b.f1199a + "]");
            com.tencent.liteav.audio.a aVar2 = this.f;
            if (aVar2 != null) {
                i iVar3 = this.f1232b;
                if (iVar3 == null || !iVar3.h) {
                    this.f.a(false, this.f1231a);
                } else {
                    aVar2.a(true, this.f1231a);
                }
                this.f.c(false);
            }
            i iVar4 = this.f1232b;
            float f6 = iVar4.f1199a;
            if (f6 > iVar4.f1200b || f6 < iVar4.c) {
                i iVar5 = this.f1232b;
                iVar5.f1199a = iVar5.f1200b;
            }
        }
        com.tencent.liteav.basic.b.a aVar3 = this.e;
        if (aVar3 != null) {
            aVar3.b(z);
        }
    }

    private void a(int i, String str) {
        com.tencent.liteav.basic.d.a aVar = this.g;
        if (aVar != null) {
            Bundle bundle = new Bundle();
            Log.i("TXCRenderAndDec", "TXCRenderAndDec notifyEvent: mUserID  " + this.j);
            bundle.putLong(TXCAVRoomConstants.EVT_USERID, this.j);
            bundle.putInt(TXCAVRoomConstants.EVT_ID, i);
            bundle.putLong("EVT_TIME", TXCTimeUtil.getTimeTick());
            if (str != null) {
                bundle.putCharSequence("EVT_MSG", str);
            }
            aVar.onNotifyEvent(i, bundle);
        }
    }

    private void w() {
        com.tencent.liteav.videodecoder.b bVar = this.c;
        if (bVar != null) {
            TXCLog.w("TXCRenderAndDec", "switch to soft decoder when hw error");
            bVar.c();
            this.f1232b.i = false;
            d(this.h);
            a();
        }
    }

    public void r() {
        com.tencent.liteav.videodecoder.b bVar = this.c;
        if (bVar != null && bVar.e()) {
            bVar.b(true);
        }
    }

    @Override // com.tencent.liteav.basic.d.a
    public void onNotifyEvent(int i, Bundle bundle) {
        if (i == 2106) {
            w();
        } else if (i == 2003 && this.n) {
            a(2004, "视频播放开始");
            this.n = false;
        }
        com.tencent.liteav.basic.d.a aVar = this.g;
        if (aVar != null) {
            aVar.onNotifyEvent(i, bundle);
        }
    }

    @Override // com.tencent.liteav.renderer.g
    public void a(SurfaceTexture surfaceTexture) {
        c(surfaceTexture);
    }

    @Override // com.tencent.liteav.renderer.g
    public void b(SurfaceTexture surfaceTexture) {
        try {
            TXCLog.w("TXCRenderAndDec", "play:stop decode when surface texture release");
            if (this.c != null) {
                this.c.c();
            }
            if (this.u != null) {
                this.u.a(surfaceTexture);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.tencent.liteav.basic.b.b
    public long s() {
        try {
            if (this.f != null) {
                return this.f.b();
            }
            return 0L;
        } catch (Exception e) {
            e.printStackTrace();
            return 0L;
        }
    }

    @Override // com.tencent.liteav.basic.b.b
    public long t() {
        try {
            if (this.f != null) {
                return this.f.c();
            }
            return 0L;
        } catch (Exception e) {
            e.printStackTrace();
            return 0L;
        }
    }

    @Override // com.tencent.liteav.basic.b.b
    public void b(com.tencent.liteav.basic.g.b bVar) {
        try {
            if (this.c != null) {
                this.c.a(bVar);
            } else if (this.e != null) {
                this.e.a(bVar.pts);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.tencent.liteav.basic.b.b
    public void c(com.tencent.liteav.basic.g.b bVar) {
        Bundle bundle = new Bundle();
        bundle.putByteArray(TXLiveConstants.EVT_GET_MSG, bVar.nalData);
        onNotifyEvent(TXLiveConstants.PLAY_EVT_GET_MESSAGE, bundle);
    }

    @Override // com.tencent.liteav.basic.b.b
    public int u() {
        try {
            if (this.c != null) {
                return this.c.d();
            }
            return 0;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    @Override // com.tencent.liteav.videodecoder.d
    public void a(SurfaceTexture surfaceTexture, int i, int i2, long j, long j2) {
        f fVar = this.d;
        if (fVar != null) {
            fVar.a(surfaceTexture, i, i2);
            a aVar = this.u;
            if (aVar != null) {
                aVar.a(j);
            }
            com.tencent.liteav.basic.b.a aVar2 = this.e;
            if (aVar2 != null) {
                aVar2.a(j);
            }
        }
    }

    @Override // com.tencent.liteav.videodecoder.d
    public void a(long j, int i, int i2, long j2, long j3) {
        f fVar;
        boolean z = false;
        if (!(this.l == null || this.k == null)) {
            synchronized (this) {
                byte[] bArr = this.k;
                this.k = null;
                if (!(this.l == null || bArr == null || this.c == null)) {
                    if (bArr.length <= ((i * i2) * 3) / 2) {
                        this.c.a(bArr, j, bArr.length);
                        this.l.onVideoRawDataAvailable(bArr, i, i2, (int) j2);
                        z = true;
                    } else {
                        TXCLog.e("TXCRenderAndDec", "raw data buffer length is too large");
                    }
                }
            }
        }
        if (!z) {
            if (j > 0 && (fVar = this.d) != null) {
                fVar.a(j, i, i2);
            }
            com.tencent.liteav.basic.b.a aVar = this.e;
            if (aVar != null) {
                aVar.a(j2);
            }
        }
    }

    @Override // com.tencent.liteav.videodecoder.d
    public void a(int i, int i2) {
        f fVar = this.d;
        if (fVar != null) {
            fVar.b(i, i2);
        }
        Bundle bundle = new Bundle();
        bundle.putCharSequence("EVT_MSG", "分辨率改变");
        bundle.putInt("EVT_PARAM1", i);
        bundle.putInt("EVT_PARAM2", i2);
        bundle.putLong("EVT_TIME", TXCTimeUtil.getTimeTick());
        onNotifyEvent(TXLiveConstants.PLAY_EVT_CHANGE_RESOLUTION, bundle);
    }

    @Override // com.tencent.liteav.audio.c
    public void onPlayAudioInfoChanged(com.tencent.liteav.basic.g.a aVar, com.tencent.liteav.basic.g.a aVar2) {
        a aVar3 = this.u;
        if (aVar3 != null) {
            aVar3.a(aVar2);
        }
        if (aVar != null && aVar2 != null) {
            this.o = aVar.sampleRate + "," + aVar.channelsPerSample + " | " + aVar2.sampleRate + "," + aVar2.channelsPerSample;
        }
    }

    @Override // com.tencent.liteav.audio.c
    public void onPlayPcmData(byte[] bArr, long j) {
        a aVar = this.u;
        if (aVar != null) {
            aVar.a(bArr, j);
        }
    }

    @Override // com.tencent.liteav.audio.c
    public void onPlayJitterStateNotify(int i) {
        if (i == TXEAudioDef.TXE_AUDIO_JITTER_STATE_LOADING) {
            com.tencent.liteav.basic.b.a aVar = this.e;
            if (aVar != null && !this.h) {
                aVar.a(true);
            }
            a(TXLiveConstants.PLAY_EVT_PLAY_LOADING, "视频缓冲中...");
        } else if (i == TXEAudioDef.TXE_AUDIO_JITTER_STATE_FIRST_LAODING) {
            a(TXLiveConstants.PLAY_EVT_PLAY_LOADING, "视频缓冲中...");
        } else if (i == TXEAudioDef.TXE_AUDIO_JITTER_STATE_PLAYING) {
            com.tencent.liteav.basic.b.a aVar2 = this.e;
            if (aVar2 != null) {
                aVar2.a(false);
            }
            a(2004, "视频播放开始");
        } else if (i == TXEAudioDef.TXE_AUDIO_JITTER_STATE_FIRST_PLAY) {
            com.tencent.liteav.basic.b.a aVar3 = this.e;
            if (aVar3 != null) {
                aVar3.a(false);
            }
            if (this.n) {
                a(2004, "视频播放开始");
                this.n = false;
            }
        }
    }
}

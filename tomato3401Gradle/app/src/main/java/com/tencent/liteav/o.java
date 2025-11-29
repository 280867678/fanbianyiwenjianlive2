package com.tencent.liteav;

import android.content.Context;
import android.os.Bundle;
import android.view.Surface;
import android.view.TextureView;
import com.tencent.avroom.TXCAVRoomConstants;
import com.tencent.ijk.media.player.IjkBitrateItem;
import com.tencent.ijk.media.player.MediaInfo;
import com.tencent.liteav.basic.d.a;
import com.tencent.liteav.basic.datareport.TXCDRApi;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.util.TXCTimeUtil;
import com.tencent.liteav.basic.util.b;
import com.tencent.liteav.txcvodplayer.TXCVodVideoView;
import com.tencent.liteav.txcvodplayer.TextureRenderView;
import com.tencent.liteav.txcvodplayer.c;
import com.tencent.liteav.txcvodplayer.d;
import com.tencent.rtmp.TXBitrateItem;
import com.tencent.rtmp.TXLiveConstants;
import com.tencent.rtmp.TXVodPlayer;
import com.tencent.rtmp.ui.TXCloudVideoView;
import com.zzz.ipfssdk.callback.exception.CodeState;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: TXCVodPlayer.java */
/* loaded from: classes3.dex */
public class o extends s {

    /* renamed from: a  reason: collision with root package name */
    protected boolean f1374a;
    private TXCVodVideoView f;
    private c g;
    private boolean i;
    private Surface m;
    private n h = null;
    private boolean j = true;
    private boolean k = true;
    private float l = 1.0f;
    private d n = new d() { // from class: com.tencent.liteav.o.1
        @Override // com.tencent.liteav.txcvodplayer.d
        public void a(int i, Bundle bundle) {
            a aVar;
            String str;
            Bundle bundle2 = new Bundle(bundle);
            int i2 = TXLiveConstants.PLAY_EVT_PLAY_END;
            if (i != 2008) {
                int i3 = 0;
                switch (i) {
                    case -3005:
                        i2 = TXLiveConstants.PLAY_ERR_HEVC_DECODE_FAIL;
                        if (!o.this.i) {
                            o.this.g.a(false);
                            break;
                        }
                        break;
                    case -3004:
                        i2 = TXLiveConstants.PLAY_ERR_HLS_KEY;
                        break;
                    case -3003:
                        i2 = TXLiveConstants.PLAY_ERR_FILE_NOT_FOUND;
                        break;
                    case -3002:
                    case -3001:
                        i2 = TXLiveConstants.PLAY_ERR_NET_DISCONNECT;
                        break;
                    default:
                        switch (i) {
                            case 3000:
                                i2 = TXLiveConstants.PLAY_EVT_VOD_PLAY_PREPARED;
                                o.this.h.d();
                                break;
                            case 3001:
                                i2 = 2004;
                                o.this.h.d();
                                break;
                            case 3002:
                                break;
                            case 3003:
                                i2 = TXLiveConstants.PLAY_EVT_PLAY_LOADING;
                                o.this.h.i();
                                break;
                            case 3004:
                                o.this.h.c();
                                o oVar = o.this;
                                if (oVar.f1374a) {
                                    oVar.f.b();
                                    TXCLog.d(TXVodPlayer.TAG, "loop play");
                                    return;
                                }
                                break;
                            case 3005:
                                i2 = TXLiveConstants.PLAY_EVT_CHANGE_RESOLUTION;
                                break;
                            case CodeState.CODES.CODE_QUERY_RESOURCE_P2P_DISABLE /* 3006 */:
                                i2 = TXLiveConstants.PLAY_WARNING_RECONNECT;
                                break;
                            case CodeState.CODES.CODE_QUERY_RESOURCE_PARAM_ERROR /* 3007 */:
                                i2 = TXLiveConstants.PLAY_EVT_PLAY_PROGRESS;
                                o.this.h.a(bundle.getInt(TXLiveConstants.EVT_PLAY_DURATION, 0));
                                break;
                            case CodeState.CODES.CODE_QUERY_RESOURCE_NORMAL /* 3008 */:
                                if (!o.this.i) {
                                    int i4 = 1;
                                    o.this.i = true;
                                    o.this.h.e();
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putInt(TXCAVRoomConstants.EVT_ID, TXLiveConstants.PLAY_EVT_START_VIDEO_DECODER);
                                    bundle3.putLong("EVT_TIME", TXCTimeUtil.getTimeTick());
                                    MediaInfo mediaInfo = o.this.f.getMediaInfo();
                                    if (!(mediaInfo == null || (str = mediaInfo.mVideoDecoderImpl) == null || !str.contains("hevc"))) {
                                        i3 = 1;
                                    }
                                    String str2 = "启动硬解";
                                    if (o.this.f.getPlayerType() == 0) {
                                        if (i3 == 0) {
                                            if (!o.this.g.a()) {
                                                str2 = "启动软解";
                                            }
                                            bundle3.putCharSequence("description", str2);
                                        } else {
                                            bundle3.putCharSequence("description", o.this.g.a() ? "启动硬解265" : "启动软解265");
                                        }
                                        if (!o.this.g.a()) {
                                            i4 = 2;
                                        }
                                        bundle3.putInt("EVT_PARAM1", i4);
                                        bundle3.putInt("hevc", i3);
                                    } else {
                                        bundle3.putCharSequence("description", str2);
                                        bundle3.putInt("EVT_PARAM1", 2);
                                    }
                                    a(TXLiveConstants.PLAY_EVT_START_VIDEO_DECODER, bundle3);
                                    i2 = 2003;
                                    break;
                                } else {
                                    return;
                                }
                            case CodeState.CODES.CODE_QUERY_RESOURCE_HTTP_REQUEST_ERR /* 3009 */:
                                i2 = TXLiveConstants.PLAY_EVT_CHANGE_ROTATION;
                                bundle2.putInt("EVT_PARAM1", o.this.f.getMetaRotationDegree());
                                break;
                            case CodeState.CODES.CODE_QUERY_RESOURCE_NO_HANDLER /* 3010 */:
                                i2 = TXLiveConstants.PLAY_WARNING_HW_ACCELERATION_FAIL;
                                if (!o.this.i) {
                                    o.this.g.a(false);
                                    break;
                                }
                                break;
                            default:
                                switch (i) {
                                    case CodeState.CODES.CODE_QUERY_RESOURCE_UNEXPECTED_CODE_ERR /* 3012 */:
                                        o.this.h.f();
                                        return;
                                    case CodeState.CODES.CODE_QUERY_RESOURCE_ILLEGAL_MALFORMED_URL_ERR /* 3013 */:
                                        o.this.h.h();
                                        return;
                                    case CodeState.CODES.CODE_QUERY_DATA_BROKEN /* 3014 */:
                                        o.this.h.g();
                                        return;
                                    case 3015:
                                        return;
                                    case 3016:
                                        i2 = TXLiveConstants.PLAY_EVT_VOD_LOADING_END;
                                        break;
                                    default:
                                        TXCLog.d(TXVodPlayer.TAG, "miss match event " + i);
                                        return;
                                }
                        }
                }
            } else {
                i2 = TXLiveConstants.PLAY_EVT_START_VIDEO_DECODER;
            }
            bundle2.putString("EVT_MSG", bundle.getString("description", ""));
            WeakReference<a> weakReference = o.this.e;
            if (weakReference != null && (aVar = weakReference.get()) != null) {
                aVar.onNotifyEvent(i2, bundle2);
            }
        }

        @Override // com.tencent.liteav.txcvodplayer.d
        public void a(Bundle bundle) {
            a aVar;
            Bundle bundle2 = new Bundle();
            int[] a2 = b.a();
            bundle2.putCharSequence("CPU_USAGE", (Integer.valueOf(a2[0]).intValue() / 10) + "/" + (Integer.valueOf(a2[1]).intValue() / 10) + "%");
            bundle2.putInt("VIDEO_FPS", (int) bundle.getFloat("fps"));
            bundle2.putInt("NET_SPEED", ((int) bundle.getLong("tcpSpeed")) / 1000);
            bundle2.putInt("CODEC_CACHE", ((int) bundle.getLong("cachedBytes")) / 1000);
            bundle2.putInt("VIDEO_WIDTH", o.this.f.getVideoWidth());
            bundle2.putInt("VIDEO_HEIGHT", o.this.f.getVideoHeight());
            bundle2.putString("SERVER_IP", o.this.f.getServerIp());
            WeakReference<a> weakReference = o.this.e;
            if (weakReference != null && (aVar = weakReference.get()) != null) {
                aVar.onNotifyEvent(15001, bundle2);
            }
        }
    };

    @Override // com.tencent.liteav.s
    public int c(int i) {
        return 0;
    }

    @Override // com.tencent.liteav.s
    public int e() {
        return 0;
    }

    public o(Context context) {
        super(context);
        this.f = new TXCVodVideoView(context);
        this.f.setListener(this.n);
        com.tencent.liteav.audio.impl.a.a().a(context);
    }

    @Override // com.tencent.liteav.s
    public void a(i iVar) {
        super.a(iVar);
        if (this.g == null) {
            this.g = new c();
        }
        this.g.a(this.f1424b.e);
        this.g.b(this.f1424b.f);
        this.g.c(this.f1424b.q);
        this.g.a(this.f1424b.i);
        this.g.a(this.f1424b.m);
        this.g.a(this.f1424b.n);
        this.g.b(this.f1424b.o);
        this.g.a(this.f1424b.p);
        this.g.b(this.f1424b.r);
        this.g.c(this.f1424b.t);
        this.g.b(this.f1424b.u);
        this.g.c(this.f1424b.v);
        this.f.setConfig(this.g);
        this.k = iVar.s;
    }

    @Override // com.tencent.liteav.s
    public int a(String str, int i) {
        TXCloudVideoView tXCloudVideoView = this.d;
        if (tXCloudVideoView != null) {
            tXCloudVideoView.setVisibility(0);
            if (this.d.getVideoView() == null) {
                TextureRenderView textureRenderView = new TextureRenderView(this.d.getContext());
                this.d.addVideoView(textureRenderView);
                this.f.setTextureRenderView(textureRenderView);
            }
            this.d.getVideoView().setVisibility(0);
        } else {
            Surface surface = this.m;
            if (surface != null) {
                this.f.setRenderSurface(surface);
            }
        }
        this.h = new n(this.c);
        this.h.a(str);
        this.h.b();
        this.i = false;
        this.f.setPlayerType(this.g.b());
        this.f.setVideoPath(str);
        this.f.setAutoPlay(this.j);
        this.f.setRate(this.l);
        this.f.setAutoRotate(this.k);
        if (this.g != null) {
            this.f.b();
            if (this.g.b() == 1) {
                this.h.b(3);
            } else {
                this.h.b(1);
            }
        } else {
            this.f.b();
            this.h.b(1);
        }
        TXCLog.d(TXVodPlayer.TAG, "startPlay " + str);
        TXCDRApi.txReportDAU(this.c, com.tencent.liteav.basic.datareport.a.bp);
        try {
            if (Class.forName("com.tencent.liteav.demo.play.SuperPlayerView") != null) {
                TXCDRApi.txReportDAU(this.c, com.tencent.liteav.basic.datareport.a.bA);
            }
        } catch (Exception unused) {
        }
        return 0;
    }

    @Override // com.tencent.liteav.s
    public int a(boolean z) {
        this.f.c();
        TXCloudVideoView tXCloudVideoView = this.d;
        if (!(tXCloudVideoView == null || tXCloudVideoView.getVideoView() == null || !z)) {
            this.d.getVideoView().setVisibility(8);
        }
        n nVar = this.h;
        if (nVar == null) {
            return 0;
        }
        nVar.c();
        return 0;
    }

    @Override // com.tencent.liteav.s
    public void a(Surface surface) {
        this.m = surface;
        TXCVodVideoView tXCVodVideoView = this.f;
        if (tXCVodVideoView != null) {
            tXCVodVideoView.setRenderSurface(this.m);
        }
    }

    @Override // com.tencent.liteav.s
    public void a() {
        this.f.d();
    }

    @Override // com.tencent.liteav.s
    public void b() {
        this.f.b();
    }

    @Override // com.tencent.liteav.s
    public void a_(int i) {
        n nVar;
        this.f.a(i * 1000);
        if (this.i && (nVar = this.h) != null) {
            nVar.j();
        }
    }

    public void a(float f) {
        n nVar;
        this.f.a((int) (f * 1000.0f));
        if (this.i && (nVar = this.h) != null) {
            nVar.j();
        }
    }

    public float h() {
        TXCVodVideoView tXCVodVideoView = this.f;
        if (tXCVodVideoView != null) {
            return tXCVodVideoView.getCurrentPosition() / 1000.0f;
        }
        return 0.0f;
    }

    public float i() {
        TXCVodVideoView tXCVodVideoView = this.f;
        if (tXCVodVideoView != null) {
            return tXCVodVideoView.getBufferDuration() / 1000.0f;
        }
        return 0.0f;
    }

    public float j() {
        TXCVodVideoView tXCVodVideoView = this.f;
        if (tXCVodVideoView != null) {
            return tXCVodVideoView.getDuration() / 1000.0f;
        }
        return 0.0f;
    }

    public float k() {
        TXCVodVideoView tXCVodVideoView = this.f;
        if (tXCVodVideoView != null) {
            return tXCVodVideoView.getBufferDuration() / 1000.0f;
        }
        return 0.0f;
    }

    public int l() {
        TXCVodVideoView tXCVodVideoView = this.f;
        if (tXCVodVideoView != null) {
            return tXCVodVideoView.getVideoWidth();
        }
        return 0;
    }

    public int m() {
        TXCVodVideoView tXCVodVideoView = this.f;
        if (tXCVodVideoView != null) {
            return tXCVodVideoView.getVideoHeight();
        }
        return 0;
    }

    @Override // com.tencent.liteav.s
    public void b(boolean z) {
        this.f.setMute(z);
    }

    @Override // com.tencent.liteav.s
    public void a(int i) {
        if (i == 1) {
            this.f.setRenderMode(0);
        } else {
            this.f.setRenderMode(1);
        }
    }

    @Override // com.tencent.liteav.s
    public void b(int i) {
        this.f.setVideoRotationDegree(360 - i);
    }

    @Override // com.tencent.liteav.s
    public void a(TXCloudVideoView tXCloudVideoView) {
        TXCloudVideoView tXCloudVideoView2 = this.d;
        if (tXCloudVideoView != tXCloudVideoView2) {
            if (tXCloudVideoView2 != null) {
                tXCloudVideoView2.removeVideoView();
            }
            if (tXCloudVideoView != 0) {
                tXCloudVideoView.removeVideoView();
            }
        }
        if (tXCloudVideoView != null) {
            tXCloudVideoView.setVisibility(0);
            if (tXCloudVideoView.getVideoView() == null) {
                TextureRenderView textureRenderView = new TextureRenderView(tXCloudVideoView.getContext());
                tXCloudVideoView.addVideoView(textureRenderView);
                this.f.setTextureRenderView(textureRenderView);
            }
            tXCloudVideoView.getVideoView().setVisibility(0);
        }
        super.a(tXCloudVideoView);
    }

    public void a(TextureRenderView textureRenderView) {
        TXCVodVideoView tXCVodVideoView = this.f;
        if (tXCVodVideoView != null) {
            tXCVodVideoView.setRenderView(textureRenderView);
        }
    }

    @Override // com.tencent.liteav.s
    public TextureView d() {
        TXCloudVideoView tXCloudVideoView = this.d;
        if (tXCloudVideoView != null) {
            return tXCloudVideoView.getVideoView();
        }
        return null;
    }

    @Override // com.tencent.liteav.s
    public boolean c() {
        return this.f.e();
    }

    @Override // com.tencent.liteav.s
    public void c(boolean z) {
        this.j = z;
        TXCVodVideoView tXCVodVideoView = this.f;
        if (tXCVodVideoView != null) {
            tXCVodVideoView.setAutoPlay(z);
        }
    }

    @Override // com.tencent.liteav.s
    public void b(float f) {
        n nVar;
        this.l = f;
        TXCVodVideoView tXCVodVideoView = this.f;
        if (tXCVodVideoView != null) {
            tXCVodVideoView.setRate(f);
        }
        if (this.i && (nVar = this.h) != null) {
            nVar.l();
        }
    }

    public void c(float f) {
        TXCVodVideoView tXCVodVideoView = this.f;
        if (tXCVodVideoView != null) {
            tXCVodVideoView.setStartTime(f);
        }
    }

    public int n() {
        TXCVodVideoView tXCVodVideoView = this.f;
        if (tXCVodVideoView != null) {
            return tXCVodVideoView.getBitrateIndex();
        }
        return 0;
    }

    public void e(int i) {
        n nVar;
        TXCVodVideoView tXCVodVideoView = this.f;
        if (tXCVodVideoView != null) {
            tXCVodVideoView.setBitrateIndex(i);
        }
        if (this.i && (nVar = this.h) != null) {
            nVar.k();
        }
    }

    public ArrayList<TXBitrateItem> o() {
        ArrayList<IjkBitrateItem> supportedBitrates;
        ArrayList<TXBitrateItem> arrayList = new ArrayList<>();
        TXCVodVideoView tXCVodVideoView = this.f;
        if (!(tXCVodVideoView == null || (supportedBitrates = tXCVodVideoView.getSupportedBitrates()) == null)) {
            Iterator<IjkBitrateItem> it2 = supportedBitrates.iterator();
            while (it2.hasNext()) {
                IjkBitrateItem next = it2.next();
                TXBitrateItem tXBitrateItem = new TXBitrateItem();
                tXBitrateItem.index = next.index;
                tXBitrateItem.width = next.width;
                tXBitrateItem.height = next.height;
                tXBitrateItem.bitrate = next.bitrate;
                arrayList.add(tXBitrateItem);
            }
        }
        return arrayList;
    }

    public void d(boolean z) {
        this.f1374a = z;
    }

    public void e(boolean z) {
        TextureView d = d();
        if (d != null) {
            d.setScaleX(z ? -1.0f : 1.0f);
        }
        n nVar = this.h;
        if (nVar != null) {
            nVar.a(z);
        }
    }
}

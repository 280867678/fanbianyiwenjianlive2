package com.tencent.liteav;

import android.content.Context;
import android.os.Bundle;
import android.view.Surface;
import android.view.TextureView;
import com.tencent.avroom.TXCAVRoomConstants;
import com.tencent.ijk.media.player.IjkBitrateItem;
import com.tencent.ijk.media.player.MediaInfo;
import com.tencent.liteav.audio.impl.C12351a;
import com.tencent.liteav.basic.datareport.C12415a;
import com.tencent.liteav.basic.datareport.TXCDRApi;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.p362d.AbstractC12414a;
import com.tencent.liteav.basic.util.C12462b;
import com.tencent.liteav.basic.util.TXCTimeUtil;
import com.tencent.liteav.txcvodplayer.AbstractC12983d;
import com.tencent.liteav.txcvodplayer.C12982c;
import com.tencent.liteav.txcvodplayer.TXCVodVideoView;
import com.tencent.liteav.txcvodplayer.TextureRenderView;
import com.tencent.rtmp.TXBitrateItem;
import com.tencent.rtmp.TXLiveConstants;
import com.tencent.rtmp.TXVodPlayer;
import com.tencent.rtmp.p392ui.TXCloudVideoView;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.tencent.liteav.o */
/* loaded from: classes5.dex */
public class C12890o extends AbstractC12933s {

    /* renamed from: a */
    protected boolean f44945a;

    /* renamed from: f */
    private TXCVodVideoView f44946f;

    /* renamed from: g */
    private C12982c f44947g;

    /* renamed from: i */
    private boolean f44949i;

    /* renamed from: m */
    private Surface f44953m;

    /* renamed from: h */
    private C12836n f44948h = null;

    /* renamed from: j */
    private boolean f44950j = true;

    /* renamed from: k */
    private boolean f44951k = true;

    /* renamed from: l */
    private float f44952l = 1.0f;

    /* renamed from: n */
    private AbstractC12983d f44954n = new AbstractC12983d() { // from class: com.tencent.liteav.o.1
        @Override // com.tencent.liteav.txcvodplayer.AbstractC12983d
        /* renamed from: a */
        public void mo27627a(int i, Bundle bundle) {
            AbstractC12414a aVar;
            Bundle bundle2 = new Bundle(bundle);
            int i2 = 2006;
            if (i != 2008) {
                int i3 = 0;
                switch (i) {
                    case -3005:
                        i2 = TXLiveConstants.PLAY_ERR_HEVC_DECODE_FAIL;
                        if (!C12890o.this.f44949i) {
                            C12890o.this.f44947g.m27636a(false);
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
                                C12890o.this.f44948h.m28197d();
                                break;
                            case 3001:
                                i2 = TXLiveConstants.PLAY_EVT_PLAY_BEGIN;
                                C12890o.this.f44948h.m28197d();
                                break;
                            case 3002:
                                break;
                            case 3003:
                                i2 = TXLiveConstants.PLAY_EVT_PLAY_LOADING;
                                C12890o.this.f44948h.m28192i();
                                break;
                            case TXLiveConstants.PUSH_WARNING_SERVER_DISCONNECT /* 3004 */:
                                C12890o.this.f44948h.m28198c();
                                if (C12890o.this.f44945a) {
                                    C12890o.this.f44946f.m27738b();
                                    TXCLog.m29917d(TXVodPlayer.TAG, "loop play");
                                    return;
                                }
                                break;
                            case 3005:
                                i2 = TXLiveConstants.PLAY_EVT_CHANGE_RESOLUTION;
                                break;
                            case 3006:
                                i2 = TXLiveConstants.PLAY_WARNING_RECONNECT;
                                break;
                            case 3007:
                                i2 = TXLiveConstants.PLAY_EVT_PLAY_PROGRESS;
                                C12890o.this.f44948h.m28203a(bundle.getInt(TXLiveConstants.EVT_PLAY_DURATION, 0));
                                break;
                            case 3008:
                                if (!C12890o.this.f44949i) {
                                    int i4 = 1;
                                    C12890o.this.f44949i = true;
                                    C12890o.this.f44948h.m28196e();
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putInt(TXCAVRoomConstants.EVT_ID, TXLiveConstants.PLAY_EVT_START_VIDEO_DECODER);
                                    bundle3.putLong("EVT_TIME", TXCTimeUtil.getTimeTick());
                                    MediaInfo mediaInfo = C12890o.this.f44946f.getMediaInfo();
                                    if (!(mediaInfo == null || mediaInfo.mVideoDecoderImpl == null || !mediaInfo.mVideoDecoderImpl.contains("hevc"))) {
                                        i3 = 1;
                                    }
                                    String str = "启动硬解";
                                    if (C12890o.this.f44946f.getPlayerType() == 0) {
                                        if (i3 == 0) {
                                            if (!C12890o.this.f44947g.m27641a()) {
                                                str = "启动软解";
                                            }
                                            bundle3.putCharSequence("description", str);
                                        } else {
                                            bundle3.putCharSequence("description", C12890o.this.f44947g.m27641a() ? "启动硬解265" : "启动软解265");
                                        }
                                        if (!C12890o.this.f44947g.m27641a()) {
                                            i4 = 2;
                                        }
                                        bundle3.putInt("EVT_PARAM1", i4);
                                        bundle3.putInt("hevc", i3);
                                    } else {
                                        bundle3.putCharSequence("description", str);
                                        bundle3.putInt("EVT_PARAM1", 2);
                                    }
                                    mo27627a(TXLiveConstants.PLAY_EVT_START_VIDEO_DECODER, bundle3);
                                    i2 = TXLiveConstants.PLAY_EVT_RCV_FIRST_I_FRAME;
                                    break;
                                } else {
                                    return;
                                }
                            case 3009:
                                i2 = TXLiveConstants.PLAY_EVT_CHANGE_ROTATION;
                                bundle2.putInt("EVT_PARAM1", C12890o.this.f44946f.getMetaRotationDegree());
                                break;
                            case 3010:
                                i2 = TXLiveConstants.PLAY_WARNING_HW_ACCELERATION_FAIL;
                                if (!C12890o.this.f44949i) {
                                    C12890o.this.f44947g.m27636a(false);
                                    break;
                                }
                                break;
                            default:
                                switch (i) {
                                    case 3012:
                                        C12890o.this.f44948h.m28195f();
                                        return;
                                    case 3013:
                                        C12890o.this.f44948h.m28193h();
                                        return;
                                    case 3014:
                                        C12890o.this.f44948h.m28194g();
                                        return;
                                    case 3015:
                                        return;
                                    case 3016:
                                        i2 = TXLiveConstants.PLAY_EVT_VOD_LOADING_END;
                                        break;
                                    default:
                                        TXCLog.m29917d(TXVodPlayer.TAG, "miss match event " + i);
                                        return;
                                }
                        }
                }
            } else {
                i2 = TXLiveConstants.PLAY_EVT_START_VIDEO_DECODER;
            }
            bundle2.putString("EVT_MSG", bundle.getString("description", ""));
            if (C12890o.this.f45193e != null && (aVar = C12890o.this.f45193e.get()) != null) {
                aVar.onNotifyEvent(i2, bundle2);
            }
        }

        @Override // com.tencent.liteav.txcvodplayer.AbstractC12983d
        /* renamed from: a */
        public void mo27626a(Bundle bundle) {
            AbstractC12414a aVar;
            Bundle bundle2 = new Bundle();
            int[] a = C12462b.m29896a();
            bundle2.putCharSequence("CPU_USAGE", (Integer.valueOf(a[0]).intValue() / 10) + "/" + (Integer.valueOf(a[1]).intValue() / 10) + "%");
            bundle2.putInt("VIDEO_FPS", (int) bundle.getFloat("fps"));
            bundle2.putInt("NET_SPEED", ((int) bundle.getLong("tcpSpeed")) / 1000);
            bundle2.putInt("CODEC_CACHE", ((int) bundle.getLong("cachedBytes")) / 1000);
            bundle2.putInt("VIDEO_WIDTH", C12890o.this.f44946f.getVideoWidth());
            bundle2.putInt("VIDEO_HEIGHT", C12890o.this.f44946f.getVideoHeight());
            bundle2.putString("SERVER_IP", C12890o.this.f44946f.getServerIp());
            if (C12890o.this.f45193e != null && (aVar = C12890o.this.f45193e.get()) != null) {
                aVar.onNotifyEvent(15001, bundle2);
            }
        }
    };

    @Override // com.tencent.liteav.AbstractC12933s
    /* renamed from: c */
    public int mo27823c(int i) {
        return 0;
    }

    @Override // com.tencent.liteav.AbstractC12933s
    /* renamed from: e */
    public int mo27820e() {
        return 0;
    }

    public C12890o(Context context) {
        super(context);
        this.f44946f = new TXCVodVideoView(context);
        this.f44946f.setListener(this.f44954n);
        C12351a.m30373a().m30370a(context);
    }

    @Override // com.tencent.liteav.AbstractC12933s
    /* renamed from: a */
    public void mo27838a(C12756i iVar) {
        super.mo27838a(iVar);
        if (this.f44947g == null) {
            this.f44947g = new C12982c();
        }
        this.f44947g.m27640a(this.f45190b.f44331e);
        this.f44947g.m27634b(this.f45190b.f44332f);
        this.f44947g.m27630c(this.f45190b.f44343q);
        this.f44947g.m27636a(this.f45190b.f44335i);
        this.f44947g.m27638a(this.f45190b.f44339m);
        this.f44947g.m27639a(this.f45190b.f44340n);
        this.f44947g.m27633b(this.f45190b.f44341o);
        this.f44947g.m27637a(this.f45190b.f44342p);
        this.f44947g.m27631b(this.f45190b.f44344r);
        this.f44947g.m27628c(this.f45190b.f44346t);
        this.f44947g.m27632b(this.f45190b.f44347u);
        this.f44947g.m27629c(this.f45190b.f44348v);
        this.f44946f.setConfig(this.f44947g);
        this.f44951k = iVar.f44345s;
    }

    @Override // com.tencent.liteav.AbstractC12933s
    /* renamed from: a */
    public int mo27832a(String str, int i) {
        if (this.f45192d != null) {
            this.f45192d.setVisibility(0);
            if (this.f45192d.getVideoView() == null) {
                TextureRenderView textureRenderView = new TextureRenderView(this.f45192d.getContext());
                this.f45192d.addVideoView(textureRenderView);
                this.f44946f.setTextureRenderView(textureRenderView);
            }
            this.f45192d.getVideoView().setVisibility(0);
        } else {
            Surface surface = this.f44953m;
            if (surface != null) {
                this.f44946f.setRenderSurface(surface);
            }
        }
        this.f44948h = new C12836n(this.f45191c);
        this.f44948h.m28202a(str);
        this.f44948h.m28200b();
        this.f44949i = false;
        this.f44946f.setPlayerType(this.f44947g.m27635b());
        this.f44946f.setVideoPath(str);
        this.f44946f.setAutoPlay(this.f44950j);
        this.f44946f.setRate(this.f44952l);
        this.f44946f.setAutoRotate(this.f44951k);
        if (this.f44947g != null) {
            this.f44946f.m27738b();
            if (this.f44947g.m27635b() == 1) {
                this.f44948h.m28199b(3);
            } else {
                this.f44948h.m28199b(1);
            }
        } else {
            this.f44946f.m27738b();
            this.f44948h.m28199b(1);
        }
        TXCLog.m29917d(TXVodPlayer.TAG, "startPlay " + str);
        TXCDRApi.txReportDAU(this.f45191c, C12415a.f42486bp);
        try {
            if (Class.forName("com.tencent.liteav.demo.play.SuperPlayerView") != null) {
                TXCDRApi.txReportDAU(this.f45191c, C12415a.f42465bA);
            }
        } catch (Exception unused) {
        }
        return 0;
    }

    @Override // com.tencent.liteav.AbstractC12933s
    /* renamed from: a */
    public int mo27831a(boolean z) {
        this.f44946f.m27733c();
        if (!(this.f45192d == null || this.f45192d.getVideoView() == null || !z)) {
            this.f45192d.getVideoView().setVisibility(8);
        }
        C12836n nVar = this.f44948h;
        if (nVar == null) {
            return 0;
        }
        nVar.m28198c();
        return 0;
    }

    @Override // com.tencent.liteav.AbstractC12933s
    /* renamed from: a */
    public void mo27840a(Surface surface) {
        this.f44953m = surface;
        TXCVodVideoView tXCVodVideoView = this.f44946f;
        if (tXCVodVideoView != null) {
            tXCVodVideoView.setRenderSurface(this.f44953m);
        }
    }

    @Override // com.tencent.liteav.AbstractC12933s
    /* renamed from: a */
    public void mo27844a() {
        this.f44946f.m27730d();
    }

    @Override // com.tencent.liteav.AbstractC12933s
    /* renamed from: b */
    public void mo27828b() {
        this.f44946f.m27738b();
    }

    @Override // com.tencent.liteav.AbstractC12933s
    /* renamed from: a_ */
    public void mo27829a_(int i) {
        C12836n nVar;
        this.f44946f.m27752a(i * 1000);
        if (this.f44949i && (nVar = this.f44948h) != null) {
            nVar.m28191j();
        }
    }

    /* renamed from: a */
    public void m28072a(float f) {
        C12836n nVar;
        this.f44946f.m27752a((int) (f * 1000.0f));
        if (this.f44949i && (nVar = this.f44948h) != null) {
            nVar.m28191j();
        }
    }

    /* renamed from: h */
    public float m28061h() {
        TXCVodVideoView tXCVodVideoView = this.f44946f;
        if (tXCVodVideoView != null) {
            return tXCVodVideoView.getCurrentPosition() / 1000.0f;
        }
        return 0.0f;
    }

    /* renamed from: i */
    public float m28060i() {
        TXCVodVideoView tXCVodVideoView = this.f44946f;
        if (tXCVodVideoView != null) {
            return tXCVodVideoView.getBufferDuration() / 1000.0f;
        }
        return 0.0f;
    }

    /* renamed from: j */
    public float m28059j() {
        TXCVodVideoView tXCVodVideoView = this.f44946f;
        if (tXCVodVideoView != null) {
            return tXCVodVideoView.getDuration() / 1000.0f;
        }
        return 0.0f;
    }

    /* renamed from: k */
    public float m28058k() {
        TXCVodVideoView tXCVodVideoView = this.f44946f;
        if (tXCVodVideoView != null) {
            return tXCVodVideoView.getBufferDuration() / 1000.0f;
        }
        return 0.0f;
    }

    /* renamed from: l */
    public int m28057l() {
        TXCVodVideoView tXCVodVideoView = this.f44946f;
        if (tXCVodVideoView != null) {
            return tXCVodVideoView.getVideoWidth();
        }
        return 0;
    }

    /* renamed from: m */
    public int m28056m() {
        TXCVodVideoView tXCVodVideoView = this.f44946f;
        if (tXCVodVideoView != null) {
            return tXCVodVideoView.getVideoHeight();
        }
        return 0;
    }

    @Override // com.tencent.liteav.AbstractC12933s
    /* renamed from: b */
    public void mo27825b(boolean z) {
        this.f44946f.setMute(z);
    }

    @Override // com.tencent.liteav.AbstractC12933s
    /* renamed from: a */
    public void mo27843a(int i) {
        if (i == 1) {
            this.f44946f.setRenderMode(0);
        } else {
            this.f44946f.setRenderMode(1);
        }
    }

    @Override // com.tencent.liteav.AbstractC12933s
    /* renamed from: b */
    public void mo27826b(int i) {
        this.f44946f.setVideoRotationDegree(360 - i);
    }

    @Override // com.tencent.liteav.AbstractC12933s
    /* renamed from: a */
    public void mo27835a(TXCloudVideoView tXCloudVideoView) {
        if (tXCloudVideoView != this.f45192d) {
            if (this.f45192d != null) {
                this.f45192d.removeVideoView();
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
                this.f44946f.setTextureRenderView(textureRenderView);
            }
            tXCloudVideoView.getVideoView().setVisibility(0);
        }
        super.mo27835a(tXCloudVideoView);
    }

    /* renamed from: a */
    public void m28069a(TextureRenderView textureRenderView) {
        TXCVodVideoView tXCVodVideoView = this.f44946f;
        if (tXCVodVideoView != null) {
            tXCVodVideoView.setRenderView(textureRenderView);
        }
    }

    @Override // com.tencent.liteav.AbstractC12933s
    /* renamed from: d */
    public TextureView mo27821d() {
        if (this.f45192d != null) {
            return this.f45192d.getVideoView();
        }
        return null;
    }

    @Override // com.tencent.liteav.AbstractC12933s
    /* renamed from: c */
    public boolean mo27824c() {
        return this.f44946f.m27727e();
    }

    @Override // com.tencent.liteav.AbstractC12933s
    /* renamed from: c */
    public void mo27822c(boolean z) {
        this.f44950j = z;
        TXCVodVideoView tXCVodVideoView = this.f44946f;
        if (tXCVodVideoView != null) {
            tXCVodVideoView.setAutoPlay(z);
        }
    }

    @Override // com.tencent.liteav.AbstractC12933s
    /* renamed from: b */
    public void mo27827b(float f) {
        C12836n nVar;
        this.f44952l = f;
        TXCVodVideoView tXCVodVideoView = this.f44946f;
        if (tXCVodVideoView != null) {
            tXCVodVideoView.setRate(f);
        }
        if (this.f44949i && (nVar = this.f44948h) != null) {
            nVar.m28189l();
        }
    }

    /* renamed from: c */
    public void m28067c(float f) {
        TXCVodVideoView tXCVodVideoView = this.f44946f;
        if (tXCVodVideoView != null) {
            tXCVodVideoView.setStartTime(f);
        }
    }

    /* renamed from: n */
    public int m28055n() {
        TXCVodVideoView tXCVodVideoView = this.f44946f;
        if (tXCVodVideoView != null) {
            return tXCVodVideoView.getBitrateIndex();
        }
        return 0;
    }

    /* renamed from: e */
    public void m28063e(int i) {
        C12836n nVar;
        TXCVodVideoView tXCVodVideoView = this.f44946f;
        if (tXCVodVideoView != null) {
            tXCVodVideoView.setBitrateIndex(i);
        }
        if (this.f44949i && (nVar = this.f44948h) != null) {
            nVar.m28190k();
        }
    }

    /* renamed from: o */
    public ArrayList<TXBitrateItem> m28054o() {
        ArrayList<IjkBitrateItem> supportedBitrates;
        ArrayList<TXBitrateItem> arrayList = new ArrayList<>();
        TXCVodVideoView tXCVodVideoView = this.f44946f;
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

    /* renamed from: d */
    public void m28064d(boolean z) {
        this.f44945a = z;
    }

    /* renamed from: e */
    public void m28062e(boolean z) {
        TextureView d = mo27821d();
        if (d != null) {
            d.setScaleX(z ? -1.0f : 1.0f);
        }
        C12836n nVar = this.f44948h;
        if (nVar != null) {
            nVar.m28201a(z);
        }
    }
}

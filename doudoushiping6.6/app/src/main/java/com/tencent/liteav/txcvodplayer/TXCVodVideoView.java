package com.tencent.liteav.txcvodplayer;

import android.annotation.TargetApi;
import android.content.Context;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.support.annotation.AbstractC0208af;
import android.util.AttributeSet;
import android.util.Log;
import android.view.Surface;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.exoplayer2.p194c.C6032d;
import com.google.android.exoplayer2.text.p214f.C6639b;
import com.tencent.ijk.media.exo.IjkExoMediaPlayer;
import com.tencent.ijk.media.player.AndroidMediaPlayer;
import com.tencent.ijk.media.player.IMediaPlayer;
import com.tencent.ijk.media.player.IjkBitrateItem;
import com.tencent.ijk.media.player.IjkLibLoader;
import com.tencent.ijk.media.player.IjkMediaMeta;
import com.tencent.ijk.media.player.IjkMediaPlayer;
import com.tencent.ijk.media.player.IjkTimedText;
import com.tencent.ijk.media.player.MediaInfo;
import com.tencent.ijk.media.player.TextureMediaPlayer;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.util.C12462b;
import com.tencent.liteav.txcvodplayer.AbstractC12975a;
import com.tencent.liteav.txcvodplayer.p385a.C12978a;
import com.tencent.liteav.txcvodplayer.p385a.C12979b;
import com.tencent.rtmp.TXLiveConstants;
import com.tomatolive.library.utils.ConstantUtils;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.File;
import java.io.FileNotFoundException;
import java.lang.ref.WeakReference;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Locale;

/* loaded from: classes5.dex */
public class TXCVodVideoView extends FrameLayout {

    /* renamed from: A */
    private String f45275A;

    /* renamed from: C */
    private C12978a f45277C;

    /* renamed from: E */
    private int f45279E;

    /* renamed from: F */
    private long f45280F;

    /* renamed from: G */
    private int f45281G;

    /* renamed from: H */
    private int f45282H;

    /* renamed from: I */
    private long f45283I;

    /* renamed from: O */
    private int f45289O;

    /* renamed from: P */
    private boolean f45290P;

    /* renamed from: S */
    private int f45293S;

    /* renamed from: af */
    private AbstractC12983d f45304af;

    /* renamed from: ag */
    private Handler f45305ag;

    /* renamed from: h */
    private Uri f45313h;

    /* renamed from: m */
    private int f45318m;

    /* renamed from: n */
    private int f45319n;

    /* renamed from: o */
    private int f45320o;

    /* renamed from: p */
    private int f45321p;

    /* renamed from: q */
    private int f45322q;

    /* renamed from: r */
    private int f45323r;

    /* renamed from: s */
    private int f45324s;

    /* renamed from: t */
    private int f45325t;

    /* renamed from: u */
    private int f45326u;

    /* renamed from: v */
    private Context f45327v;

    /* renamed from: w */
    private C12982c f45328w;

    /* renamed from: x */
    private AbstractC12975a f45329x;

    /* renamed from: y */
    private int f45330y;

    /* renamed from: z */
    private int f45331z;

    /* renamed from: g */
    private String f45312g = "TXCVodVideoView";

    /* renamed from: i */
    private int f45314i = 0;

    /* renamed from: j */
    private int f45315j = 0;

    /* renamed from: k */
    private AbstractC12975a.AbstractC12977b f45316k = null;

    /* renamed from: l */
    private IMediaPlayer f45317l = null;

    /* renamed from: a */
    protected boolean f45298a = true;

    /* renamed from: B */
    private float f45276B = 1.0f;

    /* renamed from: D */
    private C12979b f45278D = C12979b.m27673a();

    /* renamed from: b */
    protected boolean f45307b = true;

    /* renamed from: c */
    protected int f45308c = 0;

    /* renamed from: J */
    private boolean f45284J = false;

    /* renamed from: K */
    private int f45285K = -1;

    /* renamed from: L */
    private float f45286L = 1.0f;

    /* renamed from: M */
    private float f45287M = 1.0f;

    /* renamed from: N */
    private boolean f45288N = false;

    /* renamed from: d */
    IMediaPlayer.OnVideoSizeChangedListener f45309d = new IMediaPlayer.OnVideoSizeChangedListener() { // from class: com.tencent.liteav.txcvodplayer.TXCVodVideoView.9
        @Override // com.tencent.ijk.media.player.IMediaPlayer.OnVideoSizeChangedListener
        public void onVideoSizeChanged(IMediaPlayer iMediaPlayer, int i, int i2, int i3, int i4) {
            boolean z = (TXCVodVideoView.this.f45319n != i2 && Math.abs(TXCVodVideoView.this.f45319n - i2) > 16) || (TXCVodVideoView.this.f45318m != i && Math.abs(TXCVodVideoView.this.f45318m - i) > 16);
            TXCVodVideoView.this.f45318m = iMediaPlayer.getVideoWidth();
            TXCVodVideoView.this.f45319n = iMediaPlayer.getVideoHeight();
            TXCVodVideoView.this.f45330y = iMediaPlayer.getVideoSarNum();
            TXCVodVideoView.this.f45331z = iMediaPlayer.getVideoSarDen();
            if (!(TXCVodVideoView.this.f45318m == 0 || TXCVodVideoView.this.f45319n == 0)) {
                if (TXCVodVideoView.this.f45329x != null) {
                    TXCVodVideoView.this.f45329x.setVideoSize(TXCVodVideoView.this.f45318m, TXCVodVideoView.this.f45319n);
                    TXCVodVideoView.this.f45329x.setVideoSampleAspectRatio(TXCVodVideoView.this.f45330y, TXCVodVideoView.this.f45331z);
                }
                TXCVodVideoView.this.requestLayout();
            }
            if (z) {
                Message message = new Message();
                message.what = 101;
                message.arg1 = 3005;
                Bundle bundle = new Bundle();
                bundle.putString("description", "分辨率改变:" + TXCVodVideoView.this.f45318m + "*" + TXCVodVideoView.this.f45319n);
                bundle.putInt("EVT_PARAM1", TXCVodVideoView.this.f45318m);
                bundle.putInt("EVT_PARAM2", TXCVodVideoView.this.f45319n);
                message.setData(bundle);
                if (TXCVodVideoView.this.f45305ag != null) {
                    TXCVodVideoView.this.f45305ag.sendMessage(message);
                }
            }
        }
    };

    /* renamed from: e */
    IMediaPlayer.OnPreparedListener f45310e = new IMediaPlayer.OnPreparedListener() { // from class: com.tencent.liteav.txcvodplayer.TXCVodVideoView.10
        @Override // com.tencent.ijk.media.player.IMediaPlayer.OnPreparedListener
        public void onPrepared(IMediaPlayer iMediaPlayer) {
            if (TXCVodVideoView.this.f45314i == 1) {
                TXCVodVideoView.this.m27751a(3000, "点播准备完成", "prepared");
                if (!TXCVodVideoView.this.f45307b) {
                    TXCVodVideoView.this.f45315j = 4;
                    TXCVodVideoView.this.f45307b = true;
                }
                TXCVodVideoView.this.f45314i = 2;
            }
            TXCVodVideoView.this.f45325t = 0;
            if (TXCVodVideoView.this.f45314i == -1) {
                TXCVodVideoView.this.f45314i = 3;
                TXCVodVideoView.this.f45315j = 3;
            }
            if (TXCVodVideoView.this.f45305ag != null) {
                TXCVodVideoView.this.f45305ag.sendEmptyMessage(100);
                TXCVodVideoView.this.f45305ag.sendEmptyMessage(103);
            }
            TXCVodVideoView.this.f45318m = iMediaPlayer.getVideoWidth();
            TXCVodVideoView.this.f45319n = iMediaPlayer.getVideoHeight();
            if (TXCVodVideoView.this.f45318m == 0 || TXCVodVideoView.this.f45319n == 0) {
                if (TXCVodVideoView.this.f45315j == 3) {
                    TXCVodVideoView.this.m27738b();
                }
            } else if (TXCVodVideoView.this.f45329x != null) {
                TXCVodVideoView.this.f45329x.setVideoSize(TXCVodVideoView.this.f45318m, TXCVodVideoView.this.f45319n);
                TXCVodVideoView.this.f45329x.setVideoSampleAspectRatio(TXCVodVideoView.this.f45330y, TXCVodVideoView.this.f45331z);
                if ((!TXCVodVideoView.this.f45329x.shouldWaitForResize() || (TXCVodVideoView.this.f45320o == TXCVodVideoView.this.f45318m && TXCVodVideoView.this.f45321p == TXCVodVideoView.this.f45319n)) && TXCVodVideoView.this.f45315j == 3) {
                    TXCVodVideoView.this.m27738b();
                }
            }
        }
    };

    /* renamed from: Q */
    private IMediaPlayer.OnCompletionListener f45291Q = new IMediaPlayer.OnCompletionListener() { // from class: com.tencent.liteav.txcvodplayer.TXCVodVideoView.11
        @Override // com.tencent.ijk.media.player.IMediaPlayer.OnCompletionListener
        public void onCompletion(IMediaPlayer iMediaPlayer) {
            if (TXCVodVideoView.this.f45308c != 1 || TXCVodVideoView.this.f45315j != -1) {
                TXCVodVideoView.this.f45314i = 5;
                TXCVodVideoView.this.f45315j = 5;
                TXCVodVideoView.this.m27751a((int) TXLiveConstants.PUSH_WARNING_SERVER_DISCONNECT, "播放完成", "play end");
            }
        }
    };

    /* renamed from: R */
    private IMediaPlayer.OnInfoListener f45292R = new IMediaPlayer.OnInfoListener() { // from class: com.tencent.liteav.txcvodplayer.TXCVodVideoView.12
        @Override // com.tencent.ijk.media.player.IMediaPlayer.OnInfoListener
        public boolean onInfo(IMediaPlayer iMediaPlayer, int i, int i2) {
            if (i == 3) {
                TXCLog.m29917d(TXCVodVideoView.this.f45312g, "MEDIA_INFO_VIDEO_RENDERING_START:");
                if (!TXCVodVideoView.this.f45290P) {
                    TXCVodVideoView.this.m27751a(3008, "点播显示首帧画面", "render start");
                    if (TXCVodVideoView.this.f45308c == 1) {
                        new Thread(new Runnable() { // from class: com.tencent.liteav.txcvodplayer.TXCVodVideoView.12.1
                            @Override // java.lang.Runnable
                            public void run() {
                                try {
                                    InetAddress byName = InetAddress.getByName(TXCVodVideoView.this.f45313h.getHost());
                                    TXCVodVideoView.this.f45275A = byName.getHostAddress();
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                            }
                        }).start();
                    }
                }
                TXCVodVideoView tXCVodVideoView = TXCVodVideoView.this;
                tXCVodVideoView.setRate(tXCVodVideoView.f45276B);
                if (TXCVodVideoView.this.f45308c == 1) {
                    TXCVodVideoView.this.m27751a(3016, "缓冲结束", "loading end");
                    if (TXCVodVideoView.this.f45315j == 3 && TXCVodVideoView.this.f45290P) {
                        TXCVodVideoView.this.m27751a(3001, "播放开始", "playing");
                    }
                }
                TXCVodVideoView.this.f45290P = true;
            } else if (i == 10011) {
                TXCVodVideoView.this.m27751a(3013, "收到视频数据", "first video packet");
            } else if (i == 901) {
                TXCLog.m29917d(TXCVodVideoView.this.f45312g, "MEDIA_INFO_UNSUPPORTED_SUBTITLE:");
            } else if (i == 902) {
                TXCLog.m29917d(TXCVodVideoView.this.f45312g, "MEDIA_INFO_SUBTITLE_TIMED_OUT:");
            } else if (i == 10001) {
                TXCLog.m29917d(TXCVodVideoView.this.f45312g, "MEDIA_INFO_VIDEO_ROTATION_CHANGED: " + i2);
                TXCVodVideoView.this.f45323r = i2;
                if (TXCVodVideoView.this.f45298a && TXCVodVideoView.this.f45323r > 0) {
                    TXCVodVideoView tXCVodVideoView2 = TXCVodVideoView.this;
                    tXCVodVideoView2.f45322q = tXCVodVideoView2.f45323r;
                    if (TXCVodVideoView.this.f45329x != null) {
                        TXCVodVideoView.this.f45329x.setVideoRotation(TXCVodVideoView.this.f45322q);
                    }
                }
                TXCVodVideoView.this.m27751a(3009, "视频角度 " + TXCVodVideoView.this.f45323r, "rotation " + TXCVodVideoView.this.f45323r);
            } else if (i != 10002) {
                switch (i) {
                    case 700:
                        TXCLog.m29917d(TXCVodVideoView.this.f45312g, "MEDIA_INFO_VIDEO_TRACK_LAGGING:");
                        break;
                    case 701:
                        TXCLog.m29917d(TXCVodVideoView.this.f45312g, "MEDIA_INFO_BUFFERING_START:");
                        TXCVodVideoView.this.m27751a(3003, "缓冲开始", "loading start");
                        break;
                    case 702:
                        TXCLog.m29917d(TXCVodVideoView.this.f45312g, "MEDIA_INFO_BUFFERING_END: eof " + i2);
                        if (i2 == 0 || TXCVodVideoView.this.f45313h == null || TXCVodVideoView.this.f45313h.getPath() == null || !TXCVodVideoView.this.f45313h.getPath().endsWith(IjkMediaMeta.IJKM_KEY_M3U8)) {
                            TXCVodVideoView.this.m27751a(3016, "缓冲结束", "loading end");
                            if (TXCVodVideoView.this.f45315j == 3) {
                                TXCVodVideoView.this.m27751a(3001, "播放开始", "playing");
                                break;
                            }
                        }
                        break;
                    case 703:
                        TXCLog.m29917d(TXCVodVideoView.this.f45312g, "MEDIA_INFO_NETWORK_BANDWIDTH: " + i2);
                        break;
                    default:
                        switch (i) {
                            case 800:
                                TXCLog.m29917d(TXCVodVideoView.this.f45312g, "MEDIA_INFO_BAD_INTERLEAVING:");
                                break;
                            case 801:
                                TXCLog.m29917d(TXCVodVideoView.this.f45312g, "MEDIA_INFO_NOT_SEEKABLE:");
                                break;
                            case 802:
                                TXCLog.m29917d(TXCVodVideoView.this.f45312g, "MEDIA_INFO_METADATA_UPDATE:");
                                break;
                        }
                }
            } else {
                TXCLog.m29917d(TXCVodVideoView.this.f45312g, "MEDIA_INFO_AUDIO_RENDERING_START:");
            }
            return true;
        }
    };

    /* renamed from: T */
    private IMediaPlayer.OnErrorListener f45294T = new IMediaPlayer.OnErrorListener() { // from class: com.tencent.liteav.txcvodplayer.TXCVodVideoView.13
        @Override // com.tencent.ijk.media.player.IMediaPlayer.OnErrorListener
        public boolean onError(IMediaPlayer iMediaPlayer, int i, int i2) {
            String str = TXCVodVideoView.this.f45312g;
            TXCLog.m29916e(str, "onError: " + i + C16737c.f52602r + i2);
            TXCVodVideoView.this.f45314i = -1;
            TXCVodVideoView.this.f45315j = -1;
            if (i == -1004 && i2 == -3003) {
                TXCVodVideoView.this.m27751a(i2, "文件不存在", "file not exist");
                TXCVodVideoView.this.m27733c();
                return true;
            }
            if (TXCVodVideoView.this.f45283I != TXCVodVideoView.this.getCurrentPosition()) {
                TXCVodVideoView.this.f45293S = 0;
            }
            TXCVodVideoView tXCVodVideoView = TXCVodVideoView.this;
            tXCVodVideoView.f45283I = tXCVodVideoView.getCurrentPosition();
            if (TXCVodVideoView.m27697r(TXCVodVideoView.this) >= TXCVodVideoView.this.f45328w.f45383a) {
                TXCVodVideoView.this.m27751a(-3002, "网络断开，播放错误", "disconnect");
                TXCVodVideoView.this.m27733c();
            } else if (TXCVodVideoView.this.f45305ag != null) {
                TXCVodVideoView.this.f45305ag.sendEmptyMessageDelayed(102, TXCVodVideoView.this.f45328w.f45384b * 1000.0f);
            }
            return true;
        }
    };

    /* renamed from: U */
    private IMediaPlayer.OnHevcVideoDecoderErrorListener f45295U = new IMediaPlayer.OnHevcVideoDecoderErrorListener() { // from class: com.tencent.liteav.txcvodplayer.TXCVodVideoView.14
        @Override // com.tencent.ijk.media.player.IMediaPlayer.OnHevcVideoDecoderErrorListener
        public void onHevcVideoDecoderError(IMediaPlayer iMediaPlayer) {
            Log.d(TXCVodVideoView.this.f45312g, "onHevcVideoDecoderError");
            TXCVodVideoView.this.m27751a(-3005, "点播H265解码失败", "hevc decode fail");
        }
    };

    /* renamed from: V */
    private IMediaPlayer.OnVideoDecoderErrorListener f45296V = new IMediaPlayer.OnVideoDecoderErrorListener() { // from class: com.tencent.liteav.txcvodplayer.TXCVodVideoView.15
        @Override // com.tencent.ijk.media.player.IMediaPlayer.OnVideoDecoderErrorListener
        public void onVideoDecoderError(IMediaPlayer iMediaPlayer) {
            Log.d(TXCVodVideoView.this.f45312g, "onVideoDecoderError");
            if (TXCVodVideoView.this.f45314i != 4) {
                TXCVodVideoView.this.m27751a(3010, "点播解码失败", "decode fail");
            }
            if (!TXCVodVideoView.this.f45290P && TXCVodVideoView.this.f45328w.f45386d) {
                TXCVodVideoView.this.f45328w.f45386d = false;
                TXCVodVideoView.this.m27721g();
            }
        }
    };

    /* renamed from: W */
    private IMediaPlayer.OnBufferingUpdateListener f45297W = new IMediaPlayer.OnBufferingUpdateListener() { // from class: com.tencent.liteav.txcvodplayer.TXCVodVideoView.2
        @Override // com.tencent.ijk.media.player.IMediaPlayer.OnBufferingUpdateListener
        public void onBufferingUpdate(IMediaPlayer iMediaPlayer, int i) {
            TXCVodVideoView.this.f45324s = i;
        }
    };

    /* renamed from: aa */
    private IMediaPlayer.OnSeekCompleteListener f45299aa = new IMediaPlayer.OnSeekCompleteListener() { // from class: com.tencent.liteav.txcvodplayer.TXCVodVideoView.3
        @Override // com.tencent.ijk.media.player.IMediaPlayer.OnSeekCompleteListener
        public void onSeekComplete(IMediaPlayer iMediaPlayer) {
            TXCLog.m29914v(TXCVodVideoView.this.f45312g, "seek complete");
            TXCVodVideoView.this.f45284J = false;
            if (TXCVodVideoView.this.f45285K >= 0) {
                TXCVodVideoView tXCVodVideoView = TXCVodVideoView.this;
                tXCVodVideoView.m27752a(tXCVodVideoView.f45285K);
            }
        }
    };

    /* renamed from: ab */
    private IMediaPlayer.OnTimedTextListener f45300ab = new IMediaPlayer.OnTimedTextListener() { // from class: com.tencent.liteav.txcvodplayer.TXCVodVideoView.4
        @Override // com.tencent.ijk.media.player.IMediaPlayer.OnTimedTextListener
        public void onTimedText(IMediaPlayer iMediaPlayer, IjkTimedText ijkTimedText) {
        }
    };

    /* renamed from: ac */
    private IjkMediaPlayer.OnNativeInvokeListener f45301ac = new IjkMediaPlayer.OnNativeInvokeListener() { // from class: com.tencent.liteav.txcvodplayer.TXCVodVideoView.5
        @Override // com.tencent.ijk.media.player.IjkMediaPlayer.OnNativeInvokeListener
        public boolean onNativeInvoke(int i, Bundle bundle) {
            if (i == 131074) {
                TXCVodVideoView.this.f45275A = bundle.getString("ip");
                TXCVodVideoView.this.m27751a(3012, "CTRL_DID_TCP_OPEN", "tcp open");
                return true;
            } else if (i != 131106) {
                return false;
            } else {
                TXCVodVideoView.this.m27751a(3014, "PLAYER_EVENT_DNS_RESOLVED", "dns resolved");
                return true;
            }
        }
    };

    /* renamed from: ad */
    private IMediaPlayer.OnHLSKeyErrorListener f45302ad = new IMediaPlayer.OnHLSKeyErrorListener() { // from class: com.tencent.liteav.txcvodplayer.TXCVodVideoView.6
        @Override // com.tencent.ijk.media.player.IMediaPlayer.OnHLSKeyErrorListener
        public void onHLSKeyError(IMediaPlayer iMediaPlayer) {
            Log.e(TXCVodVideoView.this.f45312g, "onHLSKeyError");
            TXCVodVideoView.this.m27751a(-3004, "HLS解密key获取失败", "hls key error");
            if (TXCVodVideoView.this.f45317l != null) {
                TXCVodVideoView.this.f45317l.stop();
                TXCVodVideoView.this.f45317l.release();
                TXCVodVideoView.this.f45317l = null;
            }
            TXCVodVideoView.this.f45314i = -1;
            TXCVodVideoView.this.f45315j = -1;
        }
    };

    /* renamed from: f */
    AbstractC12975a.AbstractC12976a f45311f = new AbstractC12975a.AbstractC12976a() { // from class: com.tencent.liteav.txcvodplayer.TXCVodVideoView.7
        @Override // com.tencent.liteav.txcvodplayer.AbstractC12975a.AbstractC12976a
        /* renamed from: a */
        public void mo27677a(@AbstractC0208af AbstractC12975a.AbstractC12977b bVar, int i, int i2, int i3) {
            if (bVar.mo27672a() != TXCVodVideoView.this.f45329x) {
                TXCLog.m29916e(TXCVodVideoView.this.f45312g, "onSurfaceChanged: unmatched render callback\n");
                return;
            }
            TXCLog.m29917d(TXCVodVideoView.this.f45312g, "onSurfaceChanged");
            TXCVodVideoView.this.f45320o = i2;
            TXCVodVideoView.this.f45321p = i3;
            boolean z = true;
            boolean z2 = TXCVodVideoView.this.f45315j == 3;
            if (TXCVodVideoView.this.f45329x.shouldWaitForResize() && !(TXCVodVideoView.this.f45318m == i2 && TXCVodVideoView.this.f45319n == i3)) {
                z = false;
            }
            if (TXCVodVideoView.this.f45317l != null && z2 && z && TXCVodVideoView.this.f45315j == 3) {
                TXCVodVideoView.this.m27738b();
            }
        }

        @Override // com.tencent.liteav.txcvodplayer.AbstractC12975a.AbstractC12976a
        /* renamed from: a */
        public void mo27678a(@AbstractC0208af AbstractC12975a.AbstractC12977b bVar, int i, int i2) {
            if (bVar.mo27672a() != TXCVodVideoView.this.f45329x) {
                TXCLog.m29916e(TXCVodVideoView.this.f45312g, "onSurfaceCreated: unmatched render callback\n");
                return;
            }
            TXCLog.m29917d(TXCVodVideoView.this.f45312g, "onSurfaceCreated");
            TXCVodVideoView.this.f45316k = bVar;
            if (TXCVodVideoView.this.f45317l != null) {
                TXCVodVideoView tXCVodVideoView = TXCVodVideoView.this;
                tXCVodVideoView.m27749a(tXCVodVideoView.f45317l, bVar);
                return;
            }
            TXCVodVideoView.this.m27724f();
        }

        @Override // com.tencent.liteav.txcvodplayer.AbstractC12975a.AbstractC12976a
        /* renamed from: a */
        public void mo27679a(@AbstractC0208af AbstractC12975a.AbstractC12977b bVar) {
            if (bVar.mo27672a() != TXCVodVideoView.this.f45329x) {
                TXCLog.m29916e(TXCVodVideoView.this.f45312g, "onSurfaceDestroyed: unmatched render callback\n");
                return;
            }
            TXCLog.m29917d(TXCVodVideoView.this.f45312g, "onSurfaceDestroyed");
            TXCVodVideoView.this.f45316k = null;
            if (TXCVodVideoView.this.f45317l != null) {
                TXCVodVideoView.this.f45317l.setSurface(null);
            }
            TXCVodVideoView.this.m27753a();
        }
    };

    /* renamed from: ae */
    private int f45303ae = 0;

    /* renamed from: ah */
    private boolean f45306ah = false;

    /* renamed from: r */
    static /* synthetic */ int m27697r(TXCVodVideoView tXCVodVideoView) {
        int i = tXCVodVideoView.f45293S;
        tXCVodVideoView.f45293S = i + 1;
        return i;
    }

    public int getMetaRotationDegree() {
        return this.f45323r;
    }

    public TXCVodVideoView(Context context) {
        super(context);
        m27750a(context);
    }

    public TXCVodVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m27750a(context);
    }

    public TXCVodVideoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m27750a(context);
    }

    /* renamed from: a */
    private void m27750a(Context context) {
        this.f45327v = context.getApplicationContext();
        this.f45328w = new C12982c();
        m27715i();
        this.f45318m = 0;
        this.f45319n = 0;
        setFocusable(true);
        setFocusableInTouchMode(true);
        requestFocus();
        this.f45314i = 0;
        this.f45315j = 0;
        Looper mainLooper = Looper.getMainLooper();
        if (mainLooper != null) {
            this.f45305ag = new HandlerC12972a(this, mainLooper);
        } else {
            this.f45305ag = null;
        }
    }

    public void setRenderView(AbstractC12975a aVar) {
        int i;
        int i2;
        String str = this.f45312g;
        TXCLog.m29917d(str, "setRenderView " + aVar);
        if (this.f45329x != null) {
            IMediaPlayer iMediaPlayer = this.f45317l;
            if (iMediaPlayer != null) {
                iMediaPlayer.setDisplay(null);
            }
            View view = this.f45329x.getView();
            this.f45329x.removeRenderCallback(this.f45311f);
            this.f45329x = null;
            if (view.getParent() == this) {
                removeView(view);
            }
        }
        if (aVar != null) {
            this.f45329x = aVar;
            aVar.setAspectRatio(this.f45303ae);
            int i3 = this.f45318m;
            if (i3 > 0 && (i2 = this.f45319n) > 0) {
                aVar.setVideoSize(i3, i2);
            }
            int i4 = this.f45330y;
            if (i4 > 0 && (i = this.f45331z) > 0) {
                aVar.setVideoSampleAspectRatio(i4, i);
            }
            View view2 = this.f45329x.getView();
            view2.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 17));
            if (view2.getParent() == null) {
                addView(view2);
            }
            this.f45329x.addRenderCallback(this.f45311f);
            this.f45329x.setVideoRotation(this.f45322q);
        }
    }

    public void setRender(int i) {
        if (i == 0) {
            setRenderView(null);
        } else if (i == 1) {
            setRenderView(new SurfaceRenderView(this.f45327v));
        } else if (i != 2) {
            TXCLog.m29916e(this.f45312g, String.format(Locale.getDefault(), "invalid render %d\n", Integer.valueOf(i)));
        } else {
            TextureRenderView textureRenderView = new TextureRenderView(this.f45327v);
            if (this.f45317l != null) {
                textureRenderView.getSurfaceHolder().mo27670a(this.f45317l);
                textureRenderView.setVideoSize(this.f45317l.getVideoWidth(), this.f45317l.getVideoHeight());
                textureRenderView.setVideoSampleAspectRatio(this.f45317l.getVideoSarNum(), this.f45317l.getVideoSarDen());
                textureRenderView.setAspectRatio(this.f45303ae);
            }
            setRenderView(textureRenderView);
        }
    }

    public void setTextureRenderView(TextureRenderView textureRenderView) {
        String str = this.f45312g;
        TXCLog.m29917d(str, "setTextureRenderView " + textureRenderView);
        if (this.f45317l != null) {
            textureRenderView.getSurfaceHolder().mo27670a(this.f45317l);
            textureRenderView.setVideoSize(this.f45317l.getVideoWidth(), this.f45317l.getVideoHeight());
            textureRenderView.setVideoSampleAspectRatio(this.f45317l.getVideoSarNum(), this.f45317l.getVideoSarDen());
            textureRenderView.setAspectRatio(this.f45303ae);
        }
        setRenderView(textureRenderView);
    }

    public void setRenderSurface(final Surface surface) {
        this.f45316k = new AbstractC12975a.AbstractC12977b() { // from class: com.tencent.liteav.txcvodplayer.TXCVodVideoView.1
            @Override // com.tencent.liteav.txcvodplayer.AbstractC12975a.AbstractC12977b
            /* renamed from: a */
            public void mo27670a(IMediaPlayer iMediaPlayer) {
                iMediaPlayer.setSurface(surface);
            }

            @Override // com.tencent.liteav.txcvodplayer.AbstractC12975a.AbstractC12977b
            @AbstractC0208af
            /* renamed from: a */
            public AbstractC12975a mo27672a() {
                return TXCVodVideoView.this.f45329x;
            }
        };
        IMediaPlayer iMediaPlayer = this.f45317l;
        if (iMediaPlayer != null) {
            m27749a(iMediaPlayer, this.f45316k);
        }
    }

    public void setVideoPath(String str) {
        setVideoURI(Uri.parse(str));
    }

    public void setVideoURI(Uri uri) {
        this.f45313h = uri;
        this.f45326u = 0;
        this.f45282H = 0;
        this.f45293S = 0;
        this.f45275A = null;
        String str = this.f45312g;
        TXCLog.m29917d(str, "setVideoURI " + uri);
        m27724f();
        requestLayout();
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(23)
    /* renamed from: f */
    public boolean m27724f() {
        IjkMediaPlayer ijkMediaPlayer;
        IjkMediaPlayer ijkMediaPlayer2;
        TXCLog.m29917d(this.f45312g, "openVideo");
        if (this.f45313h == null) {
            return false;
        }
        if (this.f45316k == null && this.f45307b) {
            return false;
        }
        m27739a(false);
        ((AudioManager) this.f45327v.getSystemService("audio")).requestAudioFocus(null, 3, 1);
        try {
            String uri = this.f45313h.toString();
            if (uri.startsWith("/") && !new File(uri).exists()) {
                throw new FileNotFoundException();
            }
            int i = this.f45308c;
            if (i == 1) {
                IjkExoMediaPlayer ijkExoMediaPlayer = new IjkExoMediaPlayer(this.f45327v);
                TXCLog.m29915i(this.f45312g, "exo media player " + ijkExoMediaPlayer);
                ijkMediaPlayer = ijkExoMediaPlayer;
            } else if (i != 2) {
                if (this.f45313h != null) {
                    IjkMediaPlayer ijkMediaPlayer3 = new IjkMediaPlayer(new IjkLibLoader() { // from class: com.tencent.liteav.txcvodplayer.TXCVodVideoView.8
                        @Override // com.tencent.ijk.media.player.IjkLibLoader
                        public void loadLibrary(String str) throws UnsatisfiedLinkError, SecurityException {
                            C12462b.m29891a(str);
                        }
                    });
                    IjkMediaPlayer.native_setLogLevel(3);
                    ijkMediaPlayer3.setOnNativeInvokeListener(this.f45301ac);
                    long j = 1;
                    if (this.f45328w.f45386d) {
                        ijkMediaPlayer3.setOption(4, "mediacodec", 1L);
                        ijkMediaPlayer3.setOption(4, "mediacodec-hevc", 1L);
                    } else {
                        ijkMediaPlayer3.setOption(4, "mediacodec", 0L);
                    }
                    ijkMediaPlayer3.setOption(4, "mediacodec-auto-rotate", 0L);
                    ijkMediaPlayer3.setOption(4, "mediacodec-handle-resolution-change", 0L);
                    ijkMediaPlayer3.setOption(4, "opensles", 0L);
                    ijkMediaPlayer3.setOption(4, "overlay-format", 842225234L);
                    ijkMediaPlayer3.setOption(4, "framedrop", 1L);
                    ijkMediaPlayer3.setOption(4, "soundtouch", 1L);
                    ijkMediaPlayer3.setOption(4, "max-fps", 30L);
                    if (!this.f45307b || this.f45315j == 4) {
                        ijkMediaPlayer3.setOption(4, "start-on-prepared", 0L);
                    } else {
                        ijkMediaPlayer3.setOption(4, "start-on-prepared", 1L);
                    }
                    ijkMediaPlayer3.setOption(4, "load-on-prepared", 1L);
                    ijkMediaPlayer3.setOption(1, "http-detect-range-support", 0L);
                    ijkMediaPlayer3.setOption(2, "skip_loop_filter", 0L);
                    ijkMediaPlayer3.setOption(2, "skip_frame", 0L);
                    ijkMediaPlayer3.setOption(1, "timeout", (int) (this.f45328w.f45385c * 1000.0f * 1000.0f));
                    ijkMediaPlayer3.setOption(1, "reconnect", 1L);
                    ijkMediaPlayer3.setOption(1, "analyzeduration", 90000000L);
                    ijkMediaPlayer3.setOption(4, "enable-accurate-seek", this.f45328w.f45391i ? 1L : 0L);
                    if (this.f45328w.f45392j) {
                        j = 0;
                    }
                    ijkMediaPlayer3.setOption(4, "disable-bitrate-sync", j);
                    ijkMediaPlayer3.setOption(1, "dns_cache_timeout", 0L);
                    ijkMediaPlayer3.setOption(1, "cache_max_capacity", 2147483647L);
                    if (this.f45325t > 0) {
                        ijkMediaPlayer3.setOption(4, "seek-at-start", this.f45325t);
                        TXCLog.m29917d(this.f45312g, "ijk start time " + this.f45325t);
                    }
                    if (this.f45328w.f45390h != null) {
                        String str = null;
                        for (String str2 : this.f45328w.f45390h.keySet()) {
                            str = str == null ? String.format("%s: %s", str2, this.f45328w.f45390h.get(str2)) : str + "\r\n" + String.format("%s: %s", str2, this.f45328w.f45390h.get(str2));
                        }
                        ijkMediaPlayer3.setOption(1, "headers", str);
                    }
                    ijkMediaPlayer3.setBitrateIndex(this.f45289O);
                    IjkMediaPlayer.native_setLogLevel(5);
                    ijkMediaPlayer2 = ijkMediaPlayer3;
                    if (this.f45328w.f45387e != null) {
                        ijkMediaPlayer2 = ijkMediaPlayer3;
                        if (this.f45278D.m27659d(uri)) {
                            this.f45278D.m27663b(this.f45328w.f45387e);
                            this.f45278D.m27671a(this.f45328w.f45388f);
                            this.f45277C = this.f45278D.m27661c(uri);
                            ijkMediaPlayer2 = ijkMediaPlayer3;
                            if (this.f45277C != null) {
                                if (this.f45277C.m27680a() != null) {
                                    ijkMediaPlayer3.setOption(1, "cache_file_path", this.f45277C.m27680a());
                                    uri = "ijkio:cache:ffio:" + this.f45313h.toString();
                                    ijkMediaPlayer2 = ijkMediaPlayer3;
                                } else {
                                    ijkMediaPlayer2 = ijkMediaPlayer3;
                                    if (this.f45277C.m27676b() != null) {
                                        ijkMediaPlayer3.setOption(1, "cache_db_path", this.f45277C.m27676b());
                                        uri = "ijkhlscache:" + this.f45313h.toString();
                                        ijkMediaPlayer2 = ijkMediaPlayer3;
                                    }
                                }
                            }
                        }
                    }
                } else {
                    ijkMediaPlayer2 = null;
                }
                TXCLog.m29915i(this.f45312g, "ijk media player " + ijkMediaPlayer2);
                ijkMediaPlayer = ijkMediaPlayer2;
            } else {
                AndroidMediaPlayer androidMediaPlayer = new AndroidMediaPlayer();
                TXCLog.m29915i(this.f45312g, "android media player " + androidMediaPlayer);
                ijkMediaPlayer = androidMediaPlayer;
            }
            this.f45317l = new TextureMediaPlayer(ijkMediaPlayer);
            this.f45317l.setDataSource(uri);
            this.f45317l.setOnPreparedListener(this.f45310e);
            this.f45317l.setOnVideoSizeChangedListener(this.f45309d);
            this.f45317l.setOnCompletionListener(this.f45291Q);
            this.f45317l.setOnErrorListener(this.f45294T);
            this.f45317l.setOnInfoListener(this.f45292R);
            this.f45317l.setOnBufferingUpdateListener(this.f45297W);
            this.f45317l.setOnSeekCompleteListener(this.f45299aa);
            this.f45317l.setOnTimedTextListener(this.f45300ab);
            this.f45317l.setOnHLSKeyErrorListener(this.f45302ad);
            this.f45317l.setOnHevcVideoDecoderErrorListener(this.f45295U);
            this.f45317l.setOnVideoDecoderErrorListener(this.f45296V);
            this.f45324s = 0;
            m27749a(this.f45317l, this.f45316k);
            this.f45317l.setAudioStreamType(3);
            this.f45317l.setScreenOnWhilePlaying(true);
            this.f45317l.prepareAsync();
            setMute(this.f45288N);
            this.f45314i = 1;
        } catch (FileNotFoundException unused) {
            this.f45314i = -1;
            this.f45315j = -1;
            this.f45294T.onError(this.f45317l, -1004, -3003);
        } catch (Exception e) {
            TXCLog.m29913w(this.f45312g, e.toString());
            this.f45314i = -1;
            this.f45315j = -1;
            this.f45294T.onError(this.f45317l, 1, 0);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m27749a(IMediaPlayer iMediaPlayer, AbstractC12975a.AbstractC12977b bVar) {
        if (iMediaPlayer != null) {
            if (bVar == null) {
                iMediaPlayer.setDisplay(null);
                return;
            }
            TXCLog.m29917d(this.f45312g, "bindSurfaceHolder");
            bVar.mo27670a(iMediaPlayer);
        }
    }

    /* renamed from: a */
    void m27753a() {
        IMediaPlayer iMediaPlayer = this.f45317l;
        if (iMediaPlayer != null) {
            iMediaPlayer.setDisplay(null);
        }
    }

    /* renamed from: a */
    void m27739a(boolean z) {
        if (this.f45317l != null) {
            String str = this.f45312g;
            TXCLog.m29917d(str, "release player " + this.f45317l);
            this.f45317l.reset();
            this.f45317l.release();
            this.f45317l = null;
            this.f45314i = 0;
            if (z) {
                this.f45315j = 0;
                this.f45318m = 0;
                this.f45319n = 0;
            }
            ((AudioManager) this.f45327v.getSystemService("audio")).abandonAudioFocus(null);
        }
    }

    /* renamed from: b */
    public void m27738b() {
        TXCLog.m29915i(this.f45312g, C6639b.f21503L);
        if (m27718h()) {
            if (this.f45308c == 1 && this.f45314i == 5) {
                this.f45282H = 0;
                this.f45317l.seekTo(0L);
            }
            this.f45317l.start();
            if (this.f45314i != 3 && !this.f45284J) {
                this.f45314i = 3;
                m27751a(3001, "播放开始", "playing");
            }
        }
        this.f45315j = 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m27721g() {
        IMediaPlayer iMediaPlayer;
        TXCLog.m29917d(this.f45312g, "replay");
        int i = this.f45308c;
        if (i == 0) {
            if (this.f45325t == 0 && (iMediaPlayer = this.f45317l) != null && this.f45326u > 0) {
                this.f45325t = (int) iMediaPlayer.getCurrentPosition();
            }
            if (!m27724f()) {
                m27739a(false);
            }
        } else if (i == 1) {
            m27712j();
        }
    }

    /* renamed from: c */
    public void m27733c() {
        if (this.f45317l != null) {
            if (this.f45277C != null) {
                if (getDuration() <= 0) {
                    this.f45278D.m27666a(this.f45277C.m27674d(), true);
                } else {
                    this.f45278D.m27666a(this.f45277C.m27674d(), false);
                }
                this.f45277C = null;
            }
            this.f45317l.stop();
            this.f45317l.release();
            this.f45317l = null;
            this.f45313h = null;
            this.f45318m = 0;
            this.f45319n = 0;
            this.f45276B = 1.0f;
            this.f45284J = false;
            this.f45285K = -1;
            this.f45314i = 0;
            this.f45315j = 0;
            this.f45290P = false;
            this.f45289O = 0;
            ((AudioManager) this.f45327v.getSystemService("audio")).abandonAudioFocus(null);
        }
        Handler handler = this.f45305ag;
        if (handler != null) {
            handler.removeMessages(102);
        }
        TXCLog.m29915i(this.f45312g, "stop");
    }

    /* renamed from: d */
    public void m27730d() {
        this.f45315j = 4;
        TXCLog.m29915i(this.f45312g, "pause");
        if (m27718h() && this.f45317l.isPlaying()) {
            this.f45317l.pause();
            this.f45314i = 4;
        }
    }

    public int getDuration() {
        IMediaPlayer iMediaPlayer = this.f45317l;
        if (iMediaPlayer != null && this.f45326u < 1) {
            this.f45326u = (int) iMediaPlayer.getDuration();
        }
        return this.f45326u;
    }

    public int getCurrentPosition() {
        int i;
        if (this.f45308c == 0) {
            if (this.f45284J && (i = this.f45285K) >= 0) {
                return i;
            }
            int i2 = this.f45325t;
            if (i2 > 0) {
                return i2;
            }
        }
        IMediaPlayer iMediaPlayer = this.f45317l;
        if (iMediaPlayer == null) {
            return 0;
        }
        int currentPosition = (int) iMediaPlayer.getCurrentPosition();
        if (currentPosition <= 1) {
            return Math.max(currentPosition, this.f45282H);
        }
        this.f45282H = currentPosition;
        return currentPosition;
    }

    /* renamed from: a */
    public void m27752a(int i) {
        String str = this.f45312g;
        TXCLog.m29917d(str, "seek to " + i);
        if (getUrlPathExtention().equals(IjkMediaMeta.IJKM_KEY_M3U8)) {
            i = Math.min(i, getDuration() - 1000);
        }
        if (i >= 0 && m27718h()) {
            if (i > getDuration()) {
                i = getDuration();
            }
            if (this.f45284J) {
                this.f45285K = i;
            } else {
                this.f45285K = -1;
                this.f45317l.seekTo(i);
            }
            if (this.f45308c == 0) {
                this.f45284J = true;
            }
        }
    }

    public void setMute(boolean z) {
        this.f45288N = z;
        IMediaPlayer iMediaPlayer = this.f45317l;
        if (iMediaPlayer != null) {
            if (z) {
                iMediaPlayer.setVolume(0.0f, 0.0f);
            } else {
                iMediaPlayer.setVolume(this.f45286L, this.f45287M);
            }
        }
    }

    /* renamed from: e */
    public boolean m27727e() {
        return m27718h() && this.f45317l.isPlaying() && this.f45314i != 4;
    }

    public int getBufferDuration() {
        if (this.f45317l == null) {
            return 0;
        }
        IMediaPlayer unwrappedMediaPlayer = getUnwrappedMediaPlayer();
        try {
            if (1 == this.f45308c && (unwrappedMediaPlayer instanceof IjkExoMediaPlayer)) {
                this.f45324s = ((IjkExoMediaPlayer) unwrappedMediaPlayer).getBufferedPercentage();
            }
        } catch (NoClassDefFoundError unused) {
        }
        int duration = (this.f45324s * getDuration()) / 100;
        if (duration < getCurrentPosition()) {
            duration = getCurrentPosition();
        }
        return Math.abs(getDuration() - duration) < 1000 ? getDuration() : duration;
    }

    /* renamed from: h */
    private boolean m27718h() {
        int i;
        return (this.f45317l == null || (i = this.f45314i) == -1 || i == 0 || i == 1) ? false : true;
    }

    public void setConfig(C12982c cVar) {
        if (cVar != null) {
            this.f45328w = cVar;
            this.f45278D.m27668a(this.f45328w.f45393k);
        }
    }

    public void setRenderMode(int i) {
        this.f45303ae = i;
        AbstractC12975a aVar = this.f45329x;
        if (aVar != null) {
            aVar.setAspectRatio(this.f45303ae);
        }
        AbstractC12975a aVar2 = this.f45329x;
        if (aVar2 != null) {
            aVar2.setVideoRotation(this.f45322q);
        }
    }

    public void setVideoRotationDegree(int i) {
        if (!(i == 0 || i == 90 || i == 180 || i == 270)) {
            if (i != 360) {
                String str = this.f45312g;
                TXCLog.m29916e(str, "not support degree " + i);
                return;
            }
            i = 0;
        }
        this.f45322q = i;
        AbstractC12975a aVar = this.f45329x;
        if (aVar != null) {
            aVar.setVideoRotation(this.f45322q);
        }
        AbstractC12975a aVar2 = this.f45329x;
        if (aVar2 != null) {
            aVar2.setAspectRatio(this.f45303ae);
        }
    }

    /* renamed from: i */
    private void m27715i() {
        setRender(0);
    }

    public void setAutoPlay(boolean z) {
        this.f45307b = z;
    }

    public void setRate(float f) {
        String str = this.f45312g;
        TXCLog.m29917d(str, "setRate " + f);
        IMediaPlayer iMediaPlayer = this.f45317l;
        if (iMediaPlayer != null) {
            iMediaPlayer.setRate(f);
        }
        this.f45276B = f;
    }

    public void setStartTime(float f) {
        this.f45325t = (int) (f * 1000.0f);
    }

    public void setAutoRotate(boolean z) {
        this.f45298a = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.tencent.liteav.txcvodplayer.TXCVodVideoView$a */
    /* loaded from: classes5.dex */
    public static class HandlerC12972a extends Handler {

        /* renamed from: a */
        private final WeakReference<TXCVodVideoView> f45349a;

        /* renamed from: b */
        private final int f45350b = 500;

        public HandlerC12972a(TXCVodVideoView tXCVodVideoView, Looper looper) {
            super(looper);
            this.f45349a = new WeakReference<>(tXCVodVideoView);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            long j;
            long j2;
            TXCVodVideoView tXCVodVideoView = this.f45349a.get();
            if (tXCVodVideoView != null && tXCVodVideoView.f45304af != null) {
                switch (message.what) {
                    case 100:
                        float f = 0.0f;
                        IMediaPlayer unwrappedMediaPlayer = tXCVodVideoView.getUnwrappedMediaPlayer();
                        if (unwrappedMediaPlayer != null) {
                            long j3 = 0;
                            if (unwrappedMediaPlayer instanceof IjkMediaPlayer) {
                                IjkMediaPlayer ijkMediaPlayer = (IjkMediaPlayer) unwrappedMediaPlayer;
                                f = ijkMediaPlayer.getVideoOutputFramesPerSecond();
                                j3 = ijkMediaPlayer.getVideoCachedBytes() + ijkMediaPlayer.getAudioCachedBytes();
                                long bitRate = ijkMediaPlayer.getBitRate();
                                j = ijkMediaPlayer.getTcpSpeed();
                                j2 = bitRate;
                            } else if (unwrappedMediaPlayer instanceof IjkExoMediaPlayer) {
                                IjkExoMediaPlayer ijkExoMediaPlayer = (IjkExoMediaPlayer) unwrappedMediaPlayer;
                                C6032d videoDecoderCounters = ijkExoMediaPlayer.getVideoDecoderCounters();
                                if (videoDecoderCounters != null) {
                                    long currentTimeMillis = System.currentTimeMillis() - tXCVodVideoView.f45280F;
                                    int i = videoDecoderCounters.f17816e - tXCVodVideoView.f45279E;
                                    tXCVodVideoView.f45280F = System.currentTimeMillis();
                                    tXCVodVideoView.f45279E = videoDecoderCounters.f17816e;
                                    if (currentTimeMillis < 3000 && currentTimeMillis > 0 && i < 120 && i > 0) {
                                        double d = currentTimeMillis;
                                        Double.isNaN(d);
                                        double d2 = 1000.0d / d;
                                        double d3 = i;
                                        Double.isNaN(d3);
                                        tXCVodVideoView.f45281G = (int) Math.ceil(d2 * d3);
                                    }
                                }
                                f = tXCVodVideoView.f45281G;
                                j2 = ijkExoMediaPlayer.getObservedBitrate();
                                j = j2 / 8;
                            } else {
                                j2 = 0;
                                j = 0;
                            }
                            Bundle bundle = new Bundle();
                            bundle.putFloat("fps", f);
                            bundle.putLong("cachedBytes", j3);
                            bundle.putLong("bitRate", j2);
                            bundle.putLong("tcpSpeed", j);
                            tXCVodVideoView.f45304af.mo27626a(bundle);
                            removeMessages(100);
                            sendEmptyMessageDelayed(100, 500L);
                            return;
                        }
                        return;
                    case 101:
                        tXCVodVideoView.f45304af.mo27627a(message.arg1, message.getData());
                        return;
                    case 102:
                        tXCVodVideoView.m27721g();
                        tXCVodVideoView.m27751a(3006, "点播网络重连", "reconnect");
                        return;
                    case 103:
                        long currentPosition = tXCVodVideoView.getCurrentPosition();
                        Bundle bundle2 = new Bundle();
                        long bufferDuration = tXCVodVideoView.getBufferDuration();
                        long duration = tXCVodVideoView.getDuration();
                        bundle2.putInt(TXLiveConstants.EVT_PLAY_PROGRESS, (int) (currentPosition / 1000));
                        bundle2.putInt(TXLiveConstants.EVT_PLAY_DURATION, (int) (duration / 1000));
                        bundle2.putInt(TXLiveConstants.NET_STATUS_PLAYABLE_DURATION, (int) (bufferDuration / 1000));
                        bundle2.putInt(TXLiveConstants.EVT_PLAY_PROGRESS_MS, (int) currentPosition);
                        bundle2.putInt(TXLiveConstants.EVT_PLAY_DURATION_MS, (int) duration);
                        bundle2.putInt(TXLiveConstants.EVT_PLAYABLE_DURATION_MS, (int) bufferDuration);
                        tXCVodVideoView.f45304af.mo27627a(3007, bundle2);
                        if (tXCVodVideoView.f45317l != null) {
                            removeMessages(103);
                            if (tXCVodVideoView.f45328w.f45394l <= 0) {
                                tXCVodVideoView.f45328w.f45394l = 500;
                            }
                            sendEmptyMessageDelayed(103, tXCVodVideoView.f45328w.f45394l);
                            return;
                        }
                        return;
                    default:
                        return;
                }
            }
        }
    }

    /* renamed from: j */
    private void m27712j() {
        IjkExoMediaPlayer ijkExoMediaPlayer = (IjkExoMediaPlayer) getUnwrappedMediaPlayer();
        if (1 == this.f45308c && (ijkExoMediaPlayer instanceof IjkExoMediaPlayer)) {
            ijkExoMediaPlayer.getPlayer().mo50109a(ijkExoMediaPlayer.buildMediaSource(this.f45313h, null), false, false);
            if (this.f45275A == null) {
                ijkExoMediaPlayer.getPlayer().mo47426a(this.f45307b);
            } else {
                ijkExoMediaPlayer.getPlayer().mo47426a(true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m27751a(int i, String str, String str2) {
        if ((i != -3005 && i != 3010) || !this.f45306ah) {
            Message message = new Message();
            message.what = 101;
            Bundle bundle = new Bundle();
            message.arg1 = i;
            bundle.putString("description", str);
            message.setData(bundle);
            Handler handler = this.f45305ag;
            if (handler != null) {
                handler.sendMessage(message);
            }
            if (!(i == 3014 || i == 3012)) {
                String str3 = this.f45312g;
                TXCLog.m29917d(str3, "sendSimpleEvent " + i + ConstantUtils.PLACEHOLDER_STR_ONE + str2);
            }
            this.f45306ah = i == -3005 || i == 3010;
        }
    }

    public void setListener(AbstractC12983d dVar) {
        this.f45304af = dVar;
    }

    public int getVideoWidth() {
        return this.f45318m;
    }

    public int getVideoHeight() {
        return this.f45319n;
    }

    public String getServerIp() {
        return this.f45275A;
    }

    public int getPlayerType() {
        return this.f45308c;
    }

    public void setPlayerType(int i) {
        this.f45308c = i;
    }

    @AbstractC0208af
    String getUrlPathExtention() {
        Uri uri = this.f45313h;
        if (uri == null || uri.getPath() == null) {
            return "";
        }
        String path = this.f45313h.getPath();
        return path.substring(path.lastIndexOf(".") + 1, path.length());
    }

    public IMediaPlayer getUnwrappedMediaPlayer() {
        IMediaPlayer iMediaPlayer = this.f45317l;
        return iMediaPlayer instanceof TextureMediaPlayer ? ((TextureMediaPlayer) iMediaPlayer).getBackEndMediaPlayer() : iMediaPlayer;
    }

    public int getBitrateIndex() {
        IMediaPlayer iMediaPlayer = this.f45317l;
        if (iMediaPlayer != null) {
            return iMediaPlayer.getBitrateIndex();
        }
        return this.f45289O;
    }

    public void setBitrateIndex(int i) {
        String str = this.f45312g;
        TXCLog.m29917d(str, "setBitrateIndex " + i);
        if (this.f45289O != i) {
            this.f45289O = i;
            if (this.f45317l == null) {
                return;
            }
            if (this.f45328w.f45392j) {
                this.f45317l.setBitrateIndex(i);
            } else {
                m27721g();
            }
        }
    }

    public ArrayList<IjkBitrateItem> getSupportedBitrates() {
        IMediaPlayer iMediaPlayer = this.f45317l;
        if (iMediaPlayer != null) {
            return iMediaPlayer.getSupportedBitrates();
        }
        return new ArrayList<>();
    }

    public MediaInfo getMediaInfo() {
        IMediaPlayer iMediaPlayer = this.f45317l;
        if (iMediaPlayer == null) {
            return null;
        }
        return iMediaPlayer.getMediaInfo();
    }
}

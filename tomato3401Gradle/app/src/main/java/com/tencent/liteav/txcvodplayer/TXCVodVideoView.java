package com.tencent.liteav.txcvodplayer;

import android.annotation.TargetApi;
import android.content.Context;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.support.annotation.NonNull;
import android.support.v4.app.NotificationManagerCompat;
import android.util.AttributeSet;
import android.util.Log;
import android.view.Surface;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.one.tomato.entity.Ad;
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
import com.tencent.liteav.txcvodplayer.a;
import com.tencent.liteav.txcvodplayer.a.b;
import com.tencent.rtmp.TXLiveConstants;
import com.tomatolive.library.utils.ConstantUtils;
import com.zzz.ipfssdk.callback.exception.CodeState;
import java.io.File;
import java.io.FileNotFoundException;
import java.lang.ref.WeakReference;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Locale;
import org.slf4j.Marker;

/* loaded from: classes3.dex */
public class TXCVodVideoView extends FrameLayout {
    private String A;
    private com.tencent.liteav.txcvodplayer.a.a C;
    private int E;
    private long F;
    private int G;
    private int H;
    private long I;
    private int O;
    private boolean P;
    private int S;
    private d af;
    private Handler ag;
    private Uri h;
    private int m;
    private int n;
    private int o;
    private int p;
    private int q;
    private int r;
    private int s;
    private int t;
    private int u;
    private Context v;
    private c w;
    private com.tencent.liteav.txcvodplayer.a x;
    private int y;
    private int z;
    private String g = "TXCVodVideoView";
    private int i = 0;
    private int j = 0;
    private a.b k = null;
    private IMediaPlayer l = null;

    /* renamed from: a  reason: collision with root package name */
    protected boolean f1456a = true;
    private float B = 1.0f;
    private b D = b.a();

    /* renamed from: b  reason: collision with root package name */
    protected boolean f1457b = true;
    protected int c = 0;
    private boolean J = false;
    private int K = -1;
    private float L = 1.0f;
    private float M = 1.0f;
    private boolean N = false;
    IMediaPlayer.OnVideoSizeChangedListener d = new IMediaPlayer.OnVideoSizeChangedListener() { // from class: com.tencent.liteav.txcvodplayer.TXCVodVideoView.9
        @Override // com.tencent.ijk.media.player.IMediaPlayer.OnVideoSizeChangedListener
        public void onVideoSizeChanged(IMediaPlayer iMediaPlayer, int i, int i2, int i3, int i4) {
            boolean z = (TXCVodVideoView.this.n != i2 && Math.abs(TXCVodVideoView.this.n - i2) > 16) || (TXCVodVideoView.this.m != i && Math.abs(TXCVodVideoView.this.m - i) > 16);
            TXCVodVideoView.this.m = iMediaPlayer.getVideoWidth();
            TXCVodVideoView.this.n = iMediaPlayer.getVideoHeight();
            TXCVodVideoView.this.y = iMediaPlayer.getVideoSarNum();
            TXCVodVideoView.this.z = iMediaPlayer.getVideoSarDen();
            if (!(TXCVodVideoView.this.m == 0 || TXCVodVideoView.this.n == 0)) {
                if (TXCVodVideoView.this.x != null) {
                    TXCVodVideoView.this.x.setVideoSize(TXCVodVideoView.this.m, TXCVodVideoView.this.n);
                    TXCVodVideoView.this.x.setVideoSampleAspectRatio(TXCVodVideoView.this.y, TXCVodVideoView.this.z);
                }
                TXCVodVideoView.this.requestLayout();
            }
            if (z) {
                Message message = new Message();
                message.what = 101;
                message.arg1 = 3005;
                Bundle bundle = new Bundle();
                bundle.putString("description", "分辨率改变:" + TXCVodVideoView.this.m + Marker.ANY_MARKER + TXCVodVideoView.this.n);
                bundle.putInt("EVT_PARAM1", TXCVodVideoView.this.m);
                bundle.putInt("EVT_PARAM2", TXCVodVideoView.this.n);
                message.setData(bundle);
                if (TXCVodVideoView.this.ag != null) {
                    TXCVodVideoView.this.ag.sendMessage(message);
                }
            }
        }
    };
    IMediaPlayer.OnPreparedListener e = new IMediaPlayer.OnPreparedListener() { // from class: com.tencent.liteav.txcvodplayer.TXCVodVideoView.10
        @Override // com.tencent.ijk.media.player.IMediaPlayer.OnPreparedListener
        public void onPrepared(IMediaPlayer iMediaPlayer) {
            if (TXCVodVideoView.this.i == 1) {
                TXCVodVideoView.this.a(3000, "点播准备完成", "prepared");
                TXCVodVideoView tXCVodVideoView = TXCVodVideoView.this;
                if (!tXCVodVideoView.f1457b) {
                    tXCVodVideoView.j = 4;
                    TXCVodVideoView.this.f1457b = true;
                }
                TXCVodVideoView.this.i = 2;
            }
            TXCVodVideoView.this.t = 0;
            if (TXCVodVideoView.this.i == -1) {
                TXCVodVideoView.this.i = 3;
                TXCVodVideoView.this.j = 3;
            }
            if (TXCVodVideoView.this.ag != null) {
                TXCVodVideoView.this.ag.sendEmptyMessage(100);
                TXCVodVideoView.this.ag.sendEmptyMessage(103);
            }
            TXCVodVideoView.this.m = iMediaPlayer.getVideoWidth();
            TXCVodVideoView.this.n = iMediaPlayer.getVideoHeight();
            if (TXCVodVideoView.this.m == 0 || TXCVodVideoView.this.n == 0) {
                if (TXCVodVideoView.this.j == 3) {
                    TXCVodVideoView.this.b();
                }
            } else if (TXCVodVideoView.this.x != null) {
                TXCVodVideoView.this.x.setVideoSize(TXCVodVideoView.this.m, TXCVodVideoView.this.n);
                TXCVodVideoView.this.x.setVideoSampleAspectRatio(TXCVodVideoView.this.y, TXCVodVideoView.this.z);
                if ((!TXCVodVideoView.this.x.shouldWaitForResize() || (TXCVodVideoView.this.o == TXCVodVideoView.this.m && TXCVodVideoView.this.p == TXCVodVideoView.this.n)) && TXCVodVideoView.this.j == 3) {
                    TXCVodVideoView.this.b();
                }
            }
        }
    };
    private IMediaPlayer.OnCompletionListener Q = new IMediaPlayer.OnCompletionListener() { // from class: com.tencent.liteav.txcvodplayer.TXCVodVideoView.11
        @Override // com.tencent.ijk.media.player.IMediaPlayer.OnCompletionListener
        public void onCompletion(IMediaPlayer iMediaPlayer) {
            TXCVodVideoView tXCVodVideoView = TXCVodVideoView.this;
            if (tXCVodVideoView.c != 1 || tXCVodVideoView.j != -1) {
                TXCVodVideoView.this.i = 5;
                TXCVodVideoView.this.j = 5;
                TXCVodVideoView.this.a(3004, "播放完成", "play end");
            }
        }
    };
    private IMediaPlayer.OnInfoListener R = new IMediaPlayer.OnInfoListener() { // from class: com.tencent.liteav.txcvodplayer.TXCVodVideoView.12
        @Override // com.tencent.ijk.media.player.IMediaPlayer.OnInfoListener
        public boolean onInfo(IMediaPlayer iMediaPlayer, int i, int i2) {
            if (i == 3) {
                TXCLog.d(TXCVodVideoView.this.g, "MEDIA_INFO_VIDEO_RENDERING_START:");
                if (!TXCVodVideoView.this.P) {
                    TXCVodVideoView.this.a((int) CodeState.CODES.CODE_QUERY_RESOURCE_NORMAL, "点播显示首帧画面", "render start");
                    if (TXCVodVideoView.this.c == 1) {
                        new Thread(new Runnable() { // from class: com.tencent.liteav.txcvodplayer.TXCVodVideoView.12.1
                            @Override // java.lang.Runnable
                            public void run() {
                                try {
                                    InetAddress byName = InetAddress.getByName(TXCVodVideoView.this.h.getHost());
                                    TXCVodVideoView.this.A = byName.getHostAddress();
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                            }
                        }).start();
                    }
                }
                TXCVodVideoView tXCVodVideoView = TXCVodVideoView.this;
                tXCVodVideoView.setRate(tXCVodVideoView.B);
                TXCVodVideoView tXCVodVideoView2 = TXCVodVideoView.this;
                if (tXCVodVideoView2.c == 1) {
                    tXCVodVideoView2.a(3016, "缓冲结束", "loading end");
                    if (TXCVodVideoView.this.j == 3 && TXCVodVideoView.this.P) {
                        TXCVodVideoView.this.a(3001, "播放开始", "playing");
                    }
                }
                TXCVodVideoView.this.P = true;
            } else if (i == 10011) {
                TXCVodVideoView.this.a((int) CodeState.CODES.CODE_QUERY_RESOURCE_ILLEGAL_MALFORMED_URL_ERR, "收到视频数据", "first video packet");
            } else if (i == 901) {
                TXCLog.d(TXCVodVideoView.this.g, "MEDIA_INFO_UNSUPPORTED_SUBTITLE:");
            } else if (i == 902) {
                TXCLog.d(TXCVodVideoView.this.g, "MEDIA_INFO_SUBTITLE_TIMED_OUT:");
            } else if (i == 10001) {
                TXCLog.d(TXCVodVideoView.this.g, "MEDIA_INFO_VIDEO_ROTATION_CHANGED: " + i2);
                TXCVodVideoView.this.r = i2;
                TXCVodVideoView tXCVodVideoView3 = TXCVodVideoView.this;
                if (tXCVodVideoView3.f1456a && tXCVodVideoView3.r > 0) {
                    TXCVodVideoView tXCVodVideoView4 = TXCVodVideoView.this;
                    tXCVodVideoView4.q = tXCVodVideoView4.r;
                    if (TXCVodVideoView.this.x != null) {
                        TXCVodVideoView.this.x.setVideoRotation(TXCVodVideoView.this.q);
                    }
                }
                TXCVodVideoView.this.a((int) CodeState.CODES.CODE_QUERY_RESOURCE_HTTP_REQUEST_ERR, "视频角度 " + TXCVodVideoView.this.r, "rotation " + TXCVodVideoView.this.r);
            } else if (i != 10002) {
                switch (i) {
                    case 700:
                        TXCLog.d(TXCVodVideoView.this.g, "MEDIA_INFO_VIDEO_TRACK_LAGGING:");
                        break;
                    case 701:
                        TXCLog.d(TXCVodVideoView.this.g, "MEDIA_INFO_BUFFERING_START:");
                        TXCVodVideoView.this.a(3003, "缓冲开始", "loading start");
                        break;
                    case 702:
                        TXCLog.d(TXCVodVideoView.this.g, "MEDIA_INFO_BUFFERING_END: eof " + i2);
                        if (i2 == 0 || TXCVodVideoView.this.h == null || TXCVodVideoView.this.h.getPath() == null || !TXCVodVideoView.this.h.getPath().endsWith(IjkMediaMeta.IJKM_KEY_M3U8)) {
                            TXCVodVideoView.this.a(3016, "缓冲结束", "loading end");
                            if (TXCVodVideoView.this.j == 3) {
                                TXCVodVideoView.this.a(3001, "播放开始", "playing");
                                break;
                            }
                        }
                        break;
                    case 703:
                        TXCLog.d(TXCVodVideoView.this.g, "MEDIA_INFO_NETWORK_BANDWIDTH: " + i2);
                        break;
                    default:
                        switch (i) {
                            case 800:
                                TXCLog.d(TXCVodVideoView.this.g, "MEDIA_INFO_BAD_INTERLEAVING:");
                                break;
                            case 801:
                                TXCLog.d(TXCVodVideoView.this.g, "MEDIA_INFO_NOT_SEEKABLE:");
                                break;
                            case 802:
                                TXCLog.d(TXCVodVideoView.this.g, "MEDIA_INFO_METADATA_UPDATE:");
                                break;
                        }
                }
            } else {
                TXCLog.d(TXCVodVideoView.this.g, "MEDIA_INFO_AUDIO_RENDERING_START:");
            }
            return true;
        }
    };
    private IMediaPlayer.OnErrorListener T = new IMediaPlayer.OnErrorListener() { // from class: com.tencent.liteav.txcvodplayer.TXCVodVideoView.13
        @Override // com.tencent.ijk.media.player.IMediaPlayer.OnErrorListener
        public boolean onError(IMediaPlayer iMediaPlayer, int i, int i2) {
            String str = TXCVodVideoView.this.g;
            TXCLog.e(str, "onError: " + i + "," + i2);
            TXCVodVideoView.this.i = -1;
            TXCVodVideoView.this.j = -1;
            if (i == -1004 && i2 == -3003) {
                TXCVodVideoView.this.a(i2, "文件不存在", "file not exist");
                TXCVodVideoView.this.c();
                return true;
            }
            if (TXCVodVideoView.this.I != TXCVodVideoView.this.getCurrentPosition()) {
                TXCVodVideoView.this.S = 0;
            }
            TXCVodVideoView tXCVodVideoView = TXCVodVideoView.this;
            tXCVodVideoView.I = tXCVodVideoView.getCurrentPosition();
            if (TXCVodVideoView.r(TXCVodVideoView.this) >= TXCVodVideoView.this.w.f1487a) {
                TXCVodVideoView.this.a(-3002, "网络断开，播放错误", "disconnect");
                TXCVodVideoView.this.c();
            } else if (TXCVodVideoView.this.ag != null) {
                TXCVodVideoView.this.ag.sendEmptyMessageDelayed(102, TXCVodVideoView.this.w.f1488b * 1000.0f);
            }
            return true;
        }
    };
    private IMediaPlayer.OnHevcVideoDecoderErrorListener U = new IMediaPlayer.OnHevcVideoDecoderErrorListener() { // from class: com.tencent.liteav.txcvodplayer.TXCVodVideoView.14
        @Override // com.tencent.ijk.media.player.IMediaPlayer.OnHevcVideoDecoderErrorListener
        public void onHevcVideoDecoderError(IMediaPlayer iMediaPlayer) {
            Log.d(TXCVodVideoView.this.g, "onHevcVideoDecoderError");
            TXCVodVideoView.this.a(-3005, "点播H265解码失败", "hevc decode fail");
        }
    };
    private IMediaPlayer.OnVideoDecoderErrorListener V = new IMediaPlayer.OnVideoDecoderErrorListener() { // from class: com.tencent.liteav.txcvodplayer.TXCVodVideoView.15
        @Override // com.tencent.ijk.media.player.IMediaPlayer.OnVideoDecoderErrorListener
        public void onVideoDecoderError(IMediaPlayer iMediaPlayer) {
            Log.d(TXCVodVideoView.this.g, "onVideoDecoderError");
            if (TXCVodVideoView.this.i != 4) {
                TXCVodVideoView.this.a((int) CodeState.CODES.CODE_QUERY_RESOURCE_NO_HANDLER, "点播解码失败", "decode fail");
            }
            if (!TXCVodVideoView.this.P && TXCVodVideoView.this.w.d) {
                TXCVodVideoView.this.w.d = false;
                TXCVodVideoView.this.g();
            }
        }
    };
    private IMediaPlayer.OnBufferingUpdateListener W = new IMediaPlayer.OnBufferingUpdateListener() { // from class: com.tencent.liteav.txcvodplayer.TXCVodVideoView.2
        @Override // com.tencent.ijk.media.player.IMediaPlayer.OnBufferingUpdateListener
        public void onBufferingUpdate(IMediaPlayer iMediaPlayer, int i) {
            TXCVodVideoView.this.s = i;
        }
    };
    private IMediaPlayer.OnSeekCompleteListener aa = new IMediaPlayer.OnSeekCompleteListener() { // from class: com.tencent.liteav.txcvodplayer.TXCVodVideoView.3
        @Override // com.tencent.ijk.media.player.IMediaPlayer.OnSeekCompleteListener
        public void onSeekComplete(IMediaPlayer iMediaPlayer) {
            TXCLog.v(TXCVodVideoView.this.g, "seek complete");
            TXCVodVideoView.this.J = false;
            if (TXCVodVideoView.this.K >= 0) {
                TXCVodVideoView tXCVodVideoView = TXCVodVideoView.this;
                tXCVodVideoView.a(tXCVodVideoView.K);
            }
        }
    };
    private IMediaPlayer.OnTimedTextListener ab = new IMediaPlayer.OnTimedTextListener() { // from class: com.tencent.liteav.txcvodplayer.TXCVodVideoView.4
        @Override // com.tencent.ijk.media.player.IMediaPlayer.OnTimedTextListener
        public void onTimedText(IMediaPlayer iMediaPlayer, IjkTimedText ijkTimedText) {
        }
    };
    private IjkMediaPlayer.OnNativeInvokeListener ac = new IjkMediaPlayer.OnNativeInvokeListener() { // from class: com.tencent.liteav.txcvodplayer.TXCVodVideoView.5
        @Override // com.tencent.ijk.media.player.IjkMediaPlayer.OnNativeInvokeListener
        public boolean onNativeInvoke(int i, Bundle bundle) {
            if (i == 131074) {
                TXCVodVideoView.this.A = bundle.getString("ip");
                TXCVodVideoView.this.a((int) CodeState.CODES.CODE_QUERY_RESOURCE_UNEXPECTED_CODE_ERR, "CTRL_DID_TCP_OPEN", "tcp open");
                return true;
            } else if (i != 131106) {
                return false;
            } else {
                TXCVodVideoView.this.a((int) CodeState.CODES.CODE_QUERY_DATA_BROKEN, "PLAYER_EVENT_DNS_RESOLVED", "dns resolved");
                return true;
            }
        }
    };
    private IMediaPlayer.OnHLSKeyErrorListener ad = new IMediaPlayer.OnHLSKeyErrorListener() { // from class: com.tencent.liteav.txcvodplayer.TXCVodVideoView.6
        @Override // com.tencent.ijk.media.player.IMediaPlayer.OnHLSKeyErrorListener
        public void onHLSKeyError(IMediaPlayer iMediaPlayer) {
            Log.e(TXCVodVideoView.this.g, "onHLSKeyError");
            TXCVodVideoView.this.a(-3004, CodeState.MSGS.MSG_HLS_DECRET_ERROR, "hls key error");
            if (TXCVodVideoView.this.l != null) {
                TXCVodVideoView.this.l.stop();
                TXCVodVideoView.this.l.release();
                TXCVodVideoView.this.l = null;
            }
            TXCVodVideoView.this.i = -1;
            TXCVodVideoView.this.j = -1;
        }
    };
    a.AbstractC0092a f = new a.AbstractC0092a() { // from class: com.tencent.liteav.txcvodplayer.TXCVodVideoView.7
        @Override // com.tencent.liteav.txcvodplayer.a.AbstractC0092a
        public void a(@NonNull a.b bVar, int i, int i2, int i3) {
            if (bVar.a() != TXCVodVideoView.this.x) {
                TXCLog.e(TXCVodVideoView.this.g, "onSurfaceChanged: unmatched render callback\n");
                return;
            }
            TXCLog.d(TXCVodVideoView.this.g, "onSurfaceChanged");
            TXCVodVideoView.this.o = i2;
            TXCVodVideoView.this.p = i3;
            boolean z = true;
            boolean z2 = TXCVodVideoView.this.j == 3;
            if (TXCVodVideoView.this.x.shouldWaitForResize() && !(TXCVodVideoView.this.m == i2 && TXCVodVideoView.this.n == i3)) {
                z = false;
            }
            if (TXCVodVideoView.this.l != null && z2 && z && TXCVodVideoView.this.j == 3) {
                TXCVodVideoView.this.b();
            }
        }

        @Override // com.tencent.liteav.txcvodplayer.a.AbstractC0092a
        public void a(@NonNull a.b bVar, int i, int i2) {
            if (bVar.a() != TXCVodVideoView.this.x) {
                TXCLog.e(TXCVodVideoView.this.g, "onSurfaceCreated: unmatched render callback\n");
                return;
            }
            TXCLog.d(TXCVodVideoView.this.g, "onSurfaceCreated");
            TXCVodVideoView.this.k = bVar;
            if (TXCVodVideoView.this.l != null) {
                TXCVodVideoView tXCVodVideoView = TXCVodVideoView.this;
                tXCVodVideoView.a(tXCVodVideoView.l, bVar);
                return;
            }
            TXCVodVideoView.this.f();
        }

        @Override // com.tencent.liteav.txcvodplayer.a.AbstractC0092a
        public void a(@NonNull a.b bVar) {
            if (bVar.a() != TXCVodVideoView.this.x) {
                TXCLog.e(TXCVodVideoView.this.g, "onSurfaceDestroyed: unmatched render callback\n");
                return;
            }
            TXCLog.d(TXCVodVideoView.this.g, "onSurfaceDestroyed");
            TXCVodVideoView.this.k = null;
            if (TXCVodVideoView.this.l != null) {
                TXCVodVideoView.this.l.setSurface(null);
            }
            TXCVodVideoView.this.a();
        }
    };
    private int ae = 0;
    private boolean ah = false;

    static /* synthetic */ int r(TXCVodVideoView tXCVodVideoView) {
        int i = tXCVodVideoView.S;
        tXCVodVideoView.S = i + 1;
        return i;
    }

    public int getMetaRotationDegree() {
        return this.r;
    }

    public TXCVodVideoView(Context context) {
        super(context);
        a(context);
    }

    public TXCVodVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public TXCVodVideoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a(context);
    }

    private void a(Context context) {
        this.v = context.getApplicationContext();
        this.w = new c();
        i();
        this.m = 0;
        this.n = 0;
        setFocusable(true);
        setFocusableInTouchMode(true);
        requestFocus();
        this.i = 0;
        this.j = 0;
        Looper mainLooper = Looper.getMainLooper();
        if (mainLooper != null) {
            this.ag = new a(this, mainLooper);
        } else {
            this.ag = null;
        }
    }

    public void setRenderView(com.tencent.liteav.txcvodplayer.a aVar) {
        int i;
        int i2;
        String str = this.g;
        TXCLog.d(str, "setRenderView " + aVar);
        if (this.x != null) {
            IMediaPlayer iMediaPlayer = this.l;
            if (iMediaPlayer != null) {
                iMediaPlayer.setDisplay(null);
            }
            View view = this.x.getView();
            this.x.removeRenderCallback(this.f);
            this.x = null;
            if (view.getParent() == this) {
                removeView(view);
            }
        }
        if (aVar != null) {
            this.x = aVar;
            aVar.setAspectRatio(this.ae);
            int i3 = this.m;
            if (i3 > 0 && (i2 = this.n) > 0) {
                aVar.setVideoSize(i3, i2);
            }
            int i4 = this.y;
            if (i4 > 0 && (i = this.z) > 0) {
                aVar.setVideoSampleAspectRatio(i4, i);
            }
            View view2 = this.x.getView();
            view2.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 17));
            if (view2.getParent() == null) {
                addView(view2);
            }
            this.x.addRenderCallback(this.f);
            this.x.setVideoRotation(this.q);
        }
    }

    public void setRender(int i) {
        if (i == 0) {
            setRenderView(null);
        } else if (i == 1) {
            setRenderView(new SurfaceRenderView(this.v));
        } else if (i != 2) {
            TXCLog.e(this.g, String.format(Locale.getDefault(), "invalid render %d\n", Integer.valueOf(i)));
        } else {
            TextureRenderView textureRenderView = new TextureRenderView(this.v);
            if (this.l != null) {
                textureRenderView.getSurfaceHolder().a(this.l);
                textureRenderView.setVideoSize(this.l.getVideoWidth(), this.l.getVideoHeight());
                textureRenderView.setVideoSampleAspectRatio(this.l.getVideoSarNum(), this.l.getVideoSarDen());
                textureRenderView.setAspectRatio(this.ae);
            }
            setRenderView(textureRenderView);
        }
    }

    public void setTextureRenderView(TextureRenderView textureRenderView) {
        String str = this.g;
        TXCLog.d(str, "setTextureRenderView " + textureRenderView);
        if (this.l != null) {
            textureRenderView.getSurfaceHolder().a(this.l);
            textureRenderView.setVideoSize(this.l.getVideoWidth(), this.l.getVideoHeight());
            textureRenderView.setVideoSampleAspectRatio(this.l.getVideoSarNum(), this.l.getVideoSarDen());
            textureRenderView.setAspectRatio(this.ae);
        }
        setRenderView(textureRenderView);
    }

    public void setRenderSurface(final Surface surface) {
        this.k = new a.b() { // from class: com.tencent.liteav.txcvodplayer.TXCVodVideoView.1
            @Override // com.tencent.liteav.txcvodplayer.a.b
            public void a(IMediaPlayer iMediaPlayer) {
                iMediaPlayer.setSurface(surface);
            }

            @Override // com.tencent.liteav.txcvodplayer.a.b
            @NonNull
            public com.tencent.liteav.txcvodplayer.a a() {
                return TXCVodVideoView.this.x;
            }
        };
        IMediaPlayer iMediaPlayer = this.l;
        if (iMediaPlayer != null) {
            a(iMediaPlayer, this.k);
        }
    }

    public void setVideoPath(String str) {
        setVideoURI(Uri.parse(str));
    }

    public void setVideoURI(Uri uri) {
        this.h = uri;
        this.u = 0;
        this.H = 0;
        this.S = 0;
        this.A = null;
        String str = this.g;
        TXCLog.d(str, "setVideoURI " + uri);
        f();
        requestLayout();
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(23)
    public boolean f() {
        IjkMediaPlayer ijkMediaPlayer;
        IjkMediaPlayer ijkMediaPlayer2;
        TXCLog.d(this.g, "openVideo");
        if (this.h == null) {
            return false;
        }
        if (this.k == null && this.f1457b) {
            return false;
        }
        a(false);
        ((AudioManager) this.v.getSystemService("audio")).requestAudioFocus(null, 3, 1);
        try {
            String uri = this.h.toString();
            if (uri.startsWith("/") && !new File(uri).exists()) {
                throw new FileNotFoundException();
            }
            int i = this.c;
            if (i == 1) {
                IjkExoMediaPlayer ijkExoMediaPlayer = new IjkExoMediaPlayer(this.v);
                TXCLog.i(this.g, "exo media player " + ijkExoMediaPlayer);
                ijkMediaPlayer = ijkExoMediaPlayer;
            } else if (i != 2) {
                if (this.h != null) {
                    IjkMediaPlayer ijkMediaPlayer3 = new IjkMediaPlayer(new IjkLibLoader() { // from class: com.tencent.liteav.txcvodplayer.TXCVodVideoView.8
                        @Override // com.tencent.ijk.media.player.IjkLibLoader
                        public void loadLibrary(String str) throws UnsatisfiedLinkError, SecurityException {
                            com.tencent.liteav.basic.util.b.a(str);
                        }
                    });
                    IjkMediaPlayer.native_setLogLevel(3);
                    ijkMediaPlayer3.setOnNativeInvokeListener(this.ac);
                    long j = 1;
                    if (this.w.d) {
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
                    if (!this.f1457b || this.j == 4) {
                        ijkMediaPlayer3.setOption(4, "start-on-prepared", 0L);
                    } else {
                        ijkMediaPlayer3.setOption(4, "start-on-prepared", 1L);
                    }
                    ijkMediaPlayer3.setOption(4, "load-on-prepared", 1L);
                    ijkMediaPlayer3.setOption(1, "http-detect-range-support", 0L);
                    ijkMediaPlayer3.setOption(2, "skip_loop_filter", 0L);
                    ijkMediaPlayer3.setOption(2, "skip_frame", 0L);
                    ijkMediaPlayer3.setOption(1, "timeout", (int) (this.w.c * 1000.0f * 1000.0f));
                    ijkMediaPlayer3.setOption(1, "reconnect", 1L);
                    ijkMediaPlayer3.setOption(1, "analyzeduration", 90000000L);
                    ijkMediaPlayer3.setOption(4, "enable-accurate-seek", this.w.i ? 1L : 0L);
                    if (this.w.j) {
                        j = 0;
                    }
                    ijkMediaPlayer3.setOption(4, "disable-bitrate-sync", j);
                    ijkMediaPlayer3.setOption(1, "dns_cache_timeout", 0L);
                    ijkMediaPlayer3.setOption(1, "cache_max_capacity", 2147483647L);
                    if (this.t > 0) {
                        ijkMediaPlayer3.setOption(4, "seek-at-start", this.t);
                        TXCLog.d(this.g, "ijk start time " + this.t);
                    }
                    if (this.w.h != null) {
                        String str = null;
                        for (String str2 : this.w.h.keySet()) {
                            str = str == null ? String.format("%s: %s", str2, this.w.h.get(str2)) : str + "\r\n" + String.format("%s: %s", str2, this.w.h.get(str2));
                        }
                        ijkMediaPlayer3.setOption(1, "headers", str);
                    }
                    ijkMediaPlayer3.setBitrateIndex(this.O);
                    IjkMediaPlayer.native_setLogLevel(5);
                    ijkMediaPlayer2 = ijkMediaPlayer3;
                    if (this.w.e != null) {
                        ijkMediaPlayer2 = ijkMediaPlayer3;
                        if (this.D.d(uri)) {
                            this.D.b(this.w.e);
                            this.D.a(this.w.f);
                            this.C = this.D.c(uri);
                            ijkMediaPlayer2 = ijkMediaPlayer3;
                            if (this.C != null) {
                                if (this.C.a() != null) {
                                    ijkMediaPlayer3.setOption(1, "cache_file_path", this.C.a());
                                    uri = "ijkio:cache:ffio:" + this.h.toString();
                                    ijkMediaPlayer2 = ijkMediaPlayer3;
                                } else {
                                    ijkMediaPlayer2 = ijkMediaPlayer3;
                                    if (this.C.b() != null) {
                                        ijkMediaPlayer3.setOption(1, "cache_db_path", this.C.b());
                                        uri = "ijkhlscache:" + this.h.toString();
                                        ijkMediaPlayer2 = ijkMediaPlayer3;
                                    }
                                }
                            }
                        }
                    }
                } else {
                    ijkMediaPlayer2 = null;
                }
                TXCLog.i(this.g, "ijk media player " + ijkMediaPlayer2);
                ijkMediaPlayer = ijkMediaPlayer2;
            } else {
                AndroidMediaPlayer androidMediaPlayer = new AndroidMediaPlayer();
                TXCLog.i(this.g, "android media player " + androidMediaPlayer);
                ijkMediaPlayer = androidMediaPlayer;
            }
            this.l = new TextureMediaPlayer(ijkMediaPlayer);
            this.l.setDataSource(uri);
            this.l.setOnPreparedListener(this.e);
            this.l.setOnVideoSizeChangedListener(this.d);
            this.l.setOnCompletionListener(this.Q);
            this.l.setOnErrorListener(this.T);
            this.l.setOnInfoListener(this.R);
            this.l.setOnBufferingUpdateListener(this.W);
            this.l.setOnSeekCompleteListener(this.aa);
            this.l.setOnTimedTextListener(this.ab);
            this.l.setOnHLSKeyErrorListener(this.ad);
            this.l.setOnHevcVideoDecoderErrorListener(this.U);
            this.l.setOnVideoDecoderErrorListener(this.V);
            this.s = 0;
            a(this.l, this.k);
            this.l.setAudioStreamType(3);
            this.l.setScreenOnWhilePlaying(true);
            this.l.prepareAsync();
            setMute(this.N);
            this.i = 1;
        } catch (FileNotFoundException unused) {
            this.i = -1;
            this.j = -1;
            this.T.onError(this.l, -1004, -3003);
        } catch (Exception e) {
            TXCLog.w(this.g, e.toString());
            this.i = -1;
            this.j = -1;
            this.T.onError(this.l, 1, 0);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(IMediaPlayer iMediaPlayer, a.b bVar) {
        if (iMediaPlayer != null) {
            if (bVar == null) {
                iMediaPlayer.setDisplay(null);
                return;
            }
            TXCLog.d(this.g, "bindSurfaceHolder");
            bVar.a(iMediaPlayer);
        }
    }

    void a() {
        IMediaPlayer iMediaPlayer = this.l;
        if (iMediaPlayer != null) {
            iMediaPlayer.setDisplay(null);
        }
    }

    void a(boolean z) {
        if (this.l != null) {
            String str = this.g;
            TXCLog.d(str, "release player " + this.l);
            this.l.reset();
            this.l.release();
            this.l = null;
            this.i = 0;
            if (z) {
                this.j = 0;
                this.m = 0;
                this.n = 0;
            }
            ((AudioManager) this.v.getSystemService("audio")).abandonAudioFocus(null);
        }
    }

    public void b() {
        TXCLog.i(this.g, Ad.TYPE_START);
        if (h()) {
            if (this.c == 1 && this.i == 5) {
                this.H = 0;
                this.l.seekTo(0L);
            }
            this.l.start();
            if (this.i != 3 && !this.J) {
                this.i = 3;
                a(3001, "播放开始", "playing");
            }
        }
        this.j = 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        IMediaPlayer iMediaPlayer;
        TXCLog.d(this.g, "replay");
        int i = this.c;
        if (i == 0) {
            if (this.t == 0 && (iMediaPlayer = this.l) != null && this.u > 0) {
                this.t = (int) iMediaPlayer.getCurrentPosition();
            }
            if (!f()) {
                a(false);
            }
        } else if (i == 1) {
            j();
        }
    }

    public void c() {
        if (this.l != null) {
            if (this.C != null) {
                if (getDuration() <= 0) {
                    this.D.a(this.C.d(), true);
                } else {
                    this.D.a(this.C.d(), false);
                }
                this.C = null;
            }
            this.l.stop();
            this.l.release();
            this.l = null;
            this.h = null;
            this.m = 0;
            this.n = 0;
            this.B = 1.0f;
            this.J = false;
            this.K = -1;
            this.i = 0;
            this.j = 0;
            this.P = false;
            this.O = 0;
            ((AudioManager) this.v.getSystemService("audio")).abandonAudioFocus(null);
        }
        Handler handler = this.ag;
        if (handler != null) {
            handler.removeMessages(102);
        }
        TXCLog.i(this.g, "stop");
    }

    public void d() {
        this.j = 4;
        TXCLog.i(this.g, "pause");
        if (h() && this.l.isPlaying()) {
            this.l.pause();
            this.i = 4;
        }
    }

    public int getDuration() {
        IMediaPlayer iMediaPlayer = this.l;
        if (iMediaPlayer != null && this.u < 1) {
            this.u = (int) iMediaPlayer.getDuration();
        }
        return this.u;
    }

    public int getCurrentPosition() {
        int i;
        if (this.c == 0) {
            if (this.J && (i = this.K) >= 0) {
                return i;
            }
            int i2 = this.t;
            if (i2 > 0) {
                return i2;
            }
        }
        IMediaPlayer iMediaPlayer = this.l;
        if (iMediaPlayer == null) {
            return 0;
        }
        int currentPosition = (int) iMediaPlayer.getCurrentPosition();
        if (currentPosition <= 1) {
            return Math.max(currentPosition, this.H);
        }
        this.H = currentPosition;
        return currentPosition;
    }

    public void a(int i) {
        String str = this.g;
        TXCLog.d(str, "seek to " + i);
        if (getUrlPathExtention().equals(IjkMediaMeta.IJKM_KEY_M3U8)) {
            i = Math.min(i, getDuration() + NotificationManagerCompat.IMPORTANCE_UNSPECIFIED);
        }
        if (i >= 0 && h()) {
            if (i > getDuration()) {
                i = getDuration();
            }
            if (this.J) {
                this.K = i;
            } else {
                this.K = -1;
                this.l.seekTo(i);
            }
            if (this.c == 0) {
                this.J = true;
            }
        }
    }

    public void setMute(boolean z) {
        this.N = z;
        IMediaPlayer iMediaPlayer = this.l;
        if (iMediaPlayer != null) {
            if (z) {
                iMediaPlayer.setVolume(0.0f, 0.0f);
            } else {
                iMediaPlayer.setVolume(this.L, this.M);
            }
        }
    }

    public boolean e() {
        return h() && this.l.isPlaying() && this.i != 4;
    }

    public int getBufferDuration() {
        if (this.l == null) {
            return 0;
        }
        IMediaPlayer unwrappedMediaPlayer = getUnwrappedMediaPlayer();
        try {
            if (1 == this.c && (unwrappedMediaPlayer instanceof IjkExoMediaPlayer)) {
                this.s = ((IjkExoMediaPlayer) unwrappedMediaPlayer).getBufferedPercentage();
            }
        } catch (NoClassDefFoundError unused) {
        }
        int duration = (this.s * getDuration()) / 100;
        if (duration < getCurrentPosition()) {
            duration = getCurrentPosition();
        }
        return Math.abs(getDuration() - duration) < 1000 ? getDuration() : duration;
    }

    private boolean h() {
        int i;
        return (this.l == null || (i = this.i) == -1 || i == 0 || i == 1) ? false : true;
    }

    public void setConfig(c cVar) {
        if (cVar != null) {
            this.w = cVar;
            this.D.a(this.w.k);
        }
    }

    public void setRenderMode(int i) {
        this.ae = i;
        com.tencent.liteav.txcvodplayer.a aVar = this.x;
        if (aVar != null) {
            aVar.setAspectRatio(this.ae);
        }
        com.tencent.liteav.txcvodplayer.a aVar2 = this.x;
        if (aVar2 != null) {
            aVar2.setVideoRotation(this.q);
        }
    }

    public void setVideoRotationDegree(int i) {
        if (!(i == 0 || i == 90 || i == 180 || i == 270)) {
            if (i != 360) {
                String str = this.g;
                TXCLog.e(str, "not support degree " + i);
                return;
            }
            i = 0;
        }
        this.q = i;
        com.tencent.liteav.txcvodplayer.a aVar = this.x;
        if (aVar != null) {
            aVar.setVideoRotation(this.q);
        }
        com.tencent.liteav.txcvodplayer.a aVar2 = this.x;
        if (aVar2 != null) {
            aVar2.setAspectRatio(this.ae);
        }
    }

    private void i() {
        setRender(0);
    }

    public void setAutoPlay(boolean z) {
        this.f1457b = z;
    }

    public void setRate(float f) {
        String str = this.g;
        TXCLog.d(str, "setRate " + f);
        IMediaPlayer iMediaPlayer = this.l;
        if (iMediaPlayer != null) {
            iMediaPlayer.setRate(f);
        }
        this.B = f;
    }

    public void setStartTime(float f) {
        this.t = (int) (f * 1000.0f);
    }

    public void setAutoRotate(boolean z) {
        this.f1456a = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public static class a extends Handler {

        /* renamed from: a  reason: collision with root package name */
        private final WeakReference<TXCVodVideoView> f1475a;

        /* renamed from: b  reason: collision with root package name */
        private final int f1476b = 500;

        public a(TXCVodVideoView tXCVodVideoView, Looper looper) {
            super(looper);
            this.f1475a = new WeakReference<>(tXCVodVideoView);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            long j;
            long j2;
            TXCVodVideoView tXCVodVideoView = this.f1475a.get();
            if (tXCVodVideoView != null && tXCVodVideoView.af != null) {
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
                                long tcpSpeed = ijkMediaPlayer.getTcpSpeed();
                                j2 = bitRate;
                                j = tcpSpeed;
                            } else if (unwrappedMediaPlayer instanceof IjkExoMediaPlayer) {
                                IjkExoMediaPlayer ijkExoMediaPlayer = (IjkExoMediaPlayer) unwrappedMediaPlayer;
                                DecoderCounters videoDecoderCounters = ijkExoMediaPlayer.getVideoDecoderCounters();
                                if (videoDecoderCounters != null) {
                                    long currentTimeMillis = System.currentTimeMillis() - tXCVodVideoView.F;
                                    int i = videoDecoderCounters.renderedOutputBufferCount - tXCVodVideoView.E;
                                    tXCVodVideoView.F = System.currentTimeMillis();
                                    tXCVodVideoView.E = videoDecoderCounters.renderedOutputBufferCount;
                                    if (currentTimeMillis < 3000 && currentTimeMillis > 0 && i < 120 && i > 0) {
                                        tXCVodVideoView.G = (int) Math.ceil((1000.0d / currentTimeMillis) * i);
                                    }
                                }
                                f = tXCVodVideoView.G;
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
                            tXCVodVideoView.af.a(bundle);
                            removeMessages(100);
                            sendEmptyMessageDelayed(100, 500L);
                            return;
                        }
                        return;
                    case 101:
                        tXCVodVideoView.af.a(message.arg1, message.getData());
                        return;
                    case 102:
                        tXCVodVideoView.g();
                        tXCVodVideoView.a((int) CodeState.CODES.CODE_QUERY_RESOURCE_P2P_DISABLE, "点播网络重连", "reconnect");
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
                        tXCVodVideoView.af.a(CodeState.CODES.CODE_QUERY_RESOURCE_PARAM_ERROR, bundle2);
                        if (tXCVodVideoView.l != null) {
                            removeMessages(103);
                            if (tXCVodVideoView.w.l <= 0) {
                                tXCVodVideoView.w.l = 500;
                            }
                            sendEmptyMessageDelayed(103, tXCVodVideoView.w.l);
                            return;
                        }
                        return;
                    default:
                        return;
                }
            }
        }
    }

    private void j() {
        IjkExoMediaPlayer ijkExoMediaPlayer = (IjkExoMediaPlayer) getUnwrappedMediaPlayer();
        if (1 == this.c && (ijkExoMediaPlayer instanceof IjkExoMediaPlayer)) {
            ijkExoMediaPlayer.getPlayer().prepare(ijkExoMediaPlayer.buildMediaSource(this.h, null), false, false);
            if (this.A == null) {
                ijkExoMediaPlayer.getPlayer().setPlayWhenReady(this.f1457b);
            } else {
                ijkExoMediaPlayer.getPlayer().setPlayWhenReady(true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, String str, String str2) {
        if ((i != -3005 && i != 3010) || !this.ah) {
            Message message = new Message();
            message.what = 101;
            Bundle bundle = new Bundle();
            message.arg1 = i;
            bundle.putString("description", str);
            message.setData(bundle);
            Handler handler = this.ag;
            if (handler != null) {
                handler.sendMessage(message);
            }
            if (!(i == 3014 || i == 3012)) {
                String str3 = this.g;
                TXCLog.d(str3, "sendSimpleEvent " + i + ConstantUtils.PLACEHOLDER_STR_ONE + str2);
            }
            this.ah = i == -3005 || i == 3010;
        }
    }

    public void setListener(d dVar) {
        this.af = dVar;
    }

    public int getVideoWidth() {
        return this.m;
    }

    public int getVideoHeight() {
        return this.n;
    }

    public String getServerIp() {
        return this.A;
    }

    public int getPlayerType() {
        return this.c;
    }

    public void setPlayerType(int i) {
        this.c = i;
    }

    @NonNull
    String getUrlPathExtention() {
        Uri uri = this.h;
        if (uri == null || uri.getPath() == null) {
            return "";
        }
        String path = this.h.getPath();
        return path.substring(path.lastIndexOf(".") + 1, path.length());
    }

    public IMediaPlayer getUnwrappedMediaPlayer() {
        IMediaPlayer iMediaPlayer = this.l;
        return iMediaPlayer instanceof TextureMediaPlayer ? ((TextureMediaPlayer) iMediaPlayer).getBackEndMediaPlayer() : iMediaPlayer;
    }

    public int getBitrateIndex() {
        IMediaPlayer iMediaPlayer = this.l;
        if (iMediaPlayer != null) {
            return iMediaPlayer.getBitrateIndex();
        }
        return this.O;
    }

    public void setBitrateIndex(int i) {
        String str = this.g;
        TXCLog.d(str, "setBitrateIndex " + i);
        if (this.O != i) {
            this.O = i;
            IMediaPlayer iMediaPlayer = this.l;
            if (iMediaPlayer == null) {
                return;
            }
            if (this.w.j) {
                iMediaPlayer.setBitrateIndex(i);
            } else {
                g();
            }
        }
    }

    public ArrayList<IjkBitrateItem> getSupportedBitrates() {
        IMediaPlayer iMediaPlayer = this.l;
        if (iMediaPlayer != null) {
            return iMediaPlayer.getSupportedBitrates();
        }
        return new ArrayList<>();
    }

    public MediaInfo getMediaInfo() {
        IMediaPlayer iMediaPlayer = this.l;
        if (iMediaPlayer == null) {
            return null;
        }
        return iMediaPlayer.getMediaInfo();
    }
}

package com.pili.pldroid.player.widget;

import android.annotation.TargetApi;
import android.content.Context;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.View;
import android.widget.FrameLayout;
import com.pili.pldroid.player.AVOptions;
import com.pili.pldroid.player.IMediaController;
import com.pili.pldroid.player.PLMediaPlayer;
import com.pili.pldroid.player.PLOnAudioFrameListener;
import com.pili.pldroid.player.PLOnBufferingUpdateListener;
import com.pili.pldroid.player.PLOnCompletionListener;
import com.pili.pldroid.player.PLOnErrorListener;
import com.pili.pldroid.player.PLOnImageCapturedListener;
import com.pili.pldroid.player.PLOnInfoListener;
import com.pili.pldroid.player.PLOnPreparedListener;
import com.pili.pldroid.player.PLOnSeekCompleteListener;
import com.pili.pldroid.player.PLOnVideoFrameListener;
import com.pili.pldroid.player.PLOnVideoSizeChangedListener;
import com.pili.pldroid.player.PlayerState;
import com.pili.pldroid.player.common.Logger;
import java.io.IOException;
import java.math.BigInteger;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.pili.pldroid.player.widget.a */
/* loaded from: classes.dex */
abstract class PLBaseVideoView extends FrameLayout implements IMediaController.MediaPlayerControl {
    public static final int ASPECT_RATIO_16_9 = 3;
    public static final int ASPECT_RATIO_4_3 = 4;
    public static final int ASPECT_RATIO_FIT_PARENT = 1;
    public static final int ASPECT_RATIO_ORIGIN = 0;
    public static final int ASPECT_RATIO_PAVED_PARENT = 2;

    /* renamed from: A */
    private PLOnBufferingUpdateListener f17334A;

    /* renamed from: B */
    private PLOnSeekCompleteListener f17335B;

    /* renamed from: C */
    private PLOnVideoSizeChangedListener f17336C;

    /* renamed from: D */
    private PLOnVideoFrameListener f17337D;

    /* renamed from: E */
    private PLOnAudioFrameListener f17338E;

    /* renamed from: F */
    private PLOnImageCapturedListener f17339F;

    /* renamed from: a */
    protected Surface f17351a;

    /* renamed from: g */
    private Uri f17357g;

    /* renamed from: h */
    private Map<String, String> f17358h;

    /* renamed from: i */
    private AVOptions f17359i;

    /* renamed from: k */
    private View f17361k;

    /* renamed from: l */
    private AbstractC3733a f17362l;

    /* renamed from: m */
    private PLMediaPlayer f17363m;

    /* renamed from: n */
    private IMediaController f17364n;

    /* renamed from: w */
    private PLOnCompletionListener f17373w;

    /* renamed from: x */
    private PLOnPreparedListener f17374x;

    /* renamed from: y */
    private PLOnErrorListener f17375y;

    /* renamed from: z */
    private PLOnInfoListener f17376z;

    /* renamed from: c */
    private int f17353c = 0;

    /* renamed from: d */
    private int f17354d = 0;

    /* renamed from: e */
    private long f17355e = 0;

    /* renamed from: f */
    private int f17356f = 0;

    /* renamed from: j */
    private PlayerState f17360j = PlayerState.IDLE;

    /* renamed from: o */
    private View f17365o = null;

    /* renamed from: p */
    private int f17366p = 1;

    /* renamed from: q */
    private boolean f17367q = false;

    /* renamed from: r */
    private int f17368r = 1;

    /* renamed from: s */
    private float f17369s = -1.0f;

    /* renamed from: t */
    private float f17370t = -1.0f;

    /* renamed from: u */
    private boolean f17371u = true;

    /* renamed from: v */
    private boolean f17372v = false;

    /* renamed from: b */
    protected boolean f17352b = true;

    /* renamed from: G */
    private PLOnPreparedListener f17340G = new PLOnPreparedListener() { // from class: com.pili.pldroid.player.widget.a.1
        @Override // com.pili.pldroid.player.PLOnPreparedListener
        public void onPrepared(int i) {
            if (PLBaseVideoView.this.f17363m != null) {
                PLBaseVideoView aVar = PLBaseVideoView.this;
                aVar.f17353c = aVar.f17363m.getVideoWidth();
                PLBaseVideoView aVar2 = PLBaseVideoView.this;
                aVar2.f17354d = aVar2.f17363m.getVideoHeight();
                if (PLBaseVideoView.this.f17374x != null) {
                    PLBaseVideoView.this.f17374x.onPrepared(i);
                }
                if (PLBaseVideoView.this.f17364n != null) {
                    PLBaseVideoView.this.f17364n.setEnabled(true);
                }
                if (PLBaseVideoView.this.f17355e != 0) {
                    PLBaseVideoView aVar3 = PLBaseVideoView.this;
                    aVar3.seekTo(aVar3.f17355e);
                }
                if (PLBaseVideoView.this.f17360j == PlayerState.PLAYING) {
                    PLBaseVideoView.this.start();
                    if (PLBaseVideoView.this.f17364n != null) {
                        PLBaseVideoView.this.f17364n.show();
                    }
                }
            }
        }
    };

    /* renamed from: H */
    private PLOnVideoSizeChangedListener f17341H = new PLOnVideoSizeChangedListener() { // from class: com.pili.pldroid.player.widget.a.4
        @Override // com.pili.pldroid.player.PLOnVideoSizeChangedListener
        public void onVideoSizeChanged(int i, int i2) {
            if (PLBaseVideoView.this.f17363m != null) {
                if (PLBaseVideoView.this.f17336C != null) {
                    PLBaseVideoView.this.f17336C.onVideoSizeChanged(i, i2);
                }
                PLBaseVideoView aVar = PLBaseVideoView.this;
                aVar.f17353c = aVar.f17363m.getVideoWidth();
                PLBaseVideoView aVar2 = PLBaseVideoView.this;
                aVar2.f17354d = aVar2.f17363m.getVideoHeight();
                if ((PLBaseVideoView.this.f17353c != 0 && PLBaseVideoView.this.f17354d != 0) || PLBaseVideoView.this.f17371u) {
                    PLBaseVideoView.this.m6728f();
                }
            }
        }
    };

    /* renamed from: I */
    private PLOnSeekCompleteListener f17342I = new PLOnSeekCompleteListener() { // from class: com.pili.pldroid.player.widget.a.5
        @Override // com.pili.pldroid.player.PLOnSeekCompleteListener
        public void onSeekComplete() {
            if (PLBaseVideoView.this.f17363m != null && PLBaseVideoView.this.f17335B != null) {
                PLBaseVideoView.this.f17335B.onSeekComplete();
            }
        }
    };

    /* renamed from: J */
    private PLOnInfoListener f17343J = new PLOnInfoListener() { // from class: com.pili.pldroid.player.widget.a.6
        @Override // com.pili.pldroid.player.PLOnInfoListener
        public void onInfo(int i, int i2) {
            if (PLBaseVideoView.this.f17363m != null) {
                if (PLBaseVideoView.this.f17376z != null) {
                    PLBaseVideoView.this.f17376z.onInfo(i, i2);
                }
                if (PLBaseVideoView.this.f17361k != null) {
                    if (i == 701) {
                        PLBaseVideoView.this.f17361k.setVisibility(0);
                    } else if (i == 702 || i == 10002 || i == 3) {
                        PLBaseVideoView.this.f17361k.setVisibility(8);
                        PLBaseVideoView.this.setCoverVisibility(false);
                    }
                }
                if (i == 3) {
                    PLBaseVideoView.this.f17371u = false;
                    if (PLBaseVideoView.this.f17353c != 0 && PLBaseVideoView.this.f17354d != 0) {
                        PLBaseVideoView.this.m6728f();
                    }
                }
            }
        }
    };

    /* renamed from: K */
    private PLOnBufferingUpdateListener f17344K = new PLOnBufferingUpdateListener() { // from class: com.pili.pldroid.player.widget.a.7
        @Override // com.pili.pldroid.player.PLOnBufferingUpdateListener
        public void onBufferingUpdate(int i) {
            if (PLBaseVideoView.this.f17363m != null) {
                PLBaseVideoView.this.f17356f = i;
                if (PLBaseVideoView.this.f17334A != null) {
                    PLBaseVideoView.this.f17334A.onBufferingUpdate(i);
                }
            }
        }
    };

    /* renamed from: L */
    private PLOnCompletionListener f17345L = new PLOnCompletionListener() { // from class: com.pili.pldroid.player.widget.a.8
        @Override // com.pili.pldroid.player.PLOnCompletionListener
        public void onCompletion() {
            if (PLBaseVideoView.this.f17363m != null) {
                if (PLBaseVideoView.this.f17364n != null) {
                    PLBaseVideoView.this.f17364n.hide();
                }
                if (PLBaseVideoView.this.f17361k != null) {
                    PLBaseVideoView.this.f17361k.setVisibility(8);
                }
                PLBaseVideoView.this.f17363m.stop();
                PLBaseVideoView.this.f17360j = PlayerState.COMPLETED;
                if (PLBaseVideoView.this.f17373w != null) {
                    PLBaseVideoView.this.f17373w.onCompletion();
                }
            }
        }
    };

    /* renamed from: M */
    private PLOnErrorListener f17346M = new PLOnErrorListener() { // from class: com.pili.pldroid.player.widget.a.9
        @Override // com.pili.pldroid.player.PLOnErrorListener
        public boolean onError(int i) {
            if (PLBaseVideoView.this.f17363m == null) {
                return false;
            }
            if (PLBaseVideoView.this.f17363m.getPlayerState() == PlayerState.RECONNECTING) {
                PLBaseVideoView.this.f17360j = PlayerState.RECONNECTING;
            }
            if (PLBaseVideoView.this.f17364n != null) {
                PLBaseVideoView.this.f17364n.hide();
            }
            if (!(PLBaseVideoView.this.f17361k == null || i == -3)) {
                PLBaseVideoView.this.f17361k.setVisibility(8);
            }
            return PLBaseVideoView.this.f17375y == null || PLBaseVideoView.this.f17375y.onError(i);
        }
    };

    /* renamed from: N */
    private PLOnVideoFrameListener f17347N = new PLOnVideoFrameListener() { // from class: com.pili.pldroid.player.widget.a.10
        @Override // com.pili.pldroid.player.PLOnVideoFrameListener
        public void onVideoFrameAvailable(byte[] bArr, int i, int i2, int i3, int i4, long j) {
            if (PLBaseVideoView.this.f17363m != null && PLBaseVideoView.this.f17337D != null) {
                PLBaseVideoView.this.f17337D.onVideoFrameAvailable(bArr, i, i2, i3, i4, j);
            }
        }
    };

    /* renamed from: O */
    private PLOnAudioFrameListener f17348O = new PLOnAudioFrameListener() { // from class: com.pili.pldroid.player.widget.a.11
        @Override // com.pili.pldroid.player.PLOnAudioFrameListener
        public void onAudioFrameAvailable(byte[] bArr, int i, int i2, int i3, int i4, long j) {
            if (PLBaseVideoView.this.f17363m != null && PLBaseVideoView.this.f17338E != null) {
                PLBaseVideoView.this.f17338E.onAudioFrameAvailable(bArr, i, i2, i3, i4, j);
            }
        }
    };

    /* renamed from: P */
    private PLOnImageCapturedListener f17349P = new PLOnImageCapturedListener() { // from class: com.pili.pldroid.player.widget.a.2
        @Override // com.pili.pldroid.player.PLOnImageCapturedListener
        public void onImageCaptured(byte[] bArr) {
            if (PLBaseVideoView.this.f17363m != null && PLBaseVideoView.this.f17339F != null) {
                PLBaseVideoView.this.f17339F.onImageCaptured(bArr);
            }
        }
    };

    /* renamed from: Q */
    private AbstractC3733a.AbstractC3734a f17350Q = new AbstractC3733a.AbstractC3734a() { // from class: com.pili.pldroid.player.widget.a.3
        @Override // com.pili.pldroid.player.widget.PLBaseVideoView.AbstractC3733a.AbstractC3734a
        /* renamed from: a */
        public void mo6709a(Surface surface, int i, int i2) {
            PLBaseVideoView aVar = PLBaseVideoView.this;
            aVar.f17351a = surface;
            if (aVar.f17363m == null || PLBaseVideoView.this.f17363m.getPlayerState() == PlayerState.DESTROYED) {
                PLBaseVideoView aVar2 = PLBaseVideoView.this;
                aVar2.m6739a(aVar2.f17358h);
            } else if (PLBaseVideoView.this.f17363m.getPlayerState() != PlayerState.DESTROYED) {
                PLBaseVideoView aVar3 = PLBaseVideoView.this;
                aVar3.m6745a(aVar3.f17363m, PLBaseVideoView.this.f17351a);
            }
        }

        @Override // com.pili.pldroid.player.widget.PLBaseVideoView.AbstractC3733a.AbstractC3734a
        /* renamed from: b */
        public void mo6708b(Surface surface, int i, int i2) {
            boolean z = true;
            boolean z2 = PLBaseVideoView.this.f17360j == PlayerState.PLAYING;
            if (!(PLBaseVideoView.this.f17353c == i && PLBaseVideoView.this.f17354d == i2)) {
                z = false;
            }
            if (PLBaseVideoView.this.f17363m != null && z2 && z && PLBaseVideoView.this.f17355e != 0) {
                PLBaseVideoView aVar = PLBaseVideoView.this;
                aVar.seekTo(aVar.f17355e);
            }
        }

        @Override // com.pili.pldroid.player.widget.PLBaseVideoView.AbstractC3733a.AbstractC3734a
        /* renamed from: a */
        public void mo6710a(Surface surface) {
            if (PLBaseVideoView.this.f17364n != null) {
                PLBaseVideoView.this.f17364n.hide();
            }
            PLBaseVideoView.this.m6732d();
        }
    };

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: PLBaseVideoView.java */
    /* renamed from: com.pili.pldroid.player.widget.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC3733a {

        /* compiled from: PLBaseVideoView.java */
        /* renamed from: com.pili.pldroid.player.widget.a$a$a */
        /* loaded from: classes.dex */
        public interface AbstractC3734a {
            /* renamed from: a */
            void mo6710a(Surface surface);

            /* renamed from: a */
            void mo6709a(Surface surface, int i, int i2);

            /* renamed from: b */
            void mo6708b(Surface surface, int i, int i2);
        }

        /* renamed from: a */
        void mo6711a(int i, int i2);

        View getView();

        void setRenderCallback(AbstractC3734a aVar);
    }

    public boolean canPause() {
        return true;
    }

    public boolean canSeekBackward() {
        return true;
    }

    public boolean canSeekForward() {
        return true;
    }

    protected abstract AbstractC3733a getRenderView();

    public PLBaseVideoView(Context context) {
        super(context);
        mo6746a(context);
    }

    public PLBaseVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        mo6746a(context);
    }

    public PLBaseVideoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        mo6746a(context);
    }

    @TargetApi(21)
    public PLBaseVideoView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        mo6746a(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo6746a(Context context) {
        this.f17362l = getRenderView();
        this.f17362l.setRenderCallback(this.f17350Q);
        this.f17362l.getView().setLayoutParams(new FrameLayout.LayoutParams(-1, -1, 17));
        addView(this.f17362l.getView());
        setFocusable(true);
        setFocusableInTouchMode(true);
        requestFocus();
        this.f17360j = PlayerState.IDLE;
    }

    public void setDisplayAspectRatio(int i) {
        this.f17366p = i;
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.requestLayout();
        }
    }

    public int getDisplayAspectRatio() {
        return this.f17366p;
    }

    public void stopPlayback() {
        m6738b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m6732d() {
        PLMediaPlayer pLMediaPlayer = this.f17363m;
        if (pLMediaPlayer != null && pLMediaPlayer.getPlayerState() != PlayerState.DESTROYED) {
            this.f17363m.setDisplay(null);
        }
    }

    public void setAVOptions(AVOptions aVOptions) {
        this.f17359i = aVOptions;
    }

    public void setVideoPath(String str) {
        this.f17371u = true;
        if (str != null) {
            setVideoURI(Uri.parse(str));
        } else {
            this.f17357g = null;
        }
    }

    public void setVideoPath(String str, Map<String, String> map) {
        if (str != null) {
            setVideoURI(Uri.parse(str), map);
        } else {
            this.f17357g = null;
        }
    }

    public void setVideoURI(Uri uri) {
        setVideoURI(uri, null);
    }

    public void setVideoURI(Uri uri, Map<String, String> map) {
        if (this.f17357g != null) {
            setCoverVisibility(true);
        }
        this.f17357g = uri;
        this.f17358h = map;
        if (uri != null) {
            this.f17355e = 0L;
            m6739a(map);
            requestLayout();
            invalidate();
        }
    }

    public void setBufferingIndicator(View view) {
        View view2 = this.f17361k;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        this.f17361k = view;
    }

    public void setCoverView(View view) {
        this.f17365o = view;
    }

    public void setMediaController(IMediaController iMediaController) {
        IMediaController iMediaController2 = this.f17364n;
        if (iMediaController2 != null) {
            iMediaController2.hide();
        }
        this.f17364n = iMediaController;
        m6747a();
    }

    public boolean setPlaySpeed(int i) {
        PLMediaPlayer pLMediaPlayer = this.f17363m;
        return pLMediaPlayer != null && pLMediaPlayer.setPlaySpeed(i);
    }

    public boolean setPlaySpeed(float f) {
        PLMediaPlayer pLMediaPlayer = this.f17363m;
        return pLMediaPlayer != null && pLMediaPlayer.setPlaySpeed(f);
    }

    public void setVolume(float f, float f2) {
        this.f17369s = f;
        this.f17370t = f2;
        PLMediaPlayer pLMediaPlayer = this.f17363m;
        if (pLMediaPlayer != null) {
            pLMediaPlayer.setVolume(f, f2);
        }
    }

    public void addCache(String str) {
        PLMediaPlayer pLMediaPlayer = this.f17363m;
        if (pLMediaPlayer != null) {
            pLMediaPlayer.addCache(str);
        }
    }

    public void delCache(String str) {
        PLMediaPlayer pLMediaPlayer = this.f17363m;
        if (pLMediaPlayer != null) {
            pLMediaPlayer.delCache(str);
        }
    }

    public void addIOCache(String str) {
        PLMediaPlayer pLMediaPlayer = this.f17363m;
        if (pLMediaPlayer != null) {
            pLMediaPlayer.addIOCache(str);
        }
    }

    public void delIOCache(String str) {
        PLMediaPlayer pLMediaPlayer = this.f17363m;
        if (pLMediaPlayer != null) {
            pLMediaPlayer.delIOCache(str);
        }
    }

    public void setIOCacheSize(long j) {
        PLMediaPlayer pLMediaPlayer = this.f17363m;
        if (pLMediaPlayer != null) {
            pLMediaPlayer.setIOCacheSize(j);
        }
    }

    public long getRtmpAudioTimestamp() {
        PLMediaPlayer pLMediaPlayer = this.f17363m;
        if (pLMediaPlayer == null) {
            return -1L;
        }
        return pLMediaPlayer.getRtmpAudioTimestamp();
    }

    public long getRtmpVideoTimestamp() {
        PLMediaPlayer pLMediaPlayer = this.f17363m;
        if (pLMediaPlayer == null) {
            return -1L;
        }
        return pLMediaPlayer.getRtmpVideoTimestamp();
    }

    public void captureImage(long j) {
        PLMediaPlayer pLMediaPlayer = this.f17363m;
        if (pLMediaPlayer != null) {
            pLMediaPlayer.captureImage(j);
        }
    }

    public void setWakeMode(Context context, int i) {
        this.f17368r = i;
        PLMediaPlayer pLMediaPlayer = this.f17363m;
        if (pLMediaPlayer != null) {
            pLMediaPlayer.setWakeMode(context.getApplicationContext(), i);
        }
    }

    public void setVideoArea(int i, int i2, int i3, int i4) {
        PLMediaPlayer pLMediaPlayer = this.f17363m;
        if (pLMediaPlayer != null) {
            pLMediaPlayer.setVideoArea(i, i2, i3, i4);
        }
    }

    public void setBufferingEnabled(boolean z) {
        this.f17363m.setBufferingEnabled(z);
    }

    public BigInteger getHttpBufferSize() {
        return this.f17363m.getHttpBufferSize();
    }

    public void setScreenOnWhilePlaying(boolean z) {
        PLMediaPlayer pLMediaPlayer = this.f17363m;
        if (pLMediaPlayer != null) {
            pLMediaPlayer.setScreenOnWhilePlaying(z);
        }
    }

    public void setLooping(boolean z) {
        this.f17367q = z;
        PLMediaPlayer pLMediaPlayer = this.f17363m;
        if (pLMediaPlayer != null) {
            pLMediaPlayer.setLooping(z);
        }
    }

    public boolean isLooping() {
        return this.f17367q;
    }

    /* renamed from: a */
    protected void m6747a() {
        IMediaController iMediaController;
        if (this.f17363m != null && (iMediaController = this.f17364n) != null) {
            iMediaController.setMediaPlayer(this);
            this.f17364n.setAnchorView(getParent() instanceof View ? (View) getParent() : this);
            this.f17364n.setEnabled(m6730e());
        }
    }

    /* renamed from: a */
    protected void m6739a(Map<String, String> map) {
        if (this.f17357g != null && this.f17351a != null) {
            this.f17356f = 0;
            PLMediaPlayer pLMediaPlayer = this.f17363m;
            if (pLMediaPlayer == null || pLMediaPlayer.getPlayerState() == PlayerState.DESTROYED) {
                try {
                    this.f17363m = new PLMediaPlayer(getContext(), this.f17359i);
                } catch (UnsatisfiedLinkError e) {
                    e.printStackTrace();
                    return;
                }
            }
            this.f17363m.setLooping(this.f17367q);
            if (this.f17368r != -1) {
                this.f17363m.setWakeMode(getContext().getApplicationContext(), this.f17368r);
            }
            float f = this.f17369s;
            if (f != -1.0f) {
                float f2 = this.f17370t;
                if (f2 != -1.0f) {
                    this.f17363m.setVolume(f, f2);
                }
            }
            this.f17363m.setOnPreparedListener(this.f17340G);
            this.f17363m.setOnVideoSizeChangedListener(this.f17341H);
            this.f17363m.setOnCompletionListener(this.f17345L);
            this.f17363m.setOnErrorListener(this.f17346M);
            this.f17363m.setOnInfoListener(this.f17343J);
            this.f17363m.setOnBufferingUpdateListener(this.f17344K);
            this.f17363m.setOnSeekCompleteListener(this.f17342I);
            this.f17363m.setOnVideoFrameListener(this.f17347N);
            this.f17363m.setOnAudioFrameListener(this.f17348O);
            this.f17363m.setOnImageCapturedListener(this.f17349P);
            try {
                if (map != null) {
                    this.f17363m.setDataSource(this.f17357g.toString(), map);
                } else {
                    this.f17363m.setDataSource(this.f17357g.toString());
                }
                m6745a(this.f17363m, this.f17351a);
                this.f17363m.prepareAsync();
                m6747a();
            } catch (IOException | IllegalArgumentException e2) {
                e2.printStackTrace();
                PLOnErrorListener pLOnErrorListener = this.f17375y;
                if (pLOnErrorListener != null) {
                    pLOnErrorListener.onError(-1);
                }
                this.f17360j = PlayerState.ERROR;
            }
        }
    }

    /* renamed from: b */
    protected void m6738b() {
        if (this.f17360j == PlayerState.DESTROYED) {
            Logger.m6762b("PLBaseVideoView", "player destroyed, could not release");
            return;
        }
        if (this.f17363m != null) {
            this.f17360j = PlayerState.DESTROYED;
            this.f17357g = null;
            this.f17363m.stop();
            this.f17363m.release();
            this.f17363m = null;
        }
        if (this.f17374x != null) {
            this.f17374x = null;
        }
        if (this.f17376z != null) {
            this.f17376z = null;
        }
        if (this.f17373w != null) {
            this.f17373w = null;
        }
        if (this.f17375y != null) {
            this.f17375y = null;
        }
        if (this.f17334A != null) {
            this.f17334A = null;
        }
        if (this.f17336C != null) {
            this.f17336C = null;
        }
        if (this.f17335B != null) {
            this.f17335B = null;
        }
        if (this.f17337D != null) {
            this.f17337D = null;
        }
        if (this.f17338E != null) {
            this.f17338E = null;
        }
        if (this.f17339F != null) {
            this.f17339F = null;
        }
    }

    public void start() {
        if (this.f17360j == PlayerState.COMPLETED) {
            setVideoURI(this.f17357g);
            this.f17363m.start();
            this.f17360j = PlayerState.PLAYING;
            return;
        }
        if (m6730e()) {
            this.f17363m.start();
        }
        this.f17360j = PlayerState.PLAYING;
    }

    public void pause() {
        if (m6730e() && this.f17363m.isPlaying()) {
            this.f17363m.pause();
        }
        this.f17360j = PlayerState.PAUSED;
    }

    public long getDuration() {
        if (m6730e()) {
            return this.f17363m.getDuration();
        }
        return -1L;
    }

    public long getCurrentPosition() {
        if (m6730e()) {
            return this.f17363m.getCurrentPosition();
        }
        return 0L;
    }

    public void seekTo(long j) {
        if (m6730e()) {
            this.f17363m.seekTo(j);
            this.f17355e = 0L;
            return;
        }
        this.f17355e = j;
    }

    public boolean isPlaying() {
        return m6730e() && this.f17363m.isPlaying();
    }

    public int getBufferPercentage() {
        return this.f17356f;
    }

    public PlayerState getPlayerState() {
        PLMediaPlayer pLMediaPlayer = this.f17363m;
        return pLMediaPlayer != null ? pLMediaPlayer.getPlayerState() : PlayerState.IDLE;
    }

    public HashMap<String, String> getMetadata() {
        PLMediaPlayer pLMediaPlayer = this.f17363m;
        if (pLMediaPlayer != null) {
            return pLMediaPlayer.getMetadata();
        }
        return null;
    }

    public long getVideoBitrate() {
        PLMediaPlayer pLMediaPlayer = this.f17363m;
        if (pLMediaPlayer != null) {
            return pLMediaPlayer.getVideoBitrate();
        }
        return 0L;
    }

    public int getVideoFps() {
        PLMediaPlayer pLMediaPlayer = this.f17363m;
        if (pLMediaPlayer != null) {
            return pLMediaPlayer.getVideoFps();
        }
        return 0;
    }

    public static void setDeviceID(Context context, String str) {
        PLMediaPlayer.setDeviceID(context, str);
    }

    public String getResponseInfo() {
        return this.f17363m.getResponseInfo();
    }

    public void setVideoEnabled(boolean z) {
        PLMediaPlayer pLMediaPlayer = this.f17363m;
        if (pLMediaPlayer != null) {
            pLMediaPlayer.setVideoEnabled(z);
        }
    }

    protected void setCoverVisibility(boolean z) {
        View view = this.f17365o;
        if (view != null) {
            view.setVisibility(z ? 0 : 8);
        }
    }

    /* renamed from: e */
    private boolean m6730e() {
        PlayerState playerState;
        PLMediaPlayer pLMediaPlayer = this.f17363m;
        return (pLMediaPlayer == null || (playerState = pLMediaPlayer.getPlayerState()) == PlayerState.DESTROYED || playerState == PlayerState.ERROR || playerState == PlayerState.IDLE || playerState == PlayerState.PREPARING) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m6728f() {
        this.f17362l.mo6711a(this.f17353c, this.f17354d);
        requestLayout();
    }

    public void setOnInfoListener(PLOnInfoListener pLOnInfoListener) {
        this.f17376z = pLOnInfoListener;
    }

    public void setOnErrorListener(PLOnErrorListener pLOnErrorListener) {
        this.f17375y = pLOnErrorListener;
    }

    public void setOnPreparedListener(PLOnPreparedListener pLOnPreparedListener) {
        this.f17374x = pLOnPreparedListener;
    }

    public void setOnCompletionListener(PLOnCompletionListener pLOnCompletionListener) {
        this.f17373w = pLOnCompletionListener;
    }

    public void setOnBufferingUpdateListener(PLOnBufferingUpdateListener pLOnBufferingUpdateListener) {
        this.f17334A = pLOnBufferingUpdateListener;
    }

    public void setOnSeekCompleteListener(PLOnSeekCompleteListener pLOnSeekCompleteListener) {
        this.f17335B = pLOnSeekCompleteListener;
    }

    public void setOnVideoSizeChangedListener(PLOnVideoSizeChangedListener pLOnVideoSizeChangedListener) {
        this.f17336C = pLOnVideoSizeChangedListener;
    }

    public void setOnVideoFrameListener(PLOnVideoFrameListener pLOnVideoFrameListener) {
        this.f17337D = pLOnVideoFrameListener;
    }

    public void setOnAudioFrameListener(PLOnAudioFrameListener pLOnAudioFrameListener) {
        this.f17338E = pLOnAudioFrameListener;
    }

    public void setOnImageCapturedListener(PLOnImageCapturedListener pLOnImageCapturedListener) {
        this.f17339F = pLOnImageCapturedListener;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!m6730e() || this.f17364n == null) {
            return false;
        }
        m6735c();
        return false;
    }

    @Override // android.view.View
    public boolean onTrackballEvent(MotionEvent motionEvent) {
        if (!m6730e() || this.f17364n == null) {
            return false;
        }
        m6735c();
        return false;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        boolean z = (i == 4 || i == 24 || i == 25 || i == 82 || i == 5 || i == 6) ? false : true;
        if (m6730e() && z && this.f17364n != null) {
            if (i == 79 || i == 85) {
                if (this.f17363m.isPlaying()) {
                    pause();
                    this.f17364n.show();
                } else {
                    start();
                    this.f17364n.hide();
                }
                return true;
            } else if (i == 126) {
                if (!this.f17363m.isPlaying()) {
                    start();
                    this.f17364n.hide();
                }
                return true;
            } else if (i == 86 || i == 127) {
                if (this.f17363m.isPlaying()) {
                    pause();
                    this.f17364n.show();
                }
                return true;
            } else {
                m6735c();
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    /* renamed from: c */
    protected void m6735c() {
        if (this.f17364n.isShowing()) {
            this.f17364n.hide();
        } else {
            this.f17364n.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m6745a(PLMediaPlayer pLMediaPlayer, Surface surface) {
        if (pLMediaPlayer != null) {
            pLMediaPlayer.setSurface(surface);
        }
    }
}

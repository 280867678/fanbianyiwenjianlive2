package com.niming.weipa.ui.hot_video;

import android.content.Context;
import android.graphics.Point;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.z0;
import com.niming.framework.net.Result;
import com.niming.weipa.model.VideoDetails;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.ui.hot_video.widget.UndeliverEventFrameLayout;
import com.niming.weipa.utils.u;
import com.niming.weipa.widget.ResizableImageView;
import com.shuyu.gsyvideoplayer.d;
import com.shuyu.gsyvideoplayer.g.h;
import com.shuyu.gsyvideoplayer.k.c;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView;
import com.wechat.zeroone_twenty_five_0125.R;
import com.yalantis.ucrop.view.CropImageView;
import moe.codeest.enviews.ENDownloadView;
import moe.codeest.enviews.ENPlayView;

/* loaded from: classes2.dex */
public class SampleCoverVideo extends StandardGSYVideoPlayer {
    ResizableImageView M2;
    LinearLayout N2;
    String O2;
    int P2;
    private TextView Q2;
    private TextView R2;
    private TextView S2;
    private LinearLayout T2;
    private TextView U2;
    private SeekBar V2;
    private UndeliverEventFrameLayout W2;
    private TextView X2;
    private VideoInfo2 Y2;
    private VideoDetails.AuthError Z2;
    private l a3;
    private int b3 = -1;
    private boolean c3;

    /* loaded from: classes2.dex */
    class a extends com.shuyu.gsyvideoplayer.g.b {
        a() {
        }

        @Override // com.shuyu.gsyvideoplayer.g.b, com.shuyu.gsyvideoplayer.g.h
        public void d(String str, Object... objArr) {
            super.d(str, objArr);
        }

        @Override // com.shuyu.gsyvideoplayer.g.b, com.shuyu.gsyvideoplayer.g.h
        public void g(String str, Object... objArr) {
            super.g(str, objArr);
            SampleCoverVideo.this.c(false);
            if (SampleCoverVideo.this.Y2 != null) {
                SampleCoverVideo sampleCoverVideo = SampleCoverVideo.this;
                sampleCoverVideo.a("play_error", SampleCoverVideo.this.Y2.getId() + "||" + str);
            }
        }

        @Override // com.shuyu.gsyvideoplayer.g.b, com.shuyu.gsyvideoplayer.g.h
        public void l(String str, Object... objArr) {
            super.l(str, objArr);
            SampleCoverVideo.this.c(true);
            ((GSYVideoControlView) SampleCoverVideo.this).z1 = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class b extends com.niming.weipa.e.a {
        b() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(Result result) {
        }
    }

    public SampleCoverVideo(Context context, Boolean bool) {
        super(context, bool);
    }

    private void c(int i) {
        if (i == 0) {
            this.W2.setBackgroundColor(getResources().getColor(R.color.black_60));
            this.W2.setVisibility(0);
            this.N2.setVisibility(0);
            this.N1.setVisibility(4);
            this.q0.setClickable(false);
            findViewById(R.id.fl_container).setEnabled(false);
            this.V2.setEnabled(false);
        } else if (i == 1) {
            this.W2.setBackgroundColor(getResources().getColor(R.color.black_60));
            this.N2.setVisibility(8);
            this.W2.setVisibility(0);
            this.N1.setVisibility(4);
            this.q0.setClickable(false);
            findViewById(R.id.fl_container).setEnabled(false);
            this.V2.setEnabled(false);
        } else if (i == 2) {
            this.W2.setBackgroundColor(getResources().getColor(R.color.transparent));
            this.W2.setVisibility(8);
            this.N2.setVisibility(8);
            this.q0.setClickable(true);
            findViewById(R.id.fl_container).setEnabled(true);
            this.V2.setEnabled(true);
        }
    }

    private void d(boolean z) {
        int i = 0;
        this.U1.setVisibility(z ? 0 : 4);
        this.V1.setVisibility(z ? 0 : 4);
        TextView textView = this.X2;
        if (!z) {
            i = 4;
        }
        textView.setVisibility(i);
    }

    private void setSeekBarHeight(int i) {
        ViewGroup.LayoutParams layoutParams = this.V2.getLayoutParams();
        layoutParams.height = z0.a(i);
        this.V2.setLayoutParams(layoutParams);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void I() {
        super.I();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void J() {
        super.J();
        a((View) this.Y1, 4);
        a(this.V2, 0);
        c(true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer
    public void O0() {
        super.O0();
        c(true);
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer
    protected void P0() {
        View view = this.N1;
        if (view instanceof ENPlayView) {
            ENPlayView eNPlayView = (ENPlayView) view;
            eNPlayView.setDuration(CropImageView.U0);
            int i = this.x0;
            if (i == 2) {
                eNPlayView.b();
            } else if (i == 7) {
                eNPlayView.a();
            } else {
                eNPlayView.a();
            }
        } else if (view instanceof ImageView) {
            ImageView imageView = (ImageView) view;
            int i2 = this.x0;
            if (i2 == 5) {
                imageView.setImageResource(R.drawable.icon_video_pause);
            } else if (i2 == 2) {
                c(2);
            } else if (i2 == 7) {
                imageView.setVisibility(8);
                this.U2.setVisibility(8);
                if (this.Y0.equals("NONE")) {
                    this.Q2.setText("没有网络,请检查网络");
                    this.T2.setVisibility(8);
                    this.U2.setVisibility(0);
                    c(false);
                }
            }
        }
    }

    public void Q0() {
        Z();
    }

    public void R0() {
        this.N2.setVisibility(4);
    }

    public void S0() {
        getTitleTextView().setVisibility(8);
        getBackButton().setVisibility(8);
    }

    public boolean T0() {
        return this.K0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void U() {
        super.U();
        a(this.N1, 0);
        a((View) this.X1, 4);
        d(false);
    }

    public void U0() {
        getGSYVideoManager().pause();
        setStateAndUi(5);
        U();
        I();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void V() {
        super.V();
        a((View) this.Y1, 4);
    }

    public void V0() {
        u.a("SampleCoverVideo", "mCurrentState = " + this.x0);
        getGSYVideoManager().start();
        setStateAndUi(2);
        c(2);
        W();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void W() {
        c.b("changeUiToPlayingShow");
        a((View) this.X1, 4);
        if (!this.c3) {
            a((View) this.Y1, 4);
        }
        a(this.N1, 4);
        a(this.P1, 4);
        a((View) this.Z1, 4);
        a(this.T1, (!this.I0 || !this.L1) ? 8 : 0);
        View view = this.P1;
        if (view instanceof ENDownloadView) {
            ((ENDownloadView) view).b();
        }
        P0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void X() {
        super.X();
        a((View) this.Y1, 4);
        a(this.V2, 4);
        c(false);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void Z() {
        super.Z();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void b(Context context) {
        int i;
        super.b(context);
        this.M2 = (ResizableImageView) findViewById(R.id.thumbImage);
        this.N2 = (LinearLayout) findViewById(R.id.llNoCountContainer);
        this.R2 = (TextView) findViewById(R.id.tvGoVip);
        this.S2 = (TextView) findViewById(R.id.tvGoShare);
        this.T2 = (LinearLayout) findViewById(R.id.llErrorBtnContainer);
        this.U2 = (TextView) findViewById(R.id.tvTryAgagin);
        this.V2 = (SeekBar) findViewById(R.id.progress);
        this.W2 = (UndeliverEventFrameLayout) findViewById(R.id.flTipsContainer);
        this.X2 = (TextView) findViewById(R.id.timeLine);
        S0();
        this.U2.setOnClickListener(this);
        this.R2.setOnClickListener(this);
        this.S2.setOnClickListener(this);
        findViewById(R.id.fl_container).setOnTouchListener(this);
        if (this.Z1 != null && ((i = this.x0) == -1 || i == 0 || i == 7)) {
            this.Z1.setVisibility(0);
        }
        this.Q2 = (TextView) findViewById(R.id.play_tip);
        c(2);
        this.U2.setVisibility(8);
        setVideoAllCallBack(new a());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void d0() {
        a((View) this.X1, 4);
        a(this.a2, 0);
        a(this.N1, 4);
    }

    public float getCurrentRotation() {
        return this.v0;
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public int getLayoutId() {
        return R.layout.video_layout_cover;
    }

    public com.shuyu.gsyvideoplayer.j.a getTextureView() {
        return this.p0;
    }

    public float getTextureViewRotation() {
        return getTextureView().c();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYTextureRenderView
    public void k() {
        super.k();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void n0() {
        ViewGroup viewGroup;
        if (!this.I0 || !this.K1 || !this.L1) {
            int i = this.x0;
            if (i == 1) {
                ViewGroup viewGroup2 = this.Y1;
                if (viewGroup2 == null) {
                    return;
                }
                if (viewGroup2.getVisibility() == 0) {
                    O0();
                } else {
                    X();
                }
            } else if (i == 2) {
                ViewGroup viewGroup3 = this.Y1;
                if (viewGroup3 == null) {
                    return;
                }
                if (viewGroup3.getVisibility() == 0) {
                    N0();
                } else {
                    W();
                }
            } else if (i == 5) {
                if (this.Y1 != null) {
                    U();
                }
            } else if (i == 6) {
                ViewGroup viewGroup4 = this.Y1;
                if (viewGroup4 == null) {
                    return;
                }
                if (viewGroup4.getVisibility() == 0) {
                    K0();
                } else {
                    R();
                }
            } else if (i == 3 && (viewGroup = this.Y1) != null) {
                if (viewGroup.getVisibility() == 0) {
                    M0();
                } else {
                    V();
                }
            }
        } else {
            a(this.T1, 0);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (this.F1 && this.I0) {
            com.shuyu.gsyvideoplayer.k.b.f(this.U0);
        }
        switch (id) {
            case R.id.start /* 2131297087 */:
            case R.id.tvTryAgagin /* 2131297413 */:
                l lVar = this.a3;
                if (lVar != null) {
                    lVar.b();
                    return;
                } else {
                    Z();
                    return;
                }
            case R.id.surface_container /* 2131297101 */:
                if (this.x0 == 7) {
                    if (this.a1 != null) {
                        c.b("onClickStartError");
                        this.a1.h(this.V0, this.X0, this);
                    }
                    F();
                    return;
                }
                if (this.a1 != null && r()) {
                    if (this.I0) {
                        c.b("onClickBlankFullscreen");
                        this.a1.b(this.V0, this.X0, this);
                    } else {
                        c.b("onClickBlank");
                        this.a1.u(this.V0, this.X0, this);
                    }
                }
                int i = this.x0;
                if (i == 2) {
                    d.A();
                    setStateAndUi(5);
                    return;
                } else if (i == 5) {
                    d.B();
                    setStateAndUi(2);
                    return;
                } else {
                    return;
                }
            case R.id.thumb /* 2131297133 */:
                if (this.J1) {
                    if (TextUtils.isEmpty(this.W0)) {
                        c.a("********" + getResources().getString(R.string.no_url));
                        return;
                    }
                    int i2 = this.x0;
                    if (i2 == 0) {
                        if (i0()) {
                            p0();
                            return;
                        } else {
                            L();
                            return;
                        }
                    } else if (i2 == 6) {
                        n0();
                        return;
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            case R.id.tvGoShare /* 2131297269 */:
                l lVar2 = this.a3;
                if (lVar2 != null) {
                    lVar2.a();
                    return;
                }
                return;
            case R.id.tvGoVip /* 2131297270 */:
                l lVar3 = this.a3;
                if (lVar3 != null) {
                    lVar3.c();
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        super.onProgressChanged(seekBar, i, z);
        int duration = getDuration();
        if (duration > 0) {
            this.U1.setText(com.shuyu.gsyvideoplayer.k.b.a((int) ((i / 100.0f) * duration)));
            if (this.Y2 == null) {
            }
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (R.id.fl_container == view.getId() || view.getId() == R.id.progress) {
            int action = motionEvent.getAction();
            if (action == 0) {
                l lVar = this.a3;
                if (lVar != null) {
                    lVar.a(true);
                }
                b(true);
                d(true);
                setSeekBarHeight(6);
                this.c3 = true;
            } else if (action == 1) {
                b(false);
                setSeekBarHeight(1);
                this.z1 = false;
                l lVar2 = this.a3;
                if (lVar2 != null) {
                    lVar2.a(false);
                }
                if (5 == getCurrentState()) {
                    V0();
                }
                this.c3 = false;
            }
        }
        return super.onTouch(view, motionEvent);
    }

    public void setAuthResult(VideoDetails.AuthError authError) {
        this.Z2 = authError;
    }

    public void setPermission(VideoDetails.AuthError authError) {
        if (authError != null) {
            b(99999, authError.getKey());
        }
    }

    public void setSampleCoverVideoListener(l lVar) {
        this.a3 = lVar;
    }

    public void setTextureViewRotation(int i) {
        getTextureView().a(i);
        getTextureView().l();
    }

    public SampleCoverVideo(Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, String str2) {
        com.niming.weipa.e.c.b().g(str, str2, new b());
    }

    public SampleCoverVideo(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void a(String str, int i, int i2, int i3) {
        this.O2 = str;
        this.P2 = i;
        com.niming.weipa.c.a.h(getContext().getApplicationContext(), str, this.M2);
    }

    public void a(String str, int i) {
        this.O2 = str;
        this.P2 = i;
        com.niming.weipa.c.a.h(getContext().getApplicationContext(), str, this.M2);
    }

    public void a(String str) {
        this.O2 = str;
        com.niming.weipa.c.a.h(getContext().getApplicationContext(), str, this.M2);
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer
    public GSYBaseVideoPlayer a(Context context, boolean z, boolean z2) {
        GSYBaseVideoPlayer a2 = super.a(context, z, z2);
        ((SampleCoverVideo) a2).a(this.O2, this.P2);
        return a2;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer
    public GSYBaseVideoPlayer a(Point point, boolean z, boolean z2) {
        SampleCoverVideo sampleCoverVideo = (SampleCoverVideo) super.a(point, z, z2);
        sampleCoverVideo.N1.setVisibility(8);
        sampleCoverVideo.N1 = null;
        return sampleCoverVideo;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void a(View view, int i) {
        if (view == this.Z1 && i != 0) {
            return;
        }
        if (view == this.a2 && i == 0) {
            view.setVisibility(4);
        } else {
            super.a(view, i);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYTextureRenderView, com.shuyu.gsyvideoplayer.render.view.b.c
    public void c(Surface surface) {
        super.c(surface);
        RelativeLayout relativeLayout = this.Z1;
        if (relativeLayout != null && relativeLayout.getVisibility() == 0) {
            this.Z1.setVisibility(4);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.g.a
    public void b(int i, int i2) {
        if (i == 99999) {
            this.b3 = i2;
            LogUtils.b("=====当前网络错误" + i2);
        }
        if (this.L0) {
            this.L0 = false;
            z();
            h hVar = this.a1;
            if (hVar != null) {
                hVar.g(this.V0, this.X0, this);
                return;
            }
            return;
        }
        if (!(i == 38 || i == -38)) {
            try {
                setStateAndUi(7);
                q();
            } catch (Exception e) {
                Log.e("--test--", "--onerror:  " + e.getLocalizedMessage());
            }
            h hVar2 = this.a1;
            if (hVar2 != null) {
                hVar2.g(this.V0, this.X0, this);
            }
        }
        if (this.K1) {
            l0();
            this.T1.setVisibility(8);
        }
    }

    public void a(VideoInfo2 videoInfo2) {
        if (videoInfo2 != null) {
            this.Y2 = videoInfo2;
        }
        Z();
    }

    public void c(boolean z) {
        a(this.Q1, z ? 0 : 4);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.g.a
    public void a(boolean z) {
        super.a(z);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void a(int i, int i2, int i3, int i4) {
        super.a(i, i2, i3, i4);
    }

    public void b(boolean z) {
        a((View) this.Y1, z ? 0 : 4);
    }
}

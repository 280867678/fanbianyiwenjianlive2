package com.niming.weipa.p274ui.hot_video;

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
import android.widget.SeekBar;
import android.widget.TextView;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.SizeUtils;
import com.lili.dwalulu.R;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.weipa.model.VideoDetails;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.model.VideoPlayTimeModel;
import com.niming.weipa.p268a.AbstractC4806a;
import com.niming.weipa.p270b.ImageLoaderUtils;
import com.niming.weipa.p274ui.hot_video.widget.UndeliverEventFrameLayout;
import com.niming.weipa.utils.L;
import com.niming.weipa.widget.ResizableImageView;
import com.shuyu.gsyvideoplayer.GSYVideoManager;
import com.shuyu.gsyvideoplayer.p293c.GSYSampleCallBack;
import com.shuyu.gsyvideoplayer.p296f.CommonUtil;
import com.shuyu.gsyvideoplayer.p296f.Debuger;
import com.shuyu.gsyvideoplayer.render.GSYRenderView;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;
import com.yalantis.ucrop.view.CropImageView;
import moe.codeest.enviews.ENDownloadView;
import moe.codeest.enviews.ENPlayView;

/* renamed from: com.niming.weipa.ui.hot_video.SampleCoverVideo */
/* loaded from: classes2.dex */
public class SampleCoverVideo extends StandardGSYVideoPlayer {

    /* renamed from: a */
    ResizableImageView f27685a;

    /* renamed from: b */
    LinearLayout f27686b;

    /* renamed from: bI */
    private LinearLayout f27687bI;

    /* renamed from: bJ */
    private TextView f27688bJ;

    /* renamed from: bK */
    private SeekBar f27689bK;

    /* renamed from: bL */
    private UndeliverEventFrameLayout f27690bL;

    /* renamed from: bM */
    private TextView f27691bM;

    /* renamed from: bN */
    private VideoInfo2 f27692bN;

    /* renamed from: bO */
    private VideoDetails.AuthError f27693bO;

    /* renamed from: bP */
    private SampleCoverVideoListener f27694bP;

    /* renamed from: bQ */
    private int f27695bQ = -1;

    /* renamed from: bR */
    private boolean f27696bR;

    /* renamed from: c */
    String f27697c;

    /* renamed from: d */
    int f27698d;

    /* renamed from: e */
    private TextView f27699e;

    /* renamed from: f */
    private TextView f27700f;

    /* renamed from: g */
    private TextView f27701g;

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public int getLayoutId() {
        return R.layout.video_layout_cover;
    }

    public SampleCoverVideo(Context context, Boolean bool) {
        super(context, bool);
    }

    public SampleCoverVideo(Context context) {
        super(context);
    }

    public SampleCoverVideo(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    /* renamed from: a */
    public void mo4451a() {
        super.mo4451a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    /* renamed from: a */
    public void mo4424a(Context context) {
        super.mo4424a(context);
        this.f27685a = (ResizableImageView) findViewById(R.id.thumbImage);
        this.f27686b = (LinearLayout) findViewById(R.id.llNoCountContainer);
        this.f27700f = (TextView) findViewById(R.id.tvGoVip);
        this.f27701g = (TextView) findViewById(R.id.tvGoShare);
        this.f27687bI = (LinearLayout) findViewById(R.id.llErrorBtnContainer);
        this.f27688bJ = (TextView) findViewById(R.id.tvTryAgagin);
        this.f27689bK = (SeekBar) findViewById(R.id.progress);
        this.f27690bL = (UndeliverEventFrameLayout) findViewById(R.id.flTipsContainer);
        this.f27691bM = (TextView) findViewById(R.id.timeLine);
        m8051i();
        this.f27688bJ.setOnClickListener(this);
        this.f27700f.setOnClickListener(this);
        this.f27701g.setOnClickListener(this);
        findViewById(R.id.fl_container).setOnTouchListener(this);
        if (this.f30533aK != null && (this.f30590bb == -1 || this.f30590bb == 0 || this.f30590bb == 7)) {
            this.f30533aK.setVisibility(0);
        }
        this.f27699e = (TextView) findViewById(R.id.play_tip);
        m8054c(2);
        this.f27688bJ.setVisibility(8);
        setVideoAllCallBack(new GSYSampleCallBack() { // from class: com.niming.weipa.ui.hot_video.SampleCoverVideo.1
            @Override // com.shuyu.gsyvideoplayer.p293c.GSYSampleCallBack, com.shuyu.gsyvideoplayer.p293c.VideoAllCallBack
            /* renamed from: c */
            public void mo5686c(String str, Object... objArr) {
                super.mo5686c(str, objArr);
            }

            @Override // com.shuyu.gsyvideoplayer.p293c.GSYSampleCallBack, com.shuyu.gsyvideoplayer.p293c.VideoAllCallBack
            /* renamed from: g */
            public void mo5682g(String str, Object... objArr) {
                super.mo5682g(str, objArr);
                SampleCoverVideo.this.m8057a(false);
            }

            @Override // com.shuyu.gsyvideoplayer.p293c.GSYSampleCallBack, com.shuyu.gsyvideoplayer.p293c.VideoAllCallBack
            /* renamed from: a */
            public void mo5688a(String str, Object... objArr) {
                super.mo5688a(str, objArr);
                SampleCoverVideo.this.m8057a(true);
                SampleCoverVideo.this.f30552ak = false;
            }
        });
    }

    public void setAuthResult(VideoDetails.AuthError authError) {
        this.f27693bO = authError;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer
    /* renamed from: b */
    public void mo5177b() {
        if (this.f30566ay instanceof ENPlayView) {
            ENPlayView eNPlayView = (ENPlayView) this.f30566ay;
            eNPlayView.setDuration(CropImageView.f31440b);
            if (this.f30590bb == 2) {
                eNPlayView.m1928a();
            } else if (this.f30590bb == 7) {
                eNPlayView.m1925b();
            } else {
                eNPlayView.m1925b();
            }
        } else if (this.f30566ay instanceof ImageView) {
            ImageView imageView = (ImageView) this.f30566ay;
            if (this.f30590bb == 5) {
                imageView.setImageResource(R.drawable.icon_video_pause);
            } else if (this.f30590bb == 2) {
                m8054c(2);
            } else if (this.f30590bb == 7) {
                imageView.setVisibility(8);
                this.f27688bJ.setVisibility(8);
                if (this.f30584bC.equals("NONE")) {
                    this.f27699e.setText("没有网络,请检查网络");
                    this.f27687bI.setVisibility(8);
                    this.f27688bJ.setVisibility(0);
                    m8057a(false);
                }
            }
        }
    }

    /* renamed from: c */
    private void m8054c(int i) {
        switch (i) {
            case 0:
                this.f27690bL.setBackgroundColor(getResources().getColor(R.color.black_60));
                this.f27690bL.setVisibility(0);
                this.f27686b.setVisibility(0);
                this.f30566ay.setVisibility(4);
                this.f30513N.setClickable(false);
                findViewById(R.id.fl_container).setEnabled(false);
                this.f27689bK.setEnabled(false);
                return;
            case 1:
                this.f27690bL.setBackgroundColor(getResources().getColor(R.color.black_60));
                this.f27686b.setVisibility(8);
                this.f27690bL.setVisibility(0);
                this.f30566ay.setVisibility(4);
                this.f30513N.setClickable(false);
                findViewById(R.id.fl_container).setEnabled(false);
                this.f27689bK.setEnabled(false);
                return;
            case 2:
                this.f27690bL.setBackgroundColor(getResources().getColor(R.color.transparent));
                this.f27690bL.setVisibility(8);
                this.f27686b.setVisibility(8);
                this.f30513N.setClickable(true);
                findViewById(R.id.fl_container).setEnabled(true);
                this.f27689bK.setEnabled(true);
                return;
            default:
                return;
        }
    }

    public void setPermission(VideoDetails.AuthError authError) {
        if (authError != null) {
            mo4426a(99999, authError.getKey());
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.p293c.GSYMediaPlayerListener
    /* renamed from: a */
    public void mo4426a(int i, int i2) {
        if (i == 99999) {
            this.f27695bQ = i2;
            LogUtils.m27671b("=====当前网络错误" + i2);
        }
        if (this.f30604bp) {
            this.f30604bp = false;
            m5109aE();
            if (this.f30586bE != null) {
                this.f30586bE.mo5682g(this.f30614bz, this.f30583bB, this);
                return;
            }
            return;
        }
        if (!(i == 38 || i == -38)) {
            try {
                setStateAndUi(7);
                m5108aF();
            } catch (Exception e) {
                Log.e("--test--", "--onerror:  " + e.getLocalizedMessage());
            }
            if (this.f30586bE != null) {
                this.f30586bE.mo5682g(this.f30614bz, this.f30583bB, this);
            }
        }
        if (this.f30563av) {
            mo5141N();
            this.f30527aE.setVisibility(8);
        }
    }

    public GSYRenderView getTextureView() {
        return this.f30512M;
    }

    public float getCurrentRotation() {
        return this.f30518S;
    }

    /* renamed from: c */
    public boolean m8055c() {
        return this.f30603bo;
    }

    public float getTextureViewRotation() {
        return getTextureView().m5279b();
    }

    public void setTextureViewRotation(int i) {
        getTextureView().m5292a(i);
        getTextureView().m5293a();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        super.onProgressChanged(seekBar, i, z);
        int duration = getDuration();
        if (duration > 0) {
            String a = CommonUtil.m5598a((int) ((i / 100.0f) * duration));
            this.f30528aF.setText(a);
            if (this.f27692bN != null) {
                VideoPlayTimeModel videoPlayTimeModel = new VideoPlayTimeModel();
                videoPlayTimeModel.setTime(a + " | " + ((Object) this.f30529aG.getText()));
                videoPlayTimeModel.setVideoId(this.f27692bN.getId());
                ConfigUtil.m9667a().m9664a(AbstractC4806a.f26841A, videoPlayTimeModel);
            }
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (R.id.fl_container == view.getId() || view.getId() == R.id.progress) {
            switch (motionEvent.getAction()) {
                case 0:
                    SampleCoverVideoListener hVar = this.f27694bP;
                    if (hVar != null) {
                        hVar.mo7845a(true);
                    }
                    m8056b(true);
                    m8053d(true);
                    setSeekBarHeight(6);
                    this.f27696bR = true;
                    break;
                case 1:
                    m8056b(false);
                    setSeekBarHeight(1);
                    this.f30552ak = false;
                    SampleCoverVideoListener hVar2 = this.f27694bP;
                    if (hVar2 != null) {
                        hVar2.mo7845a(false);
                    }
                    if (5 == getCurrentState()) {
                        m8064Q_();
                    }
                    this.f27696bR = false;
                    break;
            }
        }
        return super.onTouch(view, motionEvent);
    }

    private void setSeekBarHeight(int i) {
        ViewGroup.LayoutParams layoutParams = this.f27689bK.getLayoutParams();
        layoutParams.height = SizeUtils.m26797a(i);
        this.f27689bK.setLayoutParams(layoutParams);
    }

    /* renamed from: a */
    public void m8058a(String str, int i, int i2, int i3) {
        this.f27697c = str;
        this.f27698d = i;
        ImageLoaderUtils.m9158a(getContext().getApplicationContext(), str, this.f27685a);
    }

    /* renamed from: a */
    public void m8059a(String str, int i) {
        this.f27697c = str;
        this.f27698d = i;
        ImageLoaderUtils.m9158a(getContext().getApplicationContext(), str, this.f27685a);
    }

    /* renamed from: a */
    public void m8060a(String str) {
        this.f27697c = str;
        ImageLoaderUtils.m9158a(getContext().getApplicationContext(), str, this.f27685a);
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer
    /* renamed from: a */
    public GSYBaseVideoPlayer mo4423a(Context context, boolean z, boolean z2) {
        GSYBaseVideoPlayer a = super.mo4423a(context, z, z2);
        ((SampleCoverVideo) a).m8059a(this.f27697c, this.f27698d);
        return a;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer
    /* renamed from: a */
    public GSYBaseVideoPlayer mo5159a(Point point, boolean z, boolean z2) {
        SampleCoverVideo sampleCoverVideo = (SampleCoverVideo) super.mo5159a(point, z, z2);
        sampleCoverVideo.f30566ay.setVisibility(8);
        sampleCoverVideo.f30566ay = null;
        return sampleCoverVideo;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYTextureRenderView, com.shuyu.gsyvideoplayer.render.view.p300a.IGSYSurfaceListener
    /* renamed from: a */
    public void mo4447a(Surface surface) {
        super.mo4447a(surface);
        if (this.f30533aK != null && this.f30533aK.getVisibility() == 0) {
            this.f30533aK.setVisibility(4);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: a */
    public void mo4446a(View view, int i) {
        if (view == this.f30533aK && i != 0) {
            return;
        }
        if (view == this.f30534aL && i == 0) {
            view.setVisibility(4);
        } else {
            super.mo4446a(view, i);
        }
    }

    /* renamed from: a */
    public void m8057a(boolean z) {
        mo4446a(this.f30524aB, z ? 0 : 4);
    }

    /* renamed from: b */
    public void m8056b(boolean z) {
        mo4446a((View) this.f30532aJ, z ? 0 : 4);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: d */
    public void mo4398d() {
        super.mo4398d();
        mo4446a((View) this.f30532aJ, 4);
        mo4446a(this.f27689bK, 4);
        m8057a(false);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    /* renamed from: e */
    public void mo5084e() {
        super.mo5084e();
        mo4446a((View) this.f30532aJ, 4);
        mo4446a(this.f27689bK, 0);
        m8057a(true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: f */
    public void mo4395f() {
        super.mo4395f();
        mo4446a(this.f30566ay, 0);
        mo4446a((View) this.f30531aI, 4);
        m8053d(false);
    }

    /* renamed from: d */
    private void m8053d(boolean z) {
        int i = 0;
        this.f30528aF.setVisibility(z ? 0 : 4);
        this.f30529aG.setVisibility(z ? 0 : 4);
        TextView textView = this.f27691bM;
        if (!z) {
            i = 4;
        }
        textView.setVisibility(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: g */
    public void mo4393g() {
        mo4446a((View) this.f30531aI, 4);
        mo4446a(this.f30534aL, 0);
        mo4446a(this.f30566ay, 4);
    }

    /* renamed from: h */
    public void m8052h() {
        this.f27686b.setVisibility(4);
    }

    /* renamed from: i */
    public void m8051i() {
        getTitleTextView().setVisibility(8);
        getBackButton().setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYTextureRenderView
    /* renamed from: j */
    public void mo5142j() {
        super.mo5142j();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: k */
    public void mo4392k() {
        Debuger.m5578a("changeUiToPlayingShow");
        mo4446a((View) this.f30531aI, 4);
        if (!this.f27696bR) {
            mo4446a((View) this.f30532aJ, 4);
        }
        mo4446a(this.f30566ay, 4);
        mo4446a(this.f30523aA, 4);
        mo4446a((View) this.f30533aK, 4);
        mo4446a(this.f30527aE, (!this.f30601bm || !this.f30564aw) ? 8 : 0);
        if (this.f30523aA instanceof ENDownloadView) {
            ((ENDownloadView) this.f30523aA).m1936c();
        }
        mo5177b();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer
    /* renamed from: l */
    public void mo5175l() {
        super.mo5175l();
        m8057a(true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: m */
    public void mo4390m() {
        super.mo4390m();
        mo4446a((View) this.f30532aJ, 4);
    }

    /* renamed from: a */
    public void m8062a(VideoInfo2 videoInfo2) {
        if (videoInfo2 != null) {
            this.f27692bN = videoInfo2;
        }
        mo4405ah();
    }

    /* renamed from: n */
    public void m8050n() {
        mo4405ah();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.p293c.GSYMediaPlayerListener
    /* renamed from: c */
    public void mo5086c(boolean z) {
        super.mo5086c(z);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (this.f30558aq && this.f30601bm) {
            CommonUtil.m5585d(this.f30613by);
        }
        switch (id) {
            case R.id.start /* 2131296939 */:
            case R.id.tvTryAgagin /* 2131297124 */:
                SampleCoverVideoListener hVar = this.f27694bP;
                if (hVar != null) {
                    hVar.mo7846a();
                    return;
                } else {
                    mo4405ah();
                    return;
                }
            case R.id.surface_container /* 2131296950 */:
                if (this.f30590bb == 7) {
                    if (this.f30586bE != null) {
                        Debuger.m5578a("onClickStartError");
                        this.f30586bE.mo5685d(this.f30614bz, this.f30583bB, this);
                    }
                    mo5083o();
                    return;
                }
                if (this.f30586bE != null && m5106aH()) {
                    if (this.f30601bm) {
                        Debuger.m5578a("onClickBlankFullscreen");
                        this.f30586bE.mo5667v(this.f30614bz, this.f30583bB, this);
                    } else {
                        Debuger.m5578a("onClickBlank");
                        this.f30586bE.mo5668u(this.f30614bz, this.f30583bB, this);
                    }
                }
                if (this.f30590bb == 2) {
                    GSYVideoManager.m5660c();
                    setStateAndUi(5);
                    return;
                } else if (this.f30590bb == 5) {
                    GSYVideoManager.m5658d();
                    setStateAndUi(2);
                    return;
                } else {
                    return;
                }
            case R.id.thumb /* 2131296983 */:
                if (this.f30562au) {
                    if (TextUtils.isEmpty(this.f30582bA)) {
                        Debuger.m5571c("********" + getResources().getString(R.string.no_url));
                        return;
                    } else if (this.f30590bb == 0) {
                        if (m5128ao()) {
                            mo4440B();
                            return;
                        } else {
                            mo4441A();
                            return;
                        }
                    } else if (this.f30590bb == 6) {
                        mo4387q();
                        return;
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            case R.id.tvGoShare /* 2131297063 */:
                SampleCoverVideoListener hVar2 = this.f27694bP;
                if (hVar2 != null) {
                    hVar2.mo7844b();
                    return;
                }
                return;
            case R.id.tvGoVip /* 2131297065 */:
                SampleCoverVideoListener hVar3 = this.f27694bP;
                if (hVar3 != null) {
                    hVar3.mo7843c();
                    return;
                }
                return;
            default:
                return;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: a */
    public void mo4425a(int i, int i2, int i3, int i4) {
        super.mo4425a(i, i2, i3, i4);
    }

    /* renamed from: Q_ */
    public void m8064Q_() {
        L.m6387a("SampleCoverVideo", "mCurrentState = " + this.f30590bb);
        getGSYVideoManager().mo5044t();
        setStateAndUi(2);
        m8054c(2);
        mo4392k();
    }

    /* renamed from: R_ */
    public void m8063R_() {
        getGSYVideoManager().mo5042v();
        setStateAndUi(5);
        mo4395f();
        mo4451a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: q */
    public void mo4387q() {
        if (this.f30601bm && this.f30563av && this.f30564aw) {
            mo4446a(this.f30527aE, 0);
        } else if (this.f30590bb == 1) {
            if (this.f30532aJ == null) {
                return;
            }
            if (this.f30532aJ.getVisibility() == 0) {
                mo5175l();
            } else {
                mo4398d();
            }
        } else if (this.f30590bb == 2) {
            if (this.f30532aJ == null) {
                return;
            }
            if (this.f30532aJ.getVisibility() == 0) {
                m5187H();
            } else {
                mo4392k();
            }
        } else if (this.f30590bb == 5) {
            if (this.f30532aJ != null) {
                mo4395f();
            }
        } else if (this.f30590bb == 6) {
            if (this.f30532aJ == null) {
                return;
            }
            if (this.f30532aJ.getVisibility() == 0) {
                m5184L();
            } else {
                mo4436F();
            }
        } else if (this.f30590bb == 3 && this.f30532aJ != null) {
            if (this.f30532aJ.getVisibility() == 0) {
                m5186J();
            } else {
                mo4390m();
            }
        }
    }

    public void setSampleCoverVideoListener(SampleCoverVideoListener hVar) {
        this.f27694bP = hVar;
    }
}

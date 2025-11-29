package com.niming.weipa.p298ui.hot_video;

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
import com.niming.weipa.model.VideoDetails;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.niming.weipa.p298ui.hot_video.widget.UndeliverEventFrameLayout;
import com.niming.weipa.utils.L;
import com.niming.weipa.widget.ResizableImageView;
import com.shuyu.gsyvideoplayer.GSYVideoManager;
import com.shuyu.gsyvideoplayer.p322c.GSYSampleCallBack;
import com.shuyu.gsyvideoplayer.p325f.CommonUtil;
import com.shuyu.gsyvideoplayer.p325f.Debuger;
import com.shuyu.gsyvideoplayer.render.GSYRenderView;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;
import com.wechat.gogogo_0423.R;
import com.yalantis.ucrop.view.CropImageView;
import moe.codeest.enviews.ENDownloadView;
import moe.codeest.enviews.ENPlayView;

/* renamed from: com.niming.weipa.ui.hot_video.SampleCoverVideo */
/* loaded from: classes2.dex */
public class SampleCoverVideo extends StandardGSYVideoPlayer {

    /* renamed from: a */
    ResizableImageView f30648a;

    /* renamed from: b */
    LinearLayout f30649b;

    /* renamed from: bI */
    private LinearLayout f30650bI;

    /* renamed from: bJ */
    private TextView f30651bJ;

    /* renamed from: bK */
    private SeekBar f30652bK;

    /* renamed from: bL */
    private UndeliverEventFrameLayout f30653bL;

    /* renamed from: bM */
    private TextView f30654bM;

    /* renamed from: bN */
    private VideoInfo2 f30655bN;

    /* renamed from: bO */
    private VideoDetails.AuthError f30656bO;

    /* renamed from: bP */
    private SampleCoverVideoListener f30657bP;

    /* renamed from: bQ */
    private int f30658bQ = -1;

    /* renamed from: bR */
    private boolean f30659bR;

    /* renamed from: c */
    String f30660c;

    /* renamed from: d */
    int f30661d;

    /* renamed from: e */
    private TextView f30662e;

    /* renamed from: f */
    private TextView f30663f;

    /* renamed from: g */
    private TextView f30664g;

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
    public void mo5033a() {
        super.mo5033a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    /* renamed from: a */
    public void mo4351a(Context context) {
        super.mo4351a(context);
        this.f30648a = (ResizableImageView) findViewById(R.id.thumbImage);
        this.f30649b = (LinearLayout) findViewById(R.id.llNoCountContainer);
        this.f30663f = (TextView) findViewById(R.id.tvGoVip);
        this.f30664g = (TextView) findViewById(R.id.tvGoShare);
        this.f30650bI = (LinearLayout) findViewById(R.id.llErrorBtnContainer);
        this.f30651bJ = (TextView) findViewById(R.id.tvTryAgagin);
        this.f30652bK = (SeekBar) findViewById(R.id.progress);
        this.f30653bL = (UndeliverEventFrameLayout) findViewById(R.id.flTipsContainer);
        this.f30654bM = (TextView) findViewById(R.id.timeLine);
        m9185T_();
        this.f30651bJ.setOnClickListener(this);
        this.f30663f.setOnClickListener(this);
        this.f30664g.setOnClickListener(this);
        findViewById(R.id.fl_container).setOnTouchListener(this);
        if (this.f34166aK != null && (this.f34223bb == -1 || this.f34223bb == 0 || this.f34223bb == 7)) {
            this.f34166aK.setVisibility(0);
        }
        this.f30662e = (TextView) findViewById(R.id.play_tip);
        m9184a(2);
        this.f30651bJ.setVisibility(8);
        setVideoAllCallBack(new GSYSampleCallBack() { // from class: com.niming.weipa.ui.hot_video.SampleCoverVideo.1
            @Override // com.shuyu.gsyvideoplayer.p322c.GSYSampleCallBack, com.shuyu.gsyvideoplayer.p322c.VideoAllCallBack
            /* renamed from: c */
            public void mo5607c(String str, Object... objArr) {
                super.mo5607c(str, objArr);
            }

            @Override // com.shuyu.gsyvideoplayer.p322c.GSYSampleCallBack, com.shuyu.gsyvideoplayer.p322c.VideoAllCallBack
            /* renamed from: g */
            public void mo5603g(String str, Object... objArr) {
                super.mo5603g(str, objArr);
                SampleCoverVideo.this.m9178a(false);
            }

            @Override // com.shuyu.gsyvideoplayer.p322c.GSYSampleCallBack, com.shuyu.gsyvideoplayer.p322c.VideoAllCallBack
            /* renamed from: a */
            public void mo5609a(String str, Object... objArr) {
                super.mo5609a(str, objArr);
                SampleCoverVideo.this.m9178a(true);
                SampleCoverVideo.this.f34185ak = false;
            }
        });
    }

    public void setAuthResult(VideoDetails.AuthError authError) {
        this.f30656bO = authError;
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer
    /* renamed from: b */
    protected void mo5098b() {
        if (this.f34199ay instanceof ENPlayView) {
            ENPlayView eNPlayView = (ENPlayView) this.f34199ay;
            eNPlayView.setDuration(CropImageView.f35066b);
            if (this.f34223bb == 2) {
                eNPlayView.m1928a();
            } else if (this.f34223bb == 7) {
                eNPlayView.m1925b();
            } else {
                eNPlayView.m1925b();
            }
        } else if (this.f34199ay instanceof ImageView) {
            ImageView imageView = (ImageView) this.f34199ay;
            if (this.f34223bb == 5) {
                imageView.setImageResource(R.drawable.icon_video_pause);
            } else if (this.f34223bb == 2) {
                m9184a(2);
            } else if (this.f34223bb == 7) {
                imageView.setVisibility(8);
                this.f30651bJ.setVisibility(8);
                if (this.f34217bC.equals("NONE")) {
                    this.f30662e.setText("没有网络,请检查网络");
                    this.f30650bI.setVisibility(8);
                    this.f30651bJ.setVisibility(0);
                    m9178a(false);
                }
            }
        }
    }

    /* renamed from: a */
    private void m9184a(int i) {
        switch (i) {
            case 0:
                this.f30653bL.setBackgroundColor(getResources().getColor(R.color.black_60));
                this.f30653bL.setVisibility(0);
                this.f30649b.setVisibility(0);
                this.f34199ay.setVisibility(4);
                this.f34146N.setClickable(false);
                findViewById(R.id.fl_container).setEnabled(false);
                this.f30652bK.setEnabled(false);
                return;
            case 1:
                this.f30653bL.setBackgroundColor(getResources().getColor(R.color.black_60));
                this.f30649b.setVisibility(8);
                this.f30653bL.setVisibility(0);
                this.f34199ay.setVisibility(4);
                this.f34146N.setClickable(false);
                findViewById(R.id.fl_container).setEnabled(false);
                this.f30652bK.setEnabled(false);
                return;
            case 2:
                this.f30653bL.setBackgroundColor(getResources().getColor(R.color.transparent));
                this.f30653bL.setVisibility(8);
                this.f30649b.setVisibility(8);
                this.f34146N.setClickable(true);
                findViewById(R.id.fl_container).setEnabled(true);
                this.f30652bK.setEnabled(true);
                return;
            default:
                return;
        }
    }

    public void setPermission(VideoDetails.AuthError authError) {
        if (authError != null) {
            mo4353a(99999, authError.getKey());
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.p322c.GSYMediaPlayerListener
    /* renamed from: a */
    public void mo4353a(int i, int i2) {
        if (i == 99999) {
            this.f30658bQ = i2;
            LogUtils.m31413b("=====当前网络错误" + i2);
        }
        if (this.f34237bp) {
            this.f34237bp = false;
            m5024aE();
            if (this.f34219bE != null) {
                this.f34219bE.mo5603g(this.f34247bz, this.f34216bB, this);
                return;
            }
            return;
        }
        if (!(i == 38 || i == -38)) {
            try {
                setStateAndUi(7);
                m5023aF();
            } catch (Exception e) {
                Log.e("--test--", "--onerror:  " + e.getLocalizedMessage());
            }
            if (this.f34219bE != null) {
                this.f34219bE.mo5603g(this.f34247bz, this.f34216bB, this);
            }
        }
        if (this.f34196av) {
            mo5060O();
            this.f34160aE.setVisibility(8);
        }
    }

    public GSYRenderView getTextureView() {
        return this.f34145M;
    }

    public float getCurrentRotation() {
        return this.f34151S;
    }

    /* renamed from: R_ */
    public boolean m9187R_() {
        return this.f34236bo;
    }

    public float getTextureViewRotation() {
        return getTextureView().m5200b();
    }

    public void setTextureViewRotation(int i) {
        getTextureView().m5213a(i);
        getTextureView().m5214a();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        super.onProgressChanged(seekBar, i, z);
        int duration = getDuration();
        if (duration > 0) {
            this.f34161aF.setText(CommonUtil.m5519a((int) ((i / 100.0f) * duration)));
            if (this.f30655bN != null) {
            }
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (R.id.fl_container == view.getId() || view.getId() == R.id.progress) {
            switch (motionEvent.getAction()) {
                case 0:
                    SampleCoverVideoListener lVar = this.f30657bP;
                    if (lVar != null) {
                        lVar.mo8847a(true);
                    }
                    m9177b(true);
                    m9176d(true);
                    setSeekBarHeight(6);
                    this.f30659bR = true;
                    break;
                case 1:
                    m9177b(false);
                    setSeekBarHeight(1);
                    this.f34185ak = false;
                    SampleCoverVideoListener lVar2 = this.f30657bP;
                    if (lVar2 != null) {
                        lVar2.mo8847a(false);
                    }
                    if (5 == getCurrentState()) {
                        m9174o();
                    }
                    this.f30659bR = false;
                    break;
            }
        }
        return super.onTouch(view, motionEvent);
    }

    private void setSeekBarHeight(int i) {
        ViewGroup.LayoutParams layoutParams = this.f30652bK.getLayoutParams();
        layoutParams.height = SizeUtils.m30309a(i);
        this.f30652bK.setLayoutParams(layoutParams);
    }

    /* renamed from: a */
    public void m9179a(String str, int i, int i2, int i3) {
        this.f30660c = str;
        this.f30661d = i;
        ImageLoaderUtils.m11515a(getContext().getApplicationContext(), str, this.f30648a);
    }

    /* renamed from: a */
    public void m9180a(String str, int i) {
        this.f30660c = str;
        this.f30661d = i;
        ImageLoaderUtils.m11515a(getContext().getApplicationContext(), str, this.f30648a);
    }

    /* renamed from: a */
    public void m9181a(String str) {
        this.f30660c = str;
        ImageLoaderUtils.m11515a(getContext().getApplicationContext(), str, this.f30648a);
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer
    /* renamed from: a */
    public GSYBaseVideoPlayer mo4350a(Context context, boolean z, boolean z2) {
        GSYBaseVideoPlayer a = super.mo4350a(context, z, z2);
        ((SampleCoverVideo) a).m9180a(this.f30660c, this.f30661d);
        return a;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer
    /* renamed from: a */
    public GSYBaseVideoPlayer mo5080a(Point point, boolean z, boolean z2) {
        SampleCoverVideo sampleCoverVideo = (SampleCoverVideo) super.mo5080a(point, z, z2);
        sampleCoverVideo.f34199ay.setVisibility(8);
        sampleCoverVideo.f34199ay = null;
        return sampleCoverVideo;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYTextureRenderView, com.shuyu.gsyvideoplayer.render.view.p329a.IGSYSurfaceListener
    /* renamed from: a */
    public void mo5068a(Surface surface) {
        super.mo5068a(surface);
        if (this.f34166aK != null && this.f34166aK.getVisibility() == 0) {
            this.f34166aK.setVisibility(4);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: a */
    public void mo5054a(View view, int i) {
        if (view == this.f34166aK && i != 0) {
            return;
        }
        if (view == this.f34167aL && i == 0) {
            view.setVisibility(4);
        } else {
            super.mo5054a(view, i);
        }
    }

    /* renamed from: a */
    public void m9178a(boolean z) {
        mo5054a(this.f34157aB, z ? 0 : 4);
    }

    /* renamed from: b */
    public void m9177b(boolean z) {
        mo5054a((View) this.f34165aJ, z ? 0 : 4);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: d */
    public void mo4325d() {
        super.mo4325d();
        mo5054a((View) this.f34165aJ, 4);
        mo5054a(this.f30652bK, 4);
        m9178a(false);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    /* renamed from: e */
    public void mo4999e() {
        super.mo4999e();
        mo5054a((View) this.f34165aJ, 4);
        mo5054a(this.f30652bK, 0);
        m9178a(true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: f */
    public void mo4322f() {
        super.mo4322f();
        mo5054a(this.f34199ay, 0);
        mo5054a((View) this.f34164aI, 4);
        m9176d(false);
    }

    /* renamed from: d */
    private void m9176d(boolean z) {
        int i = 0;
        this.f34161aF.setVisibility(z ? 0 : 4);
        this.f34162aG.setVisibility(z ? 0 : 4);
        TextView textView = this.f30654bM;
        if (!z) {
            i = 4;
        }
        textView.setVisibility(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: g */
    public void mo4320g() {
        mo5054a((View) this.f34164aI, 4);
        mo5054a(this.f34167aL, 0);
        mo5054a(this.f34199ay, 4);
    }

    /* renamed from: S_ */
    public void m9186S_() {
        this.f30649b.setVisibility(4);
    }

    /* renamed from: T_ */
    public void m9185T_() {
        getTitleTextView().setVisibility(8);
        getBackButton().setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYTextureRenderView
    /* renamed from: j */
    public void mo5061j() {
        super.mo5061j();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: k */
    public void mo4317k() {
        Debuger.m5499a("changeUiToPlayingShow");
        mo5054a((View) this.f34164aI, 4);
        if (!this.f30659bR) {
            mo5054a((View) this.f34165aJ, 4);
        }
        mo5054a(this.f34199ay, 4);
        mo5054a(this.f34156aA, 4);
        mo5054a((View) this.f34166aK, 4);
        mo5054a(this.f34160aE, (!this.f34234bm || !this.f34197aw) ? 8 : 0);
        if (this.f34156aA instanceof ENDownloadView) {
            ((ENDownloadView) this.f34156aA).m1936c();
        }
        mo5098b();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer
    /* renamed from: l */
    public void mo5095l() {
        super.mo5095l();
        m9178a(true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: m */
    public void mo4315m() {
        super.mo4315m();
        mo5054a((View) this.f34165aJ, 4);
    }

    /* renamed from: a */
    public void m9183a(VideoInfo2 videoInfo2) {
        if (videoInfo2 != null) {
            this.f30655bN = videoInfo2;
        }
        mo4314q();
    }

    /* renamed from: n */
    public void m9175n() {
        mo4314q();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.p322c.GSYMediaPlayerListener
    /* renamed from: c */
    public void mo5001c(boolean z) {
        super.mo5001c(z);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (this.f34191aq && this.f34234bm) {
            CommonUtil.m5506d(this.f34246by);
        }
        switch (id) {
            case R.id.start /* 2131297076 */:
            case R.id.tvTryAgagin /* 2131297404 */:
                SampleCoverVideoListener lVar = this.f30657bP;
                if (lVar != null) {
                    lVar.mo8848a();
                    return;
                } else {
                    mo4314q();
                    return;
                }
            case R.id.surface_container /* 2131297092 */:
                if (this.f34223bb == 7) {
                    if (this.f34219bE != null) {
                        Debuger.m5499a("onClickStartError");
                        this.f34219bE.mo5606d(this.f34247bz, this.f34216bB, this);
                    }
                    mo5034C();
                    return;
                }
                if (this.f34219bE != null && m5021aH()) {
                    if (this.f34234bm) {
                        Debuger.m5499a("onClickBlankFullscreen");
                        this.f34219bE.mo5588v(this.f34247bz, this.f34216bB, this);
                    } else {
                        Debuger.m5499a("onClickBlank");
                        this.f34219bE.mo5589u(this.f34247bz, this.f34216bB, this);
                    }
                }
                if (this.f34223bb == 2) {
                    GSYVideoManager.m5581c();
                    setStateAndUi(5);
                    return;
                } else if (this.f34223bb == 5) {
                    GSYVideoManager.m5579d();
                    setStateAndUi(2);
                    return;
                } else {
                    return;
                }
            case R.id.thumb /* 2131297125 */:
                if (this.f34195au) {
                    if (TextUtils.isEmpty(this.f34215bA)) {
                        Debuger.m5492c("********" + getResources().getString(R.string.no_url));
                        return;
                    } else if (this.f34223bb == 0) {
                        if (m5046ao()) {
                            mo4366E();
                            return;
                        } else {
                            mo4357U_();
                            return;
                        }
                    } else if (this.f34223bb == 6) {
                        mo4313r();
                        return;
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            case R.id.tvGoShare /* 2131297262 */:
                SampleCoverVideoListener lVar2 = this.f30657bP;
                if (lVar2 != null) {
                    lVar2.mo8846b();
                    return;
                }
                return;
            case R.id.tvGoVip /* 2131297263 */:
                SampleCoverVideoListener lVar3 = this.f30657bP;
                if (lVar3 != null) {
                    lVar3.mo8845c();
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
    public void mo4352a(int i, int i2, int i3, int i4) {
        super.mo4352a(i, i2, i3, i4);
    }

    /* renamed from: o */
    public void m9174o() {
        L.m6439a("SampleCoverVideo", "mCurrentState = " + this.f34223bb);
        getGSYVideoManager().mo4960t();
        setStateAndUi(2);
        m9184a(2);
        mo4317k();
    }

    /* renamed from: p */
    public void m9173p() {
        getGSYVideoManager().mo4958v();
        setStateAndUi(5);
        mo4322f();
        mo5033a();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: q */
    public void mo4314q() {
        super.mo4314q();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: r */
    public void mo4313r() {
        if (this.f34234bm && this.f34196av && this.f34197aw) {
            mo5054a(this.f34160aE, 0);
        } else if (this.f34223bb == 1) {
            if (this.f34165aJ == null) {
                return;
            }
            if (this.f34165aJ.getVisibility() == 0) {
                mo5095l();
            } else {
                mo4325d();
            }
        } else if (this.f34223bb == 2) {
            if (this.f34165aJ == null) {
                return;
            }
            if (this.f34165aJ.getVisibility() == 0) {
                m5108J();
            } else {
                mo4317k();
            }
        } else if (this.f34223bb == 5) {
            if (this.f34165aJ != null) {
                mo4322f();
            }
        } else if (this.f34223bb == 6) {
            if (this.f34165aJ == null) {
                return;
            }
            if (this.f34165aJ.getVisibility() == 0) {
                m5105M();
            } else {
                mo4362I();
            }
        } else if (this.f34223bb == 3 && this.f34165aJ != null) {
            if (this.f34165aJ.getVisibility() == 0) {
                m5107K();
            } else {
                mo4315m();
            }
        }
    }

    public void setSampleCoverVideoListener(SampleCoverVideoListener lVar) {
        this.f30657bP = lVar;
    }
}

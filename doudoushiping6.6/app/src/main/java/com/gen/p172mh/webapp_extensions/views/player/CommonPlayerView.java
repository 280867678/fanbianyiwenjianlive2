package com.gen.p172mh.webapp_extensions.views.player;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.gen.p172mh.webapp_extensions.C5201R;
import com.gen.p172mh.webapp_extensions.matisse.internal.entity.SelectionSpec;
import com.gen.p172mh.webapp_extensions.utils.C5448a;
import com.gen.p172mh.webapp_extensions.utils.C5450c;
import com.gen.p172mh.webapp_extensions.views.SeekOrBackButton;
import com.gen.p172mh.webapp_extensions.views.player.PlayerLoadingView;
import com.gen.p172mh.webapp_extensions.views.player.custom.AbstractC5658g;
import com.gen.p172mh.webapp_extensions.views.player.custom.C5665k;
import com.gen.p172mh.webapps.utils.Logger;
import com.shuyu.gsyvideoplayer.C11627R;
import com.shuyu.gsyvideoplayer.utils.GSYVideoType;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import java.io.File;
import java.util.List;

/* renamed from: com.gen.mh.webapp_extensions.views.player.CommonPlayerView */
/* loaded from: classes4.dex */
public class CommonPlayerView extends StandardGSYVideoPlayer implements AbstractC5615b {

    /* renamed from: a */
    AbstractC5616c f16158a;

    /* renamed from: b */
    ImageView f16159b;

    /* renamed from: c */
    ImageView f16160c;

    /* renamed from: d */
    RelativeLayout f16161d;

    /* renamed from: f */
    ImageView f16163f;

    /* renamed from: g */
    LinearLayout f16164g;

    /* renamed from: h */
    TextView f16165h;

    /* renamed from: i */
    ImageView f16166i;

    /* renamed from: j */
    RelativeLayout f16167j;

    /* renamed from: l */
    SeekOrBackButton f16169l;

    /* renamed from: m */
    SeekOrBackButton f16170m;

    /* renamed from: o */
    float f16172o;

    /* renamed from: q */
    private boolean f16174q;

    /* renamed from: e */
    boolean f16162e = true;

    /* renamed from: p */
    private boolean f16173p = false;

    /* renamed from: k */
    int f16168k = 15000;

    /* renamed from: n */
    float f16171n = 0.0f;

    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractC5615b
    /* renamed from: a */
    public void mo51785a() {
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractC5615b
    /* renamed from: a */
    public void mo51779a(int i) {
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractC5615b
    /* renamed from: b */
    public StandardGSYVideoPlayer mo51765b() {
        return this;
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractC5615b
    /* renamed from: c */
    public void mo51759c() {
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractC5615b
    /* renamed from: d */
    public void mo51755d() {
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractC5615b
    /* renamed from: e */
    public void mo51751e() {
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractC5615b
    public int getCurPosition() {
        return 0;
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractC5615b
    public boolean getVerticalScreen() {
        return false;
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractC5615b
    public void setAdsUrl(String str) {
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractC5615b
    public void setCollection(boolean z) {
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractC5615b
    public void setHeaderVodUrl(String str) {
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractC5615b
    public void setOtherAdsUrl(String str, long j) {
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractC5615b
    public void setPreViewList(String str, List list, int i) {
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractC5615b
    public void setResolution(String str) {
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractC5615b
    public void setResolutions(List<C5665k> list, String str, File file) {
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractC5615b
    public void setStatusListener(AbstractC5658g gVar) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void touchSurfaceMoveFullLogic(float f, float f2) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void touchSurfaceUp() {
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.gen.p172mh.webapp_extensions.views.player.AbstractC5615b
    public /* bridge */ /* synthetic */ View getFullscreenButton() {
        return super.getFullscreenButton();
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractC5615b
    public void setPlayerControllerCallBack(AbstractC5616c cVar) {
        this.f16158a = cVar;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYTextureRenderView, com.gen.p172mh.webapp_extensions.views.player.AbstractC5615b
    public void changeTextureViewShowType() {
        super.changeTextureViewShowType();
    }

    public CommonPlayerView(Context context) {
        super(context);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.p324c.AbstractC11644a
    public void onPrepared() {
        super.onPrepared();
        float f = this.f16171n;
        if (f != 0.0f) {
            super.onVideoSpeedPlay(f);
            this.f16171n = 0.0f;
        }
        if (this.f16173p && C5674h.f16460f != 1) {
            this.f16173p = false;
            mo51782a(1.0f, 0.0f, "倍速");
            C5674h.f16460f = 1;
        }
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractC5615b
    public void setCover(String str) {
        if (this.mThumbImageViewLayout != null) {
            ImageView imageView = new ImageView(getContext());
            setThumbImageView(imageView);
            this.mThumbImageView.setClickable(false);
            this.mThumbImageViewLayout.setVisibility(0);
            try {
                SelectionSpec.getInstance().imageEngine.load(imageView.getContext(), imageView, Uri.parse(str));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer
    protected void updateStartImage() {
        if (this.mStartButton != null && (this.mStartButton instanceof ImageView)) {
            ImageView imageView = (ImageView) this.mStartButton;
            if (this.mCurrentState == 2) {
                imageView.setImageResource(C5201R.mipmap.icon_player_pause_big);
            } else if (this.mCurrentState == 5) {
                imageView.setImageResource(C5201R.mipmap.icon_player_play_big);
            } else {
                imageView.setImageResource(C11627R.C11629drawable.empty_drawable);
            }
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.gen.p172mh.webapp_extensions.views.player.AbstractC5615b
    public void onClickUiToggle() {
        super.onClickUiToggle();
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public int getLayoutId() {
        return C5201R.C5205layout.web_sdk_player_view;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public int getEnlargeImageRes() {
        return C5201R.mipmap.play_ic_screen_full;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public int getShrinkImageRes() {
        return C5201R.mipmap.icon_player_closefull;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void init(Context context) {
        super.init(context);
        m51886f();
        m51885g();
    }

    /* renamed from: f */
    private void m51886f() {
        this.f16159b = (ImageView) findViewById(C5201R.C5204id.iv_player_setting);
        this.f16160c = (ImageView) findViewById(C5201R.C5204id.iv_play_logo);
        this.f16161d = (RelativeLayout) findViewById(C5201R.C5204id.layout_root_top);
        this.f16163f = (ImageView) findViewById(C5201R.C5204id.fullscreen);
        this.f16164g = (LinearLayout) findViewById(C5201R.C5204id.ll_player_error);
        this.f16165h = (TextView) findViewById(C5201R.C5204id.tv_player_error_re_try);
        this.f16166i = (ImageView) findViewById(C5201R.C5204id.fullscreen_2);
        this.f16167j = (RelativeLayout) findViewById(C5201R.C5204id.surface_container);
        this.f16170m = (SeekOrBackButton) findViewById(C5201R.C5204id.iv_player_seek_to);
        this.f16169l = (SeekOrBackButton) findViewById(C5201R.C5204id.iv_player_back_to);
    }

    /* renamed from: g */
    private void m51885g() {
        getBackButton().setOnClickListener(new View.OnClickListener() { // from class: com.gen.mh.webapp_extensions.views.player.CommonPlayerView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (CommonPlayerView.this.f16158a != null) {
                    CommonPlayerView.this.f16158a.onBackClick(CommonPlayerView.this.isIfCurrentIsFullscreen());
                }
            }
        });
        this.f16159b.setOnClickListener(new View.OnClickListener() { // from class: com.gen.mh.webapp_extensions.views.player.CommonPlayerView.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (CommonPlayerView.this.f16158a != null) {
                    CommonPlayerView.this.f16158a.showSetting();
                }
            }
        });
        ((PlayerLoadingView) this.mLoadingProgressBar).setViewVisibilityChangeListener(new PlayerLoadingView.AbstractC5583a() { // from class: com.gen.mh.webapp_extensions.views.player.CommonPlayerView.3
            @Override // com.gen.p172mh.webapp_extensions.views.player.PlayerLoadingView.AbstractC5583a
            /* renamed from: a */
            public void mo51862a(int i) {
                if (i == 0) {
                    CommonPlayerView.this.mStartButton.setVisibility(4);
                } else {
                    CommonPlayerView.this.mStartButton.setVisibility(0);
                }
            }
        });
        this.f16165h.setOnClickListener(new View.OnClickListener() { // from class: com.gen.mh.webapp_extensions.views.player.CommonPlayerView.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (CommonPlayerView.this.f16158a != null) {
                    CommonPlayerView.this.f16158a.reTry();
                }
            }
        });
        this.f16166i.setOnClickListener(new View.OnClickListener() { // from class: com.gen.mh.webapp_extensions.views.player.CommonPlayerView.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
            }
        });
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.gen.p172mh.webapp_extensions.views.player.AbstractC5615b
    public void setIfCurrentIsFullscreen(boolean z) {
        super.setIfCurrentIsFullscreen(z);
        int a = (int) C5450c.m52105a(getContext(), 30.0f);
        if (z) {
            this.f16166i.setVisibility(0);
            this.f16164g.setPadding(0, a * 2, 0, 0);
            this.f16163f.setImageResource(getShrinkImageRes());
            this.f16161d.setPadding(a, 0, a, 0);
            this.mBottomContainer.setPadding(a, 0, a, 0);
            return;
        }
        this.f16166i.setVisibility(8);
        this.f16164g.setPadding(0, 0, 0, 0);
        this.f16163f.setImageResource(getEnlargeImageRes());
        this.f16161d.setPadding(0, 0, 0, 0);
        this.mBottomContainer.setPadding(0, 0, 0, 0);
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractC5615b
    /* renamed from: a */
    public void mo51782a(float f, float f2, String str) {
        this.f16171n = f;
        if (getCurrentState() == 2) {
            super.onVideoSpeedPlay(f);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    protected void touchSurfaceDown(float f, float f2) {
        Logger.m51441i("touchSurfaceDown:" + f);
        this.f16172o = f;
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.gen.p172mh.webapp_extensions.views.player.AbstractC5615b
    public void hideAllWidget() {
        super.hideAllWidget();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void setViewShowState(View view, int i) {
        if (view != null) {
            if (!(view.getVisibility() == i)) {
                int id = view.getId();
                super.setViewShowState(view, i);
                if (!this.f16162e) {
                    this.mTopContainer.setVisibility(8);
                    this.mBottomContainer.setVisibility(8);
                    this.mStartButton.setVisibility(8);
                } else if (id == C5201R.C5204id.layout_top) {
                    if (i == 0) {
                        this.mTopContainer.setAnimation(C5448a.m52115c(150));
                    } else {
                        this.mTopContainer.setAnimation(C5448a.m52114d(150));
                    }
                } else if (id == C5201R.C5204id.layout_bottom) {
                    if (i == 0) {
                        this.mBottomContainer.setAnimation(C5448a.m52112f(150));
                    } else {
                        this.mBottomContainer.setAnimation(C5448a.m52113e(150));
                    }
                    this.mStartButton.setVisibility(i);
                }
                if (getCurrentState() == 1 || getCurrentState() == 3) {
                }
            }
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.p324c.AbstractC11644a
    public void onAutoCompletion() {
        super.onAutoCompletion();
        if (this.f16174q) {
            new Handler().postDelayed(new Runnable() { // from class: com.gen.mh.webapp_extensions.views.player.CommonPlayerView.6
                @Override // java.lang.Runnable
                public void run() {
                    CommonPlayerView.this.startPlayLogic();
                }
            }, 0L);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void changeUiToNormal() {
        super.changeUiToNormal();
        Log.e(getClass().getName(), "changeUiToNormal");
        this.mStartButton.setVisibility(8);
        LinearLayout linearLayout = this.f16164g;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void changeUiToError() {
        super.changeUiToError();
        Log.e(getClass().getName(), "changeUiToError");
        LinearLayout linearLayout = this.f16164g;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void touchDoubleUp() {
        RelativeLayout relativeLayout = this.f16167j;
        if (relativeLayout == null) {
            return;
        }
        if (relativeLayout.getWidth() / 2 < this.f16172o) {
            m51884h();
        } else {
            m51883i();
        }
    }

    /* renamed from: h */
    private void m51884h() {
        int currentPositionWhenPlaying = getCurrentPositionWhenPlaying();
        if (this.f16168k + currentPositionWhenPlaying <= getDuration()) {
            seekTo(currentPositionWhenPlaying + this.f16168k);
            this.f16170m.setVisibility(0);
            this.f16170m.postDelayed(new Runnable() { // from class: com.gen.mh.webapp_extensions.views.player.CommonPlayerView.7
                @Override // java.lang.Runnable
                public void run() {
                    CommonPlayerView.this.f16170m.setVisibility(8);
                }
            }, 3000L);
        }
    }

    /* renamed from: i */
    private void m51883i() {
        int currentPositionWhenPlaying = getCurrentPositionWhenPlaying();
        int i = this.f16168k;
        if (currentPositionWhenPlaying - i > 0) {
            seekTo(currentPositionWhenPlaying - i);
        }
        this.f16169l.setVisibility(0);
        this.f16169l.postDelayed(new Runnable() { // from class: com.gen.mh.webapp_extensions.views.player.CommonPlayerView.8
            @Override // java.lang.Runnable
            public void run() {
                CommonPlayerView.this.f16169l.setVisibility(8);
            }
        }, 3000L);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.gen.p172mh.webapp_extensions.views.player.AbstractC5615b
    public boolean setUp(String str, boolean z, String str2) {
        this.f16173p = true;
        C5669f.f16445f = 1;
        GSYVideoType.setShowType(0);
        return super.setUp(str, z, str2);
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractC5615b
    public void setLogo(String str) {
        SelectionSpec.getInstance().imageEngine.load(this.f16160c.getContext(), this.f16160c, Uri.parse(str));
        this.f16160c.setVisibility(0);
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractC5615b
    public void setControl(boolean z) {
        this.f16162e = z;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.gen.p172mh.webapp_extensions.views.player.AbstractC5615b
    public boolean isPlaying() {
        return getCurrentState() == 2;
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractC5615b
    public float getVolume() {
        return this.mAudioManager.getStreamVolume(3) / this.mAudioManager.getStreamMaxVolume(3);
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractC5615b
    public void startClick(View.OnClickListener onClickListener) {
        getFullscreenButton().setOnClickListener(onClickListener);
        this.f16166i.setOnClickListener(onClickListener);
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractC5615b
    public void setLoopPlay(boolean z) {
        this.f16174q = z;
    }
}

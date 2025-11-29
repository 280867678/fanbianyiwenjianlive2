package com.gen.mh.webapp_extensions.views.player;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.gen.mh.webapp_extensions.R;
import com.gen.mh.webapp_extensions.matisse.internal.entity.SelectionSpec;
import com.gen.mh.webapp_extensions.utils.AnimationUtil;
import com.gen.mh.webapp_extensions.utils.DeviceUtils;
import com.gen.mh.webapp_extensions.views.SeekOrBackButton;
import com.gen.mh.webapp_extensions.views.player.custom.PlayerStatesListener;
import com.gen.mh.webapp_extensions.views.player.custom.ResourceEntity;
import com.gen.mh.webapps.utils.Logger;
import com.shuyu.gsyvideoplayer.utils.GSYVideoType;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import java.io.File;
import java.util.List;

public class CommonPlayerView extends StandardGSYVideoPlayer implements IPlayer {
    ImageView fullScreen2;
    boolean isControl = true;
    private boolean isLoopPlay;
    private boolean isNeedRestSpeed = null;
    SeekOrBackButton ivBackTo;
    ImageView ivFullScreen;
    ImageView ivLogo;
    SeekOrBackButton ivSeekTo;
    ImageView ivSetting;
    LinearLayout llError;
    RelativeLayout mSurface;
    int offsetSecond = 15000;
    PlayerControllerCallBack playerControllerCallBack;
    RelativeLayout rlRootTop;
    float speed = null;
    float startX;
    TextView tvError;

    public void clarityOnClickBack(int i) {
    }

    public int getCurPosition() {
        return 0;
    }

    public boolean getVerticalScreen() {
        return false;
    }

    public void onFullScreen() {
    }

    public StandardGSYVideoPlayer provideView() {
        return this;
    }

    public void quiteFullScreen() {
    }

    public void setAdsUrl(String str) {
    }

    public void setCollection(boolean z) {
    }

    public void setHeaderVodUrl(String str) {
    }

    public void setOtherAdsUrl(String str, long j) {
    }

    public void setPreViewList(String str, List list, int i) {
    }

    public void setResolution(String str) {
    }

    public void setResolutions(List<ResourceEntity> list, String str, File file) {
    }

    public void setStatusListener(PlayerStatesListener playerStatesListener) {
    }

    public void speedOnClickBack() {
    }

    public void toggleLock() {
    }

    protected void touchSurfaceMoveFullLogic(float f, float f2) {
    }

    protected void touchSurfaceUp() {
    }

    public /* bridge */ /* synthetic */ View getFullscreenButton() {
        return super.getFullscreenButton();
    }

    public void setPlayerControllerCallBack(PlayerControllerCallBack playerControllerCallBack) {
        this.playerControllerCallBack = playerControllerCallBack;
    }

    public void changeTextureViewShowType() {
        super.changeTextureViewShowType();
    }

    public CommonPlayerView(Context context) {
        super(context);
    }

    public void onPrepared() {
        super.onPrepared();
        float f = this.speed;
        if (f != 0.0f) {
            super.onVideoSpeedPlay(f);
            this.speed = 0.0f;
        }
        if (this.isNeedRestSpeed && VideoSpeedPlayView.videoPlaySpeedType != 1) {
            this.isNeedRestSpeed = false;
            onVideoSpeedPlay(1.0f, 0.0f, "倍速");
            VideoSpeedPlayView.videoPlaySpeedType = 1;
        }
    }

    public void setCover(String str) {
        if (this.mThumbImageViewLayout != null) {
            View imageView = new ImageView(getContext());
            setThumbImageView(imageView);
            this.mThumbImageView.setClickable(false);
            this.mThumbImageViewLayout.setVisibility(0);
            try {
                SelectionSpec.getInstance().imageEngine.load(imageView.getContext(), imageView, Uri.parse(str));
            } catch (String str2) {
                str2.printStackTrace();
            }
        }
    }

    protected void updateStartImage() {
        View view = this.mStartButton;
        if (view != null && (view instanceof ImageView)) {
            ImageView imageView = (ImageView) view;
            int i = this.mCurrentState;
            if (i == 2) {
                imageView.setImageResource(R.mipmap.icon_player_pause_big);
            } else if (i == 5) {
                imageView.setImageResource(R.mipmap.icon_player_play_big);
            } else {
                imageView.setImageResource(com.shuyu.gsyvideoplayer.R.drawable.empty_drawable);
            }
        }
    }

    public void onClickUiToggle() {
        super.onClickUiToggle();
    }

    public int getLayoutId() {
        return R.layout.web_sdk_player_view;
    }

    public int getEnlargeImageRes() {
        return R.mipmap.play_ic_screen_full;
    }

    public int getShrinkImageRes() {
        return R.mipmap.icon_player_closefull;
    }

    protected void init(Context context) {
        super.init(context);
        initView();
        setupView();
    }

    private void initView() {
        this.ivSetting = (ImageView) findViewById(R.id.iv_player_setting);
        this.ivLogo = (ImageView) findViewById(R.id.iv_play_logo);
        this.rlRootTop = (RelativeLayout) findViewById(R.id.layout_root_top);
        this.ivFullScreen = (ImageView) findViewById(R.id.fullscreen);
        this.llError = (LinearLayout) findViewById(R.id.ll_player_error);
        this.tvError = (TextView) findViewById(R.id.tv_player_error_re_try);
        this.fullScreen2 = (ImageView) findViewById(R.id.fullscreen_2);
        this.mSurface = (RelativeLayout) findViewById(R.id.surface_container);
        this.ivSeekTo = (SeekOrBackButton) findViewById(R.id.iv_player_seek_to);
        this.ivBackTo = (SeekOrBackButton) findViewById(R.id.iv_player_back_to);
    }

    private void setupView() {
        getBackButton().setOnClickListener(new CommonPlayerView$1(this));
        this.ivSetting.setOnClickListener(new CommonPlayerView$2(this));
        ((PlayerLoadingView) this.mLoadingProgressBar).setViewVisibilityChangeListener(new PlayerLoadingView$ViewVisibilityChangeListener() {
            public void onVisibilityChange(int i) {
                if (i == 0) {
                    CommonPlayerView.this.mStartButton.setVisibility(4);
                } else {
                    CommonPlayerView.this.mStartButton.setVisibility(0);
                }
            }
        });
        this.tvError.setOnClickListener(new CommonPlayerView$4(this));
        this.fullScreen2.setOnClickListener(new CommonPlayerView$5(this));
    }

    public void setIfCurrentIsFullscreen(boolean z) {
        super.setIfCurrentIsFullscreen(z);
        int dpToPixel = (int) DeviceUtils.dpToPixel(getContext(), 30.0f);
        if (z) {
            this.fullScreen2.setVisibility(0);
            this.llError.setPadding(0, dpToPixel * 2, 0, 0);
            this.ivFullScreen.setImageResource(getShrinkImageRes());
            this.rlRootTop.setPadding(dpToPixel, 0, dpToPixel, 0);
            this.mBottomContainer.setPadding(dpToPixel, 0, dpToPixel, 0);
            return;
        }
        this.fullScreen2.setVisibility(8);
        this.llError.setPadding(0, 0, 0, 0);
        this.ivFullScreen.setImageResource(getEnlargeImageRes());
        this.rlRootTop.setPadding(0, 0, 0, 0);
        this.mBottomContainer.setPadding(0, 0, 0, 0);
    }

    public void onVideoSpeedPlay(float f, float f2, String str) {
        this.speed = f;
        if (getCurrentState() == 2.8E-45f) {
            super.onVideoSpeedPlay(f);
        }
    }

    protected void touchSurfaceDown(float f, float f2) {
        f2 = new StringBuilder();
        f2.append("touchSurfaceDown:");
        f2.append(f);
        Logger.i(f2.toString());
        this.startX = f;
    }

    public void hideAllWidget() {
        super.hideAllWidget();
    }

    protected void setViewShowState(View view, int i) {
        if (view != null) {
            if ((view.getVisibility() == i ? 1 : null) == null) {
                int id = view.getId();
                super.setViewShowState(view, i);
                if (this.isControl == null) {
                    this.mTopContainer.setVisibility(8);
                    this.mBottomContainer.setVisibility(8);
                    this.mStartButton.setVisibility(8);
                } else if (id == R.id.layout_top) {
                    if (i == 0) {
                        this.mTopContainer.setAnimation(AnimationUtil.moveTop2Self(150));
                    } else {
                        this.mTopContainer.setAnimation(AnimationUtil.moveSelf2Top(150));
                    }
                } else if (id == R.id.layout_bottom) {
                    if (i == 0) {
                        this.mBottomContainer.setAnimation(AnimationUtil.moveBottom2Self(150));
                    } else {
                        this.mBottomContainer.setAnimation(AnimationUtil.moveSelf2Bottom(150));
                    }
                    this.mStartButton.setVisibility(i);
                }
                if (getCurrentState() != 1 && getCurrentState() != 3) {
                }
            }
        }
    }

    public void onAutoCompletion() {
        super.onAutoCompletion();
        if (this.isLoopPlay) {
            new Handler().postDelayed(new CommonPlayerView$6(this), 0);
        }
    }

    protected void changeUiToNormal() {
        super.changeUiToNormal();
        Log.e(CommonPlayerView.class.getName(), "changeUiToNormal");
        this.mStartButton.setVisibility(8);
        LinearLayout linearLayout = this.llError;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
    }

    protected void changeUiToError() {
        super.changeUiToError();
        Log.e(CommonPlayerView.class.getName(), "changeUiToError");
        LinearLayout linearLayout = this.llError;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
    }

    protected void touchDoubleUp() {
        RelativeLayout relativeLayout = this.mSurface;
        if (relativeLayout == null) {
            return;
        }
        if (((float) (relativeLayout.getWidth() / 2)) < this.startX) {
            goSeekPlay();
        } else {
            goBackPlay();
        }
    }

    private void goSeekPlay() {
        int currentPositionWhenPlaying = getCurrentPositionWhenPlaying();
        if (this.offsetSecond + currentPositionWhenPlaying <= getDuration()) {
            seekTo((long) (currentPositionWhenPlaying + this.offsetSecond));
            this.ivSeekTo.setVisibility(0);
            this.ivSeekTo.postDelayed(new CommonPlayerView$7(this), 3000);
        }
    }

    private void goBackPlay() {
        int currentPositionWhenPlaying = getCurrentPositionWhenPlaying();
        int i = this.offsetSecond;
        if (currentPositionWhenPlaying - i > 0) {
            seekTo((long) (currentPositionWhenPlaying - i));
        }
        this.ivBackTo.setVisibility(0);
        this.ivBackTo.postDelayed(new CommonPlayerView$8(this), 3000);
    }

    public boolean setUp(String str, boolean z, String str2) {
        this.isNeedRestSpeed = true;
        VideoScaleView.videoPlaySaleType = 1;
        GSYVideoType.setShowType(0);
        return super.setUp(str, z, str2);
    }

    public void setLogo(String str) {
        SelectionSpec.getInstance().imageEngine.load(this.ivLogo.getContext(), this.ivLogo, Uri.parse(str));
        this.ivLogo.setVisibility(0);
    }

    public void setControl(boolean z) {
        this.isControl = z;
    }

    public boolean isPlaying() {
        return getCurrentState() == 2;
    }

    public float getVolume() {
        return ((float) this.mAudioManager.getStreamVolume(3)) / ((float) this.mAudioManager.getStreamMaxVolume(3));
    }

    public void startClick(OnClickListener onClickListener) {
        getFullscreenButton().setOnClickListener(onClickListener);
        this.fullScreen2.setOnClickListener(onClickListener);
    }

    public void setLoopPlay(boolean z) {
        this.isLoopPlay = z;
    }
}

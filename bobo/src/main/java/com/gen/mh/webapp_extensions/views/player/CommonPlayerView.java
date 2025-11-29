package com.gen.mh.webapp_extensions.views.player;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.gen.mh.webapp_extensions.R;
import com.gen.mh.webapp_extensions.matisse.internal.entity.SelectionSpec;
import com.gen.mh.webapp_extensions.utils.AnimationUtil;
import com.gen.mh.webapp_extensions.utils.DeviceUtils;
import com.gen.mh.webapp_extensions.views.SeekOrBackButton;
import com.gen.mh.webapp_extensions.views.player.PlayerLoadingView;
import com.gen.mh.webapp_extensions.views.player.custom.PlayerStatesListener;
import com.gen.mh.webapp_extensions.views.player.custom.ResourceEntity;
import com.gen.mh.webapps.utils.Logger;
import com.shuyu.gsyvideoplayer.utils.GSYVideoType;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import java.io.File;
import java.util.List;
import org.objectweb.asm.Opcodes;

public class CommonPlayerView extends StandardGSYVideoPlayer implements IPlayer {
    ImageView fullScreen2;
    boolean isControl = true;
    private boolean isLoopPlay;
    private boolean isNeedRestSpeed = false;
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
    float speed = 0.0f;
    float startX;
    TextView tvError;

    @Override // com.gen.mh.webapp_extensions.views.player.IPlayer
    public void clarityOnClickBack(int i) {
    }

    @Override // com.gen.mh.webapp_extensions.views.player.IPlayer
    public int getCurPosition() {
        return 0;
    }

    @Override // com.gen.mh.webapp_extensions.views.player.IPlayer
    public boolean getVerticalScreen() {
        return false;
    }

    @Override // com.gen.mh.webapp_extensions.views.player.IPlayer
    public void onFullScreen() {
    }

    @Override // com.gen.mh.webapp_extensions.views.player.IPlayer
    public StandardGSYVideoPlayer provideView() {
        return this;
    }

    @Override // com.gen.mh.webapp_extensions.views.player.IPlayer
    public void quiteFullScreen() {
    }

    @Override // com.gen.mh.webapp_extensions.views.player.IPlayer
    public void setAdsUrl(String str) {
    }

    @Override // com.gen.mh.webapp_extensions.views.player.IPlayer
    public void setCollection(boolean z) {
    }

    @Override // com.gen.mh.webapp_extensions.views.player.IPlayer
    public void setHeaderVodUrl(String str) {
    }

    @Override // com.gen.mh.webapp_extensions.views.player.IPlayer
    public void setOtherAdsUrl(String str, long j) {
    }

    @Override // com.gen.mh.webapp_extensions.views.player.IPlayer
    public void setPreViewList(String str, List list, int i) {
    }

    @Override // com.gen.mh.webapp_extensions.views.player.IPlayer
    public void setResolution(String str) {
    }

    @Override // com.gen.mh.webapp_extensions.views.player.IPlayer
    public void setResolutions(List<ResourceEntity> list, String str, File file) {
    }

    @Override // com.gen.mh.webapp_extensions.views.player.IPlayer
    public void setStatusListener(PlayerStatesListener playerStatesListener) {
    }

    @Override // com.gen.mh.webapp_extensions.views.player.IPlayer
    public void speedOnClickBack() {
    }

    @Override // com.gen.mh.webapp_extensions.views.player.IPlayer
    public void toggleLock() {
    }

    /* access modifiers changed from: protected */
    public void touchSurfaceMoveFullLogic(float f, float f2) {
    }

    /* access modifiers changed from: protected */
    public void touchSurfaceUp() {
    }

    @Override // com.gen.mh.webapp_extensions.views.player.IPlayer
    public /* bridge */ /* synthetic */ View getFullscreenButton() {
        return CommonPlayerView.super.getFullscreenButton();
    }

    @Override // com.gen.mh.webapp_extensions.views.player.IPlayer
    public void setPlayerControllerCallBack(PlayerControllerCallBack playerControllerCallBack2) {
        this.playerControllerCallBack = playerControllerCallBack2;
    }

    @Override // com.gen.mh.webapp_extensions.views.player.IPlayer
    public void changeTextureViewShowType() {
        CommonPlayerView.super.changeTextureViewShowType();
    }

    public CommonPlayerView(Context context) {
        super(context);
    }

    public void onPrepared() {
        CommonPlayerView.super.onPrepared();
        float f = this.speed;
        if (f != 0.0f) {
            CommonPlayerView.super.onVideoSpeedPlay(f);
            this.speed = 0.0f;
        }
        if (this.isNeedRestSpeed && VideoSpeedPlayView.videoPlaySpeedType != 1) {
            this.isNeedRestSpeed = false;
            onVideoSpeedPlay(1.0f, 0.0f, "倍速");
            VideoSpeedPlayView.videoPlaySpeedType = 1;
        }
    }

    @Override // com.gen.mh.webapp_extensions.views.player.IPlayer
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

    /* access modifiers changed from: protected */
    public void updateStartImage() {
        if (this.mStartButton != null && (this.mStartButton instanceof ImageView)) {
            ImageView imageView = (ImageView) this.mStartButton;
            if (this.mCurrentState == 2) {
                imageView.setImageResource(R.mipmap.icon_player_pause_big);
            } else if (this.mCurrentState == 5) {
                imageView.setImageResource(R.mipmap.icon_player_play_big);
            } else {
                imageView.setImageResource(com.shuyu.gsyvideoplayer.R.drawable.empty_drawable);
            }
        }
    }

    @Override // com.gen.mh.webapp_extensions.views.player.IPlayer
    public void onClickUiToggle() {
        CommonPlayerView.super.onClickUiToggle();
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

    /* access modifiers changed from: protected */
    public void init(Context context) {
        CommonPlayerView.super.init(context);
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
        getBackButton().setOnClickListener(new View.OnClickListener() {
            /* class com.gen.mh.webapp_extensions.views.player.CommonPlayerView.AnonymousClass1 */

            public void onClick(View view) {
                if (CommonPlayerView.this.playerControllerCallBack != null) {
                    CommonPlayerView.this.playerControllerCallBack.onBackClick(CommonPlayerView.this.isIfCurrentIsFullscreen());
                }
            }
        });
        this.ivSetting.setOnClickListener(new View.OnClickListener() {
            /* class com.gen.mh.webapp_extensions.views.player.CommonPlayerView.AnonymousClass2 */

            public void onClick(View view) {
                if (CommonPlayerView.this.playerControllerCallBack != null) {
                    CommonPlayerView.this.playerControllerCallBack.showSetting();
                }
            }
        });
        ((PlayerLoadingView) this.mLoadingProgressBar).setViewVisibilityChangeListener(new PlayerLoadingView.ViewVisibilityChangeListener() {
            /* class com.gen.mh.webapp_extensions.views.player.CommonPlayerView.AnonymousClass3 */

            @Override // com.gen.mh.webapp_extensions.views.player.PlayerLoadingView.ViewVisibilityChangeListener
            public void onVisibilityChange(int i) {
                if (i == 0) {
                    CommonPlayerView.this.mStartButton.setVisibility(4);
                } else {
                    CommonPlayerView.this.mStartButton.setVisibility(0);
                }
            }
        });
        this.tvError.setOnClickListener(new View.OnClickListener() {
            /* class com.gen.mh.webapp_extensions.views.player.CommonPlayerView.AnonymousClass4 */

            public void onClick(View view) {
                if (CommonPlayerView.this.playerControllerCallBack != null) {
                    CommonPlayerView.this.playerControllerCallBack.reTry();
                }
            }
        });
        this.fullScreen2.setOnClickListener(new View.OnClickListener() {
            /* class com.gen.mh.webapp_extensions.views.player.CommonPlayerView.AnonymousClass5 */

            public void onClick(View view) {
            }
        });
    }

    @Override // com.gen.mh.webapp_extensions.views.player.IPlayer
    public void setIfCurrentIsFullscreen(boolean z) {
        CommonPlayerView.super.setIfCurrentIsFullscreen(z);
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

    @Override // com.gen.mh.webapp_extensions.views.player.IPlayer
    public void onVideoSpeedPlay(float f, float f2, String str) {
        this.speed = f;
        if (getCurrentState() == 2) {
            CommonPlayerView.super.onVideoSpeedPlay(f);
        }
    }

    /* access modifiers changed from: protected */
    public void touchSurfaceDown(float f, float f2) {
        Logger.i("touchSurfaceDown:" + f);
        this.startX = f;
    }

    @Override // com.gen.mh.webapp_extensions.views.player.IPlayer
    public void hideAllWidget() {
        CommonPlayerView.super.hideAllWidget();
    }

    /* access modifiers changed from: protected */
    public void setViewShowState(View view, int i) {
        if (view != null) {
            if (!(view.getVisibility() == i)) {
                int id = view.getId();
                CommonPlayerView.super.setViewShowState(view, i);
                if (!this.isControl) {
                    this.mTopContainer.setVisibility(8);
                    this.mBottomContainer.setVisibility(8);
                    this.mStartButton.setVisibility(8);
                } else if (id == R.id.layout_top) {
                    if (i == 0) {
                        this.mTopContainer.setAnimation(AnimationUtil.moveTop2Self(Opcodes.FCMPG));
                    } else {
                        this.mTopContainer.setAnimation(AnimationUtil.moveSelf2Top(Opcodes.FCMPG));
                    }
                } else if (id == R.id.layout_bottom) {
                    if (i == 0) {
                        this.mBottomContainer.setAnimation(AnimationUtil.moveBottom2Self(Opcodes.FCMPG));
                    } else {
                        this.mBottomContainer.setAnimation(AnimationUtil.moveSelf2Bottom(Opcodes.FCMPG));
                    }
                    this.mStartButton.setVisibility(i);
                }
                if (getCurrentState() == 1 || getCurrentState() == 3) {
                }
            }
        }
    }

    public void onAutoCompletion() {
        CommonPlayerView.super.onAutoCompletion();
        if (this.isLoopPlay) {
            new Handler().postDelayed(new Runnable() {
                /* class com.gen.mh.webapp_extensions.views.player.CommonPlayerView.AnonymousClass6 */

                public void run() {
                    CommonPlayerView.this.startPlayLogic();
                }
            }, 0);
        }
    }

    /* access modifiers changed from: protected */
    public void changeUiToNormal() {
        CommonPlayerView.super.changeUiToNormal();
        Log.e(getClass().getName(), "changeUiToNormal");
        this.mStartButton.setVisibility(8);
        LinearLayout linearLayout = this.llError;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
    }

    /* access modifiers changed from: protected */
    public void changeUiToError() {
        CommonPlayerView.super.changeUiToError();
        Log.e(getClass().getName(), "changeUiToError");
        LinearLayout linearLayout = this.llError;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
    }

    /* access modifiers changed from: protected */
    public void touchDoubleUp() {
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
            this.ivSeekTo.postDelayed(new Runnable() {
                /* class com.gen.mh.webapp_extensions.views.player.CommonPlayerView.AnonymousClass7 */

                public void run() {
                    CommonPlayerView.this.ivSeekTo.setVisibility(8);
                }
            }, 3000);
        }
    }

    private void goBackPlay() {
        int currentPositionWhenPlaying = getCurrentPositionWhenPlaying();
        int i = this.offsetSecond;
        if (currentPositionWhenPlaying - i > 0) {
            seekTo((long) (currentPositionWhenPlaying - i));
        }
        this.ivBackTo.setVisibility(0);
        this.ivBackTo.postDelayed(new Runnable() {
            /* class com.gen.mh.webapp_extensions.views.player.CommonPlayerView.AnonymousClass8 */

            public void run() {
                CommonPlayerView.this.ivBackTo.setVisibility(8);
            }
        }, 3000);
    }

    @Override // com.gen.mh.webapp_extensions.views.player.IPlayer
    public boolean setUp(String str, boolean z, String str2) {
        this.isNeedRestSpeed = true;
        VideoScaleView.videoPlaySaleType = 1;
        GSYVideoType.setShowType(0);
        return CommonPlayerView.super.setUp(str, z, str2);
    }

    @Override // com.gen.mh.webapp_extensions.views.player.IPlayer
    public void setLogo(String str) {
        SelectionSpec.getInstance().imageEngine.load(this.ivLogo.getContext(), this.ivLogo, Uri.parse(str));
        this.ivLogo.setVisibility(0);
    }

    @Override // com.gen.mh.webapp_extensions.views.player.IPlayer
    public void setControl(boolean z) {
        this.isControl = z;
    }

    @Override // com.gen.mh.webapp_extensions.views.player.IPlayer
    public boolean isPlaying() {
        return getCurrentState() == 2;
    }

    @Override // com.gen.mh.webapp_extensions.views.player.IPlayer
    public float getVolume() {
        return ((float) this.mAudioManager.getStreamVolume(3)) / ((float) this.mAudioManager.getStreamMaxVolume(3));
    }

    @Override // com.gen.mh.webapp_extensions.views.player.IPlayer
    public void startClick(View.OnClickListener onClickListener) {
        getFullscreenButton().setOnClickListener(onClickListener);
        this.fullScreen2.setOnClickListener(onClickListener);
    }

    @Override // com.gen.mh.webapp_extensions.views.player.IPlayer
    public void setLoopPlay(boolean z) {
        this.isLoopPlay = z;
    }
}

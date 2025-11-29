package com.seven.movie.commonres.view;

import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.ImageView;
import com.common.use.util.EncryptUtils;
import com.common.use.util.FileIOUtils;
import com.common.use.util.PathUtils;
import com.danikula.videocache.proxy.ProxyCacheDefaultManager;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonres.image.HImageConfig;
import com.shuyu.gsyvideoplayer.listener.GSYVideoShotSaveListener;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYTextureRenderView;
import java.io.File;
import timber.log.Timber;

/* loaded from: classes10.dex */
public class HPreVideoView extends StandardGSYVideoPlayer {
    private static final String PLAY_TAG = "HPRE";
    private static final String TAG = "HPreVView";
    private ImageView mCoverImage;
    private String playTypeTag = "HPreVideo";
    private String firstFramePath = "";
    private boolean setFirstFrame = false;

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    protected boolean backFromFull(Context context) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer
    public void changeUiToCompleteClear() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void changeUiToCompleteShow() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void changeUiToPlayingBufferingShow() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void changeUiToPreparingShow() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void touchDoubleUp() {
    }

    public HPreVideoView(Context context) {
        super(context);
    }

    public HPreVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public int getLayoutId() {
        return C4053R.C4060layout.view_video_pre;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void init(Context context) {
        int i;
        super.init(context);
        this.mCoverImage = (ImageView) findViewById(C4053R.C4058id.thumbImage);
        if (this.mThumbImageViewLayout != null && ((i = this.mCurrentState) == -1 || i == 0 || i == 7)) {
            this.mThumbImageViewLayout.setVisibility(0);
        }
        this.onAudioFocusChangeListener = new AudioManager.OnAudioFocusChangeListener() { // from class: com.seven.movie.commonres.view.HPreVideoView.1
            @Override // android.media.AudioManager.OnAudioFocusChangeListener
            public void onAudioFocusChange(int i2) {
                if (i2 != -2 && i2 == -1) {
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void changeUiToNormal() {
        super.changeUiToNormal();
    }

    public void uiToNormal() {
        changeUiToNormal();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void changeUiToPlayingShow() {
        super.changeUiToPlayingShow();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void changeUiToError() {
        super.changeUiToError();
        setViewShowState(this.mThumbImageViewLayout, 0);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.listener.GSYMediaPlayerListener
    public void onAutoCompletion() {
        super.onAutoCompletion();
        changeUiToNormal();
        ProxyCacheDefaultManager.getInstance().clearMemCache();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.listener.GSYMediaPlayerListener
    public void onCompletion() {
        onAutoCompletion();
        ProxyCacheDefaultManager.getInstance().clearMemCache();
    }

    private void loadLocalFrame() {
        String str;
        if (!this.setFirstFrame) {
            File file = new File(PathUtils.getExternalAppCachePath() + File.separator + "segment");
            FileIOUtils.createOrExistsDir(file);
            String[] split = this.mUrl.split("http");
            if (split.length > 1) {
                str = split[2];
            } else {
                str = this.mUrl;
            }
            String encryptMD5ToString = EncryptUtils.encryptMD5ToString(str);
            this.firstFramePath = file + File.separator + encryptMD5ToString + ".png";
            final File file2 = new File(this.firstFramePath);
            if (FileIOUtils.isFileExists(file2)) {
                this.setFirstFrame = true;
                loadCoverLocalImage(this.firstFramePath, C4053R.mipmap.air_img_av_traverse);
                return;
            }
            new Handler().postDelayed(new Runnable() { // from class: com.seven.movie.commonres.view.HPreVideoView.2
                @Override // java.lang.Runnable
                public void run() {
                    ((GSYTextureRenderView) HPreVideoView.this).mTextureView.saveFrame(file2, new GSYVideoShotSaveListener() { // from class: com.seven.movie.commonres.view.HPreVideoView.2.1
                        @Override // com.shuyu.gsyvideoplayer.listener.GSYVideoShotSaveListener
                        public void result(boolean z, File file3) {
                            Timber.Tree tag = Timber.tag("HHH");
                            tag.mo18i("saveFrame:" + z + " filePath:" + file3.getPath(), new Object[0]);
                            if (FileIOUtils.isFileExists(new File(HPreVideoView.this.firstFramePath))) {
                                HPreVideoView.this.setFirstFrame = true;
                                HPreVideoView hPreVideoView = HPreVideoView.this;
                                hPreVideoView.loadCoverLocalImage(hPreVideoView.firstFramePath, C4053R.mipmap.air_img_av_traverse);
                            }
                        }
                    });
                }
            }, 100L);
        }
    }

    private void loadFirstFrame() {
        loadLocalFrame();
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(200L);
        alphaAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.seven.movie.commonres.view.HPreVideoView.3
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                HPreVideoView.this.uiToPlayingShow();
            }
        });
        this.mThumbImageViewLayout.startAnimation(alphaAnimation);
    }

    public void uiToPlayingShow() {
        super.changeUiToPlayingShow();
    }

    public void loadCoverImage(String str, int i) {
        new HImageConfig(this.mContext).loadImg(this.mCoverImage, str, i);
    }

    public void loadImage(String str, int i) {
        new HImageConfig(this.mContext).loadRounderImage(this.mCoverImage, str, i);
    }

    public void loadCoverLocalImage(String str, int i) {
        new HImageConfig(this.mContext).loadLocalImg(this.mCoverImage, str, i);
    }

    public String getKey() {
        return this.playTypeTag + TAG + this.mPlayPosition + this.mPlayTag;
    }

    public void start() {
        clickStartIcon();
    }

    public void prepare(String str, String str2, int i) {
        this.playTypeTag = str;
        setPlayTag(PLAY_TAG);
        setPlayPosition(i);
        if (!getCurrentPlayer().isInPlayingState()) {
            setUp(str2, false, "");
        }
        setRotateViewAuto(false);
        setLockLand(false);
        setNeedLockFull(false);
        setShowFullAnimation(false);
        setReleaseWhenLossAudio(false);
        setIsTouchWiget(false);
    }
}

package com.seven.movie.commonres.view;

import android.content.Context;
import android.media.AudioManager.OnAudioFocusChangeListener;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.Animation.AnimationListener;
import android.widget.ImageView;
import com.common.use.util.EncryptUtils;
import com.common.use.util.FileIOUtils;
import com.common.use.util.PathUtils;
import com.danikula.videocache.proxy.ProxyCacheDefaultManager;
import com.seven.movie.commonres.R$id;
import com.seven.movie.commonres.R$layout;
import com.seven.movie.commonres.R$mipmap;
import com.seven.movie.commonres.image.HImageConfig;
import com.shuyu.gsyvideoplayer.listener.GSYVideoShotSaveListener;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import java.io.File;
import timber.log.Timber;
import timber.log.Timber.Tree;

public class HPreVideoView extends StandardGSYVideoPlayer {
    private static final String PLAY_TAG = "HPRE";
    private static final String TAG = "HPreVView";
    private String firstFramePath = "";
    private ImageView mCoverImage;
    private String playTypeTag = "HPreVideo";
    private boolean setFirstFrame = null;

    protected boolean backFromFull(Context context) {
        return false;
    }

    protected void changeUiToCompleteClear() {
    }

    protected void changeUiToCompleteShow() {
    }

    protected void changeUiToPlayingBufferingShow() {
    }

    protected void changeUiToPreparingShow() {
    }

    protected void touchDoubleUp() {
    }

    public HPreVideoView(Context context) {
        super(context);
    }

    public HPreVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public int getLayoutId() {
        return R$layout.view_video_pre;
    }

    protected void init(Context context) {
        super.init(context);
        this.mCoverImage = (ImageView) findViewById(R$id.thumbImage);
        if (this.mThumbImageViewLayout != null) {
            context = this.mCurrentState;
            if (context == -1 || context == null || context == 7) {
                this.mThumbImageViewLayout.setVisibility(0);
            }
        }
        this.onAudioFocusChangeListener = new OnAudioFocusChangeListener() {
            public void onAudioFocusChange(int i) {
                if (i != -2 && i != -1) {
                }
            }
        };
    }

    protected void changeUiToNormal() {
        super.changeUiToNormal();
    }

    public void uiToNormal() {
        changeUiToNormal();
    }

    protected void changeUiToPlayingShow() {
        super.changeUiToPlayingShow();
    }

    protected void changeUiToError() {
        super.changeUiToError();
        setViewShowState(this.mThumbImageViewLayout, 0);
    }

    public void onAutoCompletion() {
        super.onAutoCompletion();
        changeUiToNormal();
        ProxyCacheDefaultManager.getInstance().clearMemCache();
    }

    public void onCompletion() {
        onAutoCompletion();
        ProxyCacheDefaultManager.getInstance().clearMemCache();
    }

    private void loadLocalFrame() {
        if (!this.setFirstFrame) {
            String str;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(PathUtils.getExternalAppCachePath());
            stringBuilder.append(File.separator);
            stringBuilder.append("segment");
            File file = new File(stringBuilder.toString());
            FileIOUtils.createOrExistsDir(file);
            String[] split = this.mUrl.split("http");
            if (split.length > 1) {
                str = split[2];
            } else {
                str = this.mUrl;
            }
            str = EncryptUtils.encryptMD5ToString(str);
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(file);
            stringBuilder2.append(File.separator);
            stringBuilder2.append(str);
            stringBuilder2.append(".png");
            this.firstFramePath = stringBuilder2.toString();
            file = new File(this.firstFramePath);
            if (FileIOUtils.isFileExists(file)) {
                this.setFirstFrame = true;
                loadCoverLocalImage(this.firstFramePath, R$mipmap.air_img_av_traverse);
                return;
            }
            new Handler().postDelayed(new Runnable() {
                public void run() {
                    HPreVideoView.this.mTextureView.saveFrame(file, new GSYVideoShotSaveListener() {
                        public void result(boolean z, File file) {
                            Tree tag = Timber.tag("HHH");
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("saveFrame:");
                            stringBuilder.append(z);
                            stringBuilder.append(" filePath:");
                            stringBuilder.append(file.getPath());
                            tag.i(stringBuilder.toString(), new Object[null]);
                            if (FileIOUtils.isFileExists(new File(HPreVideoView.this.firstFramePath))) {
                                HPreVideoView.this.setFirstFrame = true;
                                z = HPreVideoView.this;
                                z.loadCoverLocalImage(z.firstFramePath, R$mipmap.air_img_av_traverse);
                            }
                        }
                    });
                }
            }, 100);
        }
    }

    private void loadFirstFrame() {
        loadLocalFrame();
        Animation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(200);
        alphaAnimation.setAnimationListener(new AnimationListener() {
            public void onAnimationRepeat(Animation animation) {
            }

            public void onAnimationStart(Animation animation) {
            }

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
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.playTypeTag);
        stringBuilder.append(TAG);
        stringBuilder.append(this.mPlayPosition);
        stringBuilder.append(this.mPlayTag);
        return stringBuilder.toString();
    }

    public void start() {
        clickStartIcon();
    }

    public void prepare(String str, String str2, int i) {
        this.playTypeTag = str;
        setPlayTag(PLAY_TAG);
        setPlayPosition(i);
        if (getCurrentPlayer().isInPlayingState() == null) {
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

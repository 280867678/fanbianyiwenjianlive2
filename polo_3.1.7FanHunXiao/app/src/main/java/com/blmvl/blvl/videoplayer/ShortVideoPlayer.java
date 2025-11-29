package com.blmvl.blvl.videoplayer;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.bean.AppUser;
import com.blmvl.blvl.bean.VideoBean;
import com.blmvl.blvl.videoplayer.ShortVideoPlayer;
import com.comod.baselib.view.LoadingView;
import com.comod.baselib.view.ResizableImageView;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import java.util.HashMap;
import java.util.Random;
import me.pzyhe.gdlrup.R;
import p067e.p103c.p104a.p113k.ImgLoader;
import p067e.p103c.p104a.p113k.ImgUrlUtil;
import p067e.p103c.p104a.p113k.LogUtil;
import p067e.p103c.p104a.p113k.PlayNumUtil;
import p067e.p103c.p104a.p113k.SpUtil;
import p067e.p130f.p131a.p135d.L;
import p067e.p130f.p131a.p135d.ToastUtil;
import p067e.p291s.p292a.p295f.GSYVideoProgressListener;

/* loaded from: classes.dex */
public class ShortVideoPlayer extends StandardGSYVideoPlayer {
    public long lastCheckPostion;
    public VideoListener listener;
    public int mCurSeconds;
    public ImageView mImgPlay;
    public ResizableImageView mImgThumb;
    public RelativeLayout mLayoutLike;
    public LoadingView mLoadingView;
    public ImageView mPlayStatus;
    public VideoBean mVideoBean;
    public int type;
    public float[] num = {-30.0f, -20.0f, 0.0f, 20.0f, 30.0f};
    public long allTime = 500;
    public GestureDetector videoGesture = new GestureDetector(getContext(), new GestureDetector.SimpleOnGestureListener() { // from class: com.blmvl.blvl.videoplayer.ShortVideoPlayer.1
        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            ShortVideoPlayer.this.lastCheckPostion = System.currentTimeMillis();
            if (ShortVideoPlayer.this.listener != null) {
                ShortVideoPlayer.this.listener.likeOnclick();
            }
            ShortVideoPlayer.this.showLikeView(motionEvent);
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            if (System.currentTimeMillis() - ShortVideoPlayer.this.lastCheckPostion > ShortVideoPlayer.this.allTime) {
                ShortVideoPlayer.this.clickStartIcon();
            }
            return super.onSingleTapConfirmed(motionEvent);
        }
    });

    /* loaded from: classes.dex */
    public interface VideoListener {
        void likeOnclick();
    }

    public ShortVideoPlayer(Context context, int i) {
        super(context);
        this.type = i;
    }

    public static ObjectAnimator alpha(View view, float f, float f2, long j, long j2) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "alpha", f, f2);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.setStartDelay(j2);
        ofFloat.setDuration(j);
        return ofFloat;
    }

    private void hideLoadingView() {
        if (this.mLoadingView.getVisibility() == 0) {
            setViewShowState(this.mLoadingView, 8);
        }
    }

    private void hidePlayImgView() {
        if (this.mImgPlay.getVisibility() == 0) {
            setViewShowState(this.mImgPlay, 8);
        }
    }

    private void hideThumbView() {
        if (this.mImgThumb.getVisibility() == 0) {
            setViewShowState(this.mImgThumb, 8);
        }
    }

    private void replayAction() {
        new Handler().postDelayed(new Runnable() { // from class: e.c.a.l.c
            @Override // java.lang.Runnable
            public final void run() {
                ShortVideoPlayer.this.m20175a();
            }
        }, 300L);
    }

    public static ObjectAnimator rotation(View view, long j, long j2, float... fArr) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "rotation", fArr);
        ofFloat.setDuration(j);
        ofFloat.setStartDelay(j2);
        ofFloat.setInterpolator(new TimeInterpolator() { // from class: com.blmvl.blvl.videoplayer.ShortVideoPlayer.3
            @Override // android.animation.TimeInterpolator
            public float getInterpolation(float f) {
                return f;
            }
        });
        return ofFloat;
    }

    public static ObjectAnimator scale(View view, String str, float f, float f2, long j, long j2) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, str, f, f2);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.setStartDelay(j2);
        ofFloat.setDuration(j);
        return ofFloat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showLikeView(MotionEvent motionEvent) {
        final ImageView imageView = new ImageView(this.mContext);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(246, 225);
        layoutParams.leftMargin = ((int) motionEvent.getX()) - 150;
        layoutParams.topMargin = ((int) motionEvent.getY()) - 300;
        imageView.setImageDrawable(getResources().getDrawable(R.drawable.ic_heart));
        imageView.setLayoutParams(layoutParams);
        addView(imageView);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(scale(imageView, "scaleX", 2.0f, 0.9f, 100L, 0L)).with(scale(imageView, "scaleY", 2.0f, 0.9f, 100L, 0L)).with(rotation(imageView, 0L, 0L, this.num[new Random().nextInt(4)])).with(alpha(imageView, 0.0f, 1.0f, 100L, 0L)).with(scale(imageView, "scaleX", 0.9f, 1.0f, 50L, 150L)).with(scale(imageView, "scaleY", 0.9f, 1.0f, 50L, 150L)).with(translationY(imageView, 0.0f, -600.0f, 800L, 400L)).with(alpha(imageView, 1.0f, 0.0f, 300L, 400L)).with(scale(imageView, "scaleX", 1.0f, 3.0f, 700L, 400L)).with(scale(imageView, "scaleY", 1.0f, 3.0f, 700L, 400L));
        animatorSet.start();
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.blmvl.blvl.videoplayer.ShortVideoPlayer.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                ShortVideoPlayer.this.removeViewInLayout(imageView);
            }
        });
    }

    private void showLoadingView() {
        if (this.mLoadingView.getVisibility() != 0) {
            setViewShowState(this.mLoadingView, 0);
        }
    }

    private void showPlayImgView() {
        if (this.mImgPlay.getVisibility() != 0) {
            setViewShowState(this.mImgPlay, 0);
        }
    }

    private void showThumbView() {
        if (this.mImgThumb.getVisibility() != 0) {
            setViewShowState(this.mImgThumb, 0);
        }
    }

    public static ObjectAnimator translationX(View view, float f, float f2, long j, long j2) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "translationX", f, f2);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.setStartDelay(j2);
        ofFloat.setDuration(j);
        return ofFloat;
    }

    public static ObjectAnimator translationY(View view, float f, float f2, long j, long j2) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "translationY", f, f2);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.setStartDelay(j2);
        ofFloat.setDuration(j);
        return ofFloat;
    }

    /* renamed from: a */
    public /* synthetic */ void m20174a(int i, int i2, int i3, int i4) {
        this.mCurSeconds = i3 / 1000;
        ProgressBar progressBar = this.mBottomProgressBar;
        if (progressBar != null) {
            progressBar.setProgress(i);
            this.mBottomProgressBar.setSecondaryProgress(i2);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public int getLayoutId() {
        return R.layout.view_short_video_player;
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void init(Context context) {
        super.init(context);
        this.mIsTouchWiget = false;
        this.mIsTouchWigetFull = false;
        this.mNeedShowWifiTip = false;
        setLooping(true);
        this.mLayoutLike = (RelativeLayout) findViewById(R.id.like_layout);
        this.mLayoutLike.setOnTouchListener(this);
        this.mBottomProgressBar = (ProgressBar) findViewById(R.id.bottom_progressbar);
        this.mBottomProgressBar.setProgress(0);
        this.mBottomProgressBar.setSecondaryProgress(0);
        setGSYVideoProgressListener(new GSYVideoProgressListener() { // from class: e.c.a.l.d
            @Override // p067e.p291s.p292a.p295f.GSYVideoProgressListener
            /* renamed from: a */
            public final void mo4673a(int i, int i2, int i3, int i4) {
                ShortVideoPlayer.this.m20174a(i, i2, i3, i4);
            }
        });
        this.mImgThumb = (ResizableImageView) findViewById(R.id.img_thumb);
        this.mLoadingView = (LoadingView) findViewById(R.id.loadingView);
        this.mImgPlay = (ImageView) findViewById(R.id.img_play);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public boolean isShowNetConfirm() {
        return false;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, p067e.p291s.p292a.p295f.GSYMediaPlayerListener
    public void onBufferingUpdate(int i) {
        super.onBufferingUpdate(i);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (view.getId() != R.id.like_layout) {
            return super.onTouch(view, motionEvent);
        }
        this.videoGesture.onTouchEvent(motionEvent);
        return true;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void release() {
        HashMap hashMap;
        super.release();
        this.mBottomProgressBar.setProgress(0);
        this.mBottomProgressBar.setSecondaryProgress(0);
        try {
            if (this.mVideoBean == null) {
                return;
            }
            if (this.mVideoBean.getUser() == null || AppUser.getInstance().getUser() == null || this.mVideoBean.getUser().getUid() != AppUser.getInstance().getUser().getUid()) {
                String x = SpUtil.m9573D().m9516x();
                if (TextUtils.isEmpty(x)) {
                    hashMap = new HashMap();
                } else {
                    hashMap = (HashMap) JSON.parseObject(x, HashMap.class);
                }
                String valueOf = String.valueOf(this.mVideoBean.getId());
                if (hashMap.containsKey(valueOf)) {
                    Integer num = (Integer) hashMap.get(valueOf);
                    if (num != null) {
                        int max = Math.max(num.intValue(), this.mCurSeconds);
                        if (max > 0) {
                            hashMap.put(valueOf, Integer.valueOf(max));
                            SpUtil.m9573D().m9528l(JSON.toJSONString(hashMap));
                            PlayNumUtil.m9398b().m9400a(this.mVideoBean);
                        }
                    } else if (this.mCurSeconds > 0) {
                        hashMap.put(valueOf, Integer.valueOf(this.mCurSeconds));
                        SpUtil.m9573D().m9528l(JSON.toJSONString(hashMap));
                        PlayNumUtil.m9398b().m9400a(this.mVideoBean);
                    }
                } else if (this.mCurSeconds > 0) {
                    hashMap.put(valueOf, Integer.valueOf(this.mCurSeconds));
                    SpUtil.m9573D().m9528l(JSON.toJSONString(hashMap));
                    PlayNumUtil.m9398b().m9400a(this.mVideoBean);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void resolveUIState(int i) {
        super.resolveUIState(i);
        try {
            super.resolveUIState(i);
            if (i == 0) {
                showThumbView();
                showLoadingView();
                showPlayImgView();
                L.m9079a("--CURRENT_STATE_NORMAL--");
            } else if (i == 1) {
                showThumbView();
                showLoadingView();
                showPlayImgView();
                L.m9079a("--CURRENT_STATE_PREPAREING--");
            } else if (i == 2) {
                L.m9079a("--CURRENT_STATE_PLAYING--");
                hideThumbView();
                hideLoadingView();
                hidePlayImgView();
            } else if (i == 3) {
                showThumbView();
                showLoadingView();
                showPlayImgView();
                L.m9079a("--CURRENT_STATE_PLAYING_BUFFERING_START--");
            } else if (i == 5) {
                L.m9079a("----------CURRENT_STATE_PAUSE---------");
                showThumbView();
                showPlayImgView();
            } else if (i == 6) {
                showThumbView();
                showPlayImgView();
                replayAction();
                L.m9079a("-------CURRENT_STATE_AUTO_COMPLETE----");
            } else if (i == 7) {
                try {
                    L.m9079a("----------CURRENT_STATE_ERROR---------");
                    showThumbView();
                    showPlayImgView();
                    ToastUtil.m9102c(this.mContext, getContext().getString(R.string.str_play_fail_hint));
                    if (this.mVideoBean != null) {
                        LogUtil.m9409a("BL_VIDEO_PLAY_ERROR", this.mVideoBean.getId());
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void setListener(VideoListener videoListener) {
        this.listener = videoListener;
    }

    public void setVideoData(VideoBean videoBean) {
        try {
            this.mVideoBean = videoBean;
            if (videoBean != null) {
                ImgLoader.m9423c(getContext(), ImgUrlUtil.m9418a(videoBean.getY_cover_url(), videoBean.getCover_thumb_url()), this.mImgThumb);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void touchDoubleUp() {
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void touchSurfaceUp() {
        super.touchSurfaceUp();
    }

    /* renamed from: a */
    public /* synthetic */ void m20175a() {
        setUp(this.mUrl, true, "");
        startPlayLogic();
    }

    public ShortVideoPlayer(Context context, Boolean bool) {
        super(context, bool);
    }

    public ShortVideoPlayer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}

package com.seven.movie.lvideo.mvp.p093ui.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.Unbinder;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.request.target.SimpleTarget;
import com.bumptech.glide.request.transition.Transition;
import com.common.use.delayclick.HOnClickListener;
import com.common.use.util.AnimatorUtils;
import com.common.use.util.StringUtils;
import com.flyco.roundview.RoundFrameLayout;
import com.jess.arms.integration.AppManager;
import com.jess.arms.utils.ArmsUtils;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.utils.TextStyleUtils;
import com.seven.movie.commonres.widget.tag.TagView;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.commonservice.lvideo.LVideoManager;
import com.seven.movie.commonservice.p069ad.bean.PBootADs;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import com.seven.movie.commonservice.utils.MoneyUtils;
import com.seven.movie.lvideo.C4717R;
import com.seven.movie.lvideo.mvp.mgr.LVideoPlayerManager;
import com.seven.movie.lvideo.mvp.view.LVideoView;
import com.seven.movie.player.mvp.p099ui.widget.CatonUserLineView;
import com.seven.movie.player.mvp.p099ui.widget.TipTopCommonView;
import com.seven.movie.player.mvp.uitls.AnimationUtil;
import de.hdodenhof.circleimageview.CircleImageView;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.simple.eventbus.EventBus;

/* renamed from: com.seven.movie.lvideo.mvp.ui.widget.LVideoPageView */
/* loaded from: classes14.dex */
public class LVideoPageView extends FrameLayout implements LVidePageLifecycle {
    @BindView(2131427809)
    LinearLayout bottomTipContainer;
    private String content;
    boolean enableTouchHeart;
    @BindView(2131427603)
    FrameLayout flLvVideo;
    HImageConfig hImageConfig;
    private boolean hideOperate;
    @BindView(2131427657)
    ImageView imgComment;
    @BindView(2131427662)
    CircleImageView imgHead;
    @BindView(2131427663)
    ImageView imgLike;
    @BindView(2131427665)
    ImageView imgNotice;
    @BindView(2131427669)
    ImageView imgShare;
    @BindView(2131427671)
    ImageView imgThumb;
    private boolean isLooper;
    @BindView(2131427741)
    ImageView ivLvReport;
    @BindView(2131427789)
    ImageView ivSvip;
    @BindView(2131427744)
    ImageView ivUserSign;
    @BindView(2131427812)
    RelativeLayout layoutBottom;
    @BindView(2131427816)
    RelativeLayout layoutError;
    @BindView(2131427818)
    LinearLayout layoutFull;
    @BindView(2131427825)
    LinearLayout layoutInfo;
    @BindView(2131427827)
    LinearLayout layoutNotice;
    @BindView(2131427828)
    RelativeLayout layoutOperate;
    @BindView(2131427834)
    LinearLayout layoutTextFull;
    private String mCurVideoUrl;
    private String mIpfsAddr;
    private LVideoPageOnClick mLVideoPageOnClick;
    public LVideoView mLVideoView;
    @BindView(2131427923)
    LinearLayout mLlPayment;
    private Unbinder mUnbinder;
    boolean playNoticeAction;
    @BindView(2131428108)
    RoundFrameLayout rflAd;
    @BindView(2131428167)
    RelativeLayout rlVideo;
    @BindView(2131428278)
    ShortVideoActivityView svaAd;
    @BindView(2131428302)
    TextView textCommnet;
    @BindView(2131428304)
    TextView textDesc;
    @BindView(2131428307)
    TextView textFull;
    @BindView(2131428315)
    TextView textLen;
    @BindView(2131428316)
    TextView textLike;
    @BindView(2131428317)
    TextView textName;
    @BindView(2131428322)
    TextView textShare;
    String thumbImgUrl;
    @BindView(2131427839)
    LinearLayout topTipContainer;
    @BindView(2131428531)
    TextView tvLvReport;
    @BindView(2131428574)
    TextView tvPayMent;
    @BindView(2131428643)
    TextView tvTitle;
    @BindView(2131428725)
    View viewLoading;
    @BindView(2131428734)
    TagView viewTag;
    public boolean videoIsPlay = false;
    private Handler viewHandler = new Handler();
    private List<Runnable> viewRunnableQueue = new ArrayList();
    boolean visibleUIState = true;
    boolean backToPlay = false;
    private int videoRotate = 0;
    private long time = 0;
    private boolean isAd = false;
    private boolean isTextAd = false;
    private Boolean hasBuy = null;
    TopTipShowRunnable topTipShowRunnable = new TopTipShowRunnable();
    Handler timeHandler = new Handler() { // from class: com.seven.movie.lvideo.mvp.ui.widget.LVideoPageView.21
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 1) {
                LVideoPageView lVideoPageView = LVideoPageView.this;
                lVideoPageView.enableTouchHeart = false;
                lVideoPageView.timeHandler.removeCallbacksAndMessages(null);
            }
        }
    };

    /* renamed from: com.seven.movie.lvideo.mvp.ui.widget.LVideoPageView$LVideoAdOnClick */
    /* loaded from: classes14.dex */
    public interface LVideoAdOnClick {
        void onAdClick();
    }

    /* renamed from: com.seven.movie.lvideo.mvp.ui.widget.LVideoPageView$LVideoPageOnClick */
    /* loaded from: classes14.dex */
    public interface LVideoPageOnClick {
        void onComment();

        void onCompletion(boolean z);

        void onLike(boolean z);

        void onNotice();

        void onPlayError();

        void onReloadAndPlay();

        void onReport();

        void onShare();

        void onUserInfo();

        void onVip();

        void showCatonUserLine();
    }

    public LVideoPageView(@NonNull Context context) {
        super(context);
        initView();
    }

    public LVideoPageView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        initView();
    }

    private void initView() {
        LayoutInflater.from(getContext()).inflate(C4717R.C4724layout.view_little_page, (ViewGroup) this, true);
        this.hImageConfig = new HImageConfig(getContext());
        this.mUnbinder = ButterKnife.bind(this);
        if (!LVideoManager.getInstance().isFullScreenPlay()) {
            this.layoutBottom.setPadding(0, 0, 0, ArmsUtils.dip2px(getContext(), 50.0f));
        }
        this.imgLike.setOnClickListener(new HOnClickListener(3000) { // from class: com.seven.movie.lvideo.mvp.ui.widget.LVideoPageView.1
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                if (LVideoPageView.this.mLVideoPageOnClick != null) {
                    LVideoPageView.this.mLVideoPageOnClick.onLike(false);
                }
            }
        });
        this.imgShare.setOnClickListener(new HOnClickListener(1000) { // from class: com.seven.movie.lvideo.mvp.ui.widget.LVideoPageView.2
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                if (LVideoPageView.this.mLVideoPageOnClick != null) {
                    LVideoPageView.this.mLVideoPageOnClick.onShare();
                }
            }
        });
        this.ivLvReport.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.lvideo.mvp.ui.widget.LVideoPageView.3
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                if (LVideoPageView.this.mLVideoPageOnClick != null) {
                    LVideoPageView.this.mLVideoPageOnClick.onReport();
                }
            }
        });
        setClipChildren(false);
        this.layoutBottom.setOnTouchListener(new View.OnTouchListener() { // from class: com.seven.movie.lvideo.mvp.ui.widget.LVideoPageView.4
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() != 0) {
                    return false;
                }
                LVideoPageView lVideoPageView = LVideoPageView.this;
                if (!lVideoPageView.enableTouchHeart || lVideoPageView.hideOperate) {
                    return false;
                }
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                LVideoPageView.this.timeHandler.removeCallbacksAndMessages(null);
                LVideoPageView.this.addHeartView(Float.valueOf(x), Float.valueOf(y));
                LVideoPageView.this.timeHandler.sendEmptyMessageDelayed(1, 500L);
                return true;
            }
        });
    }

    public void addPlayerView() {
        int childCount = this.flLvVideo.getChildCount();
        if (this.mLVideoView == null) {
            this.mLVideoView = LVideoPlayerManager.getInstance().createLVideoView(getContext());
        }
        for (int i = 0; i < childCount; i++) {
            View childAt = this.flLvVideo.getChildAt(i);
            Log.i("Child", "view name:" + childAt.getClass().getName());
        }
        if (childCount <= 0) {
            this.flLvVideo.addView(this.mLVideoView, new ViewGroup.LayoutParams(-1, -1));
            showLoading();
            this.mLVideoView.setVideoActionCallBack(new LVideoView.LVideoActionCallBack() { // from class: com.seven.movie.lvideo.mvp.ui.widget.LVideoPageView.5
                @Override // com.seven.movie.lvideo.mvp.view.LVideoView.LVideoActionCallBack
                public void onPlayNow() {
                    LVideoPageView.this.startPlayNowAnimation();
                    LVideoPageView.this.hiddenLoading();
                }

                @Override // com.seven.movie.lvideo.mvp.view.LVideoView.LVideoActionCallBack
                public void startTrackingTouch() {
                    LVideoPageView.this.showBottom(false);
                }

                @Override // com.seven.movie.lvideo.mvp.view.LVideoView.LVideoActionCallBack
                public void stopTrackingTouch() {
                    LVideoPageView.this.showBottom(true);
                }

                @Override // com.seven.movie.lvideo.mvp.view.LVideoView.LVideoActionCallBack
                public void touchDoubleUp(float f, float f2) {
                    if (!LVideoPageView.this.hideOperate) {
                        LVideoPageView.this.addHeartView(Float.valueOf(f), Float.valueOf(f2));
                        LVideoPageView lVideoPageView = LVideoPageView.this;
                        lVideoPageView.enableTouchHeart = true;
                        lVideoPageView.timeHandler.sendEmptyMessageDelayed(1, 500L);
                        if (LVideoPageView.this.mLVideoPageOnClick != null) {
                            LVideoPageView.this.mLVideoPageOnClick.onLike(true);
                        }
                    }
                }

                @Override // com.seven.movie.lvideo.mvp.view.LVideoView.LVideoActionCallBack
                public void onCompletion(boolean z) {
                    if (LVideoPageView.this.mLVideoPageOnClick != null) {
                        LVideoPageView.this.mLVideoPageOnClick.onCompletion(z);
                    }
                    if (z) {
                        LVideoPageView.this.imgThumb.setVisibility(0);
                    }
                }

                @Override // com.seven.movie.lvideo.mvp.view.LVideoView.LVideoActionCallBack
                public void showCatonChangeLine() {
                    LVideoPageView.this.showCatonChangeUserLine();
                }

                @Override // com.seven.movie.lvideo.mvp.view.LVideoView.LVideoActionCallBack
                public void onPlayError() {
                    if (LVideoPageView.this.mLVideoPageOnClick != null) {
                        LVideoPageView.this.mLVideoPageOnClick.onPlayError();
                    }
                }

                @Override // com.seven.movie.lvideo.mvp.view.LVideoView.LVideoActionCallBack
                public void onReloadAndPlay() {
                    if (LVideoPageView.this.mLVideoPageOnClick != null) {
                        LVideoPageView.this.mLVideoPageOnClick.onReloadAndPlay();
                    }
                }
            });
        }
    }

    public void addPlayer() {
        if (this.visibleUIState) {
            this.mLVideoView = LVideoPlayerManager.getInstance().createLVideoView(getContext());
            this.flLvVideo.addView(this.mLVideoView, new ViewGroup.LayoutParams(-1, -1));
            showLoading();
            this.mLVideoView.setVideoActionCallBack(new LVideoView.LVideoActionCallBack() { // from class: com.seven.movie.lvideo.mvp.ui.widget.LVideoPageView.6
                @Override // com.seven.movie.lvideo.mvp.view.LVideoView.LVideoActionCallBack
                public void onPlayNow() {
                    LVideoPageView.this.startPlayNowAnimation();
                    LVideoPageView.this.hiddenLoading();
                }

                @Override // com.seven.movie.lvideo.mvp.view.LVideoView.LVideoActionCallBack
                public void startTrackingTouch() {
                    LVideoPageView.this.showBottom(false);
                }

                @Override // com.seven.movie.lvideo.mvp.view.LVideoView.LVideoActionCallBack
                public void stopTrackingTouch() {
                    LVideoPageView.this.showBottom(true);
                }

                @Override // com.seven.movie.lvideo.mvp.view.LVideoView.LVideoActionCallBack
                public void touchDoubleUp(float f, float f2) {
                    if (!LVideoPageView.this.hideOperate) {
                        LVideoPageView.this.addHeartView(Float.valueOf(f), Float.valueOf(f2));
                        LVideoPageView lVideoPageView = LVideoPageView.this;
                        lVideoPageView.enableTouchHeart = true;
                        lVideoPageView.timeHandler.sendEmptyMessageDelayed(1, 500L);
                        if (LVideoPageView.this.mLVideoPageOnClick != null) {
                            LVideoPageView.this.mLVideoPageOnClick.onLike(true);
                        }
                    }
                }

                @Override // com.seven.movie.lvideo.mvp.view.LVideoView.LVideoActionCallBack
                public void onCompletion(boolean z) {
                    if (LVideoPageView.this.mLVideoPageOnClick != null) {
                        LVideoPageView.this.mLVideoPageOnClick.onCompletion(z);
                    }
                    if (z) {
                        LVideoPageView.this.imgThumb.setVisibility(0);
                    }
                }

                @Override // com.seven.movie.lvideo.mvp.view.LVideoView.LVideoActionCallBack
                public void showCatonChangeLine() {
                    LVideoPageView.this.showCatonChangeUserLine();
                }

                @Override // com.seven.movie.lvideo.mvp.view.LVideoView.LVideoActionCallBack
                public void onPlayError() {
                    if (LVideoPageView.this.mLVideoPageOnClick != null) {
                        LVideoPageView.this.mLVideoPageOnClick.onPlayError();
                    }
                }

                @Override // com.seven.movie.lvideo.mvp.view.LVideoView.LVideoActionCallBack
                public void onReloadAndPlay() {
                    if (LVideoPageView.this.mLVideoPageOnClick != null) {
                        LVideoPageView.this.mLVideoPageOnClick.onReloadAndPlay();
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showCatonChangeUserLine() {
        this.bottomTipContainer.removeAllViews();
        CatonUserLineView catonUserLineView = new CatonUserLineView(getContext());
        this.bottomTipContainer.addView(catonUserLineView);
        catonUserLineView.setOnClickCallback(new CatonUserLineView.IOnClickCallback() { // from class: com.seven.movie.lvideo.mvp.ui.widget.LVideoPageView.7
            @Override // com.seven.movie.player.mvp.p099ui.widget.CatonUserLineView.IOnClickCallback
            public void changeUserLine() {
                LVideoPageView.this.bottomTipContainer.removeAllViews();
                if (LVideoPageView.this.mLVideoPageOnClick != null) {
                    LVideoPageView.this.mLVideoPageOnClick.showCatonUserLine();
                }
            }

            @Override // com.seven.movie.player.mvp.p099ui.widget.CatonUserLineView.IOnClickCallback
            public void close() {
                LVideoPageView.this.bottomTipContainer.removeAllViews();
            }
        });
    }

    public void changeUserLine(int i) {
        new LVChangeUserNetLine(i, this, this.viewHandler, this.viewRunnableQueue).changeLine();
        this.mLVideoView.onChangePlay();
    }

    public void showTopTip(View view, final long j) {
        if (view != null) {
            this.topTipContainer.removeAllViews();
            this.topTipContainer.setAlpha(1.0f);
            this.viewHandler.removeCallbacks(this.topTipShowRunnable);
            this.topTipContainer.addView(view);
            TranslateAnimation moveTop2Self = AnimationUtil.moveTop2Self(300);
            moveTop2Self.setAnimationListener(new Animation.AnimationListener() { // from class: com.seven.movie.lvideo.mvp.ui.widget.LVideoPageView.8
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    if (LVideoPageView.this.viewHandler != null) {
                        LVideoPageView.this.viewHandler.postDelayed(LVideoPageView.this.topTipShowRunnable, j);
                    }
                }
            });
            this.topTipContainer.startAnimation(moveTop2Self);
        }
    }

    public void showVideoAd(boolean z) {
        this.isAd = z;
        this.rflAd.setVisibility(z ? 0 : 8);
    }

    public void setVideoAd(final PBootADs pBootADs) {
        this.rflAd.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.lvideo.mvp.ui.widget.LVideoPageView.9
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                LVideoPageView.this.startAds(pBootADs);
            }
        });
    }

    public void startAds(PBootADs pBootADs) {
        int targetType = pBootADs.getTargetType();
        if (targetType != 3) {
            if (targetType == 21 || targetType == 22) {
                onPageDestroy();
            }
        } else if (MoneyUtils.getRealMoney(pBootADs.getTargetValue()) == 27) {
            onPageDestroy();
        }
        EventBus.getDefault().post(pBootADs, EventBusHub.AbstractC4271AD.CLICK_BOOT_ADS);
    }

    public void setAdTitle(String str) {
        this.tvTitle.setText(StringUtils.emptyString(str));
    }

    public void showTopTip(View view) {
        showTopTip(view, 3000L);
    }

    public void showTopTip(CharSequence charSequence) {
        if (!StringUtils.isEmpty(charSequence)) {
            TipTopCommonView tipTopCommonView = new TipTopCommonView(getContext());
            tipTopCommonView.setTip(charSequence);
            showTopTip(tipTopCommonView);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.seven.movie.lvideo.mvp.ui.widget.LVideoPageView$TopTipShowRunnable */
    /* loaded from: classes14.dex */
    public class TopTipShowRunnable implements Runnable {
        TopTipShowRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() {
            LinearLayout linearLayout = LVideoPageView.this.topTipContainer;
            if (linearLayout != null) {
                linearLayout.removeAllViews();
            }
        }
    }

    public void setSvipIcon(int i) {
        if (i == 0) {
            this.ivSvip.setVisibility(4);
        } else if (i == 1) {
            this.ivSvip.setVisibility(0);
            this.ivSvip.setImageResource(C4053R.mipmap.common_tag_vip);
        } else if (i == 2) {
            this.ivSvip.setVisibility(0);
            this.ivSvip.setImageResource(C4053R.mipmap.common_tag_svip);
        } else if (i == 3) {
            this.ivSvip.setVisibility(0);
            this.ivSvip.setImageResource(C4053R.mipmap.common_tag_ssvip);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startPlayNowAnimation() {
        if (!this.mLVideoView.isFirstLoop()) {
            post(new Runnable() { // from class: com.seven.movie.lvideo.mvp.ui.widget.LVideoPageView.10
                @Override // java.lang.Runnable
                public void run() {
                    LVideoPageView.this.imgThumb.setVisibility(8);
                }
            });
        } else {
            com.seven.movie.commonres.utils.AnimationUtil.doActionListener(this.imgThumb, AnimatorUtils.ALPHA, 1.0f, 0.0f, 500, new Animator.AnimatorListener() { // from class: com.seven.movie.lvideo.mvp.ui.widget.LVideoPageView.11
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    LVideoPageView.this.imgThumb.setAlpha(1.0f);
                    LVideoPageView.this.imgThumb.setVisibility(8);
                }
            });
        }
    }

    public int getPlayPos() {
        return this.mLVideoView.getCurrentPositionWhenPlaying();
    }

    public boolean isTouchProgress() {
        return this.layoutInfo.getVisibility() == 8;
    }

    private void removePlayer() {
        this.flLvVideo.removeView(this.mLVideoView);
    }

    public void showLoading() {
        this.viewLoading.setVisibility(0);
        this.viewLoading.startAnimation(AnimationUtils.loadAnimation(getContext(), C4717R.C4718anim.scale_loading));
    }

    public void hiddenLoading() {
        this.viewLoading.clearAnimation();
        this.viewLoading.setVisibility(4);
    }

    public void playVideo(String str, boolean z, String str2) {
        this.mCurVideoUrl = str;
        this.mIpfsAddr = str2;
        this.isLooper = z;
        if (this.backToPlay) {
            this.backToPlay = false;
            this.mLVideoView.setRotate(this.videoRotate);
            this.mLVideoView.setLoopPlay(this.isLooper);
            this.mLVideoView.playUrl(1, str, str2);
        }
        if (!this.visibleUIState) {
            LVideoPlayerManager.getInstance().attLVideoView(this.mLVideoView);
            this.mLVideoView.startPlayLogic();
            return;
        }
        this.mLVideoView.setRotate(this.videoRotate);
        this.mLVideoView.setLoopPlay(this.isLooper);
        this.mLVideoView.playUrl(1, str, str2);
    }

    public void playVideo(String str) {
        playVideo(str, this.isLooper, this.mIpfsAddr);
    }

    public void setRotate(int i) {
        this.videoRotate = i;
    }

    public void addHeartView(Float f, Float f2) {
        Drawable drawable = getResources().getDrawable(C4717R.mipmap.iv_ic_heart);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        layoutParams.leftMargin = (int) (f.floatValue() - (drawable.getIntrinsicWidth() / 2));
        layoutParams.topMargin = (int) (f2.floatValue() - drawable.getIntrinsicHeight());
        final ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.MATRIX);
        Matrix matrix = new Matrix();
        matrix.postRotate(new Random().nextInt(20) - 10);
        imageView.setImageMatrix(matrix);
        imageView.setImageDrawable(drawable);
        imageView.setLayoutParams(layoutParams);
        addView(imageView);
        AnimatorSet showAnimSet = getShowAnimSet(imageView);
        final AnimatorSet hideAnimSet = getHideAnimSet(imageView);
        showAnimSet.start();
        showAnimSet.addListener(new AnimatorListenerAdapter() { // from class: com.seven.movie.lvideo.mvp.ui.widget.LVideoPageView.12
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                hideAnimSet.start();
            }
        });
        hideAnimSet.addListener(new AnimatorListenerAdapter() { // from class: com.seven.movie.lvideo.mvp.ui.widget.LVideoPageView.13
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                LVideoPageView.this.removeView(imageView);
            }
        });
    }

    public ImageView getLikeView(float f, int i, int i2, int i3) {
        Drawable drawable = getResources().getDrawable(C4717R.mipmap.iv_ic_like_red);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        layoutParams.leftMargin = ((int) this.imgLike.getX()) + i;
        layoutParams.topMargin = ((int) this.imgLike.getY()) + i2;
        layoutParams.width = (int) (drawable.getIntrinsicWidth() * f);
        layoutParams.height = (int) (drawable.getIntrinsicHeight() * f);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.MATRIX);
        Matrix matrix = new Matrix();
        matrix.postRotate(i3);
        imageView.setImageMatrix(matrix);
        imageView.setImageDrawable(drawable);
        imageView.setLayoutParams(layoutParams);
        return imageView;
    }

    private AnimatorSet getShowAnimSet(ImageView imageView) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(imageView, "scaleX", 1.2f, 1.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView, "scaleY", 1.2f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ofFloat, ofFloat2);
        animatorSet.setDuration(100L);
        return animatorSet;
    }

    private AnimatorSet getHideAnimSet(ImageView imageView) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(imageView, "alpha", 1.0f, 0.1f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView, "scaleX", 1.0f, 2.0f);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(imageView, "scaleY", 1.0f, 2.0f);
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(imageView, "translationY", 0.0f, -150.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4);
        animatorSet.setDuration(500L);
        return animatorSet;
    }

    private AnimatorSet getHideAnimSet(final ImageView imageView, float f, float f2, float f3) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(imageView, "scaleX", 0.1f, f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView, "scaleY", 0.1f, f);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(imageView, "translationX", 0.0f, f2);
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(imageView, "translationY", 0.0f, f3);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4);
        animatorSet.setDuration(350L);
        animatorSet.start();
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.seven.movie.lvideo.mvp.ui.widget.LVideoPageView.14
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                LVideoPageView.this.layoutOperate.removeView(imageView);
            }
        });
        return animatorSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public AnimatorSet getScaleAnimSet(View view, float f, float f2, int i, float f3) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "scaleX", f, f2);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view, "scaleY", f, f2);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(i);
        animatorSet.setInterpolator(new SpringScaleInterpolator(f3));
        animatorSet.playTogether(ofFloat, ofFloat2);
        animatorSet.start();
        return animatorSet;
    }

    private AnimatorSet getAlphaAnimSet(View view, float f, float f2, long j) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "alpha", f, f2);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(j);
        animatorSet.playTogether(ofFloat);
        animatorSet.start();
        return animatorSet;
    }

    private AnimatorSet getRotationAnimSet(View view, float f, float f2, long j) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "rotation", f, f2);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view, "scaleX", 1.0f, 0.0f);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(view, "scaleY", 1.0f, 0.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(j);
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3);
        animatorSet.start();
        return animatorSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public AnimatorSet scaleHide(final View view, long j, final boolean z) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "scaleX", 1.0f, 0.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view, "scaleY", 1.0f, 0.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(j);
        animatorSet.playTogether(ofFloat, ofFloat2);
        animatorSet.start();
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.seven.movie.lvideo.mvp.ui.widget.LVideoPageView.15
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                if (z) {
                    view.setVisibility(4);
                    LVideoPageView.this.playNoticeAction = false;
                }
            }
        });
        return animatorSet;
    }

    public void showBottom(boolean z) {
        int i = 0;
        this.layoutInfo.setVisibility(z ? 0 : 8);
        if (this.isTextAd) {
            this.svaAd.setVisibility(z ? 0 : 8);
        }
        if (!this.hideOperate) {
            RelativeLayout relativeLayout = this.layoutOperate;
            if (!z) {
                i = 8;
            }
            relativeLayout.setVisibility(i);
        }
    }

    public void setImgThumb(String str) {
        this.thumbImgUrl = str;
        Glide.with(this.imgThumb.getContext()).asBitmap().load(this.hImageConfig.getImgUrl(str)).into((RequestBuilder<Bitmap>) new SimpleTarget() { // from class: com.seven.movie.lvideo.mvp.ui.widget.LVideoPageView.16
            @Override // com.bumptech.glide.request.target.Target
            public void onResourceReady(@NonNull Object obj, @Nullable Transition transition) {
                Bitmap bitmap = (Bitmap) obj;
                if (LVideoPlayerManager.SHOW_FULL) {
                    LVideoPageView.this.imgThumb.setScaleType(bitmap.getWidth() < bitmap.getHeight() ? ImageView.ScaleType.CENTER_CROP : ImageView.ScaleType.FIT_CENTER);
                }
                LVideoPageView.this.imgThumb.setImageDrawable(new BitmapDrawable(bitmap));
            }
        });
    }

    public void setLikeImage(int i) {
        this.imgLike.setImageResource(i);
    }

    public void setLikeText(String str) {
        if ("0".equals(str)) {
            this.textLike.setText("点赞");
        } else {
            this.textLike.setText(str);
        }
    }

    public void setCommetText(String str) {
        if ("0".equals(str)) {
            this.textCommnet.setText("评论");
        } else {
            this.textCommnet.setText(str);
        }
    }

    public void setShareText(String str) {
        if ("0".equals(str)) {
            this.textShare.setText("分享");
        } else {
            this.textShare.setText(str);
        }
    }

    public void setImageIcon(String str) {
        if (StringUtils.isNotEmpty(str)) {
            this.hImageConfig.loadSelfPlaceholderImg(this.imgHead, str, true);
        } else {
            this.imgHead.setImageResource(C4717R.mipmap.my_profile_nor);
        }
    }

    public void setUpName(String str) {
        TextView textView = this.textName;
        textView.setText("@" + str);
    }

    public void setDescText(String str, String str2) {
        TextStyleUtils.addTagToTextView(AppManager.getAppManager().getTopActivity(), this.textDesc, str, str2);
    }

    public void setLenText(int i, String str, ShortAuthorRep shortAuthorRep) {
        if (shortAuthorRep != null) {
            this.textLen.setText(String.format("%02d:%02d", Integer.valueOf((int) Math.floor(i / 60)), Integer.valueOf(i % 60)));
            SessionManager sessionManager = SessionManager.getDefault();
            if ("balance".equals(str) && shortAuthorRep.getUpId() != SessionManager.getDefault().getSessionUser().getUserId() && i > 10) {
                showFull(true, true);
            } else if ("free".equals(str) || i <= 10 || sessionManager.isFreePlayPermissions() || shortAuthorRep.getUpId() == SessionManager.getDefault().getSessionUser().getUserId()) {
                showFull(false, false);
            } else {
                showFull(true, false);
            }
        }
    }

    public void showFull(boolean z, boolean z2) {
        int i = 0;
        this.layoutFull.setVisibility(z ? 0 : 8);
        LinearLayout linearLayout = this.mLlPayment;
        if (!z2) {
            i = 8;
        }
        linearLayout.setVisibility(i);
    }

    public void setUpUser(ShortAuthorRep shortAuthorRep) {
        if (shortAuthorRep != null) {
            ShortAuthorRep shortAuthor = LVideoPlayerManager.getInstance().getShortAuthor(shortAuthorRep.getUpUid());
            if (shortAuthor != null) {
                shortAuthorRep = shortAuthor;
            }
            setUpName(shortAuthorRep.getUpName());
            if (shortAuthorRep.isCreateFlag()) {
                this.ivUserSign.setVisibility(0);
            } else {
                this.ivUserSign.setVisibility(8);
            }
            displayReleationNoAction(shortAuthorRep.isNotice());
            setImageIcon(shortAuthorRep.getUpAvatar());
        }
    }

    public void setPrice(int i) {
        this.tvPayMent.setText(SessionManager.getDefault().getSessionUser().getBuyRealPriceForSVideo(i));
    }

    public void setSearchKey(String str) {
        this.content = str;
    }

    public String getSearchKey() {
        return this.content;
    }

    public boolean getError() {
        return this.layoutError.getVisibility() == 0;
    }

    public void showError(boolean z) {
        this.hideOperate = z;
        int i = 0;
        this.layoutError.setVisibility(z ? 0 : 8);
        RelativeLayout relativeLayout = this.layoutBottom;
        if (z) {
            i = 8;
        }
        relativeLayout.setVisibility(i);
    }

    public void displayReleationNoAction(boolean z) {
        if (!this.playNoticeAction) {
            this.layoutNotice.setBackgroundResource(C4717R.C4721drawable.message_red_bg);
            this.layoutNotice.setScaleX(1.0f);
            this.layoutNotice.setScaleY(1.0f);
            this.imgNotice.setImageResource(C4717R.mipmap.iv_ic_follow);
            this.imgNotice.setAlpha(1.0f);
            this.layoutNotice.setVisibility(z ? 4 : 0);
        }
    }

    public void displayRelationAction() {
        if (this.layoutNotice.getVisibility() == 0) {
            this.playNoticeAction = true;
            getAlphaAnimSet(this.layoutNotice, 1.0f, 0.0f, 400L).addListener(new AnimatorListenerAdapter() { // from class: com.seven.movie.lvideo.mvp.ui.widget.LVideoPageView.17
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    LVideoPageView.this.layoutNotice.setAlpha(1.0f);
                    LVideoPageView.this.layoutNotice.setBackgroundResource(C4717R.C4721drawable.radius10_fff);
                    LVideoPageView lVideoPageView = LVideoPageView.this;
                    lVideoPageView.getScaleAnimSet(lVideoPageView.layoutNotice, 0.8f, 1.1f, 800, 0.4f).addListener(new AnimatorListenerAdapter() { // from class: com.seven.movie.lvideo.mvp.ui.widget.LVideoPageView.17.1
                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public void onAnimationEnd(Animator animator2) {
                            super.onAnimationEnd(animator2);
                            LVideoPageView lVideoPageView2 = LVideoPageView.this;
                            lVideoPageView2.scaleHide(lVideoPageView2.layoutNotice, 100L, true);
                        }
                    });
                }
            });
            getRotationAnimSet(this.imgNotice, 0.0f, 180.0f, 500L).addListener(new AnimatorListenerAdapter() { // from class: com.seven.movie.lvideo.mvp.ui.widget.LVideoPageView.18
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    LVideoPageView.this.imgNotice.setRotation(0.0f);
                    LVideoPageView.this.imgNotice.setImageResource(C4717R.mipmap.iv_ic_followed);
                    LVideoPageView lVideoPageView = LVideoPageView.this;
                    lVideoPageView.getScaleAnimSet(lVideoPageView.imgNotice, 0.0f, 1.0f, 500, 0.4f).addListener(new AnimatorListenerAdapter() { // from class: com.seven.movie.lvideo.mvp.ui.widget.LVideoPageView.18.1
                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public void onAnimationEnd(Animator animator2) {
                            super.onAnimationEnd(animator2);
                        }
                    });
                }
            });
        }
    }

    public void showLikeAction() {
        final ImageView likeView = getLikeView(1.0f, 0, 0, 0);
        likeView.setScaleX(0.0f);
        likeView.setScaleY(0.0f);
        com.seven.movie.commonres.utils.AnimationUtil.doAction(this.imgLike, AnimatorUtils.ALPHA, 1.0f, 0.0f, 100);
        this.layoutOperate.addView(likeView);
        getScaleAnimSet(likeView, 0.0f, 1.0f, 300, 0.5f).addListener(new AnimatorListenerAdapter() { // from class: com.seven.movie.lvideo.mvp.ui.widget.LVideoPageView.19
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                LVideoPageView.this.imgLike.setAlpha(1.0f);
                LVideoPageView.this.imgLike.setImageResource(C4717R.mipmap.iv_ic_like_red);
                LVideoPageView.this.layoutOperate.removeView(likeView);
            }
        });
        ImageView likeView2 = getLikeView(1.0f, ((-this.imgLike.getDrawable().getIntrinsicWidth()) / 3) - 20, ((-this.imgLike.getDrawable().getIntrinsicHeight()) / 2) + 20, -30);
        likeView2.setScaleX(0.1f);
        likeView2.setScaleY(0.1f);
        this.layoutOperate.addView(likeView2);
        getHideAnimSet(likeView2, 0.15f, -10.0f, -10.0f);
        ImageView likeView3 = getLikeView(0.3f, (this.imgLike.getDrawable().getIntrinsicWidth() / 2) + 20, -15, 37);
        likeView3.setScaleX(0.1f);
        likeView3.setScaleY(0.1f);
        this.layoutOperate.addView(likeView3);
        getHideAnimSet(likeView3, 0.3f, 8.0f, -35.0f);
    }

    public void setTagList(final List<LVideoPage.VodTagMapsBean> list, final boolean z) {
        this.hideOperate = z;
        if (z) {
            this.layoutOperate.setVisibility(4);
        }
        if (list == null) {
            this.viewTag.setVisibility(8);
            return;
        }
        this.viewTag.setVisibility(0);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            arrayList.add("#" + list.get(i).getName());
        }
        this.viewTag.setOnLabelClickListener(new TagView.OnLabelClickListener() { // from class: com.seven.movie.lvideo.mvp.ui.widget.-$$Lambda$LVideoPageView$UZj7rqdMGwnj7TuAId0aE6LBbvM
            @Override // com.seven.movie.commonres.widget.tag.TagView.OnLabelClickListener
            public final void onLabelClick(TextView textView, Object obj, int i2) {
                LVideoPageView.this.lambda$setTagList$0$LVideoPageView(z, list, textView, (String) obj, i2);
            }
        });
        this.viewTag.setMaxLine(100);
        this.viewTag.setLabels(arrayList);
    }

    public /* synthetic */ void lambda$setTagList$0$LVideoPageView(boolean z, List list, TextView textView, String str, int i) {
        if (!z && System.currentTimeMillis() - this.time >= 1500) {
            this.time = System.currentTimeMillis();
            Bundle bundle = new Bundle();
            bundle.putString(ApiConstant.DATA, ((LVideoPage.VodTagMapsBean) list.get(i)).getName());
            Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.LVideo.LVIDEO_TITLELVIDEO_ACTIVITY, bundle);
        }
    }

    @OnClick({2131427662, 2131427827, 2131427818, 2131427657, 2131428317})
    public void onClick(View view) {
        LVideoPageOnClick lVideoPageOnClick;
        int id = view.getId();
        if (id == C4717R.C4722id.img_head || id == C4717R.C4722id.text_name) {
            LVideoPageOnClick lVideoPageOnClick2 = this.mLVideoPageOnClick;
            if (lVideoPageOnClick2 != null) {
                lVideoPageOnClick2.onUserInfo();
            }
        } else if (id == C4717R.C4722id.layout_notice) {
            LVideoPageOnClick lVideoPageOnClick3 = this.mLVideoPageOnClick;
            if (lVideoPageOnClick3 != null) {
                lVideoPageOnClick3.onNotice();
            }
        } else if (id == C4717R.C4722id.layout_full) {
            LVideoPageOnClick lVideoPageOnClick4 = this.mLVideoPageOnClick;
            if (lVideoPageOnClick4 != null) {
                lVideoPageOnClick4.onVip();
            }
        } else if (id == C4717R.C4722id.img_comment && (lVideoPageOnClick = this.mLVideoPageOnClick) != null) {
            lVideoPageOnClick.onComment();
        }
    }

    public void showTag(boolean z) {
        this.viewTag.setVisibility(z ? 0 : 8);
    }

    @Override // com.seven.movie.lvideo.mvp.p093ui.widget.LVidePageLifecycle
    public void onCreate() {
        Log.i("LLL", "onCreate");
    }

    public void setVisibleUIState(boolean z) {
        this.visibleUIState = z;
    }

    public void setTextAd(final PBootADs pBootADs) {
        this.svaAd.setText(pBootADs.getContent());
        this.svaAd.setHOnClickListener(new HOnClickListener() { // from class: com.seven.movie.lvideo.mvp.ui.widget.LVideoPageView.20
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                LVideoPageView.this.startAds(pBootADs);
            }
        });
    }

    public void showTextAd(boolean z) {
        this.isTextAd = z;
        this.svaAd.setVisibility(z ? 0 : 8);
        int dpToPixel = (int) DeviceUtils.dpToPixel(getContext(), 12.0f);
        int dpToPixel2 = (int) DeviceUtils.dpToPixel(getContext(), 8.0f);
        int dpToPixel3 = (int) DeviceUtils.dpToPixel(getContext(), 40.0f);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.layoutInfo.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.layoutOperate.getLayoutParams();
        if (z) {
            layoutParams.setMargins(dpToPixel, 0, 0, dpToPixel3);
            layoutParams2.setMargins(0, 0, dpToPixel2, dpToPixel3);
            return;
        }
        layoutParams.setMargins(dpToPixel, 0, 0, 0);
        layoutParams2.setMargins(0, 0, dpToPixel2, 0);
    }

    @Override // com.seven.movie.lvideo.mvp.p093ui.widget.LVidePageLifecycle
    public void onPause() {
        this.visibleUIState = false;
        Log.i("LLL", "onPause");
        LVideoPlayerManager.getInstance().onPause();
    }

    @Override // com.seven.movie.lvideo.mvp.p093ui.widget.LVidePageLifecycle
    public void onResume() {
        this.visibleUIState = true;
        Log.i("LLL", "onResume");
        if (LVideoPlayerManager.getInstance().hasPlayerCreate()) {
            addPlayer();
            playVideo(this.mCurVideoUrl);
            return;
        }
        LVideoPlayerManager.getInstance().onResume();
    }

    public void onPlayVideo() {
        LVideoPlayerManager.getInstance().onResume();
    }

    @Override // com.seven.movie.lvideo.mvp.p093ui.widget.LVidePageLifecycle
    public void onPageResume() {
        this.visibleUIState = true;
        addPlayer();
    }

    @Override // com.seven.movie.lvideo.mvp.p093ui.widget.LVidePageLifecycle
    public void onPageDestroy() {
        this.visibleUIState = false;
        removePlayer();
        LVideoPlayerManager.getInstance().onRelease();
    }

    @Override // com.seven.movie.lvideo.mvp.p093ui.widget.LVidePageLifecycle
    public void onDestroy() {
        this.visibleUIState = false;
        Log.i("LLL", "onDestroy");
        onPageDestroy();
    }

    public void setmLVideoPageOnClick(LVideoPageOnClick lVideoPageOnClick) {
        this.mLVideoPageOnClick = lVideoPageOnClick;
    }

    /* renamed from: com.seven.movie.lvideo.mvp.ui.widget.LVideoPageView$SpringScaleInterpolator */
    /* loaded from: classes14.dex */
    public class SpringScaleInterpolator implements Interpolator {
        private float factor;

        public SpringScaleInterpolator(float f) {
            this.factor = f;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            double pow = Math.pow(2.0d, (-10.0f) * f);
            float f2 = this.factor;
            double d = f - (f2 / 4.0f);
            Double.isNaN(d);
            double d2 = f2;
            Double.isNaN(d2);
            return (float) ((pow * Math.sin((d * 6.283185307179586d) / d2)) + 1.0d);
        }
    }

    public Boolean isHasBuy() {
        return this.hasBuy;
    }

    public void setHasBuy(Boolean bool) {
        this.hasBuy = bool;
    }
}

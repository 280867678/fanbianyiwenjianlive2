package com.seven.movie.lvideo.mvp.ui.widget;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ImageView.ScaleType;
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
import com.bumptech.glide.request.target.SimpleTarget;
import com.bumptech.glide.request.transition.Transition;
import com.common.use.delayclick.HOnClickListener;
import com.common.use.util.AnimatorUtils;
import com.common.use.util.StringUtils;
import com.flyco.roundview.RoundFrameLayout;
import com.jess.arms.integration.AppManager;
import com.jess.arms.utils.ArmsUtils;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonres.R$mipmap;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.utils.TextStyleUtils;
import com.seven.movie.commonres.widget.tag.TagView;
import com.seven.movie.commonsdk.core.EventBusHub.AD;
import com.seven.movie.commonsdk.core.RouterHub.LVideo;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.ad.bean.PBootADs;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.entity.ISessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.content.bean.LVideoPage.VodTagMapsBean;
import com.seven.movie.commonservice.lvideo.LVideoManager;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import com.seven.movie.lvideo.R;
import com.seven.movie.lvideo.mvp.mgr.LVideoPlayerManager;
import com.seven.movie.lvideo.mvp.view.LVideoView;
import com.seven.movie.lvideo.mvp.view.LVideoView$LVideoActionCallBack;
import com.seven.movie.player.mvp.ui.widget.CatonUserLineView;
import com.seven.movie.player.mvp.ui.widget.CatonUserLineView.IOnClickCallback;
import com.seven.movie.player.mvp.ui.widget.TipTopCommonView;
import com.seven.movie.player.mvp.uitls.AnimationUtil;
import de.hdodenhof.circleimageview.CircleImageView;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.simple.eventbus.EventBus;

public class LVideoPageView extends FrameLayout implements LVidePageLifecycle {
    boolean backToPlay = false;
    @BindView(2131427805)
    LinearLayout bottomTipContainer;
    private String content;
    boolean enableTouchHeart;
    @BindView(2131427603)
    FrameLayout flLvVideo;
    HImageConfig hImageConfig;
    private Boolean hasBuy = null;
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
    private boolean isAd = false;
    private boolean isLooper;
    private boolean isTextAd = false;
    @BindView(2131427740)
    ImageView ivLvReport;
    @BindView(2131427786)
    ImageView ivSvip;
    @BindView(2131427743)
    ImageView ivUserSign;
    @BindView(2131427808)
    RelativeLayout layoutBottom;
    @BindView(2131427812)
    RelativeLayout layoutError;
    @BindView(2131427814)
    LinearLayout layoutFull;
    @BindView(2131427821)
    LinearLayout layoutInfo;
    @BindView(2131427823)
    LinearLayout layoutNotice;
    @BindView(2131427824)
    RelativeLayout layoutOperate;
    @BindView(2131427830)
    LinearLayout layoutTextFull;
    private String mCurVideoUrl;
    private String mIpfsAddr;
    private LVideoPageView$LVideoPageOnClick mLVideoPageOnClick;
    public LVideoView mLVideoView;
    @BindView(2131427918)
    LinearLayout mLlPayment;
    private Unbinder mUnbinder;
    boolean playNoticeAction;
    @BindView(2131428103)
    RoundFrameLayout rflAd;
    @BindView(2131428161)
    RelativeLayout rlVideo;
    @BindView(2131428272)
    ShortVideoActivityView svaAd;
    @BindView(2131428296)
    TextView textCommnet;
    @BindView(2131428298)
    TextView textDesc;
    @BindView(2131428301)
    TextView textFull;
    @BindView(2131428309)
    TextView textLen;
    @BindView(2131428310)
    TextView textLike;
    @BindView(2131428311)
    TextView textName;
    @BindView(2131428316)
    TextView textShare;
    String thumbImgUrl;
    private long time = 0;
    Handler timeHandler = new LVideoPageView$20(this);
    @BindView(2131427835)
    LinearLayout topTipContainer;
    LVideoPageView$TopTipShowRunnable topTipShowRunnable = new LVideoPageView$TopTipShowRunnable(this);
    @BindView(2131428525)
    TextView tvLvReport;
    @BindView(2131428568)
    TextView tvPayMent;
    @BindView(2131428637)
    TextView tvTitle;
    public boolean videoIsPlay = false;
    private int videoRotate = 0;
    private Handler viewHandler = new Handler();
    @BindView(2131428718)
    View viewLoading;
    private List<Runnable> viewRunnableQueue = new ArrayList();
    @BindView(2131428727)
    TagView viewTag;
    boolean visibleUIState = true;

    public LVideoPageView(@NonNull Context context) {
        super(context);
        initView();
    }

    public LVideoPageView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        initView();
    }

    private void initView() {
        LayoutInflater.from(getContext()).inflate(R.layout.view_little_page, this, true);
        this.hImageConfig = new HImageConfig(getContext());
        this.mUnbinder = ButterKnife.bind(this);
        if (!LVideoManager.getInstance().isFullScreenPlay()) {
            this.layoutBottom.setPadding(0, 0, 0, ArmsUtils.dip2px(getContext(), 50.0f));
        }
        this.imgLike.setOnClickListener(new HOnClickListener(3000) {
            public void onMultiClick(View view) {
                if (LVideoPageView.this.mLVideoPageOnClick != null) {
                    LVideoPageView.this.mLVideoPageOnClick.onLike(false);
                }
            }
        });
        this.imgShare.setOnClickListener(new HOnClickListener(1000) {
            public void onMultiClick(View view) {
                if (LVideoPageView.this.mLVideoPageOnClick != null) {
                    LVideoPageView.this.mLVideoPageOnClick.onShare();
                }
            }
        });
        this.ivLvReport.setOnClickListener(new HOnClickListener() {
            public void onMultiClick(View view) {
                if (LVideoPageView.this.mLVideoPageOnClick != null) {
                    LVideoPageView.this.mLVideoPageOnClick.onReport();
                }
            }
        });
        setClipChildren(false);
        this.layoutBottom.setOnTouchListener(new LVideoPageView$4(this));
    }

    public void addPlayer() {
        if (this.visibleUIState) {
            this.mLVideoView = LVideoPlayerManager.getInstance().createLVideoView(getContext());
            this.flLvVideo.addView(this.mLVideoView, new LayoutParams(-1, -1));
            showLoading();
            this.mLVideoView.setVideoActionCallBack(new LVideoView$LVideoActionCallBack() {
                public void onPlayNow() {
                    LVideoPageView.this.startPlayNowAnimation();
                    LVideoPageView.this.hiddenLoading();
                }

                public void startTrackingTouch() {
                    LVideoPageView.this.showBottom(false);
                }

                public void stopTrackingTouch() {
                    LVideoPageView.this.showBottom(true);
                }

                public void touchDoubleUp(float f, float f2) {
                    if (!LVideoPageView.this.hideOperate) {
                        LVideoPageView.this.addHeartView(Float.valueOf(f), Float.valueOf(f2));
                        f = LVideoPageView.this;
                        f.enableTouchHeart = true;
                        f.timeHandler.sendEmptyMessageDelayed(1, 500);
                        if (LVideoPageView.this.mLVideoPageOnClick != null) {
                            LVideoPageView.this.mLVideoPageOnClick.onLike(true);
                        }
                    }
                }

                public void onCompletion(boolean z) {
                    if (LVideoPageView.this.mLVideoPageOnClick != null) {
                        LVideoPageView.this.mLVideoPageOnClick.onCompletion(z);
                    }
                    if (z) {
                        LVideoPageView.this.imgThumb.setVisibility(0);
                    }
                }

                public void showCatonChangeLine() {
                    LVideoPageView.this.showCatonChangeUserLine();
                }

                public void onPlayError() {
                    if (LVideoPageView.this.mLVideoPageOnClick != null) {
                        LVideoPageView.this.mLVideoPageOnClick.onPlayError();
                    }
                }
            });
        }
    }

    private void showCatonChangeUserLine() {
        this.bottomTipContainer.removeAllViews();
        View catonUserLineView = new CatonUserLineView(getContext());
        this.bottomTipContainer.addView(catonUserLineView);
        catonUserLineView.setOnClickCallback(new IOnClickCallback() {
            public void changeUserLine() {
                LVideoPageView.this.bottomTipContainer.removeAllViews();
                if (LVideoPageView.this.mLVideoPageOnClick != null) {
                    LVideoPageView.this.mLVideoPageOnClick.showCatonUserLine();
                }
            }

            public void close() {
                LVideoPageView.this.bottomTipContainer.removeAllViews();
            }
        });
    }

    public void changeUserLine(int i) {
        new LVChangeUserNetLine(i, this, this.viewHandler, this.viewRunnableQueue).changeLine();
        this.mLVideoView.onChangePlay();
    }

    public void showTopTip(View view, long j) {
        if (view != null) {
            this.topTipContainer.removeAllViews();
            this.topTipContainer.setAlpha(1.0f);
            this.viewHandler.removeCallbacks(this.topTipShowRunnable);
            this.topTipContainer.addView(view);
            view = AnimationUtil.moveTop2Self(300);
            view.setAnimationListener(new LVideoPageView$7(this, j));
            this.topTipContainer.startAnimation(view);
        }
    }

    public void showVideoAd(boolean z) {
        this.isAd = z;
        this.rflAd.setVisibility(z ? false : true);
    }

    public void setVideoAd(final PBootADs pBootADs) {
        this.rflAd.setOnClickListener(new HOnClickListener() {
            public void onMultiClick(View view) {
                view = pBootADs.getTargetType();
                if (view == 21 || view == 22) {
                    LVideoPageView.this.onPageDestroy();
                }
                EventBus.getDefault().post(pBootADs, AD.CLICK_BOOT_ADS);
            }
        });
    }

    public void setAdTitle(String str) {
        this.tvTitle.setText(StringUtils.emptyString(str));
    }

    public void showTopTip(View view) {
        showTopTip(view, 3000);
    }

    public void showTopTip(CharSequence charSequence) {
        if (!StringUtils.isEmpty(charSequence)) {
            View tipTopCommonView = new TipTopCommonView(getContext());
            tipTopCommonView.setTip(charSequence);
            showTopTip(tipTopCommonView);
        }
    }

    public void setSvipIcon(int i) {
        if (i == 0) {
            this.ivSvip.setVisibility(4);
        } else if (i == 1) {
            this.ivSvip.setVisibility(0);
            this.ivSvip.setImageResource(R$mipmap.common_tag_vip);
        } else if (i == 2) {
            this.ivSvip.setVisibility(0);
            this.ivSvip.setImageResource(R$mipmap.common_tag_svip);
        } else if (i == 3) {
            this.ivSvip.setVisibility(0);
            this.ivSvip.setImageResource(R$mipmap.common_tag_ssvip);
        }
    }

    private void startPlayNowAnimation() {
        if (this.mLVideoView.isFirstLoop()) {
            com.seven.movie.commonres.utils.AnimationUtil.doActionListener(this.imgThumb, AnimatorUtils.ALPHA, 1.0f, 0.0f, 500, new LVideoPageView$10(this));
            return;
        }
        post(new LVideoPageView$9(this));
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
        this.viewLoading.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.scale_loading));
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
        if (this.visibleUIState) {
            this.mLVideoView.setRotate(this.videoRotate);
            this.mLVideoView.setLoopPlay(this.isLooper);
            this.mLVideoView.playUrl(1, str, str2);
            return;
        }
        LVideoPlayerManager.getInstance().attLVideoView(this.mLVideoView);
    }

    public void playVideo(String str) {
        playVideo(str, this.isLooper, this.mIpfsAddr);
    }

    public void setRotate(int i) {
        this.videoRotate = i;
    }

    public void addHeartView(Float f, Float f2) {
        Drawable drawable = getResources().getDrawable(R.mipmap.iv_ic_heart);
        LayoutParams layoutParams = new RelativeLayout.LayoutParams(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        layoutParams.leftMargin = (int) (f.floatValue() - ((float) (drawable.getIntrinsicWidth() / 2)));
        layoutParams.topMargin = (int) (f2.floatValue() - ((float) drawable.getIntrinsicHeight()));
        f = new ImageView(getContext());
        f.setScaleType(ScaleType.MATRIX);
        f2 = new Matrix();
        f2.postRotate((float) (new Random().nextInt(20) - 10));
        f.setImageMatrix(f2);
        f.setImageDrawable(drawable);
        f.setLayoutParams(layoutParams);
        addView(f);
        f2 = getShowAnimSet(f);
        AnimatorSet hideAnimSet = getHideAnimSet(f);
        f2.start();
        f2.addListener(new LVideoPageView$11(this, hideAnimSet));
        hideAnimSet.addListener(new LVideoPageView$12(this, f));
    }

    public ImageView getLikeView(float f, int i, int i2, int i3) {
        int x = (int) this.imgLike.getX();
        int y = (int) this.imgLike.getY();
        Drawable drawable = getResources().getDrawable(R.mipmap.iv_ic_like_red);
        LayoutParams layoutParams = new RelativeLayout.LayoutParams(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        layoutParams.leftMargin = x + i;
        layoutParams.topMargin = y + i2;
        layoutParams.width = (int) (((float) drawable.getIntrinsicWidth()) * f);
        layoutParams.height = (int) (((float) drawable.getIntrinsicHeight()) * f);
        f = new ImageView(getContext());
        f.setScaleType(ScaleType.MATRIX);
        i = new Matrix();
        i.postRotate((float) i3);
        f.setImageMatrix(i);
        f.setImageDrawable(drawable);
        f.setLayoutParams(layoutParams);
        return f;
    }

    private AnimatorSet getShowAnimSet(ImageView imageView) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(imageView, "scaleX", new float[]{1.2f, 1.0f});
        imageView = ObjectAnimator.ofFloat(imageView, "scaleY", new float[]{1.2f, 1.0f});
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(new Animator[]{ofFloat, imageView});
        animatorSet.setDuration(100);
        return animatorSet;
    }

    private AnimatorSet getHideAnimSet(ImageView imageView) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(imageView, "alpha", new float[]{1.0f, 0.1f});
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView, "scaleX", new float[]{1.0f, 2.0f});
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(imageView, "scaleY", new float[]{1.0f, 2.0f});
        imageView = ObjectAnimator.ofFloat(imageView, "translationY", new float[]{0.0f, -150.0f});
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(new Animator[]{ofFloat, ofFloat2, ofFloat3, imageView});
        animatorSet.setDuration(500);
        return animatorSet;
    }

    private AnimatorSet getHideAnimSet(ImageView imageView, float f, float f2, float f3) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(imageView, "scaleX", new float[]{0.1f, f});
        f = ObjectAnimator.ofFloat(imageView, "scaleY", new float[]{0.1f, f});
        f2 = ObjectAnimator.ofFloat(imageView, "translationX", new float[]{0.0f, f2});
        f3 = ObjectAnimator.ofFloat(imageView, "translationY", new float[]{0.0f, f3});
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(new Animator[]{ofFloat, f, f2, f3});
        animatorSet.setDuration(4.9E-43f);
        animatorSet.start();
        animatorSet.addListener(new LVideoPageView$13(this, imageView));
        return animatorSet;
    }

    private AnimatorSet getScaleAnimSet(View view, float f, float f2, int i, float f3) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "scaleX", new float[]{f, f2});
        view = ObjectAnimator.ofFloat(view, "scaleY", new float[]{f, f2});
        f = new AnimatorSet();
        f.setDuration((long) i);
        f.setInterpolator(new LVideoPageView$SpringScaleInterpolator(this, f3));
        f.playTogether(new Animator[]{ofFloat, view});
        f.start();
        return f;
    }

    private AnimatorSet getAlphaAnimSet(View view, float f, float f2, long j) {
        view = ObjectAnimator.ofFloat(view, "alpha", new float[]{f, f2});
        f2 = new AnimatorSet();
        f2.setDuration(j);
        f2.playTogether(new Animator[]{view});
        f2.start();
        return f2;
    }

    private AnimatorSet getRotationAnimSet(View view, float f, float f2, long j) {
        f2 = ObjectAnimator.ofFloat(view, "rotation", new float[]{f, f2});
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "scaleX", new float[]{1.0f, 0.0f});
        view = ObjectAnimator.ofFloat(view, "scaleY", new float[]{1.0f, 0.0f});
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(j);
        animatorSet.playTogether(new Animator[]{f2, ofFloat, view});
        animatorSet.start();
        return animatorSet;
    }

    private AnimatorSet scaleHide(View view, long j, boolean z) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "scaleX", new float[]{1.0f, 0.0f});
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view, "scaleY", new float[]{1.0f, 0.0f});
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(j);
        animatorSet.playTogether(new Animator[]{ofFloat, ofFloat2});
        animatorSet.start();
        animatorSet.addListener(new LVideoPageView$14(this, z, view));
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
        Glide.with(this.imgThumb.getContext()).asBitmap().load(this.hImageConfig.getImgUrl(str)).into(new SimpleTarget() {
            public void onResourceReady(@NonNull Object obj, @Nullable Transition transition) {
                Bitmap bitmap = (Bitmap) obj;
                if (LVideoPlayerManager.SHOW_FULL != null) {
                    LVideoPageView.this.imgThumb.setScaleType(bitmap.getWidth() < bitmap.getHeight() ? ScaleType.CENTER_CROP : ScaleType.FIT_CENTER);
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
            this.imgHead.setImageResource(R.mipmap.my_profile_nor);
        }
    }

    public void setUpName(String str) {
        TextView textView = this.textName;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("@");
        stringBuilder.append(str);
        textView.setText(stringBuilder.toString());
    }

    public void setDescText(String str, String str2) {
        TextStyleUtils.addTagToTextView(AppManager.getAppManager().getTopActivity(), this.textDesc, str, str2);
    }

    public void setLenText(int i, String str, ShortAuthorRep shortAuthorRep) {
        if (shortAuthorRep != null) {
            this.textLen.setText(String.format("%02d:%02d", new Object[]{Integer.valueOf((int) Math.floor((double) (i / 60))), Integer.valueOf(i % 60)}));
            ISessionUser iSessionUser = SessionManager.getDefault();
            if (!"balance".equals(str) || shortAuthorRep.getUpId() == SessionManager.getDefault().getSessionUser().getUserId() || i <= 10) {
                if ("free".equals(str) == null && i > 10 && iSessionUser.isFreePlayPermissions() == 0) {
                    if (shortAuthorRep.getUpId() != SessionManager.getDefault().getSessionUser().getUserId()) {
                        showFull(true, false);
                    }
                }
                showFull(false, false);
            } else {
                showFull(true, true);
            }
        }
    }

    public void showFull(boolean z, boolean z2) {
        int i = 0;
        this.layoutFull.setVisibility(z ? false : true);
        z = this.mLlPayment;
        if (!z2) {
            i = 8;
        }
        z.setVisibility(i);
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
        this.tvPayMent.setText(SessionManager.getDefault().getSessionUser().getBuyRealPriceForSVideo((double) i));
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
            this.layoutNotice.setBackgroundResource(R.drawable.message_red_bg);
            this.layoutNotice.setScaleX(1.0f);
            this.layoutNotice.setScaleY(1.0f);
            this.imgNotice.setImageResource(R.mipmap.iv_ic_follow);
            this.imgNotice.setAlpha(1.0f);
            this.layoutNotice.setVisibility(z ? true : false);
        }
    }

    public void displayRelationAction() {
        if (this.layoutNotice.getVisibility() == 0) {
            this.playNoticeAction = true;
            getAlphaAnimSet(this.layoutNotice, 1.0f, 0.0f, 400).addListener(new LVideoPageView$16(this));
            getRotationAnimSet(this.imgNotice, 0.0f, 180.0f, 500).addListener(new LVideoPageView$17(this));
        }
    }

    public void showLikeAction() {
        View likeView = getLikeView(1.0f, 0, 0, 0);
        likeView.setScaleX(0.0f);
        likeView.setScaleY(0.0f);
        com.seven.movie.commonres.utils.AnimationUtil.doAction(this.imgLike, AnimatorUtils.ALPHA, 1.0f, 0.0f, 100);
        this.layoutOperate.addView(likeView);
        getScaleAnimSet(likeView, 0.0f, 1.0f, 300, 0.5f).addListener(new LVideoPageView$18(this, likeView));
        likeView = getLikeView(1.0f, ((-this.imgLike.getDrawable().getIntrinsicWidth()) / 3) - 20, ((-this.imgLike.getDrawable().getIntrinsicHeight()) / 2) + 20, -30);
        likeView.setScaleX(0.1f);
        likeView.setScaleY(0.1f);
        this.layoutOperate.addView(likeView);
        getHideAnimSet(likeView, 0.15f, -10.0f, -10.0f);
        likeView = getLikeView(0.3f, (this.imgLike.getDrawable().getIntrinsicWidth() / 2) + 20, -15, 37);
        likeView.setScaleX(0.1f);
        likeView.setScaleY(0.1f);
        this.layoutOperate.addView(likeView);
        getHideAnimSet(likeView, 0.3f, 8.0f, -35.0f);
    }

    public void setTagList(List<VodTagMapsBean> list, boolean z) {
        this.hideOperate = z;
        if (z) {
            this.layoutOperate.setVisibility(4);
        }
        if (list == null) {
            this.viewTag.setVisibility(true);
            return;
        }
        int i = 0;
        this.viewTag.setVisibility(0);
        List arrayList = new ArrayList();
        while (i < list.size()) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("#");
            stringBuilder.append(((VodTagMapsBean) list.get(i)).getName());
            arrayList.add(stringBuilder.toString());
            i++;
        }
        this.viewTag.setOnLabelClickListener(new -$$Lambda$LVideoPageView$UZj7rqdMGwnj7TuAId0aE6LBbvM(this, z, list));
        this.viewTag.setMaxLine(true);
        this.viewTag.setLabels(arrayList);
    }

    public /* synthetic */ void lambda$setTagList$0$LVideoPageView(boolean z, List list, TextView textView, String str, int i) {
        if (!z && System.currentTimeMillis() - this.time >= 1500) {
            this.time = System.currentTimeMillis();
            VodTagMapsBean vodTagMapsBean = (VodTagMapsBean) list.get(i);
            list = new Bundle();
            list.putString(ApiConstant.DATA, vodTagMapsBean.getName());
            Utils.navigation(AppManager.getAppManager().getTopActivity(), LVideo.LVIDEO_TITLELVIDEO_ACTIVITY, list);
        }
    }

    @OnClick({2131427662, 2131427823, 2131427814, 2131427657, 2131428311})
    public void onClick(View view) {
        view = view.getId();
        if (view != R.id.img_head) {
            if (view != R.id.text_name) {
                if (view == R.id.layout_notice) {
                    view = this.mLVideoPageOnClick;
                    if (view != null) {
                        view.onNotice();
                        return;
                    }
                    return;
                } else if (view == R.id.layout_full) {
                    view = this.mLVideoPageOnClick;
                    if (view != null) {
                        view.onVip();
                        return;
                    }
                    return;
                } else if (view == R.id.img_comment) {
                    view = this.mLVideoPageOnClick;
                    if (view != null) {
                        view.onComment();
                        return;
                    }
                    return;
                } else {
                    return;
                }
            }
        }
        view = this.mLVideoPageOnClick;
        if (view != null) {
            view.onUserInfo();
        }
    }

    public void showTag(boolean z) {
        this.viewTag.setVisibility(z ? false : true);
    }

    public void onCreate() {
        Log.i("LLL", "onCreate");
    }

    public void setVisibleUIState(boolean z) {
        this.visibleUIState = z;
    }

    public void setTextAd(final PBootADs pBootADs) {
        this.svaAd.setText(pBootADs.getContent());
        this.svaAd.setHOnClickListener(new HOnClickListener() {
            public void onMultiClick(View view) {
                view = pBootADs.getTargetType();
                if (view == 21 || view == 22) {
                    LVideoPageView.this.onPageDestroy();
                }
                EventBus.getDefault().post(pBootADs, AD.CLICK_BOOT_ADS);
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

    public void onPause() {
        this.visibleUIState = false;
        Log.i("LLL", "onPause");
        LVideoPlayerManager.getInstance().onPause();
    }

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

    public void onPageResume() {
        this.visibleUIState = true;
        addPlayer();
    }

    public void onPageDestroy() {
        this.visibleUIState = false;
        removePlayer();
        LVideoPlayerManager.getInstance().onRelease();
    }

    public void onDestroy() {
        this.visibleUIState = false;
        Log.i("LLL", "onDestroy");
        onPageDestroy();
    }

    public void setmLVideoPageOnClick(LVideoPageView$LVideoPageOnClick lVideoPageView$LVideoPageOnClick) {
        this.mLVideoPageOnClick = lVideoPageView$LVideoPageOnClick;
    }

    public Boolean isHasBuy() {
        return this.hasBuy;
    }

    public void setHasBuy(Boolean bool) {
        this.hasBuy = bool;
    }
}

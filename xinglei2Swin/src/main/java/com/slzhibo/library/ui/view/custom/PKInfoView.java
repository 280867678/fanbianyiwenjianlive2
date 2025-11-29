package com.slzhibo.library.ui.view.custom;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.blankj.utilcode.util.ConvertUtils;
import com.slzhibo.library.R;
import com.slzhibo.library.ui.interfaces.OnPkViewListener;
import com.slzhibo.library.ui.interfaces.impl.SimpleAnimationListener;
import com.slzhibo.library.ui.interfaces.impl.SimpleAnimatorListener;
import com.slzhibo.library.ui.interfaces.impl.SimpleSVGACallBack;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.DanmakuFactory;
import com.slzhibo.library.ui.view.widget.svga.SVGAImageView;
import com.slzhibo.library.ui.view.widget.svga.SVGAParser;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.DateUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.StringUtils;
import com.slzhibo.library.utils.SvgaUtils;
import io.reactivex.Flowable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class PKInfoView extends RelativeLayout {
    private final String DEFEAT = "defeat";
    private final String TIE = "tie";
    private final String WIN = "win";
    private long aceDur = 300;
    private AnimatorSet aceIconAnim;
    private AnimatorSet animatorSetAce;
    private AnimatorSet animatorSetEnter;
    private RotateAnimation animatorVictoryLight;
    private AnimatorSet countDown10AnimSet;
    private int[] countRes = new int[]{R.drawable.fq_ic_pk_number_1, R.drawable.fq_ic_pk_number_2, R.drawable.fq_ic_pk_number_3, R.drawable.fq_ic_pk_number_4, R.drawable.fq_ic_pk_number_5, R.drawable.fq_ic_pk_number_6, R.drawable.fq_ic_pk_number_7, R.drawable.fq_ic_pk_number_8, R.drawable.fq_ic_pk_number_9, R.drawable.fq_ic_pk_number_10};
    private String currentLiveId;
    private long dur = 500;
    private long dur2 = 900;
    private long dur3 = 200;
    private ImageView ivBlueAnchorAvatar;
    private ImageView ivBlueAssistAvatar_1;
    private ImageView ivBlueAssistAvatar_2;
    private ImageView ivBlueAssistAvatar_3;
    private ImageView ivCountdown;
    private ImageView ivEmblemBlueLight;
    private ImageView ivEmblemBlueSmall;
    private ImageView ivEmblemRedLight;
    private ImageView ivEmblemRedSmall;
    private ImageView ivRedAnchorAvatar;
    private ImageView ivRedAssistAvatar_1;
    private ImageView ivRedAssistAvatar_2;
    private ImageView ivRedAssistAvatar_3;
    private ImageView mBlueAceView;
    private View mBlueAssistView;
    private View mBlueBgView;
    private View mBlueStartView;
    private Disposable mClockDisposable;
    private Context mContext;
    private ImageView mEmblemBlueView;
    private ImageView mEmblemRedView;
    private View mHeightView;
    private View mOVerLayoutRedView;
    private View mOverLayoutBlueView;
    private Disposable mPunishmentClockDisposable;
    private ImageView mRedAceView;
    private View mRedAssistView;
    private View mRedBgView;
    private View mRedStartView;
    private ImageView mVsView;
    private String matcherLiveId;
    private String matcherUserId;
    private OnPkViewListener onPkViewListener;
    private PKBarView pkBarView;
    private long pkTime;
    private long punishmentStartTime;
    private long punishmentTime = 20;
    private long rotationDur = 1000;
    private SVGAImageView svgaFire;
    private SVGAImageView svgaFirstKillMedal;
    private SVGAImageView svgaFirstKillStarLight;
    private SVGAParser svgaParser;
    private View tvAttention;
    private TextView tvBlueAnchorName;
    private TextView tvBluePopularity;
    private TextView tvClock;
    private TextView tvClock60;
    private View tvEnter;
    private View tvHomeCourt;
    private TextView tvPrepare;
    private TextView tvRedAnchorName;
    private TextView tvRedPopularity;

    public PKInfoView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mContext = context;
        initView();
    }

    public void setOnPkViewListener(OnPkViewListener onPkViewListener) {
        this.onPkViewListener = onPkViewListener;
    }

    private void initView() {
        RelativeLayout.inflate(this.mContext, R.layout.fq_layout_pk_info_view, this);
        this.tvHomeCourt = findViewById(R.id.tv_home_court);
        this.tvAttention = findViewById(R.id.tv_attention_anchor);
        this.tvEnter = findViewById(R.id.tv_enter_live);
        this.mVsView = (ImageView) findViewById(R.id.iv_vs_status);
        this.mRedBgView = findViewById(R.id.rl_versus_red_bg);
        this.mBlueBgView = findViewById(R.id.rl_versus_blue_bg);
        this.tvPrepare = (TextView) findViewById(R.id.tv_prepare);
        this.tvClock = (TextView) findViewById(R.id.tv_clock);
        this.tvClock60 = (TextView) findViewById(R.id.tv_clock_60);
        this.mRedStartView = findViewById(R.id.rl_red_start_bg);
        this.mBlueStartView = findViewById(R.id.rl_blue_start_bg);
        this.mRedAssistView = findViewById(R.id.ll_red_assist_bg);
        this.mBlueAssistView = findViewById(R.id.ll_blue_assist_bg);
        this.mRedAceView = (ImageView) findViewById(R.id.iv_red_group_fail);
        this.mBlueAceView = (ImageView) findViewById(R.id.iv_blue_group_fail);
        this.mEmblemRedView = (ImageView) findViewById(R.id.iv_red_pk_emblem);
        this.mEmblemBlueView = (ImageView) findViewById(R.id.iv_blue_pk_emblem);
        this.ivEmblemRedLight = (ImageView) findViewById(R.id.iv_red_pk_emblem_light);
        this.ivEmblemBlueLight = (ImageView) findViewById(R.id.iv_blue_pk_emblem_light);
        this.ivEmblemRedSmall = (ImageView) findViewById(R.id.iv_red_pk_emblem_small);
        this.ivEmblemBlueSmall = (ImageView) findViewById(R.id.iv_blue_pk_emblem_small);
        this.mOverLayoutBlueView = findViewById(R.id.iv_blue_shadow_bg);
        this.mOVerLayoutRedView = findViewById(R.id.iv_red_shadow_bg);
        this.ivCountdown = (ImageView) findViewById(R.id.iv_countdown_num);
        this.mHeightView = findViewById(R.id.rl_player_bg);
        this.pkBarView = (PKBarView) findViewById(R.id.pk_bar);
        this.ivRedAnchorAvatar = (ImageView) findViewById(R.id.iv_red_anchor_avatar);
        this.tvRedAnchorName = (TextView) findViewById(R.id.tv_red_anchor_name);
        this.ivBlueAnchorAvatar = (ImageView) findViewById(R.id.iv_blue_anchor_avatar);
        this.tvBlueAnchorName = (TextView) findViewById(R.id.tv_blue_anchor_name);
        this.tvRedPopularity = (TextView) findViewById(R.id.tv_red_popularity);
        this.ivRedAssistAvatar_1 = (ImageView) findViewById(R.id.iv_red_assist_avatar_1);
        this.ivRedAssistAvatar_2 = (ImageView) findViewById(R.id.iv_red_assist_avatar_2);
        this.ivRedAssistAvatar_3 = (ImageView) findViewById(R.id.iv_red_assist_avatar_3);
        this.tvBluePopularity = (TextView) findViewById(R.id.tv_blue_popularity);
        this.ivBlueAssistAvatar_1 = (ImageView) findViewById(R.id.iv_blue_assist_avatar_1);
        this.ivBlueAssistAvatar_2 = (ImageView) findViewById(R.id.iv_blue_assist_avatar_2);
        this.ivBlueAssistAvatar_3 = (ImageView) findViewById(R.id.iv_blue_assist_avatar_3);
        this.mOVerLayoutRedView.setPivotX(0.0f);
        this.mOVerLayoutRedView.setPivotY(0.0f);
        this.mOverLayoutBlueView.setPivotX(0.0f);
        this.mOverLayoutBlueView.setPivotY(0.0f);
        this.svgaFirstKillStarLight = (SVGAImageView) findViewById(R.id.svga_first_kill_star_light);
        this.svgaFirstKillMedal = (SVGAImageView) findViewById(R.id.svga_first_kill_medal);
        this.svgaFire = (SVGAImageView) findViewById(R.id.svga_fire);
        this.ivEmblemRedLight.setImageResource(R.drawable.fq_ic_pk_emblem_victory_light);
        this.ivEmblemBlueLight.setImageResource(R.drawable.fq_ic_pk_emblem_victory_light);
        initListener();
    }

    public void showLMSuccessView(String str, String str2, String str3, String str4, String str5, String str6, String str7, long j, long j2, boolean z) {
        this.currentLiveId = str;
        this.matcherUserId = str4;
        this.matcherLiveId = str5;
        this.pkTime = j;
        this.punishmentTime = j2;
        loadRedAssistAvatar(this.ivRedAnchorAvatar, str3);
        this.tvRedAnchorName.setText(StringUtils.formatStrLen(str2, 7));
        loadBlueAssistAvatar(this.ivBlueAnchorAvatar, str6);
        this.tvBlueAnchorName.setText(StringUtils.formatStrLen(str7, 7));
        initDefaultView(true);
        initDownCountAnim();
        if (z && j > null) {
            onPKStart(j, j2);
        }
        setVisibility(null);
    }

    public void showLMSuccessView(String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z) {
        this.currentLiveId = str;
        this.matcherUserId = str4;
        this.matcherLiveId = str5;
        loadRedAssistAvatar(this.ivRedAnchorAvatar, str3);
        this.tvRedAnchorName.setText(StringUtils.formatStrLen(str2, 7));
        loadBlueAssistAvatar(this.ivBlueAnchorAvatar, str6);
        this.tvBlueAnchorName.setText(StringUtils.formatStrLen(str7, 7));
        initDefaultView(z);
        initDownCountAnim();
        setVisibility(null);
    }

    public void onPKStart(long j, long j2) {
        this.pkTime = j;
        this.punishmentTime = j2;
        if (j > 0) {
            j = this.mClockDisposable;
            if (j == null || j.isDisposed() != null) {
                startPk();
            }
        }
    }

    public void startPk() {
        showPkCountDown();
        playEnterAnimation();
    }

    public void dealFirstKill(String str, String str2) {
        showFirstKillAnim(str, str2);
    }

    private void setPkCountDownText(long j) {
        if (j <= 60) {
            this.tvClock.setVisibility(4);
            this.tvClock60.setVisibility(0);
            this.tvClock60.setText(String.valueOf(j));
            return;
        }
        this.tvClock.setText(this.mContext.getString(R.string.fq_clock_down, new Object[]{DateUtils.secondToString(j)}));
    }

    private void initDefaultView(boolean z) {
        int i = 0;
        if (!TextUtils.isEmpty(this.matcherUserId)) {
            this.tvAttention.setVisibility(AppUtils.isAttentionAnchor(this.matcherUserId) ? 4 : 0);
        }
        this.tvEnter.setVisibility(z ? 0 : 8);
        this.tvHomeCourt.setVisibility(0);
        this.ivCountdown.setVisibility(4);
        this.tvClock.setVisibility(4);
        this.tvClock60.setVisibility(4);
        this.mRedBgView.setVisibility(4);
        this.mRedStartView.setAlpha(0.0f);
        this.mRedAssistView.setAlpha(0.0f);
        this.mEmblemRedView.setAlpha(0.0f);
        this.mRedAceView.setVisibility(4);
        this.ivEmblemRedSmall.setVisibility(4);
        this.ivEmblemRedLight.setVisibility(4);
        this.mOVerLayoutRedView.setAlpha(0.0f);
        this.mBlueBgView.setVisibility(4);
        this.mBlueStartView.setAlpha(0.0f);
        this.mBlueAssistView.setAlpha(0.0f);
        this.mEmblemBlueView.setAlpha(0.0f);
        this.mBlueAceView.setVisibility(4);
        this.ivEmblemBlueSmall.setVisibility(4);
        this.ivEmblemBlueLight.setVisibility(4);
        this.mOverLayoutBlueView.setAlpha(0.0f);
        this.pkBarView.setVisibility(4);
        TextView textView = this.tvPrepare;
        if (z) {
            i = 4;
        }
        textView.setVisibility(i);
        this.tvPrepare.setText(R.string.fq_ready_ok);
        this.tvPrepare.setEnabled(true);
        this.mVsView.setVisibility(4);
        this.mVsView.setImageResource(R.drawable.fq_ic_pk_versus);
    }

    private void setPunishmentCountDownText(long j) {
        this.tvClock60.setText(this.mContext.getString(R.string.fq_punishment_clock_down, new Object[]{DateUtils.secondToString(j)}));
    }

    private void showFireAnim() {
        if (this.svgaParser == null) {
            this.svgaParser = new SVGAParser(getContext());
        }
        if (!this.svgaFire.isAnimating()) {
            SvgaUtils.playAssetRes(ConstantUtils.FIREPOWER_VALUE_SVGA_PATH, this.svgaFire, this.svgaParser);
        }
    }

    private void showFirstKillAnim(String str, String str2) {
        if (this.svgaParser == null) {
            this.svgaParser = new SVGAParser(getContext());
        }
        str = TextUtils.equals(this.currentLiveId, str);
        SvgaUtils.playAssetRes(ConstantUtils.FIRST_KILL_STAR_LIGHT_PATH, this.svgaFirstKillStarLight, this.svgaParser);
        SvgaUtils.playAssetRes(ConstantUtils.FIRST_KILL_MEDAL_PATH, this.svgaFirstKillMedal, GlideUtils.getFirstKillSVGADynamicEntity(this.mContext, str2, str), this.svgaParser);
        this.svgaFirstKillMedal.setCallback(new SimpleSVGACallBack() {
            public void onFinished() {
                PKInfoView.this.svgaFirstKillStarLight.stopAnimation();
            }
        });
    }

    private void showPkCountDown() {
        this.tvClock.setVisibility(4);
        this.tvClock60.setVisibility(4);
        long j = this.pkTime;
        if (j > 60) {
            this.tvClock.setVisibility(0);
        } else if (j <= 60 && j > 10) {
            this.tvClock60.setVisibility(0);
        }
        this.pkBarView.setVisibility(0);
        setPkCountDownText(this.pkTime);
        LayoutParams layoutParams = this.tvClock60.getLayoutParams();
        layoutParams.width = ConvertUtils.dp2px(22.0f);
        layoutParams.height = ConvertUtils.dp2px(22.0f);
        this.tvClock60.setPadding(0, 0, 0, 0);
        this.tvClock60.setLayoutParams(layoutParams);
        this.mClockDisposable = Flowable.intervalRange(0, 1 + this.pkTime, 0, 1, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).doOnNext(new Consumer<Long>() {
            public void accept(Long l) throws Exception {
                long access$100 = PKInfoView.this.pkTime - l.longValue();
                if (access$100 <= 10) {
                    PKInfoView.this.tvClock60.setVisibility(4);
                    PKInfoView.this.ivCountdown.setVisibility(0);
                    PKInfoView.this.showFireAnim();
                    l = (int) access$100;
                    if (l != null) {
                        PKInfoView.this.ivCountdown.setImageResource(PKInfoView.this.countRes[l - 1]);
                        if (PKInfoView.this.countDown10AnimSet != null) {
                            PKInfoView.this.countDown10AnimSet.start();
                        }
                    }
                    return;
                }
                PKInfoView pKInfoView = PKInfoView.this;
                pKInfoView.setPkCountDownText(pKInfoView.pkTime - l.longValue());
            }
        }).doOnComplete(new -$$Lambda$PKInfoView$JZJmT-8z24uFkCSMRX2I1FeK8I8()).subscribe();
    }

    public /* synthetic */ void lambda$showPkCountDown$0$PKInfoView() throws Exception {
        this.punishmentStartTime = System.currentTimeMillis();
        this.ivCountdown.setVisibility(8);
        stopFireAnim();
        OnPkViewListener onPkViewListener = this.onPkViewListener;
        if (onPkViewListener != null) {
            onPkViewListener.onPkCountDownComplete();
        }
    }

    public void showPunishmentCountDown() {
        if (this.punishmentTime <= 0) {
            showPunishmentEndView();
            return;
        }
        Disposable disposable = this.mPunishmentClockDisposable;
        if (disposable == null || disposable.isDisposed()) {
            this.mPunishmentClockDisposable = Flowable.intervalRange(0, this.punishmentTime + 1, 0, 1, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).doOnNext(new Consumer<Long>() {
                public void accept(Long l) throws Exception {
                    PKInfoView pKInfoView = PKInfoView.this;
                    pKInfoView.setPunishmentCountDownText(pKInfoView.punishmentTime - l.longValue());
                }
            }).doOnComplete(new Action() {
                public void run() throws Exception {
                    PKInfoView.this.showPunishmentEndView();
                }
            }).subscribe();
        }
    }

    private void showPunishmentEndView() {
        stopVictoryLightAnim();
        this.tvClock60.setVisibility(4);
        this.pkBarView.setVisibility(4);
        this.mRedBgView.setVisibility(4);
        this.mBlueBgView.setVisibility(4);
        this.ivEmblemRedLight.setVisibility(4);
        this.ivEmblemBlueLight.setVisibility(4);
        this.ivEmblemRedSmall.setVisibility(4);
        this.ivEmblemBlueSmall.setVisibility(4);
        this.mVsView.setVisibility(4);
        this.mEmblemRedView.setAlpha(0.0f);
        this.mEmblemBlueView.setAlpha(0.0f);
        this.mOVerLayoutRedView.setAlpha(0.0f);
        this.mOverLayoutBlueView.setAlpha(0.0f);
    }

    private void initListener() {
        this.tvEnter.setOnClickListener(new -$$Lambda$PKInfoView$MeJk7mTVACBaIWDfzNtnu1MIAHM(this));
        this.tvAttention.setOnClickListener(new -$$Lambda$PKInfoView$VSjro4C1Gp-zizBz5LDyiqcrH1I(this));
        this.tvPrepare.setOnClickListener(new -$$Lambda$PKInfoView$0nupzIoyhDRbsemIkikbPQu2JYc(this));
        this.mRedBgView.setOnClickListener(new -$$Lambda$PKInfoView$YHex3TEg-KelU92raLd8sF0JmmQ(this));
    }

    public /* synthetic */ void lambda$initListener$1$PKInfoView(View view) {
        view = this.onPkViewListener;
        if (view != null) {
            view.onEnterLiveRoom(this.matcherLiveId);
        }
    }

    public /* synthetic */ void lambda$initListener$2$PKInfoView(View view) {
        OnPkViewListener onPkViewListener = this.onPkViewListener;
        if (onPkViewListener != null) {
            onPkViewListener.onAttentionAnchor(this.matcherUserId, view);
        }
    }

    public /* synthetic */ void lambda$initListener$3$PKInfoView(View view) {
        OnPkViewListener onPkViewListener = this.onPkViewListener;
        if (onPkViewListener != null) {
            onPkViewListener.onReadyPK(view);
        }
    }

    public /* synthetic */ void lambda$initListener$4$PKInfoView(View view) {
        view = this.onPkViewListener;
        if (view != null) {
            view.onShowPKRanking();
        }
    }

    public void updatePkBar(long j, long j2) {
        this.pkBarView.updatePress(j, j2);
    }

    private void initDownCountAnim() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.ivCountdown, "scaleX", new float[]{1.0f, 1.6f, 1.2f});
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.ivCountdown, "scaleY", new float[]{1.0f, 1.6f, 1.2f});
        this.countDown10AnimSet = new AnimatorSet();
        this.countDown10AnimSet.playTogether(new Animator[]{ofFloat, ofFloat2});
        this.countDown10AnimSet.setDuration(800);
    }

    public void adjustViewLayout(int i, int i2) {
        LayoutParams layoutParams = this.mHeightView.getLayoutParams();
        layoutParams.height = i;
        this.mHeightView.setLayoutParams(layoutParams);
        findViewById(R.id.margin_placeholder).setTranslationY((float) i2);
    }

    public void onRelease() {
        updateDefaultAssistData();
        this.mOVerLayoutRedView.setAlpha(0.0f);
        this.mOverLayoutBlueView.setAlpha(0.0f);
        this.ivEmblemRedLight.setVisibility(4);
        this.ivEmblemBlueLight.setVisibility(4);
        this.tvHomeCourt.setVisibility(4);
        this.tvEnter.setVisibility(4);
        this.tvAttention.setVisibility(4);
        this.tvPrepare.setVisibility(4);
        releasePkClock();
        releasePunishmentClock();
        stopFireAnim();
        stopCountDownAnim();
        stopEnterAnim();
        stopAceAnim();
        stopFirstKillAnim();
        stopVictoryLightAnim();
        setVisibility(4);
    }

    private void stopAceAnim() {
        AnimatorSet animatorSet = this.animatorSetAce;
        if (animatorSet != null && animatorSet.isRunning()) {
            this.animatorSetAce.cancel();
            this.animatorSetAce = null;
        }
        animatorSet = this.aceIconAnim;
        if (animatorSet != null && animatorSet.isRunning()) {
            this.aceIconAnim.cancel();
            this.aceIconAnim = null;
        }
    }

    private void stopFirstKillAnim() {
        SVGAImageView sVGAImageView = this.svgaFirstKillStarLight;
        if (sVGAImageView != null && sVGAImageView.isAnimating()) {
            this.svgaFirstKillStarLight.stopAnimation();
        }
        sVGAImageView = this.svgaFirstKillMedal;
        if (sVGAImageView != null && sVGAImageView.isAnimating()) {
            this.svgaFirstKillMedal.stopAnimation();
        }
    }

    private void stopEnterAnim() {
        AnimatorSet animatorSet = this.animatorSetEnter;
        if (animatorSet != null && animatorSet.isRunning()) {
            this.animatorSetEnter.cancel();
            this.animatorSetEnter = null;
        }
    }

    private void stopCountDownAnim() {
        AnimatorSet animatorSet = this.countDown10AnimSet;
        if (animatorSet != null && animatorSet.isRunning()) {
            this.countDown10AnimSet.cancel();
            this.countDown10AnimSet = null;
        }
    }

    private void stopFireAnim() {
        SVGAImageView sVGAImageView = this.svgaFire;
        if (sVGAImageView != null && sVGAImageView.isAnimating()) {
            this.svgaFire.stopAnimation();
        }
    }

    private void stopVictoryLightAnim() {
        RotateAnimation rotateAnimation = this.animatorVictoryLight;
        if (rotateAnimation != null) {
            rotateAnimation.cancel();
            this.animatorVictoryLight.setAnimationListener(null);
        }
        this.ivEmblemRedLight.clearAnimation();
        this.ivEmblemBlueLight.clearAnimation();
        this.ivEmblemRedLight.setVisibility(4);
        this.ivEmblemBlueLight.setVisibility(4);
    }

    private void releasePkClock() {
        Disposable disposable = this.mClockDisposable;
        if (disposable != null && !disposable.isDisposed()) {
            this.mClockDisposable.dispose();
            this.mClockDisposable = null;
        }
    }

    private void releasePunishmentClock() {
        Disposable disposable = this.mPunishmentClockDisposable;
        if (disposable != null && !disposable.isDisposed()) {
            this.mPunishmentClockDisposable.dispose();
            this.mPunishmentClockDisposable = null;
        }
    }

    public void playEnterAnimation() {
        this.tvPrepare.setVisibility(4);
        this.mRedStartView.setAlpha(1.0f);
        this.mRedAssistView.setAlpha(0.0f);
        this.mBlueStartView.setAlpha(1.0f);
        this.mBlueAssistView.setAlpha(0.0f);
        this.mRedBgView.setVisibility(0);
        this.mBlueBgView.setVisibility(0);
        this.mVsView.setVisibility(0);
        String str = "translationX";
        Animator duration = ObjectAnimator.ofFloat(this.mRedBgView, str, new float[]{-507.0f, 0.0f}).setDuration(this.dur);
        duration.setInterpolator(new AccelerateInterpolator());
        Animator duration2 = ObjectAnimator.ofFloat(this.mBlueBgView, str, new float[]{507.0f, 0.0f}).setDuration(this.dur);
        duration2.setInterpolator(new AccelerateInterpolator());
        String str2 = "scaleX";
        Animator duration3 = ObjectAnimator.ofFloat(this.mVsView, str2, new float[]{0.0f, 1.0f}).setDuration(this.dur);
        duration3.setInterpolator(new AccelerateInterpolator());
        String str3 = "scaleY";
        Animator duration4 = ObjectAnimator.ofFloat(this.mVsView, str3, new float[]{0.0f, 1.0f}).setDuration(this.dur);
        duration4.setInterpolator(new AccelerateInterpolator());
        Animator duration5 = ObjectAnimator.ofFloat(this.mVsView, str2, new float[]{1.0f, 1.9f, 1.0f}).setDuration(this.dur2);
        duration5.setInterpolator(new AccelerateInterpolator());
        Animator duration6 = ObjectAnimator.ofFloat(this.mVsView, str3, new float[]{1.0f, 1.9f, 1.0f}).setDuration(this.dur2);
        duration6.setInterpolator(new AccelerateInterpolator());
        String str4 = "alpha";
        Animator duration7 = ObjectAnimator.ofFloat(this.mRedStartView, str4, new float[]{1.0f, 0.0f}).setDuration(this.dur3);
        duration7.setInterpolator(new AccelerateInterpolator());
        Animator duration8 = ObjectAnimator.ofFloat(this.mBlueStartView, str4, new float[]{1.0f, 0.0f}).setDuration(this.dur3);
        duration7.setInterpolator(new AccelerateInterpolator());
        Animator duration9 = ObjectAnimator.ofFloat(this.mRedAssistView, str4, new float[]{0.0f, 1.0f}).setDuration(this.dur3);
        duration7.setInterpolator(new AccelerateInterpolator());
        Animator duration10 = ObjectAnimator.ofFloat(this.mBlueAssistView, str4, new float[]{0.0f, 1.0f}).setDuration(this.dur3);
        duration7.setInterpolator(new AccelerateInterpolator());
        this.animatorSetEnter = new AnimatorSet();
        this.animatorSetEnter.play(duration).with(duration2).with(duration3).with(duration4).before(duration5).before(duration6);
        this.animatorSetEnter.play(duration5).before(duration7).before(duration8);
        this.animatorSetEnter.play(duration8).before(duration9).before(duration10);
        this.animatorSetEnter.addListener(new SimpleAnimatorListener() {
            public void onAnimationEnd(Animator animator) {
            }
        });
        this.animatorSetEnter.start();
    }

    public void playAceAnimation(String str) {
        Object obj;
        Animator duration;
        final String str2 = str;
        PropertyValuesHolder ofFloat = PropertyValuesHolder.ofFloat("rotation", new float[]{0.0f, 720.0f});
        PropertyValuesHolder ofFloat2 = PropertyValuesHolder.ofFloat("scaleX", new float[]{0.0f, 1.5f, 1.0f});
        String str3 = "scaleY";
        PropertyValuesHolder ofFloat3 = PropertyValuesHolder.ofFloat(str3, new float[]{0.0f, 1.5f, 1.0f});
        String str4 = "alpha";
        PropertyValuesHolder ofFloat4 = PropertyValuesHolder.ofFloat(str4, new float[]{0.0f, 1.0f});
        PropertyValuesHolder propertyValuesHolder = ofFloat2;
        Animator duration2 = ObjectAnimator.ofPropertyValuesHolder(this.mEmblemRedView, new PropertyValuesHolder[]{ofFloat, ofFloat2, ofFloat3, ofFloat4}).setDuration(this.rotationDur);
        Animator duration3 = ObjectAnimator.ofPropertyValuesHolder(this.mEmblemBlueView, new PropertyValuesHolder[]{ofFloat, propertyValuesHolder, ofFloat3, ofFloat4}).setDuration(this.rotationDur);
        int hashCode = str.hashCode();
        if (hashCode != -1335637709) {
            if (hashCode != 114832) {
                if (hashCode == 117724) {
                    if (str2.equals("win")) {
                        obj = null;
                        if (obj == null) {
                            if (obj == 1) {
                                r0.mEmblemRedView.setImageResource(R.drawable.fq_ic_pk_emblem_draw);
                                r0.ivEmblemRedSmall.setImageResource(R.drawable.fq_ic_pk_emblem_draw);
                                r0.mEmblemBlueView.setImageResource(R.drawable.fq_ic_pk_emblem_draw);
                                r0.ivEmblemBlueSmall.setImageResource(R.drawable.fq_ic_pk_emblem_draw);
                                r0.mVsView.setImageResource(R.drawable.fq_ic_pk_versus_tie);
                            } else if (obj == 2) {
                                r0.mEmblemRedView.setImageResource(R.drawable.fq_ic_pk_emblem_defeat);
                                r0.ivEmblemRedSmall.setImageResource(R.drawable.fq_ic_pk_emblem_defeat);
                                r0.mEmblemBlueView.setImageResource(R.drawable.fq_ic_pk_emblem_victory);
                                r0.ivEmblemBlueSmall.setImageResource(R.drawable.fq_ic_pk_emblem_victory);
                                r0.mVsView.setImageResource(R.drawable.fq_ic_pk_versus_ko);
                                obj = r0.mOVerLayoutRedView;
                            }
                            obj = null;
                        } else {
                            r0.mEmblemRedView.setImageResource(R.drawable.fq_ic_pk_emblem_victory);
                            r0.ivEmblemRedSmall.setImageResource(R.drawable.fq_ic_pk_emblem_victory);
                            r0.mEmblemBlueView.setImageResource(R.drawable.fq_ic_pk_emblem_defeat);
                            r0.ivEmblemBlueSmall.setImageResource(R.drawable.fq_ic_pk_emblem_defeat);
                            r0.mVsView.setImageResource(R.drawable.fq_ic_pk_versus_ko);
                            obj = r0.mOverLayoutBlueView;
                        }
                        r0.animatorSetAce = new AnimatorSet();
                        if (obj == null) {
                            duration = ObjectAnimator.ofFloat(obj, str3, new float[]{0.0f, 1.0f}).setDuration(r0.rotationDur);
                            r0.animatorSetAce.play(duration2).with(duration3).before(duration).before(ObjectAnimator.ofFloat(obj, str4, new float[]{0.0f, 1.0f}).setDuration(100));
                        } else {
                            r0.animatorSetAce.playTogether(new Animator[]{duration2, duration3});
                        }
                        r0.animatorSetAce.addListener(new SimpleAnimatorListener() {
                            public void onAnimationEnd(Animator animator) {
                                PKInfoView.this.showAceIconAnim(str2);
                            }
                        });
                        r0.animatorSetAce.start();
                    }
                }
            } else if (str2.equals("tie")) {
                obj = 1;
                if (obj == null) {
                    r0.mEmblemRedView.setImageResource(R.drawable.fq_ic_pk_emblem_victory);
                    r0.ivEmblemRedSmall.setImageResource(R.drawable.fq_ic_pk_emblem_victory);
                    r0.mEmblemBlueView.setImageResource(R.drawable.fq_ic_pk_emblem_defeat);
                    r0.ivEmblemBlueSmall.setImageResource(R.drawable.fq_ic_pk_emblem_defeat);
                    r0.mVsView.setImageResource(R.drawable.fq_ic_pk_versus_ko);
                    obj = r0.mOverLayoutBlueView;
                } else {
                    if (obj == 1) {
                        r0.mEmblemRedView.setImageResource(R.drawable.fq_ic_pk_emblem_draw);
                        r0.ivEmblemRedSmall.setImageResource(R.drawable.fq_ic_pk_emblem_draw);
                        r0.mEmblemBlueView.setImageResource(R.drawable.fq_ic_pk_emblem_draw);
                        r0.ivEmblemBlueSmall.setImageResource(R.drawable.fq_ic_pk_emblem_draw);
                        r0.mVsView.setImageResource(R.drawable.fq_ic_pk_versus_tie);
                    } else if (obj == 2) {
                        r0.mEmblemRedView.setImageResource(R.drawable.fq_ic_pk_emblem_defeat);
                        r0.ivEmblemRedSmall.setImageResource(R.drawable.fq_ic_pk_emblem_defeat);
                        r0.mEmblemBlueView.setImageResource(R.drawable.fq_ic_pk_emblem_victory);
                        r0.ivEmblemBlueSmall.setImageResource(R.drawable.fq_ic_pk_emblem_victory);
                        r0.mVsView.setImageResource(R.drawable.fq_ic_pk_versus_ko);
                        obj = r0.mOVerLayoutRedView;
                    }
                    obj = null;
                }
                r0.animatorSetAce = new AnimatorSet();
                if (obj == null) {
                    r0.animatorSetAce.playTogether(new Animator[]{duration2, duration3});
                } else {
                    duration = ObjectAnimator.ofFloat(obj, str3, new float[]{0.0f, 1.0f}).setDuration(r0.rotationDur);
                    r0.animatorSetAce.play(duration2).with(duration3).before(duration).before(ObjectAnimator.ofFloat(obj, str4, new float[]{0.0f, 1.0f}).setDuration(100));
                }
                r0.animatorSetAce.addListener(/* anonymous class already generated */);
                r0.animatorSetAce.start();
            }
        } else if (str2.equals("defeat")) {
            obj = 2;
            if (obj == null) {
                if (obj == 1) {
                    r0.mEmblemRedView.setImageResource(R.drawable.fq_ic_pk_emblem_draw);
                    r0.ivEmblemRedSmall.setImageResource(R.drawable.fq_ic_pk_emblem_draw);
                    r0.mEmblemBlueView.setImageResource(R.drawable.fq_ic_pk_emblem_draw);
                    r0.ivEmblemBlueSmall.setImageResource(R.drawable.fq_ic_pk_emblem_draw);
                    r0.mVsView.setImageResource(R.drawable.fq_ic_pk_versus_tie);
                } else if (obj == 2) {
                    r0.mEmblemRedView.setImageResource(R.drawable.fq_ic_pk_emblem_defeat);
                    r0.ivEmblemRedSmall.setImageResource(R.drawable.fq_ic_pk_emblem_defeat);
                    r0.mEmblemBlueView.setImageResource(R.drawable.fq_ic_pk_emblem_victory);
                    r0.ivEmblemBlueSmall.setImageResource(R.drawable.fq_ic_pk_emblem_victory);
                    r0.mVsView.setImageResource(R.drawable.fq_ic_pk_versus_ko);
                    obj = r0.mOVerLayoutRedView;
                }
                obj = null;
            } else {
                r0.mEmblemRedView.setImageResource(R.drawable.fq_ic_pk_emblem_victory);
                r0.ivEmblemRedSmall.setImageResource(R.drawable.fq_ic_pk_emblem_victory);
                r0.mEmblemBlueView.setImageResource(R.drawable.fq_ic_pk_emblem_defeat);
                r0.ivEmblemBlueSmall.setImageResource(R.drawable.fq_ic_pk_emblem_defeat);
                r0.mVsView.setImageResource(R.drawable.fq_ic_pk_versus_ko);
                obj = r0.mOverLayoutBlueView;
            }
            r0.animatorSetAce = new AnimatorSet();
            if (obj == null) {
                duration = ObjectAnimator.ofFloat(obj, str3, new float[]{0.0f, 1.0f}).setDuration(r0.rotationDur);
                r0.animatorSetAce.play(duration2).with(duration3).before(duration).before(ObjectAnimator.ofFloat(obj, str4, new float[]{0.0f, 1.0f}).setDuration(100));
            } else {
                r0.animatorSetAce.playTogether(new Animator[]{duration2, duration3});
            }
            r0.animatorSetAce.addListener(/* anonymous class already generated */);
            r0.animatorSetAce.start();
        }
        obj = -1;
        if (obj == null) {
            r0.mEmblemRedView.setImageResource(R.drawable.fq_ic_pk_emblem_victory);
            r0.ivEmblemRedSmall.setImageResource(R.drawable.fq_ic_pk_emblem_victory);
            r0.mEmblemBlueView.setImageResource(R.drawable.fq_ic_pk_emblem_defeat);
            r0.ivEmblemBlueSmall.setImageResource(R.drawable.fq_ic_pk_emblem_defeat);
            r0.mVsView.setImageResource(R.drawable.fq_ic_pk_versus_ko);
            obj = r0.mOverLayoutBlueView;
        } else {
            if (obj == 1) {
                r0.mEmblemRedView.setImageResource(R.drawable.fq_ic_pk_emblem_draw);
                r0.ivEmblemRedSmall.setImageResource(R.drawable.fq_ic_pk_emblem_draw);
                r0.mEmblemBlueView.setImageResource(R.drawable.fq_ic_pk_emblem_draw);
                r0.ivEmblemBlueSmall.setImageResource(R.drawable.fq_ic_pk_emblem_draw);
                r0.mVsView.setImageResource(R.drawable.fq_ic_pk_versus_tie);
            } else if (obj == 2) {
                r0.mEmblemRedView.setImageResource(R.drawable.fq_ic_pk_emblem_defeat);
                r0.ivEmblemRedSmall.setImageResource(R.drawable.fq_ic_pk_emblem_defeat);
                r0.mEmblemBlueView.setImageResource(R.drawable.fq_ic_pk_emblem_victory);
                r0.ivEmblemBlueSmall.setImageResource(R.drawable.fq_ic_pk_emblem_victory);
                r0.mVsView.setImageResource(R.drawable.fq_ic_pk_versus_ko);
                obj = r0.mOVerLayoutRedView;
            }
            obj = null;
        }
        r0.animatorSetAce = new AnimatorSet();
        if (obj == null) {
            r0.animatorSetAce.playTogether(new Animator[]{duration2, duration3});
        } else {
            duration = ObjectAnimator.ofFloat(obj, str3, new float[]{0.0f, 1.0f}).setDuration(r0.rotationDur);
            r0.animatorSetAce.play(duration2).with(duration3).before(duration).before(ObjectAnimator.ofFloat(obj, str4, new float[]{0.0f, 1.0f}).setDuration(100));
        }
        r0.animatorSetAce.addListener(/* anonymous class already generated */);
        r0.animatorSetAce.start();
    }

    private void showAceIconAnim(String str) {
        int hashCode = str.hashCode();
        if (hashCode != -1335637709) {
            if (hashCode == 117724) {
                if (str.equals("win") != null) {
                    str = null;
                    if (str != null) {
                        this.ivEmblemRedLight.setVisibility(0);
                        this.ivEmblemBlueLight.setVisibility(4);
                        this.mBlueAceView.setVisibility(0);
                        playVictoryLightAnim(this.ivEmblemRedLight);
                        str = this.mBlueAceView;
                    } else if (str != 1) {
                        str = null;
                    } else {
                        this.ivEmblemRedLight.setVisibility(4);
                        this.ivEmblemBlueLight.setVisibility(0);
                        this.mRedAceView.setVisibility(0);
                        playVictoryLightAnim(this.ivEmblemBlueLight);
                        str = this.mRedAceView;
                    }
                    if (str != null) {
                        ObjectAnimator.ofFloat(str, "scaleX", new float[]{1.7f, 1.0f}).setDuration(this.aceDur).setInterpolator(new AccelerateInterpolator());
                        ObjectAnimator.ofFloat(str, "scaleY", new float[]{1.7f, 1.0f}).setDuration(this.aceDur).setInterpolator(new AccelerateInterpolator());
                        this.aceIconAnim = new AnimatorSet();
                        this.aceIconAnim.playTogether(new Animator[]{r1, str});
                        this.aceIconAnim.start();
                        this.aceIconAnim.addListener(new SimpleAnimatorListener() {
                            public void onAnimationEnd(Animator animator) {
                                PKInfoView.this.showPunishmentView();
                            }
                        });
                        return;
                    }
                    showEmblemSmallView();
                    showPunishmentView();
                }
            }
        } else if (str.equals("defeat") != null) {
            str = true;
            if (str != null) {
                this.ivEmblemRedLight.setVisibility(0);
                this.ivEmblemBlueLight.setVisibility(4);
                this.mBlueAceView.setVisibility(0);
                playVictoryLightAnim(this.ivEmblemRedLight);
                str = this.mBlueAceView;
            } else if (str != 1) {
                this.ivEmblemRedLight.setVisibility(4);
                this.ivEmblemBlueLight.setVisibility(0);
                this.mRedAceView.setVisibility(0);
                playVictoryLightAnim(this.ivEmblemBlueLight);
                str = this.mRedAceView;
            } else {
                str = null;
            }
            if (str != null) {
                showEmblemSmallView();
                showPunishmentView();
            }
            ObjectAnimator.ofFloat(str, "scaleX", new float[]{1.7f, 1.0f}).setDuration(this.aceDur).setInterpolator(new AccelerateInterpolator());
            ObjectAnimator.ofFloat(str, "scaleY", new float[]{1.7f, 1.0f}).setDuration(this.aceDur).setInterpolator(new AccelerateInterpolator());
            this.aceIconAnim = new AnimatorSet();
            this.aceIconAnim.playTogether(new Animator[]{r1, str});
            this.aceIconAnim.start();
            this.aceIconAnim.addListener(/* anonymous class already generated */);
            return;
        }
        str = -1;
        if (str != null) {
            this.ivEmblemRedLight.setVisibility(0);
            this.ivEmblemBlueLight.setVisibility(4);
            this.mBlueAceView.setVisibility(0);
            playVictoryLightAnim(this.ivEmblemRedLight);
            str = this.mBlueAceView;
        } else if (str != 1) {
            str = null;
        } else {
            this.ivEmblemRedLight.setVisibility(4);
            this.ivEmblemBlueLight.setVisibility(0);
            this.mRedAceView.setVisibility(0);
            playVictoryLightAnim(this.ivEmblemBlueLight);
            str = this.mRedAceView;
        }
        if (str != null) {
            ObjectAnimator.ofFloat(str, "scaleX", new float[]{1.7f, 1.0f}).setDuration(this.aceDur).setInterpolator(new AccelerateInterpolator());
            ObjectAnimator.ofFloat(str, "scaleY", new float[]{1.7f, 1.0f}).setDuration(this.aceDur).setInterpolator(new AccelerateInterpolator());
            this.aceIconAnim = new AnimatorSet();
            this.aceIconAnim.playTogether(new Animator[]{r1, str});
            this.aceIconAnim.start();
            this.aceIconAnim.addListener(/* anonymous class already generated */);
            return;
        }
        showEmblemSmallView();
        showPunishmentView();
    }

    private void playVictoryLightAnim(View view) {
        this.animatorVictoryLight = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
        this.animatorVictoryLight.setDuration(DanmakuFactory.MIN_DANMAKU_DURATION);
        this.animatorVictoryLight.setAnimationListener(new SimpleAnimationListener() {
            public void onAnimationEnd(Animation animation) {
                super.onAnimationEnd(animation);
                PKInfoView.this.showEmblemSmallView();
            }
        });
        view.startAnimation(this.animatorVictoryLight);
    }

    private void showPunishmentView() {
        this.tvClock60.setVisibility(0);
        LayoutParams layoutParams = this.tvClock60.getLayoutParams();
        layoutParams.width = -2;
        layoutParams.height = -2;
        this.tvClock60.setPadding(ConvertUtils.dp2px(10.0f), ConvertUtils.dp2px(5.0f), ConvertUtils.dp2px(10.0f), ConvertUtils.dp2px(5.0f));
        this.tvClock60.setLayoutParams(layoutParams);
        showPunishmentCountDown();
    }

    private void showEmblemSmallView() {
        this.mEmblemRedView.setAlpha(0.0f);
        this.mEmblemBlueView.setAlpha(0.0f);
        this.ivEmblemRedSmall.setVisibility(0);
        this.ivEmblemBlueSmall.setVisibility(0);
        this.ivEmblemRedLight.setVisibility(4);
        this.ivEmblemBlueLight.setVisibility(4);
    }

    public void onPKEnd(String str, String str2, String str3, List<String> list, String str4, String str5, String str6, List<String> list2, boolean z) {
        if (z) {
            this.punishmentTime -= (System.currentTimeMillis() - this.punishmentStartTime) / 1000;
        }
        onPKEnd(str, str2, str3, list, str4, str5, str6, list2);
    }

    public void onPKEnd(String str, String str2, String str3, List<String> list, String str4, String str5, String str6, List<String> list2) {
        dealPkStopFromSocket();
        initAssistData(str, str2, str3, list, str4, str5, str6, list2);
        str3 = NumberUtils.string2long(str2);
        str6 = NumberUtils.string2long(str5);
        if (TextUtils.equals(this.currentLiveId, str) != null) {
            str3 = NumberUtils.string2long(str2);
            str6 = NumberUtils.string2long(str5);
        } else if (TextUtils.equals(this.currentLiveId, str4) != null) {
            str3 = NumberUtils.string2long(str5);
            str6 = NumberUtils.string2long(str2);
        }
        str = str3 > str6 ? "win" : str3 < str6 ? "defeat" : "tie";
        playAceAnimation(str);
    }

    public void initAssistData(String str, String str2, String str3, List<String> list, String str4, String str5, String str6, List<String> list2) {
        if (TextUtils.equals(this.currentLiveId, str) == null) {
            if (TextUtils.equals(this.currentLiveId, str4) != null) {
                String str7 = str5;
                str5 = str2;
                str2 = str7;
                String str8 = str6;
                str6 = str3;
                str3 = str8;
                List<String> list3 = list2;
                list2 = list;
                list = list3;
            }
        }
        this.tvRedPopularity.setText(AppUtils.formatLivePopularityCount(NumberUtils.string2long(str3)));
        if (list == null || list.isEmpty()) {
            loadRedAssistAvatar(this.ivRedAssistAvatar_1, null);
            loadRedAssistAvatar(this.ivRedAssistAvatar_2, null);
            loadRedAssistAvatar(this.ivRedAssistAvatar_3, null);
        } else if (list.size() >= 3) {
            loadRedAssistAvatar(this.ivRedAssistAvatar_1, (String) list.get(0));
            loadRedAssistAvatar(this.ivRedAssistAvatar_2, (String) list.get(1));
            loadRedAssistAvatar(this.ivRedAssistAvatar_3, (String) list.get(2));
        } else if (list.size() >= 2) {
            loadRedAssistAvatar(this.ivRedAssistAvatar_1, (String) list.get(0));
            loadRedAssistAvatar(this.ivRedAssistAvatar_2, (String) list.get(1));
            loadRedAssistAvatar(this.ivRedAssistAvatar_3, null);
        } else {
            loadRedAssistAvatar(this.ivRedAssistAvatar_1, (String) list.get(0));
            loadRedAssistAvatar(this.ivRedAssistAvatar_2, null);
            loadRedAssistAvatar(this.ivRedAssistAvatar_3, null);
        }
        this.tvBluePopularity.setText(AppUtils.formatLivePopularityCount(NumberUtils.string2long(str6)));
        if (list2 == null || list2.isEmpty() != null) {
            loadBlueAssistAvatar(this.ivBlueAssistAvatar_1, null);
            loadBlueAssistAvatar(this.ivBlueAssistAvatar_2, null);
            loadBlueAssistAvatar(this.ivBlueAssistAvatar_3, null);
        } else if (list2.size() >= 3) {
            loadBlueAssistAvatar(this.ivBlueAssistAvatar_1, (String) list2.get(0));
            loadBlueAssistAvatar(this.ivBlueAssistAvatar_2, (String) list2.get(1));
            loadBlueAssistAvatar(this.ivBlueAssistAvatar_3, (String) list2.get(2));
        } else if (list2.size() >= 2) {
            loadBlueAssistAvatar(this.ivBlueAssistAvatar_1, (String) list2.get(0));
            loadBlueAssistAvatar(this.ivBlueAssistAvatar_2, (String) list2.get(1));
            loadBlueAssistAvatar(this.ivBlueAssistAvatar_3, null);
        } else {
            loadBlueAssistAvatar(this.ivBlueAssistAvatar_1, (String) list2.get(0));
            loadBlueAssistAvatar(this.ivBlueAssistAvatar_2, null);
            loadBlueAssistAvatar(this.ivBlueAssistAvatar_3, null);
        }
        updatePkBar(NumberUtils.string2long(str2), NumberUtils.string2long(str5));
    }

    private void updateDefaultAssistData() {
        loadRedAssistAvatar(this.ivRedAssistAvatar_1, null);
        loadRedAssistAvatar(this.ivRedAssistAvatar_2, null);
        loadRedAssistAvatar(this.ivRedAssistAvatar_3, null);
        loadBlueAssistAvatar(this.ivBlueAssistAvatar_1, null);
        loadBlueAssistAvatar(this.ivBlueAssistAvatar_2, null);
        loadBlueAssistAvatar(this.ivBlueAssistAvatar_3, null);
        CharSequence charSequence = "0";
        this.tvRedPopularity.setText(charSequence);
        this.tvBluePopularity.setText(charSequence);
        updatePkBar(0, 0);
    }

    private void loadRedAssistAvatar(ImageView imageView, String str) {
        if (TextUtils.isEmpty(str)) {
            imageView.setImageResource(R.drawable.fq_ic_pk_versus_red_sofa);
        } else if (TextUtils.equals("rankHide", str)) {
            imageView.setImageResource(R.drawable.fq_ic_nobility_top_stealth);
        } else {
            GlideUtils.loadAvatar(this.mContext, imageView, str, R.drawable.fq_ic_placeholder_avatar);
        }
    }

    private void loadBlueAssistAvatar(ImageView imageView, String str) {
        if (TextUtils.isEmpty(str)) {
            imageView.setImageResource(R.drawable.fq_ic_pk_versus_blue_sofa);
        } else if (TextUtils.equals("rankHide", str)) {
            imageView.setImageResource(R.drawable.fq_ic_nobility_top_stealth);
        } else {
            GlideUtils.loadAvatar(this.mContext, imageView, str, R.drawable.fq_ic_placeholder_avatar);
        }
    }

    public void dealPkStopFromSocket() {
        releasePkClock();
        stopCountDownAnim();
        stopFireAnim();
        this.tvClock.setVisibility(4);
        this.tvClock60.setVisibility(4);
        this.ivCountdown.setVisibility(4);
        this.pkBarView.setVisibility(0);
        this.mRedBgView.setVisibility(0);
        this.mBlueBgView.setVisibility(0);
        this.mVsView.setVisibility(0);
        this.mRedAssistView.setAlpha(1.0f);
        this.mBlueAssistView.setAlpha(1.0f);
    }
}

package com.tomatolive.library.p400ui.view.custom;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.BitmapFactory;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0242p;
import android.support.p019v4.app.FragmentManager;
import android.support.p019v4.content.ContextCompat;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.text.Html;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.blankj.utilcode.util.C3639ar;
import com.blankj.utilcode.util.C3640as;
import com.blankj.utilcode.util.C3697q;
import com.google.android.exoplayer2.C6240h;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.download.GiftDownLoadManager;
import com.tomatolive.library.model.AnchorEntity;
import com.tomatolive.library.model.BannerEntity;
import com.tomatolive.library.model.ChatEntity;
import com.tomatolive.library.model.GuardItemEntity;
import com.tomatolive.library.model.LiveItemEntity;
import com.tomatolive.library.model.SocketMessageEvent;
import com.tomatolive.library.model.UserEntity;
import com.tomatolive.library.model.YYLinkApplyEntity;
import com.tomatolive.library.p400ui.adapter.UserAvatarListAdapter;
import com.tomatolive.library.p400ui.interfaces.OnLiveAdBannerClickListener;
import com.tomatolive.library.p400ui.interfaces.OnLivePusherInfoCallback;
import com.tomatolive.library.p400ui.view.custom.LivePusherInfoView;
import com.tomatolive.library.p400ui.view.dialog.DedicateTopDialog;
import com.tomatolive.library.p400ui.view.dialog.VipDialog;
import com.tomatolive.library.p400ui.view.headview.OnlineUserHeadView;
import com.tomatolive.library.p400ui.view.widget.guideview.Component;
import com.tomatolive.library.p400ui.view.widget.guideview.Guide;
import com.tomatolive.library.p400ui.view.widget.guideview.GuideBuilder;
import com.tomatolive.library.utils.AppUtils;
import com.tomatolive.library.utils.ConstantUtils;
import com.tomatolive.library.utils.GlideUtils;
import com.tomatolive.library.utils.NumberUtils;
import com.tomatolive.library.utils.RxViewUtils;
import com.tomatolive.library.utils.StringUtils;
import com.tomatolive.library.utils.SwipeAnimationController;
import com.tomatolive.library.utils.SysConfigInfoManager;
import com.tomatolive.library.utils.live.SimpleRxObserver;
import io.reactivex.AbstractC18590z;
import io.reactivex.p464a.p466b.C17730a;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p471f.C17800b;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import master.flame.danmaku.danmaku.model.AbstractC19894d;
import master.flame.danmaku.danmaku.model.AbstractC19903m;
import master.flame.danmaku.danmaku.model.C19896f;
import master.flame.danmaku.danmaku.model.android.AbstractC19880b;
import master.flame.danmaku.danmaku.model.android.AbstractC19890k;
import master.flame.danmaku.danmaku.model.android.C19878a;
import master.flame.danmaku.danmaku.model.android.C19884e;
import master.flame.danmaku.danmaku.model.android.DanmakuContext;
import master.flame.danmaku.danmaku.p515a.AbstractC19840a;
import master.flame.danmaku.p514a.AbstractC19833f;
import master.flame.danmaku.p514a.HandlerC19818c;
import master.flame.danmaku.p522ui.widget.C19923a;
import master.flame.danmaku.p522ui.widget.DanmakuView;

/* renamed from: com.tomatolive.library.ui.view.custom.LivePusherInfoView */
/* loaded from: classes5.dex */
public class LivePusherInfoView extends LinearLayout {
    private AnchorEntity anchorInfoItem;
    private AnimatorSet charmAnimatorSet;
    private DanmakuContext danmakuContext;
    private DanmakuView danmakuView;
    private DedicateTopDialog dedicateTopDialog;
    private FragmentManager fragmentManager;
    private AnimatorSet gameAnimatorSet;
    private AnimatorSet giftAnimatorSet;
    private GuardItemEntity guardInfoItem;
    private ImageView ivAvatar;
    private View ivCloseGame;
    private ImageView ivFollow;
    private ImageView ivGiftImg;
    private ImageView ivLuckGiftIcon;
    private View ivYearSkinCloud;
    private View ivYearSkinCrane;
    private String linkNoticeContent;
    private LiveAdBannerView liveAdBannerView;
    private LiveGamePrizeView liveGamePrizeView;
    private int liveType;
    private View llNoticeBg;
    private AnimatorSet luckAnimatorSet;
    private Context mContext;
    private RecyclerView mRvUserAvatar;
    private UserAvatarListAdapter mUserAvatarListAdapter;
    private NobilityOpenTopNoticeView nobilityOpenTopNoticeView;
    private OnLivePusherInfoCallback onLivePusherInfoCallback;
    private OnlineUserHeadView onlineUserHeadView;
    private Guide payLiveGuide;
    private RelativeLayout rlCharmNoticeRoot;
    private RelativeLayout rlGameNoticeRoot;
    private RelativeLayout rlGiftNoticeRoot;
    private RelativeLayout rlLuckNoticeRoot;
    private RelativeLayout rlNobilityOpenNoticeContent;
    private RelativeLayout rlPkAssistKingBg;
    private RelativeLayout rlRecommendHotNoticeContent;
    private RelativeLayout rlSysNoticeContentBg;
    private RelativeLayout rlSysNoticeRoot;
    private RelativeLayout rlTrumpetNoticeContent;
    private SwipeAnimationController swipeAnimationController;
    private AnimatorSet sysAnimatorSet;
    private TextView tvAnchorOpenNoticeContent;
    private TextView tvChargeType;
    private TextView tvCharmNoticeContent;
    private TextView tvGold;
    private TextView tvLuckGiftTip;
    private TextView tvName;
    private TextView tvNotice;
    private TextView tvPersonalNum;
    private TextView tvPkAssistKing;
    private TextView tvRecommendHotTips;
    private TextView tvSysNoticeContent;
    private TextView tvTopNotice;
    private TextView tvTrumpetNotice;
    private TextView tvVipCount;
    private VipDialog vipDialog;
    private long anchorContribution = 0;
    private long vipCount = 0;
    private String animPropertyName = "translationX";

    private long formatAnimatorSetDuration(long j) {
        long j2 = j - 3000;
        if (j2 < 0) {
            return 6000L;
        }
        return j2;
    }

    private long formatAnimatorSetDuration(long j, long j2) {
        long j3 = j - j2;
        if (j3 < 0) {
            return 6000L;
        }
        return j3;
    }

    public LivePusherInfoView(Context context, @AbstractC0209ag AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mContext = context;
        initView();
    }

    private void initView() {
        setOrientation(1);
        inflate(this.mContext, C14375R.C14379layout.fq_include_live_pusher_info, this);
        this.tvName = (TextView) findViewById(C14375R.C14378id.tv_name);
        this.tvPersonalNum = (TextView) findViewById(C14375R.C14378id.tv_member);
        this.ivAvatar = (ImageView) findViewById(C14375R.C14378id.iv_avatar);
        this.ivFollow = (ImageView) findViewById(C14375R.C14378id.iv_follow);
        this.tvGold = (TextView) findViewById(C14375R.C14378id.tv_money);
        this.tvTopNotice = (TextView) findViewById(C14375R.C14378id.tv_top_notice);
        this.tvChargeType = (TextView) findViewById(C14375R.C14378id.tv_charge_type);
        this.tvCharmNoticeContent = (TextView) findViewById(C14375R.C14378id.tv_top_charm_notice);
        this.tvAnchorOpenNoticeContent = (TextView) findViewById(C14375R.C14378id.tv_anchor_open_notice);
        this.mRvUserAvatar = (RecyclerView) findViewById(C14375R.C14378id.recycle_user_avatar);
        this.ivGiftImg = (ImageView) findViewById(C14375R.C14378id.iv_gift_img);
        this.rlGiftNoticeRoot = (RelativeLayout) findViewById(C14375R.C14378id.rl_top_notice_bg);
        this.rlCharmNoticeRoot = (RelativeLayout) findViewById(C14375R.C14378id.rl_top_charm_bg);
        this.rlTrumpetNoticeContent = (RelativeLayout) findViewById(C14375R.C14378id.rl_trumpet_notice_bg);
        this.rlNobilityOpenNoticeContent = (RelativeLayout) findViewById(C14375R.C14378id.rl_nobility_open_notice_bg);
        this.rlRecommendHotNoticeContent = (RelativeLayout) findViewById(C14375R.C14378id.rl_recommend_hot_notice_bg);
        this.liveAdBannerView = (LiveAdBannerView) findViewById(C14375R.C14378id.live_banner_view);
        this.tvSysNoticeContent = (TextView) findViewById(C14375R.C14378id.tv_sys_notice);
        this.tvTrumpetNotice = (TextView) findViewById(C14375R.C14378id.tv_nobility_trumpet);
        this.rlSysNoticeRoot = (RelativeLayout) findViewById(C14375R.C14378id.rl_sys_notice_bg);
        this.tvVipCount = (TextView) findViewById(C14375R.C14378id.tv_vip_count);
        this.tvRecommendHotTips = (TextView) findViewById(C14375R.C14378id.tv_recommend_hot_tips);
        this.nobilityOpenTopNoticeView = (NobilityOpenTopNoticeView) findViewById(C14375R.C14378id.nobility_open_notice_view);
        this.ivLuckGiftIcon = (ImageView) findViewById(C14375R.C14378id.iv_luck_gift_icon);
        this.tvLuckGiftTip = (TextView) findViewById(C14375R.C14378id.tv_luck_tips);
        this.rlLuckNoticeRoot = (RelativeLayout) findViewById(C14375R.C14378id.rl_luck_notice_bg);
        this.rlGameNoticeRoot = (RelativeLayout) findViewById(C14375R.C14378id.rl_game_notice_bg);
        this.liveGamePrizeView = (LiveGamePrizeView) findViewById(C14375R.C14378id.game_prize_view);
        this.ivCloseGame = this.liveGamePrizeView.findViewById(C14375R.C14378id.iv_game_close);
        this.rlPkAssistKingBg = (RelativeLayout) findViewById(C14375R.C14378id.rl_pk_assist_king_bg);
        this.tvPkAssistKing = (TextView) findViewById(C14375R.C14378id.tv_pk_assist_king);
        this.llNoticeBg = findViewById(C14375R.C14378id.ll_notice_bg);
        this.tvNotice = (TextView) findViewById(C14375R.C14378id.tv_notice);
        this.rlSysNoticeContentBg = (RelativeLayout) findViewById(C14375R.C14378id.rl_sys_notice_text_bg);
        this.ivYearSkinCrane = findViewById(C14375R.C14378id.iv_year_skin_crane);
        this.ivYearSkinCloud = findViewById(C14375R.C14378id.iv_year_skin_cloud);
        this.onlineUserHeadView = new OnlineUserHeadView(this.mContext);
        initDanmakuContext();
        initUserAvatarListAdapter();
        initListener();
        if (AppUtils.isEnableNewYearSkin()) {
            this.tvSysNoticeContent.setBackgroundResource(C14375R.C14377drawable.fq_shape_live_sys_notice_bg_year_skin);
            this.ivYearSkinCrane.setVisibility(0);
            this.ivYearSkinCloud.setVisibility(0);
            return;
        }
        this.tvSysNoticeContent.setBackgroundResource(C14375R.C14377drawable.fq_shape_live_sys_notice_bg);
        this.ivYearSkinCrane.setVisibility(8);
        this.ivYearSkinCloud.setVisibility(8);
    }

    private Guide generateGuideView(Component component, GuideBuilder.OnVisibilityChangedListener onVisibilityChangedListener) {
        return new GuideBuilder().setTargetView(this.tvChargeType).addComponent(component).setHighlightBitmap(BitmapFactory.decodeResource(getResources(), C14375R.C14377drawable.fq_ic_guide_frame)).setHighTargetGraphStyle(2).setAlpha(150).setOnVisibilityChangedListener(onVisibilityChangedListener).createGuide();
    }

    public void showGuidePaidLive(Activity activity) {
        generateGuideView(new GuidePaidLiveComponent(), new GuideBuilder.OnVisibilityChangedListener() { // from class: com.tomatolive.library.ui.view.custom.LivePusherInfoView.1
            @Override // com.tomatolive.library.p400ui.view.widget.guideview.GuideBuilder.OnVisibilityChangedListener
            public void onShown() {
            }

            @Override // com.tomatolive.library.p400ui.view.widget.guideview.GuideBuilder.OnVisibilityChangedListener
            public void onDismiss() {
                SysConfigInfoManager.getInstance().setEnablePaidLiveGuide(false);
            }
        }).show(activity);
    }

    public void showGuideRating(Activity activity) {
        this.payLiveGuide = generateGuideView(new GuideRatingComponent(), new GuideBuilder.OnVisibilityChangedListener() { // from class: com.tomatolive.library.ui.view.custom.LivePusherInfoView.2
            @Override // com.tomatolive.library.p400ui.view.widget.guideview.GuideBuilder.OnVisibilityChangedListener
            public void onShown() {
            }

            @Override // com.tomatolive.library.p400ui.view.widget.guideview.GuideBuilder.OnVisibilityChangedListener
            public void onDismiss() {
                SysConfigInfoManager.getInstance().setEnableRatingGuide(false);
            }
        });
        this.payLiveGuide.show(activity);
    }

    public void clearLiveGuide() {
        Guide guide = this.payLiveGuide;
        if (guide != null) {
            guide.clear();
        }
    }

    private void initListener() {
        RxViewUtils.getInstance().throttleFirst(this.tvGold, 500, new RxViewUtils.RxViewAction() { // from class: com.tomatolive.library.ui.view.custom.LivePusherInfoView.3
            @Override // com.tomatolive.library.utils.RxViewUtils.RxViewAction
            public void action(Object obj) {
                if (LivePusherInfoView.this.fragmentManager != null) {
                    LivePusherInfoView livePusherInfoView = LivePusherInfoView.this;
                    livePusherInfoView.dedicateTopDialog = DedicateTopDialog.newInstance(livePusherInfoView.liveType, LivePusherInfoView.this.anchorInfoItem, LivePusherInfoView.this.onLivePusherInfoCallback);
                    LivePusherInfoView.this.dedicateTopDialog.show(LivePusherInfoView.this.fragmentManager);
                }
            }
        });
        RxViewUtils.getInstance().throttleFirst(this.onlineUserHeadView, 500, new RxViewUtils.RxViewAction() { // from class: com.tomatolive.library.ui.view.custom.-$$Lambda$LivePusherInfoView$UQm2ZhkON98h1mp9p4aG5IqPd2c
            @Override // com.tomatolive.library.utils.RxViewUtils.RxViewAction
            public final void action(Object obj) {
                LivePusherInfoView.this.lambda$initListener$0$LivePusherInfoView(obj);
            }
        });
        RxViewUtils.getInstance().throttleFirst(findViewById(C14375R.C14378id.rl_vip_number), 500, new RxViewUtils.RxViewAction() { // from class: com.tomatolive.library.ui.view.custom.-$$Lambda$LivePusherInfoView$HV7m7JdpuGmUmQVpE8xle4PPaPc
            @Override // com.tomatolive.library.utils.RxViewUtils.RxViewAction
            public final void action(Object obj) {
                LivePusherInfoView.this.lambda$initListener$1$LivePusherInfoView(obj);
            }
        });
        RxViewUtils.getInstance().throttleFirst(this.ivAvatar, 500, new RxViewUtils.RxViewAction() { // from class: com.tomatolive.library.ui.view.custom.-$$Lambda$LivePusherInfoView$kx_tpBuxz8paQa64OvV3HFcUgJs
            @Override // com.tomatolive.library.utils.RxViewUtils.RxViewAction
            public final void action(Object obj) {
                LivePusherInfoView.this.lambda$initListener$2$LivePusherInfoView(obj);
            }
        });
        RxViewUtils.getInstance().throttleFirst(this.rlGiftNoticeRoot, 500, new RxViewUtils.RxViewAction() { // from class: com.tomatolive.library.ui.view.custom.-$$Lambda$LivePusherInfoView$9sL_GdTRtfGmXIraWjzEXC4UT6Y
            @Override // com.tomatolive.library.utils.RxViewUtils.RxViewAction
            public final void action(Object obj) {
                LivePusherInfoView.this.lambda$initListener$3$LivePusherInfoView(obj);
            }
        });
        RxViewUtils.getInstance().throttleFirst(this.rlCharmNoticeRoot, 500, new RxViewUtils.RxViewAction() { // from class: com.tomatolive.library.ui.view.custom.-$$Lambda$LivePusherInfoView$wqblwquAKHFo_cjbT1ZLVWXY_90
            @Override // com.tomatolive.library.utils.RxViewUtils.RxViewAction
            public final void action(Object obj) {
                LivePusherInfoView.this.lambda$initListener$4$LivePusherInfoView(obj);
            }
        });
        RxViewUtils.getInstance().throttleFirst(this.rlSysNoticeRoot, 500, new RxViewUtils.RxViewAction() { // from class: com.tomatolive.library.ui.view.custom.-$$Lambda$LivePusherInfoView$-QNDOvYWkiwAWSj-hg5JitvsJW8
            @Override // com.tomatolive.library.utils.RxViewUtils.RxViewAction
            public final void action(Object obj) {
                LivePusherInfoView.this.lambda$initListener$5$LivePusherInfoView(obj);
            }
        });
        RxViewUtils.getInstance().throttleFirst(this.rlLuckNoticeRoot, 500, new RxViewUtils.RxViewAction() { // from class: com.tomatolive.library.ui.view.custom.-$$Lambda$LivePusherInfoView$6RSIDC6egCikp9_phwG50Khce8g
            @Override // com.tomatolive.library.utils.RxViewUtils.RxViewAction
            public final void action(Object obj) {
                LivePusherInfoView.this.lambda$initListener$6$LivePusherInfoView(obj);
            }
        });
        RxViewUtils.getInstance().throttleFirst(this.rlGameNoticeRoot, 500, new RxViewUtils.RxViewAction() { // from class: com.tomatolive.library.ui.view.custom.-$$Lambda$LivePusherInfoView$huLw4JSrHKn2cYbvX8mbhgBBGc0
            @Override // com.tomatolive.library.utils.RxViewUtils.RxViewAction
            public final void action(Object obj) {
                LivePusherInfoView.this.lambda$initListener$7$LivePusherInfoView(obj);
            }
        });
        RxViewUtils.getInstance().throttleFirst(this.ivCloseGame, 500, new RxViewUtils.RxViewAction() { // from class: com.tomatolive.library.ui.view.custom.-$$Lambda$LivePusherInfoView$8Ow-c6OoSm55SpDQUQgVH4f-5Ew
            @Override // com.tomatolive.library.utils.RxViewUtils.RxViewAction
            public final void action(Object obj) {
                LivePusherInfoView.this.lambda$initListener$8$LivePusherInfoView(obj);
            }
        });
        RxViewUtils.getInstance().throttleFirst(this.ivFollow, 500, new RxViewUtils.RxViewAction() { // from class: com.tomatolive.library.ui.view.custom.-$$Lambda$LivePusherInfoView$FBOmQUNQyumXt_VCNHWzU2uLkcE
            @Override // com.tomatolive.library.utils.RxViewUtils.RxViewAction
            public final void action(Object obj) {
                LivePusherInfoView.this.lambda$initListener$9$LivePusherInfoView(obj);
            }
        });
        RxViewUtils.getInstance().throttleFirst(this.tvChargeType, 500, new RxViewUtils.RxViewAction() { // from class: com.tomatolive.library.ui.view.custom.-$$Lambda$LivePusherInfoView$4SljC1_T9tfJ6x18eef6WrX31BQ
            @Override // com.tomatolive.library.utils.RxViewUtils.RxViewAction
            public final void action(Object obj) {
                LivePusherInfoView.this.lambda$initListener$10$LivePusherInfoView(obj);
            }
        });
        this.liveAdBannerView.setOnAdBannerClickListener(new OnLiveAdBannerClickListener() { // from class: com.tomatolive.library.ui.view.custom.LivePusherInfoView.4
            @Override // com.tomatolive.library.p400ui.interfaces.OnLiveAdBannerClickListener
            public void onYYLinkWindowClickListener(YYLinkApplyEntity yYLinkApplyEntity) {
            }

            @Override // com.tomatolive.library.p400ui.interfaces.OnLiveAdBannerClickListener
            public void onAdBannerClickListener(BannerEntity bannerEntity) {
                if (LivePusherInfoView.this.onLivePusherInfoCallback != null) {
                    LivePusherInfoView.this.onLivePusherInfoCallback.onClickAdBannerListener(bannerEntity);
                }
            }
        });
        RxViewUtils.getInstance().throttleFirst(this.tvNotice, 500, new RxViewUtils.RxViewAction() { // from class: com.tomatolive.library.ui.view.custom.-$$Lambda$LivePusherInfoView$NtoX4Gi3szwAWzvoB-S6brDAcGI
            @Override // com.tomatolive.library.utils.RxViewUtils.RxViewAction
            public final void action(Object obj) {
                LivePusherInfoView.this.lambda$initListener$11$LivePusherInfoView(obj);
            }
        });
    }

    public /* synthetic */ void lambda$initListener$0$LivePusherInfoView(Object obj) {
        OnLivePusherInfoCallback onLivePusherInfoCallback = this.onLivePusherInfoCallback;
        if (onLivePusherInfoCallback != null) {
            onLivePusherInfoCallback.onClickGuardListener(this.guardInfoItem);
        }
    }

    public /* synthetic */ void lambda$initListener$1$LivePusherInfoView(Object obj) {
        this.vipDialog = VipDialog.newInstance(this.anchorInfoItem, this.vipCount, this.liveType, this.onLivePusherInfoCallback);
        this.vipDialog.show(this.fragmentManager);
    }

    public /* synthetic */ void lambda$initListener$2$LivePusherInfoView(Object obj) {
        OnLivePusherInfoCallback onLivePusherInfoCallback = this.onLivePusherInfoCallback;
        if (onLivePusherInfoCallback != null) {
            onLivePusherInfoCallback.onClickAnchorAvatarListener(this.ivAvatar);
        }
    }

    public /* synthetic */ void lambda$initListener$3$LivePusherInfoView(Object obj) {
        OnLivePusherInfoCallback onLivePusherInfoCallback = this.onLivePusherInfoCallback;
        if (onLivePusherInfoCallback != null) {
            onLivePusherInfoCallback.onClickGiftNoticeListener(this.rlGiftNoticeRoot);
        }
    }

    public /* synthetic */ void lambda$initListener$4$LivePusherInfoView(Object obj) {
        OnLivePusherInfoCallback onLivePusherInfoCallback = this.onLivePusherInfoCallback;
        if (onLivePusherInfoCallback != null) {
            onLivePusherInfoCallback.onClickAnchorInfoNoticeListener(this.rlCharmNoticeRoot);
        }
    }

    public /* synthetic */ void lambda$initListener$5$LivePusherInfoView(Object obj) {
        OnLivePusherInfoCallback onLivePusherInfoCallback = this.onLivePusherInfoCallback;
        if (onLivePusherInfoCallback != null) {
            onLivePusherInfoCallback.onClickSysNoticeListener(this.rlSysNoticeRoot);
        }
    }

    public /* synthetic */ void lambda$initListener$6$LivePusherInfoView(Object obj) {
        OnLivePusherInfoCallback onLivePusherInfoCallback = this.onLivePusherInfoCallback;
        if (onLivePusherInfoCallback != null) {
            onLivePusherInfoCallback.onClickLuckNoticeListener(this.rlLuckNoticeRoot);
        }
    }

    public /* synthetic */ void lambda$initListener$7$LivePusherInfoView(Object obj) {
        OnLivePusherInfoCallback onLivePusherInfoCallback = this.onLivePusherInfoCallback;
        if (onLivePusherInfoCallback != null) {
            onLivePusherInfoCallback.onClickGameNoticeListener(this.rlGameNoticeRoot);
        }
    }

    public /* synthetic */ void lambda$initListener$8$LivePusherInfoView(Object obj) {
        this.liveGamePrizeView.setVisibility(4);
        C3639ar.m59096a().m59083a(ConstantUtils.NOTICE_GAME_KEY, false);
    }

    public /* synthetic */ void lambda$initListener$9$LivePusherInfoView(Object obj) {
        OnLivePusherInfoCallback onLivePusherInfoCallback = this.onLivePusherInfoCallback;
        if (onLivePusherInfoCallback != null) {
            onLivePusherInfoCallback.onFollowAnchorListener(this.ivFollow);
        }
    }

    public /* synthetic */ void lambda$initListener$10$LivePusherInfoView(Object obj) {
        OnLivePusherInfoCallback onLivePusherInfoCallback = this.onLivePusherInfoCallback;
        if (onLivePusherInfoCallback != null) {
            onLivePusherInfoCallback.onClickAudienceListener(this.tvChargeType);
        }
    }

    public /* synthetic */ void lambda$initListener$11$LivePusherInfoView(Object obj) {
        OnLivePusherInfoCallback onLivePusherInfoCallback = this.onLivePusherInfoCallback;
        if (onLivePusherInfoCallback != null) {
            onLivePusherInfoCallback.onClickNoticeListener(this.tvNotice);
        }
    }

    private void initUserAvatarListAdapter() {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.mContext);
        linearLayoutManager.setOrientation(0);
        this.mUserAvatarListAdapter = new UserAvatarListAdapter(C14375R.C14379layout.fq_recycle_item_user_avatar);
        this.mRvUserAvatar.setAdapter(this.mUserAvatarListAdapter);
        this.mRvUserAvatar.setLayoutManager(linearLayoutManager);
        this.mUserAvatarListAdapter.bindToRecyclerView(this.mRvUserAvatar);
        if (AppUtils.isEnableGuard()) {
            this.mUserAvatarListAdapter.addHeaderView(this.onlineUserHeadView, -1, 0);
        }
        this.mUserAvatarListAdapter.setHeaderAndEmpty(true);
        this.mUserAvatarListAdapter.setOnItemClickListener(new UserAvatarListAdapter.UserListClickListener() { // from class: com.tomatolive.library.ui.view.custom.-$$Lambda$LivePusherInfoView$oVhab4Eysn7uuMTrMpbRg7d2GLU
            @Override // com.tomatolive.library.p400ui.adapter.UserAvatarListAdapter.UserListClickListener
            public final void onUserClick(UserEntity userEntity) {
                LivePusherInfoView.this.lambda$initUserAvatarListAdapter$12$LivePusherInfoView(userEntity);
            }
        });
    }

    public /* synthetic */ void lambda$initUserAvatarListAdapter$12$LivePusherInfoView(UserEntity userEntity) {
        OnLivePusherInfoCallback onLivePusherInfoCallback = this.onLivePusherInfoCallback;
        if (onLivePusherInfoCallback != null) {
            onLivePusherInfoCallback.onClickUserAvatarListener(userEntity);
        }
    }

    public void dismissDedicateTopDialog() {
        DedicateTopDialog dedicateTopDialog = this.dedicateTopDialog;
        if (dedicateTopDialog != null && dedicateTopDialog.isAdded()) {
            this.dedicateTopDialog.dismiss();
        }
        VipDialog vipDialog = this.vipDialog;
        if (vipDialog != null && vipDialog.isAdded()) {
            this.vipDialog.dismiss();
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    public void initLivePusherInfoCallback(int i, FragmentManager fragmentManager, OnLivePusherInfoCallback onLivePusherInfoCallback) {
        this.liveType = i;
        this.fragmentManager = fragmentManager;
        this.ivFollow.setVisibility(AppUtils.isAudienceLiveType(this.liveType) ? 0 : 8);
        this.onLivePusherInfoCallback = onLivePusherInfoCallback;
    }

    public void initData(LiveItemEntity liveItemEntity, AnchorEntity anchorEntity, GuardItemEntity guardItemEntity) {
        if (liveItemEntity == null) {
            this.tvGold.setText(this.mContext.getString(C14375R.string.fq_top_contribution));
            return;
        }
        this.guardInfoItem = guardItemEntity;
        this.anchorInfoItem = anchorEntity;
        this.anchorContribution = NumberUtils.string2long(liveItemEntity.anchorContribution);
        this.guardInfoItem.anchorId = anchorEntity.userId;
        this.guardInfoItem.anchorGuardCount = liveItemEntity.anchorGuardCount;
        this.onlineUserHeadView.updateGuardCount(liveItemEntity.anchorGuardCount);
        GlideUtils.loadAvatar(this.mContext, this.ivAvatar, anchorEntity.avatar);
        this.tvName.setText(StringUtils.formatStrLen(anchorEntity.nickname, 6));
        updateVipCount(NumberUtils.string2long(liveItemEntity.vipCount));
        long j = this.anchorContribution;
        if (j == -1) {
            this.tvGold.setText(this.mContext.getString(C14375R.string.fq_top_contribution));
            return;
        }
        if (j < 0) {
            this.anchorContribution = 0L;
        }
        this.tvGold.setText(NumberUtils.formatThreeNumStr(this.anchorContribution));
    }

    public void setLivePopularityCount(long j) {
        this.tvPersonalNum.setText(AppUtils.formatLivePopularityCount(j));
    }

    public void updateVipCount(long j) {
        this.vipCount = j;
        this.tvVipCount.setText(AppUtils.formatLiveVipCount(this.vipCount));
    }

    public void setAnchorContribution(String str) {
        long j = this.anchorContribution;
        if (j == -1) {
            this.tvGold.setText(this.mContext.getString(C14375R.string.fq_top_contribution));
            return;
        }
        this.anchorContribution = j + NumberUtils.string2long(str);
        if (this.anchorContribution < 0) {
            this.anchorContribution = 0L;
        }
        this.tvGold.setText(NumberUtils.formatThreeNumStr(this.anchorContribution));
    }

    public void setGiftAnimListener(Animator.AnimatorListener animatorListener) {
        if (animatorListener != null) {
            int a = C3640as.m59061a();
            this.giftAnimatorSet = new AnimatorSet();
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.rlGiftNoticeRoot, this.animPropertyName, a, 0.0f);
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.rlGiftNoticeRoot, this.animPropertyName, 0.0f, -a);
            ofFloat2.setStartDelay(3000L);
            this.giftAnimatorSet.play(ofFloat).before(ofFloat2);
            this.giftAnimatorSet.addListener(animatorListener);
        }
    }

    public void setCharmAnimListener(Animator.AnimatorListener animatorListener) {
        if (animatorListener != null) {
            int a = C3640as.m59061a();
            this.charmAnimatorSet = new AnimatorSet();
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.rlCharmNoticeRoot, this.animPropertyName, a, 0.0f);
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.rlCharmNoticeRoot, this.animPropertyName, 0.0f, -a);
            ofFloat2.setStartDelay(3000L);
            this.charmAnimatorSet.play(ofFloat).before(ofFloat2);
            this.charmAnimatorSet.addListener(animatorListener);
        }
    }

    public void setSysNoticeAnimListener(Animator.AnimatorListener animatorListener) {
        if (animatorListener != null) {
            int a = C3640as.m59061a();
            this.sysAnimatorSet = new AnimatorSet();
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.rlSysNoticeRoot, this.animPropertyName, a, 0.0f);
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.rlSysNoticeRoot, this.animPropertyName, 0.0f, -a);
            ofFloat2.setStartDelay(3000L);
            this.sysAnimatorSet.play(ofFloat).before(ofFloat2);
            this.sysAnimatorSet.addListener(animatorListener);
        }
    }

    public void setLuckNoticeAnimListener(Animator.AnimatorListener animatorListener) {
        if (animatorListener != null) {
            int a = C3640as.m59061a();
            this.luckAnimatorSet = new AnimatorSet();
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.rlLuckNoticeRoot, this.animPropertyName, a, 0.0f);
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.rlLuckNoticeRoot, this.animPropertyName, 0.0f, -a);
            ofFloat2.setStartDelay(3000L);
            this.luckAnimatorSet.play(ofFloat).before(ofFloat2);
            this.luckAnimatorSet.addListener(animatorListener);
        }
    }

    public void setGameNoticeAnimListener(Animator.AnimatorListener animatorListener) {
        if (animatorListener != null) {
            int a = C3640as.m59061a();
            this.gameAnimatorSet = new AnimatorSet();
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.rlGameNoticeRoot, this.animPropertyName, a, 0.0f);
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.rlGameNoticeRoot, this.animPropertyName, 0.0f, -a);
            ofFloat2.setStartDelay(C6240h.f19327a);
            this.gameAnimatorSet.play(ofFloat).before(ofFloat2);
            this.gameAnimatorSet.addListener(animatorListener);
        }
    }

    public void setGiftNoticeAnim(String str, String str2, String str3, String str4, String str5, long j) {
        this.rlGiftNoticeRoot.setVisibility(0);
        this.tvTopNotice.setText(Html.fromHtml(this.mContext.getString(C14375R.string.fq_text_live_gift_notice_tips, AppUtils.formatUserNickNameByNotice(str), AppUtils.formatUserNickNameByNotice(str2), str3, str4)));
        String giftItemImgUrl = GiftDownLoadManager.getInstance().getGiftItemImgUrl(str5);
        if (!TextUtils.isEmpty(giftItemImgUrl)) {
            GlideUtils.loadImage(this.mContext, this.ivGiftImg, giftItemImgUrl);
        }
        AnimatorSet animatorSet = this.giftAnimatorSet;
        if (animatorSet != null) {
            animatorSet.setDuration(formatAnimatorSetDuration(j));
            this.giftAnimatorSet.start();
        }
    }

    public void setCharmNoticeAnim(String str, String str2, long j) {
        this.rlCharmNoticeRoot.setVisibility(0);
        this.tvAnchorOpenNoticeContent.setVisibility(8);
        this.tvCharmNoticeContent.setVisibility(0);
        this.tvCharmNoticeContent.setText(Html.fromHtml(this.mContext.getString(C14375R.string.fq_text_top_charm_up, AppUtils.formatUserNickNameByNotice(str), str2)));
        AnimatorSet animatorSet = this.charmAnimatorSet;
        if (animatorSet != null) {
            animatorSet.setDuration(formatAnimatorSetDuration(j));
            this.charmAnimatorSet.start();
        }
    }

    public void setAnchorOpenNoticeAnim(SocketMessageEvent.ResultData resultData, long j) {
        this.rlCharmNoticeRoot.setVisibility(0);
        this.tvCharmNoticeContent.setVisibility(8);
        this.tvAnchorOpenNoticeContent.setVisibility(0);
        String formatUserNickNameByNotice = AppUtils.formatUserNickNameByNotice(resultData.anchorName);
        String string = this.mContext.getString(C14375R.string.fq_achieve_anchor_open_notice, formatUserNickNameByNotice);
        if (!TextUtils.isEmpty(resultData.content) && resultData.content.contains("${}$")) {
            string = resultData.content.replace("${}$", formatUserNickNameByNotice);
        }
        this.tvAnchorOpenNoticeContent.setText(Html.fromHtml(string));
        AnimatorSet animatorSet = this.charmAnimatorSet;
        if (animatorSet != null) {
            animatorSet.setDuration(formatAnimatorSetDuration(j));
            this.charmAnimatorSet.start();
        }
    }

    public void setSysNoticeAnim(String str, long j) {
        this.rlSysNoticeRoot.setVisibility(0);
        this.rlSysNoticeContentBg.setVisibility(0);
        this.rlTrumpetNoticeContent.setVisibility(8);
        this.rlNobilityOpenNoticeContent.setVisibility(8);
        this.rlRecommendHotNoticeContent.setVisibility(8);
        this.tvSysNoticeContent.setText(str);
        AnimatorSet animatorSet = this.sysAnimatorSet;
        if (animatorSet != null) {
            animatorSet.setDuration(formatAnimatorSetDuration(j));
            this.sysAnimatorSet.start();
        }
    }

    public void setSysNobilityTrumpetAnim(SocketMessageEvent.ResultData resultData, long j) {
        this.rlSysNoticeRoot.setVisibility(0);
        this.rlTrumpetNoticeContent.setVisibility(0);
        this.rlSysNoticeContentBg.setVisibility(8);
        this.rlNobilityOpenNoticeContent.setVisibility(8);
        this.rlRecommendHotNoticeContent.setVisibility(8);
        this.tvTrumpetNotice.setText(Html.fromHtml(this.mContext.getString(C14375R.string.fq_text_live_trumpet_notice_tips, AppUtils.formatUserNickNameByNotice(resultData.userName), resultData.content, AppUtils.formatUserNickNameByNotice(resultData.anchorName))));
        AnimatorSet animatorSet = this.sysAnimatorSet;
        if (animatorSet != null) {
            animatorSet.setDuration(formatAnimatorSetDuration(j));
            this.sysAnimatorSet.start();
        }
    }

    public void setSysNobilityOpenAnim(SocketMessageEvent.ResultData resultData, String str, long j) {
        this.rlSysNoticeRoot.setVisibility(0);
        this.rlNobilityOpenNoticeContent.setVisibility(0);
        this.rlSysNoticeContentBg.setVisibility(8);
        this.rlTrumpetNoticeContent.setVisibility(8);
        this.rlRecommendHotNoticeContent.setVisibility(8);
        this.nobilityOpenTopNoticeView.initData(resultData, str);
        AnimatorSet animatorSet = this.sysAnimatorSet;
        if (animatorSet != null) {
            animatorSet.setDuration(formatAnimatorSetDuration(j));
            this.sysAnimatorSet.start();
        }
    }

    public void setSysNobilityRecommendHotAnim(SocketMessageEvent.ResultData resultData, long j) {
        this.rlSysNoticeRoot.setVisibility(0);
        this.rlRecommendHotNoticeContent.setVisibility(0);
        this.rlTrumpetNoticeContent.setVisibility(8);
        this.rlSysNoticeContentBg.setVisibility(8);
        this.rlNobilityOpenNoticeContent.setVisibility(8);
        String formatUserNickName = AppUtils.formatUserNickName(resultData.fromUserName);
        String formatUserNickName2 = AppUtils.formatUserNickName(resultData.targetUserName);
        if (resultData.isAnonymousRecommendBoolean()) {
            this.tvRecommendHotTips.setText(Html.fromHtml(this.mContext.getString(C14375R.string.fq_text_nobility_recommend_hot_tips, formatUserNickName2)));
        } else {
            this.tvRecommendHotTips.setText(Html.fromHtml(this.mContext.getString(C14375R.string.fq_text_nobility_recommend_hot_tips_2, formatUserNickName, formatUserNickName2)));
        }
        AnimatorSet animatorSet = this.sysAnimatorSet;
        if (animatorSet != null) {
            animatorSet.setDuration(formatAnimatorSetDuration(j));
            this.sysAnimatorSet.start();
        }
    }

    public void setLuckNoticeAnim(SocketMessageEvent.ResultData resultData, String str, long j) {
        GlideUtils.loadImage(this.mContext, this.ivLuckGiftIcon, resultData.propUrl);
        this.rlLuckNoticeRoot.setVisibility(0);
        this.tvLuckGiftTip.setText(Html.fromHtml(this.mContext.getString(C14375R.string.fq_msg_luck_notice_tips_1, AppUtils.formatUserNickNameByNotice(resultData.userName), resultData.drawWay, resultData.propName, resultData.propCount)));
        AnimatorSet animatorSet = this.luckAnimatorSet;
        if (animatorSet != null) {
            animatorSet.setDuration(formatAnimatorSetDuration(j));
            this.luckAnimatorSet.start();
        }
    }

    public void setGameNoticeAnim(SocketMessageEvent.ResultData resultData, long j) {
        this.rlGameNoticeRoot.setVisibility(0);
        this.rlPkAssistKingBg.setVisibility(4);
        this.liveGamePrizeView.setVisibility(0);
        this.liveGamePrizeView.initData(resultData);
        AnimatorSet animatorSet = this.gameAnimatorSet;
        if (animatorSet != null) {
            animatorSet.setDuration(formatAnimatorSetDuration(10000L, C6240h.f19327a));
            this.gameAnimatorSet.start();
        }
    }

    public void setPkAssistNoticeAnim(SocketMessageEvent.ResultData resultData, long j) {
        this.rlGameNoticeRoot.setVisibility(0);
        this.rlPkAssistKingBg.setVisibility(0);
        this.liveGamePrizeView.setVisibility(4);
        this.tvPkAssistKing.setText(Html.fromHtml(this.mContext.getString(C14375R.string.fq_pk_assist_king_tips, AppUtils.formatUserNickNameByNotice(resultData.userName), resultData.f48999fp)));
        AnimatorSet animatorSet = this.gameAnimatorSet;
        if (animatorSet != null) {
            animatorSet.setDuration(formatAnimatorSetDuration(10000L, C6240h.f19327a));
            this.gameAnimatorSet.start();
        }
    }

    public void setAdBannerViewVisibility(int i) {
        this.liveAdBannerView.setVisibility(i);
    }

    public void setChargeTypeTips(boolean z, String str) {
        long string2long = NumberUtils.string2long(str);
        if (!z || TextUtils.isEmpty(str) || string2long <= 0) {
            this.tvChargeType.setVisibility(4);
            return;
        }
        String string = this.mContext.getString(C14375R.string.fq_pay_ticket_price, AppUtils.formatMoneyUnitStr(this.mContext, str, false));
        this.tvChargeType.setVisibility(0);
        this.tvChargeType.setText(this.mContext.getString(C14375R.string.fq_pay_charge_type_top_tips, string));
        this.tvChargeType.setSelected(true);
    }

    public void setLinkNoticeContent(boolean z, String str) {
        this.linkNoticeContent = str;
        this.llNoticeBg.setVisibility(z ? 0 : 4);
        if (TextUtils.isEmpty(str)) {
            this.tvNotice.setText(C14375R.string.fq_yy_room_bulletin);
            return;
        }
        this.tvNotice.setText(str);
        this.tvNotice.setSelected(true);
    }

    public String getLinkNoticeContent() {
        return this.linkNoticeContent;
    }

    public void addUserItem(final UserEntity userEntity) {
        if (NumberUtils.string2int(userEntity.getExpGrade()) >= NumberUtils.string2int(SysConfigInfoManager.getInstance().getOnlineUserLevelFilter())) {
            AbstractC18590z.m15369a(this.mUserAvatarListAdapter.getData()).m15073u(new AbstractC17774h<List<UserEntity>, List<UserEntity>>() { // from class: com.tomatolive.library.ui.view.custom.LivePusherInfoView.6
                public List<UserEntity> apply(List<UserEntity> list) throws Exception {
                    boolean z = true;
                    for (UserEntity userEntity2 : list) {
                        if (TextUtils.equals(userEntity2.getUserId(), userEntity.getUserId())) {
                            z = false;
                        }
                    }
                    if (z) {
                        list.add(userEntity);
                    }
                    Collections.sort(list);
                    return null;
                }
            }).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new SimpleRxObserver<List<UserEntity>>() { // from class: com.tomatolive.library.ui.view.custom.LivePusherInfoView.5
                public void accept(List<UserEntity> list) {
                    LivePusherInfoView.this.mUserAvatarListAdapter.replaceData(list);
                }
            });
        }
    }

    public void sortUserList(final String str, final String str2, final String str3, final int i, final String str4) {
        AbstractC18590z.m15369a(this.mUserAvatarListAdapter.getData()).m15073u(new AbstractC17774h<List<UserEntity>, List<UserEntity>>() { // from class: com.tomatolive.library.ui.view.custom.LivePusherInfoView.8
            public List<UserEntity> apply(List<UserEntity> list) throws Exception {
                Iterator<UserEntity> it2 = list.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    UserEntity next = it2.next();
                    if (TextUtils.equals(next.getUserId(), str)) {
                        if (!TextUtils.isEmpty(str2)) {
                            next.setGuardType(NumberUtils.string2int(str2));
                        }
                        if (!TextUtils.isEmpty(str3)) {
                            next.setExpGrade(str3);
                        }
                        if (!TextUtils.isEmpty(str4)) {
                            next.setRole(str4);
                        }
                        int i2 = i;
                        if (i2 > -1) {
                            next.setNobilityType(i2);
                        }
                    }
                }
                Collections.sort(list);
                return list;
            }
        }).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new SimpleRxObserver<List<UserEntity>>() { // from class: com.tomatolive.library.ui.view.custom.LivePusherInfoView.7
            public void accept(List<UserEntity> list) {
                LivePusherInfoView.this.mUserAvatarListAdapter.replaceData(list);
            }
        });
    }

    public void replaceData(List<UserEntity> list) {
        AbstractC18590z.m15369a(list).m15073u(new AbstractC17774h<List<UserEntity>, List<UserEntity>>() { // from class: com.tomatolive.library.ui.view.custom.LivePusherInfoView.10
            public List<UserEntity> apply(List<UserEntity> list2) throws Exception {
                for (UserEntity userEntity : list2) {
                    if (userEntity != null) {
                        String str = userEntity.openId;
                        String str2 = userEntity.avatar;
                        String str3 = userEntity.name;
                        userEntity.openId = AppUtils.getCurrentOnlineUserXORField(str);
                        userEntity.avatar = AppUtils.getCurrentOnlineUserXORField(str2);
                        userEntity.name = AppUtils.getCurrentOnlineUserXORField(str3);
                    }
                }
                return list2;
            }
        }).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new SimpleRxObserver<List<UserEntity>>() { // from class: com.tomatolive.library.ui.view.custom.LivePusherInfoView.9
            public void accept(List<UserEntity> list2) {
                LivePusherInfoView.this.mUserAvatarListAdapter.replaceData(list2);
            }
        });
    }

    public int getContributionViewTopMarginHeight() {
        int[] iArr = new int[2];
        this.tvGold.getLocationInWindow(iArr);
        return iArr[1] + this.tvGold.getHeight() + C3697q.m58303a(12.0f);
    }

    public void removeUserItemById(String str) {
        this.mUserAvatarListAdapter.removeItemById(str);
    }

    public void initAdBannerImages(String str, String str2, List<BannerEntity> list) {
        this.liveAdBannerView.initAdBannerImages(str, str2, list);
    }

    public void initVerticalAdImage(String str, String str2, List<BannerEntity> list) {
        this.liveAdBannerView.initVerticalAdImage(str, str2, list);
    }

    public void hideGiftNoticeView() {
        this.rlGiftNoticeRoot.setVisibility(8);
    }

    public void hideCharmNoticeView() {
        this.rlCharmNoticeRoot.setVisibility(8);
    }

    public void hideSysNoticeView() {
        this.rlSysNoticeRoot.setVisibility(8);
    }

    public void hideLuckNoticeView() {
        this.rlLuckNoticeRoot.setVisibility(8);
    }

    public void hideGameNoticeView() {
        this.rlGameNoticeRoot.setVisibility(8);
        this.liveGamePrizeView.setVisibility(4);
        this.rlPkAssistKingBg.setVisibility(4);
    }

    public void addDanmuMsg(ChatEntity chatEntity) {
        AbstractC19894d a;
        DanmakuContext danmakuContext = this.danmakuContext;
        if (danmakuContext != null && (a = danmakuContext.f60740t.m8978a(1)) != null && this.danmakuView != null) {
            a.m8921a(chatEntity);
            a.f60898y = (byte) 1;
            a.m8909d(this.danmakuView.getCurrentTime() + 1200);
            a.f60893t = 0;
            this.danmakuView.mo8787a(a);
        }
    }

    public void updateDanMuMarginTop(int i) {
        DanmakuView danmakuView = this.danmakuView;
        if (danmakuView != null) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) danmakuView.getLayoutParams();
            layoutParams.topMargin = i;
            this.danmakuView.setLayoutParams(layoutParams);
        }
    }

    public void setLiveAdBannerViewVisibility(boolean z) {
        this.liveAdBannerView.setVisibility(z ? 0 : 4);
    }

    public void onPause() {
        DanmakuView danmakuView = this.danmakuView;
        if (danmakuView != null && danmakuView.mo8791a()) {
            this.danmakuView.mo8773g();
        }
    }

    public void onResume() {
        DanmakuView danmakuView = this.danmakuView;
        if (danmakuView != null && danmakuView.mo8791a() && this.danmakuView.mo8783b()) {
            this.danmakuView.mo8772h();
        }
    }

    public void onRelease() {
        releaseAnim(this.giftAnimatorSet, this.rlGiftNoticeRoot);
        this.giftAnimatorSet = null;
        releaseAnim(this.charmAnimatorSet, this.rlCharmNoticeRoot);
        this.charmAnimatorSet = null;
        releaseAnim(this.sysAnimatorSet, this.rlSysNoticeRoot);
        this.sysAnimatorSet = null;
        releaseAnim(this.luckAnimatorSet, this.rlLuckNoticeRoot);
        this.luckAnimatorSet = null;
        releaseAnim(this.gameAnimatorSet, this.rlGameNoticeRoot);
        this.gameAnimatorSet = null;
        DanmakuView danmakuView = this.danmakuView;
        if (danmakuView != null) {
            danmakuView.mo8767n();
        }
        UserAvatarListAdapter userAvatarListAdapter = this.mUserAvatarListAdapter;
        if (!(userAvatarListAdapter == null || userAvatarListAdapter.getData() == null)) {
            this.mUserAvatarListAdapter.getData().clear();
            this.mUserAvatarListAdapter.notifyDataSetChanged();
        }
        setLiveAdBannerViewVisibility(true);
        this.llNoticeBg.setVisibility(4);
        updateDanMuMarginTop(C3697q.m58303a(50.0f));
        this.linkNoticeContent = "";
    }

    private void releaseAnim(AnimatorSet animatorSet, RelativeLayout relativeLayout) {
        if (animatorSet != null) {
            animatorSet.cancel();
            animatorSet.removeAllListeners();
            relativeLayout.setVisibility(8);
        }
    }

    public void onDestroy() {
        onRelease();
        DanmakuView danmakuView = this.danmakuView;
        if (danmakuView != null) {
            danmakuView.setCallback(null);
            this.danmakuView.mo8753i();
            this.danmakuView = null;
        }
        if (this.onLivePusherInfoCallback != null) {
            this.onLivePusherInfoCallback = null;
        }
        SwipeAnimationController swipeAnimationController = this.swipeAnimationController;
        if (swipeAnimationController != null) {
            swipeAnimationController.onDestroy();
        }
    }

    public void setFollowed(boolean z) {
        this.ivFollow.setSelected(z);
    }

    public boolean isFollowed() {
        return this.ivFollow.isSelected();
    }

    public void updateOpenGuardInfo(GuardItemEntity guardItemEntity) {
        GuardItemEntity guardItemEntity2;
        if (guardItemEntity != null && (guardItemEntity2 = this.guardInfoItem) != null) {
            guardItemEntity2.userGuardType = guardItemEntity.guardType;
            this.guardInfoItem.userGuardExpireTime = guardItemEntity.endTime;
            if (NumberUtils.string2int(guardItemEntity.guardType) == NumberUtils.string2int("1")) {
                this.guardInfoItem.isOpenWeekGuard = "1";
            }
        }
    }

    public void updateOpenGuardCount(String str) {
        if (this.guardInfoItem != null && !TextUtils.isEmpty(str)) {
            GuardItemEntity guardItemEntity = this.guardInfoItem;
            guardItemEntity.anchorGuardCount = str;
            this.onlineUserHeadView.updateGuardCount(guardItemEntity.anchorGuardCount);
        }
    }

    public void updateUserGradeInfo(String str) {
        GuardItemEntity guardItemEntity = this.guardInfoItem;
        if (guardItemEntity != null) {
            guardItemEntity.expGrade = str;
        }
    }

    private void initDanmakuContext() {
        HashMap hashMap = new HashMap();
        hashMap.put(1, 3);
        HashMap hashMap2 = new HashMap();
        hashMap2.put(1, true);
        hashMap2.put(5, true);
        this.danmakuView = (DanmakuView) findViewById(C14375R.C14378id.sv_danmaku);
        this.danmakuContext = DanmakuContext.m9078a();
        this.danmakuContext.m9037f(true);
        this.danmakuContext.m9033h(false).m9049c(2.2f).m9058b(1.2f).m9066a(new C1508511(), (AbstractC19880b.AbstractC19881a) null).m9071a(hashMap).m9047c(hashMap2);
        this.danmakuView.setCallback(new HandlerC19818c.AbstractC19822a() { // from class: com.tomatolive.library.ui.view.custom.LivePusherInfoView.12
            @Override // master.flame.danmaku.p514a.HandlerC19818c.AbstractC19822a
            public void danmakuShown(AbstractC19894d dVar) {
            }

            @Override // master.flame.danmaku.p514a.HandlerC19818c.AbstractC19822a
            public void drawingFinished() {
            }

            @Override // master.flame.danmaku.p514a.HandlerC19818c.AbstractC19822a
            public void updateTimer(C19896f fVar) {
            }

            @Override // master.flame.danmaku.p514a.HandlerC19818c.AbstractC19822a
            public void prepared() {
                LivePusherInfoView.this.danmakuView.mo8775e();
            }
        });
        this.danmakuView.mo8755a(new AbstractC19840a() { // from class: com.tomatolive.library.ui.view.custom.LivePusherInfoView.13
            @Override // master.flame.danmaku.danmaku.p515a.AbstractC19840a
            protected AbstractC19903m parse() {
                return new C19884e();
            }
        }, this.danmakuContext);
        this.danmakuView.mo8780b(false);
        this.danmakuView.mo8784a(false);
        this.danmakuView.setOnDanmakuClickListener(new AbstractC19833f.AbstractC19834a() { // from class: com.tomatolive.library.ui.view.custom.LivePusherInfoView.14
            @Override // master.flame.danmaku.p514a.AbstractC19833f.AbstractC19834a
            public boolean onDanmakuLongClick(AbstractC19903m mVar) {
                return false;
            }

            @Override // master.flame.danmaku.p514a.AbstractC19833f.AbstractC19834a
            public boolean onViewClick(AbstractC19833f fVar) {
                return false;
            }

            @Override // master.flame.danmaku.p514a.AbstractC19833f.AbstractC19834a
            public boolean onDanmakuClick(AbstractC19903m mVar) {
                if (!(mVar.mo8867d().f60889p instanceof ChatEntity)) {
                    return false;
                }
                ChatEntity chatEntity = (ChatEntity) mVar.mo8867d().f60889p;
                if (LivePusherInfoView.this.onLivePusherInfoCallback == null) {
                    return false;
                }
                LivePusherInfoView.this.onLivePusherInfoCallback.onClickUserAvatarListener(AppUtils.formatUserEntity(chatEntity));
                return false;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tomatolive.library.ui.view.custom.LivePusherInfoView$11 */
    /* loaded from: classes5.dex */
    public class C1508511 extends AbstractC19890k<BaseDanmuViewHolder> {
        C1508511() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // master.flame.danmaku.danmaku.model.android.AbstractC19890k
        public BaseDanmuViewHolder onCreateViewHolder(int i) {
            if (i == 1) {
                LivePusherInfoView livePusherInfoView = LivePusherInfoView.this;
                return new DanmuViewHolder(View.inflate(livePusherInfoView.mContext, C14375R.C14379layout.fq_layout_live_msg_danmu_view, null));
            }
            LivePusherInfoView livePusherInfoView2 = LivePusherInfoView.this;
            return new NobilityDanmuViewHolder(View.inflate(livePusherInfoView2.mContext, C14375R.C14379layout.fq_layout_live_msg_danmu_nobitity_view, null));
        }

        @Override // master.flame.danmaku.danmaku.model.android.AbstractC19890k
        public int getItemViewType(int i, AbstractC19894d dVar) {
            if (dVar == null) {
                return super.getItemViewType(i, dVar);
            }
            Object obj = dVar.f60889p;
            if (obj == null) {
                return super.getItemViewType(i, dVar);
            }
            if (obj instanceof ChatEntity) {
                return ((ChatEntity) obj).getDanmuType();
            }
            return super.getItemViewType(i, dVar);
        }

        public void onBindViewHolder(int i, BaseDanmuViewHolder baseDanmuViewHolder, AbstractC19894d dVar, C19878a.C19879a aVar, TextPaint textPaint) {
            Object obj;
            if (dVar != null && (obj = dVar.f60889p) != null && (obj instanceof ChatEntity)) {
                final ChatEntity chatEntity = (ChatEntity) obj;
                if (baseDanmuViewHolder instanceof DanmuViewHolder) {
                    final DanmuViewHolder danmuViewHolder = (DanmuViewHolder) baseDanmuViewHolder;
                    danmuViewHolder.tvContent.setText(chatEntity.getMsgText());
                    danmuViewHolder.tvContent.setBackground(ContextCompat.getDrawable(LivePusherInfoView.this.mContext, chatEntity.getGuardType() == NumberUtils.string2int("3") ? C14375R.C14377drawable.fq_shape_danmu_guard_year_text_bg : C14375R.C14377drawable.fq_shape_danmu_guard_month_text_bg));
                    danmuViewHolder.ivAvatarBg.setImageResource(chatEntity.getGuardType() == NumberUtils.string2int("3") ? C14375R.C14377drawable.fq_ic_guard_year_avatar_bg : C14375R.C14377drawable.fq_ic_guard_month_avatar_bg);
                    if (LivePusherInfoView.this.mContext instanceof Activity) {
                        ((Activity) LivePusherInfoView.this.mContext).runOnUiThread(new Runnable() { // from class: com.tomatolive.library.ui.view.custom.-$$Lambda$LivePusherInfoView$11$CRzksdrTH-oIm1LMalcG3r56jeo
                            @Override // java.lang.Runnable
                            public final void run() {
                                LivePusherInfoView.C1508511.this.lambda$onBindViewHolder$0$LivePusherInfoView$11(danmuViewHolder, chatEntity);
                            }
                        });
                    }
                }
                if (baseDanmuViewHolder instanceof NobilityDanmuViewHolder) {
                    final NobilityDanmuViewHolder nobilityDanmuViewHolder = (NobilityDanmuViewHolder) baseDanmuViewHolder;
                    nobilityDanmuViewHolder.tvTitle.setTextColor(ContextCompat.getColor(LivePusherInfoView.this.mContext, chatEntity.getNobilityType() == 7 ? C14375R.color.fq_nobility_badge_7_open_tips : C14375R.color.fq_text_white_color));
                    nobilityDanmuViewHolder.tvTitle.setText(chatEntity.getMsgText());
                    nobilityDanmuViewHolder.flAvatarBg.setBackgroundResource(AppUtils.getNobilityAvatarBgDrawableRes(chatEntity.getNobilityType()));
                    nobilityDanmuViewHolder.ivBadge.setImageResource(AppUtils.getNobilityBadgeDrawableRes(chatEntity.getNobilityType()));
                    nobilityDanmuViewHolder.tvTitle.setBackgroundResource(nobilityDanmuViewHolder.getTitleBgRes(chatEntity.getNobilityType()));
                    nobilityDanmuViewHolder.ivBadgeLeftBg.setImageResource(nobilityDanmuViewHolder.getLeftImgRes(chatEntity.getNobilityType()));
                    nobilityDanmuViewHolder.ivBadgeRightBg.setImageResource(nobilityDanmuViewHolder.getRightImgRes(chatEntity.getNobilityType()));
                    if (LivePusherInfoView.this.mContext instanceof Activity) {
                        ((Activity) LivePusherInfoView.this.mContext).runOnUiThread(new Runnable() { // from class: com.tomatolive.library.ui.view.custom.-$$Lambda$LivePusherInfoView$11$UpAEKnrrKPjcBYRH2tw4YA6Nqw8
                            @Override // java.lang.Runnable
                            public final void run() {
                                LivePusherInfoView.C1508511.this.lambda$onBindViewHolder$1$LivePusherInfoView$11(nobilityDanmuViewHolder, chatEntity);
                            }
                        });
                    }
                }
            }
        }

        public /* synthetic */ void lambda$onBindViewHolder$0$LivePusherInfoView$11(DanmuViewHolder danmuViewHolder, ChatEntity chatEntity) {
            GlideUtils.loadAvatar(LivePusherInfoView.this.mContext, danmuViewHolder.ivAvatar, chatEntity.getUserAvatar(), C14375R.C14377drawable.fq_ic_placeholder_avatar);
        }

        public /* synthetic */ void lambda$onBindViewHolder$1$LivePusherInfoView$11(NobilityDanmuViewHolder nobilityDanmuViewHolder, ChatEntity chatEntity) {
            GlideUtils.loadAvatar(LivePusherInfoView.this.mContext, nobilityDanmuViewHolder.ivAvatar, chatEntity.getUserAvatar(), C14375R.C14377drawable.fq_ic_placeholder_avatar);
        }

        @Override // master.flame.danmaku.danmaku.model.android.AbstractC19890k, master.flame.danmaku.danmaku.model.android.AbstractC19880b
        public void releaseResource(AbstractC19894d dVar) {
            super.releaseResource(dVar);
            if (dVar != null) {
                dVar.m8921a((Object) null);
            }
        }
    }

    public void setRootView(View view, final SwipeAnimationController swipeAnimationController) {
        this.swipeAnimationController = swipeAnimationController;
        view.setOnTouchListener(new View.OnTouchListener() { // from class: com.tomatolive.library.ui.view.custom.-$$Lambda$LivePusherInfoView$JUI0ES8ib4kaPfeo58dTwHUdb3E
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                boolean processEvent;
                processEvent = SwipeAnimationController.this.processEvent(motionEvent);
                return processEvent;
            }
        });
        mergeTouchListener(swipeAnimationController);
    }

    private void mergeTouchListener(final SwipeAnimationController swipeAnimationController) {
        final C19923a a = C19923a.m8732a(this.danmakuView);
        this.danmakuView.setOnTouchListener(new View.OnTouchListener() { // from class: com.tomatolive.library.ui.view.custom.-$$Lambda$LivePusherInfoView$KcU1tzzUrsqQN8p31qp35xQhUFk
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return LivePusherInfoView.lambda$mergeTouchListener$14(SwipeAnimationController.this, a, view, motionEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ boolean lambda$mergeTouchListener$14(SwipeAnimationController swipeAnimationController, C19923a aVar, View view, MotionEvent motionEvent) {
        boolean processEvent = swipeAnimationController.processEvent(motionEvent);
        boolean a = aVar != null ? aVar.m8733a(motionEvent) : false;
        if (processEvent || a) {
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.tomatolive.library.ui.view.custom.LivePusherInfoView$DanmuViewHolder */
    /* loaded from: classes5.dex */
    public class DanmuViewHolder extends BaseDanmuViewHolder {
        private ImageView ivAvatar;
        private ImageView ivAvatarBg;
        private TextView tvContent;

        private DanmuViewHolder(View view) {
            super(view);
            this.tvContent = (TextView) view.findViewById(C14375R.C14378id.tv_msg_content);
            this.ivAvatar = (ImageView) view.findViewById(C14375R.C14378id.iv_avatar);
            this.ivAvatarBg = (ImageView) view.findViewById(C14375R.C14378id.iv_avatar_bg);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.tomatolive.library.ui.view.custom.LivePusherInfoView$NobilityDanmuViewHolder */
    /* loaded from: classes5.dex */
    public class NobilityDanmuViewHolder extends BaseDanmuViewHolder {
        private FrameLayout flAvatarBg;
        private ImageView ivAvatar;
        private ImageView ivBadge;
        private ImageView ivBadgeLeftBg;
        private ImageView ivBadgeRightBg;
        private TextView tvTitle;

        public NobilityDanmuViewHolder(View view) {
            super(view);
            this.tvTitle = (TextView) view.findViewById(C14375R.C14378id.tv_title);
            this.flAvatarBg = (FrameLayout) view.findViewById(C14375R.C14378id.fl_avatar_bg);
            this.ivAvatar = (ImageView) view.findViewById(C14375R.C14378id.iv_avatar);
            this.ivBadge = (ImageView) view.findViewById(C14375R.C14378id.iv_badge);
            this.ivBadgeLeftBg = (ImageView) view.findViewById(C14375R.C14378id.iv_badge_left);
            this.ivBadgeRightBg = (ImageView) view.findViewById(C14375R.C14378id.iv_badge_right);
        }

        /* JADX INFO: Access modifiers changed from: private */
        @AbstractC0242p
        public int getTitleBgRes(int i) {
            switch (i) {
                case 1:
                    return C14375R.C14377drawable.fq_shape_danmu_nobility_bg_1;
                case 2:
                    return C14375R.C14377drawable.fq_shape_danmu_nobility_bg_2;
                case 3:
                    return C14375R.C14377drawable.fq_shape_danmu_nobility_bg_3;
                case 4:
                    return C14375R.C14377drawable.fq_shape_danmu_nobility_bg_4;
                case 5:
                    return C14375R.C14377drawable.fq_shape_danmu_nobility_bg_5;
                case 6:
                    return C14375R.C14377drawable.fq_shape_danmu_nobility_bg_6;
                case 7:
                    return C14375R.C14377drawable.fq_shape_danmu_nobility_bg_7;
                default:
                    return C14375R.C14377drawable.fq_shape_danmu_nobility_bg_1;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        @AbstractC0242p
        public int getLeftImgRes(int i) {
            switch (i) {
                case 1:
                    return C14375R.C14377drawable.fq_ic_nobility_dm_roll_1_left;
                case 2:
                    return C14375R.C14377drawable.fq_ic_nobility_dm_roll_2_left;
                case 3:
                    return C14375R.C14377drawable.fq_ic_nobility_dm_roll_3_left;
                case 4:
                    return C14375R.C14377drawable.fq_ic_nobility_dm_roll_4_left;
                case 5:
                    return C14375R.C14377drawable.fq_ic_nobility_dm_roll_5_left;
                case 6:
                    return C14375R.C14377drawable.fq_ic_nobility_dm_roll_6_left;
                case 7:
                    return C14375R.C14377drawable.fq_ic_nobility_dm_roll_7_left;
                default:
                    return C14375R.C14377drawable.fq_ic_nobility_dm_roll_1_left;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        @AbstractC0242p
        public int getRightImgRes(int i) {
            switch (i) {
                case 1:
                    return C14375R.C14377drawable.fq_ic_nobility_dm_roll_1_right;
                case 2:
                    return C14375R.C14377drawable.fq_ic_nobility_dm_roll_2_right;
                case 3:
                    return C14375R.C14377drawable.fq_ic_nobility_dm_roll_3_right;
                case 4:
                    return C14375R.C14377drawable.fq_ic_nobility_dm_roll_4_right;
                case 5:
                    return C14375R.C14377drawable.fq_ic_nobility_dm_roll_5_right;
                case 6:
                    return C14375R.C14377drawable.fq_ic_nobility_dm_roll_6_right;
                case 7:
                    return C14375R.C14377drawable.fq_ic_nobility_dm_roll_7_right;
                default:
                    return C14375R.C14377drawable.fq_ic_nobility_dm_roll_1_right;
            }
        }
    }

    /* renamed from: com.tomatolive.library.ui.view.custom.LivePusherInfoView$BaseDanmuViewHolder */
    /* loaded from: classes5.dex */
    private abstract class BaseDanmuViewHolder extends AbstractC19890k.AbstractC19891a {
        public BaseDanmuViewHolder(View view) {
            super(view);
        }

        @Override // master.flame.danmaku.danmaku.model.android.AbstractC19890k.AbstractC19891a
        public void measure(int i, int i2) {
            try {
                super.measure(i, i2);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // master.flame.danmaku.danmaku.model.android.AbstractC19890k.AbstractC19891a
        public void layout(int i, int i2, int i3, int i4) {
            try {
                super.layout(i, i2, i3, i4);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}

package com.slzhibo.library.ui.view.custom;

import android.animation.Animator;
import android.animation.Animator.AnimatorListener;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.BitmapFactory;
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
import android.widget.RelativeLayout.LayoutParams;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.LayoutManager;
import com.blankj.utilcode.util.ConvertUtils;
import com.blankj.utilcode.util.SPUtils;
import com.blankj.utilcode.util.ScreenUtils;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.slzhibo.library.R;
import com.slzhibo.library.download.GiftDownLoadManager;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.BannerEntity;
import com.slzhibo.library.model.ChatEntity;
import com.slzhibo.library.model.GuardItemEntity;
import com.slzhibo.library.model.LiveItemEntity;
import com.slzhibo.library.model.SJAnchorCardInfoEntity;
import com.slzhibo.library.model.SocketMessageEvent.ResultData;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.ui.adapter.UserAvatarListAdapter;
import com.slzhibo.library.ui.interfaces.OnLivePusherInfoCallback;
import com.slzhibo.library.ui.interfaces.impl.SimpleLiveFloatingWindowCallback;
import com.slzhibo.library.ui.view.dialog.DedicateTopDialog;
import com.slzhibo.library.ui.view.dialog.VipDialog;
import com.slzhibo.library.ui.view.headview.OnlineUserHeadView;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.DrawHandler.Callback;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.IDanmakuView;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.IDanmakuView.OnDanmakuClickListener;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.DanmakuTimer;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.IDanmakus;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.AndroidDisplayer.DisplayerConfig;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.DanmakuContext;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.Danmakus;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.ViewCacheStuffer;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.ViewCacheStuffer.ViewHolder;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.parser.BaseDanmakuParser;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.ui.widget.DanmakuTouchHelper;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.ui.widget.DanmakuView;
import com.slzhibo.library.ui.view.widget.guideview.Component;
import com.slzhibo.library.ui.view.widget.guideview.Guide;
import com.slzhibo.library.ui.view.widget.guideview.GuideBuilder;
import com.slzhibo.library.ui.view.widget.guideview.GuideBuilder.OnVisibilityChangedListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.RxViewUtils;
import com.slzhibo.library.utils.RxViewUtils.RxViewAction;
import com.slzhibo.library.utils.StringUtils;
import com.slzhibo.library.utils.SwipeAnimationController;
import com.slzhibo.library.utils.SysConfigInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LivePusherInfoView extends LinearLayout {
    private long anchorContribution = 0;
    private AnchorEntity anchorInfoItem;
    private String animPropertyName = "translationX";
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
    private long vipCount = 0;
    private VipDialog vipDialog;

    private abstract class BaseDanmuViewHolder extends ViewHolder {
        public BaseDanmuViewHolder(View view) {
            super(view);
        }

        public void measure(int i, int i2) {
            try {
                super.measure(i, i2);
            } catch (int i3) {
                i3.printStackTrace();
            }
        }

        public void layout(int i, int i2, int i3, int i4) {
            try {
                super.layout(i, i2, i3, i4);
            } catch (int i5) {
                i5.printStackTrace();
            }
        }
    }

    private class DanmuViewHolder extends BaseDanmuViewHolder {
        private ImageView ivAvatar;
        private ImageView ivAvatarBg;
        private TextView tvContent;

        private DanmuViewHolder(View view) {
            super(view);
            this.tvContent = (TextView) view.findViewById(R.id.tv_msg_content);
            this.ivAvatar = (ImageView) view.findViewById(R.id.iv_avatar);
            this.ivAvatarBg = (ImageView) view.findViewById(R.id.iv_avatar_bg);
        }
    }

    private class NobilityDanmuViewHolder extends BaseDanmuViewHolder {
        private FrameLayout flAvatarBg;
        private ImageView ivAvatar;
        private ImageView ivBadge;
        private ImageView ivBadgeLeftBg;
        private ImageView ivBadgeRightBg;
        private TextView tvTitle;

        public NobilityDanmuViewHolder(View view) {
            super(view);
            this.tvTitle = (TextView) view.findViewById(R.id.tv_title);
            this.flAvatarBg = (FrameLayout) view.findViewById(R.id.fl_avatar_bg);
            this.ivAvatar = (ImageView) view.findViewById(R.id.iv_avatar);
            this.ivBadge = (ImageView) view.findViewById(R.id.iv_badge);
            this.ivBadgeLeftBg = (ImageView) view.findViewById(R.id.iv_badge_left);
            this.ivBadgeRightBg = (ImageView) view.findViewById(R.id.iv_badge_right);
        }

        @DrawableRes
        private int getTitleBgRes(int i) {
            switch (i) {
                case 1:
                    return R.drawable.fq_shape_danmu_nobility_bg_1;
                case 2:
                    return R.drawable.fq_shape_danmu_nobility_bg_2;
                case 3:
                    return R.drawable.fq_shape_danmu_nobility_bg_3;
                case 4:
                    return R.drawable.fq_shape_danmu_nobility_bg_4;
                case 5:
                    return R.drawable.fq_shape_danmu_nobility_bg_5;
                case 6:
                    return R.drawable.fq_shape_danmu_nobility_bg_6;
                case 7:
                    return R.drawable.fq_shape_danmu_nobility_bg_7;
                default:
                    return R.drawable.fq_shape_danmu_nobility_bg_1;
            }
        }

        @DrawableRes
        private int getLeftImgRes(int i) {
            switch (i) {
                case 1:
                    return R.drawable.fq_ic_nobility_dm_roll_1_left;
                case 2:
                    return R.drawable.fq_ic_nobility_dm_roll_2_left;
                case 3:
                    return R.drawable.fq_ic_nobility_dm_roll_3_left;
                case 4:
                    return R.drawable.fq_ic_nobility_dm_roll_4_left;
                case 5:
                    return R.drawable.fq_ic_nobility_dm_roll_5_left;
                case 6:
                    return R.drawable.fq_ic_nobility_dm_roll_6_left;
                case 7:
                    return R.drawable.fq_ic_nobility_dm_roll_7_left;
                default:
                    return R.drawable.fq_ic_nobility_dm_roll_1_left;
            }
        }

        @DrawableRes
        private int getRightImgRes(int i) {
            switch (i) {
                case 1:
                    return R.drawable.fq_ic_nobility_dm_roll_1_right;
                case 2:
                    return R.drawable.fq_ic_nobility_dm_roll_2_right;
                case 3:
                    return R.drawable.fq_ic_nobility_dm_roll_3_right;
                case 4:
                    return R.drawable.fq_ic_nobility_dm_roll_4_right;
                case 5:
                    return R.drawable.fq_ic_nobility_dm_roll_5_right;
                case 6:
                    return R.drawable.fq_ic_nobility_dm_roll_6_right;
                case 7:
                    return R.drawable.fq_ic_nobility_dm_roll_7_right;
                default:
                    return R.drawable.fq_ic_nobility_dm_roll_1_right;
            }
        }
    }

    private long formatAnimatorSetDuration(long j) {
        j -= 3000;
        return j < 0 ? 6000 : j;
    }

    private long formatAnimatorSetDuration(long j, long j2) {
        j -= j2;
        return j < 0 ? 6000 : j;
    }

    public LivePusherInfoView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mContext = context;
        initView();
    }

    private void initView() {
        setOrientation(1);
        LinearLayout.inflate(this.mContext, R.layout.fq_include_live_pusher_info, this);
        this.tvName = (TextView) findViewById(R.id.tv_name);
        this.tvPersonalNum = (TextView) findViewById(R.id.tv_member);
        this.ivAvatar = (ImageView) findViewById(R.id.iv_avatar);
        this.ivFollow = (ImageView) findViewById(R.id.iv_follow);
        this.tvGold = (TextView) findViewById(R.id.tv_money);
        this.tvTopNotice = (TextView) findViewById(R.id.tv_top_notice);
        this.tvChargeType = (TextView) findViewById(R.id.tv_charge_type);
        this.tvCharmNoticeContent = (TextView) findViewById(R.id.tv_top_charm_notice);
        this.tvAnchorOpenNoticeContent = (TextView) findViewById(R.id.tv_anchor_open_notice);
        this.mRvUserAvatar = (RecyclerView) findViewById(R.id.recycle_user_avatar);
        this.ivGiftImg = (ImageView) findViewById(R.id.iv_gift_img);
        this.rlGiftNoticeRoot = (RelativeLayout) findViewById(R.id.rl_top_notice_bg);
        this.rlCharmNoticeRoot = (RelativeLayout) findViewById(R.id.rl_top_charm_bg);
        this.rlTrumpetNoticeContent = (RelativeLayout) findViewById(R.id.rl_trumpet_notice_bg);
        this.rlNobilityOpenNoticeContent = (RelativeLayout) findViewById(R.id.rl_nobility_open_notice_bg);
        this.rlRecommendHotNoticeContent = (RelativeLayout) findViewById(R.id.rl_recommend_hot_notice_bg);
        this.liveAdBannerView = (LiveAdBannerView) findViewById(R.id.live_banner_view);
        this.tvSysNoticeContent = (TextView) findViewById(R.id.tv_sys_notice);
        this.tvTrumpetNotice = (TextView) findViewById(R.id.tv_nobility_trumpet);
        this.rlSysNoticeRoot = (RelativeLayout) findViewById(R.id.rl_sys_notice_bg);
        this.tvVipCount = (TextView) findViewById(R.id.tv_vip_count);
        this.tvRecommendHotTips = (TextView) findViewById(R.id.tv_recommend_hot_tips);
        this.nobilityOpenTopNoticeView = (NobilityOpenTopNoticeView) findViewById(R.id.nobility_open_notice_view);
        this.ivLuckGiftIcon = (ImageView) findViewById(R.id.iv_luck_gift_icon);
        this.tvLuckGiftTip = (TextView) findViewById(R.id.tv_luck_tips);
        this.rlLuckNoticeRoot = (RelativeLayout) findViewById(R.id.rl_luck_notice_bg);
        this.rlGameNoticeRoot = (RelativeLayout) findViewById(R.id.rl_game_notice_bg);
        this.liveGamePrizeView = (LiveGamePrizeView) findViewById(R.id.game_prize_view);
        this.ivCloseGame = this.liveGamePrizeView.findViewById(R.id.iv_game_close);
        this.rlPkAssistKingBg = (RelativeLayout) findViewById(R.id.rl_pk_assist_king_bg);
        this.tvPkAssistKing = (TextView) findViewById(R.id.tv_pk_assist_king);
        this.llNoticeBg = findViewById(R.id.ll_notice_bg);
        this.tvNotice = (TextView) findViewById(R.id.tv_notice);
        this.rlSysNoticeContentBg = (RelativeLayout) findViewById(R.id.rl_sys_notice_text_bg);
        this.onlineUserHeadView = new OnlineUserHeadView(this.mContext);
        initDanmakuContext();
        initUserAvatarListAdapter();
        initListener();
    }

    private Guide generateGuideView(Component component, OnVisibilityChangedListener onVisibilityChangedListener) {
        return new GuideBuilder().setTargetView(this.tvChargeType).addComponent(component).setHighlightBitmap(BitmapFactory.decodeResource(getResources(), R.drawable.fq_ic_guide_frame)).setHighTargetGraphStyle(2).setAlpha(150).setOnVisibilityChangedListener(onVisibilityChangedListener).createGuide();
    }

    public void showGuidePaidLive(Activity activity) {
        generateGuideView(new GuidePaidLiveComponent(), new OnVisibilityChangedListener() {
            public void onShown() {
            }

            public void onDismiss() {
                SysConfigInfoManager.getInstance().setEnablePaidLiveGuide(false);
            }
        }).show(activity);
    }

    public void showGuideRating(Activity activity) {
        this.payLiveGuide = generateGuideView(new GuideRatingComponent(), new OnVisibilityChangedListener() {
            public void onShown() {
            }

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
        RxViewUtils.getInstance().throttleFirst(this.tvGold, 500, new RxViewAction() {
            public void action(Object obj) {
                if (LivePusherInfoView.this.fragmentManager != null) {
                    obj = LivePusherInfoView.this;
                    obj.dedicateTopDialog = DedicateTopDialog.newInstance(obj.liveType, LivePusherInfoView.this.anchorInfoItem, LivePusherInfoView.this.onLivePusherInfoCallback);
                    LivePusherInfoView.this.dedicateTopDialog.show(LivePusherInfoView.this.fragmentManager);
                }
            }
        });
        RxViewUtils.getInstance().throttleFirst(this.onlineUserHeadView, 500, new -$$Lambda$LivePusherInfoView$RdQPe0DNHKK7Yz97ORiNYLWr2Eg());
        RxViewUtils.getInstance().throttleFirst(findViewById(R.id.rl_vip_number), 500, new -$$Lambda$LivePusherInfoView$6TfxoA79D4zFTyiaT0PxKXbR2Tw());
        RxViewUtils.getInstance().throttleFirst(this.ivAvatar, 500, new -$$Lambda$LivePusherInfoView$KSizQCgYHthSqEXYxgY2M8YM1NA());
        RxViewUtils.getInstance().throttleFirst(this.rlGiftNoticeRoot, 500, new -$$Lambda$LivePusherInfoView$7VcmjMl1IwjApzGr3A0eodPHkf8());
        RxViewUtils.getInstance().throttleFirst(this.rlCharmNoticeRoot, 500, new -$$Lambda$LivePusherInfoView$Rw1tyHIuyHZP9sTIQvDt2MgA2ew());
        RxViewUtils.getInstance().throttleFirst(this.rlSysNoticeRoot, 500, new -$$Lambda$LivePusherInfoView$Ma_I1R6D3Fts23ArRRx6SDcsHPs());
        RxViewUtils.getInstance().throttleFirst(this.rlLuckNoticeRoot, 500, new -$$Lambda$LivePusherInfoView$Wq5c5sBQaD1q7R-jF9kQBWW6XaA());
        RxViewUtils.getInstance().throttleFirst(this.liveGamePrizeView, 500, new -$$Lambda$LivePusherInfoView$kFutraZW1jefrRZdZ4hh8N0BC3U());
        RxViewUtils.getInstance().throttleFirst(this.ivCloseGame, 500, new -$$Lambda$LivePusherInfoView$OYe-6JfXgYJC-K2Uxboc9yrwszc());
        RxViewUtils.getInstance().throttleFirst(this.ivFollow, 500, new -$$Lambda$LivePusherInfoView$PHE6srJ1pmsWkHPcNzW80yiusA4());
        RxViewUtils.getInstance().throttleFirst(this.tvChargeType, 500, new -$$Lambda$LivePusherInfoView$VNoQTT8A1OQGuk0jHUQSnWVvH7M());
        this.liveAdBannerView.setOnAdBannerClickListener(new SimpleLiveFloatingWindowCallback() {
            public void onAdBannerClickListener(BannerEntity bannerEntity) {
                if (LivePusherInfoView.this.onLivePusherInfoCallback != null) {
                    LivePusherInfoView.this.onLivePusherInfoCallback.onClickAdBannerListener(bannerEntity);
                }
            }

            public void onAnchorCardClickCListener() {
                if (LivePusherInfoView.this.onLivePusherInfoCallback != null) {
                    LivePusherInfoView.this.onLivePusherInfoCallback.onAnchorCardClickCListener();
                }
            }
        });
        RxViewUtils.getInstance().throttleFirst(this.tvNotice, 500, new -$$Lambda$LivePusherInfoView$k2lrjUkTTbPacpggYt-mE260BBs());
    }

    public /* synthetic */ void lambda$initListener$0$LivePusherInfoView(Object obj) {
        obj = this.onLivePusherInfoCallback;
        if (obj != null) {
            obj.onClickGuardListener(this.guardInfoItem);
        }
    }

    public /* synthetic */ void lambda$initListener$1$LivePusherInfoView(Object obj) {
        this.vipDialog = VipDialog.newInstance(this.anchorInfoItem, this.vipCount, this.liveType, this.onLivePusherInfoCallback);
        this.vipDialog.show(this.fragmentManager);
    }

    public /* synthetic */ void lambda$initListener$2$LivePusherInfoView(Object obj) {
        obj = this.onLivePusherInfoCallback;
        if (obj != null) {
            obj.onClickAnchorAvatarListener(this.ivAvatar);
        }
    }

    public /* synthetic */ void lambda$initListener$3$LivePusherInfoView(Object obj) {
        obj = this.onLivePusherInfoCallback;
        if (obj != null) {
            obj.onClickGiftNoticeListener(this.rlGiftNoticeRoot);
        }
    }

    public /* synthetic */ void lambda$initListener$4$LivePusherInfoView(Object obj) {
        obj = this.onLivePusherInfoCallback;
        if (obj != null) {
            obj.onClickAnchorInfoNoticeListener(this.rlCharmNoticeRoot);
        }
    }

    public /* synthetic */ void lambda$initListener$5$LivePusherInfoView(Object obj) {
        obj = this.onLivePusherInfoCallback;
        if (obj != null) {
            obj.onClickSysNoticeListener(this.rlSysNoticeRoot);
        }
    }

    public /* synthetic */ void lambda$initListener$6$LivePusherInfoView(Object obj) {
        obj = this.onLivePusherInfoCallback;
        if (obj != null) {
            obj.onClickLuckNoticeListener(this.rlLuckNoticeRoot);
        }
    }

    public /* synthetic */ void lambda$initListener$7$LivePusherInfoView(Object obj) {
        obj = this.onLivePusherInfoCallback;
        if (obj != null) {
            obj.onClickGameNoticeListener(this.liveGamePrizeView);
        }
    }

    public /* synthetic */ void lambda$initListener$8$LivePusherInfoView(Object obj) {
        this.liveGamePrizeView.setVisibility(4);
        SPUtils.getInstance().put(ConstantUtils.NOTICE_GAME_KEY, false);
    }

    public /* synthetic */ void lambda$initListener$9$LivePusherInfoView(Object obj) {
        obj = this.onLivePusherInfoCallback;
        if (obj != null) {
            obj.onFollowAnchorListener(this.ivFollow);
        }
    }

    public /* synthetic */ void lambda$initListener$10$LivePusherInfoView(Object obj) {
        obj = this.onLivePusherInfoCallback;
        if (obj != null) {
            obj.onClickAudienceListener(this.tvChargeType);
        }
    }

    public /* synthetic */ void lambda$initListener$11$LivePusherInfoView(Object obj) {
        obj = this.onLivePusherInfoCallback;
        if (obj != null) {
            obj.onClickNoticeListener(this.tvNotice);
        }
    }

    private void initUserAvatarListAdapter() {
        LayoutManager linearLayoutManager = new LinearLayoutManager(this.mContext);
        linearLayoutManager.setOrientation(0);
        this.mUserAvatarListAdapter = new UserAvatarListAdapter(R.layout.fq_recycle_item_user_avatar);
        this.mRvUserAvatar.setAdapter(this.mUserAvatarListAdapter);
        this.mRvUserAvatar.setLayoutManager(linearLayoutManager);
        this.mUserAvatarListAdapter.bindToRecyclerView(this.mRvUserAvatar);
        if (AppUtils.isEnableGuard()) {
            this.mUserAvatarListAdapter.addHeaderView(this.onlineUserHeadView, -1, 0);
        }
        this.mUserAvatarListAdapter.setHeaderAndEmpty(true);
        this.mUserAvatarListAdapter.setOnItemClickListener(new -$$Lambda$LivePusherInfoView$icgiR8Z2AxfjjY3nU_H8hqdVF2M());
    }

    public /* synthetic */ void lambda$initUserAvatarListAdapter$12$LivePusherInfoView(UserEntity userEntity) {
        OnLivePusherInfoCallback onLivePusherInfoCallback = this.onLivePusherInfoCallback;
        if (onLivePusherInfoCallback != null) {
            onLivePusherInfoCallback.onClickUserAvatarListener(userEntity);
        }
    }

    public void dismissDedicateTopDialog() {
        Fragment fragment = this.dedicateTopDialog;
        if (fragment != null && fragment.isAdded()) {
            this.dedicateTopDialog.dismiss();
        }
        fragment = this.vipDialog;
        if (fragment != null && fragment.isAdded()) {
            this.vipDialog.dismiss();
        }
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    public void initLivePusherInfoCallback(int i, FragmentManager fragmentManager, OnLivePusherInfoCallback onLivePusherInfoCallback) {
        this.liveType = i;
        this.fragmentManager = fragmentManager;
        this.ivFollow.setVisibility(AppUtils.isAudienceLiveType(this.liveType) != null ? null : 8);
        this.onLivePusherInfoCallback = onLivePusherInfoCallback;
    }

    public void initData(LiveItemEntity liveItemEntity, AnchorEntity anchorEntity, GuardItemEntity guardItemEntity) {
        if (liveItemEntity == null) {
            this.tvGold.setText(this.mContext.getString(R.string.fq_top_contribution));
            return;
        }
        this.guardInfoItem = guardItemEntity;
        this.anchorInfoItem = anchorEntity;
        this.anchorContribution = NumberUtils.string2long(liveItemEntity.anchorContribution);
        guardItemEntity = this.guardInfoItem;
        String str = anchorEntity.userId;
        guardItemEntity.anchorId = str;
        guardItemEntity.anchorGuardCount = liveItemEntity.anchorGuardCount;
        setFollowed(AppUtils.isAttentionAnchor(str));
        this.onlineUserHeadView.updateGuardCount(liveItemEntity.anchorGuardCount);
        GlideUtils.loadAvatar(this.mContext, this.ivAvatar, anchorEntity.avatar);
        this.tvName.setText(StringUtils.formatStrLen(anchorEntity.nickname, 6));
        updateVipCount(NumberUtils.string2long(liveItemEntity.vipCount));
        liveItemEntity = this.anchorContribution;
        if (liveItemEntity == -1) {
            this.tvGold.setText(this.mContext.getString(R.string.fq_top_contribution));
        } else {
            if (liveItemEntity < null) {
                this.anchorContribution = 0;
            }
            this.tvGold.setText(NumberUtils.formatThreeNumStr(this.anchorContribution));
        }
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
            this.tvGold.setText(this.mContext.getString(R.string.fq_top_contribution));
            return;
        }
        this.anchorContribution = j + NumberUtils.string2long(str);
        if (this.anchorContribution < 0) {
            this.anchorContribution = 0;
        }
        this.tvGold.setText(NumberUtils.formatThreeNumStr(this.anchorContribution));
    }

    public void setGiftAnimListener(AnimatorListener animatorListener) {
        if (animatorListener != null) {
            int screenWidth = ScreenUtils.getScreenWidth();
            this.giftAnimatorSet = new AnimatorSet();
            Animator ofFloat = ObjectAnimator.ofFloat(this.rlGiftNoticeRoot, this.animPropertyName, new float[]{(float) screenWidth, 0.0f});
            Animator ofFloat2 = ObjectAnimator.ofFloat(this.rlGiftNoticeRoot, this.animPropertyName, new float[]{0.0f, (float) (-screenWidth)});
            ofFloat2.setStartDelay(3000);
            this.giftAnimatorSet.play(ofFloat).before(ofFloat2);
            this.giftAnimatorSet.addListener(animatorListener);
        }
    }

    public void setCharmAnimListener(AnimatorListener animatorListener) {
        if (animatorListener != null) {
            int screenWidth = ScreenUtils.getScreenWidth();
            this.charmAnimatorSet = new AnimatorSet();
            Animator ofFloat = ObjectAnimator.ofFloat(this.rlCharmNoticeRoot, this.animPropertyName, new float[]{(float) screenWidth, 0.0f});
            Animator ofFloat2 = ObjectAnimator.ofFloat(this.rlCharmNoticeRoot, this.animPropertyName, new float[]{0.0f, (float) (-screenWidth)});
            ofFloat2.setStartDelay(3000);
            this.charmAnimatorSet.play(ofFloat).before(ofFloat2);
            this.charmAnimatorSet.addListener(animatorListener);
        }
    }

    public void setSysNoticeAnimListener(AnimatorListener animatorListener) {
        if (animatorListener != null) {
            int screenWidth = ScreenUtils.getScreenWidth();
            this.sysAnimatorSet = new AnimatorSet();
            Animator ofFloat = ObjectAnimator.ofFloat(this.rlSysNoticeRoot, this.animPropertyName, new float[]{(float) screenWidth, 0.0f});
            Animator ofFloat2 = ObjectAnimator.ofFloat(this.rlSysNoticeRoot, this.animPropertyName, new float[]{0.0f, (float) (-screenWidth)});
            ofFloat2.setStartDelay(3000);
            this.sysAnimatorSet.play(ofFloat).before(ofFloat2);
            this.sysAnimatorSet.addListener(animatorListener);
        }
    }

    public void setLuckNoticeAnimListener(AnimatorListener animatorListener) {
        if (animatorListener != null) {
            int screenWidth = ScreenUtils.getScreenWidth();
            this.luckAnimatorSet = new AnimatorSet();
            Animator ofFloat = ObjectAnimator.ofFloat(this.rlLuckNoticeRoot, this.animPropertyName, new float[]{(float) screenWidth, 0.0f});
            Animator ofFloat2 = ObjectAnimator.ofFloat(this.rlLuckNoticeRoot, this.animPropertyName, new float[]{0.0f, (float) (-screenWidth)});
            ofFloat2.setStartDelay(3000);
            this.luckAnimatorSet.play(ofFloat).before(ofFloat2);
            this.luckAnimatorSet.addListener(animatorListener);
        }
    }

    public void setGameNoticeAnimListener(AnimatorListener animatorListener) {
        if (animatorListener != null) {
            int screenWidth = ScreenUtils.getScreenWidth();
            this.gameAnimatorSet = new AnimatorSet();
            Animator ofFloat = ObjectAnimator.ofFloat(this.rlGameNoticeRoot, this.animPropertyName, new float[]{(float) screenWidth, 0.0f});
            Animator ofFloat2 = ObjectAnimator.ofFloat(this.rlGameNoticeRoot, this.animPropertyName, new float[]{0.0f, (float) (-screenWidth)});
            ofFloat2.setStartDelay(DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
            this.gameAnimatorSet.play(ofFloat).before(ofFloat2);
            this.gameAnimatorSet.addListener(animatorListener);
        }
    }

    public void setGiftNoticeAnim(String str, String str2, String str3, String str4, String str5, long j) {
        this.rlGiftNoticeRoot.setVisibility(0);
        str = AppUtils.formatUserNickNameByNotice(str);
        str2 = AppUtils.formatUserNickNameByNotice(str2);
        this.tvTopNotice.setText(Html.fromHtml(this.mContext.getString(R.string.fq_text_live_gift_notice_tips, new Object[]{str, str2, str3, str4})));
        str = GiftDownLoadManager.getInstance().getGiftItemImgUrl(str5);
        if (TextUtils.isEmpty(str) == null) {
            GlideUtils.loadImage(this.mContext, this.ivGiftImg, str);
        }
        str = this.giftAnimatorSet;
        if (str != null) {
            str.setDuration(formatAnimatorSetDuration(j));
            this.giftAnimatorSet.start();
        }
    }

    public void setCharmNoticeAnim(String str, String str2, long j) {
        this.rlCharmNoticeRoot.setVisibility(0);
        this.tvAnchorOpenNoticeContent.setVisibility(8);
        this.tvCharmNoticeContent.setVisibility(0);
        str = AppUtils.formatUserNickNameByNotice(str);
        this.tvCharmNoticeContent.setText(Html.fromHtml(this.mContext.getString(R.string.fq_text_top_charm_up, new Object[]{str, str2})));
        str = this.charmAnimatorSet;
        if (str != null) {
            str.setDuration(formatAnimatorSetDuration(j));
            this.charmAnimatorSet.start();
        }
    }

    public void setAnchorOpenNoticeAnim(ResultData resultData, long j) {
        this.rlCharmNoticeRoot.setVisibility(0);
        this.tvCharmNoticeContent.setVisibility(8);
        this.tvAnchorOpenNoticeContent.setVisibility(0);
        CharSequence formatUserNickNameByNotice = AppUtils.formatUserNickNameByNotice(resultData.anchorName);
        String string = this.mContext.getString(R.string.fq_achieve_anchor_open_notice, new Object[]{formatUserNickNameByNotice});
        if (!TextUtils.isEmpty(resultData.content)) {
            string = resultData.content;
            CharSequence charSequence = "${}$";
            if (string.contains(charSequence)) {
                string = resultData.content.replace(charSequence, formatUserNickNameByNotice);
            }
        }
        this.tvAnchorOpenNoticeContent.setText(Html.fromHtml(string));
        resultData = this.charmAnimatorSet;
        if (resultData != null) {
            resultData.setDuration(formatAnimatorSetDuration(j));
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
        str = this.sysAnimatorSet;
        if (str != null) {
            str.setDuration(formatAnimatorSetDuration(j));
            this.sysAnimatorSet.start();
        }
    }

    public void setSysNobilityTrumpetAnim(ResultData resultData, long j) {
        this.rlSysNoticeRoot.setVisibility(0);
        this.rlTrumpetNoticeContent.setVisibility(0);
        this.rlSysNoticeContentBg.setVisibility(8);
        this.rlNobilityOpenNoticeContent.setVisibility(8);
        this.rlRecommendHotNoticeContent.setVisibility(8);
        String formatUserNickNameByNotice = AppUtils.formatUserNickNameByNotice(resultData.userName);
        String formatUserNickNameByNotice2 = AppUtils.formatUserNickNameByNotice(resultData.anchorName);
        this.tvTrumpetNotice.setText(Html.fromHtml(this.mContext.getString(R.string.fq_text_live_trumpet_notice_tips, new Object[]{formatUserNickNameByNotice, resultData.content, formatUserNickNameByNotice2})));
        resultData = this.sysAnimatorSet;
        if (resultData != null) {
            resultData.setDuration(formatAnimatorSetDuration(j));
            this.sysAnimatorSet.start();
        }
    }

    public void setSysNobilityOpenAnim(ResultData resultData, String str, long j) {
        this.rlSysNoticeRoot.setVisibility(0);
        this.rlNobilityOpenNoticeContent.setVisibility(0);
        this.rlSysNoticeContentBg.setVisibility(8);
        this.rlTrumpetNoticeContent.setVisibility(8);
        this.rlRecommendHotNoticeContent.setVisibility(8);
        this.nobilityOpenTopNoticeView.initData(resultData, str);
        resultData = this.sysAnimatorSet;
        if (resultData != null) {
            resultData.setDuration(formatAnimatorSetDuration(j));
            this.sysAnimatorSet.start();
        }
    }

    public void setSysNobilityRecommendHotAnim(ResultData resultData, long j) {
        this.rlSysNoticeRoot.setVisibility(0);
        this.rlRecommendHotNoticeContent.setVisibility(0);
        this.rlTrumpetNoticeContent.setVisibility(8);
        this.rlSysNoticeContentBg.setVisibility(8);
        this.rlNobilityOpenNoticeContent.setVisibility(8);
        String formatUserNickName = AppUtils.formatUserNickName(resultData.fromUserName);
        String formatUserNickName2 = AppUtils.formatUserNickName(resultData.targetUserName);
        if (resultData.isAnonymousRecommendBoolean() != null) {
            this.tvRecommendHotTips.setText(Html.fromHtml(this.mContext.getString(R.string.fq_text_nobility_recommend_hot_tips, new Object[]{formatUserNickName2})));
        } else {
            this.tvRecommendHotTips.setText(Html.fromHtml(this.mContext.getString(R.string.fq_text_nobility_recommend_hot_tips_2, new Object[]{formatUserNickName, formatUserNickName2})));
        }
        resultData = this.sysAnimatorSet;
        if (resultData != null) {
            resultData.setDuration(formatAnimatorSetDuration(j));
            this.sysAnimatorSet.start();
        }
    }

    public void setLuckNoticeAnim(ResultData resultData, String str, long j) {
        GlideUtils.loadImage(this.mContext, this.ivLuckGiftIcon, resultData.propUrl);
        this.rlLuckNoticeRoot.setVisibility(0);
        str = AppUtils.formatUserNickNameByNotice(resultData.userName);
        this.tvLuckGiftTip.setText(Html.fromHtml(this.mContext.getString(R.string.fq_msg_luck_notice_tips_1, new Object[]{str, resultData.drawWay, resultData.propName, resultData.propCount})));
        resultData = this.luckAnimatorSet;
        if (resultData != null) {
            resultData.setDuration(formatAnimatorSetDuration(j));
            this.luckAnimatorSet.start();
        }
    }

    public void setGameNoticeAnim(ResultData resultData, long j) {
        this.rlGameNoticeRoot.setVisibility(0);
        this.rlPkAssistKingBg.setVisibility(4);
        this.liveGamePrizeView.setVisibility(0);
        this.liveGamePrizeView.initData(resultData);
        resultData = this.gameAnimatorSet;
        if (resultData != null) {
            resultData.setDuration(formatAnimatorSetDuration(10000, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS));
            this.gameAnimatorSet.start();
        }
    }

    public void setPkAssistNoticeAnim(ResultData resultData, long j) {
        this.rlGameNoticeRoot.setVisibility(0);
        this.rlPkAssistKingBg.setVisibility(0);
        this.liveGamePrizeView.setVisibility(4);
        this.tvPkAssistKing.setText(Html.fromHtml(this.mContext.getString(R.string.fq_pk_assist_king_tips, new Object[]{AppUtils.formatUserNickNameByNotice(resultData.userName), resultData.fp})));
        resultData = this.gameAnimatorSet;
        if (resultData != null) {
            resultData.setDuration(formatAnimatorSetDuration(10000, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS));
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
        z = this.mContext.getString(R.string.fq_pay_ticket_price, new Object[]{AppUtils.formatMoneyUnitStr(z, str, false)});
        this.tvChargeType.setVisibility(0);
        this.tvChargeType.setText(this.mContext.getString(R.string.fq_pay_charge_type_top_tips, new Object[]{z}));
        this.tvChargeType.setSelected(true);
    }

    public void setLinkNoticeContent(boolean z, String str) {
        this.linkNoticeContent = str;
        this.llNoticeBg.setVisibility(z ? false : true);
        if (TextUtils.isEmpty(str)) {
            this.tvNotice.setText(R.string.fq_yy_room_bulletin);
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
            Observable.just(this.mUserAvatarListAdapter.getData()).map(new Function<List<UserEntity>, List<UserEntity>>() {
                public List<UserEntity> apply(List<UserEntity> list) throws Exception {
                    Object obj = 1;
                    for (UserEntity userId : list) {
                        if (TextUtils.equals(userId.getUserId(), userEntity.getUserId())) {
                            obj = null;
                        }
                    }
                    if (obj != null) {
                        list.add(userEntity);
                    }
                    Collections.sort(list);
                    return null;
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<List<UserEntity>>() {
                public void accept(List<UserEntity> list) {
                    LivePusherInfoView.this.mUserAvatarListAdapter.replaceData(list);
                }
            });
        }
    }

    public void sortUserList(String str, String str2, String str3, int i, String str4) {
        final String str5 = str;
        final String str6 = str2;
        final String str7 = str3;
        final String str8 = str4;
        final int i2 = i;
        Observable.just(this.mUserAvatarListAdapter.getData()).map(new Function<List<UserEntity>, List<UserEntity>>() {
            public List<UserEntity> apply(List<UserEntity> list) throws Exception {
                for (UserEntity userEntity : list) {
                    if (TextUtils.equals(userEntity.getUserId(), str5)) {
                        if (!TextUtils.isEmpty(str6)) {
                            userEntity.setGuardType(NumberUtils.string2int(str6));
                        }
                        if (!TextUtils.isEmpty(str7)) {
                            userEntity.setExpGrade(str7);
                        }
                        if (!TextUtils.isEmpty(str8)) {
                            userEntity.setRole(str8);
                        }
                        int i = i2;
                        if (i > -1) {
                            userEntity.setNobilityType(i);
                        }
                        Collections.sort(list);
                        return list;
                    }
                }
                Collections.sort(list);
                return list;
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<List<UserEntity>>() {
            public void accept(List<UserEntity> list) {
                LivePusherInfoView.this.mUserAvatarListAdapter.replaceData(list);
            }
        });
    }

    public void replaceData(List<UserEntity> list) {
        Observable.just(list).map(new Function<List<UserEntity>, List<UserEntity>>() {
            public List<UserEntity> apply(List<UserEntity> list) throws Exception {
                for (UserEntity userEntity : list) {
                    if (userEntity != null) {
                        String str = userEntity.openId;
                        String str2 = userEntity.avatar;
                        String str3 = userEntity.name;
                        userEntity.openId = AppUtils.getCurrentOnlineUserXORField(str);
                        userEntity.avatar = AppUtils.getCurrentOnlineUserXORField(str2);
                        userEntity.name = AppUtils.getCurrentOnlineUserXORField(str3);
                    }
                }
                return list;
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<List<UserEntity>>() {
            public void accept(List<UserEntity> list) {
                LivePusherInfoView.this.mUserAvatarListAdapter.replaceData(list);
            }
        });
    }

    public int getContributionViewTopMarginHeight() {
        int[] iArr = new int[2];
        this.tvGold.getLocationInWindow(iArr);
        return (iArr[1] + this.tvGold.getHeight()) + ConvertUtils.dp2px(12.0f);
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

    public void initAnchorCard(SJAnchorCardInfoEntity sJAnchorCardInfoEntity) {
        this.liveAdBannerView.initAnchorCard(sJAnchorCardInfoEntity);
    }

    public void closeAnchorCardWindow() {
        this.liveAdBannerView.hideCardContentBgView();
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
        DanmakuContext danmakuContext = this.danmakuContext;
        if (danmakuContext != null) {
            BaseDanmaku createDanmaku = danmakuContext.mDanmakuFactory.createDanmaku(1);
            if (createDanmaku != null) {
                if (this.danmakuView != null) {
                    createDanmaku.setTag(chatEntity);
                    createDanmaku.priority = (byte) 1;
                    createDanmaku.setTime(this.danmakuView.getCurrentTime() + 1200);
                    createDanmaku.textShadowColor = null;
                    this.danmakuView.addDanmaku(createDanmaku);
                }
            }
        }
    }

    public void updateDanMuMarginTop(int i) {
        View view = this.danmakuView;
        if (view != null) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            layoutParams.topMargin = i;
            this.danmakuView.setLayoutParams(layoutParams);
        }
    }

    public void setLiveAdBannerViewVisibility(boolean z) {
        this.liveAdBannerView.setVisibility(z ? false : true);
    }

    public void onPause() {
        DanmakuView danmakuView = this.danmakuView;
        if (danmakuView != null && danmakuView.isPrepared()) {
            this.danmakuView.pause();
        }
    }

    public void onResume() {
        DanmakuView danmakuView = this.danmakuView;
        if (danmakuView != null && danmakuView.isPrepared() && this.danmakuView.isPaused()) {
            this.danmakuView.resume();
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
            danmakuView.clearDanmakusOnScreen();
        }
        BaseQuickAdapter baseQuickAdapter = this.mUserAvatarListAdapter;
        if (!(baseQuickAdapter == null || baseQuickAdapter.getData() == null)) {
            this.mUserAvatarListAdapter.getData().clear();
            this.mUserAvatarListAdapter.notifyDataSetChanged();
        }
        setLiveAdBannerViewVisibility(true);
        closeAnchorCardWindow();
        this.llNoticeBg.setVisibility(4);
        updateDanMuMarginTop(ConvertUtils.dp2px(50.0f));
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
            this.danmakuView.release();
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
        if (guardItemEntity != null) {
            GuardItemEntity guardItemEntity2 = this.guardInfoItem;
            if (guardItemEntity2 != null) {
                String str = guardItemEntity.guardType;
                guardItemEntity2.userGuardType = str;
                guardItemEntity2.userGuardExpireTime = guardItemEntity.endTime;
                String str2 = "1";
                if (NumberUtils.string2int(str) == NumberUtils.string2int(str2)) {
                    this.guardInfoItem.isOpenWeekGuard = str2;
                }
            }
        }
    }

    public void updateOpenGuardCount(String str) {
        if (!(this.guardInfoItem == null || TextUtils.isEmpty(str))) {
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
        Map hashMap = new HashMap();
        Boolean valueOf = Boolean.valueOf(true);
        Integer valueOf2 = Integer.valueOf(1);
        hashMap.put(valueOf2, Integer.valueOf(3));
        Map hashMap2 = new HashMap();
        hashMap2.put(valueOf2, valueOf);
        hashMap2.put(Integer.valueOf(5), valueOf);
        this.danmakuView = (DanmakuView) findViewById(R.id.sv_danmaku);
        this.danmakuContext = DanmakuContext.create();
        this.danmakuContext.setDanmakuBold(true);
        this.danmakuContext.setDuplicateMergingEnabled(false).setScrollSpeedFactor(2.2f).setScaleTextSize(1.2f).setCacheStuffer(new ViewCacheStuffer<BaseDanmuViewHolder>() {
            public BaseDanmuViewHolder onCreateViewHolder(int i) {
                if (i == 1) {
                    LivePusherInfoView livePusherInfoView = LivePusherInfoView.this;
                    return new DanmuViewHolder(View.inflate(livePusherInfoView.mContext, R.layout.fq_layout_live_msg_danmu_view, null));
                }
                livePusherInfoView = LivePusherInfoView.this;
                return new NobilityDanmuViewHolder(View.inflate(livePusherInfoView.mContext, R.layout.fq_layout_live_msg_danmu_nobitity_view, null));
            }

            public int getItemViewType(int i, BaseDanmaku baseDanmaku) {
                if (baseDanmaku == null) {
                    return super.getItemViewType(i, baseDanmaku);
                }
                Object obj = baseDanmaku.tag;
                if (obj == null) {
                    return super.getItemViewType(i, baseDanmaku);
                }
                if (obj instanceof ChatEntity) {
                    return ((ChatEntity) obj).getDanmuType();
                }
                return super.getItemViewType(i, baseDanmaku);
            }

            public void onBindViewHolder(int i, BaseDanmuViewHolder baseDanmuViewHolder, BaseDanmaku baseDanmaku, DisplayerConfig displayerConfig, TextPaint textPaint) {
                if (baseDanmaku != null) {
                    i = baseDanmaku.tag;
                    if (!(i == 0 || (i instanceof ChatEntity) == null)) {
                        ChatEntity chatEntity = (ChatEntity) i;
                        if ((baseDanmuViewHolder instanceof DanmuViewHolder) != null) {
                            DanmuViewHolder danmuViewHolder = (DanmuViewHolder) baseDanmuViewHolder;
                            danmuViewHolder.tvContent.setText(chatEntity.getMsgText());
                            String str = "3";
                            danmuViewHolder.tvContent.setBackground(ContextCompat.getDrawable(LivePusherInfoView.this.mContext, chatEntity.getGuardType() == NumberUtils.string2int(str) ? R.drawable.fq_shape_danmu_guard_year_text_bg : R.drawable.fq_shape_danmu_guard_month_text_bg));
                            danmuViewHolder.ivAvatarBg.setImageResource(chatEntity.getGuardType() == NumberUtils.string2int(str) ? R.drawable.fq_ic_guard_year_avatar_bg : R.drawable.fq_ic_guard_month_avatar_bg);
                            if ((LivePusherInfoView.this.mContext instanceof Activity) != null) {
                                ((Activity) LivePusherInfoView.this.mContext).runOnUiThread(new -$$Lambda$LivePusherInfoView$11$tRAnRWzLVbVt-kkHXHGSvAY2POo(this, danmuViewHolder, chatEntity));
                            }
                        }
                        if ((baseDanmuViewHolder instanceof NobilityDanmuViewHolder) != null) {
                            NobilityDanmuViewHolder nobilityDanmuViewHolder = (NobilityDanmuViewHolder) baseDanmuViewHolder;
                            nobilityDanmuViewHolder.tvTitle.setTextColor(ContextCompat.getColor(LivePusherInfoView.this.mContext, chatEntity.getNobilityType() == 7 ? R.color.fq_nobility_badge_7_open_tips : R.color.fq_text_white_color));
                            nobilityDanmuViewHolder.tvTitle.setText(chatEntity.getMsgText());
                            nobilityDanmuViewHolder.flAvatarBg.setBackgroundResource(AppUtils.getNobilityAvatarBgDrawableRes(chatEntity.getNobilityType()));
                            nobilityDanmuViewHolder.ivBadge.setImageResource(AppUtils.getNobilityBadgeDrawableRes(chatEntity.getNobilityType()));
                            nobilityDanmuViewHolder.tvTitle.setBackgroundResource(nobilityDanmuViewHolder.getTitleBgRes(chatEntity.getNobilityType()));
                            nobilityDanmuViewHolder.ivBadgeLeftBg.setImageResource(nobilityDanmuViewHolder.getLeftImgRes(chatEntity.getNobilityType()));
                            nobilityDanmuViewHolder.ivBadgeRightBg.setImageResource(nobilityDanmuViewHolder.getRightImgRes(chatEntity.getNobilityType()));
                            if ((LivePusherInfoView.this.mContext instanceof Activity) != null) {
                                ((Activity) LivePusherInfoView.this.mContext).runOnUiThread(new -$$Lambda$LivePusherInfoView$11$66rv8NFoV-w3yKVinHNxKxB3zXU(this, nobilityDanmuViewHolder, chatEntity));
                            }
                        }
                    }
                }
            }

            public /* synthetic */ void lambda$onBindViewHolder$0$LivePusherInfoView$11(DanmuViewHolder danmuViewHolder, ChatEntity chatEntity) {
                GlideUtils.loadAvatar(LivePusherInfoView.this.mContext, danmuViewHolder.ivAvatar, chatEntity.getUserAvatar(), R.drawable.fq_ic_placeholder_avatar);
            }

            public /* synthetic */ void lambda$onBindViewHolder$1$LivePusherInfoView$11(NobilityDanmuViewHolder nobilityDanmuViewHolder, ChatEntity chatEntity) {
                GlideUtils.loadAvatar(LivePusherInfoView.this.mContext, nobilityDanmuViewHolder.ivAvatar, chatEntity.getUserAvatar(), R.drawable.fq_ic_placeholder_avatar);
            }

            public void releaseResource(BaseDanmaku baseDanmaku) {
                super.releaseResource(baseDanmaku);
                if (baseDanmaku != null) {
                    baseDanmaku.setTag(null);
                }
            }
        }, null).setMaximumLines(hashMap).preventOverlapping(hashMap2);
        this.danmakuView.setCallback(new Callback() {
            public void danmakuShown(BaseDanmaku baseDanmaku) {
            }

            public void drawingFinished() {
            }

            public void updateTimer(DanmakuTimer danmakuTimer) {
            }

            public void prepared() {
                LivePusherInfoView.this.danmakuView.start();
            }
        });
        this.danmakuView.prepare(new BaseDanmakuParser() {
            protected IDanmakus parse() {
                return new Danmakus();
            }
        }, this.danmakuContext);
        this.danmakuView.showFPS(false);
        this.danmakuView.enableDanmakuDrawingCache(false);
        this.danmakuView.setOnDanmakuClickListener(new OnDanmakuClickListener() {
            public boolean onDanmakuLongClick(IDanmakus iDanmakus) {
                return false;
            }

            public boolean onViewClick(IDanmakuView iDanmakuView) {
                return false;
            }

            public boolean onDanmakuClick(IDanmakus iDanmakus) {
                if (iDanmakus.last().tag instanceof ChatEntity) {
                    ChatEntity chatEntity = (ChatEntity) iDanmakus.last().tag;
                    if (LivePusherInfoView.this.onLivePusherInfoCallback != null) {
                        LivePusherInfoView.this.onLivePusherInfoCallback.onClickUserAvatarListener(AppUtils.formatUserEntity(chatEntity));
                    }
                }
                return null;
            }
        });
    }

    public void setRootView(View view, SwipeAnimationController swipeAnimationController) {
        this.swipeAnimationController = swipeAnimationController;
        view.setOnTouchListener(new -$$Lambda$LivePusherInfoView$sPI7N0oFXzUUoITsg12jbDJtb6g(swipeAnimationController));
        mergeTouchListener(swipeAnimationController);
    }

    private void mergeTouchListener(SwipeAnimationController swipeAnimationController) {
        this.danmakuView.setOnTouchListener(new -$$Lambda$LivePusherInfoView$x4akNRLF0rtGXlqx_GR_kzX4Ajc(swipeAnimationController, DanmakuTouchHelper.instance(this.danmakuView)));
    }

    static /* synthetic */ boolean lambda$mergeTouchListener$14(SwipeAnimationController swipeAnimationController, DanmakuTouchHelper danmakuTouchHelper, View view, MotionEvent motionEvent) {
        return (swipeAnimationController.processEvent(motionEvent) == null && (danmakuTouchHelper != null ? danmakuTouchHelper.onTouchEvent(motionEvent) : null) == null) ? true : true;
    }
}

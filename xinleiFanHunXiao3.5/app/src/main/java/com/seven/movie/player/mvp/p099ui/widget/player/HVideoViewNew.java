package com.seven.movie.player.mvp.p099ui.widget.player;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.common.use.delayclick.HOnClickListener;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.utils.TextStyleUtils;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.p069ad.bean.PVideoDetail;
import com.seven.movie.player.C5255R;
import com.seven.movie.player.mvp.p099ui.widget.CatonUserLineView;
import com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener;

/* renamed from: com.seven.movie.player.mvp.ui.widget.player.HVideoViewNew */
/* loaded from: classes3.dex */
public class HVideoViewNew extends HVideoView {
    private LinearLayout aboveBottomContainer;
    HImageConfig hImageConfig;
    private boolean isInitReady = false;
    public ImageView ivErrorBg;
    private ImageView ivPlay;
    private ImageView ivReadyBack;
    private ImageView ivReadyBg;
    private LinearLayout llAddCount;
    private LinearLayout llAddVip;
    private LinearLayout llHaveCount;
    private LinearLayout llNoCount;
    private LinearLayout llTipsVideo;
    private PVideoDetail pVideoDetail;
    private RelativeLayout rlReadyPlay;
    private TextView tvBuyVideo;
    private TextView tvCount;
    private TextView tvFreeTryWatch;
    private TextView tvNoCount;
    private TextView tvRealBuyPrice;
    private TextView tvTipsPrice;
    private TextView tvTipsTitle;
    private TextView tvTipsVideoTime;

    /* renamed from: com.seven.movie.player.mvp.ui.widget.player.HVideoViewNew$PlayerModel */
    /* loaded from: classes3.dex */
    public interface PlayerModel {
        public static final int MODEL_COLUMN_UP = 2;
        public static final int MODEL_DETAIL = 1;
    }

    /* renamed from: com.seven.movie.player.mvp.ui.widget.player.HVideoViewNew$PlayerType */
    /* loaded from: classes.dex */
    public @interface PlayerType {
    }

    public void setPlayerModel(@PlayerType int i) {
    }

    public HVideoViewNew(Context context, Boolean bool) {
        super(context, bool);
    }

    public HVideoViewNew(Context context) {
        super(context);
    }

    public HVideoViewNew(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.HVideoView, com.seven.movie.player.mvp.p099ui.widget.player.IPlayerLifeController
    public void initView() {
        super.initView();
        this.rlReadyPlay = (RelativeLayout) findViewById(C5255R.C5260id.rl_ready_play);
        this.ivPlay = (ImageView) findViewById(C5255R.C5260id.iv_play);
        this.ivReadyBack = (ImageView) findViewById(C5255R.C5260id.iv_ready_back);
        this.tvCount = (TextView) findViewById(C5255R.C5260id.tv_count);
        this.llAddVip = (LinearLayout) findViewById(C5255R.C5260id.ll_add_vip);
        this.llAddCount = (LinearLayout) findViewById(C5255R.C5260id.ll_add_count);
        this.ivCover = (ImageView) findViewById(C5255R.C5260id.iv_cover);
        this.ivReadyBg = (ImageView) findViewById(C5255R.C5260id.iv_ready_bg);
        this.llHaveCount = (LinearLayout) findViewById(C5255R.C5260id.ll_have_count);
        this.llNoCount = (LinearLayout) findViewById(C5255R.C5260id.ll_no_count);
        this.tvNoCount = (TextView) findViewById(C5255R.C5260id.tv_no_count);
        this.ivErrorBg = (ImageView) findViewById(C5255R.C5260id.iv_error_bg);
        this.llTipsVideo = (LinearLayout) findViewById(C5255R.C5260id.ll_tips_video);
        this.tvTipsTitle = (TextView) findViewById(C5255R.C5260id.tv_tips_title);
        this.tvTipsVideoTime = (TextView) findViewById(C5255R.C5260id.tv_tips_video_time);
        this.tvTipsPrice = (TextView) findViewById(C5255R.C5260id.tv_tips_price);
        this.tvFreeTryWatch = (TextView) findViewById(C5255R.C5260id.tv_free_try_watch);
        this.tvBuyVideo = (TextView) findViewById(C5255R.C5260id.tv_buy_video);
        this.tvRealBuyPrice = (TextView) findViewById(C5255R.C5260id.tv_real_buy_price);
        this.aboveBottomContainer = (LinearLayout) findViewById(C5255R.C5260id.layout_above_bottom_container);
        this.hImageConfig = new HImageConfig(this.mContext);
        this.hImageConfig.providerBackColorBg();
        this.llAddVip.setVisibility(ChannelInfoMgr.getPaySwitch() ? 0 : 8);
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.HVideoView, com.seven.movie.player.mvp.p099ui.widget.player.IPlayerLifeController
    public void setupView() {
        super.setupView();
        this.ivReadyBack.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.player.HVideoViewNew.1
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                HVideoViewNew hVideoViewNew = HVideoViewNew.this;
                PlayerStatesListener playerStatesListener = hVideoViewNew.mStatesListener;
                if (playerStatesListener != null) {
                    playerStatesListener.onBackClick(hVideoViewNew.isIfCurrentIsFullscreen(), HVideoViewNew.this.isLockLand());
                }
            }
        });
        this.ivPlay.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.player.HVideoViewNew.2
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                PlayerStatesListener playerStatesListener = HVideoViewNew.this.mStatesListener;
                if (playerStatesListener != null) {
                    playerStatesListener.onReadyPlayClick();
                }
            }
        });
        this.llAddVip.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.player.HVideoViewNew.3
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                HVideoViewNew.this.lambda$setupView$4$HVideoView(view);
            }
        });
        this.llAddCount.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.player.HVideoViewNew.4
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                StartActivityUtils.userPromotion();
            }
        });
        this.tvBuyVideo.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.player.HVideoViewNew.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                HVideoViewNew hVideoViewNew = HVideoViewNew.this;
                if (hVideoViewNew.mStatesListener != null && hVideoViewNew.pVideoDetail != null) {
                    HVideoViewNew hVideoViewNew2 = HVideoViewNew.this;
                    hVideoViewNew2.mStatesListener.buyVideo(hVideoViewNew2.pVideoDetail.getId());
                }
            }
        });
        this.tvFreeTryWatch.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.player.HVideoViewNew.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                HVideoViewNew hVideoViewNew = HVideoViewNew.this;
                if (hVideoViewNew.mStatesListener != null && hVideoViewNew.pVideoDetail != null) {
                    HVideoViewNew hVideoViewNew2 = HVideoViewNew.this;
                    hVideoViewNew2.mStatesListener.freeWatchVideo(hVideoViewNew2.pVideoDetail.getFreeUrl());
                }
            }
        });
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.HVideoView
    public void drawBackView() {
        super.drawBackView();
        if (this.isNormal) {
            this.ivReadyBack.setVisibility(8);
            this.ivReadyBack.setImageResource(C5255R.C5259drawable.video_back);
        }
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.HVideoView
    public void resetParams() {
        super.resetParams();
        this.isInitReady = false;
        setViewShowState(this.aboveBottomContainer, 8);
        if (this.isLocalMode) {
            setViewShowState(this.imgUserLine, 8);
        }
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.HVideoView
    public void initReadyPlay(String str, String str2, String str3) {
        setViewShowState(this.rlReadyPlay, 0);
        this.hImageConfig.loadImg(this.ivReadyBg, str2);
        this.hImageConfig.loadImg(this.ivCover, str2);
        SessionUser sessionUser = SessionManager.getDefault().getSessionUser();
        int i = 8;
        if (sessionUser.getViewElse() > 0) {
            this.llTipsVideo.setVisibility(8);
            this.llHaveCount.setVisibility(0);
            this.llNoCount.setVisibility(8);
            this.tvCount.setText(TextStyleUtils.setVipStyleText(getContext(), "今日观影次数" + str, str + "", C5255R.C5258color.theme));
        } else {
            this.llTipsVideo.setVisibility(8);
            this.llHaveCount.setVisibility(8);
            this.llNoCount.setVisibility(0);
            String format = String.format(this.mContext.getString(C5255R.string.ready_play_no_count), new Object[0]);
            if (sessionUser.isPromoteVipSwitch()) {
                format = String.format(this.mContext.getString(C5255R.string.ready_play_no_count_send_vip), Integer.valueOf(sessionUser.getPromoteNum1()), Integer.valueOf(sessionUser.getPromoteNum2()));
            }
            this.tvNoCount.setText(format);
            LinearLayout linearLayout = this.llAddVip;
            if (ChannelInfoMgr.getPaySwitch()) {
                i = 0;
            }
            linearLayout.setVisibility(i);
        }
        this.isInitReady = true;
        this.ivReadyBack.setVisibility(0);
    }

    public void initCover(String str) {
        this.hImageConfig.loadImg(this.ivReadyBg, str);
        this.hImageConfig.loadImg(this.ivCover, str);
    }

    public void showFreeTryPlay(PVideoDetail pVideoDetail, int i) {
        this.pVideoDetail = pVideoDetail;
        setViewShowState(this.rlReadyPlay, 0);
        this.hImageConfig.loadImg(this.ivReadyBg, pVideoDetail.getImgUrl());
        this.tvTipsTitle.setText(i == 1 ? "此影片为付费影片" : "试看结束，本内容需要购买观看");
        this.hImageConfig.loadImg(this.ivCover, pVideoDetail.getImgUrl());
        this.llTipsVideo.setVisibility(0);
        int i2 = 8;
        this.llHaveCount.setVisibility(8);
        this.llNoCount.setVisibility(8);
        TextView textView = this.tvFreeTryWatch;
        if (!TextUtils.isEmpty(pVideoDetail.getFreeUrl()) && i == 1) {
            i2 = 0;
        }
        textView.setVisibility(i2);
        TextView textView2 = this.tvTipsVideoTime;
        textView2.setText("影片时长：" + pVideoDetail.getVideoDuration());
        if (SessionManager.getDefault().isNormalTouristUser() || SessionManager.getDefault().isNomalUser()) {
            TextView textView3 = this.tvRealBuyPrice;
            textView3.setText("svip超值价格：" + SessionManager.getDefault().getSessionUser().getUpgradeSvipPrice(pVideoDetail.getPrice()) + "元");
        } else {
            TextView textView4 = this.tvRealBuyPrice;
            textView4.setText("您的购买价格：" + SessionManager.getDefault().getSessionUser().getBuyRealPrice(pVideoDetail.getPrice()) + "元");
        }
        TextView textView5 = this.tvTipsPrice;
        textView5.setText("原价：" + pVideoDetail.getRealPrice() + "元");
        this.isInitReady = true;
        this.ivReadyBack.setVisibility(0);
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.HVideoView
    public void playSuccess() {
        setViewShowState(this.rlReadyPlay, 8);
        setIvCoverVisible(false);
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.HVideoView, com.seven.movie.player.mvp.p099ui.widget.player.IPlayerLifeController
    public void quiteFullScreen() {
        super.quiteFullScreen();
        if (this.isNoVip) {
            setViewShowState(this.rlError, 8);
            setViewShowState(this.rlReadyPlay, 0);
        }
        setIvCoverVisible(false);
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.HVideoView, com.seven.movie.player.mvp.p099ui.widget.player.IPlayerLifeController
    public void onNormalSize() {
        super.onNormalSize();
        int i = 0;
        setIvCoverVisible(false);
        if (!this.isNoNetWork && !this.isNoResolution) {
            if (this.isNoVip || this.mCurrentState != 2) {
                setViewShowState(this.llNoNetwork, 8);
                setViewShowState(this.rlError, 8);
                RelativeLayout relativeLayout = this.rlReadyPlay;
                if (!this.isInitReady) {
                    i = 8;
                }
                setViewShowState(relativeLayout, i);
            }
        }
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.HVideoView, com.seven.movie.player.mvp.p099ui.widget.player.IPlayerLifeController
    public void onMiniSize() {
        super.onMiniSize();
        setViewShowState(this.rlReadyPlay, 8);
        setIvCoverVisible(this.mCurrentState != 2);
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.HVideoView, com.seven.movie.player.mvp.p099ui.widget.player.IPlayerLifeController
    public void onNoNetwork(String str) {
        super.onNoNetwork(str);
        if (!this.isLocalMode) {
            setViewShowState(this.rlReadyPlay, 8);
        }
        setIvCoverVisible(false);
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.HVideoView, com.seven.movie.player.mvp.p099ui.widget.player.IPlayerLifeController
    public void onNoVip() {
        super.onNoVip();
        setIvCoverVisible(false);
        setViewShowState(this.rlError, 8);
        setViewShowState(this.rlReadyPlay, 0);
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.HVideoView, com.seven.movie.player.mvp.p099ui.widget.player.IPlayerLifeController
    public void onNormal() {
        super.onNormal();
        setViewShowState(this.rlReadyPlay, 8);
        setIvCoverVisible(false);
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.HVideoView
    public void onNormal(boolean z) {
        super.onNormal(z);
        setIvCoverVisible(false);
        if (z && this.isNoVip) {
            setViewShowState(this.rlError, 8);
            setViewShowState(this.rlReadyPlay, 0);
        }
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.HVideoView
    public void showHeaderAdUI(boolean z) {
        super.showHeaderAdUI(z);
        int i = 0;
        this.ivSeekBack.setVisibility(!z ? 0 : 8);
        ImageView imageView = this.ivSeekTo;
        if (z) {
            i = 8;
        }
        imageView.setVisibility(i);
    }

    public void setIvCoverVisible(boolean z) {
        Log.e("mCurrentState", "setIvCoverVisible " + z + ":" + this.mCurrentState);
        this.ivCover.setVisibility(z ? 0 : 8);
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.HVideoView, com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    protected void changeUiToPlayingShow() {
        super.changeUiToPlayingShow();
        if (this.isMiniSize) {
            setIvCoverVisible(false);
        }
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.HVideoView, com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    protected void changeUiToPauseShow() {
        super.changeUiToPauseShow();
        if (this.isMiniSize) {
            setIvCoverVisible(true);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.HVideoPlayer
    public void showPlayingBufferTimeout() {
        super.showPlayingBufferTimeout();
        showCatonChangeUserLine();
    }

    private void showCatonChangeUserLine() {
        if (!this.isLocalMode) {
            this.aboveBottomContainer.removeAllViews();
            CatonUserLineView catonUserLineView = new CatonUserLineView(getContext());
            this.aboveBottomContainer.addView(catonUserLineView);
            catonUserLineView.setOnClickCallback(new CatonUserLineView.IOnClickCallback() { // from class: com.seven.movie.player.mvp.ui.widget.player.HVideoViewNew.7
                @Override // com.seven.movie.player.mvp.p099ui.widget.CatonUserLineView.IOnClickCallback
                public void changeUserLine() {
                    HVideoViewNew.this.aboveBottomContainer.removeAllViews();
                    HVideoViewNew.this.showUserLineView();
                }

                @Override // com.seven.movie.player.mvp.p099ui.widget.CatonUserLineView.IOnClickCallback
                public void close() {
                    HVideoViewNew.this.aboveBottomContainer.removeAllViews();
                }
            });
        }
    }
}

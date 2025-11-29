package com.seven.movie.player.mvp.ui.widget.player;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.utils.TextStyleUtils;
import com.seven.movie.commonservice.ad.bean.PVideoDetail;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.player.R;
import com.seven.movie.player.mvp.ui.widget.CatonUserLineView;

public class HVideoViewNew extends HVideoView {
    private LinearLayout aboveBottomContainer;
    HImageConfig hImageConfig;
    private boolean isInitReady = null;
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

    public void setPlayerModel(@HVideoViewNew$PlayerType int i) {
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

    public void initView() {
        super.initView();
        this.rlReadyPlay = (RelativeLayout) findViewById(R.id.rl_ready_play);
        this.ivPlay = (ImageView) findViewById(R.id.iv_play);
        this.ivReadyBack = (ImageView) findViewById(R.id.iv_ready_back);
        this.tvCount = (TextView) findViewById(R.id.tv_count);
        this.llAddVip = (LinearLayout) findViewById(R.id.ll_add_vip);
        this.llAddCount = (LinearLayout) findViewById(R.id.ll_add_count);
        this.ivCover = (ImageView) findViewById(R.id.iv_cover);
        this.ivReadyBg = (ImageView) findViewById(R.id.iv_ready_bg);
        this.llHaveCount = (LinearLayout) findViewById(R.id.ll_have_count);
        this.llNoCount = (LinearLayout) findViewById(R.id.ll_no_count);
        this.tvNoCount = (TextView) findViewById(R.id.tv_no_count);
        this.ivErrorBg = (ImageView) findViewById(R.id.iv_error_bg);
        this.llTipsVideo = (LinearLayout) findViewById(R.id.ll_tips_video);
        this.tvTipsTitle = (TextView) findViewById(R.id.tv_tips_title);
        this.tvTipsVideoTime = (TextView) findViewById(R.id.tv_tips_video_time);
        this.tvTipsPrice = (TextView) findViewById(R.id.tv_tips_price);
        this.tvFreeTryWatch = (TextView) findViewById(R.id.tv_free_try_watch);
        this.tvBuyVideo = (TextView) findViewById(R.id.tv_buy_video);
        this.tvRealBuyPrice = (TextView) findViewById(R.id.tv_real_buy_price);
        this.aboveBottomContainer = (LinearLayout) findViewById(R.id.layout_above_bottom_container);
        this.hImageConfig = new HImageConfig(this.mContext);
        this.hImageConfig.providerBackColorBg();
        this.llAddVip.setVisibility(ChannelInfoMgr.getPaySwitch() ? 0 : 8);
    }

    public void setupView() {
        super.setupView();
        this.ivReadyBack.setOnClickListener(new HVideoViewNew$1(this));
        this.ivPlay.setOnClickListener(new HVideoViewNew$2(this));
        this.llAddVip.setOnClickListener(new HVideoViewNew$3(this));
        this.llAddCount.setOnClickListener(new HVideoViewNew$4(this));
        this.tvBuyVideo.setOnClickListener(new HVideoViewNew$5(this));
        this.tvFreeTryWatch.setOnClickListener(new HVideoViewNew$6(this));
    }

    public void drawBackView() {
        super.drawBackView();
        if (this.isNormal) {
            this.ivReadyBack.setVisibility(8);
            this.ivReadyBack.setImageResource(R.drawable.video_back);
        }
    }

    public void resetParams() {
        super.resetParams();
        this.isInitReady = false;
        setViewShowState(this.aboveBottomContainer, 8);
        if (this.isLocalMode) {
            setViewShowState(this.imgUserLine, 8);
        }
    }

    public void initReadyPlay(String str, String str2, String str3) {
        setViewShowState(this.rlReadyPlay, 0);
        this.hImageConfig.loadImg(this.ivReadyBg, str2);
        this.hImageConfig.loadImg(this.ivCover, str2);
        str2 = SessionManager.getDefault().getSessionUser();
        int i = 8;
        if (str2.getViewElse() > null) {
            this.llTipsVideo.setVisibility(8);
            this.llHaveCount.setVisibility(0);
            this.llNoCount.setVisibility(8);
            str2 = getContext();
            str3 = new StringBuilder();
            str3.append("今日观影次数");
            str3.append(str);
            str3 = str3.toString();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append("");
            this.tvCount.setText(TextStyleUtils.setVipStyleText(str2, str3, stringBuilder.toString(), R.color.theme));
        } else {
            this.llTipsVideo.setVisibility(8);
            this.llHaveCount.setVisibility(8);
            this.llNoCount.setVisibility(0);
            str = String.format(this.mContext.getString(R.string.ready_play_no_count), new Object[0]);
            if (str2.isPromoteVipSwitch() != null) {
                str = String.format(this.mContext.getString(R.string.ready_play_no_count_send_vip), new Object[]{Integer.valueOf(str2.getPromoteNum1()), Integer.valueOf(str2.getPromoteNum2())});
            }
            this.tvNoCount.setText(str);
            str = this.llAddVip;
            if (ChannelInfoMgr.getPaySwitch() != null) {
                i = 0;
            }
            str.setVisibility(i);
        }
        this.isInitReady = true;
        this.ivReadyBack.setVisibility(0);
    }

    public void initCover(String str) {
        this.hImageConfig.loadImg(this.ivReadyBg, str);
        this.hImageConfig.loadImg(this.ivCover, str);
    }

    public void showFreeTryPlay(PVideoDetail pVideoDetail, int i) {
        StringBuilder stringBuilder;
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
        i = this.tvTipsVideoTime;
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("影片时长：");
        stringBuilder2.append(pVideoDetail.getVideoDuration());
        i.setText(stringBuilder2.toString());
        String str = "元";
        if (SessionManager.getDefault().isTouristUser() == 0) {
            if (SessionManager.getDefault().isNomalUser() == 0) {
                i = this.tvRealBuyPrice;
                stringBuilder = new StringBuilder();
                stringBuilder.append("您的购买价格：");
                stringBuilder.append(SessionManager.getDefault().getSessionUser().getBuyRealPrice((long) pVideoDetail.getPrice()));
                stringBuilder.append(str);
                i.setText(stringBuilder.toString());
                i = this.tvTipsPrice;
                stringBuilder = new StringBuilder();
                stringBuilder.append("原价：");
                stringBuilder.append(pVideoDetail.getRealPrice());
                stringBuilder.append(str);
                i.setText(stringBuilder.toString());
                this.isInitReady = true;
                this.ivReadyBack.setVisibility(0);
            }
        }
        i = this.tvRealBuyPrice;
        stringBuilder = new StringBuilder();
        stringBuilder.append("svip超值价格：");
        stringBuilder.append(SessionManager.getDefault().getSessionUser().getUpgradeSvipPrice((long) pVideoDetail.getPrice()));
        stringBuilder.append(str);
        i.setText(stringBuilder.toString());
        i = this.tvTipsPrice;
        stringBuilder = new StringBuilder();
        stringBuilder.append("原价：");
        stringBuilder.append(pVideoDetail.getRealPrice());
        stringBuilder.append(str);
        i.setText(stringBuilder.toString());
        this.isInitReady = true;
        this.ivReadyBack.setVisibility(0);
    }

    public void playSuccess() {
        setViewShowState(this.rlReadyPlay, 8);
        setIvCoverVisible(false);
    }

    public void quiteFullScreen() {
        super.quiteFullScreen();
        if (this.isNoVip) {
            setViewShowState(this.rlError, 8);
            setViewShowState(this.rlReadyPlay, 0);
        }
        setIvCoverVisible(false);
    }

    public void onNormalSize() {
        super.onNormalSize();
        int i = 0;
        setIvCoverVisible(false);
        if (!this.isNoNetWork) {
            if (!this.isNoResolution) {
                if (this.isNoVip || this.mCurrentState != 2) {
                    setViewShowState(this.llNoNetwork, 8);
                    setViewShowState(this.rlError, 8);
                    View view = this.rlReadyPlay;
                    if (!this.isInitReady) {
                        i = 8;
                    }
                    setViewShowState(view, i);
                }
            }
        }
    }

    public void onMiniSize() {
        super.onMiniSize();
        setViewShowState(this.rlReadyPlay, 8);
        setIvCoverVisible(this.mCurrentState != 2);
    }

    public void onNoNetwork(String str) {
        super.onNoNetwork(str);
        if (this.isLocalMode == null) {
            setViewShowState(this.rlReadyPlay, 8);
        }
        setIvCoverVisible(null);
    }

    public void onNoVip() {
        super.onNoVip();
        setIvCoverVisible(false);
        setViewShowState(this.rlError, 8);
        setViewShowState(this.rlReadyPlay, 0);
    }

    public void onNormal() {
        super.onNormal();
        setViewShowState(this.rlReadyPlay, 8);
        setIvCoverVisible(false);
    }

    public void onNormal(boolean z) {
        super.onNormal(z);
        setIvCoverVisible(false);
        if (z && this.isNoVip) {
            setViewShowState(this.rlError, 8);
            setViewShowState(this.rlReadyPlay, 0);
        }
    }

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
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setIvCoverVisible ");
        stringBuilder.append(z);
        stringBuilder.append(":");
        stringBuilder.append(this.mCurrentState);
        Log.e("mCurrentState", stringBuilder.toString());
        this.ivCover.setVisibility(z ? false : true);
    }

    protected void changeUiToPlayingShow() {
        super.changeUiToPlayingShow();
        if (this.isMiniSize) {
            setIvCoverVisible(false);
        }
    }

    protected void changeUiToPauseShow() {
        super.changeUiToPauseShow();
        if (this.isMiniSize) {
            setIvCoverVisible(true);
        }
    }

    public void showPlayingBufferTimeout() {
        super.showPlayingBufferTimeout();
        showCatonChangeUserLine();
    }

    private void showCatonChangeUserLine() {
        if (!this.isLocalMode) {
            this.aboveBottomContainer.removeAllViews();
            View catonUserLineView = new CatonUserLineView(getContext());
            this.aboveBottomContainer.addView(catonUserLineView);
            catonUserLineView.setOnClickCallback(new HVideoViewNew$7(this));
        }
    }
}

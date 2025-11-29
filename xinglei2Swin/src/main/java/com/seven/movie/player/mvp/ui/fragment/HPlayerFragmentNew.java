package com.seven.movie.player.mvp.ui.fragment;

import android.app.Dialog;
import android.os.Bundle;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView.LayoutManager;
import com.common.use.util.StringUtils;
import com.jess.arms.mvp.IPresenter;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.utils.GameWebview;
import com.seven.movie.commonres.utils.data.GamePlayerDetailHelper;
import com.seven.movie.commonres.widget.PMWebview;
import com.seven.movie.commonres.widget.dialog.JumpDialog;
import com.seven.movie.commonres.widget.dialog.LoadingDialog;
import com.seven.movie.commonsdk.core.RouterHub.PlayerComponent;
import com.seven.movie.commonservice.ad.bean.PBootADs;
import com.seven.movie.commonservice.ad.bean.PVideoAddr;
import com.seven.movie.commonservice.ad.bean.PVideoDetail;
import com.seven.movie.commonservice.ad.bean.ResourceEntity;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.player.bean.AddressInfoq;
import com.seven.movie.commonservice.wallet.bean.GameCenterp;
import com.seven.movie.commonservice.wallet.bean.Gamep;
import com.seven.movie.player.mvp.ui.adapter.PlayerGameAdapter;
import com.seven.movie.player.presenter.HPlayerNewPresenter;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoView;
import java.util.List;

public class HPlayerFragmentNew extends HPlayerFragment {
    private int ITEM_COUNT = 5;
    private int gameId;
    int gameWebHeight = 0;
    boolean isWebShowing = false;
    private LayoutManager mLayoutManager;
    protected LoadingDialog mLoadingDialog;
    private PMWebview mPMWebview;
    private PlayerGameAdapter mPlayerGameAdapter;
    private String platformCode = "";

    public void initWidget() {
        super.initWidget();
        this.mLoadingDialog = new LoadingDialog(getHActivity());
        if (this.mId != -1 && this.playerIsActivity) {
            onStartPlay();
        }
    }

    public void onReadyPlayClick() {
        if (SessionManager.getDefault().getSessionUser().isEnoughWatchTime()) {
            ((HPlayerNewPresenter) this.mPresenter).getPlayAddress(this.mId, this.videoDetail.getPosition());
        } else {
            showNoWatchTimeTips();
        }
    }

    public void showNoWatchTimeTips() {
        Dialog jumpDialog = new JumpDialog(getContext());
        jumpDialog.show();
        jumpDialog.setOnlyContent("观影次数已用完?\n邀请好友注册享受更多权益");
        jumpDialog.setRightText("立即分享");
        jumpDialog.onConfirmClickListener(new HPlayerFragmentNew$1(this));
        jumpDialog.onTipCliclistener(null, ChannelInfoMgr.getPaySwitch(), new HPlayerFragmentNew$2(this));
    }

    public void getDetailSuccess(PVideoDetail pVideoDetail) {
        super.getDetailSuccess(pVideoDetail);
        HImageConfig hImageConfig = new HImageConfig(getContext());
        hImageConfig.providerBackColorBg();
        hImageConfig.loadImg(this.hVideoView.ivErrorBg, pVideoDetail.getImgUrl());
        ((HPlayerNewPresenter) this.mPresenter).requestPlayerDetailGame();
    }

    public boolean onCheckClarity(ResourceEntity resourceEntity) {
        SessionUser sessionUser = SessionManager.getDefault().getSessionUser();
        if (resourceEntity.getResolution() == 1) {
            return true;
        }
        if (sessionUser != null) {
            if (!"".equals(resourceEntity.getUrl())) {
                if (resourceEntity.getResolution() == 2 && sessionUser.isHdHigh()) {
                    return true;
                }
                if (resourceEntity.getResolution() == 3 && sessionUser.isFullHdHigh()) {
                    return true;
                }
                if (resourceEntity.getResolution() == 4 && sessionUser.isHigh() != null) {
                    return true;
                }
            }
        }
        this.hVideoView.showPromotionShareDialog("邀请好友注册解锁该画质影片");
        return null;
    }

    public void showGame(List<GameCenterp> list) {
        PBootADs fetchOrderADByKey = this.mADService.fetchOrderADByKey(this.videoDetail.getPlayDetail());
        if (ChannelInfoMgr.isOpenGamecenter()) {
            if ((list == null || list.size() == 0) && fetchOrderADByKey != null) {
                this.flGame.setVisibility(8);
                initAd(this.videoDetail, fetchOrderADByKey);
                return;
            } else if (list != null && list.size() > 0 && fetchOrderADByKey == null) {
                setGameView();
                initAd(this.videoDetail, fetchOrderADByKey);
                this.rivTopAd.setVisibility(8);
                return;
            } else if (!(list == null || list.size() <= null || isShowGame(this.videoDetail.getGameRandomWeight().intValue()) == null)) {
                setGameView();
                initAd(this.videoDetail, fetchOrderADByKey);
                this.rivTopAd.setVisibility(8);
                return;
            }
        }
        this.flGame.setVisibility(8);
        initAd(this.videoDetail, fetchOrderADByKey);
    }

    public void showGameFail() {
        super.showGameFail();
        this.flGame.setVisibility(8);
        initAd(this.videoDetail, this.mADService.fetchOrderADByKey(this.videoDetail.getPlayDetail()));
    }

    public void setGameView() {
        this.rivTopAd.setVisibility(8);
        this.flGame.setVisibility(0);
        initRecyclerView();
    }

    public boolean onCheckDoubleSpeed() {
        SessionUser sessionUser = SessionManager.getDefault().getSessionUser();
        if (sessionUser != null && sessionUser.isDoubleSpeedPlay()) {
            return true;
        }
        this.hVideoView.showPromotionShareDialog("邀请好友注册享受倍速播放视频");
        return false;
    }

    public boolean isShowGame(int i) {
        return i > ((int) ((Math.random() * 100.0d) + 1.0d));
    }

    public void initRecyclerView() {
        this.mPlayerGameAdapter = new PlayerGameAdapter(new -$$Lambda$HPlayerFragmentNew$BLh9sF_W7GYdVXiovhHFml_DeFA(this));
        int i = 0;
        this.mLayoutManager = new HPlayerFragmentNew$3(this, getHActivity(), 0, false);
        this.rvGame.setLayoutManager(this.mLayoutManager);
        this.rvGame.setAdapter(this.mPlayerGameAdapter);
        RelativeLayout relativeLayout = this.rlGameMore;
        if (GamePlayerDetailHelper.INSTANCE.getGamePlayerDetailData().size() <= 4) {
            i = 8;
        }
        relativeLayout.setVisibility(i);
        this.mPlayerGameAdapter.setNewData(GamePlayerDetailHelper.INSTANCE.getGamePlayerDetailData());
        this.rvGame.addOnScrollListener(new HPlayerFragmentNew$4(this));
        int dpToPixel = (int) DeviceUtils.dpToPixel(getActivity(), 68.0f);
        this.rlGameMore.setOnClickListener(new HPlayerFragmentNew$5(this, dpToPixel));
        this.rlGamePre.setOnClickListener(new HPlayerFragmentNew$6(this, dpToPixel));
    }

    public /* synthetic */ void lambda$initRecyclerView$0$HPlayerFragmentNew(Gamep gamep, int i) {
        if (gamep.isSelect()) {
            closeGame();
            return;
        }
        clearWebviewData();
        this.gameId = gamep.getId();
        ((HPlayerNewPresenter) this.mPresenter).loginGame(gamep);
        GamePlayerDetailHelper.INSTANCE.clearGameData(this.mPlayerGameAdapter.getData());
        GamePlayerDetailHelper.INSTANCE.setGameDataSelect(this.mPlayerGameAdapter.getData(), i);
        this.mPlayerGameAdapter.notifyDataSetChanged();
    }

    public void loadWebView(String str, String str2, int i) {
        this.platformCode = str2;
        if (this.mPMWebview == null) {
            this.mPMWebview = new PMWebview(getActivity());
            this.mPMWebview.initJavaScript(1);
            this.flWebView.addView(this.mPMWebview);
        }
        this.gameWebHeight = new GameWebview(getHActivity(), this.mPMWebview, str).getWHeight();
        if (this.isWebShowing == null) {
            this.flWebView.getLayoutParams().height = 0;
            this.flWebView.requestLayout();
        }
        showWebview(true);
        this.mPMWebview.setGameName(i);
        this.mPMWebview.loadUrl(str);
    }

    public void showWebview(boolean z) {
        if (z != this.isWebShowing) {
            this.isWebShowing = z;
            performAnim(z, this.gameWebHeight, this.flWebView);
        }
        WebView webView = this.mPMWebview;
        if (webView != null) {
            webView.setVisibility(z ? false : true);
        }
    }

    public void closeGame() {
        GamePlayerDetailHelper.INSTANCE.clearGameData(this.mPlayerGameAdapter.getData());
        this.mPlayerGameAdapter.notifyDataSetChanged();
        showWebview(false);
        ((HPlayerNewPresenter) this.mPresenter).exitRecord(this.gameId);
    }

    public void onResume() {
        super.onResume();
        IPresenter iPresenter = this.mPresenter;
        if (((HPlayerNewPresenter) iPresenter).isRequesetCloseGame) {
            ((HPlayerNewPresenter) iPresenter).exitRecord(this.gameId);
            ((HPlayerNewPresenter) this.mPresenter).isRequesetCloseGame = false;
        }
    }

    public void clearWebviewData() {
        if (this.mPMWebview != null) {
            if (StringUtils.equalsIgnoreCase(this.platformCode, "dd")) {
                this.mPMWebview.loadUrl("javascript:WhLeaveGame()");
            }
            this.mPMWebview.loadUrl("");
            this.mPMWebview.pauseTimers();
            this.mPMWebview.resumeTimers();
            int i = this.gameId;
            if (i != 0) {
                ((HPlayerNewPresenter) this.mPresenter).exitRecord(i);
            }
        }
    }

    public void showDialog() {
        this.mLoadingDialog.showDialog();
    }

    public void dismissDialog() {
        this.mLoadingDialog.dismiss();
    }

    public void onCloseVideo() {
        super.onCloseVideo();
        clearWebviewData();
    }

    public void buyVideo(int i) {
        ((HPlayerNewPresenter) this.mPresenter).buyVideo(i);
    }

    public void onStartPlay(AddressInfoq addressInfoq) {
        super.onStartPlay(addressInfoq);
        showWebview(null);
    }

    public void onStartPlay() {
        Bundle arguments = getArguments();
        String str = PlayerComponent.ARGS_VIDEO_DETAIL;
        boolean containsKey = arguments.containsKey(str);
        String str2 = PlayerComponent.ARGS_VIDEO_PLAY_TYPE_ID;
        if (containsKey) {
            arguments = getArguments();
            String str3 = PlayerComponent.ARGS_VIDEO_ADDRESS;
            if (arguments.containsKey(str3)) {
                PVideoDetail pVideoDetail = (PVideoDetail) getArguments().getParcelable(str);
                PVideoAddr pVideoAddr = (PVideoAddr) getArguments().getParcelable(str3);
                this.playType = getArguments().getInt(str2);
                onStartPlay(pVideoDetail, pVideoAddr);
                return;
            }
        }
        this.playType = getArguments().getInt(str2);
        AddressInfoq addressInfoq = new AddressInfoq();
        addressInfoq.setVodId(this.mId);
        addressInfoq.setPlayType(this.playType);
        onStartPlay(addressInfoq);
    }

    public boolean isFullScreen() {
        GSYVideoView gSYVideoView = this.hVideoView;
        return gSYVideoView != null && gSYVideoView.isIfCurrentIsFullscreen();
    }

    public void back2Pori() {
        GSYVideoControlView gSYVideoControlView = this.hVideoView;
        if (gSYVideoControlView != null) {
            gSYVideoControlView.getBackButton().callOnClick();
        }
    }
}

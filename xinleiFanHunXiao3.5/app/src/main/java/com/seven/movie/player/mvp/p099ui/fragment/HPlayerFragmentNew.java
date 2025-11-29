package com.seven.movie.player.mvp.p099ui.fragment;

import android.view.View;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.common.use.util.StringUtils;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.utils.GameWebview;
import com.seven.movie.commonres.utils.data.GamePlayerDetailHelper;
import com.seven.movie.commonres.widget.PMWebview;
import com.seven.movie.commonres.widget.dialog.JumpDialog;
import com.seven.movie.commonres.widget.dialog.LoadingDialog;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.p069ad.bean.PBootADs;
import com.seven.movie.commonservice.p069ad.bean.PVideoAddr;
import com.seven.movie.commonservice.p069ad.bean.PVideoDetail;
import com.seven.movie.commonservice.p069ad.bean.ResourceEntity;
import com.seven.movie.commonservice.player.bean.AddressInfoq;
import com.seven.movie.commonservice.wallet.bean.GameCenterp;
import com.seven.movie.commonservice.wallet.bean.Gamep;
import com.seven.movie.player.mvp.p099ui.adapter.PlayerGameAdapter;
import com.seven.movie.player.mvp.p099ui.widget.player.HVideoViewNew;
import com.seven.movie.player.presenter.HPlayerNewPresenter;
import java.util.List;
import org.simple.eventbus.EventBus;

/* renamed from: com.seven.movie.player.mvp.ui.fragment.HPlayerFragmentNew */
/* loaded from: classes3.dex */
public class HPlayerFragmentNew extends HPlayerFragment {
    private int gameId;
    private RecyclerView.LayoutManager mLayoutManager;
    protected LoadingDialog mLoadingDialog;
    private PMWebview mPMWebview;
    private PlayerGameAdapter mPlayerGameAdapter;
    private String platformCode = "";
    private int ITEM_COUNT = 5;
    int gameWebHeight = 0;
    boolean isWebShowing = false;

    @Override // com.seven.movie.player.mvp.p099ui.fragment.HPlayerFragment, com.seven.movie.player.mvp.p099ui.fragment.BasePlayerFragment, com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
        this.mLoadingDialog = new LoadingDialog(getHActivity());
        if (this.mId != -1 && this.playerIsActivity) {
            onStartPlay();
        }
    }

    @Override // com.seven.movie.player.mvp.p099ui.fragment.HPlayerFragment, com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
    public void onReadyPlayClick() {
        if (SessionManager.getDefault().getSessionUser().isEnoughWatchTime()) {
            ((HPlayerNewPresenter) this.mPresenter).getPlayAddress(this.mId, this.videoDetail.getPosition());
        } else {
            showNoWatchTimeTips();
        }
    }

    @Override // com.seven.movie.player.mvp.p099ui.fragment.HPlayerFragment
    public void showNoWatchTimeTips() {
        JumpDialog jumpDialog = new JumpDialog(getContext());
        jumpDialog.show();
        jumpDialog.setOnlyContent("观影次数已用完?\n邀请好友注册享受更多权益");
        jumpDialog.setRightText("立即分享");
        jumpDialog.onConfirmClickListener(new View.OnClickListener() { // from class: com.seven.movie.player.mvp.ui.fragment.HPlayerFragmentNew.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                StartActivityUtils.userPromotion();
            }
        });
        jumpDialog.onTipCliclistener(null, ChannelInfoMgr.getPaySwitch(), new View.OnClickListener() { // from class: com.seven.movie.player.mvp.ui.fragment.HPlayerFragmentNew.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                EventBus.getDefault().post("", EventBusHub.JUMP_TO_VIP);
            }
        });
    }

    @Override // com.seven.movie.player.mvp.p099ui.fragment.HPlayerFragment, com.seven.movie.player.mvp.contract.HPlayerContract.View
    public void getDetailSuccess(PVideoDetail pVideoDetail) {
        super.getDetailSuccess(pVideoDetail);
        HImageConfig hImageConfig = new HImageConfig(getContext());
        hImageConfig.providerBackColorBg();
        hImageConfig.loadImg(this.hVideoView.ivErrorBg, pVideoDetail.getImgUrl());
        ((HPlayerNewPresenter) this.mPresenter).requestPlayerDetailGame();
    }

    @Override // com.seven.movie.player.mvp.p099ui.fragment.HPlayerFragment, com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
    public boolean onCheckClarity(ResourceEntity resourceEntity) {
        SessionUser sessionUser = SessionManager.getDefault().getSessionUser();
        if (resourceEntity.getResolution() == 1) {
            return true;
        }
        if (sessionUser != null && !"".equals(resourceEntity.getUrl())) {
            if (resourceEntity.getResolution() == 2 && sessionUser.isHdHigh()) {
                return true;
            }
            if (resourceEntity.getResolution() == 3 && sessionUser.isFullHdHigh()) {
                return true;
            }
            if (resourceEntity.getResolution() == 4 && sessionUser.isHigh()) {
                return true;
            }
        }
        this.hVideoView.showPromotionShareDialog("邀请好友注册解锁该画质影片");
        return false;
    }

    @Override // com.seven.movie.player.mvp.p099ui.fragment.HPlayerFragment, com.seven.movie.player.mvp.contract.HPlayerContract.View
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
            } else if (list != null && list.size() > 0 && isShowGame(this.videoDetail.getGameRandomWeight().intValue())) {
                setGameView();
                initAd(this.videoDetail, fetchOrderADByKey);
                this.rivTopAd.setVisibility(8);
                return;
            }
        }
        this.flGame.setVisibility(8);
        initAd(this.videoDetail, fetchOrderADByKey);
    }

    @Override // com.seven.movie.player.mvp.p099ui.fragment.HPlayerFragment, com.seven.movie.player.mvp.contract.HPlayerContract.View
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

    @Override // com.seven.movie.player.mvp.p099ui.fragment.HPlayerFragment, com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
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
        this.mPlayerGameAdapter = new PlayerGameAdapter(new PlayerGameAdapter.GameListener() { // from class: com.seven.movie.player.mvp.ui.fragment.-$$Lambda$HPlayerFragmentNew$BLh9sF_W7GYdVXiovhHFml_DeFA
            @Override // com.seven.movie.player.mvp.p099ui.adapter.PlayerGameAdapter.GameListener
            public final void getGameData(Gamep gamep, int i) {
                HPlayerFragmentNew.this.lambda$initRecyclerView$0$HPlayerFragmentNew(gamep, i);
            }
        });
        int i = 0;
        this.mLayoutManager = new LinearLayoutManager(getHActivity(), 0, false) { // from class: com.seven.movie.player.mvp.ui.fragment.HPlayerFragmentNew.3
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollVertically() {
                return false;
            }
        };
        this.rvGame.setLayoutManager(this.mLayoutManager);
        this.rvGame.setAdapter(this.mPlayerGameAdapter);
        RelativeLayout relativeLayout = this.rlGameMore;
        if (GamePlayerDetailHelper.INSTANCE.getGamePlayerDetailData().size() <= 4) {
            i = 8;
        }
        relativeLayout.setVisibility(i);
        this.mPlayerGameAdapter.setNewData(GamePlayerDetailHelper.INSTANCE.getGamePlayerDetailData());
        this.rvGame.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.seven.movie.player.mvp.ui.fragment.HPlayerFragmentNew.4
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i2) {
                super.onScrollStateChanged(recyclerView, i2);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(@NonNull RecyclerView recyclerView, int i2, int i3) {
                super.onScrolled(recyclerView, i2, i3);
                if ((HPlayerFragmentNew.this.rvGame.getLayoutManager() instanceof LinearLayoutManager) && HPlayerFragmentNew.this.mPlayerGameAdapter.getData().size() >= HPlayerFragmentNew.this.ITEM_COUNT) {
                    if (!recyclerView.canScrollHorizontally(-1)) {
                        HPlayerFragmentNew.this.rlGameMore.setVisibility(0);
                        HPlayerFragmentNew.this.rlGamePre.setVisibility(8);
                    } else if (!recyclerView.canScrollHorizontally(1)) {
                        HPlayerFragmentNew.this.rlGameMore.setVisibility(8);
                        HPlayerFragmentNew.this.rlGamePre.setVisibility(0);
                    } else {
                        HPlayerFragmentNew.this.rlGameMore.setVisibility(0);
                        HPlayerFragmentNew.this.rlGamePre.setVisibility(0);
                    }
                }
            }
        });
        final int dpToPixel = (int) DeviceUtils.dpToPixel(getActivity(), 68.0f);
        this.rlGameMore.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.player.mvp.ui.fragment.HPlayerFragmentNew.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                RecyclerView recyclerView = HPlayerFragmentNew.this.rvGame;
                recyclerView.smoothScrollBy(dpToPixel, (int) recyclerView.getY());
            }
        });
        this.rlGamePre.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.player.mvp.ui.fragment.HPlayerFragmentNew.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                RecyclerView recyclerView = HPlayerFragmentNew.this.rvGame;
                recyclerView.smoothScrollBy(-dpToPixel, (int) recyclerView.getY());
            }
        });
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

    @Override // com.seven.movie.player.mvp.p099ui.fragment.HPlayerFragment, com.seven.movie.player.mvp.contract.HPlayerContract.View
    public void loadWebView(String str, String str2, int i) {
        this.platformCode = str2;
        if (this.mPMWebview == null) {
            this.mPMWebview = new PMWebview(getActivity());
            this.mPMWebview.initJavaScript(1);
            this.flWebView.addView(this.mPMWebview);
        }
        this.gameWebHeight = new GameWebview(getHActivity(), this.mPMWebview, str).getWHeight();
        if (!this.isWebShowing) {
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
        PMWebview pMWebview = this.mPMWebview;
        if (pMWebview != null) {
            pMWebview.setVisibility(z ? 0 : 8);
        }
    }

    @Override // com.seven.movie.player.mvp.p099ui.fragment.HPlayerFragment, com.seven.movie.player.mvp.contract.HPlayerContract.View
    public void closeGame() {
        GamePlayerDetailHelper.INSTANCE.clearGameData(this.mPlayerGameAdapter.getData());
        this.mPlayerGameAdapter.notifyDataSetChanged();
        showWebview(false);
        ((HPlayerNewPresenter) this.mPresenter).exitRecord(this.gameId);
    }

    @Override // com.seven.movie.player.mvp.p099ui.fragment.HPlayerFragment, com.seven.movie.player.mvp.p099ui.fragment.BasePlayerFragment, com.seven.movie.common.base.HLWBaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        P p = this.mPresenter;
        if (((HPlayerNewPresenter) p).isRequesetCloseGame) {
            ((HPlayerNewPresenter) p).exitRecord(this.gameId);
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

    @Override // com.seven.movie.player.mvp.p099ui.fragment.HPlayerFragment, com.seven.movie.player.mvp.contract.HPlayerContract.View
    public void showDialog() {
        this.mLoadingDialog.showDialog();
    }

    @Override // com.seven.movie.player.mvp.p099ui.fragment.HPlayerFragment, com.seven.movie.player.mvp.contract.HPlayerContract.View
    public void dismissDialog() {
        this.mLoadingDialog.dismiss();
    }

    @Override // com.seven.movie.player.mvp.p099ui.fragment.HPlayerFragment, com.seven.movie.player.mvp.p099ui.fragment.BasePlayerFragment, com.seven.movie.player.mvp.p099ui.playercontroller.IVideoViewController
    public void onCloseVideo() {
        super.onCloseVideo();
        clearWebviewData();
    }

    @Override // com.seven.movie.player.mvp.p099ui.fragment.HPlayerFragment, com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
    public void buyVideo(int i) {
        ((HPlayerNewPresenter) this.mPresenter).buyVideo(i);
    }

    @Override // com.seven.movie.player.mvp.p099ui.fragment.HPlayerFragment, com.seven.movie.player.mvp.p099ui.fragment.BasePlayerFragment, com.seven.movie.player.mvp.p099ui.playercontroller.IVideoViewController
    public void onStartPlay(AddressInfoq addressInfoq) {
        super.onStartPlay(addressInfoq);
        showWebview(false);
    }

    public void onStartPlay() {
        if (!getArguments().containsKey(RouterHub.PlayerComponent.ARGS_VIDEO_DETAIL) || !getArguments().containsKey(RouterHub.PlayerComponent.ARGS_VIDEO_ADDRESS)) {
            ((HPlayerFragment) this).playType = getArguments().getInt(RouterHub.PlayerComponent.ARGS_VIDEO_PLAY_TYPE_ID);
            AddressInfoq addressInfoq = new AddressInfoq();
            addressInfoq.setVodId(this.mId);
            addressInfoq.setPlayType(((HPlayerFragment) this).playType);
            onStartPlay(addressInfoq);
            return;
        }
        ((HPlayerFragment) this).playType = getArguments().getInt(RouterHub.PlayerComponent.ARGS_VIDEO_PLAY_TYPE_ID);
        onStartPlay((PVideoDetail) getArguments().getParcelable(RouterHub.PlayerComponent.ARGS_VIDEO_DETAIL), (PVideoAddr) getArguments().getParcelable(RouterHub.PlayerComponent.ARGS_VIDEO_ADDRESS));
    }

    public boolean isFullScreen() {
        HVideoViewNew hVideoViewNew = this.hVideoView;
        return hVideoViewNew != null && hVideoViewNew.isIfCurrentIsFullscreen();
    }

    public void back2Pori() {
        HVideoViewNew hVideoViewNew = this.hVideoView;
        if (hVideoViewNew != null) {
            hVideoViewNew.getBackButton().callOnClick();
        }
    }
}

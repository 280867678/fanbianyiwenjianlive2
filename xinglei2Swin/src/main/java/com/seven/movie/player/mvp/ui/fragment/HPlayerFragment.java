package com.seven.movie.player.mvp.ui.fragment;

import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.launcher.ARouter;
import com.common.use.util.ArrayUtils;
import com.common.use.util.StringUtils;
import com.common.use.util.TimeUtils;
import com.common.use.util.ToastUtils;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.integration.AppManager;
import com.jess.arms.mvp.IPresenter;
import com.jess.arms.utils.DeviceUtils;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.seven.movie.comment.view.VideoCommentView;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commondata.entity.model.VideoExtraInfo;
import com.seven.movie.commonres.adapter.MovieTypeTagAdapter;
import com.seven.movie.commonres.helper.CommonInterface.TabClickCallBack;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.utils.CommonUtils;
import com.seven.movie.commonres.utils.NumberUtils;
import com.seven.movie.commonres.utils.ShareUtils;
import com.seven.movie.commonres.utils.TextStyleUtils;
import com.seven.movie.commonres.widget.MultiStateView;
import com.seven.movie.commonres.widget.RoundedRectangleImageView;
import com.seven.movie.commonres.widget.dialog.JumpDialog;
import com.seven.movie.commonsdk.core.EventBusHub.AD;
import com.seven.movie.commonsdk.core.EventBusHub.PLAY_SCREEN;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.core.RouterHub.ADComponent;
import com.seven.movie.commonsdk.core.RouterHub.HomeComponent;
import com.seven.movie.commonsdk.core.RouterHub.LittleVideoComponent;
import com.seven.movie.commonsdk.core.RouterHub.PlayerComponent;
import com.seven.movie.commonservice.ad.bean.PBootADs;
import com.seven.movie.commonservice.ad.bean.PVideoAddr;
import com.seven.movie.commonservice.ad.bean.PVideoDetail;
import com.seven.movie.commonservice.ad.bean.ResourceEntity;
import com.seven.movie.commonservice.ad.bean.VideoType;
import com.seven.movie.commonservice.ad.service.ADBizService;
import com.seven.movie.commonservice.api.ClientIdentity;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.content.bean.VideoListBean;
import com.seven.movie.commonservice.content.bean.VideoSize;
import com.seven.movie.commonservice.lvideo.service.SharePostService;
import com.seven.movie.commonservice.operation.bean.PlayLog;
import com.seven.movie.commonservice.operation.bean.ShareModule;
import com.seven.movie.commonservice.player.bean.AddressInfoq;
import com.seven.movie.commonservice.user.service.FeedBackServiceBizService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.commonservice.wallet.bean.GameCenterp;
import com.seven.movie.player.R;
import com.seven.movie.player.di.component.DaggerHPlayerComponent;
import com.seven.movie.player.mvp.contract.HPlayerContract$View;
import com.seven.movie.player.mvp.model.PreviewBean;
import com.seven.movie.player.mvp.model.VideoInfo;
import com.seven.movie.player.mvp.ui.adapter.HotspotAdapter;
import com.seven.movie.player.mvp.ui.playercontroller.page.PlayerPageManager;
import com.seven.movie.player.mvp.ui.widget.PlayerBottomView;
import com.seven.movie.player.mvp.ui.widget.PlayerBottomView.DownloadStatus;
import com.seven.movie.player.mvp.ui.widget.PlayerTabView;
import com.seven.movie.player.mvp.ui.widget.dialog.DownLoadDialog;
import com.seven.movie.player.mvp.ui.widget.dialog.FeedBackDialog;
import com.seven.movie.player.mvp.ui.widget.dialog.JoinVipDialog;
import com.seven.movie.player.mvp.ui.widget.dialog.PreviewDialog;
import com.seven.movie.player.mvp.ui.widget.log.RecordPlayerLog;
import com.seven.movie.player.mvp.ui.widget.player.HVideoViewNew;
import com.seven.movie.player.mvp.uitls.PlayerShareUtils;
import com.seven.movie.player.presenter.HPlayerNewPresenter;
import com.shuyu.gsyvideoplayer.GSYVideoManager;
import java.util.ArrayList;
import java.util.List;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;

public class HPlayerFragment extends BasePlayerFragment<HPlayerNewPresenter> implements HPlayerContract$View {
    DownLoadDialog downLoadDialog;
    FeedBackDialog feedBackDialog;
    private FeedBackServiceBizService feedBackServiceBizService;
    FrameLayout flGame;
    FrameLayout flWebView;
    HotspotAdapter hotspotAdapter;
    boolean isSharePlayer = false;
    ImageView ivGameMore;
    ImageView ivGamePre;
    JoinVipDialog joinVipDialog;
    LinearLayout llBottomTag;
    LinearLayout llMovieTag;
    LinearLayout llTitle;
    ADBizService mADService;
    private CommentCtl mCommentCtl;
    public int mId = -1;
    MovieTypeTagAdapter movieTypeTagAdapter;
    MultiStateView multiStateView;
    PopupWindow netLoading;
    NestedScrollView nsvScroll;
    public int playType = 0;
    PlayerBottomView playerBottomView;
    PlayerTabView playerTabView;
    PreviewDialog previewDialog;
    RoundedRectangleImageView rivTopAd;
    RelativeLayout rlGameMore;
    RelativeLayout rlGamePre;
    RecyclerView rvGame;
    RecyclerView rvHotspot;
    RecyclerView rvMovieTag;
    private SharePostService sharePostService;
    private ShareUtils shareUtils;
    SmartRefreshLayout smartRefreshLayout;
    TextView tvMovieIssuer;
    TextView tvMovieNumber;
    TextView tvMovieTitle;
    TextView tvPlayNumber;
    TextView tvTime;
    VideoCommentView vcvCommentView;
    public PVideoDetail videoDetail;

    public void buyVideo(int i) {
    }

    public void closeGame() {
    }

    public void dismissDialog() {
    }

    public void loadWebView(String str, String str2, int i) {
    }

    public void onBuffingUpdate(int i) {
    }

    public void onPlayerPrepared(int i) {
    }

    public void onReadyPlayClick() {
    }

    public void onThrowingOnClick() {
    }

    public void onTryPlay() {
    }

    public void scrollPartPos() {
    }

    public void setData(@Nullable Object obj) {
    }

    public void showDialog() {
    }

    public void showGame(List<GameCenterp> list) {
    }

    public void showGameFail() {
    }

    public void showTVPartList(List<VideoListBean> list) {
    }

    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerHPlayerComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    public void initWidget() {
        super.initWidget();
        this.mADService = (ADBizService) ARouter.getInstance().build(ADComponent.FETCH_AD_SERVICE).navigation();
        this.feedBackServiceBizService = (FeedBackServiceBizService) ARouterUtils.convertServiceForUri(RouterHub.USER_FEEDBACK_SERVICE_MODEL_SERVICEIMPL);
        this.sharePostService = (SharePostService) ARouterUtils.convertServiceForUri(LittleVideoComponent.LVIDEO_SHARE_POST);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.mId = arguments.getInt("args_video_id");
            this.playerIsActivity = arguments.getBoolean(PlayerComponent.ARGS_VIDEO_IS_ACTIVITY);
            this.isOpenComment = arguments.getBoolean(PlayerComponent.ARGS_VIDEO_OPEN_COMMENT);
            this.videoCommentId = arguments.getInt(PlayerComponent.ARGS_VIDEO_COMMENT_ID);
        }
        this.hVideoView.setNormal(this.playerIsActivity);
        this.hVideoView.drawBackView();
        initView();
        setupView();
    }

    public void initPlayer() {
        boolean z = getArguments() != null && getArguments().containsKey(PlayerComponent.ARGS_VIDEO_DETAIL);
        this.isSharePlayer = z;
        PlayerShareUtils.INSTANCE.setPlaying(this.isSharePlayer);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.player);
        linearLayout.removeAllViews();
        if (this.isSharePlayer && PlayerShareUtils.INSTANCE.hasSharePlayer()) {
            this.hVideoView = PlayerShareUtils.INSTANCE.getMPlayer();
            this.hVideoView.setPlayerModel(1);
        } else {
            this.hVideoView = new HVideoViewNew(getContext());
        }
        linearLayout.addView(this.hVideoView);
        this.hVideoView.setVideoAllCallBack(new HPlayerFragment$1(this));
    }

    public void onCloseVideo() {
        this.mId = 0;
        if (this.hVideoView.getCurPosition() >= 0) {
            ((HPlayerNewPresenter) this.mPresenter).addHistory(this.hVideoView.getCurPosition());
        }
        super.onCloseVideo();
    }

    public void onFinishPage() {
        if (this.playerIsActivity) {
            getActivity().finish();
        } else {
            EventBus.getDefault().post(PLAY_SCREEN.CLOSE_VIDEO_FORCE_PAGE, PLAY_SCREEN.CLOSE_VIDEO);
        }
    }

    public void initView() {
        this.playerTabView = (PlayerTabView) this.bottomView.findViewById(R.id.ptv_player_detail_tab);
        this.vcvCommentView = (VideoCommentView) this.bottomView.findViewById(R.id.vcv_player_detail_comment);
        this.playerBottomView = (PlayerBottomView) this.bottomView.findViewById(R.id.pbv_player_detail_ctl);
        this.tvMovieTitle = (TextView) this.bottomView.findViewById(R.id.tv_movie_title);
        this.tvMovieNumber = (TextView) this.bottomView.findViewById(R.id.tv_movie_number);
        this.tvPlayNumber = (TextView) this.bottomView.findViewById(R.id.tv_play_num);
        this.tvTime = (TextView) this.bottomView.findViewById(R.id.tv_time);
        this.llTitle = (LinearLayout) this.bottomView.findViewById(R.id.ll_title);
        this.rivTopAd = (RoundedRectangleImageView) this.bottomView.findViewById(R.id.riv_top_ad);
        this.llBottomTag = (LinearLayout) this.bottomView.findViewById(R.id.ll_bottom_tag);
        this.nsvScroll = (NestedScrollView) this.bottomView.findViewById(R.id.nsv_scroll_view);
        this.smartRefreshLayout = (SmartRefreshLayout) this.bottomView.findViewById(R.id.srl_player_detail);
        this.multiStateView = (MultiStateView) this.bottomView.findViewById(R.id.mv_state);
        this.rvHotspot = (RecyclerView) this.bottomView.findViewById(R.id.rv_player_hotspot);
        this.llMovieTag = (LinearLayout) this.bottomView.findViewById(R.id.ll_movie_tag);
        this.rvMovieTag = (RecyclerView) this.bottomView.findViewById(R.id.rv_movie_tag);
        this.rvGame = (RecyclerView) this.bottomView.findViewById(R.id.rv_game);
        this.flGame = (FrameLayout) this.bottomView.findViewById(R.id.fl_game);
        this.flWebView = (FrameLayout) this.bottomView.findViewById(R.id.fl_webview);
        this.ivGameMore = (ImageView) this.bottomView.findViewById(R.id.iv_game_more);
        this.ivGamePre = (ImageView) this.bottomView.findViewById(R.id.iv_game_pre);
        this.rlGameMore = (RelativeLayout) this.bottomView.findViewById(R.id.rl_game_more);
        this.rlGamePre = (RelativeLayout) this.bottomView.findViewById(R.id.rl_game_pre);
        this.tvMovieIssuer = (TextView) this.bottomView.findViewById(R.id.tv_movie_issuer);
        addListener();
    }

    private void addListener() {
        this.playerTabView.setmOnSelectContent(new HPlayerFragment$2(this));
    }

    public void showErrorView() {
        this.hVideoView.onNoNetwork(null);
        this.multiStateView.setViewState(1);
    }

    protected void performAnim(boolean z, int i, View view) {
        if (z) {
            z = ValueAnimator.ofInt(new int[]{null, i});
        } else {
            z = ValueAnimator.ofInt(new int[]{i, null});
        }
        z.addUpdateListener(new HPlayerFragment$3(this, view));
        z.setDuration(200);
        z.start();
    }

    private void setupView() {
        this.smartRefreshLayout.setEnableRefresh(false);
        this.smartRefreshLayout.setEnableLoadMore(false);
        this.mCommentCtl = new CommentCtl(this.vcvCommentView);
        this.mCommentCtl.setCommentListener(new HPlayerFragment$4(this));
        this.playerBottomView.setmOnPlayerBottomListener(new HPlayerFragment$5(this));
        this.multiStateView.setRefershListener(new -$$Lambda$HPlayerFragment$Wlo1N3MsXYtyj6kY7KEg3bX5XWo(this));
        this.smartRefreshLayout.setOnLoadMoreListener(new HPlayerFragment$6(this));
        this.rvHotspot.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        this.hotspotAdapter = new HotspotAdapter(R.layout.adapter_hotspot);
        this.hotspotAdapter.setOnItemClickListener(new HPlayerFragment$7(this));
        this.rvHotspot.setAdapter(this.hotspotAdapter);
        this.previewDialog = new PreviewDialog(getContext());
        this.previewDialog.setPreviewClick(new HPlayerFragment$8(this));
        this.rvMovieTag.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        this.movieTypeTagAdapter = new MovieTypeTagAdapter(R.layout.item_movie_type_tag);
        this.movieTypeTagAdapter.setItemClickListener(new HPlayerFragment$9(this));
        this.rvMovieTag.setAdapter(this.movieTypeTagAdapter);
    }

    public /* synthetic */ void lambda$setupView$0$HPlayerFragment() {
        AddressInfoq addressInfoq = new AddressInfoq();
        addressInfoq.setPlayType(this.playType);
        addressInfoq.setVodId(this.mId);
        onStartPlay(addressInfoq);
    }

    public void downloadOnClick() {
        ((HPlayerNewPresenter) this.mPresenter).mCacheService.addDownTaskCheck(this.videoDetail.getId(), new HPlayerFragment$10(this));
    }

    public void collectOnClick() {
        boolean isCollect = this.playerBottomView.isCollect();
        int type = this.videoDetail.getType();
        if (type >= 3) {
            type++;
        }
        ((HPlayerNewPresenter) this.mPresenter).doCollect(isCollect, type);
        if ((isCollect ^ 1) != 0) {
            this.playerBottomView.addCollect();
        } else {
            this.playerBottomView.cancelCollect();
        }
    }

    public void showCollectCtl(boolean z) {
        if (z) {
            this.playerBottomView.cancelCollect();
        } else {
            this.playerBottomView.addCollect();
        }
    }

    @Subscriber(tag = "load_complete")
    public void onLoadComplete(String str) {
        this.smartRefreshLayout.finishLoadMoreWithNoMoreData();
        this.smartRefreshLayout.setEnableLoadMore(true);
    }

    @Subscriber(tag = "jump_to_vip")
    public void jumpToVip(String str) {
        doGotoUser();
    }

    public boolean onCheckDoubleSpeed() {
        return this.hVideoView.checkUserPermission("邀请好友注册享受倍速播放视频");
    }

    public boolean onCheckClarity(ResourceEntity resourceEntity) {
        if (resourceEntity.getResolution() == 1) {
            return true;
        }
        return this.hVideoView.checkUserPermission("邀请好友注册解锁该画质影片");
    }

    public boolean isCanReSize() {
        Dialog dialog = this.previewDialog;
        int i = (dialog == null || !dialog.isShowing()) ? 0 : 1;
        return i ^ true;
    }

    public boolean lockChangeSize() {
        return this.hVideoView.getChangeProgress();
    }

    public void lockProgressChange(boolean z) {
        this.hVideoView.lockProgressChange(z);
    }

    private void showLocationShare(String str) {
        String invitationCode = SessionManager.getDefault().getSessionUser().getInvitationCode();
        PVideoDetail videoDetail = ((HPlayerNewPresenter) this.mPresenter).getVideoDetail();
        ((HPlayerNewPresenter) this.mPresenter).queryShareAddr(ShareUtils.getShareHandleContent(str, videoDetail.getId(), videoDetail.getType(), (long) this.hVideoView.getCurPosition(), ClientIdentity.getDefault().getChannel(), invitationCode), videoDetail.getName());
        new ShareModule(videoDetail.getId(), StringUtils.emptyString(videoDetail.getName()), this.hVideoView.getCurPosition() / 1000, videoDetail.getType()).record();
    }

    public void shareUrl(String str) {
        if (this.shareUtils == null) {
            this.shareUtils = new ShareUtils();
        }
        this.shareUtils.Share(getContext(), str);
    }

    public void onDestroy() {
        super.onDestroy();
        ShareUtils shareUtils = this.shareUtils;
        if (shareUtils != null) {
            shareUtils.onDestroy();
        }
    }

    public void onStartPlay(AddressInfoq addressInfoq) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onStartPlay:");
        stringBuilder.append(addressInfoq.getVodId());
        stringBuilder.append(" mId:");
        stringBuilder.append(this.mId);
        Log.i("addHistory", stringBuilder.toString());
        if (this.mId != addressInfoq.getVodId() && this.hVideoView.getCurPosition() >= 0) {
            ((HPlayerNewPresenter) this.mPresenter).addHistory(this.hVideoView.getCurPosition());
        }
        this.videoDetail = null;
        this.mId = addressInfoq.getVodId();
        this.playType = addressInfoq.getPlayType();
        this.hVideoView.setIvLogo();
        this.hVideoView.resetParams();
        this.hVideoView.release();
        this.multiStateView.setViewState(3);
        ((HPlayerNewPresenter) this.mPresenter).readyGetVideoDetail(addressInfoq);
    }

    public void onStartPlay(PVideoDetail pVideoDetail, PVideoAddr pVideoAddr) {
        this.videoDetail = pVideoDetail;
        this.mId = pVideoDetail.getId();
        this.hVideoView.setIvLogo();
        ((HPlayerNewPresenter) this.mPresenter).readyGetVideoDetail(pVideoDetail, pVideoAddr);
    }

    public void resetUI() {
        this.hVideoView.onNormal();
    }

    public void setExtraInfo(VideoExtraInfo videoExtraInfo) {
        ((HPlayerNewPresenter) this.mPresenter).setVideoExtraInfo(videoExtraInfo);
    }

    public int initBottomView() {
        return R.layout.fragment_hplayer;
    }

    public void onViewWillAppear() {
        super.onViewWillAppear();
    }

    public void onNetWork() {
        if (this.videoDetail != null) {
            this.hVideoView.onNormal(true);
        } else if (this.mId > 0) {
            AddressInfoq addressInfoq = new AddressInfoq();
            addressInfoq.setPlayType(this.playType);
            addressInfoq.setVodId(this.mId);
            onStartPlay(addressInfoq);
        }
    }

    public void noNetWork() {
        this.hVideoView.onNoNetwork(null);
    }

    public void getDetailSuccess(PVideoDetail pVideoDetail) {
        this.videoDetail = pVideoDetail;
        this.mCommentCtl.init();
        this.playerTabView.initData();
        this.playerTabView.showTabVideo();
        if (this.isOpenComment) {
            this.playerTabView.showTabComment();
        }
        this.playerTabView.showCommentCount(pVideoDetail.getCommentCount());
        this.playerBottomView.setCollect(pVideoDetail.isLike(), pVideoDetail.getFavoritesCount());
        if (pVideoDetail.getHeaderVodInfo() != null && StringUtils.isNotEmpty(pVideoDetail.getHeaderVodInfo().getVodHeaderUrl())) {
            this.hVideoView.setHeaderVodInfo(pVideoDetail.getHeaderVodInfo());
        }
        VideoInfo videoInfo = new VideoInfo();
        videoInfo.setLike(((HPlayerNewPresenter) this.mPresenter).getVideoDetail().isIsLike());
        videoInfo.setVideoType(((HPlayerNewPresenter) this.mPresenter).getVideoDetail().getType());
        videoInfo.setVideoPageList(((HPlayerNewPresenter) this.mPresenter).getVideoDetail().getEpisodeTabList());
        videoInfo.setVideoList(((HPlayerNewPresenter) this.mPresenter).getVideoDetail().getEpisodeList());
        setVideoInfo(videoInfo);
        TextStyleUtils.setIssuerText(this.tvMovieIssuer, this.tvMovieTitle, "", pVideoDetail.getName());
        this.titleLabel0.setText(pVideoDetail.getName());
        TextView textView = this.tvPlayNumber;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("播放：");
        stringBuilder.append(NumberUtils.formatNumberToWan2(pVideoDetail.getTotalPlayNum()));
        textView.setText(stringBuilder.toString());
        this.tvPlayNumber.setVisibility(ChannelInfoMgr.getShowPlayNum() ? 0 : 8);
        if (pVideoDetail.getUpTimeStr() > 0) {
            this.tvTime.setText(TimeUtils.getTimeString((long) pVideoDetail.getUpTimeStr()));
            this.tvTime.setVisibility(0);
        } else {
            this.tvTime.setVisibility(8);
        }
        if (StringUtils.isNotEmpty(pVideoDetail.getVodNumber())) {
            textView = this.tvMovieNumber;
            stringBuilder = new StringBuilder();
            stringBuilder.append("番号：");
            stringBuilder.append(pVideoDetail.getVodNumber());
            textView.setText(stringBuilder.toString());
            this.tvMovieNumber.setVisibility(0);
        } else {
            this.tvMovieNumber.setVisibility(8);
        }
        HLWBaseFragment hLWBaseFragment = (HLWBaseFragment) ARouter.getInstance().build(HomeComponent.ACTRESS_VIDEO_INFO_FRAGMENT).navigation();
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList(HomeComponent.ARGS_FEMALE_LIST, pVideoDetail.getFemaleList());
        bundle.putBoolean(PlayerComponent.ARGS_VIDEO_IS_ACTIVITY, this.playerIsActivity);
        bundle.putInt("args_video_id", pVideoDetail.getId());
        bundle.putBoolean(HomeComponent.ARGS_VODNUMBER, StringUtils.isNotEmpty(pVideoDetail.getVodNumber()));
        bundle.putParcelable(HomeComponent.ARGS_UP_INFO, pVideoDetail.getUpIdInfo());
        if (pVideoDetail.getIssueResult() != null) {
            bundle.putParcelable(HomeComponent.ARGS_ISSUE_INFO, pVideoDetail.getIssueResult());
        }
        bundle.putBoolean(HomeComponent.ARGS_IS_THIRD_PARTY_VIDEO, pVideoDetail.isThirdpartyVideoRecommandList());
        hLWBaseFragment.setArguments(bundle);
        getChildFragmentManager().beginTransaction().replace(R.id.ll_bottom_tag, hLWBaseFragment).commit();
        this.nsvScroll.smoothScrollTo(0, 0);
        this.multiStateView.setViewState(0);
        this.previewDialog.setData(pVideoDetail.getPreviewJpg());
        showPreviewJpg(false);
        if (ArrayUtils.isEmpty(pVideoDetail.getTypeList())) {
            this.llMovieTag.setVisibility(8);
        } else {
            this.llMovieTag.setVisibility(0);
            this.movieTypeTagAdapter.setNewData(pVideoDetail.getTypeList());
        }
        this.hVideoView.initCover(pVideoDetail.getImgUrl());
    }

    public void showPreviewJpg(boolean z) {
        if (z) {
            this.videoDetail.setCanPlay(true);
        }
        this.hotspotAdapter.setJpgData(((HPlayerNewPresenter) this.mPresenter).getVideoDetail().getPreviewJpg());
        if (this.videoDetail.showPreviewJpg()) {
            this.rvHotspot.setVisibility(0);
        } else {
            this.rvHotspot.setVisibility(8);
        }
        this.rvHotspot.scrollToPosition(0);
    }

    public void onRefresh() {
        AddressInfoq addressInfoq = new AddressInfoq();
        addressInfoq.setVodId(this.mId);
        addressInfoq.setPlayType(this.playType);
        onStartPlay(addressInfoq);
    }

    public void onAdsCLick() {
        if (((HPlayerNewPresenter) this.mPresenter).getBootADs() != null) {
            PBootADs bootADs = ((HPlayerNewPresenter) this.mPresenter).getBootADs();
            bootADs.setFromVideo(bootADs.getTargetType() == 4);
            EventBus.getDefault().post(bootADs, AD.CLICK_BOOT_ADS);
        }
    }

    public void onOtherAdsCLick() {
        if (((HPlayerNewPresenter) this.mPresenter).getOtherBootADs() != null) {
            PBootADs otherBootADs = ((HPlayerNewPresenter) this.mPresenter).getOtherBootADs();
            otherBootADs.setFromVideo(otherBootADs.getTargetType() == 4);
            EventBus.getDefault().post(otherBootADs, AD.CLICK_BOOT_ADS);
        }
    }

    public boolean checkPlayerStateCanPlay() {
        return PlayerPageManager.getInstance().getPlayerStatus() != 0;
    }

    public boolean isCanPlay() {
        return ((HPlayerNewPresenter) this.mPresenter).isCanPlay();
    }

    public void getPlayAddressSuccess(PVideoAddr pVideoAddr, int i) {
        if (i > 0) {
            this.hVideoView.setLastPosition(i);
        }
        this.hVideoView.setIpfsMapBean(pVideoAddr.getIpfsMap());
        this.hVideoView.setVideoDetail(this.videoDetail);
        this.hVideoView.setRotate(pVideoAddr.getRotate());
        if (this.isSharePlayer == 0) {
            setVideoResources(pVideoAddr, ((HPlayerNewPresenter) this.mPresenter).getVideoDetail() != 0 ? StringUtils.emptyString(((HPlayerNewPresenter) this.mPresenter).getVideoDetail().getName()) : "");
        }
        if (this.videoDetail != 0) {
            i = getVideoInfo();
            PreviewBean previewBean = new PreviewBean();
            previewBean.setpVideoAddr(pVideoAddr);
            pVideoAddr = new StringBuilder();
            pVideoAddr.append(this.videoDetail.getId());
            pVideoAddr.append("_");
            IPresenter iPresenter = this.mPresenter;
            pVideoAddr.append(((HPlayerNewPresenter) iPresenter).playBean != null ? ((HPlayerNewPresenter) iPresenter).playBean.getId() : 0);
            previewBean.setVideoId(pVideoAddr.toString());
            i.setPreviewBean(previewBean);
        }
    }

    public void setPreviewData() {
        VideoInfo videoInfo = getVideoInfo();
        PreviewBean previewBean = new PreviewBean();
        previewBean.setpVideoAddr(((HPlayerNewPresenter) this.mPresenter).getpVideoAddr());
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.videoDetail.getId());
        stringBuilder.append("_");
        IPresenter iPresenter = this.mPresenter;
        stringBuilder.append(((HPlayerNewPresenter) iPresenter).playBean != null ? ((HPlayerNewPresenter) iPresenter).playBean.getId() : 0);
        previewBean.setVideoId(stringBuilder.toString());
        videoInfo.setPreviewBean(previewBean);
    }

    public void toReadyPlay(String str, String str2) {
        this.hVideoView.initReadyPlay(str, str2, "");
    }

    public void restartPlay(int i) {
        AddressInfoq addressInfoq = new AddressInfoq();
        addressInfoq.setVodId(i);
        addressInfoq.setPlayType(this.playType);
        onStartPlay(addressInfoq);
    }

    public void setVideoTitle(String str) {
        this.hVideoView.setTitle(str);
    }

    public void reloadPlayAddressSuccess(PVideoAddr pVideoAddr) {
        this.hVideoView.updateVideoAddr(pVideoAddr.getVideoRes());
        if (this.hVideoView.isNoVip() != null) {
            getPlayAddressSuccess(((HPlayerNewPresenter) this.mPresenter).getpVideoAddr(), 0);
        }
    }

    public void getDownloadSuccess(int i, List<PVideoAddr> list) {
        if (ArrayUtils.isEmpty(list) == 0) {
        }
    }

    public void doFeedBackSuccess(Object obj) {
        Toast.makeText(getContext(), "提交成功", 0).show();
    }

    public void getPlayAddressFail(String str) {
        noVip();
        this.hVideoView.onNoVip();
    }

    public void onPlayerError(String str) {
        this.hVideoView.onNoNetwork(getString(R.string.hplayer_server_error));
    }

    public void getDownloadFail() {
        jumpVip();
    }

    public void initAd(PVideoDetail pVideoDetail, PBootADs pBootADs) {
        if (pBootADs == null) {
            this.rivTopAd.setVisibility(8);
        } else {
            this.rivTopAd.setVisibility(0);
            this.rivTopAd.setmRadius((int) DeviceUtils.dpToPixel(getContext(), 4.0f));
            HImageConfig hImageConfig = new HImageConfig(getContext());
            hImageConfig.providerPlaceholderPosterHorizontal();
            hImageConfig.loadRounderImage(this.rivTopAd, pBootADs.getThumbnailUrl(), 4);
            this.rivTopAd.setOnClickListener(new HPlayerFragment$11(this, pBootADs));
        }
        pBootADs = this.mADService.fetchOrderADByKey(pVideoDetail.getPlayPause());
        if (pBootADs == null) {
            this.hVideoView.setAdModel(false);
        } else {
            setAdsUrl(HImageConfig.getImgUrlOutside(pBootADs.getThumbnailUrl()));
            ((HPlayerNewPresenter) this.mPresenter).setBootADs(pBootADs);
        }
        pVideoDetail = this.mADService.fetchOrderADByKey(pVideoDetail.getPlayInsert());
        if (pVideoDetail == null) {
            this.hVideoView.setOtherAdModel(false);
            return;
        }
        setOtherAdsUrl(HImageConfig.getImgUrlOutside(pVideoDetail.getThumbnailUrl()), ((HPlayerNewPresenter) this.mPresenter).getVideoDetail().getHowTimeShow());
        ((HPlayerNewPresenter) this.mPresenter).setOtherBootADs(pVideoDetail);
    }

    public void jumpVip() {
        Dialog jumpDialog = new JumpDialog(getActivity());
        jumpDialog.show();
        jumpDialog.setOnlyContent("邀请好友注册享受超清下载");
        jumpDialog.setRightText("立即分享");
        jumpDialog.onConfirmClickListener(new HPlayerFragment$12(this));
        jumpDialog.onTipCliclistener(null, ChannelInfoMgr.getPaySwitch(), new HPlayerFragment$13(this));
    }

    public void doGotoUser() {
        if (this.hVideoView.isIfCurrentIsFullscreen()) {
            EventBus.getDefault().post("", PLAY_SCREEN.FULL_TO_NORMAL);
            new Handler().postDelayed(-$$Lambda$HPlayerFragment$i95lwoYQU_IwfSkz1oemW2oXFXE.INSTANCE, 600);
            return;
        }
        StartActivityUtils.promotionVIPBuy();
    }

    public String provideResource(int i) {
        return ((HPlayerNewPresenter) this.mPresenter).provideUrl(i);
    }

    public String fetchVideoInfo() {
        IPresenter iPresenter = this.mPresenter;
        if (iPresenter != null) {
            if (((HPlayerNewPresenter) iPresenter).getpVideoAddr() != null) {
                return ((HPlayerNewPresenter) this.mPresenter).getpVideoAddr().toString();
            }
        }
        return "";
    }

    public Context provideContext() {
        return getContext();
    }

    public void refreshDownloadStatus(int i) {
        if (!((HPlayerNewPresenter) this.mPresenter).getVideoDetail().isIsDownload()) {
            setIvDownloadState(DownloadStatus.DISABLED);
        } else if (i == -1) {
            setIvDownloadState(DownloadStatus.NORMAL);
        } else if (i != 7) {
            setIvDownloadState(DownloadStatus.DOWNLOADING);
        } else {
            setIvDownloadState(DownloadStatus.DOWNLOADED);
        }
    }

    public void queryLikeBack(int i, boolean z) {
        if (z) {
            boolean z2 = false;
            this.videoDetail.setHasLike(i == 1);
            z = this.videoDetail;
            if (i == 2) {
                z2 = true;
            }
            z.setHasNoLike(z2);
            ToastUtils.showShort(i == 1 ? "点赞成功" : "点踩成功");
        }
    }

    public void setIvDownloadState(DownloadStatus downloadStatus) {
        this.playerBottomView.showDownloadStatus(downloadStatus);
    }

    public void onShareClick() {
        showLocationShare(((HPlayerNewPresenter) this.mPresenter).getVideoDetail().getShareHtmlAddr());
    }

    public void onErrorClick() {
        PVideoDetail pVideoDetail = this.videoDetail;
        if (pVideoDetail != null) {
            String str = "影片";
            this.feedBackServiceBizService.validateWorkOrder(7, str, true, pVideoDetail.getId(), this.videoDetail.getName(), "", 0, RecordPlayerLog.INSTANCE.fetchPlayerLog());
        }
    }

    public void onCollectClick() {
        collectOnClick();
    }

    public void onTabClick(int i, TabClickCallBack tabClickCallBack) {
        ((HPlayerNewPresenter) this.mPresenter).getEpisodePageData(i, tabClickCallBack);
    }

    public void onEpisodeClick(VideoListBean videoListBean, int i) {
        ((HPlayerNewPresenter) this.mPresenter).changeVideoId(videoListBean, i);
    }

    public void onTvNext() {
        ((HPlayerNewPresenter) this.mPresenter).checkAutoPlay(true);
    }

    public void freeWatchVideo(String str) {
        List arrayList = new ArrayList();
        String emptyString = StringUtils.emptyString(((HPlayerNewPresenter) this.mPresenter).getVideoDetail().getName());
        arrayList.add(new ResourceEntity("试看", SessionManager.getDefault().getVideoHost(str), 0, 5));
        PVideoAddr pVideoAddr = new PVideoAddr();
        VideoType videoType = new VideoType();
        videoType.setFree(str);
        pVideoAddr.setM3u8FormatMap(videoType);
        str = new VideoSize();
        str.setFree(Integer.valueOf(0));
        pVideoAddr.setSizeMap(str);
        ((HPlayerNewPresenter) this.mPresenter).setpVideoAddr(pVideoAddr);
        this.hVideoView.setResourceAndPlay(arrayList, emptyString, null, true);
    }

    public void autoComplete() {
        IPresenter iPresenter = this.mPresenter;
        if (iPresenter == null) {
            return;
        }
        if (((HPlayerNewPresenter) iPresenter).getVideoDetail() != null) {
            if (((HPlayerNewPresenter) this.mPresenter).getVideoDetail().isPaidVideo()) {
                this.hVideoView.showFreeTryPlay(((HPlayerNewPresenter) this.mPresenter).getVideoDetail(), 2);
            }
        }
    }

    public PlayLog getMyPlayLog() {
        IPresenter iPresenter = this.mPresenter;
        if (iPresenter == null || ((HPlayerNewPresenter) iPresenter).getVideoDetail() == null) {
            return new PlayLog();
        }
        return ((HPlayerNewPresenter) this.mPresenter).getVideoDetail().toPlayLog((long) GSYVideoManager.instance().playRecord().getPlayDuration(), GSYVideoManager.instance().playRecord().getStartTime(), StringUtils.emptyString(((HPlayerNewPresenter) this.mPresenter).searchKey));
    }

    public PVideoDetail getVideoMyDetail() {
        IPresenter iPresenter = this.mPresenter;
        if (iPresenter == null) {
            return null;
        }
        return ((HPlayerNewPresenter) iPresenter).getVideoDetail();
    }

    public void onPause() {
        super.onPause();
        if (PlayerPageManager.getInstance().getPlayerStatus() != 0) {
            this.hVideoView.onVideoPause();
        }
    }

    public void onResume() {
        super.onResume();
        if (!(!this.playerIsActivity || this.isUILoadFinish || this.hVideoView.isIfCurrentIsFullscreen())) {
            portraitModel();
        }
        if (PlayerPageManager.getInstance().getPlayerStatus() != 0) {
            if (this.hVideoView.isNoVip() && PlayerPageManager.getInstance().getPlayerStatus() != 3 && ((HPlayerNewPresenter) this.mPresenter).isReloadLogin()) {
                getPlayAddressSuccess(((HPlayerNewPresenter) this.mPresenter).getpVideoAddr(), 0);
            } else if (this.hVideoView.getPlayerState() != -1) {
                if (this.hVideoView.getCurrentState() == 2) {
                    this.hVideoView.setStateAndUi(5);
                }
                this.hVideoView.onVideoResume(false);
                this.isUILoadFinish = true;
            }
        }
    }

    public void resetPlayer() {
        this.hVideoView.resetParams();
        this.hVideoView.release();
    }

    public void showSmallLoadingView(boolean z) {
        if (z) {
            z = this.netLoading;
            if (z) {
                z.dismiss();
            }
            this.netLoading = CommonUtils.createLoadingDialog(this.mContext);
            z = this.netLoading;
            z.showAtLocation(z.getContentView(), 17, 0, 0);
            return;
        }
        z = this.netLoading;
        if (z) {
            z.dismiss();
        }
    }

    public void updateVideoInfo() {
        getVideoInfo().setVideoList(((HPlayerNewPresenter) this.mPresenter).getVideoDetail().getEpisodeList());
    }

    public void toReadyFreeTryPlay(PVideoDetail pVideoDetail) {
        this.hVideoView.showFreeTryPlay(pVideoDetail, 1);
    }

    public void showNoWatchTimeTips() {
        Dialog jumpDialog = new JumpDialog(AppManager.getAppManager().getTopActivity());
        jumpDialog.show();
        jumpDialog.setOnlyContent("观影次数已用完?\n邀请好友注册享受更多权益");
        jumpDialog.setRightText("立即分享");
        jumpDialog.onConfirmClickListener(new HPlayerFragment$14(this));
        jumpDialog.onTipCliclistener(null, ChannelInfoMgr.getPaySwitch(), new HPlayerFragment$15(this));
    }

    @Subscriber(tag = "open_login_dialog")
    public void openLoginDialog(String str) {
        this.hVideoView.showUserLoadingDialog();
    }
}

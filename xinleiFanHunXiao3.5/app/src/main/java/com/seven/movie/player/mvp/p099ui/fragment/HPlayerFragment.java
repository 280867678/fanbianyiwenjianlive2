package com.seven.movie.player.mvp.p099ui.fragment;

import android.animation.ValueAnimator;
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
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.common.use.delayclick.HOnClickListener;
import com.common.use.util.ArrayUtils;
import com.common.use.util.StringUtils;
import com.common.use.util.TimeUtils;
import com.common.use.util.ToastUtils;
import com.jess.arms.base.BaseFragment;
import com.jess.arms.integration.AppManager;
import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.utils.DeviceUtils;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnLoadMoreListener;
import com.seven.movie.comment.view.VideoCommentView;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commondata.entity.PagerData;
import com.seven.movie.commondata.entity.model.VideoExtraInfo;
import com.seven.movie.commonres.adapter.MovieTypeTagAdapter;
import com.seven.movie.commonres.helper.CommonInterface;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.utils.CommonUtils;
import com.seven.movie.commonres.utils.NumberUtils;
import com.seven.movie.commonres.utils.ShareUtils;
import com.seven.movie.commonres.utils.TextStyleUtils;
import com.seven.movie.commonres.widget.MultiStateView;
import com.seven.movie.commonres.widget.RoundedRectangleImageView;
import com.seven.movie.commonres.widget.dialog.JumpDialog;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.api.ClientIdentity;
import com.seven.movie.commonservice.cache.service.PermissionCheckInterface;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.content.bean.TypeBean;
import com.seven.movie.commonservice.content.bean.VideoListBean;
import com.seven.movie.commonservice.content.bean.VideoSize;
import com.seven.movie.commonservice.lvideo.service.SharePostService;
import com.seven.movie.commonservice.operation.bean.PlayLog;
import com.seven.movie.commonservice.operation.bean.ShareModule;
import com.seven.movie.commonservice.p069ad.bean.PBootADs;
import com.seven.movie.commonservice.p069ad.bean.PVideoAddr;
import com.seven.movie.commonservice.p069ad.bean.PVideoDetail;
import com.seven.movie.commonservice.p069ad.bean.ResourceEntity;
import com.seven.movie.commonservice.p069ad.bean.VideoType;
import com.seven.movie.commonservice.p069ad.service.ADBizService;
import com.seven.movie.commonservice.player.bean.AddressInfoq;
import com.seven.movie.commonservice.user.service.FeedBackServiceBizService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.commonservice.wallet.bean.GameCenterp;
import com.seven.movie.player.C5255R;
import com.seven.movie.player.mvp.contract.HPlayerContract;
import com.seven.movie.player.mvp.model.PreviewBean;
import com.seven.movie.player.mvp.model.VideoInfo;
import com.seven.movie.player.mvp.p099ui.adapter.HotspotAdapter;
import com.seven.movie.player.mvp.p099ui.fragment.CommentCtl;
import com.seven.movie.player.mvp.p099ui.playercontroller.page.PlayerPageManager;
import com.seven.movie.player.mvp.p099ui.widget.PlayerBottomView;
import com.seven.movie.player.mvp.p099ui.widget.PlayerTabView;
import com.seven.movie.player.mvp.p099ui.widget.dialog.DownLoadDialog;
import com.seven.movie.player.mvp.p099ui.widget.dialog.FeedBackDialog;
import com.seven.movie.player.mvp.p099ui.widget.dialog.JoinVipDialog;
import com.seven.movie.player.mvp.p099ui.widget.dialog.PreviewDialog;
import com.seven.movie.player.mvp.p099ui.widget.log.RecordPlayerLog;
import com.seven.movie.player.mvp.p099ui.widget.player.HVideoViewNew;
import com.seven.movie.player.mvp.uitls.PlayerShareUtils;
import com.seven.movie.player.p098di.component.DaggerHPlayerComponent;
import com.seven.movie.player.presenter.HPlayerNewPresenter;
import com.shuyu.gsyvideoplayer.GSYVideoManager;
import com.shuyu.gsyvideoplayer.listener.VideoAllCallBack;
import java.util.ArrayList;
import java.util.List;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;

/* renamed from: com.seven.movie.player.mvp.ui.fragment.HPlayerFragment */
/* loaded from: classes.dex */
public class HPlayerFragment extends BasePlayerFragment<HPlayerNewPresenter> implements HPlayerContract.View {
    DownLoadDialog downLoadDialog;
    FeedBackDialog feedBackDialog;
    private FeedBackServiceBizService feedBackServiceBizService;
    FrameLayout flGame;
    FrameLayout flWebView;
    HotspotAdapter hotspotAdapter;
    ImageView ivGameMore;
    ImageView ivGamePre;
    JoinVipDialog joinVipDialog;
    LinearLayout llBottomTag;
    LinearLayout llMovieTag;
    LinearLayout llTitle;
    ADBizService mADService;
    private CommentCtl mCommentCtl;
    MovieTypeTagAdapter movieTypeTagAdapter;
    MultiStateView multiStateView;
    PopupWindow netLoading;
    NestedScrollView nsvScroll;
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
    public int mId = -1;
    public int playType = 0;
    boolean isSharePlayer = false;

    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
    public void buyVideo(int i) {
    }

    @Override // com.seven.movie.player.mvp.contract.HPlayerContract.View
    public void closeGame() {
    }

    @Override // com.seven.movie.player.mvp.contract.HPlayerContract.View
    public void dismissDialog() {
    }

    @Override // com.seven.movie.player.mvp.contract.HPlayerContract.View
    public void loadWebView(String str, String str2, int i) {
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
    public void onBuffingUpdate(int i) {
    }

    @Override // com.seven.movie.player.mvp.p099ui.fragment.BasePlayerFragment
    public void onPlayerPrepared(int i) {
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
    public void onReadyPlayClick() {
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
    public void onThrowingOnClick() {
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
    public void onTryPlay() {
    }

    @Override // com.seven.movie.player.mvp.contract.HPlayerContract.View
    public void scrollPartPos() {
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
    }

    @Override // com.seven.movie.player.mvp.contract.HPlayerContract.View
    public void showDialog() {
    }

    @Override // com.seven.movie.player.mvp.contract.HPlayerContract.View
    public void showGame(List<GameCenterp> list) {
    }

    @Override // com.seven.movie.player.mvp.contract.HPlayerContract.View
    public void showGameFail() {
    }

    @Override // com.seven.movie.player.mvp.contract.HPlayerContract.View
    public void showTVPartList(List<VideoListBean> list) {
    }

    @Override // com.seven.movie.player.mvp.p099ui.fragment.BasePlayerFragment, com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerHPlayerComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.seven.movie.player.mvp.p099ui.fragment.BasePlayerFragment, com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
        this.mADService = (ADBizService) ARouter.getInstance().build(RouterHub.ADComponent.FETCH_AD_SERVICE).navigation();
        this.feedBackServiceBizService = (FeedBackServiceBizService) ARouterUtils.convertServiceForUri(RouterHub.USER_FEEDBACK_SERVICE_MODEL_SERVICEIMPL);
        this.sharePostService = (SharePostService) ARouterUtils.convertServiceForUri(RouterHub.LittleVideoComponent.LVIDEO_SHARE_POST);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.mId = arguments.getInt("args_video_id");
            this.playerIsActivity = arguments.getBoolean(RouterHub.PlayerComponent.ARGS_VIDEO_IS_ACTIVITY);
            this.isOpenComment = arguments.getBoolean(RouterHub.PlayerComponent.ARGS_VIDEO_OPEN_COMMENT);
            this.videoCommentId = arguments.getInt(RouterHub.PlayerComponent.ARGS_VIDEO_COMMENT_ID);
        }
        this.hVideoView.setNormal(this.playerIsActivity);
        this.hVideoView.drawBackView();
        initView();
        setupView();
    }

    @Override // com.seven.movie.player.mvp.p099ui.fragment.BasePlayerFragment
    public void initPlayer() {
        this.isSharePlayer = getArguments() != null && getArguments().containsKey(RouterHub.PlayerComponent.ARGS_VIDEO_DETAIL);
        PlayerShareUtils.INSTANCE.setPlaying(this.isSharePlayer);
        LinearLayout linearLayout = (LinearLayout) findViewById(C5255R.C5260id.player);
        linearLayout.removeAllViews();
        if (!this.isSharePlayer || !PlayerShareUtils.INSTANCE.hasSharePlayer()) {
            this.hVideoView = new HVideoViewNew(getContext());
        } else {
            this.hVideoView = PlayerShareUtils.INSTANCE.getMPlayer();
            this.hVideoView.setPlayerModel(1);
        }
        linearLayout.addView(this.hVideoView);
        this.hVideoView.setVideoAllCallBack(new VideoAllCallBack() { // from class: com.seven.movie.player.mvp.ui.fragment.HPlayerFragment.1
            @Override // com.shuyu.gsyvideoplayer.listener.VideoAllCallBack
            public /* synthetic */ void onAutoComplete(String str, Object... objArr) {
                VideoAllCallBack.CC.$default$onAutoComplete(this, str, objArr);
            }

            @Override // com.shuyu.gsyvideoplayer.listener.VideoAllCallBack
            public /* synthetic */ void onClickBlank(String str, Object... objArr) {
                VideoAllCallBack.CC.$default$onClickBlank(this, str, objArr);
            }

            @Override // com.shuyu.gsyvideoplayer.listener.VideoAllCallBack
            public /* synthetic */ void onClickBlankFullscreen(String str, Object... objArr) {
                VideoAllCallBack.CC.$default$onClickBlankFullscreen(this, str, objArr);
            }

            @Override // com.shuyu.gsyvideoplayer.listener.VideoAllCallBack
            public /* synthetic */ void onClickResume(String str, Object... objArr) {
                VideoAllCallBack.CC.$default$onClickResume(this, str, objArr);
            }

            @Override // com.shuyu.gsyvideoplayer.listener.VideoAllCallBack
            public /* synthetic */ void onClickResumeFullscreen(String str, Object... objArr) {
                VideoAllCallBack.CC.$default$onClickResumeFullscreen(this, str, objArr);
            }

            @Override // com.shuyu.gsyvideoplayer.listener.VideoAllCallBack
            public /* synthetic */ void onClickSeekbar(String str, Object... objArr) {
                VideoAllCallBack.CC.$default$onClickSeekbar(this, str, objArr);
            }

            @Override // com.shuyu.gsyvideoplayer.listener.VideoAllCallBack
            public /* synthetic */ void onClickSeekbarFullscreen(String str, Object... objArr) {
                VideoAllCallBack.CC.$default$onClickSeekbarFullscreen(this, str, objArr);
            }

            @Override // com.shuyu.gsyvideoplayer.listener.VideoAllCallBack
            public /* synthetic */ void onClickStartError(String str, Object... objArr) {
                VideoAllCallBack.CC.$default$onClickStartError(this, str, objArr);
            }

            @Override // com.shuyu.gsyvideoplayer.listener.VideoAllCallBack
            public /* synthetic */ void onClickStartIcon(String str, Object... objArr) {
                VideoAllCallBack.CC.$default$onClickStartIcon(this, str, objArr);
            }

            @Override // com.shuyu.gsyvideoplayer.listener.VideoAllCallBack
            public /* synthetic */ void onClickStartThumb(String str, Object... objArr) {
                VideoAllCallBack.CC.$default$onClickStartThumb(this, str, objArr);
            }

            @Override // com.shuyu.gsyvideoplayer.listener.VideoAllCallBack
            public /* synthetic */ void onClickStop(String str, Object... objArr) {
                VideoAllCallBack.CC.$default$onClickStop(this, str, objArr);
            }

            @Override // com.shuyu.gsyvideoplayer.listener.VideoAllCallBack
            public /* synthetic */ void onClickStopFullscreen(String str, Object... objArr) {
                VideoAllCallBack.CC.$default$onClickStopFullscreen(this, str, objArr);
            }

            @Override // com.shuyu.gsyvideoplayer.listener.VideoAllCallBack
            public /* synthetic */ void onComplete(String str, Object... objArr) {
                VideoAllCallBack.CC.$default$onComplete(this, str, objArr);
            }

            @Override // com.shuyu.gsyvideoplayer.listener.VideoAllCallBack
            public /* synthetic */ void onEnterFullscreen(String str, Object... objArr) {
                VideoAllCallBack.CC.$default$onEnterFullscreen(this, str, objArr);
            }

            @Override // com.shuyu.gsyvideoplayer.listener.VideoAllCallBack
            public /* synthetic */ void onEnterSmallWidget(String str, Object... objArr) {
                VideoAllCallBack.CC.$default$onEnterSmallWidget(this, str, objArr);
            }

            @Override // com.shuyu.gsyvideoplayer.listener.VideoAllCallBack
            public /* synthetic */ void onPlayError(String str, Object... objArr) {
                VideoAllCallBack.CC.$default$onPlayError(this, str, objArr);
            }

            @Override // com.shuyu.gsyvideoplayer.listener.VideoAllCallBack
            public /* synthetic */ void onPrepared(String str, Object... objArr) {
                VideoAllCallBack.CC.$default$onPrepared(this, str, objArr);
            }

            @Override // com.shuyu.gsyvideoplayer.listener.VideoAllCallBack
            public /* synthetic */ void onQuitFullscreen(String str, Object... objArr) {
                VideoAllCallBack.CC.$default$onQuitFullscreen(this, str, objArr);
            }

            @Override // com.shuyu.gsyvideoplayer.listener.VideoAllCallBack
            public /* synthetic */ void onQuitSmallWidget(String str, Object... objArr) {
                VideoAllCallBack.CC.$default$onQuitSmallWidget(this, str, objArr);
            }

            @Override // com.shuyu.gsyvideoplayer.listener.VideoAllCallBack
            public /* synthetic */ void onStartPrepared(String str, Object... objArr) {
                VideoAllCallBack.CC.$default$onStartPrepared(this, str, objArr);
            }

            @Override // com.shuyu.gsyvideoplayer.listener.VideoAllCallBack
            public /* synthetic */ void onTouchScreenSeekLight(String str, Object... objArr) {
                VideoAllCallBack.CC.$default$onTouchScreenSeekLight(this, str, objArr);
            }

            @Override // com.shuyu.gsyvideoplayer.listener.VideoAllCallBack
            public /* synthetic */ void onTouchScreenSeekPosition(String str, Object... objArr) {
                VideoAllCallBack.CC.$default$onTouchScreenSeekPosition(this, str, objArr);
            }

            @Override // com.shuyu.gsyvideoplayer.listener.VideoAllCallBack
            public /* synthetic */ void onTouchScreenSeekVolume(String str, Object... objArr) {
                VideoAllCallBack.CC.$default$onTouchScreenSeekVolume(this, str, objArr);
            }
        });
    }

    @Override // com.seven.movie.player.mvp.p099ui.fragment.BasePlayerFragment, com.seven.movie.player.mvp.p099ui.playercontroller.IVideoViewController
    public void onCloseVideo() {
        this.mId = 0;
        if (this.hVideoView.getCurPosition() >= 0) {
            ((HPlayerNewPresenter) this.mPresenter).addHistory(this.hVideoView.getCurPosition());
        }
        super.onCloseVideo();
    }

    @Override // com.seven.movie.player.mvp.contract.HPlayerContract.View
    public void onFinishPage() {
        if (this.playerIsActivity) {
            getActivity().finish();
        } else {
            EventBus.getDefault().post(EventBusHub.PLAY_SCREEN.CLOSE_VIDEO_FORCE_PAGE, EventBusHub.PLAY_SCREEN.CLOSE_VIDEO);
        }
    }

    public void initView() {
        this.playerTabView = (PlayerTabView) this.bottomView.findViewById(C5255R.C5260id.ptv_player_detail_tab);
        this.vcvCommentView = (VideoCommentView) this.bottomView.findViewById(C5255R.C5260id.vcv_player_detail_comment);
        this.playerBottomView = (PlayerBottomView) this.bottomView.findViewById(C5255R.C5260id.pbv_player_detail_ctl);
        this.tvMovieTitle = (TextView) this.bottomView.findViewById(C5255R.C5260id.tv_movie_title);
        this.tvMovieNumber = (TextView) this.bottomView.findViewById(C5255R.C5260id.tv_movie_number);
        this.tvPlayNumber = (TextView) this.bottomView.findViewById(C5255R.C5260id.tv_play_num);
        this.tvTime = (TextView) this.bottomView.findViewById(C5255R.C5260id.tv_time);
        this.llTitle = (LinearLayout) this.bottomView.findViewById(C5255R.C5260id.ll_title);
        this.rivTopAd = (RoundedRectangleImageView) this.bottomView.findViewById(C5255R.C5260id.riv_top_ad);
        this.llBottomTag = (LinearLayout) this.bottomView.findViewById(C5255R.C5260id.ll_bottom_tag);
        this.nsvScroll = (NestedScrollView) this.bottomView.findViewById(C5255R.C5260id.nsv_scroll_view);
        this.smartRefreshLayout = (SmartRefreshLayout) this.bottomView.findViewById(C5255R.C5260id.srl_player_detail);
        this.multiStateView = (MultiStateView) this.bottomView.findViewById(C5255R.C5260id.mv_state);
        this.rvHotspot = (RecyclerView) this.bottomView.findViewById(C5255R.C5260id.rv_player_hotspot);
        this.llMovieTag = (LinearLayout) this.bottomView.findViewById(C5255R.C5260id.ll_movie_tag);
        this.rvMovieTag = (RecyclerView) this.bottomView.findViewById(C5255R.C5260id.rv_movie_tag);
        this.rvGame = (RecyclerView) this.bottomView.findViewById(C5255R.C5260id.rv_game);
        this.flGame = (FrameLayout) this.bottomView.findViewById(C5255R.C5260id.fl_game);
        this.flWebView = (FrameLayout) this.bottomView.findViewById(C5255R.C5260id.fl_webview);
        this.ivGameMore = (ImageView) this.bottomView.findViewById(C5255R.C5260id.iv_game_more);
        this.ivGamePre = (ImageView) this.bottomView.findViewById(C5255R.C5260id.iv_game_pre);
        this.rlGameMore = (RelativeLayout) this.bottomView.findViewById(C5255R.C5260id.rl_game_more);
        this.rlGamePre = (RelativeLayout) this.bottomView.findViewById(C5255R.C5260id.rl_game_pre);
        this.tvMovieIssuer = (TextView) this.bottomView.findViewById(C5255R.C5260id.tv_movie_issuer);
        addListener();
    }

    private void addListener() {
        this.playerTabView.setmOnSelectContent(new PlayerTabView.OnSelectContent() { // from class: com.seven.movie.player.mvp.ui.fragment.HPlayerFragment.2
            @Override // com.seven.movie.player.mvp.p099ui.widget.PlayerTabView.OnSelectContent
            public void selectVideo() {
                HPlayerFragment.this.smartRefreshLayout.setVisibility(0);
                HPlayerFragment.this.vcvCommentView.setVisibility(8);
            }

            @Override // com.seven.movie.player.mvp.p099ui.widget.PlayerTabView.OnSelectContent
            public void selectComment(boolean z) {
                HPlayerFragment.this.smartRefreshLayout.setVisibility(8);
                HPlayerFragment.this.vcvCommentView.setVisibility(0);
                if (!z) {
                    HPlayerFragment hPlayerFragment = HPlayerFragment.this;
                    if (hPlayerFragment.videoDetail != null) {
                        CommentCtl commentCtl = hPlayerFragment.mCommentCtl;
                        int id = HPlayerFragment.this.videoDetail.getId();
                        HPlayerFragment hPlayerFragment2 = HPlayerFragment.this;
                        commentCtl.loadComment(id, hPlayerFragment2.videoCommentId, hPlayerFragment2.videoDetail.isAuthor(), HPlayerFragment.this.videoDetail.getAuthorUserId());
                    }
                }
            }
        });
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.mvp.IView
    public void showErrorView() {
        this.hVideoView.onNoNetwork(null);
        this.multiStateView.setViewState(1);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void performAnim(boolean z, int i, final View view) {
        ValueAnimator valueAnimator;
        if (z) {
            valueAnimator = ValueAnimator.ofInt(0, i);
        } else {
            valueAnimator = ValueAnimator.ofInt(i, 0);
        }
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.seven.movie.player.mvp.ui.fragment.HPlayerFragment.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                view.getLayoutParams().height = ((Integer) valueAnimator2.getAnimatedValue()).intValue();
                view.requestLayout();
            }
        });
        valueAnimator.setDuration(200L);
        valueAnimator.start();
    }

    private void setupView() {
        this.smartRefreshLayout.setEnableRefresh(false);
        this.smartRefreshLayout.setEnableLoadMore(false);
        this.mCommentCtl = new CommentCtl(this.vcvCommentView);
        this.mCommentCtl.setCommentListener(new CommentCtl.CommentListener() { // from class: com.seven.movie.player.mvp.ui.fragment.HPlayerFragment.4
            @Override // com.seven.movie.player.mvp.p099ui.fragment.CommentCtl.CommentListener
            public void showCommentInfo(int i) {
                HPlayerFragment.this.playerTabView.showCommentCount(i);
            }
        });
        this.playerBottomView.setmOnPlayerBottomListener(new PlayerBottomView.OnPlayerBottomListener() { // from class: com.seven.movie.player.mvp.ui.fragment.HPlayerFragment.5
            @Override // com.seven.movie.player.mvp.p099ui.widget.PlayerBottomView.OnPlayerBottomListener
            public void showInput(String str) {
                HPlayerFragment.this.playerTabView.showTabComment();
                HPlayerFragment.this.mCommentCtl.addCommentType = 1;
                HPlayerFragment.this.mCommentCtl.dialogInputView(str);
            }

            @Override // com.seven.movie.player.mvp.p099ui.widget.PlayerBottomView.OnPlayerBottomListener
            public void onCollect() {
                HPlayerFragment.this.collectOnClick();
            }

            @Override // com.seven.movie.player.mvp.p099ui.widget.PlayerBottomView.OnPlayerBottomListener
            public void onDownload() {
                if (((HPlayerNewPresenter) ((BaseFragment) HPlayerFragment.this).mPresenter).getVideoDetail().isPaidVideo()) {
                    HPlayerFragment.this.showMessage("请先购买影片后，即可缓存此片");
                } else {
                    HPlayerFragment.this.downloadOnClick();
                }
            }

            @Override // com.seven.movie.player.mvp.p099ui.widget.PlayerBottomView.OnPlayerBottomListener
            public void onShare() {
                HPlayerFragment hPlayerFragment = HPlayerFragment.this;
                hPlayerFragment.showLocationShare(((HPlayerNewPresenter) ((BaseFragment) hPlayerFragment).mPresenter).getVideoDetail().getShareHtmlAddr());
            }

            @Override // com.seven.movie.player.mvp.p099ui.widget.PlayerBottomView.OnPlayerBottomListener
            public void onFeedback() {
                HPlayerFragment hPlayerFragment = HPlayerFragment.this;
                PVideoDetail pVideoDetail = hPlayerFragment.videoDetail;
                if (pVideoDetail != null) {
                    HPlayerFragment.this.feedBackServiceBizService.validateWorkOrder(7, "影片", true, pVideoDetail.getId(), HPlayerFragment.this.videoDetail.getName(), "", 0, RecordPlayerLog.INSTANCE.fetchPlayerLog());
                    return;
                }
                hPlayerFragment.feedBackServiceBizService.validateWorkOrder(7, "影片", true, 0, "", "", 0, "");
            }

            @Override // com.seven.movie.player.mvp.p099ui.widget.PlayerBottomView.OnPlayerBottomListener
            public void onPost() {
                HPlayerFragment hPlayerFragment = HPlayerFragment.this;
                PVideoDetail pVideoDetail = hPlayerFragment.videoDetail;
                if (pVideoDetail != null) {
                    HPlayerFragment.this.sharePostService.SendPost(pVideoDetail.getId(), 1);
                    return;
                }
                hPlayerFragment.showMessage("正在获取影片信息，请稍后再试");
            }
        });
        this.multiStateView.setRefershListener(new MultiStateView.RefreshListener() { // from class: com.seven.movie.player.mvp.ui.fragment.-$$Lambda$HPlayerFragment$Wlo1N3MsXYtyj6kY7KEg3bX5XWo
            @Override // com.seven.movie.commonres.widget.MultiStateView.RefreshListener
            public final void onRefresh() {
                HPlayerFragment.this.lambda$setupView$0$HPlayerFragment();
            }
        });
        this.smartRefreshLayout.setOnLoadMoreListener(new OnLoadMoreListener() { // from class: com.seven.movie.player.mvp.ui.fragment.HPlayerFragment.6
            @Override // com.scwang.smartrefresh.layout.listener.OnLoadMoreListener
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                EventBus.getDefault().post("", EventBusHub.PLAYER_LOAD.START);
            }
        });
        this.rvHotspot.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        this.hotspotAdapter = new HotspotAdapter(C5255R.C5262layout.adapter_hotspot);
        this.hotspotAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.seven.movie.player.mvp.ui.fragment.HPlayerFragment.7
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                HPlayerFragment hPlayerFragment = HPlayerFragment.this;
                hPlayerFragment.previewDialog.show(i, ((HPlayerNewPresenter) ((BaseFragment) hPlayerFragment).mPresenter).isCanPlay());
            }
        });
        this.rvHotspot.setAdapter(this.hotspotAdapter);
        this.previewDialog = new PreviewDialog(getContext());
        this.previewDialog.setPreviewClick(new PreviewDialog.PreviewClick() { // from class: com.seven.movie.player.mvp.ui.fragment.HPlayerFragment.8
            @Override // com.seven.movie.player.mvp.p099ui.widget.dialog.PreviewDialog.PreviewClick
            public void onPreviewClick(int i) {
                HPlayerFragment.this.hVideoView.setSeekOnStart(i * 1000);
                HPlayerFragment.this.hVideoView.startPlayLogic();
            }
        });
        this.rvMovieTag.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        this.movieTypeTagAdapter = new MovieTypeTagAdapter(C5255R.C5262layout.item_movie_type_tag);
        this.movieTypeTagAdapter.setItemClickListener(new MovieTypeTagAdapter.ItemClickListener() { // from class: com.seven.movie.player.mvp.ui.fragment.HPlayerFragment.9
            @Override // com.seven.movie.commonres.adapter.MovieTypeTagAdapter.ItemClickListener
            public void onTypeItemClick(TypeBean typeBean, int i) {
                Bundle bundle = new Bundle();
                bundle.putString(EventBusHub.SEARCH_TAG, typeBean.getName());
                bundle.putString(EventBusHub.SEARCH_TITLE, typeBean.getName());
                bundle.putBoolean(EventBusHub.SEARCH_AS_ACTIVITY, true);
                if (!HPlayerFragment.this.playerIsActivity) {
                    PagerData pagerData = new PagerData(RouterHub.SEARCH_RESULT, bundle);
                    if (HPlayerFragment.this.playerIsActivity) {
                        pagerData.setPageType(5);
                    } else {
                        pagerData.setPageType(-1);
                    }
                    if (HPlayerFragment.this.videoDetail != null) {
                        SessionManager.getDefault().putCommonCache("key", HPlayerFragment.this.videoDetail.getType());
                    } else {
                        SessionManager.getDefault().putCommonCache("key", 0);
                    }
                    EventBus.getDefault().post(pagerData, EventBusHub.PLAYER_CONTAINER.INTO_ACTIVITY);
                    HPlayerFragment hPlayerFragment = HPlayerFragment.this;
                    if (hPlayerFragment.playerIsActivity) {
                        hPlayerFragment.getActivity().finish();
                    }
                }
            }
        });
        this.rvMovieTag.setAdapter(this.movieTypeTagAdapter);
    }

    public /* synthetic */ void lambda$setupView$0$HPlayerFragment() {
        AddressInfoq addressInfoq = new AddressInfoq();
        addressInfoq.setPlayType(this.playType);
        addressInfoq.setVodId(this.mId);
        onStartPlay(addressInfoq);
    }

    public void downloadOnClick() {
        ((HPlayerNewPresenter) this.mPresenter).mCacheService.addDownTaskCheck(this.videoDetail.getId(), new PermissionCheckInterface() { // from class: com.seven.movie.player.mvp.ui.fragment.HPlayerFragment.10
            @Override // com.seven.movie.commonservice.cache.service.PermissionCheckInterface
            public void permissionSuccess() {
                if (!HPlayerFragment.this.videoDetail.isIsDownload()) {
                    ToastUtils.showShort("本影片不提供下载");
                    return;
                }
                HPlayerFragment hPlayerFragment = HPlayerFragment.this;
                if (hPlayerFragment.downLoadDialog == null) {
                    hPlayerFragment.downLoadDialog = new DownLoadDialog(hPlayerFragment.getContext());
                }
                VideoType videoType = new VideoType();
                videoType.convertEmptyValue();
                List<ResourceEntity> createVideoList = videoType.createVideoList(((HPlayerNewPresenter) ((BaseFragment) HPlayerFragment.this).mPresenter).getVideoDetail().getSizeMap());
                if (createVideoList.size() <= 0) {
                    ToastUtils.showShort("影片数据错误");
                    return;
                }
                HPlayerFragment.this.downLoadDialog.setResolutionType(videoType.choiceResolution(createVideoList, HPlayerFragment.this.videoDetail.getDefaultSharpness()));
                HPlayerFragment.this.downLoadDialog.refreshData(createVideoList);
                HPlayerFragment.this.downLoadDialog.show();
            }
        });
    }

    public void collectOnClick() {
        boolean isCollect = this.playerBottomView.isCollect();
        int type = this.videoDetail.getType();
        if (type >= 3) {
            type++;
        }
        ((HPlayerNewPresenter) this.mPresenter).doCollect(isCollect, type);
        if (!isCollect) {
            this.playerBottomView.addCollect();
        } else {
            this.playerBottomView.cancelCollect();
        }
    }

    @Override // com.seven.movie.player.mvp.contract.HPlayerContract.View
    public void showCollectCtl(boolean z) {
        if (!z) {
            this.playerBottomView.addCollect();
        } else {
            this.playerBottomView.cancelCollect();
        }
    }

    @Subscriber(tag = EventBusHub.PLAYER_LOAD.COMPLETE)
    public void onLoadComplete(String str) {
        this.smartRefreshLayout.finishLoadMoreWithNoMoreData();
        this.smartRefreshLayout.setEnableLoadMore(true);
    }

    @Subscriber(tag = EventBusHub.JUMP_TO_VIP)
    public void jumpToVip(String str) {
        doGotoUser();
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
    public boolean onCheckDoubleSpeed() {
        return this.hVideoView.checkUserPermission("邀请好友注册享受倍速播放视频");
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
    public boolean onCheckClarity(ResourceEntity resourceEntity) {
        if (resourceEntity.getResolution() == 1) {
            return true;
        }
        return this.hVideoView.checkUserPermission("邀请好友注册解锁该画质影片");
    }

    @Override // com.seven.movie.player.mvp.p099ui.playercontroller.IVideoViewController
    public boolean isCanReSize() {
        PreviewDialog previewDialog = this.previewDialog;
        return !(previewDialog != null && previewDialog.isShowing());
    }

    @Override // com.seven.movie.player.mvp.p099ui.playercontroller.IVideoViewController
    public boolean lockChangeSize() {
        return this.hVideoView.getChangeProgress();
    }

    @Override // com.seven.movie.player.mvp.p099ui.playercontroller.IVideoViewController
    public void lockProgressChange(boolean z) {
        this.hVideoView.lockProgressChange(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showLocationShare(String str) {
        String invitationCode = SessionManager.getDefault().getSessionUser().getInvitationCode();
        PVideoDetail videoDetail = ((HPlayerNewPresenter) this.mPresenter).getVideoDetail();
        ((HPlayerNewPresenter) this.mPresenter).queryShareAddr(ShareUtils.getShareHandleContent(str, videoDetail.getId(), videoDetail.getType(), this.hVideoView.getCurPosition(), ClientIdentity.getDefault().getChannel(), invitationCode), videoDetail.getName());
        new ShareModule(videoDetail.getId(), StringUtils.emptyString(videoDetail.getName()), this.hVideoView.getCurPosition() / 1000, videoDetail.getType()).record();
    }

    @Override // com.seven.movie.player.mvp.contract.HPlayerContract.View
    public void shareUrl(String str) {
        if (this.shareUtils == null) {
            this.shareUtils = new ShareUtils();
        }
        this.shareUtils.Share(getContext(), str);
    }

    @Override // com.seven.movie.player.mvp.p099ui.fragment.BasePlayerFragment, com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        ShareUtils shareUtils = this.shareUtils;
        if (shareUtils != null) {
            shareUtils.onDestroy();
        }
    }

    @Override // com.seven.movie.player.mvp.p099ui.fragment.BasePlayerFragment, com.seven.movie.player.mvp.p099ui.playercontroller.IVideoViewController
    public void onStartPlay(AddressInfoq addressInfoq) {
        Log.i("addHistory", "onStartPlay:" + addressInfoq.getVodId() + " mId:" + this.mId);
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

    @Override // com.seven.movie.player.mvp.p099ui.playercontroller.IVideoViewController
    public void resetUI() {
        this.hVideoView.onNormal();
    }

    @Override // com.seven.movie.player.mvp.p099ui.playercontroller.IVideoViewController
    public void setExtraInfo(VideoExtraInfo videoExtraInfo) {
        ((HPlayerNewPresenter) this.mPresenter).setVideoExtraInfo(videoExtraInfo);
    }

    @Override // com.seven.movie.player.mvp.p099ui.fragment.BasePlayerFragment
    public int initBottomView() {
        return C5255R.C5262layout.fragment_hplayer;
    }

    @Override // com.seven.movie.player.mvp.p099ui.fragment.BasePlayerFragment, com.seven.movie.player.mvp.p099ui.playercontroller.IVideoViewController
    public void onViewWillAppear() {
        super.onViewWillAppear();
    }

    @Override // com.seven.movie.player.mvp.p099ui.playercontroller.IVideoViewController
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

    @Override // com.seven.movie.player.mvp.p099ui.playercontroller.IVideoViewController
    public void noNetWork() {
        this.hVideoView.onNoNetwork(null);
    }

    @Override // com.seven.movie.player.mvp.contract.HPlayerContract.View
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
        textView.setText("播放：" + NumberUtils.formatNumberToWan2(pVideoDetail.getTotalPlayNum()));
        this.tvPlayNumber.setVisibility(ChannelInfoMgr.getShowPlayNum() ? 0 : 8);
        if (pVideoDetail.getUpTimeStr() > 0) {
            this.tvTime.setText(TimeUtils.getTimeString(pVideoDetail.getUpTimeStr()));
            this.tvTime.setVisibility(0);
        } else {
            this.tvTime.setVisibility(8);
        }
        if (StringUtils.isNotEmpty(pVideoDetail.getVodNumber())) {
            TextView textView2 = this.tvMovieNumber;
            textView2.setText("番号：" + pVideoDetail.getVodNumber());
            this.tvMovieNumber.setVisibility(0);
        } else {
            this.tvMovieNumber.setVisibility(8);
        }
        HLWBaseFragment hLWBaseFragment = (HLWBaseFragment) ARouter.getInstance().build(RouterHub.HomeComponent.ACTRESS_VIDEO_INFO_FRAGMENT).navigation();
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList(RouterHub.HomeComponent.ARGS_FEMALE_LIST, pVideoDetail.getFemaleList());
        bundle.putBoolean(RouterHub.PlayerComponent.ARGS_VIDEO_IS_ACTIVITY, this.playerIsActivity);
        bundle.putInt("args_video_id", pVideoDetail.getId());
        bundle.putBoolean(RouterHub.HomeComponent.ARGS_VODNUMBER, StringUtils.isNotEmpty(pVideoDetail.getVodNumber()));
        bundle.putParcelable(RouterHub.HomeComponent.ARGS_UP_INFO, pVideoDetail.getUpIdInfo());
        if (pVideoDetail.getIssueResult() != null) {
            bundle.putParcelable(RouterHub.HomeComponent.ARGS_ISSUE_INFO, pVideoDetail.getIssueResult());
        }
        bundle.putBoolean(RouterHub.HomeComponent.ARGS_IS_THIRD_PARTY_VIDEO, pVideoDetail.isThirdpartyVideoRecommandList());
        hLWBaseFragment.setArguments(bundle);
        getChildFragmentManager().beginTransaction().replace(C5255R.C5260id.ll_bottom_tag, hLWBaseFragment).commit();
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

    @Override // com.seven.movie.player.mvp.contract.HPlayerContract.View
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

    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
    public void onRefresh() {
        AddressInfoq addressInfoq = new AddressInfoq();
        addressInfoq.setVodId(this.mId);
        addressInfoq.setPlayType(this.playType);
        onStartPlay(addressInfoq);
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
    public void onAdsCLick() {
        if (((HPlayerNewPresenter) this.mPresenter).getBootADs() != null) {
            PBootADs bootADs = ((HPlayerNewPresenter) this.mPresenter).getBootADs();
            bootADs.setFromVideo(bootADs.getTargetType() == 4);
            EventBus.getDefault().post(bootADs, EventBusHub.AbstractC4271AD.CLICK_BOOT_ADS);
        }
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
    public void onOtherAdsCLick() {
        if (((HPlayerNewPresenter) this.mPresenter).getOtherBootADs() != null) {
            PBootADs otherBootADs = ((HPlayerNewPresenter) this.mPresenter).getOtherBootADs();
            otherBootADs.setFromVideo(otherBootADs.getTargetType() == 4);
            EventBus.getDefault().post(otherBootADs, EventBusHub.AbstractC4271AD.CLICK_BOOT_ADS);
        }
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
    public boolean checkPlayerStateCanPlay() {
        return PlayerPageManager.getInstance().getPlayerStatus() != 0;
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
    public boolean isCanPlay() {
        return ((HPlayerNewPresenter) this.mPresenter).isCanPlay();
    }

    @Override // com.seven.movie.player.mvp.contract.HPlayerContract.View
    public void getPlayAddressSuccess(PVideoAddr pVideoAddr, int i) {
        if (i > 0) {
            this.hVideoView.setLastPosition(i);
        }
        this.hVideoView.setIpfsMapBean(pVideoAddr.getIpfsMap());
        this.hVideoView.setVideoDetail(this.videoDetail);
        this.hVideoView.setRotate(pVideoAddr.getRotate());
        if (!this.isSharePlayer) {
            setVideoResources(pVideoAddr, ((HPlayerNewPresenter) this.mPresenter).getVideoDetail() != null ? StringUtils.emptyString(((HPlayerNewPresenter) this.mPresenter).getVideoDetail().getName()) : "");
        }
        if (this.videoDetail != null) {
            VideoInfo videoInfo = getVideoInfo();
            PreviewBean previewBean = new PreviewBean();
            previewBean.setpVideoAddr(pVideoAddr);
            StringBuilder sb = new StringBuilder();
            sb.append(this.videoDetail.getId());
            sb.append("_");
            P p = this.mPresenter;
            sb.append(((HPlayerNewPresenter) p).playBean != null ? ((HPlayerNewPresenter) p).playBean.getId() : 0);
            previewBean.setVideoId(sb.toString());
            videoInfo.setPreviewBean(previewBean);
        }
    }

    @Override // com.seven.movie.player.mvp.contract.HPlayerContract.View
    public void setPreviewData() {
        VideoInfo videoInfo = getVideoInfo();
        PreviewBean previewBean = new PreviewBean();
        previewBean.setpVideoAddr(((HPlayerNewPresenter) this.mPresenter).getpVideoAddr());
        StringBuilder sb = new StringBuilder();
        sb.append(this.videoDetail.getId());
        sb.append("_");
        P p = this.mPresenter;
        sb.append(((HPlayerNewPresenter) p).playBean != null ? ((HPlayerNewPresenter) p).playBean.getId() : 0);
        previewBean.setVideoId(sb.toString());
        videoInfo.setPreviewBean(previewBean);
    }

    @Override // com.seven.movie.player.mvp.contract.HPlayerContract.View
    public void toReadyPlay(String str, String str2) {
        this.hVideoView.initReadyPlay(str, str2, "");
    }

    @Override // com.seven.movie.player.mvp.contract.HPlayerContract.View
    public void restartPlay(int i) {
        AddressInfoq addressInfoq = new AddressInfoq();
        addressInfoq.setVodId(i);
        addressInfoq.setPlayType(this.playType);
        onStartPlay(addressInfoq);
    }

    @Override // com.seven.movie.player.mvp.contract.HPlayerContract.View
    public void setVideoTitle(String str) {
        this.hVideoView.setTitle(str);
    }

    @Override // com.seven.movie.player.mvp.contract.HPlayerContract.View
    public void reloadPlayAddressSuccess(PVideoAddr pVideoAddr) {
        this.hVideoView.updateVideoAddr(pVideoAddr.getVideoRes());
        if (this.hVideoView.isNoVip()) {
            getPlayAddressSuccess(((HPlayerNewPresenter) this.mPresenter).getpVideoAddr(), 0);
        }
    }

    @Override // com.seven.movie.player.mvp.contract.HPlayerContract.View
    public void getDownloadSuccess(int i, List<PVideoAddr> list) {
        if (ArrayUtils.isEmpty(list)) {
        }
    }

    @Override // com.seven.movie.player.mvp.contract.HPlayerContract.View
    public void doFeedBackSuccess(Object obj) {
        Toast.makeText(getContext(), "提交成功", 0).show();
    }

    @Override // com.seven.movie.player.mvp.contract.HPlayerContract.View
    public void getPlayAddressFail(String str) {
        noVip();
        this.hVideoView.onNoVip();
    }

    @Override // com.seven.movie.player.mvp.contract.HPlayerContract.View
    public void onPlayerError(String str) {
        this.hVideoView.onNoNetwork(getString(C5255R.string.hplayer_server_error));
    }

    @Override // com.seven.movie.player.mvp.contract.HPlayerContract.View
    public void getDownloadFail() {
        jumpVip();
    }

    public void initAd(PVideoDetail pVideoDetail, final PBootADs pBootADs) {
        if (pBootADs == null) {
            this.rivTopAd.setVisibility(8);
        } else {
            this.rivTopAd.setVisibility(0);
            this.rivTopAd.setmRadius((int) DeviceUtils.dpToPixel(getContext(), 4.0f));
            HImageConfig hImageConfig = new HImageConfig(getContext());
            hImageConfig.providerPlaceholderPosterHorizontal();
            hImageConfig.loadRounderImage(this.rivTopAd, pBootADs.getThumbnailUrl(), 4);
            this.rivTopAd.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.player.mvp.ui.fragment.HPlayerFragment.11
                @Override // com.common.use.delayclick.HOnClickListener
                public void onMultiClick(View view) {
                    EventBus.getDefault().post(pBootADs, EventBusHub.AbstractC4271AD.CLICK_BOOT_ADS);
                }
            });
        }
        PBootADs fetchOrderADByKey = this.mADService.fetchOrderADByKey(pVideoDetail.getPlayPause());
        if (fetchOrderADByKey == null) {
            this.hVideoView.setAdModel(false);
        } else {
            setAdsUrl(HImageConfig.getImgUrlOutside(fetchOrderADByKey.getThumbnailUrl()));
            ((HPlayerNewPresenter) this.mPresenter).setBootADs(fetchOrderADByKey);
        }
        PBootADs fetchOrderADByKey2 = this.mADService.fetchOrderADByKey(pVideoDetail.getPlayInsert());
        if (fetchOrderADByKey2 == null) {
            this.hVideoView.setOtherAdModel(false);
            return;
        }
        setOtherAdsUrl(HImageConfig.getImgUrlOutside(fetchOrderADByKey2.getThumbnailUrl()), ((HPlayerNewPresenter) this.mPresenter).getVideoDetail().getHowTimeShow());
        ((HPlayerNewPresenter) this.mPresenter).setOtherBootADs(fetchOrderADByKey2);
    }

    @Override // com.seven.movie.player.mvp.contract.HPlayerContract.View
    public void jumpVip() {
        JumpDialog jumpDialog = new JumpDialog(getActivity());
        jumpDialog.show();
        jumpDialog.setOnlyContent("邀请好友注册享受超清下载");
        jumpDialog.setRightText("立即分享");
        jumpDialog.onConfirmClickListener(new View.OnClickListener() { // from class: com.seven.movie.player.mvp.ui.fragment.HPlayerFragment.12
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                StartActivityUtils.userPromotion();
            }
        });
        jumpDialog.onTipCliclistener(null, ChannelInfoMgr.getPaySwitch(), new View.OnClickListener() { // from class: com.seven.movie.player.mvp.ui.fragment.HPlayerFragment.13
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                HPlayerFragment.this.doGotoUser();
            }
        });
    }

    public void doGotoUser() {
        if (this.hVideoView.isIfCurrentIsFullscreen()) {
            EventBus.getDefault().post("", EventBusHub.PLAY_SCREEN.FULL_TO_NORMAL);
            new Handler().postDelayed($$Lambda$HPlayerFragment$i95lwoYQU_IwfSkz1oemW2oXFXE.INSTANCE, 600L);
            return;
        }
        StartActivityUtils.promotionVIPBuy();
    }

    @Override // com.seven.movie.player.mvp.p099ui.fragment.BasePlayerFragment, com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
    public String provideResource(int i) {
        return ((HPlayerNewPresenter) this.mPresenter).provideUrl(i);
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
    public String fetchVideoInfo() {
        P p = this.mPresenter;
        return (p == 0 || ((HPlayerNewPresenter) p).getpVideoAddr() == null) ? "" : ((HPlayerNewPresenter) this.mPresenter).getpVideoAddr().toString();
    }

    @Override // com.seven.movie.player.mvp.contract.HPlayerContract.View
    public Context provideContext() {
        return getContext();
    }

    @Override // com.seven.movie.player.mvp.contract.HPlayerContract.View
    public void refreshDownloadStatus(int i) {
        if (!((HPlayerNewPresenter) this.mPresenter).getVideoDetail().isIsDownload()) {
            setIvDownloadState(PlayerBottomView.DownloadStatus.DISABLED);
        } else if (i == -1) {
            setIvDownloadState(PlayerBottomView.DownloadStatus.NORMAL);
        } else if (i != 7) {
            setIvDownloadState(PlayerBottomView.DownloadStatus.DOWNLOADING);
        } else {
            setIvDownloadState(PlayerBottomView.DownloadStatus.DOWNLOADED);
        }
    }

    @Override // com.seven.movie.player.mvp.contract.HPlayerContract.View
    public void queryLikeBack(int i, boolean z) {
        if (z) {
            boolean z2 = false;
            this.videoDetail.setHasLike(i == 1);
            PVideoDetail pVideoDetail = this.videoDetail;
            if (i == 2) {
                z2 = true;
            }
            pVideoDetail.setHasNoLike(z2);
            ToastUtils.showShort(i == 1 ? "点赞成功" : "点踩成功");
        }
    }

    @Override // com.seven.movie.player.mvp.contract.HPlayerContract.View
    public void setIvDownloadState(PlayerBottomView.DownloadStatus downloadStatus) {
        this.playerBottomView.showDownloadStatus(downloadStatus);
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
    public void onShareClick() {
        showLocationShare(((HPlayerNewPresenter) this.mPresenter).getVideoDetail().getShareHtmlAddr());
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
    public void onErrorClick() {
        PVideoDetail pVideoDetail = this.videoDetail;
        if (pVideoDetail != null) {
            this.feedBackServiceBizService.validateWorkOrder(7, "影片", true, pVideoDetail.getId(), this.videoDetail.getName(), "", 0, RecordPlayerLog.INSTANCE.fetchPlayerLog());
        }
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
    public void onCollectClick() {
        collectOnClick();
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
    public void onTabClick(int i, CommonInterface.TabClickCallBack tabClickCallBack) {
        ((HPlayerNewPresenter) this.mPresenter).getEpisodePageData(i, tabClickCallBack);
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
    public void onEpisodeClick(VideoListBean videoListBean, int i) {
        ((HPlayerNewPresenter) this.mPresenter).changeVideoId(videoListBean, i);
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
    public void onTvNext() {
        ((HPlayerNewPresenter) this.mPresenter).checkAutoPlay(true);
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
    public void freeWatchVideo(String str) {
        ArrayList arrayList = new ArrayList();
        String emptyString = StringUtils.emptyString(((HPlayerNewPresenter) this.mPresenter).getVideoDetail().getName());
        arrayList.add(new ResourceEntity("试看", SessionManager.getDefault().getVideoHost(str), 0L, 5));
        PVideoAddr pVideoAddr = new PVideoAddr();
        VideoType videoType = new VideoType();
        videoType.setFree(str);
        pVideoAddr.setM3u8FormatMap(videoType);
        VideoSize videoSize = new VideoSize();
        videoSize.setFree(0);
        pVideoAddr.setSizeMap(videoSize);
        ((HPlayerNewPresenter) this.mPresenter).setpVideoAddr(pVideoAddr);
        this.hVideoView.setResourceAndPlay(arrayList, emptyString, null, true);
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
    public void autoComplete() {
        P p = this.mPresenter;
        if (p != 0 && ((HPlayerNewPresenter) p).getVideoDetail() != null && ((HPlayerNewPresenter) this.mPresenter).getVideoDetail().isPaidVideo()) {
            this.hVideoView.showFreeTryPlay(((HPlayerNewPresenter) this.mPresenter).getVideoDetail(), 2);
        }
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
    public PlayLog getMyPlayLog() {
        P p = this.mPresenter;
        if (p == 0 || ((HPlayerNewPresenter) p).getVideoDetail() == null) {
            return new PlayLog();
        }
        return ((HPlayerNewPresenter) this.mPresenter).getVideoDetail().toPlayLog(GSYVideoManager.instance().playRecord().getPlayDuration(), GSYVideoManager.instance().playRecord().getStartTime(), StringUtils.emptyString(((HPlayerNewPresenter) this.mPresenter).searchKey));
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
    public PVideoDetail getVideoMyDetail() {
        P p = this.mPresenter;
        if (p == 0) {
            return null;
        }
        return ((HPlayerNewPresenter) p).getVideoDetail();
    }

    @Override // com.seven.movie.player.mvp.p099ui.fragment.BasePlayerFragment, com.seven.movie.common.base.HLWBaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        if (PlayerPageManager.getInstance().getPlayerStatus() != 0) {
            this.hVideoView.onVideoPause();
        }
    }

    @Override // com.seven.movie.player.mvp.p099ui.fragment.BasePlayerFragment, com.seven.movie.common.base.HLWBaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.playerIsActivity && !this.isUILoadFinish && !this.hVideoView.isIfCurrentIsFullscreen()) {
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

    @Override // com.seven.movie.player.mvp.contract.HPlayerContract.View
    public void resetPlayer() {
        this.hVideoView.resetParams();
        this.hVideoView.release();
    }

    @Override // com.seven.movie.player.mvp.contract.HPlayerContract.View
    public void showSmallLoadingView(boolean z) {
        if (z) {
            PopupWindow popupWindow = this.netLoading;
            if (popupWindow != null) {
                popupWindow.dismiss();
            }
            this.netLoading = CommonUtils.createLoadingDialog(this.mContext);
            PopupWindow popupWindow2 = this.netLoading;
            popupWindow2.showAtLocation(popupWindow2.getContentView(), 17, 0, 0);
            return;
        }
        PopupWindow popupWindow3 = this.netLoading;
        if (popupWindow3 != null) {
            popupWindow3.dismiss();
        }
    }

    @Override // com.seven.movie.player.mvp.contract.HPlayerContract.View
    public void updateVideoInfo() {
        getVideoInfo().setVideoList(((HPlayerNewPresenter) this.mPresenter).getVideoDetail().getEpisodeList());
    }

    @Override // com.seven.movie.player.mvp.contract.HPlayerContract.View
    public void toReadyFreeTryPlay(PVideoDetail pVideoDetail) {
        this.hVideoView.showFreeTryPlay(pVideoDetail, 1);
    }

    public void showNoWatchTimeTips() {
        JumpDialog jumpDialog = new JumpDialog(AppManager.getAppManager().getTopActivity());
        jumpDialog.show();
        jumpDialog.setOnlyContent("观影次数已用完?\n邀请好友注册享受更多权益");
        jumpDialog.setRightText("立即分享");
        jumpDialog.onConfirmClickListener(new View.OnClickListener() { // from class: com.seven.movie.player.mvp.ui.fragment.HPlayerFragment.14
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.USER_PROMOTION_SHARE);
            }
        });
        jumpDialog.onTipCliclistener(null, ChannelInfoMgr.getPaySwitch(), new View.OnClickListener() { // from class: com.seven.movie.player.mvp.ui.fragment.HPlayerFragment.15
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                EventBus.getDefault().post("", EventBusHub.JUMP_TO_VIP);
            }
        });
    }

    @Subscriber(tag = EventBusHub.OPEN_LOGIN_DIALOG)
    public void openLoginDialog(String str) {
        this.hVideoView.showUserLoadingDialog();
    }

    @Override // com.seven.movie.player.mvp.contract.HPlayerContract.View
    public boolean isPlayerActivity() {
        return this.playerIsActivity;
    }

    @Override // com.seven.movie.player.mvp.contract.HPlayerContract.View
    public boolean isClosePlyaer() {
        int i = this.mId;
        return i == -1 || i == 0;
    }
}

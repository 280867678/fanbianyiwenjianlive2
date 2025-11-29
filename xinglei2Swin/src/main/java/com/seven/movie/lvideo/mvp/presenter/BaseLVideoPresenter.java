package com.seven.movie.lvideo.mvp.presenter;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.common.use.util.FileNameUtil;
import com.common.use.util.StringUtils;
import com.common.use.util.ToastUtils;
import com.jess.arms.integration.AppManager;
import com.jess.arms.mvp.BasePresenter;
import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.lxj.xpopup.XPopup.Builder;
import com.lxj.xpopup.enums.PopupType;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.utils.ShareUtils;
import com.seven.movie.commonres.utils.VideoBuyTipsManager;
import com.seven.movie.commonres.widget.dialog.LoadingDialog;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.EventBusHub.SVIDEO;
import com.seven.movie.commonsdk.core.RouterHub.CacheComponent;
import com.seven.movie.commonsdk.core.RouterHub.DialogComponent;
import com.seven.movie.commonsdk.core.RouterHub.LittleVideoComponent;
import com.seven.movie.commonservice.CacheManager;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.api.ClientIdentity;
import com.seven.movie.commonservice.cache.bean.DownloadData;
import com.seven.movie.commonservice.cache.service.CacheService;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.content.bean.LVideoAddr;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.lvideo.service.LVideoModelService;
import com.seven.movie.commonservice.lvideo.service.SharePostService;
import com.seven.movie.commonservice.operation.bean.ShareModule;
import com.seven.movie.commonservice.player.bean.AddressInfoq;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.lvideo.R;
import com.seven.movie.lvideo.mvp.mgr.LVideoItemOnClick;
import com.seven.movie.lvideo.mvp.mgr.LVideoPlayerManager;
import com.seven.movie.lvideo.mvp.model.IPageLVideoView;
import com.seven.movie.lvideo.mvp.ui.widget.LVCommentView;
import com.seven.movie.lvideo.mvp.ui.widget.LVideoPageView;
import com.seven.movie.lvideo.mvp.view.LVideoView;
import io.reactivex.ObservableTransformer;
import io.reactivex.disposables.Disposable;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;

public abstract class BaseLVideoPresenter<M extends IModel, V extends IPageLVideoView, P> extends HLWBasePagePresenter<M, V, P> implements LVideoItemOnClick {
    protected LVideoPage curLVideoPage;
    protected Disposable fetchVideoAddrDisposable;
    private LVCommentView lvCommentView;
    private CacheService mCacheService;
    protected LVideoModelService mLVideoModelService;
    protected LoadingDialog mLoadingDialog;
    private PopupWindowService mPopupWindowService;
    int playType;
    private String searchKey = "";
    private SharePostService sharePostService;
    boolean showCompleteVip;
    protected int videoCommentId = null;
    private View view;

    public void clearComment() {
    }

    public BaseLVideoPresenter(M m, V v) {
        super(m, v);
    }

    public void init() {
        super.init();
        this.mPopupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(DialogComponent.POPUP_WINDOW_SERVICE);
        this.mLVideoModelService = (LVideoModelService) ARouterUtils.convertServiceForUri(LittleVideoComponent.LVIDEO_MODEL_SERVICE);
        this.mCacheService = (CacheService) ARouterUtils.convertServiceForUri(CacheComponent.CACHE_SERVICE);
        this.sharePostService = (SharePostService) ARouterUtils.convertServiceForUri(LittleVideoComponent.LVIDEO_SHARE_POST);
        this.mLVideoModelService.initModelService(this.mRepositoryManager);
        this.lvCommentView = new LVCommentView(((IPageLVideoView) this.mRootView).getHActivity());
        this.mLoadingDialog = new LoadingDialog(AppManager.getAppManager().getTopActivity());
    }

    public <T> ObservableTransformer<T, T> composeVideoObserver(IView iView, boolean z) {
        return new BaseLVideoPresenter$1(this, z, iView);
    }

    public void fetchPlayerAddr(LVideoPage lVideoPage) {
        if (lVideoPage != null) {
            this.curLVideoPage = lVideoPage;
            int id = lVideoPage.getId();
            if (LVideoPlayerManager.getInstance().hasVideoAdr(Integer.valueOf(id))) {
                LVideoAddr videoAdr = LVideoPlayerManager.getInstance().getVideoAdr(Integer.valueOf(id));
                if (this.curLVideoPage.getUpUser() != null) {
                    ShortAuthorRep shortAuthor = LVideoPlayerManager.getInstance().getShortAuthor(this.curLVideoPage.getUpUser().getUpUid());
                    if (shortAuthor != null) {
                        this.curLVideoPage.setUpUser(shortAuthor);
                        videoAdr.setRelation(shortAuthor.getRelation());
                    }
                }
                ((IPageLVideoView) this.mRootView).showVideoPlay(videoAdr);
                this.curLVideoPage.setLikeCount(videoAdr.getLikeCount());
                this.curLVideoPage.setIsLike(videoAdr.getIsLike());
                this.curLVideoPage.setCommentCount(videoAdr.getCommentCount());
                id = this.videoCommentId;
                if (id != 0) {
                    if (id == -10000) {
                        this.videoCommentId = 0;
                    }
                    onComment(lVideoPage);
                }
                return;
            }
            Disposable disposable = this.fetchVideoAddrDisposable;
            if (!(disposable == null || disposable.isDisposed())) {
                this.fetchVideoAddrDisposable.dispose();
            }
            AddressInfoq addressInfoq = new AddressInfoq();
            addressInfoq.setVodId(id);
            addressInfoq.setPlayType(this.playType);
            this.mLVideoModelService.getPlayAddr(composeVideoObserver(this.mRootView, false), addressInfoq, new BaseLVideoPresenter$2(this, lVideoPage, id));
        }
    }

    public void setSearchKey(String str) {
        this.searchKey = str;
    }

    public void likeVideo(boolean z) {
        LVideoPage lVideoPage = this.curLVideoPage;
        if (lVideoPage != null) {
            boolean isLike = lVideoPage.isLike();
            if (!z || !isLike) {
                z = this.curLVideoPage.getId();
                if (!isLike) {
                    this.curLVideoPage.setIsLike(1);
                    ((IPageLVideoView) this.mRootView).showLikeAction();
                }
                this.mLVideoModelService.likeVideo(compose(this.mApplication, this.mRootView), z, isLike ^ 1, new BaseLVideoPresenter$3(this, isLike, z));
            }
        }
    }

    @Subscriber(tag = "attention_change")
    public void attentionChange(ShortAuthorRep shortAuthorRep) {
        if (this.curLVideoPage.getUpUser() != null && this.curLVideoPage.getUpUser().getUpUid() == shortAuthorRep.getUpUid()) {
            this.curLVideoPage.setUpUser(shortAuthorRep);
            ((IPageLVideoView) this.mRootView).updateNoticeState(shortAuthorRep);
        }
        LVideoPlayerManager.getInstance().putShortAuthor(shortAuthorRep);
    }

    @Subscriber(tag = "lvideo_like_change")
    public void videoLikeChange(LVideoPage lVideoPage) {
        if (lVideoPage.getId() == this.curLVideoPage.getId()) {
            this.curLVideoPage = lVideoPage;
            ((IPageLVideoView) this.mRootView).updateLikeState(this.curLVideoPage.isLike(), this.curLVideoPage.getLikeCount());
        }
    }

    @Subscriber(tag = "lvideo_comment_change")
    public void commentChange(int i) {
        LVideoPlayerManager.getInstance().setCommentCount(this.curLVideoPage.getId(), i);
        this.curLVideoPage.setCommentCount(i);
        ((IPageLVideoView) this.mRootView).updateCommentCount(i);
    }

    public LVideoPage getCurLVideoPage() {
        return this.curLVideoPage;
    }

    public void onLike(LVideoPage lVideoPage, boolean z) {
        likeVideo(z);
    }

    public void onNotice(LVideoPage lVideoPage) {
        if (this.curLVideoPage.getUpUser() != null) {
            ((IPageLVideoView) this.mRootView).showNoticeAction();
            this.mLVideoModelService.subscribeUpUser(compose(this.mApplication, this.mRootView), this.curLVideoPage.getUpUser(), null);
        }
    }

    public void onShare(LVideoPage lVideoPage, LVideoPageView lVideoPageView) {
        Object mp4Name = getMp4Name();
        if (StringUtils.isEmpty(mp4Name)) {
            ToastUtils.showShort("请等待视频数据加载完成");
            return;
        }
        int downStateByVideoId = this.mCacheService.getDownStateByVideoId(this.curLVideoPage.getId());
        this.mLoadingDialog.showDialog();
        this.mLVideoModelService.queryDownAddr(composeVideoObserver(this.mRootView, false), this.curLVideoPage.getId(), new BaseLVideoPresenter$4(this, lVideoPage, lVideoPageView, downStateByVideoId, mp4Name));
    }

    public void showCationUserLine(LVideoPage lVideoPage, LVideoPageView lVideoPageView) {
        showLineDialog(lVideoPageView);
    }

    private String getMp4Name() {
        LVideoAddr videoAdr = LVideoPlayerManager.getInstance().getVideoAdr(Integer.valueOf(this.curLVideoPage.getId()));
        if (videoAdr == null) {
            return "";
        }
        String substring = FileNameUtil.generateFolder(StringUtils.emptyString(videoAdr.getPlayAddr())).substring(0, 8);
        String title = this.curLVideoPage.getTitle();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.curLVideoPage.getId());
        stringBuilder.append("_");
        stringBuilder.append(substring);
        return StringUtils.emptyString(title, stringBuilder.toString());
    }

    public void showShareView(LVideoPage lVideoPage, LVideoPageView lVideoPageView, LVideoAddr lVideoAddr, int i, String str, String str2) {
        this.mPopupWindowService.lVideoShare(AppManager.getAppManager().getTopActivity(), lVideoPage, lVideoAddr, i, str, str2, new BaseLVideoPresenter$5(this, lVideoPage, lVideoAddr, str, lVideoPageView));
    }

    public void showLineDialog(LVideoPageView lVideoPageView) {
        String str = "";
        if (StringUtils.isNotEmpty(str) && lVideoPageView != null) {
            LVideoView lVideoView = lVideoPageView.mLVideoView;
            if (lVideoView != null) {
                str = lVideoView.getOriginUrl();
            }
        }
        this.mPopupWindowService.chooseLine(((IPageLVideoView) this.mRootView).getHActivity(), str, new BaseLVideoPresenter$6(this, lVideoPageView));
    }

    public void onUserInfo(LVideoPage lVideoPage) {
        lVideoPage = lVideoPage.getUpUser();
        LVideoPage lVideoPage2 = this.curLVideoPage;
        if (lVideoPage2 != null) {
            lVideoPage = lVideoPage2.getUpUser();
        }
        if (lVideoPage != null) {
            LVideoPlayerManager.getInstance().onRelease();
            Bundle bundle = new Bundle();
            bundle.putParcelable(ApiConstant.DATA, lVideoPage);
            StartActivityUtils.upInfo(bundle);
        }
    }

    public void onVip(LVideoPage lVideoPage) {
        LVideoAddr videoAdr = LVideoPlayerManager.getInstance().getVideoAdr(Integer.valueOf(lVideoPage.getId()));
        if (videoAdr != null && videoAdr.isHasBuy() != null && !videoAdr.isHasBuy().booleanValue()) {
            onPaymentVideo(lVideoPage);
        } else if (SessionManager.getDefault().isFreePlayPermissions() == null) {
            this.mPopupWindowService.centerPopupOneConfirm(AppManager.getAppManager().getTopActivity(), "完整版只针对VIP会员开放", "充值VIP", new BaseLVideoPresenter$7(this));
        }
    }

    public void onComment(LVideoPage lVideoPage) {
        this.lvCommentView.setVideoId(lVideoPage.getId());
        this.lvCommentView.setVideoCommentId(this.videoCommentId);
        this.lvCommentView.setCommentReplyCount(lVideoPage.getCommentCount());
        this.lvCommentView.setAuthor(lVideoPage.getUpUser().isAuthor());
        this.lvCommentView.setAuthorUserId(lVideoPage.getUpUser().getUpUid());
        new Builder(((IPageLVideoView) this.mRootView).getHActivity()).setPopupCallback(new BaseLVideoPresenter$8(this)).moveUpToKeyboard(Boolean.valueOf(false)).popupType(PopupType.Bottom).asCustom(this.lvCommentView).show();
    }

    public void onCompletion(LVideoPage lVideoPage) {
        if (this.lvCommentView.isShow()) {
            this.showCompleteVip = true;
            return;
        }
        lVideoPage = LVideoPlayerManager.getInstance().getVideoAdr(Integer.valueOf(lVideoPage.getId()));
        if ((lVideoPage == null || lVideoPage.isHasBuy() == null || lVideoPage.isHasBuy().booleanValue() != null) && SessionManager.getDefault().isFreePlayPermissions() == null) {
            if (SessionManager.getDefault().getSessionUser().isPromoteVipSwitch()) {
                this.mPopupWindowService.centerPopupChoose(AppManager.getAppManager().getTopActivity(), String.format(AppManager.getAppManager().getTopActivity().getString(R.string.ready_play_no_count_send_vip), new Object[]{Integer.valueOf(lVideoPage.getPromoteNum1()), Integer.valueOf(lVideoPage.getPromoteNum2())}), "立即分享", new BaseLVideoPresenter$9(this), "充值VIP", new BaseLVideoPresenter$10(this));
                return;
            }
            this.mPopupWindowService.centerPopupOneConfirm(AppManager.getAppManager().getTopActivity(), "完整版只针对VIP会员开放", "充值VIP", new BaseLVideoPresenter$11(this));
        }
    }

    public void onPaymentVideo(LVideoPage lVideoPage) {
        if (VideoBuyTipsManager.INSTANCE.getVideoBuyTips()) {
            buyVideo(lVideoPage, true);
        } else {
            showPaymentDialog(lVideoPage);
        }
    }

    public void showPaymentDialog(LVideoPage lVideoPage) {
        View view = this.view;
        if (view == null || !(view == null || this.mPopupWindowService.isPaymentViewShow(view))) {
            PopupWindowService popupWindowService = this.mPopupWindowService;
            Context hActivity = ((IPageLVideoView) this.mRootView).getHActivity();
            String upName = lVideoPage.getUpUser().getUpName();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(lVideoPage.getPrice());
            stringBuilder.append("");
            this.view = popupWindowService.paymentLVideoView(hActivity, upName, Double.valueOf(Double.parseDouble(stringBuilder.toString())), new BaseLVideoPresenter$12(this, lVideoPage));
        }
    }

    public void buyVideo(LVideoPage lVideoPage, boolean z) {
        AddressInfoq addressInfoq = new AddressInfoq();
        addressInfoq.setVodId(lVideoPage.getId());
        addressInfoq.setPlayType(this.playType);
        this.mLVideoModelService.buyVideo(compose(this.mApplication, this.mRootView), addressInfoq, new BaseLVideoPresenter$13(this, lVideoPage, z));
    }

    private void copyShareUrl() {
        LVideoAddr videoAdr = LVideoPlayerManager.getInstance().getVideoAdr(Integer.valueOf(this.curLVideoPage.getId()));
        if (videoAdr == null) {
            ToastUtils.showShort("请等待视频数据加载完成");
            return;
        }
        String shareHandleContent = ShareUtils.getShareHandleContent(videoAdr.getShareHtmlAddr(), this.curLVideoPage.getId(), 6, (long) ((IPageLVideoView) this.mRootView).getPlayPos(), ClientIdentity.getDefault().getChannel(), SessionManager.getDefault().getSessionUser().getInvitationCode());
        new ShareModule(this.curLVideoPage.getId(), StringUtils.emptyString(this.curLVideoPage.getTitle()), ((IPageLVideoView) this.mRootView).getPlayPos(), 6).record();
        this.mLoadingDialog.showDialog();
        this.mLVideoModelService.queryShareUrl(compose(this.mApplication, this.mRootView), shareHandleContent, new BaseLVideoPresenter$14(this));
    }

    public void shareRecord(int i) {
        String shareHandleContent = ShareUtils.getShareHandleContent(LVideoPlayerManager.getInstance().getVideoAdr(Integer.valueOf(this.curLVideoPage.getId())).getShareHtmlAddr(), this.curLVideoPage.getId(), 6, (long) ((IPageLVideoView) this.mRootView).getPlayPos(), ClientIdentity.getDefault().getChannel(), SessionManager.getDefault().getSessionUser().getInvitationCode());
        new ShareModule(this.curLVideoPage.getId(), StringUtils.emptyString(this.curLVideoPage.getTitle()), ((IPageLVideoView) this.mRootView).getPlayPos(), 6, i).record();
        this.mLVideoModelService.queryShareUrl(compose(this.mApplication, this.mRootView), shareHandleContent, new BaseLVideoPresenter$15(this));
    }

    private void doDownload(LVideoAddr lVideoAddr) {
        BasePresenter basePresenter = this;
        if (TextUtils.isEmpty(lVideoAddr.getPlayAddr())) {
            ((IPageLVideoView) basePresenter.mRootView).showMessage("下载地址有错");
            return;
        }
        String playAddr = lVideoAddr.getPlayAddr();
        String str = "";
        String str2 = "";
        if (basePresenter.mCacheService.addDownTask(DownloadData.createData(basePresenter.curLVideoPage.getTitle(), basePresenter.curLVideoPage.getId(), 6, basePresenter.curLVideoPage.getCoverAddr(), lVideoAddr.getDuration(), str, str2, SessionManager.getDefault().getVideoHost(playAddr), (long) lVideoAddr.getSize(), 1, lVideoAddr.getRotate(), ""), playAddr, new BaseLVideoPresenter$16(basePresenter))) {
            ToastUtils.showShort("已加入缓存队列");
            EventBus.getDefault().post("", EventBusHub.REFRESH_DOWN_DATA);
        }
    }

    protected void loadPageEnd() {
        super.loadPageEnd();
        if (getRequestDataType() == 2) {
            EventBus.getDefault().post("", SVIDEO.REFRESH_END);
        }
    }

    public void onDestroy() {
        super.onDestroy();
        CacheManager.INSTANCE.cleanPlayUserLine();
    }
}

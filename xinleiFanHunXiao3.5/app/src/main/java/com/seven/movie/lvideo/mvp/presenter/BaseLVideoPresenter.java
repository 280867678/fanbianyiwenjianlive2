package com.seven.movie.lvideo.mvp.presenter;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import com.common.use.util.FileNameUtil;
import com.common.use.util.StringUtils;
import com.common.use.util.ToastUtils;
import com.jess.arms.integration.AppManager;
import com.jess.arms.mvp.BasePresenter;
import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.enums.PopupType;
import com.lxj.xpopup.interfaces.SimpleCallback;
import com.okdl.movie.download.data.DloadTaskInfo;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.utils.CopyUtils;
import com.seven.movie.commonres.utils.ShareUtils;
import com.seven.movie.commonres.utils.VideoBuyTipsManager;
import com.seven.movie.commonres.widget.dialog.LoadingDialog;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.CacheManager;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.api.ClientIdentity;
import com.seven.movie.commonservice.api.ResultCode;
import com.seven.movie.commonservice.cache.bean.DownloadData;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.service.CacheService;
import com.seven.movie.commonservice.cache.service.DownloadTaskListener;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.content.bean.LVideoAddr;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.commonservice.dialog.service.OnSelect;
import com.seven.movie.commonservice.dialog.service.PaymentListener;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.lvideo.bean.PhotoAlbumq;
import com.seven.movie.commonservice.lvideo.service.LVideoModelService;
import com.seven.movie.commonservice.lvideo.service.OnConfirm;
import com.seven.movie.commonservice.lvideo.service.OnLVideoShareCallBack;
import com.seven.movie.commonservice.lvideo.service.SharePostService;
import com.seven.movie.commonservice.operation.bean.ShareModule;
import com.seven.movie.commonservice.pay.listener.PayPwListener;
import com.seven.movie.commonservice.pay.service.PayPwService;
import com.seven.movie.commonservice.player.bean.AddressInfoq;
import com.seven.movie.commonservice.player.bean.PlayerUserLine;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.commonservice.wallet.bean.Sharep;
import com.seven.movie.lvideo.C4717R;
import com.seven.movie.lvideo.mvp.mgr.LVideoItemOnClick;
import com.seven.movie.lvideo.mvp.mgr.LVideoPlayerManager;
import com.seven.movie.lvideo.mvp.model.IPageLVideoView;
import com.seven.movie.lvideo.mvp.p093ui.widget.LVCommentView;
import com.seven.movie.lvideo.mvp.p093ui.widget.LVideoPageView;
import com.seven.movie.lvideo.mvp.presenter.BaseLVideoPresenter;
import com.seven.movie.lvideo.mvp.view.LVideoView;
import com.video.ipfs.IPFSManager;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.ObservableTransformer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import me.jessyan.rxerrorhandler.handler.RetryWithDelay;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;

/* loaded from: classes.dex */
public abstract class BaseLVideoPresenter<M extends IModel, V extends IPageLVideoView, P> extends HLWBasePagePresenter<M, V, P> implements LVideoItemOnClick {
    protected LVideoPage curLVideoPage;
    protected Disposable fetchVideoAddrDisposable;
    private LVCommentView lvCommentView;
    private CacheService mCacheService;
    protected LVideoModelService mLVideoModelService;
    protected LoadingDialog mLoadingDialog;
    private PopupWindowService mPopupWindowService;
    private PayPwService payPwService;
    int playType;
    private SharePostService sharePostService;
    boolean showCompleteVip;
    private View view;
    protected int videoCommentId = 0;
    private String searchKey = "";

    public void clearComment() {
    }

    public BaseLVideoPresenter(M m, V v) {
        super(m, v);
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter, com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init() {
        super.init();
        this.mPopupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(RouterHub.DialogComponent.POPUP_WINDOW_SERVICE);
        this.mLVideoModelService = (LVideoModelService) ARouterUtils.convertServiceForUri(RouterHub.LittleVideoComponent.LVIDEO_MODEL_SERVICE);
        this.mCacheService = (CacheService) ARouterUtils.convertServiceForUri(RouterHub.CacheComponent.CACHE_SERVICE);
        this.sharePostService = (SharePostService) ARouterUtils.convertServiceForUri(RouterHub.LittleVideoComponent.LVIDEO_SHARE_POST);
        this.mLVideoModelService.initModelService(this.mRepositoryManager);
        this.payPwService = (PayPwService) ARouterUtils.convertServiceForUri(RouterHub.MODULE_PAY.PAY_PW_SERVICE);
        this.lvCommentView = new LVCommentView(((IPageLVideoView) this.mRootView).getHActivity());
        this.mLoadingDialog = new LoadingDialog(AppManager.getAppManager().getTopActivity());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.seven.movie.lvideo.mvp.presenter.BaseLVideoPresenter$1 */
    /* loaded from: classes14.dex */
    public class C48201 implements ObservableTransformer<T, T> {
        final /* synthetic */ boolean val$hasLoading;
        final /* synthetic */ IView val$view;

        C48201(boolean z, IView iView) {
            this.val$hasLoading = z;
            this.val$view = iView;
        }

        /* JADX WARN: Unknown type variable: T in type: io.reactivex.Observable<T> */
        /* JADX WARN: Unknown type variable: T in type: io.reactivex.ObservableSource<T> */
        @Override // io.reactivex.ObservableTransformer
        public ObservableSource<T> apply(Observable<T> observable) {
            Observable retryWhen = observable.subscribeOn(Schedulers.m107io()).retryWhen(new RetryWithDelay(3, 2));
            final boolean z = this.val$hasLoading;
            final IView iView = this.val$view;
            Observable observeOn = retryWhen.doOnSubscribe(new Consumer() { // from class: com.seven.movie.lvideo.mvp.presenter.-$$Lambda$BaseLVideoPresenter$1$Y_BEz13QZ0MPvSx8Nm2Xl5DFqBs
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    BaseLVideoPresenter.C48201.lambda$apply$0(z, iView, (Disposable) obj);
                }
            }).subscribeOn(AndroidSchedulers.mainThread()).observeOn(AndroidSchedulers.mainThread());
            final boolean z2 = this.val$hasLoading;
            final IView iView2 = this.val$view;
            return observeOn.doFinally(new Action() { // from class: com.seven.movie.lvideo.mvp.presenter.-$$Lambda$BaseLVideoPresenter$1$mxfnTQzuNqU0ooJCosT-AIFBgpg
                @Override // io.reactivex.functions.Action
                public final void run() {
                    BaseLVideoPresenter.C48201.lambda$apply$1(z2, iView2);
                }
            }).subscribeOn(AndroidSchedulers.mainThread()).doOnSubscribe(new Consumer<Disposable>() { // from class: com.seven.movie.lvideo.mvp.presenter.BaseLVideoPresenter.1.1
                public void accept(Disposable disposable) throws Exception {
                    BaseLVideoPresenter baseLVideoPresenter = BaseLVideoPresenter.this;
                    baseLVideoPresenter.fetchVideoAddrDisposable = disposable;
                    baseLVideoPresenter.addDispose(disposable);
                }
            }).observeOn(AndroidSchedulers.mainThread());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static /* synthetic */ void lambda$apply$0(boolean z, IView iView, Disposable disposable) throws Exception {
            if (z) {
                iView.showLoadingView();
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static /* synthetic */ void lambda$apply$1(boolean z, IView iView) throws Exception {
            if (z) {
                iView.hiddenLoading();
            }
        }
    }

    public <T> ObservableTransformer<T, T> composeVideoObserver(IView iView, boolean z) {
        return new C48201(z, iView);
    }

    public void fetchPlayerAddr(final LVideoPage lVideoPage) {
        if (lVideoPage != null) {
            this.curLVideoPage = lVideoPage;
            final int id = lVideoPage.getId();
            Disposable disposable = this.fetchVideoAddrDisposable;
            if (disposable != null && !disposable.isDisposed()) {
                this.fetchVideoAddrDisposable.dispose();
            }
            if (lVideoPage.getlVideoType() == 2) {
                this.mLVideoModelService.getBootadsVideoAddr(composeVideoObserver(this.mRootView, false), id, new NetModelCallback<String>() { // from class: com.seven.movie.lvideo.mvp.presenter.BaseLVideoPresenter.2
                    @Override // com.seven.movie.commonservice.common.NetModelCallback
                    public /* synthetic */ void onError(Throwable th) {
                        NetModelCallback.CC.$default$onError(this, th);
                    }

                    @Override // com.seven.movie.commonservice.common.NetModelCallback
                    public void onFail(String str) {
                    }

                    @Override // com.seven.movie.commonservice.common.NetModelCallback
                    public /* synthetic */ void onFail(String str, String str2) {
                        NetModelCallback.CC.$default$onFail(this, str, str2);
                    }

                    public void onSuccess(String str) {
                        LVideoAddr lVideoAddr = new LVideoAddr();
                        lVideoAddr.setPlayAddr(SessionManager.getDefault().getVideoHost(str));
                        ((IPageLVideoView) ((BasePresenter) BaseLVideoPresenter.this).mRootView).showVideoPlay(lVideoAddr);
                    }
                });
                return;
            }
            AddressInfoq addressInfoq = new AddressInfoq();
            addressInfoq.setVodId(id);
            addressInfoq.setPlayType(this.playType);
            this.mLVideoModelService.getPlayAddr(composeVideoObserver(this.mRootView, false), addressInfoq, new NetModelCallback<LVideoAddr>() { // from class: com.seven.movie.lvideo.mvp.presenter.BaseLVideoPresenter.3
                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onError(Throwable th) {
                    NetModelCallback.CC.$default$onError(this, th);
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onFail(String str, String str2) {
                    NetModelCallback.CC.$default$onFail(this, str, str2);
                }

                public void onSuccess(LVideoAddr lVideoAddr) {
                    lVideoAddr.setPlayAddr(SessionManager.getDefault().getVideoHost(lVideoAddr.getPlayAddr()));
                    lVideoAddr.setFullDuration(lVideoPage.getFullDuration());
                    LVideoPlayerManager.getInstance().putVideoAdr(Integer.valueOf(id), lVideoAddr);
                    lVideoPage.setIsLike(lVideoAddr.getIsLike());
                    lVideoPage.setLikeCount(lVideoAddr.getLikeCount());
                    lVideoPage.setCommentCount(lVideoAddr.getCommentCount());
                    if (BaseLVideoPresenter.this.curLVideoPage.getUpUser() != null) {
                        BaseLVideoPresenter.this.curLVideoPage.getUpUser().setRelation(lVideoAddr.getRelation());
                        LVideoPlayerManager.getInstance().putShortAuthor(BaseLVideoPresenter.this.curLVideoPage.getUpUser());
                    }
                    if (lVideoPage.getUpUser() != null) {
                        lVideoAddr.setUpUId(lVideoPage.getUpUser().getUpUid());
                        lVideoPage.getUpUser().setRelation(lVideoAddr.getRelation());
                    }
                    BaseLVideoPresenter baseLVideoPresenter = BaseLVideoPresenter.this;
                    int i = baseLVideoPresenter.videoCommentId;
                    if (i != 0) {
                        if (i == -10000) {
                            baseLVideoPresenter.videoCommentId = 0;
                        }
                        BaseLVideoPresenter.this.onComment(lVideoPage);
                    }
                    ((IPageLVideoView) ((BasePresenter) BaseLVideoPresenter.this).mRootView).showVideoPlay(lVideoAddr);
                    if (!SessionManager.getDefault().isFreePlayPermissions()) {
                        EventBus.getDefault().post(9, EventBusHub.REFRESH_USERINFO);
                    }
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public void onFail(String str) {
                    if (ResultCode.PLAYER_VIDEO_DOWN.equals(str)) {
                        ((IPageLVideoView) ((BasePresenter) BaseLVideoPresenter.this).mRootView).showVideoPlay(null);
                    }
                }
            });
        }
    }

    public void setSearchKey(String str) {
        this.searchKey = str;
    }

    public void likeVideo(boolean z) {
        LVideoPage lVideoPage = this.curLVideoPage;
        if (lVideoPage != null) {
            final boolean isLike = lVideoPage.isLike();
            if (!z || !isLike) {
                final int id = this.curLVideoPage.getId();
                if (!isLike) {
                    this.curLVideoPage.setIsLike(1);
                    ((IPageLVideoView) this.mRootView).showLikeAction();
                }
                this.mLVideoModelService.likeVideo(compose(this.mApplication, this.mRootView), id, !isLike, new NetModelCallback<String>() { // from class: com.seven.movie.lvideo.mvp.presenter.BaseLVideoPresenter.4
                    @Override // com.seven.movie.commonservice.common.NetModelCallback
                    public /* synthetic */ void onError(Throwable th) {
                        NetModelCallback.CC.$default$onError(this, th);
                    }

                    @Override // com.seven.movie.commonservice.common.NetModelCallback
                    public void onFail(String str) {
                    }

                    @Override // com.seven.movie.commonservice.common.NetModelCallback
                    public /* synthetic */ void onFail(String str, String str2) {
                        NetModelCallback.CC.$default$onFail(this, str, str2);
                    }

                    public void onSuccess(String str) {
                        BaseLVideoPresenter.this.curLVideoPage.setIsLike(!isLike ? 1 : 0);
                        LVideoPage lVideoPage2 = BaseLVideoPresenter.this.curLVideoPage;
                        lVideoPage2.setLikeCount(!isLike ? lVideoPage2.getLikeCount() + 1 : lVideoPage2.getLikeCount() - 1);
                        LVideoPlayerManager.getInstance().setIsLike(id, BaseLVideoPresenter.this.curLVideoPage.getIsLike());
                        LVideoPlayerManager.getInstance().setLikeCount(id, BaseLVideoPresenter.this.curLVideoPage.getLikeCount());
                        ((IPageLVideoView) ((BasePresenter) BaseLVideoPresenter.this).mRootView).updateLikeState(!isLike, BaseLVideoPresenter.this.curLVideoPage.getLikeCount());
                        EventBus.getDefault().post(BaseLVideoPresenter.this.curLVideoPage, EventBusHub.SVIDEO.LVIDEO_LIKE_CHANGE);
                    }
                });
            }
        }
    }

    @Subscriber(tag = EventBusHub.SVIDEO.ATTENTION_CHANGE)
    public void attentionChange(ShortAuthorRep shortAuthorRep) {
        if (this.curLVideoPage.getUpUser() != null && this.curLVideoPage.getUpUser().getUpUid() == shortAuthorRep.getUpUid()) {
            this.curLVideoPage.setUpUser(shortAuthorRep);
            ((IPageLVideoView) this.mRootView).updateNoticeState(shortAuthorRep);
        }
        LVideoPlayerManager.getInstance().putShortAuthor(shortAuthorRep);
    }

    @Subscriber(tag = EventBusHub.SVIDEO.LVIDEO_LIKE_CHANGE)
    public void videoLikeChange(LVideoPage lVideoPage) {
        if (lVideoPage.getId() == this.curLVideoPage.getId()) {
            this.curLVideoPage = lVideoPage;
            ((IPageLVideoView) this.mRootView).updateLikeState(this.curLVideoPage.isLike(), this.curLVideoPage.getLikeCount());
        }
    }

    @Subscriber(tag = EventBusHub.SVIDEO.LVIDEO_COMMENT_CHANGE)
    public void commentChange(int i) {
        LVideoPlayerManager.getInstance().setCommentCount(this.curLVideoPage.getId(), i);
        this.curLVideoPage.setCommentCount(i);
        ((IPageLVideoView) this.mRootView).updateCommentCount(i);
    }

    public LVideoPage getCurLVideoPage() {
        return this.curLVideoPage;
    }

    @Override // com.seven.movie.lvideo.mvp.mgr.LVideoItemOnClick
    public void onLike(LVideoPage lVideoPage, boolean z) {
        likeVideo(z);
    }

    @Override // com.seven.movie.lvideo.mvp.mgr.LVideoItemOnClick
    public void onNotice(LVideoPage lVideoPage) {
        if (this.curLVideoPage.getUpUser() != null) {
            ((IPageLVideoView) this.mRootView).showNoticeAction();
            this.mLVideoModelService.subscribeUpUser(compose(this.mApplication, this.mRootView), this.curLVideoPage.getUpUser(), (NetModelCallback<ShortAuthorRep>) null);
        }
    }

    @Override // com.seven.movie.lvideo.mvp.mgr.LVideoItemOnClick
    public void onShare(final LVideoPage lVideoPage, final LVideoPageView lVideoPageView) {
        final String mp4Name = getMp4Name();
        if (StringUtils.isEmpty(mp4Name)) {
            ToastUtils.showShort("请等待视频数据加载完成");
            return;
        }
        final int downStateByVideoId = this.mCacheService.getDownStateByVideoId(this.curLVideoPage.getId());
        this.mLoadingDialog.showDialog();
        this.mLVideoModelService.queryDownAddr(composeVideoObserver(this.mRootView, false), this.curLVideoPage.getId(), new NetModelCallback<LVideoAddr>() { // from class: com.seven.movie.lvideo.mvp.presenter.BaseLVideoPresenter.5
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(LVideoAddr lVideoAddr) {
                BaseLVideoPresenter.this.showShareView(lVideoPage, lVideoPageView, lVideoAddr, downStateByVideoId, mp4Name, "");
                BaseLVideoPresenter.this.mLoadingDialog.hiddenDialog();
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
                BaseLVideoPresenter.this.showShareView(lVideoPage, lVideoPageView, null, downStateByVideoId, mp4Name, str);
                BaseLVideoPresenter.this.mLoadingDialog.hiddenDialog();
            }
        });
    }

    @Override // com.seven.movie.lvideo.mvp.mgr.LVideoItemOnClick
    public void showCationUserLine(LVideoPage lVideoPage, LVideoPageView lVideoPageView) {
        showLineDialog(lVideoPageView);
    }

    @Override // com.seven.movie.lvideo.mvp.mgr.LVideoItemOnClick
    public void onReloadAdrAndPlay(@NonNull LVideoPage lVideoPage) {
        fetchPlayerAddr(lVideoPage);
    }

    private String getMp4Name() {
        LVideoAddr videoAdr = LVideoPlayerManager.getInstance().getVideoAdr(Integer.valueOf(this.curLVideoPage.getId()));
        if (videoAdr == null) {
            return "";
        }
        String substring = FileNameUtil.generateFolder(StringUtils.emptyString(videoAdr.getPlayAddr())).substring(0, 8);
        String title = this.curLVideoPage.getTitle();
        return StringUtils.emptyString(title, this.curLVideoPage.getId() + "_" + substring);
    }

    public void showShareView(final LVideoPage lVideoPage, final LVideoPageView lVideoPageView, final LVideoAddr lVideoAddr, int i, final String str, String str2) {
        this.mPopupWindowService.lVideoShare(AppManager.getAppManager().getTopActivity(), lVideoPage, lVideoAddr, i, str, str2, new OnLVideoShareCallBack() { // from class: com.seven.movie.lvideo.mvp.presenter.BaseLVideoPresenter.6
            @Override // com.seven.movie.commonservice.lvideo.service.OnLVideoShareCallBack
            public void reportCallBack() {
            }

            @Override // com.seven.movie.commonservice.lvideo.service.OnLVideoShareCallBack
            public void copyCallBack() {
                BaseLVideoPresenter.this.copyShareUrl();
            }

            @Override // com.seven.movie.commonservice.lvideo.service.OnLVideoShareCallBack
            public void downCallBack(boolean z) {
                if (z) {
                    BaseLVideoPresenter.this.shareRecord(ShareModule.DOWN_APP);
                    BaseLVideoPresenter.this.doDownload(lVideoAddr);
                    return;
                }
                BaseLVideoPresenter.this.shareRecord(ShareModule.DOWN_ALBUM);
                BaseLVideoPresenter.this.mPopupWindowService.lVideoDown(AppManager.getAppManager().getTopActivity(), SessionManager.getDefault().getVideoHost(lVideoAddr.getPlayAddr()), str, PhotoAlbumq.SHORT_VIDEO, BaseLVideoPresenter.this.getCurLVideoPage().getId(), 0L, 2, null);
            }

            @Override // com.seven.movie.commonservice.lvideo.service.OnLVideoShareCallBack
            public void buyVipCallBack() {
                BaseLVideoPresenter.this.mPopupWindowService.centerPopupOneConfirm(AppManager.getAppManager().getTopActivity(), "此视频仅提供VIP会员缓存", "充值VIP", new OnConfirm() { // from class: com.seven.movie.lvideo.mvp.presenter.BaseLVideoPresenter.6.1
                    @Override // com.seven.movie.commonservice.lvideo.service.OnConfirm
                    public void onConfirm() {
                        StartActivityUtils.promotionVIPBuy();
                    }
                });
            }

            @Override // com.seven.movie.commonservice.lvideo.service.OnLVideoShareCallBack
            public void buyVideoCallBack() {
                BaseLVideoPresenter.this.onPaymentVideo(lVideoPage);
            }

            @Override // com.seven.movie.commonservice.lvideo.service.OnLVideoShareCallBack
            public void showChangeUserLine() {
                BaseLVideoPresenter.this.showLineDialog(lVideoPageView);
            }

            @Override // com.seven.movie.commonservice.lvideo.service.OnLVideoShareCallBack
            public void showPost() {
                BaseLVideoPresenter.this.sharePostService.SendPost(lVideoPage.getId(), 2);
            }
        });
    }

    public void showLineDialog(final LVideoPageView lVideoPageView) {
        LVideoView lVideoView;
        String str = "";
        if (!(!StringUtils.isNotEmpty(str) || lVideoPageView == null || (lVideoView = lVideoPageView.mLVideoView) == null)) {
            str = lVideoView.getOriginUrl();
        }
        this.mPopupWindowService.chooseLine(((IPageLVideoView) this.mRootView).getHActivity(), str, new OnSelect() { // from class: com.seven.movie.lvideo.mvp.presenter.BaseLVideoPresenter.7
            @Override // com.seven.movie.commonservice.dialog.service.OnSelect
            public void select(int i) {
                LVideoPageView lVideoPageView2;
                LVideoView lVideoView2;
                String str2 = "";
                if (!(!StringUtils.isNotEmpty(str2) || (lVideoPageView2 = lVideoPageView) == null || (lVideoView2 = lVideoPageView2.mLVideoView) == null)) {
                    str2 = lVideoView2.getOriginUrl();
                }
                List<PlayerUserLine> fetchPlayerUserLine = CacheManager.INSTANCE.fetchPlayerUserLine(str2);
                if (fetchPlayerUserLine.size() != i) {
                    PlayerUserLine playerUserLine = fetchPlayerUserLine.get(i);
                    int itemId = playerUserLine.getItemId();
                    if (itemId == 3) {
                        IPFSManager.getInstance().changeIpfs();
                    } else if (itemId == 4) {
                        IPFSManager.getInstance().changeCdn(str2);
                    }
                    lVideoPageView.changeUserLine(playerUserLine.getItemId());
                    CacheManager.INSTANCE.selectPlayerUserLine(playerUserLine.getItemId());
                }
            }
        });
    }

    @Override // com.seven.movie.lvideo.mvp.mgr.LVideoItemOnClick
    public void onUserInfo(LVideoPage lVideoPage) {
        if (lVideoPage != null) {
            ShortAuthorRep upUser = lVideoPage.getUpUser();
            LVideoPage lVideoPage2 = this.curLVideoPage;
            if (lVideoPage2 != null) {
                upUser = lVideoPage2.getUpUser();
            }
            if (upUser != null) {
                LVideoPlayerManager.getInstance().onRelease();
                Bundle bundle = new Bundle();
                bundle.putParcelable(ApiConstant.DATA, upUser);
                StartActivityUtils.upInfo(bundle);
            }
        }
    }

    @Override // com.seven.movie.lvideo.mvp.mgr.LVideoItemOnClick
    public void onVip(LVideoPage lVideoPage) {
        LVideoAddr videoAdr = LVideoPlayerManager.getInstance().getVideoAdr(Integer.valueOf(lVideoPage.getId()));
        if (videoAdr != null && videoAdr.isHasBuy() != null && !videoAdr.isHasBuy().booleanValue()) {
            onPaymentVideo(lVideoPage);
        } else if (!SessionManager.getDefault().isFreePlayPermissions()) {
            this.mPopupWindowService.centerPopupOneConfirm(AppManager.getAppManager().getTopActivity(), "完整版只针对VIP会员开放", "充值VIP", new OnConfirm() { // from class: com.seven.movie.lvideo.mvp.presenter.BaseLVideoPresenter.8
                @Override // com.seven.movie.commonservice.lvideo.service.OnConfirm
                public void onConfirm() {
                    StartActivityUtils.promotionVIPBuy();
                }
            });
        }
    }

    @Override // com.seven.movie.lvideo.mvp.mgr.LVideoItemOnClick
    public void onComment(LVideoPage lVideoPage) {
        this.lvCommentView.setVideoId(lVideoPage.getId());
        this.lvCommentView.setVideoCommentId(this.videoCommentId);
        this.lvCommentView.setCommentReplyCount(lVideoPage.getCommentCount());
        this.lvCommentView.setAuthor(lVideoPage.getUpUser().isAuthor());
        this.lvCommentView.setAuthorUserId(lVideoPage.getUpUser().getUpUid());
        new XPopup.Builder(((IPageLVideoView) this.mRootView).getHActivity()).setPopupCallback(new SimpleCallback() { // from class: com.seven.movie.lvideo.mvp.presenter.BaseLVideoPresenter.9
            @Override // com.lxj.xpopup.interfaces.SimpleCallback, com.lxj.xpopup.interfaces.XPopupCallback
            public void onDismiss() {
                BaseLVideoPresenter baseLVideoPresenter = BaseLVideoPresenter.this;
                if (baseLVideoPresenter.showCompleteVip) {
                    baseLVideoPresenter.showCompleteVip = false;
                    baseLVideoPresenter.onCompletion(baseLVideoPresenter.curLVideoPage);
                }
            }
        }).moveUpToKeyboard(false).popupType(PopupType.Bottom).asCustom(this.lvCommentView).show();
    }

    @Override // com.seven.movie.lvideo.mvp.mgr.LVideoItemOnClick
    public void onCompletion(LVideoPage lVideoPage) {
        if (this.lvCommentView.isShow()) {
            this.showCompleteVip = true;
            return;
        }
        LVideoAddr videoAdr = LVideoPlayerManager.getInstance().getVideoAdr(Integer.valueOf(lVideoPage.getId()));
        if ((videoAdr == null || videoAdr.isHasBuy() == null || videoAdr.isHasBuy().booleanValue()) && !SessionManager.getDefault().isFreePlayPermissions()) {
            SessionUser sessionUser = SessionManager.getDefault().getSessionUser();
            if (sessionUser.isPromoteVipSwitch()) {
                this.mPopupWindowService.centerPopupChoose(AppManager.getAppManager().getTopActivity(), String.format(AppManager.getAppManager().getTopActivity().getString(C4717R.string.ready_play_no_count_send_vip), Integer.valueOf(sessionUser.getPromoteNum1()), Integer.valueOf(sessionUser.getPromoteNum2())), "立即分享", new OnConfirm() { // from class: com.seven.movie.lvideo.mvp.presenter.BaseLVideoPresenter.10
                    @Override // com.seven.movie.commonservice.lvideo.service.OnConfirm
                    public void onConfirm() {
                        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.USER_PROMOTION_VIP);
                    }
                }, "充值VIP", new OnConfirm() { // from class: com.seven.movie.lvideo.mvp.presenter.BaseLVideoPresenter.11
                    @Override // com.seven.movie.commonservice.lvideo.service.OnConfirm
                    public void onConfirm() {
                        StartActivityUtils.promotionVIPBuy();
                    }
                });
            } else {
                this.mPopupWindowService.centerPopupOneConfirm(AppManager.getAppManager().getTopActivity(), "完整版只针对VIP会员开放", "充值VIP", new OnConfirm() { // from class: com.seven.movie.lvideo.mvp.presenter.BaseLVideoPresenter.12
                    @Override // com.seven.movie.commonservice.lvideo.service.OnConfirm
                    public void onConfirm() {
                        StartActivityUtils.promotionVIPBuy();
                    }
                });
            }
        }
    }

    public void onPaymentVideo(LVideoPage lVideoPage) {
        if (VideoBuyTipsManager.INSTANCE.getVideoBuyTips()) {
            buyVideo(lVideoPage, true);
        } else {
            showPaymentDialog(lVideoPage);
        }
    }

    public void showPaymentDialog(final LVideoPage lVideoPage) {
        View view = this.view;
        if (view == null || (view != null && !this.mPopupWindowService.isPaymentViewShow(view))) {
            PopupWindowService popupWindowService = this.mPopupWindowService;
            Activity hActivity = ((IPageLVideoView) this.mRootView).getHActivity();
            String upName = lVideoPage.getUpUser().getUpName();
            this.view = popupWindowService.paymentLVideoView(hActivity, upName, Double.valueOf(Double.parseDouble(lVideoPage.getPrice() + "")), new PaymentListener() { // from class: com.seven.movie.lvideo.mvp.presenter.BaseLVideoPresenter.13
                @Override // com.seven.movie.commonservice.dialog.service.PaymentListener
                public void uploadVideo() {
                    if (BaseLVideoPresenter.this.mPopupWindowService != null) {
                        BaseLVideoPresenter.this.mPopupWindowService.hiddenLoading();
                    }
                    EventBus.getDefault().post(true, EventBusHub.START_UPLOAD_ACTIVITY);
                }

                @Override // com.seven.movie.commonservice.dialog.service.PaymentListener
                public void payment() {
                    BaseLVideoPresenter baseLVideoPresenter = BaseLVideoPresenter.this;
                    LVideoPage lVideoPage2 = lVideoPage;
                    baseLVideoPresenter.pay(lVideoPage2, lVideoPage2.getPrice());
                }

                @Override // com.seven.movie.commonservice.dialog.service.PaymentListener
                public void agree(boolean z) {
                    VideoBuyTipsManager.INSTANCE.setVideoBuyTips(z);
                }
            });
        }
    }

    public void pay(final LVideoPage lVideoPage, int i) {
        if (SessionManager.getDefault().getSessionUser().isFree(i)) {
            buyVideo(lVideoPage, false);
        } else {
            this.payPwService.onPwOnClick(new PayPwListener() { // from class: com.seven.movie.lvideo.mvp.presenter.-$$Lambda$BaseLVideoPresenter$2qj6q2EQzXde0wgjPctr97tcIpk
                @Override // com.seven.movie.commonservice.pay.listener.PayPwListener
                public final void pay() {
                    BaseLVideoPresenter.this.lambda$pay$0$BaseLVideoPresenter(lVideoPage);
                }
            });
        }
    }

    public /* synthetic */ void lambda$pay$0$BaseLVideoPresenter(LVideoPage lVideoPage) {
        buyVideo(lVideoPage, false);
    }

    public void buyVideo(final LVideoPage lVideoPage, final boolean z) {
        AddressInfoq addressInfoq = new AddressInfoq();
        addressInfoq.setVodId(lVideoPage.getId());
        addressInfoq.setPlayType(this.playType);
        this.mLVideoModelService.buyVideo(compose(this.mApplication, this.mRootView), addressInfoq, new NetModelCallback() { // from class: com.seven.movie.lvideo.mvp.presenter.BaseLVideoPresenter.14
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onSuccess(Object obj) {
                if (BaseLVideoPresenter.this.mPopupWindowService != null) {
                    BaseLVideoPresenter.this.mPopupWindowService.hiddenPaymentDialog(BaseLVideoPresenter.this.view);
                }
                if (obj != null) {
                    ((IPageLVideoView) ((BasePresenter) BaseLVideoPresenter.this).mRootView).playUrl(obj.toString(), lVideoPage.getId());
                }
                EventBus.getDefault().post(true, EventBusHub.REFRESH_BALANCE);
                ToastUtils.showShort("购买成功");
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
                if (StringUtils.emptyString(str).contains(ResultCode.REWARD_NO_BALANCE)) {
                    VideoBuyTipsManager.INSTANCE.setVideoBuyTips(false);
                    if (!BaseLVideoPresenter.this.mPopupWindowService.isPaymentViewShow(BaseLVideoPresenter.this.view) && z) {
                        BaseLVideoPresenter.this.showPaymentDialog(lVideoPage);
                    } else if (!BaseLVideoPresenter.this.mPopupWindowService.isPaymentViewShow(BaseLVideoPresenter.this.view) || !z) {
                        BaseLVideoPresenter.this.mPopupWindowService.centerPopupChoose(((IPageLVideoView) ((BasePresenter) BaseLVideoPresenter.this).mRootView).getHActivity(), "你的钱包余额不足，请充值", "马上充值", new OnConfirm() { // from class: com.seven.movie.lvideo.mvp.presenter.BaseLVideoPresenter.14.1
                            @Override // com.seven.movie.commonservice.lvideo.service.OnConfirm
                            public void onConfirm() {
                                StartActivityUtils.promotionWalletBuy();
                            }
                        }, "取消", null);
                    }
                } else {
                    ((IPageLVideoView) ((BasePresenter) BaseLVideoPresenter.this).mRootView).showMessage(str);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void copyShareUrl() {
        LVideoAddr videoAdr = LVideoPlayerManager.getInstance().getVideoAdr(Integer.valueOf(this.curLVideoPage.getId()));
        if (videoAdr == null) {
            ToastUtils.showShort("请等待视频数据加载完成");
            return;
        }
        String shareHandleContent = ShareUtils.getShareHandleContent(videoAdr.getShareHtmlAddr(), this.curLVideoPage.getId(), 6, ((IPageLVideoView) this.mRootView).getPlayPos(), ClientIdentity.getDefault().getChannel(), SessionManager.getDefault().getSessionUser().getInvitationCode());
        new ShareModule(this.curLVideoPage.getId(), StringUtils.emptyString(this.curLVideoPage.getTitle()), ((IPageLVideoView) this.mRootView).getPlayPos(), 6).record();
        this.mLoadingDialog.showDialog();
        this.mLVideoModelService.queryShareUrl(compose(this.mApplication, this.mRootView), shareHandleContent, new NetModelCallback<Sharep>() { // from class: com.seven.movie.lvideo.mvp.presenter.BaseLVideoPresenter.15
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(Sharep sharep) {
                CopyUtils.copyText(((HLWBasePresenter) BaseLVideoPresenter.this).mApplication.getBaseContext(), ShareUtils.getResultShareContent(StringUtils.emptyString(BaseLVideoPresenter.this.curLVideoPage.getTitle()), StringUtils.emptyString(sharep.getShortAddr())), "复制成功");
                BaseLVideoPresenter.this.mLoadingDialog.hiddenDialog();
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
                ToastUtils.showShort(str);
                BaseLVideoPresenter.this.mLoadingDialog.hiddenDialog();
            }
        });
    }

    public void shareRecord(int i) {
        String shareHandleContent = ShareUtils.getShareHandleContent(LVideoPlayerManager.getInstance().getVideoAdr(Integer.valueOf(this.curLVideoPage.getId())).getShareHtmlAddr(), this.curLVideoPage.getId(), 6, ((IPageLVideoView) this.mRootView).getPlayPos(), ClientIdentity.getDefault().getChannel(), SessionManager.getDefault().getSessionUser().getInvitationCode());
        new ShareModule(this.curLVideoPage.getId(), StringUtils.emptyString(this.curLVideoPage.getTitle()), ((IPageLVideoView) this.mRootView).getPlayPos(), 6, i).record();
        this.mLVideoModelService.queryShareUrl(compose(this.mApplication, this.mRootView), shareHandleContent, new NetModelCallback<Sharep>() { // from class: com.seven.movie.lvideo.mvp.presenter.BaseLVideoPresenter.16
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(Sharep sharep) {
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doDownload(LVideoAddr lVideoAddr) {
        if (TextUtils.isEmpty(lVideoAddr.getPlayAddr())) {
            ((IPageLVideoView) this.mRootView).showMessage("下载地址有错");
            return;
        }
        String playAddr = lVideoAddr.getPlayAddr();
        if (this.mCacheService.addDownTask(DownloadData.createData(this.curLVideoPage.getTitle(), this.curLVideoPage.getId(), 6, this.curLVideoPage.getCoverAddr(), lVideoAddr.getDuration(), "", "", SessionManager.getDefault().getVideoHost(playAddr), lVideoAddr.getSize(), 1, lVideoAddr.getRotate(), ""), playAddr, new DownloadTaskListener() { // from class: com.seven.movie.lvideo.mvp.presenter.BaseLVideoPresenter.17
            @Override // com.seven.movie.commonservice.cache.service.DownloadTaskListener
            public void taskStateChange(DloadTaskInfo dloadTaskInfo, int i) {
            }
        })) {
            ToastUtils.showShort("已加入缓存队列");
            EventBus.getDefault().post("", EventBusHub.REFRESH_DOWN_DATA);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    public void loadPageEnd() {
        super.loadPageEnd();
        if (getRequestDataType() == 2) {
            EventBus.getDefault().post("", EventBusHub.SVIDEO.REFRESH_END);
        }
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void onDestroy() {
        super.onDestroy();
        CacheManager.INSTANCE.cleanPlayUserLine();
    }
}

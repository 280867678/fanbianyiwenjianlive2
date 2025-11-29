package com.seven.movie.player.mvp.presenter;

import android.os.Bundle;
import android.view.View;
import com.alibaba.android.arouter.launcher.ARouter;
import com.common.use.util.StringUtils;
import com.common.use.util.ToastUtils;
import com.jess.arms.di.scope.FragmentScope;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.BasePresenter;
import com.okdl.movie.download.data.DloadTaskInfo;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commondata.entity.model.VideoExtraInfo;
import com.seven.movie.commonres.helper.CommonInterface;
import com.seven.movie.commonres.utils.ShareUtils;
import com.seven.movie.commonres.widget.dialog.JumpDialog;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.CacheManager;
import com.seven.movie.commonservice.ad.bean.PBootADs;
import com.seven.movie.commonservice.ad.bean.PVideoAddr;
import com.seven.movie.commonservice.ad.bean.PVideoDetail;
import com.seven.movie.commonservice.ad.bean.ResourceEntity;
import com.seven.movie.commonservice.ad.bean.VideoType;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.ResultCode;
import com.seven.movie.commonservice.cache.bean.DownloadData;
import com.seven.movie.commonservice.cache.service.CacheService;
import com.seven.movie.commonservice.cache.service.DownloadTaskListener;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.content.bean.DeleteLikeq;
import com.seven.movie.commonservice.content.bean.Likeq;
import com.seven.movie.commonservice.content.bean.PageParamReq;
import com.seven.movie.commonservice.content.bean.VideoListBean;
import com.seven.movie.commonservice.content.service.ContentModelService;
import com.seven.movie.commonservice.player.bean.AddressInfoq;
import com.seven.movie.commonservice.user.bean.Feedbackq;
import com.seven.movie.commonservice.user.bean.UserInfop;
import com.seven.movie.commonservice.user.service.UserModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.commonservice.wallet.bean.Sharep;
import com.seven.movie.player.mvp.contract.HPlayerContract;
import com.seven.movie.player.mvp.model.entity.req.AddrParamReq;
import com.seven.movie.player.mvp.model.entity.req.DownAdressReq;
import com.seven.movie.player.mvp.model.entity.req.HistoryInfoq;
import com.seven.movie.player.mvp.ui.playercontroller.page.PlayerPageManager;
import com.seven.movie.player.mvp.ui.widget.PlayerBottomView;
import com.seven.movie.player.mvp.uitls.ResolutionUtils;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import org.jetbrains.annotations.NotNull;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;

@FragmentScope
/* loaded from: classes.dex */
public class HPlayerPresenter extends HLWBasePresenter<HPlayerContract.Model, HPlayerContract.View> {
    PBootADs otherBootADs;
    PBootADs pBootADs;
    PVideoAddr pVideoAddr;
    public VideoListBean playBean;
    public int playType;
    PVideoDetail videoDetail;
    public VideoExtraInfo videoExtraInfo;
    boolean isVip = true;
    boolean isCanPlay = false;
    boolean reloadLogin = false;
    public boolean isQueryDownAddress = false;
    public String searchKey = "";
    HashMap<Integer, List<VideoListBean>> mPageData = new HashMap<>();
    public CacheService mCacheService = (CacheService) ARouterUtils.convertServiceForUri(RouterHub.CacheComponent.CACHE_SERVICE);
    private ContentModelService mContentModelService = (ContentModelService) ARouterUtils.convertServiceForUri(RouterHub.ContentComponent.CONTENT_SERVICE);
    protected UserModelService userModelService = (UserModelService) ARouterUtils.convertServiceForUri(RouterHub.USER_MODEL_SERVICE);

    public String getVideoRes(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? VideoType.TYPE_V360P_RESOLUTION : VideoType.TYPE_V1080P_RESOLUTIO : VideoType.TYPE_V720P_RESOLUTIO : VideoType.TYPE_V480P_RESOLUTIO : VideoType.TYPE_V360P_RESOLUTION;
    }

    public boolean isVip() {
        return this.isVip;
    }

    public PVideoAddr getpVideoAddr() {
        return this.pVideoAddr;
    }

    public void setpVideoAddr(PVideoAddr pVideoAddr) {
        this.pVideoAddr = pVideoAddr;
    }

    public PVideoDetail getVideoDetail() {
        return this.videoDetail;
    }

    public void setVideoDetail(PVideoDetail pVideoDetail) {
        this.videoDetail = pVideoDetail;
    }

    public PBootADs getBootADs() {
        return this.pBootADs;
    }

    public void setBootADs(PBootADs pBootADs) {
        this.pBootADs = pBootADs;
    }

    public PBootADs getOtherBootADs() {
        return this.otherBootADs;
    }

    public void setOtherBootADs(PBootADs pBootADs) {
        this.otherBootADs = pBootADs;
    }

    @Inject
    public HPlayerPresenter(HPlayerContract.Model model, HPlayerContract.View view) {
        super(model, view);
        ARouter.getInstance().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Bundle bundle) {
        super.init(bundle);
        this.mContentModelService.initModelService(this.mRepositoryManager);
    }

    public IRepositoryManager getmRepositoryManager() {
        return this.mRepositoryManager;
    }

    public void setVideoExtraInfo(VideoExtraInfo videoExtraInfo) {
        this.videoExtraInfo = videoExtraInfo;
    }

    public void readyGetVideoDetail(AddressInfoq addressInfoq) {
        getVideoDetail(addressInfoq);
    }

    public void readyGetVideoDetail(PVideoDetail pVideoDetail, PVideoAddr pVideoAddr) {
        setVideoDetail(pVideoDetail);
        videoDetailCheck(pVideoAddr);
    }

    public void getVideoDetail(AddressInfoq addressInfoq) {
        this.isCanPlay = false;
        this.reloadLogin = false;
        this.playBean = null;
        this.mPageData.clear();
        CacheManager.INSTANCE.cleanPlayUserLine();
        this.playType = addressInfoq.getPlayType();
        this.searchKey = addressInfoq.getSearchKey();
        VideoExtraInfo videoExtraInfo = this.videoExtraInfo;
        if (videoExtraInfo != null && videoExtraInfo.getType().equals(ApiConstant.ENTRY_PLAY_TYPE.SHORT_VIDEO)) {
            setpVideoAddr(this.videoExtraInfo.getVideoAddr());
            ((HPlayerContract.View) this.mRootView).getPlayAddressSuccess(this.videoExtraInfo.getVideoAddr(), this.videoExtraInfo.getPosition());
            ((HPlayerContract.View) this.mRootView).setVideoTitle(this.videoExtraInfo.getVideoTitle());
            this.isCanPlay = true;
        }
        ((HPlayerContract.Model) this.mModel).getVideoDetail(addressInfoq.getVodId()).compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber<PVideoDetail>(this.mApplication) { // from class: com.seven.movie.player.mvp.presenter.HPlayerPresenter.1
            public void onSuccessHandler(PVideoDetail pVideoDetail) {
                HPlayerPresenter.this.setVideoDetail(pVideoDetail);
                HPlayerPresenter.this.videoDetailCheck();
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerMsg(@NotNull String str) {
                ToastUtils.showShort(str);
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(@NotNull String str) {
                ((HPlayerContract.View) ((BasePresenter) HPlayerPresenter.this).mRootView).showErrorView();
                if (StringUtils.equalsIgnoreCase(str, ResultCode.PLAYER_VIDEO_DOWN)) {
                    ((HPlayerContract.View) ((BasePresenter) HPlayerPresenter.this).mRootView).onFinishPage();
                    ToastUtils.showShort("该视频已下架");
                } else if (StringUtils.equalsIgnoreCase(str, ResultCode.MOVIE_NOT_EXIST)) {
                    ((HPlayerContract.View) ((BasePresenter) HPlayerPresenter.this).mRootView).onFinishPage();
                    ToastUtils.showShort("该视频已下架");
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void videoDetailCheck() {
        videoDetailCheck(null);
    }

    private void videoDetailCheck(PVideoAddr pVideoAddr) {
        int i = 0;
        if (this.videoDetail.getEpisodeList() != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= this.videoDetail.getEpisodeList().size()) {
                    break;
                } else if (this.videoDetail.getEpisodeList().get(i2).isIsHighlight()) {
                    this.playBean = this.videoDetail.getEpisodeList().get(i2);
                    break;
                } else {
                    i2++;
                }
            }
        }
        if (this.videoDetail.getEpisodeTabList() != null) {
            while (true) {
                if (i >= this.videoDetail.getEpisodeTabList().size()) {
                    break;
                } else if (this.videoDetail.getEpisodeTabList().get(i).getIsShow() == 1) {
                    this.mPageData.put(Integer.valueOf(this.videoDetail.getEpisodeTabList().get(i).getCurrentPage()), this.videoDetail.getEpisodeList());
                    break;
                } else {
                    i++;
                }
            }
        }
        ((HPlayerContract.View) this.mRootView).getDetailSuccess(this.videoDetail);
        VideoExtraInfo videoExtraInfo = this.videoExtraInfo;
        if (videoExtraInfo == null || !videoExtraInfo.getType().equals(ApiConstant.ENTRY_PLAY_TYPE.SHORT_VIDEO)) {
            this.isCanPlay = this.videoDetail.isCanPlay();
            ((HPlayerContract.View) this.mRootView).refreshDownloadStatus(this.mCacheService.getDownStateByVideoId(this.videoDetail.getId()));
            if (pVideoAddr == null) {
                toPlayCheck(this.videoDetail.getId(), getPosition());
            } else {
                checkPlayAddress(pVideoAddr, getPosition());
            }
        } else {
            ((HPlayerContract.View) this.mRootView).setPreviewData();
        }
    }

    public int getPosition() {
        SessionManager sessionManager = SessionManager.getDefault();
        StringBuilder sb = new StringBuilder();
        sb.append("vrecord_");
        sb.append(this.videoDetail.getId());
        sb.append("_");
        VideoListBean videoListBean = this.playBean;
        int i = 0;
        sb.append(videoListBean != null ? videoListBean.getId() : 0);
        String commonCache = sessionManager.getCommonCache(sb.toString());
        int position = this.videoDetail.getPosition();
        VideoListBean videoListBean2 = this.playBean;
        if (videoListBean2 == null ? position <= this.videoDetail.getDuration() : position <= videoListBean2.getDuration()) {
            i = position;
        }
        int i2 = i * 1000;
        if (!StringUtils.isNotEmpty(commonCache)) {
            return i2;
        }
        try {
            return Integer.parseInt(commonCache);
        } catch (Exception e) {
            e.printStackTrace();
            return i2;
        }
    }

    public void toPlayCheck(int i, int i2) {
        getPlayAddress(i, i2);
    }

    public void getPlayAddress(int i, final int i2) {
        AddrParamReq addrParamReq = new AddrParamReq();
        addrParamReq.setVodInfoId(i);
        addrParamReq.setType(this.videoDetail.getType());
        VideoListBean videoListBean = this.playBean;
        if (videoListBean != null) {
            addrParamReq.setVodId(videoListBean.getId());
        }
        if (this.playBean != null && "1".equals(SessionManager.getDefault().getCommonCache("settingSkip")) && this.playBean.getStartEndTime().getS() > 0) {
            i2 = Math.max(i2, this.playBean.getStartEndTime().getS() * 1000);
        }
        getPvideoAddr(addrParamReq).compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber<PVideoAddr>(this.mApplication) { // from class: com.seven.movie.player.mvp.presenter.HPlayerPresenter.2
            public void onSuccessHandler(PVideoAddr pVideoAddr) {
                HPlayerPresenter.this.checkPlayAddress(pVideoAddr, i2);
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerMsg(String str) {
                if (str.contains(ResultCode.VOD_VIDEO_NO_WATCH)) {
                    ((HPlayerContract.View) ((BasePresenter) HPlayerPresenter.this).mRootView).getPlayAddressFail(str);
                } else {
                    ((HPlayerContract.View) ((BasePresenter) HPlayerPresenter.this).mRootView).onPlayerError(str);
                }
                HPlayerPresenter hPlayerPresenter = HPlayerPresenter.this;
                hPlayerPresenter.isVip = false;
                hPlayerPresenter.isCanPlay = false;
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber, io.reactivex.Observer
            public void onError(Throwable th) {
                ((HPlayerContract.View) ((BasePresenter) HPlayerPresenter.this).mRootView).onPlayerError(null);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkPlayAddress(PVideoAddr pVideoAddr, int i) {
        setpVideoAddr(pVideoAddr);
        ((HPlayerContract.View) this.mRootView).getPlayAddressSuccess(pVideoAddr, i);
        ((HPlayerContract.View) this.mRootView).refreshDownloadStatus(this.mCacheService.getDownStateByVideoId(this.videoDetail.getId()));
        this.isCanPlay = true;
        if (getVideoDetail().isNeedDeductTimes()) {
            SessionManager.getDefault().setLongVideoCount(SessionManager.getDefault().getSessionUser().getViewElse() - 1);
            EventBus.getDefault().post(8, EventBusHub.REFRESH_USERINFO);
        }
    }

    public Observable<BaseRep<PVideoAddr>> getPvideoAddr(AddrParamReq addrParamReq) {
        AddressInfoq addressInfoq = new AddressInfoq();
        addressInfoq.setVodId(addrParamReq.getVodInfoId());
        addressInfoq.setPlayType(this.playType);
        return ((HPlayerContract.Model) this.mModel).getPlayAddress(addressInfoq);
    }

    public void getDownloadAddress(final int i, int i2) {
        if (!this.isQueryDownAddress) {
            this.isQueryDownAddress = true;
            ((HPlayerContract.Model) this.mModel).getDownloadAddress(i2).compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber<PVideoAddr>(this.mApplication) { // from class: com.seven.movie.player.mvp.presenter.HPlayerPresenter.3
                public void onSuccessHandler(PVideoAddr pVideoAddr) {
                    if (pVideoAddr == null) {
                        ToastUtils.showShort("地址请求失败");
                        return;
                    }
                    HPlayerPresenter.this.doDownload(i, pVideoAddr);
                    HPlayerPresenter hPlayerPresenter = HPlayerPresenter.this;
                    hPlayerPresenter.isQueryDownAddress = false;
                    hPlayerPresenter.getUserInfo();
                }

                @Override // com.seven.movie.common.net.ResultHandleSubscriber
                public void onErrorHandlerCode(String str) {
                    if (str.contains(ResultCode.VOD_VIDEO_NO_WATCH)) {
                        ((HPlayerContract.View) ((BasePresenter) HPlayerPresenter.this).mRootView).getDownloadFail();
                    } else {
                        super.onErrorHandlerCode(str);
                    }
                    HPlayerPresenter.this.isQueryDownAddress = false;
                }
            });
        }
    }

    public void doCollect(final boolean z, int i) {
        if (z) {
            final DeleteLikeq deleteLikeq = new DeleteLikeq();
            deleteLikeq.setId(Arrays.asList(Integer.valueOf(this.videoDetail.getId())));
            deleteLikeq.setLikesType(i);
            this.mContentModelService.deleteCollect(composeHasLoading(this.mApplication, this.mRootView), new NetModelCallback<Boolean>() { // from class: com.seven.movie.player.mvp.presenter.HPlayerPresenter.4
                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onError(Throwable th) {
                    NetModelCallback.CC.$default$onError(this, th);
                }

                public void onSuccess(Boolean bool) {
                    EventBus.getDefault().post(Integer.valueOf(deleteLikeq.getLikesType()), EventBusHub.COLLECT.COLLECT_ACTION_SVIDE_TYPE_PAGE);
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public void onFail(String str) {
                    ((HPlayerContract.View) ((BasePresenter) HPlayerPresenter.this).mRootView).showCollectCtl(z);
                }
            }, deleteLikeq);
            return;
        }
        final Likeq likeq = new Likeq();
        likeq.setId(Integer.valueOf(this.videoDetail.getId()));
        likeq.setLikesType(i);
        this.mContentModelService.addCollect(composeHasLoading(this.mApplication, this.mRootView), new NetModelCallback<Boolean>() { // from class: com.seven.movie.player.mvp.presenter.HPlayerPresenter.5
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            public void onSuccess(Boolean bool) {
                EventBus.getDefault().post(Integer.valueOf(likeq.getLikesType()), EventBusHub.COLLECT.COLLECT_ACTION_SVIDE_TYPE_PAGE);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
                ((HPlayerContract.View) ((BasePresenter) HPlayerPresenter.this).mRootView).showCollectCtl(z);
            }
        }, likeq);
    }

    public void doFeedBack(Feedbackq feedbackq) {
        feedbackq.setVideoId(getVideoDetail().getId());
        ((HPlayerContract.Model) this.mModel).submitFeedBack(feedbackq).compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber(this.mApplication) { // from class: com.seven.movie.player.mvp.presenter.HPlayerPresenter.6
            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onSuccessHandler(Object obj) {
                ((HPlayerContract.View) ((BasePresenter) HPlayerPresenter.this).mRootView).doFeedBackSuccess(obj);
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerMsg(String str) {
                ToastUtils.showShort(str);
            }
        });
    }

    public void addHistory(int i) {
        if (getVideoDetail() != null && !getVideoDetail().isPaidVideo()) {
            HistoryInfoq historyInfoq = new HistoryInfoq();
            historyInfoq.setId(getVideoDetail().getId());
            historyInfoq.setPosition(i / 1000);
            historyInfoq.setType(getVideoDetail().getType());
            VideoListBean videoListBean = this.playBean;
            int i2 = 0;
            historyInfoq.setEpisodeId(videoListBean != null ? videoListBean.getId() : 0);
            SessionManager sessionManager = SessionManager.getDefault();
            StringBuilder sb = new StringBuilder();
            sb.append("vrecord_");
            sb.append(historyInfoq.getId());
            sb.append("_");
            VideoListBean videoListBean2 = this.playBean;
            if (videoListBean2 != null) {
                i2 = videoListBean2.getId();
            }
            sb.append(i2);
            String sb2 = sb.toString();
            sessionManager.putCommonCache(sb2, i + "");
            ((HPlayerContract.Model) this.mModel).addHistory(historyInfoq).compose(composeNoLoading()).subscribe(new ResultHandleSubscriber(this.mApplication) { // from class: com.seven.movie.player.mvp.presenter.HPlayerPresenter.7
                @Override // com.seven.movie.common.net.ResultHandleSubscriber
                public void onSuccessHandler(Object obj) {
                }

                @Override // com.seven.movie.common.net.ResultHandleSubscriber
                public void onErrorHandlerMsg(String str) {
                    ToastUtils.showShort(str);
                }
            });
        }
    }

    public void queryShareAddr(String str, final String str2) {
        ((HPlayerContract.Model) this.mModel).queryShareAddr(str).compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber<Sharep>(this.mApplication) { // from class: com.seven.movie.player.mvp.presenter.HPlayerPresenter.8
            public void onSuccessHandler(Sharep sharep) throws Exception {
                if (sharep != null) {
                    ((HPlayerContract.View) ((BasePresenter) HPlayerPresenter.this).mRootView).shareUrl(ShareUtils.getResultShareContent(StringUtils.emptyString(str2), StringUtils.emptyString(sharep.getShortAddr())));
                } else {
                    ((HPlayerContract.View) ((BasePresenter) HPlayerPresenter.this).mRootView).showMessage("分享失败");
                }
            }
        });
    }

    @Subscriber(tag = EventBusHub.SUBMIT_FEEDBACK)
    public void requestFeedBack(Feedbackq feedbackq) {
        doFeedBack(feedbackq);
    }

    @Subscriber(tag = EventBusHub.REFRESH_USERINFO)
    public void refreshDownloadData(int i) {
        PVideoDetail pVideoDetail;
        if ((i == 2 || i == 3) && PlayerPageManager.getInstance().getPlayerStatus() != 0 && (pVideoDetail = this.videoDetail) != null) {
            ((HPlayerContract.View) this.mRootView).restartPlay(pVideoDetail.getId());
        }
    }

    public String provideUrl(int i) {
        if (i == 1) {
            return SessionManager.getDefault().getVideoHost(getpVideoAddr().getM3u8FormatMap().getV360P());
        }
        if (i == 2) {
            return SessionManager.getDefault().getVideoHost(getpVideoAddr().getM3u8FormatMap().getV480P());
        }
        if (i == 3) {
            return SessionManager.getDefault().getVideoHost(getpVideoAddr().getM3u8FormatMap().getV720P());
        }
        if (i == 4) {
            return SessionManager.getDefault().getVideoHost(getpVideoAddr().getM3u8FormatMap().getV1080P());
        }
        if (i != 5) {
            return SessionManager.getDefault().getVideoHost(getpVideoAddr().getM3u8FormatMap().getV360P());
        }
        return SessionManager.getDefault().getVideoHost(getpVideoAddr().getM3u8FormatMap().getFree());
    }

    public String getVideoSize(int i) {
        if (getpVideoAddr().getSizeMap() == null) {
            return "0";
        }
        if (i == 1) {
            return getpVideoAddr().getSizeMap().getV360P() + "";
        } else if (i == 2) {
            return getpVideoAddr().getSizeMap().getV480P() + "";
        } else if (i == 3) {
            return getpVideoAddr().getSizeMap().getV720P() + "";
        } else if (i != 4) {
            return getpVideoAddr().getSizeMap().getV360P() + "";
        } else {
            return getpVideoAddr().getSizeMap().getV1080P() + "";
        }
    }

    public void showShareDialog(String str) {
        JumpDialog jumpDialog = new JumpDialog(AppManager.getAppManager().getTopActivity());
        jumpDialog.show();
        jumpDialog.setOnlyContent("邀请好友注册享受" + StringUtils.emptyString(str) + "画质影片");
        jumpDialog.setRightText("立即分享");
        jumpDialog.onConfirmClickListener(new View.OnClickListener() { // from class: com.seven.movie.player.mvp.presenter.HPlayerPresenter.9
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                StartActivityUtils.userPromotion();
            }
        });
        jumpDialog.onTipCliclistener(null, ChannelInfoMgr.getPaySwitch(), new View.OnClickListener() { // from class: com.seven.movie.player.mvp.presenter.HPlayerPresenter.10
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                EventBus.getDefault().post("", EventBusHub.JUMP_TO_VIP);
            }
        });
    }

    public List<String> getHotspot() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 20; i++) {
            arrayList.add("" + i);
        }
        return arrayList;
    }

    public boolean isCanPlay() {
        return this.isCanPlay;
    }

    public boolean isReloadLogin() {
        return this.reloadLogin;
    }

    public void getUserInfo() {
        this.userModelService.getUserInfo(composeNoLoading(), new NetModelCallback<UserInfop>() { // from class: com.seven.movie.player.mvp.presenter.HPlayerPresenter.11
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
            }

            public void onSuccess(UserInfop userInfop) {
                EventBus.getDefault().post(8, EventBusHub.REFRESH_USERINFO);
            }
        });
    }

    @Subscriber(tag = EventBusHub.DOWNLOAD_VIDEO)
    private void getDownloadAdress(ResourceEntity resourceEntity) {
        DownAdressReq downAdressReq = new DownAdressReq();
        downAdressReq.setType(this.videoDetail.getType());
        downAdressReq.setVodInfoId(this.videoDetail.getId());
        downAdressReq.setVodId(new ArrayList());
        getDownloadAddress(resourceEntity.getResolution(), downAdressReq.getVodInfoId());
    }

    public void doDownload(int i, PVideoAddr pVideoAddr) {
        String str;
        String m3u8FormatByClarity = ResolutionUtils.getM3u8FormatByClarity(pVideoAddr.getM3u8FormatMap(), i);
        int videoSizeByClarity = ResolutionUtils.getVideoSizeByClarity(pVideoAddr.getSizeMap(), i);
        if (StringUtils.isEmpty(m3u8FormatByClarity) || videoSizeByClarity <= 0) {
            ToastUtils.showShort("该清晰度缓存地址获取失败");
            return;
        }
        if (this.videoDetail.getFemaleList() == null || this.videoDetail.getFemaleList().size() <= 0) {
            str = "";
        } else {
            String replace = this.videoDetail.getFemaleList().toString().replace("[", "").replace("]", "");
            str = replace.substring(0, replace.length() - 1);
        }
        if (this.mCacheService.addDownTask(DownloadData.createData(this.videoDetail.getName(), this.videoDetail.getId(), this.videoDetail.getType(), this.videoDetail.getVodImgRs().getHorizontalLarge(), this.videoDetail.getDuration(), this.videoDetail.getVodNumber(), str, SessionManager.getDefault().getVideoHost(m3u8FormatByClarity), videoSizeByClarity, i, pVideoAddr.getRotate(), this.videoDetail.getVodImgRs().getVerticallyPath()), m3u8FormatByClarity, new DownloadTaskListener() { // from class: com.seven.movie.player.mvp.presenter.HPlayerPresenter.12
            @Override // com.seven.movie.commonservice.cache.service.DownloadTaskListener
            public void taskStateChange(DloadTaskInfo dloadTaskInfo, int i2) {
                if (((BasePresenter) HPlayerPresenter.this).mRootView != null) {
                    HPlayerPresenter hPlayerPresenter = HPlayerPresenter.this;
                    if (hPlayerPresenter.mCacheService != null && hPlayerPresenter.videoDetail != null) {
                        HPlayerPresenter hPlayerPresenter2 = HPlayerPresenter.this;
                        ((HPlayerContract.View) ((BasePresenter) hPlayerPresenter).mRootView).refreshDownloadStatus(hPlayerPresenter2.mCacheService.getDownStateByVideoId(hPlayerPresenter2.videoDetail.getId()));
                    }
                }
            }
        })) {
            ToastUtils.showShort("缓存任务创建成功");
            ((HPlayerContract.View) this.mRootView).setIvDownloadState(PlayerBottomView.DownloadStatus.DOWNLOADING);
            EventBus.getDefault().post("", EventBusHub.REFRESH_DOWN_DATA);
        }
    }

    public void getEpisodePageData(final int i, final CommonInterface.TabClickCallBack tabClickCallBack) {
        if (this.mPageData.get(Integer.valueOf(i)) != null) {
            tabClickCallBack.success(this.mPageData.get(Integer.valueOf(i)));
            return;
        }
        ((HPlayerContract.View) this.mRootView).showSmallLoadingView(true);
        PageParamReq pageParamReq = new PageParamReq();
        pageParamReq.setCurrentPage(i);
        pageParamReq.setVodId(this.videoDetail.getId());
        ((HPlayerContract.Model) this.mModel).searchEpisodePage(pageParamReq).compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber<List<VideoListBean>>(this.mApplication) { // from class: com.seven.movie.player.mvp.presenter.HPlayerPresenter.13
            public void onSuccessHandler(List<VideoListBean> list) {
                for (int i2 = 0; i2 < list.size(); i2++) {
                    list.get(i2).setIsHighlight(false);
                }
                HPlayerPresenter.this.mPageData.put(Integer.valueOf(i), list);
                tabClickCallBack.success(list);
                ((HPlayerContract.View) ((BasePresenter) HPlayerPresenter.this).mRootView).showSmallLoadingView(false);
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                ((HPlayerContract.View) ((BasePresenter) HPlayerPresenter.this).mRootView).showSmallLoadingView(false);
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber, io.reactivex.Observer
            public void onError(Throwable th) {
                super.onError(th);
                ((HPlayerContract.View) ((BasePresenter) HPlayerPresenter.this).mRootView).showSmallLoadingView(false);
            }
        });
    }

    public void updatePageData(int i, int i2) {
        if (i > 0) {
            for (int i3 = 0; i3 < this.videoDetail.getEpisodeTabList().size(); i3++) {
                this.videoDetail.getEpisodeTabList().get(i3).setIsShow(i == this.videoDetail.getEpisodeTabList().get(i3).getCurrentPage() ? 1 : 0);
            }
        }
        this.videoDetail.setEpisodeList(this.mPageData.get(Integer.valueOf(i)));
        ((HPlayerContract.View) this.mRootView).updateVideoInfo();
        for (int i4 = 0; i4 < this.videoDetail.getEpisodeList().size(); i4++) {
            this.videoDetail.getEpisodeList().get(i4).setIsHighlight(this.videoDetail.getEpisodeList().get(i4).getId() == i2);
        }
    }

    public void checkPlayLogic(VideoListBean videoListBean) {
        ((HPlayerContract.View) this.mRootView).resetPlayer();
        getPlayAddress(this.videoDetail.getId(), 0);
    }

    public void changeVideoId(VideoListBean videoListBean, int i) {
        VideoListBean videoListBean2 = this.playBean;
        if (videoListBean2 != null) {
            videoListBean2.setIsHighlight(false);
        }
        this.playBean = videoListBean;
        checkPlayLogic(videoListBean);
        if (i > 0) {
            updatePageData(i, videoListBean.getId());
            ((HPlayerContract.View) this.mRootView).showTVPartList(this.mPageData.get(Integer.valueOf(i)));
        } else if (!this.mPageData.isEmpty()) {
            boolean z = false;
            for (Map.Entry<Integer, List<VideoListBean>> entry : this.mPageData.entrySet()) {
                if (z) {
                    break;
                }
                List<VideoListBean> value = entry.getValue();
                int i2 = 0;
                while (true) {
                    if (i2 >= value.size()) {
                        break;
                    } else if (value.get(i2).getId() == videoListBean.getId()) {
                        updatePageData(entry.getKey().intValue(), videoListBean.getId());
                        z = true;
                        break;
                    } else {
                        i2++;
                    }
                }
            }
        } else {
            for (int i3 = 0; i3 < this.videoDetail.getEpisodeList().size(); i3++) {
                this.videoDetail.getEpisodeList().get(i3).setIsHighlight(this.videoDetail.getEpisodeList().get(i3).getId() == videoListBean.getId());
            }
            ((HPlayerContract.View) this.mRootView).showTVPartList(this.videoDetail.getEpisodeList());
        }
        ((HPlayerContract.View) this.mRootView).scrollPartPos();
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0039, code lost:
        if (r6 >= r5.videoDetail.getEpisodeTabList().size()) goto L_0x0061;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x004b, code lost:
        if (r5.videoDetail.getEpisodeTabList().get(r6).getIsShow() != 1) goto L_0x005e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x004d, code lost:
        r1 = r5.videoDetail.getEpisodeTabList().get(r6).getCurrentPage();
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x005e, code lost:
        r6 = r6 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0061, code lost:
        r6 = -1;
        r1 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x006e, code lost:
        if (r0 == (r5.videoDetail.getEpisodeList().size() - 1)) goto L_0x0081;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0070, code lost:
        changeVideoId(r5.videoDetail.getEpisodeList().get(r0 + 1), r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0081, code lost:
        if (r6 == (-1)) goto L_0x00ab;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x008e, code lost:
        if (r6 != (r5.videoDetail.getEpisodeTabList().size() - 1)) goto L_0x0091;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0091, code lost:
        r6 = r5.videoDetail.getEpisodeTabList().get(r6 + 1).getCurrentPage();
        getEpisodePageData(r6, new com.seven.movie.player.mvp.presenter.HPlayerPresenter.AnonymousClass14(r5));
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00ab, code lost:
        android.util.Log.d("checkAutoPlay", "全剧终==========");
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00b3, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00b8, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:?, code lost:
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void checkAutoPlay(boolean r6) {
        /*
            r5 = this;
            com.seven.movie.commonservice.ad.bean.PVideoDetail r6 = r5.videoDetail
            int r6 = r6.getType()
            boolean r6 = com.seven.movie.commonres.utils.CommonUtils.isEpisode(r6)
            if (r6 != 0) goto L_0x000d
            return
        L_0x000d:
            r6 = 0
            r0 = 0
        L_0x000f:
            com.seven.movie.commonservice.ad.bean.PVideoDetail r1 = r5.videoDetail
            java.util.List r1 = r1.getEpisodeList()
            int r1 = r1.size()
            if (r0 >= r1) goto L_0x00b8
            com.seven.movie.commonservice.ad.bean.PVideoDetail r1 = r5.videoDetail
            java.util.List r1 = r1.getEpisodeList()
            java.lang.Object r1 = r1.get(r0)
            com.seven.movie.commonservice.content.bean.VideoListBean r1 = (com.seven.movie.commonservice.content.bean.VideoListBean) r1
            boolean r1 = r1.isIsHighlight()
            if (r1 == 0) goto L_0x00b4
        L_0x002d:
            com.seven.movie.commonservice.ad.bean.PVideoDetail r1 = r5.videoDetail
            java.util.List r1 = r1.getEpisodeTabList()
            int r1 = r1.size()
            r2 = -1
            r3 = 1
            if (r6 >= r1) goto L_0x0061
            com.seven.movie.commonservice.ad.bean.PVideoDetail r1 = r5.videoDetail
            java.util.List r1 = r1.getEpisodeTabList()
            java.lang.Object r1 = r1.get(r6)
            com.seven.movie.commonservice.content.bean.VideoPageListBean r1 = (com.seven.movie.commonservice.content.bean.VideoPageListBean) r1
            int r1 = r1.getIsShow()
            if (r1 != r3) goto L_0x005e
            com.seven.movie.commonservice.ad.bean.PVideoDetail r1 = r5.videoDetail
            java.util.List r1 = r1.getEpisodeTabList()
            java.lang.Object r1 = r1.get(r6)
            com.seven.movie.commonservice.content.bean.VideoPageListBean r1 = (com.seven.movie.commonservice.content.bean.VideoPageListBean) r1
            int r1 = r1.getCurrentPage()
            goto L_0x0063
        L_0x005e:
            int r6 = r6 + 1
            goto L_0x002d
        L_0x0061:
            r6 = -1
            r1 = -1
        L_0x0063:
            com.seven.movie.commonservice.ad.bean.PVideoDetail r4 = r5.videoDetail
            java.util.List r4 = r4.getEpisodeList()
            int r4 = r4.size()
            int r4 = r4 - r3
            if (r0 == r4) goto L_0x0081
            com.seven.movie.commonservice.ad.bean.PVideoDetail r6 = r5.videoDetail
            java.util.List r6 = r6.getEpisodeList()
            int r0 = r0 + r3
            java.lang.Object r6 = r6.get(r0)
            com.seven.movie.commonservice.content.bean.VideoListBean r6 = (com.seven.movie.commonservice.content.bean.VideoListBean) r6
            r5.changeVideoId(r6, r1)
            goto L_0x00b8
        L_0x0081:
            if (r6 == r2) goto L_0x00ab
            com.seven.movie.commonservice.ad.bean.PVideoDetail r0 = r5.videoDetail
            java.util.List r0 = r0.getEpisodeTabList()
            int r0 = r0.size()
            int r0 = r0 - r3
            if (r6 != r0) goto L_0x0091
            goto L_0x00ab
        L_0x0091:
            com.seven.movie.commonservice.ad.bean.PVideoDetail r0 = r5.videoDetail
            java.util.List r0 = r0.getEpisodeTabList()
            int r6 = r6 + r3
            java.lang.Object r6 = r0.get(r6)
            com.seven.movie.commonservice.content.bean.VideoPageListBean r6 = (com.seven.movie.commonservice.content.bean.VideoPageListBean) r6
            int r6 = r6.getCurrentPage()
            com.seven.movie.player.mvp.presenter.HPlayerPresenter$14 r0 = new com.seven.movie.player.mvp.presenter.HPlayerPresenter$14
            r0.<init>()
            r5.getEpisodePageData(r6, r0)
            goto L_0x00b8
        L_0x00ab:
            java.lang.String r6 = "checkAutoPlay"
            java.lang.String r0 = "全剧终=========="
            android.util.Log.d(r6, r0)
            return
        L_0x00b4:
            int r0 = r0 + 1
            goto L_0x000f
        L_0x00b8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.player.mvp.presenter.HPlayerPresenter.checkAutoPlay(boolean):void");
    }

    public void setCanPlay(boolean z) {
        this.isCanPlay = z;
    }

    public void setPlayType(int i) {
        this.playType = i;
    }
}

package com.seven.movie.player.mvp.presenter;

import android.app.Dialog;
import android.os.Bundle;
import android.util.Log;
import com.alibaba.android.arouter.launcher.ARouter;
import com.common.use.util.StringUtils;
import com.common.use.util.ToastUtils;
import com.jess.arms.di.scope.FragmentScope;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.BasePresenter;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.commondata.entity.model.VideoExtraInfo;
import com.seven.movie.commonres.helper.CommonInterface.TabClickCallBack;
import com.seven.movie.commonres.utils.CommonUtils;
import com.seven.movie.commonres.widget.dialog.JumpDialog;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.core.RouterHub.CacheComponent;
import com.seven.movie.commonsdk.core.RouterHub.ContentComponent;
import com.seven.movie.commonservice.CacheManager;
import com.seven.movie.commonservice.ad.bean.PBootADs;
import com.seven.movie.commonservice.ad.bean.PVideoAddr;
import com.seven.movie.commonservice.ad.bean.PVideoDetail;
import com.seven.movie.commonservice.ad.bean.ResourceEntity;
import com.seven.movie.commonservice.ad.bean.VideoType;
import com.seven.movie.commonservice.api.ApiConstant.ENTRY_PLAY_TYPE;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.cache.bean.DownloadData;
import com.seven.movie.commonservice.cache.entity.ISessionSysConfig;
import com.seven.movie.commonservice.cache.service.CacheService;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.content.bean.DeleteLikeq;
import com.seven.movie.commonservice.content.bean.Likeq;
import com.seven.movie.commonservice.content.bean.PageParamReq;
import com.seven.movie.commonservice.content.bean.VideoListBean;
import com.seven.movie.commonservice.content.bean.VideoPageListBean;
import com.seven.movie.commonservice.content.service.ContentModelService;
import com.seven.movie.commonservice.player.bean.AddressInfoq;
import com.seven.movie.commonservice.user.bean.Feedbackq;
import com.seven.movie.commonservice.user.service.UserModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.player.mvp.contract.HPlayerContract$View;
import com.seven.movie.player.mvp.contract.HPlayerContract.Model;
import com.seven.movie.player.mvp.model.entity.req.AddrParamReq;
import com.seven.movie.player.mvp.model.entity.req.DownAdressReq;
import com.seven.movie.player.mvp.model.entity.req.HistoryInfoq;
import com.seven.movie.player.mvp.ui.playercontroller.page.PlayerPageManager;
import com.seven.movie.player.mvp.ui.widget.PlayerBottomView.DownloadStatus;
import com.seven.movie.player.mvp.uitls.ResolutionUtils;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;
import javax.inject.Inject;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;

@FragmentScope
public class HPlayerPresenter extends HLWBasePresenter<Model, HPlayerContract$View> {
    boolean isCanPlay = false;
    public boolean isQueryDownAddress = false;
    boolean isVip = true;
    public CacheService mCacheService;
    private ContentModelService mContentModelService;
    HashMap<Integer, List<VideoListBean>> mPageData = new HashMap();
    PBootADs otherBootADs;
    PBootADs pBootADs;
    PVideoAddr pVideoAddr;
    public VideoListBean playBean;
    public int playType;
    boolean reloadLogin = false;
    public String searchKey = "";
    protected UserModelService userModelService;
    PVideoDetail videoDetail;
    public VideoExtraInfo videoExtraInfo;

    public String getVideoRes(int i) {
        String str = VideoType.TYPE_V360P_RESOLUTION;
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? str : VideoType.TYPE_V1080P_RESOLUTIO : VideoType.TYPE_V720P_RESOLUTIO : VideoType.TYPE_V480P_RESOLUTIO : str;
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
    public HPlayerPresenter(Model model, HPlayerContract$View hPlayerContract$View) {
        super(model, hPlayerContract$View);
        ARouter.getInstance().inject(this);
        this.mCacheService = (CacheService) ARouterUtils.convertServiceForUri(CacheComponent.CACHE_SERVICE);
        this.mContentModelService = (ContentModelService) ARouterUtils.convertServiceForUri(ContentComponent.CONTENT_SERVICE);
        this.userModelService = (UserModelService) ARouterUtils.convertServiceForUri(RouterHub.USER_MODEL_SERVICE);
    }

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
        if (videoExtraInfo != null && videoExtraInfo.getType().equals(ENTRY_PLAY_TYPE.SHORT_VIDEO)) {
            setpVideoAddr(this.videoExtraInfo.getVideoAddr());
            ((HPlayerContract$View) this.mRootView).getPlayAddressSuccess(this.videoExtraInfo.getVideoAddr(), this.videoExtraInfo.getPosition());
            ((HPlayerContract$View) this.mRootView).setVideoTitle(this.videoExtraInfo.getVideoTitle());
            this.isCanPlay = true;
        }
        ((Model) this.mModel).getVideoDetail(addressInfoq.getVodId()).compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new HPlayerPresenter$1(this, this.mApplication));
    }

    private void videoDetailCheck() {
        videoDetailCheck(null);
    }

    private void videoDetailCheck(PVideoAddr pVideoAddr) {
        if (this.videoDetail.getEpisodeList() != null) {
            for (int i = 0; i < this.videoDetail.getEpisodeList().size(); i++) {
                if (((VideoListBean) this.videoDetail.getEpisodeList().get(i)).isIsHighlight()) {
                    this.playBean = (VideoListBean) this.videoDetail.getEpisodeList().get(i);
                    break;
                }
            }
        }
        if (this.videoDetail.getEpisodeTabList() != null) {
            for (int i2 = 0; i2 < this.videoDetail.getEpisodeTabList().size(); i2++) {
                if (((VideoPageListBean) this.videoDetail.getEpisodeTabList().get(i2)).getIsShow() == 1) {
                    this.mPageData.put(Integer.valueOf(((VideoPageListBean) this.videoDetail.getEpisodeTabList().get(i2)).getCurrentPage()), this.videoDetail.getEpisodeList());
                    break;
                }
            }
        }
        ((HPlayerContract$View) this.mRootView).getDetailSuccess(this.videoDetail);
        VideoExtraInfo videoExtraInfo = this.videoExtraInfo;
        if (videoExtraInfo == null || !videoExtraInfo.getType().equals(ENTRY_PLAY_TYPE.SHORT_VIDEO)) {
            this.isCanPlay = this.videoDetail.isCanPlay();
            ((HPlayerContract$View) this.mRootView).refreshDownloadStatus(this.mCacheService.getDownStateByVideoId(this.videoDetail.getId()));
            if (pVideoAddr == null) {
                toPlayCheck(this.videoDetail.getId(), getPosition());
            } else {
                checkPlayAddress(pVideoAddr, getPosition());
            }
            return;
        }
        ((HPlayerContract$View) this.mRootView).setPreviewData();
    }

    public int getPosition() {
        ISessionSysConfig iSessionSysConfig = SessionManager.getDefault();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("vrecord_");
        stringBuilder.append(this.videoDetail.getId());
        stringBuilder.append("_");
        VideoListBean videoListBean = this.playBean;
        int i = 0;
        stringBuilder.append(videoListBean != null ? videoListBean.getId() : 0);
        Object commonCache = iSessionSysConfig.getCommonCache(stringBuilder.toString());
        int position = this.videoDetail.getPosition();
        videoListBean = this.playBean;
        if (videoListBean != null) {
            if (position > videoListBean.getDuration()) {
                i *= 1000;
                if (StringUtils.isNotEmpty(commonCache)) {
                    try {
                        i = Integer.parseInt(commonCache);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                return i;
            }
        } else if (position > this.videoDetail.getDuration()) {
            i *= 1000;
            if (StringUtils.isNotEmpty(commonCache)) {
                i = Integer.parseInt(commonCache);
            }
            return i;
        }
        i = position;
        i *= 1000;
        if (StringUtils.isNotEmpty(commonCache)) {
            i = Integer.parseInt(commonCache);
        }
        return i;
    }

    public void toPlayCheck(int i, int i2) {
        getPlayAddress(i, i2);
    }

    public void getPlayAddress(int i, int i2) {
        AddrParamReq addrParamReq = new AddrParamReq();
        addrParamReq.setVodInfoId(i);
        addrParamReq.setType(this.videoDetail.getType());
        i = this.playBean;
        if (i != 0) {
            addrParamReq.setVodId(i.getId());
        }
        if (this.playBean != 0) {
            if ("1".equals(SessionManager.getDefault().getCommonCache("settingSkip")) != 0 && this.playBean.getStartEndTime().getS() > 0) {
                i2 = Math.max(i2, this.playBean.getStartEndTime().getS() * 1000);
            }
        }
        getPvideoAddr(addrParamReq).compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new HPlayerPresenter$2(this, this.mApplication, i2));
    }

    private void checkPlayAddress(PVideoAddr pVideoAddr, int i) {
        setpVideoAddr(pVideoAddr);
        ((HPlayerContract$View) this.mRootView).getPlayAddressSuccess(pVideoAddr, i);
        ((HPlayerContract$View) this.mRootView).refreshDownloadStatus(this.mCacheService.getDownStateByVideoId(this.videoDetail.getId()));
        this.isCanPlay = true;
        if (getVideoDetail().isNeedDeductTimes() != null) {
            SessionManager.getDefault().setLongVideoCount(SessionManager.getDefault().getSessionUser().getViewElse() - 1);
            EventBus.getDefault().post(Integer.valueOf(8), EventBusHub.REFRESH_USERINFO);
        }
    }

    public Observable<BaseRep<PVideoAddr>> getPvideoAddr(AddrParamReq addrParamReq) {
        AddressInfoq addressInfoq = new AddressInfoq();
        addressInfoq.setVodId(addrParamReq.getVodInfoId());
        addressInfoq.setPlayType(this.playType);
        return ((Model) this.mModel).getPlayAddress(addressInfoq);
    }

    public void getDownloadAddress(int i, int i2) {
        if (!this.isQueryDownAddress) {
            this.isQueryDownAddress = true;
            ((Model) this.mModel).getDownloadAddress(i2).compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new HPlayerPresenter$3(this, this.mApplication, i));
        }
    }

    public void doCollect(boolean z, int i) {
        if (z) {
            DeleteLikeq deleteLikeq = new DeleteLikeq();
            deleteLikeq.setId(Arrays.asList(new Integer[]{Integer.valueOf(this.videoDetail.getId())}));
            deleteLikeq.setLikesType(i);
            this.mContentModelService.deleteCollect(composeHasLoading(this.mApplication, this.mRootView), new HPlayerPresenter$4(this, deleteLikeq, z), deleteLikeq);
            return;
        }
        Likeq likeq = new Likeq();
        likeq.setId(Integer.valueOf(this.videoDetail.getId()));
        likeq.setLikesType(i);
        this.mContentModelService.addCollect(composeHasLoading(this.mApplication, this.mRootView), new HPlayerPresenter$5(this, likeq, z), likeq);
    }

    public void doFeedBack(Feedbackq feedbackq) {
        feedbackq.setVideoId(getVideoDetail().getId());
        ((Model) this.mModel).submitFeedBack(feedbackq).compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new HPlayerPresenter$6(this, this.mApplication));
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
            ISessionSysConfig iSessionSysConfig = SessionManager.getDefault();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("vrecord_");
            stringBuilder.append(historyInfoq.getId());
            stringBuilder.append("_");
            VideoListBean videoListBean2 = this.playBean;
            if (videoListBean2 != null) {
                i2 = videoListBean2.getId();
            }
            stringBuilder.append(i2);
            String stringBuilder2 = stringBuilder.toString();
            stringBuilder = new StringBuilder();
            stringBuilder.append(i);
            stringBuilder.append("");
            iSessionSysConfig.putCommonCache(stringBuilder2, stringBuilder.toString());
            ((Model) this.mModel).addHistory(historyInfoq).compose(composeNoLoading()).subscribe(new HPlayerPresenter$7(this, this.mApplication));
        }
    }

    public void queryShareAddr(String str, String str2) {
        ((Model) this.mModel).queryShareAddr(str).compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new HPlayerPresenter$8(this, this.mApplication, str2));
    }

    @Subscriber(tag = "submit_feedback")
    public void requestFeedBack(Feedbackq feedbackq) {
        doFeedBack(feedbackq);
    }

    @Subscriber(tag = "refresh_userInfo")
    public void refreshDownloadData(int i) {
        if ((i == 2 || i == 3) && PlayerPageManager.getInstance().getPlayerStatus() != 0) {
            i = this.videoDetail;
            if (i != 0) {
                ((HPlayerContract$View) this.mRootView).restartPlay(i.getId());
            }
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
        String str = "";
        if (i == 1) {
            i = new StringBuilder();
            i.append(getpVideoAddr().getSizeMap().getV360P());
            i.append(str);
            return i.toString();
        } else if (i == 2) {
            i = new StringBuilder();
            i.append(getpVideoAddr().getSizeMap().getV480P());
            i.append(str);
            return i.toString();
        } else if (i == 3) {
            i = new StringBuilder();
            i.append(getpVideoAddr().getSizeMap().getV720P());
            i.append(str);
            return i.toString();
        } else if (i != 4) {
            i = new StringBuilder();
            i.append(getpVideoAddr().getSizeMap().getV360P());
            i.append(str);
            return i.toString();
        } else {
            i = new StringBuilder();
            i.append(getpVideoAddr().getSizeMap().getV1080P());
            i.append(str);
            return i.toString();
        }
    }

    public void showShareDialog(String str) {
        Dialog jumpDialog = new JumpDialog(AppManager.getAppManager().getTopActivity());
        jumpDialog.show();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("邀请好友注册享受");
        stringBuilder.append(StringUtils.emptyString(str));
        stringBuilder.append("画质影片");
        jumpDialog.setOnlyContent(stringBuilder.toString());
        jumpDialog.setRightText("立即分享");
        jumpDialog.onConfirmClickListener(new HPlayerPresenter$9(this));
        jumpDialog.onTipCliclistener(null, ChannelInfoMgr.getPaySwitch(), new HPlayerPresenter$10(this));
    }

    public List<String> getHotspot() {
        List<String> arrayList = new ArrayList();
        for (int i = 0; i < 20; i++) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("");
            stringBuilder.append(i);
            arrayList.add(stringBuilder.toString());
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
        this.userModelService.getUserInfo(composeNoLoading(), new HPlayerPresenter$11(this));
    }

    @Subscriber(tag = "download_video")
    private void getDownloadAdress(ResourceEntity resourceEntity) {
        DownAdressReq downAdressReq = new DownAdressReq();
        downAdressReq.setType(this.videoDetail.getType());
        downAdressReq.setVodInfoId(this.videoDetail.getId());
        downAdressReq.setVodId(new ArrayList());
        getDownloadAddress(resourceEntity.getResolution(), downAdressReq.getVodInfoId());
    }

    public void doDownload(int i, PVideoAddr pVideoAddr) {
        BasePresenter basePresenter = this;
        int i2 = i;
        String m3u8FormatByClarity = ResolutionUtils.getM3u8FormatByClarity(pVideoAddr.getM3u8FormatMap(), i2);
        int videoSizeByClarity = ResolutionUtils.getVideoSizeByClarity(pVideoAddr.getSizeMap(), i2);
        if (!StringUtils.isEmpty(m3u8FormatByClarity)) {
            if (videoSizeByClarity > 0) {
                String str;
                CharSequence charSequence = "";
                if (basePresenter.videoDetail.getFemaleList() == null || basePresenter.videoDetail.getFemaleList().size() <= 0) {
                    str = charSequence;
                } else {
                    String replace = basePresenter.videoDetail.getFemaleList().toString().replace("[", charSequence).replace("]", charSequence);
                    str = replace.substring(0, replace.length() - 1);
                }
                String videoHost = SessionManager.getDefault().getVideoHost(m3u8FormatByClarity);
                if (basePresenter.mCacheService.addDownTask(DownloadData.createData(basePresenter.videoDetail.getName(), basePresenter.videoDetail.getId(), basePresenter.videoDetail.getType(), basePresenter.videoDetail.getVodImgRs().getHorizontalLarge(), basePresenter.videoDetail.getDuration(), basePresenter.videoDetail.getVodNumber(), str, videoHost, (long) videoSizeByClarity, i, pVideoAddr.getRotate(), basePresenter.videoDetail.getVodImgRs().getVerticallyPath()), m3u8FormatByClarity, new HPlayerPresenter$12(basePresenter))) {
                    ToastUtils.showShort("缓存任务创建成功");
                    ((HPlayerContract$View) basePresenter.mRootView).setIvDownloadState(DownloadStatus.DOWNLOADING);
                    EventBus.getDefault().post(charSequence, EventBusHub.REFRESH_DOWN_DATA);
                }
                return;
            }
        }
        ToastUtils.showShort("该清晰度缓存地址获取失败");
    }

    public void getEpisodePageData(int i, TabClickCallBack tabClickCallBack) {
        if (this.mPageData.get(Integer.valueOf(i)) != null) {
            tabClickCallBack.success((List) this.mPageData.get(Integer.valueOf(i)));
            return;
        }
        ((HPlayerContract$View) this.mRootView).showSmallLoadingView(true);
        PageParamReq pageParamReq = new PageParamReq();
        pageParamReq.setCurrentPage(i);
        pageParamReq.setVodId(this.videoDetail.getId());
        ((Model) this.mModel).searchEpisodePage(pageParamReq).compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new HPlayerPresenter$13(this, this.mApplication, i, tabClickCallBack));
    }

    public void updatePageData(int i, int i2) {
        if (i > 0) {
            for (int i3 = 0; i3 < this.videoDetail.getEpisodeTabList().size(); i3++) {
                ((VideoPageListBean) this.videoDetail.getEpisodeTabList().get(i3)).setIsShow(i == ((VideoPageListBean) this.videoDetail.getEpisodeTabList().get(i3)).getCurrentPage() ? 1 : 0);
            }
        }
        this.videoDetail.setEpisodeList((List) this.mPageData.get(Integer.valueOf(i)));
        ((HPlayerContract$View) this.mRootView).updateVideoInfo();
        for (i = 0; i < this.videoDetail.getEpisodeList().size(); i++) {
            ((VideoListBean) this.videoDetail.getEpisodeList().get(i)).setIsHighlight(((VideoListBean) this.videoDetail.getEpisodeList().get(i)).getId() == i2);
        }
    }

    public void checkPlayLogic(VideoListBean videoListBean) {
        ((HPlayerContract$View) this.mRootView).resetPlayer();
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
            ((HPlayerContract$View) this.mRootView).showTVPartList((List) this.mPageData.get(Integer.valueOf(i)));
        } else if (this.mPageData.isEmpty() == 0) {
            Object obj = null;
            for (Entry entry : this.mPageData.entrySet()) {
                if (obj != null) {
                    break;
                }
                List list = (List) entry.getValue();
                for (int i2 = 0; i2 < list.size(); i2++) {
                    if (((VideoListBean) list.get(i2)).getId() == videoListBean.getId()) {
                        updatePageData(((Integer) entry.getKey()).intValue(), videoListBean.getId());
                        obj = 1;
                        break;
                    }
                }
            }
        } else {
            for (i = 0; i < this.videoDetail.getEpisodeList().size(); i++) {
                ((VideoListBean) this.videoDetail.getEpisodeList().get(i)).setIsHighlight(((VideoListBean) this.videoDetail.getEpisodeList().get(i)).getId() == videoListBean.getId());
            }
            ((HPlayerContract$View) this.mRootView).showTVPartList(this.videoDetail.getEpisodeList());
        }
        ((HPlayerContract$View) this.mRootView).scrollPartPos();
    }

    public void checkAutoPlay(boolean z) {
        if (CommonUtils.isEpisode(this.videoDetail.getType())) {
            z = false;
            for (int i = 0; i < this.videoDetail.getEpisodeList().size(); i++) {
                if (((VideoListBean) this.videoDetail.getEpisodeList().get(i)).isIsHighlight()) {
                    int currentPage;
                    while (z < this.videoDetail.getEpisodeTabList().size()) {
                        if (((VideoPageListBean) this.videoDetail.getEpisodeTabList().get(z)).getIsShow() == 1) {
                            currentPage = ((VideoPageListBean) this.videoDetail.getEpisodeTabList().get(z)).getCurrentPage();
                            break;
                        }
                        z++;
                    }
                    z = true;
                    currentPage = -1;
                    if (i != this.videoDetail.getEpisodeList().size() - 1) {
                        changeVideoId((VideoListBean) this.videoDetail.getEpisodeList().get(i + 1), currentPage);
                    } else {
                        if (!z) {
                            if (z != this.videoDetail.getEpisodeTabList().size() - 1) {
                                z = ((VideoPageListBean) this.videoDetail.getEpisodeTabList().get(z + true)).getCurrentPage();
                                getEpisodePageData(z, new HPlayerPresenter$14(this, z));
                            }
                        }
                        Log.d("checkAutoPlay", "全剧终==========");
                        return;
                    }
                }
            }
        }
    }

    public void setCanPlay(boolean z) {
        this.isCanPlay = z;
    }

    public void setPlayType(int i) {
        this.playType = i;
    }
}

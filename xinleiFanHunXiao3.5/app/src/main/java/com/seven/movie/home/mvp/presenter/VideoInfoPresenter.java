package com.seven.movie.home.mvp.presenter;

import android.os.Bundle;
import com.common.use.util.ArrayUtils;
import com.jess.arms.mvp.BasePresenter;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.content.bean.PVideoPage;
import com.seven.movie.commonservice.content.bean.UpInfop;
import com.seven.movie.commonservice.content.bean.VideoDataBean;
import com.seven.movie.commonservice.content.event.CollectEvent;
import com.seven.movie.commonservice.lvideo.service.FileCacheService;
import com.seven.movie.commonservice.lvideo.service.LVideoModelService;
import com.seven.movie.commonservice.lvideo.service.VideoDataService;
import com.seven.movie.commonservice.p069ad.bean.PBootADs;
import com.seven.movie.commonservice.p069ad.service.ADBizService;
import com.seven.movie.commonservice.svideo.bean.QVideoInfo;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.home.mvp.contract.VideoInfoContract;
import com.seven.movie.home.mvp.p080ui.adapter.ActressAdapter;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import org.simple.eventbus.Subscriber;

@FragmentScope
/* loaded from: classes.dex */
public class VideoInfoPresenter extends HLWBasePresenter<VideoInfoContract.Model, VideoInfoContract.View> {
    public static final String EVENT_ATTENTION_UP_FAIL = "event_attention_up_fail";
    private boolean thirdPartyVideoRecommendList;
    private UpInfop upInfo;
    int currentPage = 0;

    /* renamed from: id */
    int f2186id = 0;
    List<PVideoPage> allData = new ArrayList();
    List<PVideoPage> avNumberData = new ArrayList();
    private boolean isLoadAVNumData = false;
    VideoDataService mVideoDataService = (VideoDataService) ARouterUtils.convertServiceForUri(RouterHub.LittleVideoComponent.LVIDEO_DATA_SERVICE);
    private LVideoModelService mLVideoModelService = (LVideoModelService) ARouterUtils.convertServiceForUri(RouterHub.LittleVideoComponent.LVIDEO_MODEL_SERVICE);
    FileCacheService searchLikeService = (FileCacheService) ARouterUtils.convertServiceForUri(RouterHub.SearchComponent.SEARCH_LIKE_SERVICE);
    ADBizService mADService = (ADBizService) ARouterUtils.convertServiceForUri(RouterHub.ADComponent.FETCH_AD_SERVICE);

    public List<VideoDataBean> getAllData() {
        return convertToAdVideoData(getPvideoPage(this.allData));
    }

    public List<VideoDataBean> getAvNumberData() {
        return convertToAdVideoData(getPvideoPage(this.avNumberData));
    }

    public List<VideoDataBean> convertToAdVideoData(List<VideoDataBean> list) {
        PBootADs fetchRandomADByKey = this.mADService.fetchRandomADByKey("RECOMMEND_AD");
        if (fetchRandomADByKey == null) {
            return list;
        }
        VideoDataBean videoDataBean = new VideoDataBean();
        videoDataBean.setBootADs(fetchRandomADByKey);
        if (ArrayUtils.isEmpty(list)) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(videoDataBean);
            return arrayList;
        } else if (list.size() < 3) {
            list.add(videoDataBean);
            return list;
        } else {
            ArrayList arrayList2 = new ArrayList();
            for (int i = 0; i < list.size(); i++) {
                arrayList2.add(list.get(i));
                if (i == 2) {
                    arrayList2.add(videoDataBean);
                }
            }
            return arrayList2;
        }
    }

    @Inject
    public VideoInfoPresenter(VideoInfoContract.Model model, VideoInfoContract.View view) {
        super(model, view);
        this.mLVideoModelService.initModelService(this.mRepositoryManager);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Bundle bundle) {
        super.init(bundle);
    }

    public void setUpInfo(UpInfop upInfop) {
        this.upInfo = upInfop;
    }

    public void initLikeData(int i, final int i2) {
        this.f2186id = i;
        QVideoInfo qVideoInfo = new QVideoInfo();
        qVideoInfo.setVodId(i);
        qVideoInfo.setIsOnly(i2);
        BasePageReq<QVideoInfo> basePageReq = new BasePageReq<>();
        basePageReq.setCurrentPage(0);
        basePageReq.setPageSize(15);
        basePageReq.setData(qVideoInfo);
        if (!this.isLoadAVNumData) {
            if (i2 != 1) {
                this.isLoadAVNumData = false;
            }
            this.searchLikeService.searchLike(basePageReq, this.thirdPartyVideoRecommendList, composeHasLoading(this.mApplication, this.mRootView), new NetModelCallback<List<PVideoPage>>() { // from class: com.seven.movie.home.mvp.presenter.VideoInfoPresenter.1
                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onError(Throwable th) {
                    NetModelCallback.CC.$default$onError(this, th);
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onFail(String str, String str2) {
                    NetModelCallback.CC.$default$onFail(this, str, str2);
                }

                public void onSuccess(List<PVideoPage> list) {
                    ArrayList arrayList = new ArrayList();
                    if (!ArrayUtils.isEmpty(list)) {
                        for (PVideoPage pVideoPage : list) {
                            if (pVideoPage.getId() != -1) {
                                arrayList.add(pVideoPage);
                            }
                        }
                    }
                    boolean z = true;
                    if (i2 == 1) {
                        VideoInfoPresenter videoInfoPresenter = VideoInfoPresenter.this;
                        videoInfoPresenter.avNumberData = arrayList;
                        videoInfoPresenter.isLoadAVNumData = true;
                        return;
                    }
                    VideoInfoPresenter videoInfoPresenter2 = VideoInfoPresenter.this;
                    videoInfoPresenter2.allData = arrayList;
                    if (((BasePresenter) videoInfoPresenter2).mRootView != null) {
                        ((VideoInfoContract.View) ((BasePresenter) VideoInfoPresenter.this).mRootView).initLikeDataSuccess(VideoInfoPresenter.this.getPvideoPage(arrayList));
                        ((VideoInfoContract.View) ((BasePresenter) VideoInfoPresenter.this).mRootView).initLikeDataError("noData");
                    }
                    if (((BasePresenter) VideoInfoPresenter.this).mRootView != null) {
                        VideoInfoContract.View view = (VideoInfoContract.View) ((BasePresenter) VideoInfoPresenter.this).mRootView;
                        if (arrayList.size() <= 0) {
                            z = false;
                        }
                        view.setAvNumberSelect(z);
                    }
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public void onFail(String str) {
                    if (((BasePresenter) VideoInfoPresenter.this).mRootView != null) {
                        ((VideoInfoContract.View) ((BasePresenter) VideoInfoPresenter.this).mRootView).initLikeDataError(str);
                    }
                }
            });
        } else if (i2 == 1) {
            ((VideoInfoContract.View) this.mRootView).initLikeDataSuccess(getAvNumberData());
        } else {
            ((VideoInfoContract.View) this.mRootView).initLikeDataSuccess(getAllData());
        }
    }

    public void queryAvNumberLikeData(int i) {
        QVideoInfo qVideoInfo = new QVideoInfo();
        qVideoInfo.setVodId(i);
        qVideoInfo.setIsOnly(1);
        BasePageReq<QVideoInfo> basePageReq = new BasePageReq<>();
        basePageReq.setCurrentPage(0);
        basePageReq.setPageSize(20);
        basePageReq.setData(qVideoInfo);
        this.searchLikeService.searchLike(basePageReq, this.thirdPartyVideoRecommendList, composeHasLoading(this.mApplication, this.mRootView), new NetModelCallback<List<PVideoPage>>() { // from class: com.seven.movie.home.mvp.presenter.VideoInfoPresenter.2
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(List<PVideoPage> list) {
                ArrayList arrayList = new ArrayList();
                if (!ArrayUtils.isEmpty(list)) {
                    for (PVideoPage pVideoPage : list) {
                        if (pVideoPage.getId() != -1) {
                            arrayList.add(pVideoPage);
                        }
                    }
                }
                VideoInfoPresenter videoInfoPresenter = VideoInfoPresenter.this;
                videoInfoPresenter.avNumberData = arrayList;
                if (((BasePresenter) videoInfoPresenter).mRootView != null) {
                    ((VideoInfoContract.View) ((BasePresenter) VideoInfoPresenter.this).mRootView).setAvNumberSelect(arrayList.size() > 0);
                }
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
                if (((BasePresenter) VideoInfoPresenter.this).mRootView != null) {
                    ((VideoInfoContract.View) ((BasePresenter) VideoInfoPresenter.this).mRootView).initLikeDataError(str);
                    ((VideoInfoContract.View) ((BasePresenter) VideoInfoPresenter.this).mRootView).setAvNumberSelect(false);
                }
            }
        });
    }

    public void attentionUpUser() {
        ShortAuthorRep shortAuthorRep = new ShortAuthorRep(this.upInfo.getUpAvatar(), this.upInfo.getUpUid(), this.upInfo.getUpName());
        shortAuthorRep.setRelation(this.upInfo.getRelation());
        ((VideoInfoContract.View) this.mRootView).showAttentionUp();
        this.mLVideoModelService.subscribeUpUser(compose(this.mApplication, this.mRootView), shortAuthorRep, new NetModelCallback<ShortAuthorRep>() { // from class: com.seven.movie.home.mvp.presenter.VideoInfoPresenter.3
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(ShortAuthorRep shortAuthorRep2) {
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
                ((VideoInfoContract.View) ((BasePresenter) VideoInfoPresenter.this).mRootView).showAttentionUp();
            }
        });
    }

    @Subscriber(tag = EventBusHub.PLAYER_LOAD.START)
    public void startLoad(String str) {
        initLikeData(this.f2186id, ((VideoInfoContract.View) this.mRootView).getOnly());
    }

    @Subscriber(tag = ActressAdapter.EVENT_ATTENTION_ACTRESS_FAIL)
    public void attentionFail(CollectEvent collectEvent) {
        ((VideoInfoContract.View) this.mRootView).showAttentionFail(collectEvent.getPosition());
    }

    public List<VideoDataBean> getPvideoPage(List<PVideoPage> list) {
        return convertToAdVideoData(this.mVideoDataService.getPvideoPage(list));
    }

    public boolean isThirdPartyVideoRecommendList() {
        return this.thirdPartyVideoRecommendList;
    }

    public void setThirdPartyVideoRecommendList(boolean z) {
        this.thirdPartyVideoRecommendList = z;
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void onDestroy() {
        super.onDestroy();
        FileCacheService fileCacheService = this.searchLikeService;
        if (fileCacheService != null) {
            fileCacheService.destroy();
        }
    }
}

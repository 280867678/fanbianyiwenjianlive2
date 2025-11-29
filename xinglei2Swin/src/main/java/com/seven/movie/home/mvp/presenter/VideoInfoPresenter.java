package com.seven.movie.home.mvp.presenter;

import android.os.Bundle;
import com.common.use.util.ArrayUtils;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonsdk.core.RouterHub.ADComponent;
import com.seven.movie.commonsdk.core.RouterHub.LittleVideoComponent;
import com.seven.movie.commonsdk.core.RouterHub.SearchComponent;
import com.seven.movie.commonservice.ad.bean.PBootADs;
import com.seven.movie.commonservice.ad.service.ADBizService;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.content.bean.PVideoPage;
import com.seven.movie.commonservice.content.bean.UpInfop;
import com.seven.movie.commonservice.content.bean.VideoDataBean;
import com.seven.movie.commonservice.content.event.CollectEvent;
import com.seven.movie.commonservice.lvideo.service.FileCacheService;
import com.seven.movie.commonservice.lvideo.service.LVideoModelService;
import com.seven.movie.commonservice.lvideo.service.VideoDataService;
import com.seven.movie.commonservice.svideo.bean.QVideoInfo;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.home.mvp.contract.VideoInfoContract$Model;
import com.seven.movie.home.mvp.contract.VideoInfoContract$View;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import org.simple.eventbus.Subscriber;

@FragmentScope
public class VideoInfoPresenter extends HLWBasePresenter<VideoInfoContract$Model, VideoInfoContract$View> {
    public static final String EVENT_ATTENTION_UP_FAIL = "event_attention_up_fail";
    List<PVideoPage> allData = new ArrayList();
    List<PVideoPage> avNumberData = new ArrayList();
    int currentPage = 0;
    int id = 0;
    private boolean isLoadAVNumData = false;
    ADBizService mADService;
    private LVideoModelService mLVideoModelService = ((LVideoModelService) ARouterUtils.convertServiceForUri(LittleVideoComponent.LVIDEO_MODEL_SERVICE));
    VideoDataService mVideoDataService = ((VideoDataService) ARouterUtils.convertServiceForUri(LittleVideoComponent.LVIDEO_DATA_SERVICE));
    FileCacheService searchLikeService;
    private boolean thirdPartyVideoRecommendList;
    private UpInfop upInfo;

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
            list = new ArrayList();
            list.add(videoDataBean);
            return list;
        } else if (list.size() < 3) {
            list.add(videoDataBean);
            return list;
        } else {
            List<VideoDataBean> arrayList = new ArrayList();
            for (int i = 0; i < list.size(); i++) {
                arrayList.add((VideoDataBean) list.get(i));
                if (i == 2) {
                    arrayList.add(videoDataBean);
                }
            }
            return arrayList;
        }
    }

    @Inject
    public VideoInfoPresenter(VideoInfoContract$Model videoInfoContract$Model, VideoInfoContract$View videoInfoContract$View) {
        super(videoInfoContract$Model, videoInfoContract$View);
        this.mLVideoModelService.initModelService(this.mRepositoryManager);
        this.searchLikeService = (FileCacheService) ARouterUtils.convertServiceForUri(SearchComponent.SEARCH_LIKE_SERVICE);
        this.mADService = (ADBizService) ARouterUtils.convertServiceForUri(ADComponent.FETCH_AD_SERVICE);
    }

    public void init(Bundle bundle) {
        super.init(bundle);
    }

    public void setUpInfo(UpInfop upInfop) {
        this.upInfo = upInfop;
    }

    public void initLikeData(int i, int i2) {
        this.id = i;
        QVideoInfo qVideoInfo = new QVideoInfo();
        qVideoInfo.setVodId(i);
        qVideoInfo.setIsOnly(i2);
        i = new BasePageReq();
        i.setCurrentPage(0);
        i.setPageSize(15);
        i.setData(qVideoInfo);
        if (this.isLoadAVNumData) {
            if (i2 == 1) {
                ((VideoInfoContract$View) this.mRootView).initLikeDataSuccess(getAvNumberData());
            } else {
                ((VideoInfoContract$View) this.mRootView).initLikeDataSuccess(getAllData());
            }
            return;
        }
        if (i2 != 1) {
            this.isLoadAVNumData = false;
        }
        this.searchLikeService.searchLike(i, this.thirdPartyVideoRecommendList, composeHasLoading(this.mApplication, this.mRootView), new VideoInfoPresenter$1(this, i2));
    }

    public void queryAvNumberLikeData(int i) {
        QVideoInfo qVideoInfo = new QVideoInfo();
        qVideoInfo.setVodId(i);
        qVideoInfo.setIsOnly(1);
        i = new BasePageReq();
        i.setCurrentPage(0);
        i.setPageSize(20);
        i.setData(qVideoInfo);
        this.searchLikeService.searchLike(i, this.thirdPartyVideoRecommendList, composeHasLoading(this.mApplication, this.mRootView), new VideoInfoPresenter$2(this));
    }

    public void attentionUpUser() {
        ShortAuthorRep shortAuthorRep = new ShortAuthorRep(this.upInfo.getUpAvatar(), this.upInfo.getUpUid(), this.upInfo.getUpName());
        shortAuthorRep.setRelation(this.upInfo.getRelation());
        ((VideoInfoContract$View) this.mRootView).showAttentionUp();
        this.mLVideoModelService.subscribeUpUser(compose(this.mApplication, this.mRootView), shortAuthorRep, new VideoInfoPresenter$3(this));
    }

    @Subscriber(tag = "load_start")
    public void startLoad(String str) {
        initLikeData(this.id, ((VideoInfoContract$View) this.mRootView).getOnly());
    }

    @Subscriber(tag = "event_attention_actress_fail")
    public void attentionFail(CollectEvent collectEvent) {
        ((VideoInfoContract$View) this.mRootView).showAttentionFail(collectEvent.getPosition());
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

    public void onDestroy() {
        super.onDestroy();
        FileCacheService fileCacheService = this.searchLikeService;
        if (fileCacheService != null) {
            fileCacheService.destroy();
        }
    }
}

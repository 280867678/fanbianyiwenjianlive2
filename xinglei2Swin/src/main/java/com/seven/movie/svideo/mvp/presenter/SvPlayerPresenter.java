package com.seven.movie.svideo.mvp.presenter;

import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonsdk.core.RouterHub.SearchComponent;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.content.event.CollectEvent;
import com.seven.movie.commonservice.lvideo.service.FileCacheService;
import com.seven.movie.commonservice.svideo.bean.QVideoInfo;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.svideo.mvp.contract.SvPlayerContract$Model;
import com.seven.movie.svideo.mvp.contract.SvPlayerContract$View;
import javax.inject.Inject;
import org.simple.eventbus.Subscriber;

@FragmentScope
public class SvPlayerPresenter extends HLWBasePresenter<SvPlayerContract$Model, SvPlayerContract$View> {
    int currentPage = 0;
    int id = 0;
    FileCacheService searchLikeService = ((FileCacheService) ARouterUtils.convertServiceForUri(SearchComponent.SEARCH_LIKE_SERVICE));

    @Inject
    public SvPlayerPresenter(SvPlayerContract$Model svPlayerContract$Model, SvPlayerContract$View svPlayerContract$View) {
        super(svPlayerContract$Model, svPlayerContract$View);
    }

    public void initLikeData(int i, boolean z) {
        int i2;
        this.id = i;
        QVideoInfo qVideoInfo = new QVideoInfo();
        qVideoInfo.setVodId(i);
        i = new BasePageReq();
        if (z) {
            i2 = 0;
        } else {
            i2 = this.currentPage;
        }
        i.setCurrentPage(i2);
        i.setPageSize(12);
        i.setData(qVideoInfo);
        this.searchLikeService.searchLike(i, false, composeHasLoading(this.mApplication, this.mRootView), new SvPlayerPresenter$1(this, z));
    }

    @Subscriber(tag = "load_start")
    public void startLoad(String str) {
        initLikeData(this.id, false);
    }

    @Subscriber(tag = "collect_action_player_sv_like")
    public void svCollectSuccess(CollectEvent collectEvent) {
        ((SvPlayerContract$View) this.mRootView).svCollect(collectEvent.getPosition());
    }

    public void onDestroy() {
        super.onDestroy();
        FileCacheService fileCacheService = this.searchLikeService;
        if (fileCacheService != null) {
            fileCacheService.destroy();
        }
    }
}

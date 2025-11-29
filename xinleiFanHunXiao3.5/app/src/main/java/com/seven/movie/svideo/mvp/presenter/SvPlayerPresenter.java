package com.seven.movie.svideo.mvp.presenter;

import com.common.use.util.ArrayUtils;
import com.jess.arms.mvp.BasePresenter;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.content.bean.PVideoPage;
import com.seven.movie.commonservice.content.event.CollectEvent;
import com.seven.movie.commonservice.lvideo.service.FileCacheService;
import com.seven.movie.commonservice.svideo.bean.QVideoInfo;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.svideo.mvp.contract.SvPlayerContract;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import org.simple.eventbus.Subscriber;

@FragmentScope
/* loaded from: classes.dex */
public class SvPlayerPresenter extends HLWBasePresenter<SvPlayerContract.Model, SvPlayerContract.View> {
    int currentPage = 0;

    /* renamed from: id */
    int f2877id = 0;
    FileCacheService searchLikeService = (FileCacheService) ARouterUtils.convertServiceForUri(RouterHub.SearchComponent.SEARCH_LIKE_SERVICE);

    @Inject
    public SvPlayerPresenter(SvPlayerContract.Model model, SvPlayerContract.View view) {
        super(model, view);
    }

    public void initLikeData(int i, final boolean z) {
        this.f2877id = i;
        QVideoInfo qVideoInfo = new QVideoInfo();
        qVideoInfo.setVodId(i);
        BasePageReq<QVideoInfo> basePageReq = new BasePageReq<>();
        basePageReq.setCurrentPage(z ? 0 : this.currentPage);
        basePageReq.setPageSize(12);
        basePageReq.setData(qVideoInfo);
        this.searchLikeService.searchLike(basePageReq, false, composeHasLoading(this.mApplication, this.mRootView), new NetModelCallback<List<PVideoPage>>() { // from class: com.seven.movie.svideo.mvp.presenter.SvPlayerPresenter.1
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
                if (((BasePresenter) SvPlayerPresenter.this).mRootView != null) {
                    ((SvPlayerContract.View) ((BasePresenter) SvPlayerPresenter.this).mRootView).initLikeDataSuccess(arrayList, z);
                    ((SvPlayerContract.View) ((BasePresenter) SvPlayerPresenter.this).mRootView).initLikeDataError("noData");
                }
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
                if (((BasePresenter) SvPlayerPresenter.this).mRootView != null) {
                    ((SvPlayerContract.View) ((BasePresenter) SvPlayerPresenter.this).mRootView).initLikeDataError(str);
                }
            }
        });
    }

    @Subscriber(tag = EventBusHub.PLAYER_LOAD.START)
    public void startLoad(String str) {
        initLikeData(this.f2877id, false);
    }

    @Subscriber(tag = EventBusHub.COLLECT.COLLECT_ACTION_PLAYER_SV_LIKE)
    public void svCollectSuccess(CollectEvent collectEvent) {
        ((SvPlayerContract.View) this.mRootView).svCollect(collectEvent.getPosition());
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

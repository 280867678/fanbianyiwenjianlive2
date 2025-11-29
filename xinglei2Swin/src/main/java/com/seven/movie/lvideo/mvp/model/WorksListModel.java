package com.seven.movie.lvideo.mvp.model;

import com.jess.arms.di.scope.FragmentScope;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.commonservice.content.bean.PublicVideoPage;
import com.seven.movie.commonservice.search.bean.SearchLongParamsq;
import com.seven.movie.lvideo.mvp.contract.WorksListContract$Model;
import com.seven.movie.lvideo.mvp.model.api.Api;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;

@FragmentScope
public class WorksListModel extends HBaseModel implements WorksListContract$Model {
    @Inject
    public WorksListModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }

    public Observable<BaseRep<List<PublicVideoPage>>> worksVideoList(BasePageReq basePageReq) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).worksNewVideoList(basePageReq);
    }

    public Observable<BaseRep<List<PublicVideoPage>>> uploadVideoList(BasePageReq basePageReq) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).uploadNewVideoList(basePageReq);
    }

    public Observable<BaseRep<List<PublicVideoPage>>> userNewReleaseWorks(BasePageReq basePageReq) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).userNewReleaseWorks(basePageReq);
    }

    public Observable<BaseRep<List<PublicVideoPage>>> userSnapshotWorks(BasePageReq basePageReq) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).userSnapshotWorks(basePageReq);
    }

    public Observable<BaseRep<List<PublicVideoPage>>> downVideoList(BasePageReq basePageReq) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).downVideoList(basePageReq);
    }

    public Observable<BaseRep<List<PublicVideoPage>>> downlongVideoList(BasePageReq basePageReq) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).downlongVideoList(basePageReq);
    }

    public Observable<BaseRep<List<PublicVideoPage>>> userReleaseWorksNew(BasePageReq<SearchLongParamsq> basePageReq) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).userReleaseWorksNew(basePageReq);
    }

    public Observable<BaseRep<List<PublicVideoPage>>> worksVideoListNew(BasePageReq<SearchLongParamsq> basePageReq) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).worksVideoListNew(basePageReq);
    }

    public Observable<BaseRep<String>> deleteVideo(List<Integer> list, int i) {
        Class cls = Api.class;
        BaseReq baseReq = new BaseReq();
        baseReq.setData(list);
        if (i == 2) {
            return ((Api) this.mRepositoryManager.obtainRetrofitService(cls)).deleteVideo(baseReq);
        }
        return ((Api) this.mRepositoryManager.obtainRetrofitService(cls)).longDeleteVideo(baseReq);
    }
}

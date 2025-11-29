package com.seven.movie.lvideo.mvp.model;

import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.commonservice.content.bean.PublicVideoPage;
import com.seven.movie.commonservice.search.bean.SearchLongParamsq;
import com.seven.movie.lvideo.mvp.contract.WorksListContract;
import com.seven.movie.lvideo.mvp.model.api.Api;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;

@FragmentScope
/* loaded from: classes14.dex */
public class WorksListModel extends HBaseModel implements WorksListContract.Model {
    @Inject
    public WorksListModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }

    @Override // com.seven.movie.lvideo.mvp.contract.WorksListContract.Model
    public Observable<BaseRep<List<PublicVideoPage>>> worksVideoList(BasePageReq basePageReq) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).worksNewVideoList(basePageReq);
    }

    @Override // com.seven.movie.lvideo.mvp.contract.WorksListContract.Model
    public Observable<BaseRep<List<PublicVideoPage>>> uploadVideoList(BasePageReq basePageReq) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).uploadNewVideoList(basePageReq);
    }

    @Override // com.seven.movie.lvideo.mvp.contract.WorksListContract.Model
    public Observable<BaseRep<List<PublicVideoPage>>> userNewReleaseWorks(BasePageReq basePageReq) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).userNewReleaseWorks(basePageReq);
    }

    @Override // com.seven.movie.lvideo.mvp.contract.WorksListContract.Model
    public Observable<BaseRep<List<PublicVideoPage>>> userSnapshotWorks(BasePageReq basePageReq) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).userSnapshotWorks(basePageReq);
    }

    @Override // com.seven.movie.lvideo.mvp.contract.WorksListContract.Model
    public Observable<BaseRep<List<PublicVideoPage>>> downVideoList(BasePageReq basePageReq) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).downVideoList(basePageReq);
    }

    @Override // com.seven.movie.lvideo.mvp.contract.WorksListContract.Model
    public Observable<BaseRep<List<PublicVideoPage>>> downlongVideoList(BasePageReq basePageReq) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).downlongVideoList(basePageReq);
    }

    @Override // com.seven.movie.lvideo.mvp.contract.WorksListContract.Model
    public Observable<BaseRep<List<PublicVideoPage>>> userReleaseWorksNew(BasePageReq<SearchLongParamsq> basePageReq) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).userReleaseWorksNew(basePageReq);
    }

    @Override // com.seven.movie.lvideo.mvp.contract.WorksListContract.Model
    public Observable<BaseRep<List<PublicVideoPage>>> worksVideoListNew(BasePageReq<SearchLongParamsq> basePageReq) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).worksVideoListNew(basePageReq);
    }

    @Override // com.seven.movie.lvideo.mvp.contract.WorksListContract.Model
    public Observable<BaseRep<String>> deleteVideo(List<Integer> list, int i) {
        BaseReq baseReq = new BaseReq();
        baseReq.setData(list);
        return i == 2 ? ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).deleteVideo(baseReq) : ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).longDeleteVideo(baseReq);
    }
}

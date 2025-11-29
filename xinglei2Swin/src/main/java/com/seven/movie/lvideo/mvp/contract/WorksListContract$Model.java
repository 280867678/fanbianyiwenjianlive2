package com.seven.movie.lvideo.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.content.bean.PublicVideoPage;
import com.seven.movie.commonservice.search.bean.SearchLongParamsq;
import io.reactivex.Observable;
import java.util.List;

public interface WorksListContract$Model extends IModel {
    Observable<BaseRep<String>> deleteVideo(List<Integer> list, int i);

    Observable<BaseRep<List<PublicVideoPage>>> downVideoList(BasePageReq basePageReq);

    Observable<BaseRep<List<PublicVideoPage>>> downlongVideoList(BasePageReq basePageReq);

    Observable<BaseRep<List<PublicVideoPage>>> uploadVideoList(BasePageReq basePageReq);

    Observable<BaseRep<List<PublicVideoPage>>> userNewReleaseWorks(BasePageReq basePageReq);

    Observable<BaseRep<List<PublicVideoPage>>> userReleaseWorksNew(BasePageReq<SearchLongParamsq> basePageReq);

    Observable<BaseRep<List<PublicVideoPage>>> userSnapshotWorks(BasePageReq basePageReq);

    Observable<BaseRep<List<PublicVideoPage>>> worksVideoList(BasePageReq basePageReq);

    Observable<BaseRep<List<PublicVideoPage>>> worksVideoListNew(BasePageReq<SearchLongParamsq> basePageReq);
}

package com.seven.movie.lvideo.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.seven.movie.common.mvp.IPageView;
import com.seven.movie.common.view.HEditListView;
import com.seven.movie.commonres.listener.RefreshTotalNumListener;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.content.bean.PublicVideoPage;
import com.seven.movie.commonservice.search.bean.SearchLongParamsq;
import io.reactivex.Observable;
import java.util.List;

/* loaded from: classes13.dex */
public interface WorksListContract {

    /* loaded from: classes14.dex */
    public interface Model extends IModel {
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

    /* loaded from: classes14.dex */
    public interface View extends IPageView {
        RefreshTotalNumListener getRefreshTotalNumListener();

        void setEditOperation(HEditListView.IEditOperation iEditOperation);

        void showDeleteSuccess();

        void showItemSelectState();

        void showSearchText();
    }
}

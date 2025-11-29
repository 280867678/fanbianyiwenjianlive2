package com.seven.movie.search.mvp.model;

import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.search.bean.RankInfo;
import com.seven.movie.search.mvp.contract.SearchHistoryContract;
import com.seven.movie.search.mvp.model.api.Api;
import io.reactivex.Observable;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;

@FragmentScope
/* loaded from: classes3.dex */
public class SearchHistoryModel extends HBaseModel implements SearchHistoryContract.Model {
    @Inject
    public SearchHistoryModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }

    @Override // com.seven.movie.search.mvp.contract.SearchHistoryContract.Model
    public Observable<BaseRep<Map<Integer, List<RankInfo>>>> getRankInfo() {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).getRankInfo(convertBaseReq(0));
    }

    @Override // com.seven.movie.search.mvp.contract.SearchHistoryContract.Model
    public Observable<BaseRep<LinkedList<String>>> querySearchBy7Days() {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).querySearchBy7Days(convertBaseReq());
    }
}

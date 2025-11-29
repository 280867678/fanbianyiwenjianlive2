package com.seven.movie.lvideo.mvp.model;

import com.jess.arms.di.scope.FragmentScope;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.lvideo.mvp.contract.LVRecommendContract$Model;
import com.seven.movie.lvideo.mvp.model.api.Api;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;

@FragmentScope
public class LVRecommendModel extends HBaseModel implements LVRecommendContract$Model {
    @Inject
    public LVRecommendModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }

    public Observable<BaseRep<List<LVideoPage>>> queryNextPage(Integer num, BasePageReq basePageReq) {
        basePageReq.setData(num);
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).recommendVideoList(basePageReq);
    }
}

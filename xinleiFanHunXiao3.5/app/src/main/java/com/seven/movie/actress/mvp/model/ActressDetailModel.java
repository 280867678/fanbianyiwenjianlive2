package com.seven.movie.actress.mvp.model;

import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.actress.mvp.contract.ActressDetailContract;
import com.seven.movie.actress.mvp.model.api.Api;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.commonservice.actress.bean.PActress;
import com.seven.movie.commonservice.api.BaseRep;
import io.reactivex.Observable;
import javax.inject.Inject;

@FragmentScope
/* loaded from: classes8.dex */
public class ActressDetailModel extends HBaseModel implements ActressDetailContract.Model {
    @Inject
    public ActressDetailModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }

    @Override // com.seven.movie.actress.mvp.contract.ActressDetailContract.Model
    public Observable<BaseRep<PActress>> queryFemaleById(int i) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).queryFemaleById(convertBaseReq(Integer.valueOf(i)));
    }
}

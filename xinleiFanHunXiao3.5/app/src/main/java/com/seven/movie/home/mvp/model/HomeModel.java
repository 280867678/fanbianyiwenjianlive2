package com.seven.movie.home.mvp.model;

import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.commondata.entity.rep.PlateColumn;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.home.mvp.contract.HomeContract;
import com.seven.movie.home.mvp.model.api.Api;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;

@FragmentScope
/* loaded from: classes12.dex */
public class HomeModel extends HBaseModel implements HomeContract.Model {
    @Inject
    public HomeModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }

    @Override // com.seven.movie.home.mvp.contract.HomeContract.Model
    public Observable<BaseRep<List<PlateColumn>>> queryPlate() {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).queryPlate(convertBaseReq());
    }
}

package com.seven.movie.pay.mvp.model;

import com.jess.arms.di.scope.ActivityScope;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.pay.mvp.contract.PrivilegeIntroContract.Model;
import com.seven.movie.pay.mvp.model.api.Api;
import com.seven.movie.pay.mvp.model.entity.rep.PrivilegeIntro;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;

@ActivityScope
public class PrivilegeIntroModel extends HBaseModel implements Model {
    @Inject
    public PrivilegeIntroModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }

    public Observable<BaseRep<List<PrivilegeIntro>>> getVipAuthList() {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).getVipAuthList(convertBaseReq());
    }
}

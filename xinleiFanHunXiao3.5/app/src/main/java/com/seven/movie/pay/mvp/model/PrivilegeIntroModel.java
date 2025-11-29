package com.seven.movie.pay.mvp.model;

import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.pay.mvp.contract.PrivilegeIntroContract;
import com.seven.movie.pay.mvp.model.api.Api;
import com.seven.movie.pay.mvp.model.entity.rep.PrivilegeIntro;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;

@ActivityScope
/* loaded from: classes2.dex */
public class PrivilegeIntroModel extends HBaseModel implements PrivilegeIntroContract.Model {
    @Inject
    public PrivilegeIntroModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }

    @Override // com.seven.movie.pay.mvp.contract.PrivilegeIntroContract.Model
    public Observable<BaseRep<List<PrivilegeIntro>>> getVipAuthList() {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).getVipAuthList(convertBaseReq());
    }
}

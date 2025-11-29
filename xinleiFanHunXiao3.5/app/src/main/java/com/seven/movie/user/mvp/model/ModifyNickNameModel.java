package com.seven.movie.user.mvp.model;

import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.user.mvp.contract.ModifyNickNameContract;
import com.seven.movie.user.mvp.model.api.Api;
import io.reactivex.Observable;
import javax.inject.Inject;

@ActivityScope
/* loaded from: classes6.dex */
public class ModifyNickNameModel extends HBaseModel implements ModifyNickNameContract.Model {
    @Inject
    public ModifyNickNameModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }

    @Override // com.seven.movie.user.mvp.contract.ModifyNickNameContract.Model
    public Observable<BaseRep> setUserNickname(String str) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).setUserNickname(convertBaseReq(str));
    }
}

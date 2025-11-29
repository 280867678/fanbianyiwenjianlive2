package com.seven.movie.user.mvp.model;

import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.common.mvp.model.api.Api;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.wallet.bean.Sharep;
import com.seven.movie.user.mvp.contract.ShareAccessPrivilegeContract;
import io.reactivex.Observable;
import javax.inject.Inject;

@ActivityScope
/* loaded from: classes6.dex */
public class ShareAccessPrivilegeModel extends HBaseModel implements ShareAccessPrivilegeContract.Model {
    @Inject
    public ShareAccessPrivilegeModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }

    @Override // com.seven.movie.user.mvp.contract.ShareAccessPrivilegeContract.Model
    public Observable<BaseRep<Sharep>> queryShareAddr(String str) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).queryShareAddr(convertBaseReq(str));
    }
}

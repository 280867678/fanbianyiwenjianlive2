package com.seven.movie.user.mvp.model;

import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.common.mvp.model.api.Api;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.wallet.bean.Sharep;
import com.seven.movie.user.mvp.contract.ShareQRContract;
import io.reactivex.Observable;
import javax.inject.Inject;

@ActivityScope
/* loaded from: classes6.dex */
public class ShareQRModel extends HBaseModel implements ShareQRContract.Model {
    @Inject
    public ShareQRModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }

    @Override // com.seven.movie.user.mvp.contract.ShareQRContract.Model
    public Observable<BaseRep<Sharep>> queryShareAddr(String str) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).queryShareAddr(convertBaseReq(str));
    }
}

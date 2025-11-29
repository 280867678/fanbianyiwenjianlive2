package com.seven.movie.share.mvp.model;

import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.common.mvp.model.api.Api;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.wallet.bean.Sharep;
import com.seven.movie.share.mvp.contract.ShareWebviewContract;
import io.reactivex.Observable;
import javax.inject.Inject;

@FragmentScope
/* loaded from: classes3.dex */
public class ShareWebviewModel extends HBaseModel implements ShareWebviewContract.Model {
    @Inject
    public ShareWebviewModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }

    @Override // com.seven.movie.share.mvp.contract.ShareWebviewContract.Model
    public Observable<BaseRep<Sharep>> queryShareAddr(String str) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).queryShareAddr(convertBaseReq(str));
    }
}

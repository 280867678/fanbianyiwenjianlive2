package com.seven.movie.agent.mvp.model;

import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.agent.mvp.contract.QuotaConversionContract;
import com.seven.movie.agent.mvp.model.api.Api;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.wallet.bean.QuotaConversionWalletp;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;

@ActivityScope
/* loaded from: classes9.dex */
public class QuotaConversionModel extends HBaseModel implements QuotaConversionContract.Model {
    @Inject
    public QuotaConversionModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }

    @Override // com.seven.movie.agent.mvp.contract.QuotaConversionContract.Model
    public Observable<BaseRep<List<QuotaConversionWalletp>>> queryGameWallet() {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).queryGameWallet(convertBaseReq());
    }

    @Override // com.seven.movie.agent.mvp.contract.QuotaConversionContract.Model
    public Observable<BaseRep> setAutoTransfer(Integer num) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).setAutoTransfer(convertBaseReq(num));
    }

    @Override // com.seven.movie.agent.mvp.contract.QuotaConversionContract.Model
    public Observable<BaseRep<QuotaConversionWalletp>> syncGameWallet(Integer num) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).syncGameWallet(convertBaseReq(num));
    }
}

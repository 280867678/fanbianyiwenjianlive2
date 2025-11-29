package com.seven.movie.pay.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.BaseModel;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.pay.mvp.contract.IncomeRecordContract;
import com.seven.movie.pay.mvp.model.api.Api;
import com.seven.movie.pay.mvp.model.entity.rep.PromotionRecordp;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;

@FragmentScope
/* loaded from: classes2.dex */
public class IncomeRecordModel extends BaseModel implements IncomeRecordContract.Model {
    @Inject
    Application mApplication;
    @Inject
    Gson mGson;

    @Inject
    public IncomeRecordModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }

    @Override // com.jess.arms.mvp.BaseModel, com.jess.arms.mvp.IModel
    public void onDestroy() {
        super.onDestroy();
        this.mGson = null;
        this.mApplication = null;
    }

    @Override // com.seven.movie.pay.mvp.contract.IncomeRecordContract.Model
    public Observable<BaseRep<List<PromotionRecordp>>> getRecordInfo(BasePageReq basePageReq) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).getRecordInfo(basePageReq);
    }
}

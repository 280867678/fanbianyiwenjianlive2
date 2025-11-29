package com.seven.movie.pay.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.di.scope.FragmentScope;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.BaseModel;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.pay.mvp.contract.IncomeRecordContract.Model;
import com.seven.movie.pay.mvp.model.api.Api;
import com.seven.movie.pay.mvp.model.entity.rep.PromotionRecordp;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;

@FragmentScope
public class IncomeRecordModel extends BaseModel implements Model {
    @Inject
    Application mApplication;
    @Inject
    Gson mGson;

    @Inject
    public IncomeRecordModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }

    public void onDestroy() {
        super.onDestroy();
        this.mGson = null;
        this.mApplication = null;
    }

    public Observable<BaseRep<List<PromotionRecordp>>> getRecordInfo(BasePageReq basePageReq) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).getRecordInfo(basePageReq);
    }
}

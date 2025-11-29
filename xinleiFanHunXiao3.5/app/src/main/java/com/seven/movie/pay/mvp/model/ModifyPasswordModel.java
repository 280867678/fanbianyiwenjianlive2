package com.seven.movie.pay.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.BaseModel;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.pay.mvp.contract.ModifyPasswordContract;
import com.seven.movie.pay.mvp.model.api.Api;
import com.seven.movie.pay.mvp.model.entity.req.ModifyPasswordq;
import io.reactivex.Observable;
import javax.inject.Inject;

@ActivityScope
/* loaded from: classes2.dex */
public class ModifyPasswordModel extends BaseModel implements ModifyPasswordContract.Model {
    @Inject
    Application mApplication;
    @Inject
    Gson mGson;

    @Inject
    public ModifyPasswordModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }

    @Override // com.jess.arms.mvp.BaseModel, com.jess.arms.mvp.IModel
    public void onDestroy() {
        super.onDestroy();
        this.mGson = null;
        this.mApplication = null;
    }

    @Override // com.seven.movie.pay.mvp.contract.ModifyPasswordContract.Model
    public Observable<BaseRep> setPassword(ModifyPasswordq modifyPasswordq) {
        BaseReq<ModifyPasswordq> baseReq = new BaseReq<>();
        baseReq.setData(modifyPasswordq);
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).setPassword(baseReq);
    }
}

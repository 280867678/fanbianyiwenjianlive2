package com.seven.movie.pay.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.di.scope.ActivityScope;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.BaseModel;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.pay.mvp.contract.ModifyPasswordContract.Model;
import com.seven.movie.pay.mvp.model.api.Api;
import com.seven.movie.pay.mvp.model.entity.req.ModifyPasswordq;
import io.reactivex.Observable;
import javax.inject.Inject;

@ActivityScope
public class ModifyPasswordModel extends BaseModel implements Model {
    @Inject
    Application mApplication;
    @Inject
    Gson mGson;

    @Inject
    public ModifyPasswordModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }

    public void onDestroy() {
        super.onDestroy();
        this.mGson = null;
        this.mApplication = null;
    }

    public Observable<BaseRep> setPassword(ModifyPasswordq modifyPasswordq) {
        BaseReq baseReq = new BaseReq();
        baseReq.setData(modifyPasswordq);
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).setPassword(baseReq);
    }
}

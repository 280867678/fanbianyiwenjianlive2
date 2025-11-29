package com.seven.movie.pay.mvp.model;

import com.jess.arms.di.scope.ActivityScope;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.pay.mvp.contract.ModifyPayPasswordContract.Model;
import com.seven.movie.pay.mvp.model.api.Api;
import com.seven.movie.pay.mvp.model.entity.req.SendCodeq;
import io.reactivex.Observable;
import javax.inject.Inject;

@ActivityScope
public class ModifyPayPasswordModel extends HBaseModel implements Model {
    @Inject
    public ModifyPayPasswordModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }

    public Observable<BaseRep> getSendCode(SendCodeq sendCodeq) {
        BaseReq baseReq = new BaseReq();
        baseReq.setData(sendCodeq);
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).getSendCode(baseReq);
    }

    public Observable<BaseRep> checkSmsCaptcha(SendCodeq sendCodeq) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).checkSmsCaptcha(convertBaseReq(sendCodeq));
    }
}

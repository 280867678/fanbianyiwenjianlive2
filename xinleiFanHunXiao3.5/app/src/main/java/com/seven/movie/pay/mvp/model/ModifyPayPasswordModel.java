package com.seven.movie.pay.mvp.model;

import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.pay.mvp.contract.ModifyPayPasswordContract;
import com.seven.movie.pay.mvp.model.api.Api;
import com.seven.movie.pay.mvp.model.entity.req.SendCodeq;
import io.reactivex.Observable;
import javax.inject.Inject;

@ActivityScope
/* loaded from: classes2.dex */
public class ModifyPayPasswordModel extends HBaseModel implements ModifyPayPasswordContract.Model {
    @Inject
    public ModifyPayPasswordModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }

    @Override // com.seven.movie.pay.mvp.contract.ModifyPayPasswordContract.Model
    public Observable<BaseRep> getSendCode(SendCodeq sendCodeq) {
        BaseReq<SendCodeq> baseReq = new BaseReq<>();
        baseReq.setData(sendCodeq);
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).getSendCode(baseReq);
    }

    @Override // com.seven.movie.pay.mvp.contract.ModifyPayPasswordContract.Model
    public Observable<BaseRep> checkSmsCaptcha(SendCodeq sendCodeq) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).checkSmsCaptcha(convertBaseReq(sendCodeq));
    }
}

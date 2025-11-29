package com.seven.movie.agent.mvp.model;

import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.agent.mvp.contract.MyCashContract;
import com.seven.movie.agent.mvp.model.api.Api;
import com.seven.movie.agent.mvp.model.rep.AccountExistp;
import com.seven.movie.agent.mvp.model.req.CountryInfoq;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.commondata.entity.rep.PromotionOTCTp;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.commonservice.wallet.bean.CashConfigp;
import io.reactivex.Observable;
import java.util.HashMap;
import javax.inject.Inject;

@ActivityScope
/* loaded from: classes9.dex */
public class MyCashModel extends HBaseModel implements MyCashContract.Model {
    @Inject
    public MyCashModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }

    @Override // com.seven.movie.agent.mvp.contract.MyCashContract.Model
    public Observable<BaseRep<CashConfigp>> queryWithDrawConfig() {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).queryWithDrawConfig(new BaseReq());
    }

    @Override // com.seven.movie.agent.mvp.contract.MyCashContract.Model
    public Observable<BaseRep<String>> withdraw(int i, String str, String str2, String str3) {
        BaseReq baseReq = new BaseReq();
        HashMap hashMap = new HashMap();
        hashMap.put("amount", Integer.valueOf(i));
        hashMap.put("password", str);
        hashMap.put("countryCode", str3);
        hashMap.put("phone", str2);
        baseReq.setData(hashMap);
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).withdraw(baseReq);
    }

    @Override // com.seven.movie.agent.mvp.contract.MyCashContract.Model
    public Observable<BaseRep<PromotionOTCTp>> getPromotionOTCToken() {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).getPromotionOTCToken(convertBaseReq());
    }

    @Override // com.seven.movie.agent.mvp.contract.MyCashContract.Model
    public Observable<BaseRep<AccountExistp>> getAccount(CountryInfoq countryInfoq) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).getAccount(convertBaseReq(countryInfoq));
    }
}

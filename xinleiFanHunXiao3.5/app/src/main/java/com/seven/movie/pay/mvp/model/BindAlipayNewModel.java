package com.seven.movie.pay.mvp.model;

import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.commonservice.pay.bean.rep.BindBankAlipayInfop;
import com.seven.movie.commonservice.pay.bean.rep.CaseInp;
import com.seven.movie.commonservice.pay.bean.req.CaseInq;
import com.seven.movie.pay.mvp.contract.BindAlipayNewContract;
import com.seven.movie.pay.mvp.model.api.Api;
import com.seven.movie.pay.mvp.model.entity.req.BindAlipayInfoq;
import io.reactivex.Observable;
import javax.inject.Inject;

@FragmentScope
/* loaded from: classes2.dex */
public class BindAlipayNewModel extends HBaseModel implements BindAlipayNewContract.Model {
    @Inject
    public BindAlipayNewModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }

    @Override // com.seven.movie.pay.mvp.contract.BindAlipayNewContract.Model
    public Observable<BaseRep<BindBankAlipayInfop>> getBindBankInfo() {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).getBindBankInfo(convertBaseReq());
    }

    @Override // com.seven.movie.pay.mvp.contract.BindAlipayNewContract.Model
    public Observable<BaseRep> setBindAlipayInfo(BindAlipayInfoq bindAlipayInfoq) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).setBindAlipayInfo(convertBaseReq(bindAlipayInfoq));
    }

    @Override // com.seven.movie.pay.mvp.contract.BindAlipayNewContract.Model
    public Observable<BaseRep<CaseInp>> getCaseInInfo(CaseInq caseInq) {
        BaseReq<CaseInq> baseReq = new BaseReq<>();
        baseReq.setData(caseInq);
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).getAgentCaseInInfo(baseReq);
    }
}

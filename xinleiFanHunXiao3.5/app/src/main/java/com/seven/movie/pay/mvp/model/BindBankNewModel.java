package com.seven.movie.pay.mvp.model;

import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.commonservice.pay.bean.BankInfop;
import com.seven.movie.commonservice.pay.bean.rep.BindBankAlipayInfop;
import com.seven.movie.commonservice.pay.bean.rep.CaseInp;
import com.seven.movie.commonservice.pay.bean.req.CaseInq;
import com.seven.movie.pay.mvp.contract.BindBankNewContract;
import com.seven.movie.pay.mvp.model.api.Api;
import com.seven.movie.pay.mvp.model.entity.req.BindBankInfoq;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;

@FragmentScope
/* loaded from: classes2.dex */
public class BindBankNewModel extends HBaseModel implements BindBankNewContract.Model {
    @Inject
    public BindBankNewModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }

    @Override // com.seven.movie.pay.mvp.contract.BindBankNewContract.Model
    public Observable<BaseRep<List<BankInfop>>> getBankInfo() {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).getBankInfo(new BaseReq());
    }

    @Override // com.seven.movie.pay.mvp.contract.BindBankNewContract.Model
    public Observable<BaseRep> setBindBankInfo(BindBankInfoq bindBankInfoq) {
        BaseReq<BindBankInfoq> baseReq = new BaseReq<>();
        baseReq.setData(bindBankInfoq);
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).setBindBankInfo(baseReq);
    }

    @Override // com.seven.movie.pay.mvp.contract.BindBankNewContract.Model
    public Observable<BaseRep<BindBankAlipayInfop>> getBindBankInfo() {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).getBindBankInfo(convertBaseReq());
    }

    @Override // com.seven.movie.pay.mvp.contract.BindBankNewContract.Model
    public Observable<BaseRep<CaseInp>> getCaseInInfo(CaseInq caseInq) {
        BaseReq<CaseInq> baseReq = new BaseReq<>();
        baseReq.setData(caseInq);
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).getAgentCaseInInfo(baseReq);
    }
}

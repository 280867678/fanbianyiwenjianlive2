package com.seven.movie.pay.mvp.model;

import com.jess.arms.di.scope.FragmentScope;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.commonservice.pay.bean.BankInfop;
import com.seven.movie.commonservice.pay.bean.rep.BindBankAlipayInfop;
import com.seven.movie.commonservice.pay.bean.rep.CaseInp;
import com.seven.movie.commonservice.pay.bean.req.CaseInq;
import com.seven.movie.pay.mvp.contract.BindBankNewContract.Model;
import com.seven.movie.pay.mvp.model.api.Api;
import com.seven.movie.pay.mvp.model.entity.req.BindBankInfoq;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;

@FragmentScope
public class BindBankNewModel extends HBaseModel implements Model {
    @Inject
    public BindBankNewModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }

    public Observable<BaseRep<List<BankInfop>>> getBankInfo() {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).getBankInfo(new BaseReq());
    }

    public Observable<BaseRep> setBindBankInfo(BindBankInfoq bindBankInfoq) {
        BaseReq baseReq = new BaseReq();
        baseReq.setData(bindBankInfoq);
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).setBindBankInfo(baseReq);
    }

    public Observable<BaseRep<BindBankAlipayInfop>> getBindBankInfo() {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).getBindBankInfo(convertBaseReq());
    }

    public Observable<BaseRep<CaseInp>> getCaseInInfo(CaseInq caseInq) {
        BaseReq baseReq = new BaseReq();
        baseReq.setData(caseInq);
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).getAgentCaseInInfo(baseReq);
    }
}

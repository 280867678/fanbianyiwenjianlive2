package com.seven.movie.pay.mvp.model;

import com.jess.arms.di.scope.FragmentScope;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.commonservice.pay.bean.rep.BindBankAlipayInfop;
import com.seven.movie.commonservice.pay.bean.rep.CaseInp;
import com.seven.movie.commonservice.pay.bean.req.CaseInq;
import com.seven.movie.pay.mvp.contract.BindAlipayNewContract.Model;
import com.seven.movie.pay.mvp.model.api.Api;
import com.seven.movie.pay.mvp.model.entity.req.BindAlipayInfoq;
import io.reactivex.Observable;
import javax.inject.Inject;

@FragmentScope
public class BindAlipayNewModel extends HBaseModel implements Model {
    @Inject
    public BindAlipayNewModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }

    public Observable<BaseRep<BindBankAlipayInfop>> getBindBankInfo() {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).getBindBankInfo(convertBaseReq());
    }

    public Observable<BaseRep> setBindAlipayInfo(BindAlipayInfoq bindAlipayInfoq) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).setBindAlipayInfo(convertBaseReq(bindAlipayInfoq));
    }

    public Observable<BaseRep<CaseInp>> getCaseInInfo(CaseInq caseInq) {
        BaseReq baseReq = new BaseReq();
        baseReq.setData(caseInq);
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).getAgentCaseInInfo(baseReq);
    }
}

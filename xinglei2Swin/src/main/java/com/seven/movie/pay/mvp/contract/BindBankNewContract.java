package com.seven.movie.pay.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.pay.bean.BankInfop;
import com.seven.movie.commonservice.pay.bean.rep.BindBankAlipayInfop;
import com.seven.movie.commonservice.pay.bean.rep.CaseInp;
import com.seven.movie.commonservice.pay.bean.req.CaseInq;
import com.seven.movie.pay.mvp.model.entity.rep.LiveConfigIncomep;
import com.seven.movie.pay.mvp.model.entity.req.BindBankInfoq;
import io.reactivex.Observable;
import java.util.List;

public interface BindBankNewContract {

    public interface Model extends IModel {
        Observable<BaseRep<List<BankInfop>>> getBankInfo();

        Observable<BaseRep<BindBankAlipayInfop>> getBindBankInfo();

        Observable<BaseRep<CaseInp>> getCaseInInfo(CaseInq caseInq);

        Observable<BaseRep> setBindBankInfo(BindBankInfoq bindBankInfoq);
    }

    public interface View extends IView {
        void bindSuccess();

        void setBindInfo(LiveConfigIncomep liveConfigIncomep);

        void setCaseInSuccess();

        void setData(List<BankInfop> list);

        void showBindBank(BindBankAlipayInfop bindBankAlipayInfop);

        void showUnBindBank();
    }
}

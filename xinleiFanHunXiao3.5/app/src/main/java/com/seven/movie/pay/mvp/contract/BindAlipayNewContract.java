package com.seven.movie.pay.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.pay.bean.rep.BindBankAlipayInfop;
import com.seven.movie.commonservice.pay.bean.rep.CaseInp;
import com.seven.movie.commonservice.pay.bean.req.CaseInq;
import com.seven.movie.pay.mvp.model.entity.rep.LiveConfigIncomep;
import com.seven.movie.pay.mvp.model.entity.req.BindAlipayInfoq;
import io.reactivex.Observable;

/* loaded from: classes2.dex */
public interface BindAlipayNewContract {

    /* loaded from: classes2.dex */
    public interface Model extends IModel {
        Observable<BaseRep<BindBankAlipayInfop>> getBindBankInfo();

        Observable<BaseRep<CaseInp>> getCaseInInfo(CaseInq caseInq);

        Observable<BaseRep> setBindAlipayInfo(BindAlipayInfoq bindAlipayInfoq);
    }

    /* loaded from: classes2.dex */
    public interface View extends IView {
        void bindSuccess();

        void setBindInfo(LiveConfigIncomep liveConfigIncomep);

        void setCaseInSuccess();

        void showBindAlipay(BindBankAlipayInfop bindBankAlipayInfop);

        void showUnBindBank();
    }
}

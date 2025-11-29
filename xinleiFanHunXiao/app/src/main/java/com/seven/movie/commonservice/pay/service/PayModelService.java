package com.seven.movie.commonservice.pay.service;

import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.common.ModelService;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.pay.bean.rep.AgentConfigp;
import com.seven.movie.commonservice.pay.bean.rep.AgentImagep;
import com.seven.movie.commonservice.pay.bean.rep.AgentIncomeDetailp;
import com.seven.movie.commonservice.pay.bean.rep.AppAgentIncomep;
import com.seven.movie.commonservice.pay.bean.rep.BindBankAlipayInfop;
import com.seven.movie.commonservice.pay.bean.rep.CaseInp;
import com.seven.movie.commonservice.pay.bean.rep.LFBeanp;
import com.seven.movie.commonservice.pay.bean.rep.PayResultp;
import com.seven.movie.commonservice.pay.bean.rep.PaymentResultp;
import com.seven.movie.commonservice.pay.bean.rep.VIPListInfop;
import com.seven.movie.commonservice.pay.bean.rep.WalletPayp;
import com.seven.movie.commonservice.pay.bean.req.CaseInq;
import com.seven.movie.commonservice.pay.bean.req.FeedBackOrderInfo;
import com.seven.movie.commonservice.pay.bean.req.PayActivityMoneyq;
import com.seven.movie.commonservice.pay.bean.req.PayResultq;
import com.seven.movie.commonservice.pay.bean.req.UpDepositOrderq;
import com.seven.movie.commonservice.user.bean.PaymentTypep;
import io.reactivex.Observable;
import io.reactivex.ObservableTransformer;
import java.util.List;

/* loaded from: classes10.dex */
public interface PayModelService extends ModelService {
    void appAgentIncomeTransferToWallet(ObservableTransformer observableTransformer, NetModelCallback<String> netModelCallback);

    void bindErc20(ObservableTransformer observableTransformer, NetModelCallback<Boolean> netModelCallback, String str);

    void cancelDepositOrder(ObservableTransformer<BaseRep<String>, BaseRep<String>> observableTransformer, NetModelCallback<String> netModelCallback, String str);

    void cancelOrderForUsdt(ObservableTransformer observableTransformer, NetModelCallback<String> netModelCallback, String str);

    Observable<BaseRep<List<FeedBackOrderInfo>>> feedbackFindOrders(BasePageReq<Integer> basePageReq);

    void getAgentCaseInInfo(ObservableTransformer observableTransformer, NetModelCallback<CaseInp> netModelCallback, CaseInq caseInq);

    void getAppAgent(ObservableTransformer observableTransformer, NetModelCallback<AgentConfigp> netModelCallback);

    void getAppAgentImage(ObservableTransformer observableTransformer, NetModelCallback<AgentImagep> netModelCallback);

    void getAppAgentIncome(ObservableTransformer observableTransformer, NetModelCallback<AppAgentIncomep> netModelCallback);

    Observable<BaseRep<List<AgentIncomeDetailp>>> getAppAgentIncomeDetail(BasePageReq basePageReq);

    void getAppAgentIncomeDetail(ObservableTransformer observableTransformer, NetModelCallback<List<AgentIncomeDetailp>> netModelCallback, BasePageReq basePageReq);

    void getBindCard(ObservableTransformer observableTransformer, NetModelCallback<BindBankAlipayInfop> netModelCallback);

    void getH5TokenToLF(ObservableTransformer observableTransformer, NetModelCallback<LFBeanp> netModelCallback);

    void getOrderInfo(ObservableTransformer<BaseRep<PayResultp>, BaseRep<PayResultp>> observableTransformer, NetModelCallback<PayResultp> netModelCallback, PayResultq payResultq);

    void getPaymentTypes(ObservableTransformer observableTransformer, NetModelCallback<PaymentTypep> netModelCallback, String str);

    void getResultInfo(ObservableTransformer<BaseRep<PaymentResultp>, BaseRep<PaymentResultp>> observableTransformer, NetModelCallback<PaymentResultp> netModelCallback, String str);

    void getVipInfo(ObservableTransformer observableTransformer, NetModelCallback<VIPListInfop> netModelCallback);

    void payActivityMoney(ObservableTransformer<BaseRep<Integer>, BaseRep<Integer>> observableTransformer, NetModelCallback<Integer> netModelCallback, PayActivityMoneyq payActivityMoneyq);

    void queryWalletGoodsList(ObservableTransformer observableTransformer, NetModelCallback<WalletPayp> netModelCallback);

    void upDepositOrderPhoto(ObservableTransformer<BaseRep<String>, BaseRep<String>> observableTransformer, NetModelCallback<String> netModelCallback, UpDepositOrderq upDepositOrderq);

    void updateWalletRecordInvalidTime(ObservableTransformer observableTransformer, NetModelCallback<String> netModelCallback, String str);
}

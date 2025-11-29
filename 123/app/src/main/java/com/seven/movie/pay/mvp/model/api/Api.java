package com.seven.movie.pay.mvp.model.api;

import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.commonservice.pay.bean.BankInfop;
import com.seven.movie.commonservice.pay.bean.rep.AccountDetailp;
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
import com.seven.movie.commonservice.pay.bean.req.AccountRecordq;
import com.seven.movie.commonservice.pay.bean.req.CaseInq;
import com.seven.movie.commonservice.pay.bean.req.FeedBackOrderInfo;
import com.seven.movie.commonservice.pay.bean.req.PayActivityMoneyq;
import com.seven.movie.commonservice.pay.bean.req.PayResultq;
import com.seven.movie.commonservice.pay.bean.req.UpDepositOrderq;
import com.seven.movie.commonservice.user.bean.PaymentTypep;
import com.seven.movie.pay.mvp.model.entity.proxy.CreateOrderResponse;
import com.seven.movie.pay.mvp.model.entity.proxy.MatchOrderResponse;
import com.seven.movie.pay.mvp.model.entity.proxy.OrderInfoResponse;
import com.seven.movie.pay.mvp.model.entity.proxy.ProxyRechargeBase;
import com.seven.movie.pay.mvp.model.entity.rep.CashInOrderp;
import com.seven.movie.pay.mvp.model.entity.rep.Coinp;
import com.seven.movie.pay.mvp.model.entity.rep.ExChangeInfop;
import com.seven.movie.pay.mvp.model.entity.rep.FindAuditRecordp;
import com.seven.movie.pay.mvp.model.entity.rep.GroupPaymentp;
import com.seven.movie.pay.mvp.model.entity.rep.LiveConfigIncomep;
import com.seven.movie.pay.mvp.model.entity.rep.LiveConfigResponse;
import com.seven.movie.pay.mvp.model.entity.rep.PrivilegeIntro;
import com.seven.movie.pay.mvp.model.entity.rep.PromotionRecordp;
import com.seven.movie.pay.mvp.model.entity.req.BindAlipayInfoq;
import com.seven.movie.pay.mvp.model.entity.req.BindBankInfoq;
import com.seven.movie.pay.mvp.model.entity.req.ModifyPasswordq;
import com.seven.movie.pay.mvp.model.entity.req.OrderRecordq;
import com.seven.movie.pay.mvp.model.entity.req.SendCodeq;
import io.reactivex.Observable;
import java.util.HashMap;
import java.util.List;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Path;

/* loaded from: classes2.dex */
public interface Api {
    @POST("/api/app/pay/platform/appAgentIncomeTransferToWallet")
    Observable<BaseRep> appAgentIncomeTransferToWallet(@Body BaseReq baseReq);

    @POST("/api/app/pay/platform/bindErc20")
    Observable<BaseRep<Boolean>> bindErc20(@Body BaseReq<String> baseReq);

    @POST("/api/app/pay/platform/cancelDepositOrder")
    Observable<BaseRep<String>> cancelDepositOrder(@Body BaseReq<String> baseReq);

    @Headers({"Domain-Name: PROXY_CANCEL"})
    @GET("{Path}")
    Observable<String> cancelOrder(@Path("Path") String str);

    @POST("/api/app/pay/platform/cancelOrderForUsdt")
    Observable<BaseRep<String>> cancelOrderForUsdt(@Body BaseReq<String> baseReq);

    @POST("/api/app/member/user/checkSmsCaptcha")
    Observable<BaseRep> checkSmsCaptcha(@Body BaseReq<SendCodeq> baseReq);

    @Headers({"Domain-Name: PROXY_PAY"})
    @POST("{Path}")
    Observable<CreateOrderResponse> createOrder(@Path("Path") String str, @Body HashMap hashMap);

    @POST("/api/app/pay/platform/feedbackFindOrders")
    Observable<BaseRep<List<FeedBackOrderInfo>>> feedbackFindOrders(@Body BaseReq<Integer> baseReq);

    @POST("api/app/pay/platform/findAuditDescription")
    Observable<BaseRep<String>> findAuditDescription(@Body BaseReq baseReq);

    @POST("/api/app/pay/platform/findAuditRecord")
    Observable<BaseRep<FindAuditRecordp>> findAuditRecord(@Body BaseReq baseReq);

    @POST("/api/app/pay/platform/findExchangeRecord")
    @Deprecated
    Observable<BaseRep<List<AccountDetailp>>> findExchangeRecord(@Body BaseReq<AccountRecordq> baseReq);

    @POST("/api/app/pay/platform/findExchangeRecordPage")
    Observable<BaseRep<List<AccountDetailp>>> findExchangeRecordPage(@Body BasePageReq<AccountRecordq> basePageReq);

    @POST("/api/app/pay/platform/agentQueryIncomeNew")
    Observable<BaseRep<LiveConfigIncomep>> getAgentBalanceInfo(@Body BaseReq baseReq);

    @POST("/api/app/pay/platform/agentCashIn")
    Observable<BaseRep<CaseInp>> getAgentCaseInInfo(@Body BaseReq<CaseInq> baseReq);

    @POST("/api/app/pay/platform/getAgentCashInOrderNew")
    Observable<BaseRep<List<CashInOrderp>>> getAgentCashInOrderInfo(@Body BasePageReq basePageReq);

    @POST("/api/app/pay/platform/getAppAgent")
    Observable<BaseRep<AgentConfigp>> getAppAgent(@Body BaseReq baseReq);

    @POST("/api/app/pay/platform/getAppAgentImage")
    Observable<BaseRep<AgentImagep>> getAppAgentImage(@Body BaseReq baseReq);

    @POST("/api/app/pay/platform/getAppAgentIncome")
    Observable<BaseRep<AppAgentIncomep>> getAppAgentIncome(@Body BaseReq baseReq);

    @POST("/api/app/pay/platform/getAppAgentIncomeDetail")
    Observable<BaseRep<List<AgentIncomeDetailp>>> getAppAgentIncomeDetail(@Body BasePageReq basePageReq);

    @POST("/api/app/pay/platform/allBankList")
    Observable<BaseRep<List<BankInfop>>> getBankInfo(@Body BaseReq baseReq);

    @POST("/api/app/pay/platform/getBindCard")
    Observable<BaseRep<BindBankAlipayInfop>> getBindBankInfo(@Body BaseReq baseReq);

    @POST("/api/app/pay/platform/getCoin")
    Observable<BaseRep<Coinp>> getCoin(@Body BaseReq<Integer> baseReq);

    @POST("/api/app/pay/platform/getH5TokenToLF")
    Observable<BaseRep<LFBeanp>> getH5TokenToLF(@Body BaseReq baseReq);

    @POST("/api/app/pay/platform/payItNew")
    Observable<BaseRep<PayResultp>> getOrderInfo(@Body BaseReq<PayResultq> baseReq);

    @POST("/api/app/pay/platform/payItLiveNew")
    Observable<BaseRep<PayResultp>> getOrderLiveInfo(@Body BaseReq<PayResultq> baseReq);

    @POST("/api/app/pay/platform/findOrders")
    Observable<BaseRep<List<GroupPaymentp>>> getPaymentInfo(@Body BasePageReq<OrderRecordq> basePageReq);

    @POST("/api/app/pay/platform/findPayWay")
    Observable<BaseRep<PaymentTypep>> getPaymentTypes(@Body BaseReq baseReq);

    @Headers({"Domain-Name: promotion_url"})
    @POST("/api/app/promotion/app/queryPromotionRecord")
    Observable<BaseRep<List<PromotionRecordp>>> getRecordInfo(@Body BasePageReq basePageReq);

    @POST("/api/app/pay/platform/findTopUpResult")
    Observable<BaseRep<PaymentResultp>> getResultInfo(@Body BaseReq<String> baseReq);

    @POST("/api/app/member/user/phoneCaptchaSend")
    Observable<BaseRep> getSendCode(@Body BaseReq<SendCodeq> baseReq);

    @POST("/api/app/member/user/getVipAuthList")
    Observable<BaseRep<List<PrivilegeIntro>>> getVipAuthList(@Body BaseReq baseReq);

    @POST("/api/app/member/user/queryVipList")
    Observable<BaseRep<VIPListInfop>> getVipInfo(@Body BaseReq baseReq);

    @Headers({"Domain-Name: PROXY_NEW_INFO"})
    @POST("/newinfo")
    Observable<ProxyRechargeBase> isOrderNewInfo(@Body HashMap hashMap);

    @Headers({"Domain-Name: PROXY_MATCH"})
    @GET("{Path}")
    Observable<MatchOrderResponse> matchOrderResult(@Path("Path") String str);

    @Headers({"Domain-Name: PROXY_ORDER"})
    @POST("{Path}")
    Observable<OrderInfoResponse> orderList(@Path("Path") String str, @Body HashMap hashMap);

    @POST("/api/app/pay/platform/payActivityMoney")
    Observable<BaseRep<Integer>> payActivityMoney(@Body BaseReq<PayActivityMoneyq> baseReq);

    @POST("/api/app/member/user/queryAgentGoodsList")
    Observable<BaseRep<ExChangeInfop>> queryAgentGoodsList(@Body BaseReq baseReq);

    @POST("/api/app/pay/platform/queryLivePayList")
    Observable<BaseRep<LiveConfigResponse>> queryLivePayList(@Body BaseReq baseReq);

    @POST("/api/app/member/user/queryWalletGoodsList")
    Observable<BaseRep<WalletPayp>> queryWalletGoodsList(@Body BaseReq baseReq);

    @POST("/api/app/pay/platform/bindAlipay")
    Observable<BaseRep> setBindAlipayInfo(@Body BaseReq<BindAlipayInfoq> baseReq);

    @POST("/api/app/pay/platform/bindBank")
    Observable<BaseRep> setBindBankInfo(@Body BaseReq<BindBankInfoq> baseReq);

    @POST("/api/app/member/wallet/setPwd")
    Observable<BaseRep> setPassword(@Body BaseReq<ModifyPasswordq> baseReq);

    @POST("/api/app/pay/platform/upDepositOrderPhoto")
    Observable<BaseRep<String>> upDepositOrderPhoto(@Body BaseReq<UpDepositOrderq> baseReq);

    @POST("/api/app/member/user/updateWalletRecordInvalidTime")
    Observable<BaseRep<String>> updateWalletRecordInvalidTime(@Body BaseReq<String> baseReq);
}

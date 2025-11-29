package com.seven.movie.pay.app.service;

import android.os.Bundle;
import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.util.StringUtils;
import com.jess.arms.integration.AppManager;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.utils.data.AgentIncomeHelper;
import com.seven.movie.commonres.utils.data.PromotionConfigHelper;
import com.seven.movie.commonres.widget.webview.LFJavascript;
import com.seven.movie.commonsdk.core.RouterHub.DialogComponent;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.ResultCode;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.HModelService;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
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
import com.seven.movie.commonservice.pay.service.PayModelService;
import com.seven.movie.commonservice.user.bean.PaymentTypep;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.pay.mvp.model.api.Api;
import io.reactivex.Observable;
import io.reactivex.ObservableTransformer;
import java.util.List;

@Route(name = "支付模块", path = "/pay/service/PayModelServiceImpl")
public class PayModelServiceImpl extends HModelService implements PayModelService {
    public void getPaymentTypes(ObservableTransformer observableTransformer, final NetModelCallback<PaymentTypep> netModelCallback, String str) {
        ((Api) getApi(Api.class)).getPaymentTypes(convertBaseReq(str)).compose(observableTransformer).subscribe(new ResultHandleSubscriber<PaymentTypep>() {
            public void onSuccessHandler(PaymentTypep paymentTypep) throws Exception {
                SessionManager.getDefault().putCommonCache(ApiConstant.USDT_WITHDRAW_HELP, StringUtils.emptyString(paymentTypep.getUsdtHelp()));
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onSuccess(paymentTypep);
                }
            }

            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onFail(str);
                }
            }
        });
    }

    public void appAgentIncomeTransferToWallet(ObservableTransformer observableTransformer, final NetModelCallback<String> netModelCallback) {
        ((Api) getApi(Api.class)).appAgentIncomeTransferToWallet(convertBaseReq()).compose(observableTransformer).subscribe(new ResultHandleSubscriber<String>() {
            public void onSuccessHandler(String str) throws Exception {
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onSuccess(str);
                }
            }

            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onFail(str);
                }
            }
        });
    }

    public void getAppAgentIncome(ObservableTransformer observableTransformer, final NetModelCallback<AppAgentIncomep> netModelCallback) {
        ((Api) getApi(Api.class)).getAppAgentIncome(convertBaseReq("")).compose(observableTransformer).subscribe(new ResultHandleSubscriber<AppAgentIncomep>() {
            public void onSuccessHandler(AppAgentIncomep appAgentIncomep) throws Exception {
                AgentIncomeHelper.INSTANCE.saveAgentIncome(appAgentIncomep);
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onSuccess(appAgentIncomep);
                }
            }

            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onFail(str);
                }
            }
        });
    }

    public void getAppAgentIncomeDetail(ObservableTransformer observableTransformer, final NetModelCallback<List<AgentIncomeDetailp>> netModelCallback, BasePageReq basePageReq) {
        ((Api) getApi(Api.class)).getAppAgentIncomeDetail(basePageReq).compose(observableTransformer).subscribe(new ResultHandleSubscriber<List<AgentIncomeDetailp>>() {
            public void onSuccessHandler(List<AgentIncomeDetailp> list) throws Exception {
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onSuccess(list);
                }
            }

            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onFail(str);
                }
            }
        });
    }

    public Observable<BaseRep<List<AgentIncomeDetailp>>> getAppAgentIncomeDetail(BasePageReq basePageReq) {
        return ((Api) getApi(Api.class)).getAppAgentIncomeDetail(basePageReq);
    }

    public void getAppAgent(ObservableTransformer observableTransformer, final NetModelCallback<AgentConfigp> netModelCallback) {
        ((Api) getApi(Api.class)).getAppAgent(convertBaseReq("")).compose(observableTransformer).subscribe(new ResultHandleSubscriber<AgentConfigp>() {
            public void onSuccessHandler(AgentConfigp agentConfigp) throws Exception {
                PromotionConfigHelper.INSTANCE.savePromotionConfig(agentConfigp);
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onSuccess(agentConfigp);
                }
            }

            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onFail(str);
                }
            }
        });
    }

    public void getAppAgentImage(ObservableTransformer observableTransformer, final NetModelCallback<AgentImagep> netModelCallback) {
        ((Api) getApi(Api.class)).getAppAgentImage(convertBaseReq("")).compose(observableTransformer).subscribe(new ResultHandleSubscriber<AgentImagep>() {
            public void onSuccessHandler(AgentImagep agentImagep) throws Exception {
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onSuccess(agentImagep);
                }
            }

            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onFail(str);
                }
            }
        });
    }

    public void getH5TokenToLF(ObservableTransformer observableTransformer, final NetModelCallback<LFBeanp> netModelCallback) {
        ((Api) getApi(Api.class)).getH5TokenToLF(convertBaseReq()).compose(observableTransformer).subscribe(new ResultHandleSubscriber<LFBeanp>() {
            public void onSuccessHandler(LFBeanp lFBeanp) throws Exception {
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onSuccess(lFBeanp);
                    SessionManager.getDefault().putCommonCache(LFJavascript.Companion.getLF_TOKEN(), lFBeanp.getToken());
                    Bundle bundle = new Bundle();
                    bundle.putBoolean(ApiConstant.IS_LOUFENG, true);
                    bundle.putBoolean(ApiConstant.SHOW_TITLE_STATUSBAR, false);
                    bundle.putString(ApiConstant.WEB_URL, lFBeanp.getDomain());
                    StartActivityUtils.normalWebviewActivity(bundle);
                }
            }

            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onFail(str);
                }
            }
        });
    }

    public void getResultInfo(ObservableTransformer<BaseRep<PaymentResultp>, BaseRep<PaymentResultp>> observableTransformer, final NetModelCallback<PaymentResultp> netModelCallback, String str) {
        ((Api) getApi(Api.class)).getResultInfo(convertBaseReq(str)).compose(observableTransformer).subscribe(new ResultHandleSubscriber<PaymentResultp>() {
            public void onSuccessHandler(PaymentResultp paymentResultp) throws Exception {
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onSuccess(paymentResultp);
                }
            }

            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onFail(str);
                }
            }
        });
    }

    public void payActivityMoney(ObservableTransformer<BaseRep<Integer>, BaseRep<Integer>> observableTransformer, final NetModelCallback<Integer> netModelCallback, PayActivityMoneyq payActivityMoneyq) {
        ((Api) getApi(Api.class)).payActivityMoney(convertBaseReq(payActivityMoneyq)).compose(observableTransformer).subscribe(new ResultHandleSubscriber<Integer>() {
            static /* synthetic */ void lambda$onErrorHandlerCode$0(View view) {
            }

            public void onSuccessHandler(Integer num) throws Exception {
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onSuccess(num);
                }
            }

            public void onErrorHandlerCode(String str) {
                boolean equals = ResultCode.BALANCE_NOT_ENOUGH.equals(str);
                String str2 = DialogComponent.POPUP_WINDOW_SERVICE;
                if (equals) {
                    ((PopupWindowService) ARouterUtils.convertServiceForUri(str2)).balanceNotEnough(AppManager.getAppManager().getTopActivity());
                } else if (ResultCode.BALANCE_NOT_PERMISSION.equals(str)) {
                    ((PopupWindowService) ARouterUtils.convertServiceForUri(str2)).centerPopupConfirm(AppManager.getAppManager().getTopActivity(), "无法投入", "本活动需为【月卡以上】VIP可以参加", "取消", -$$Lambda$PayModelServiceImpl$9$4OKeGqwby_RfR3-7B9OEfIZqXz0.INSTANCE, "去购买", -$$Lambda$PayModelServiceImpl$9$CMrq1W5lev8YALHyGrfZ5BHq-7I.INSTANCE);
                } else {
                    super.onErrorHandlerCode(str);
                }
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onFail(str);
                }
            }
        });
    }

    public void upDepositOrderPhoto(ObservableTransformer<BaseRep<String>, BaseRep<String>> observableTransformer, final NetModelCallback<String> netModelCallback, UpDepositOrderq upDepositOrderq) {
        ((Api) getApi(Api.class)).upDepositOrderPhoto(convertBaseReq(upDepositOrderq)).compose(observableTransformer).subscribe(new ResultHandleSubscriber<String>() {
            public void onSuccessHandler(String str) throws Exception {
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onSuccess(str);
                }
            }

            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onFail(str);
                }
            }
        });
    }

    public Observable<BaseRep<List<FeedBackOrderInfo>>> feedbackFindOrders(BasePageReq<Integer> basePageReq) {
        return ((Api) getApi(Api.class)).feedbackFindOrders(basePageReq);
    }

    public void getBindCard(ObservableTransformer observableTransformer, final NetModelCallback<BindBankAlipayInfop> netModelCallback) {
        ((Api) getApi(Api.class)).getBindBankInfo(convertBaseReq()).compose(observableTransformer).subscribe(new ResultHandleSubscriber<BindBankAlipayInfop>() {
            public void onSuccessHandler(BindBankAlipayInfop bindBankAlipayInfop) throws Exception {
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onSuccess(bindBankAlipayInfop);
                }
            }

            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onFail(str);
                }
            }
        });
    }

    public void bindErc20(ObservableTransformer observableTransformer, final NetModelCallback<Boolean> netModelCallback, String str) {
        ((Api) getApi(Api.class)).bindErc20(convertBaseReq(str)).compose(observableTransformer).subscribe(new ResultHandleSubscriber<Boolean>() {
            public void onSuccessHandler(Boolean bool) throws Exception {
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onSuccess(bool);
                }
            }

            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onFail(str);
                }
            }
        });
    }

    public void cancelOrderForUsdt(ObservableTransformer observableTransformer, final NetModelCallback<String> netModelCallback, String str) {
        ((Api) getApi(Api.class)).cancelOrderForUsdt(convertBaseReq(str)).compose(observableTransformer).subscribe(new ResultHandleSubscriber<String>() {
            public void onSuccessHandler(String str) throws Exception {
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onSuccess(str);
                }
            }

            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onFail(str);
                }
            }
        });
    }

    public void getAgentCaseInInfo(ObservableTransformer observableTransformer, final NetModelCallback<CaseInp> netModelCallback, CaseInq caseInq) {
        ((Api) getApi(Api.class)).getAgentCaseInInfo(convertBaseReq(caseInq)).compose(observableTransformer).subscribe(new ResultHandleSubscriber<CaseInp>() {
            public void onSuccessHandler(CaseInp caseInp) throws Exception {
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onSuccess(caseInp);
                }
            }

            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onFail(str);
                }
            }
        });
    }

    public void updateWalletRecordInvalidTime(ObservableTransformer observableTransformer, final NetModelCallback<String> netModelCallback, String str) {
        ((Api) getApi(Api.class)).updateWalletRecordInvalidTime(convertBaseReq(str)).compose(observableTransformer).subscribe(new ResultHandleSubscriber<String>() {
            public void onSuccessHandler(String str) throws Exception {
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onSuccess(str);
                }
            }

            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onFail(str);
                }
            }
        });
    }

    public void cancelDepositOrder(ObservableTransformer observableTransformer, final NetModelCallback netModelCallback, String str) {
        ((Api) getApi(Api.class)).cancelDepositOrder(convertBaseReq(str)).compose(observableTransformer).subscribe(new ResultHandleSubscriber<String>() {
            public void onSuccessHandler(String str) throws Exception {
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onSuccess(str);
                }
            }

            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onFail(str);
                }
            }
        });
    }

    public void getVipInfo(ObservableTransformer observableTransformer, final NetModelCallback<VIPListInfop> netModelCallback) {
        ((Api) getApi(Api.class)).getVipInfo(convertBaseReq()).compose(observableTransformer).subscribe(new ResultHandleSubscriber<VIPListInfop>() {
            public void onSuccessHandler(VIPListInfop vIPListInfop) throws Exception {
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onSuccess(vIPListInfop);
                }
            }

            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onFail(str);
                }
            }
        });
    }

    public void queryWalletGoodsList(ObservableTransformer observableTransformer, final NetModelCallback<WalletPayp> netModelCallback) {
        ((Api) getApi(Api.class)).queryWalletGoodsList(convertBaseReq()).compose(observableTransformer).subscribe(new ResultHandleSubscriber<WalletPayp>() {
            public void onSuccessHandler(WalletPayp walletPayp) throws Exception {
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onSuccess(walletPayp);
                }
            }

            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onFail(str);
                }
            }
        });
    }

    public void getOrderInfo(ObservableTransformer<BaseRep<PayResultp>, BaseRep<PayResultp>> observableTransformer, final NetModelCallback<PayResultp> netModelCallback, PayResultq payResultq) {
        ((Api) getApi(Api.class)).getOrderInfo(convertBaseReq(payResultq)).compose(observableTransformer).subscribe(new ResultHandleSubscriber<PayResultp>() {
            public void onSuccessHandler(PayResultp payResultp) throws Exception {
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onSuccess(payResultp);
                }
            }

            public void onErrorHandlerCode(String str) {
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onFail(str);
                }
                super.onErrorHandlerCode(str);
            }
        });
    }
}

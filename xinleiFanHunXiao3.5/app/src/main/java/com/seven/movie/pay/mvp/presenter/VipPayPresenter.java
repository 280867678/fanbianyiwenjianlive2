package com.seven.movie.pay.mvp.presenter;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.view.View;
import com.common.use.util.StringUtils;
import com.common.use.util.TimerHandler;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.BasePresenter;
import com.jess.arms.p047di.scope.FragmentScope;
import com.jess.arms.utils.PermissionUtil;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.common.utils.ChatUitls;
import com.seven.movie.common.utils.OtherAppLinkUtils;
import com.seven.movie.commondata.redpoint.BadgeManager;
import com.seven.movie.commonres.utils.CommonUtils;
import com.seven.movie.commonres.utils.TextStyleUtils;
import com.seven.movie.commonres.widget.dialog.JumpDialog;
import com.seven.movie.commonres.widget.dialog.PaymentDialog;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Singleton;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.ResultCode;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.live.service.LiveBizService;
import com.seven.movie.commonservice.pay.bean.rep.LouFengInfop;
import com.seven.movie.commonservice.pay.bean.rep.PayResultp;
import com.seven.movie.commonservice.pay.bean.rep.PaymentResultp;
import com.seven.movie.commonservice.pay.bean.rep.Payp;
import com.seven.movie.commonservice.pay.bean.rep.VIPInfop;
import com.seven.movie.commonservice.pay.bean.rep.VIPListInfop;
import com.seven.movie.commonservice.pay.bean.rep.WalletPayp;
import com.seven.movie.commonservice.pay.bean.req.PayResultq;
import com.seven.movie.commonservice.pay.service.PayModelService;
import com.seven.movie.commonservice.systemsetting.bean.ChannelInfop;
import com.seven.movie.commonservice.user.bean.PaymentTypep;
import com.seven.movie.commonservice.user.service.DedicatedServiceBizService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.pay.C5080R;
import com.seven.movie.pay.mvp.contract.VipPayContract;
import com.seven.movie.pay.mvp.model.entity.rep.Coinp;
import com.seven.movie.pay.mvp.model.entity.rep.ExChangeInfop;
import com.seven.movie.pay.mvp.model.entity.rep.ExchangeCodep;
import com.seven.movie.pay.mvp.model.entity.rep.LiveConfigResponse;
import com.seven.movie.pay.mvp.model.entity.rep.WalletPayNewp;
import com.seven.movie.pay.mvp.p097ui.adapter.SelectPayAdapter;
import com.seven.movie.pay.mvp.presenter.VipPayPresenter;
import com.seven.movie.pay.mvp.utils.AlipayUtils;
import com.seven.movie.pay.mvp.utils.PayUtils;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import org.jetbrains.annotations.NotNull;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;

@FragmentScope
/* loaded from: classes.dex */
public class VipPayPresenter extends HLWBasePresenter<VipPayContract.Model, VipPayContract.View> {
    private LouFengInfop louFengInfop;
    PayModelService mPayModelService;
    private TimerHandler mTimerHandler;
    private ArrayMap<Integer, List<Integer>> map;
    private PayResultp myPaymentResult;
    private PayUtils payUtils;
    private PaymentTypep paymentTypep;
    private int type;
    private int vipGiveAwayDays;
    private WalletPayp walletPayp;
    private String payType = "2";
    private long startBuyResultTimer = 0;
    private String priceInterval = "";
    private LiveBizService mLiveBizService = (LiveBizService) ARouterUtils.convertServiceForUri(RouterHub.LiveComponent.LIVE_BIZ_SERVICE);
    private PopupWindowService mPopupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(RouterHub.DialogComponent.POPUP_WINDOW_SERVICE);
    DedicatedServiceBizService mDedicatedServiceBizService = (DedicatedServiceBizService) ARouterUtils.convertServiceForUri(RouterHub.USER_SDEDICATED_SERVICE_MODEL_SERVICEIMPL);

    @Inject
    public VipPayPresenter(VipPayContract.Model model, VipPayContract.View view) {
        super(model, view);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Bundle bundle) {
        IRepositoryManager iRepositoryManager;
        super.init(bundle);
        ((VipPayContract.View) this.mRootView).showRed(((BadgeManager) Singleton.getSingleton(BadgeManager.class)).countByGroup(300).getCount() > 0);
        this.payUtils = new PayUtils(((VipPayContract.View) this.mRootView).getHActivity());
        this.mPayModelService = (PayModelService) ARouterUtils.convertServiceForUri(RouterHub.PayComponent.PAY_MODEL_SERVICE);
        PayModelService payModelService = this.mPayModelService;
        if (!(payModelService == null || (iRepositoryManager = this.mRepositoryManager) == null)) {
            payModelService.initModelService(iRepositoryManager);
        }
        if (bundle != null) {
            this.type = bundle.getInt("type");
            this.louFengInfop = (LouFengInfop) bundle.getParcelable(ApiConstant.DATA);
        }
        initData();
    }

    public void initData() {
        if (isInvatationCode()) {
            this.payType = "2";
            ((VipPayContract.View) this.mRootView).setGoodsInit();
        } else if (isVip()) {
            this.payType = "2";
            ((VipPayContract.View) this.mRootView).setVIPInit();
        } else if (isLive()) {
            this.payType = "1";
            ((VipPayContract.View) this.mRootView).setLiveInit();
        } else if (isWalletPay()) {
            this.payType = "3";
            ((VipPayContract.View) this.mRootView).setWalletPayInit();
        } else if (isLouFengPay()) {
            this.payType = "4";
            ((VipPayContract.View) this.mRootView).setLoufengPayInit(this.louFengInfop);
            setLoufengInfo(this.louFengInfop);
        }
    }

    public void setLoufengInfo(LouFengInfop louFengInfop) {
        getPaymentTypes(louFengInfop.getRealPrice());
        ((VipPayContract.View) this.mRootView).setDefualtPrice(louFengInfop.getRealPrice(), 0, false, false);
        ((VipPayContract.View) this.mRootView).setLoufengInfo(louFengInfop);
    }

    public void queryAgentGoodsList() {
        ((VipPayContract.Model) this.mModel).queryAgentGoodsList().compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber<ExChangeInfop>(this.mApplication) { // from class: com.seven.movie.pay.mvp.presenter.VipPayPresenter.1
            public void onSuccessHandler(ExChangeInfop exChangeInfop) throws Exception {
                ((VipPayContract.View) ((BasePresenter) VipPayPresenter.this).mRootView).hiddenLoading();
                if (exChangeInfop == null || exChangeInfop.getAgentGoodsDTOList() == null || exChangeInfop.getAgentGoodsDTOList().size() <= 0) {
                    ((VipPayContract.View) ((BasePresenter) VipPayPresenter.this).mRootView).setGoodsList(new ArrayList());
                    ((VipPayContract.View) ((BasePresenter) VipPayPresenter.this).mRootView).setDefualtPrice(0, 0, false, false);
                    ((VipPayContract.View) ((BasePresenter) VipPayPresenter.this).mRootView).setPayMentData(new ArrayList());
                    VipPayPresenter.this.getPaymentTypes(0);
                    return;
                }
                ExChangeInfop handleExchangeInfo = VipPayPresenter.this.payUtils.getHandleExchangeInfo(exChangeInfop);
                ExchangeCodep exchangeCodep = handleExchangeInfo.getAgentGoodsDTOList().get(0);
                ((VipPayContract.View) ((BasePresenter) VipPayPresenter.this).mRootView).setDefualtId(exchangeCodep.getId(), 0);
                VipPayPresenter.this.getPaymentTypes(exchangeCodep.getDiscountPrice() * exchangeCodep.getAgentNumber());
                ((VipPayContract.View) ((BasePresenter) VipPayPresenter.this).mRootView).setGoodsList(handleExchangeInfo.getAgentGoodsDTOList());
                ((VipPayContract.View) ((BasePresenter) VipPayPresenter.this).mRootView).setDefualtPrice(exchangeCodep.getDiscountPrice() * exchangeCodep.getAgentNumber(), exchangeCodep.getGiveAwayQuantity(), exchangeCodep.isHasFirstPay(), exchangeCodep.isMoney());
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                ((VipPayContract.View) ((BasePresenter) VipPayPresenter.this).mRootView).setGoodsList(new ArrayList());
                ((VipPayContract.View) ((BasePresenter) VipPayPresenter.this).mRootView).setDefualtPrice(0, 0, false, false);
                ((VipPayContract.View) ((BasePresenter) VipPayPresenter.this).mRootView).setPayMentData(new ArrayList());
                VipPayPresenter.this.getPaymentTypes(0);
            }
        });
    }

    public void getPaymentTypes(final int i) {
        this.mPayModelService.getPaymentTypes(composeHasLoading(this.mRootView), new NetModelCallback<PaymentTypep>() { // from class: com.seven.movie.pay.mvp.presenter.VipPayPresenter.2
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(PaymentTypep paymentTypep) {
                VipPayPresenter vipPayPresenter = VipPayPresenter.this;
                vipPayPresenter.paymentTypep = vipPayPresenter.payUtils.getPaymentType(paymentTypep);
                if (VipPayPresenter.this.isWalletPay()) {
                    VipPayPresenter vipPayPresenter2 = VipPayPresenter.this;
                    vipPayPresenter2.handleWalletGoodsList(vipPayPresenter2.walletPayp, VipPayPresenter.this.paymentTypep);
                    return;
                }
                ((VipPayContract.View) ((BasePresenter) VipPayPresenter.this).mRootView).setPayMentData(VipPayPresenter.this.getPayment(i));
                VipPayPresenter vipPayPresenter3 = VipPayPresenter.this;
                ((VipPayContract.View) ((BasePresenter) VipPayPresenter.this).mRootView).setEnableBtn(vipPayPresenter3.isSelectPayment(vipPayPresenter3.getPayment(i)));
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
                if (VipPayPresenter.this.isWalletPay()) {
                    VipPayPresenter.this.handleWalletGoodsList(null, null);
                    return;
                }
                ((VipPayContract.View) ((BasePresenter) VipPayPresenter.this).mRootView).setPayMentData(VipPayPresenter.this.getPayment(0));
                VipPayPresenter vipPayPresenter = VipPayPresenter.this;
                ((VipPayContract.View) ((BasePresenter) VipPayPresenter.this).mRootView).setEnableBtn(vipPayPresenter.isSelectPayment(vipPayPresenter.getPayment(0)));
            }
        }, this.payType);
    }

    public List<Payp> getPayment(int i) {
        PaymentTypep paymentTypep = this.paymentTypep;
        if (paymentTypep != null) {
            return this.payUtils.setPaymentData(paymentTypep, i, this.vipGiveAwayDays);
        }
        return new ArrayList();
    }

    public void setVipGiveAwayDays(int i) {
        this.vipGiveAwayDays = i;
    }

    public boolean isSelectPayment(List<Payp> list) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).isSelect()) {
                return true;
            }
        }
        return false;
    }

    public void getVIPInfo() {
        ((VipPayContract.Model) this.mModel).getVIPInfo().compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber<VIPListInfop>(this.mApplication) { // from class: com.seven.movie.pay.mvp.presenter.VipPayPresenter.3
            public void onSuccessHandler(VIPListInfop vIPListInfop) throws Exception {
                if (vIPListInfop == null || vIPListInfop.getVipDTOList() == null || vIPListInfop.getVipDTOList().size() <= 0) {
                    ((VipPayContract.View) ((BasePresenter) VipPayPresenter.this).mRootView).setVIPList(new ArrayList());
                    ((VipPayContract.View) ((BasePresenter) VipPayPresenter.this).mRootView).setDefualtPrice(0, 0, false, false);
                    ((VipPayContract.View) ((BasePresenter) VipPayPresenter.this).mRootView).setPayMentData(new ArrayList());
                    VipPayPresenter.this.getPaymentTypes(0);
                    return;
                }
                VipPayPresenter.this.vipGiveAwayDays = vIPListInfop.getVipDTOList().get(0).getVipGiveAwayDays();
                if (VipPayPresenter.this.vipPayGiveAwayDays(vIPListInfop.getVipDTOList())) {
                    ((VipPayContract.View) ((BasePresenter) VipPayPresenter.this).mRootView).setVipMarquee();
                }
                VIPListInfop handleVipListInfo = VipPayPresenter.this.payUtils.getHandleVipListInfo(vIPListInfop);
                VIPInfop vIPInfop = handleVipListInfo.getVipDTOList().get(0);
                ((VipPayContract.View) ((BasePresenter) VipPayPresenter.this).mRootView).setDefualtId(vIPInfop.getId(), vIPInfop.getLevel());
                VipPayPresenter.this.getPaymentTypes(vIPInfop.getBuyPrice());
                ((VipPayContract.View) ((BasePresenter) VipPayPresenter.this).mRootView).setVIPList(handleVipListInfo.getVipDTOList());
                ((VipPayContract.View) ((BasePresenter) VipPayPresenter.this).mRootView).setDefualtPrice(vIPInfop.getBuyPrice(), vIPInfop.getGiveAwayQuantity(), vIPInfop.isHasFirstPay(), vIPInfop.isMoney());
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                ((VipPayContract.View) ((BasePresenter) VipPayPresenter.this).mRootView).setVIPList(new ArrayList());
                ((VipPayContract.View) ((BasePresenter) VipPayPresenter.this).mRootView).setDefualtPrice(0, 0, false, false);
                ((VipPayContract.View) ((BasePresenter) VipPayPresenter.this).mRootView).setPayMentData(new ArrayList());
                VipPayPresenter.this.getPaymentTypes(0);
            }
        });
    }

    public void queryLivePayList() {
        ((VipPayContract.Model) this.mModel).queryLivePayList().compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber<LiveConfigResponse>(this.mApplication) { // from class: com.seven.movie.pay.mvp.presenter.VipPayPresenter.4
            public void onSuccessHandler(LiveConfigResponse liveConfigResponse) throws Exception {
                if (liveConfigResponse == null || liveConfigResponse.getAmountList() == null || liveConfigResponse.getAmountList().size() <= 0) {
                    ((VipPayContract.View) ((BasePresenter) VipPayPresenter.this).mRootView).setLiveList(new ArrayList());
                    ((VipPayContract.View) ((BasePresenter) VipPayPresenter.this).mRootView).setDefualtPrice(0, 0, false, true);
                    ((VipPayContract.View) ((BasePresenter) VipPayPresenter.this).mRootView).setPayMentData(new ArrayList());
                    VipPayPresenter.this.getPaymentTypes(0);
                } else {
                    liveConfigResponse = VipPayPresenter.this.payUtils.getHandleLiveConfigInfo(liveConfigResponse);
                    LiveConfigResponse.AmountListBean amountListBean = liveConfigResponse.getAmountList().get(0);
                    ((VipPayContract.View) ((BasePresenter) VipPayPresenter.this).mRootView).setDefualtId(amountListBean.getId(), 0);
                    VipPayPresenter.this.getPaymentTypes(amountListBean.getRealAmount());
                    ((VipPayContract.View) ((BasePresenter) VipPayPresenter.this).mRootView).setLiveList(liveConfigResponse.getAmountList());
                    ((VipPayContract.View) ((BasePresenter) VipPayPresenter.this).mRootView).setDefualtPrice(amountListBean.getRealAmount(), amountListBean.getGiveAwayQuantity(), amountListBean.isHasFirstPay(), amountListBean.isMoney());
                }
                ((VipPayContract.View) ((BasePresenter) VipPayPresenter.this).mRootView).setMoney(liveConfigResponse.getDepositBalance() + "");
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                ((VipPayContract.View) ((BasePresenter) VipPayPresenter.this).mRootView).setLiveList(new ArrayList());
                ((VipPayContract.View) ((BasePresenter) VipPayPresenter.this).mRootView).setDefualtPrice(0, 0, false, true);
                ((VipPayContract.View) ((BasePresenter) VipPayPresenter.this).mRootView).setPayMentData(new ArrayList());
                VipPayPresenter.this.getPaymentTypes(0);
            }
        });
    }

    public void queryWalletGoodsList() {
        ((VipPayContract.Model) this.mModel).queryWalletGoodsList().compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber<WalletPayp>(this.mApplication) { // from class: com.seven.movie.pay.mvp.presenter.VipPayPresenter.5
            public void onSuccessHandler(WalletPayp walletPayp) throws Exception {
                if (walletPayp != null) {
                    VipPayPresenter.this.getPaymentTypes(0);
                    VipPayPresenter.this.priceInterval = walletPayp.getVipGiveAwayDays();
                    if (!TextUtils.isEmpty(VipPayPresenter.this.priceInterval)) {
                        ((VipPayContract.View) ((BasePresenter) VipPayPresenter.this).mRootView).setVipMarquee();
                    }
                    VipPayPresenter.this.walletPayp = walletPayp;
                    return;
                }
                ((VipPayContract.View) ((BasePresenter) VipPayPresenter.this).mRootView).setWalletPayList(new ArrayList());
                ((VipPayContract.View) ((BasePresenter) VipPayPresenter.this).mRootView).setDefualtPrice(0, 0, false, false);
                ((VipPayContract.View) ((BasePresenter) VipPayPresenter.this).mRootView).setPayMentData(new ArrayList());
                VipPayPresenter.this.getPaymentTypes(0);
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                ((VipPayContract.View) ((BasePresenter) VipPayPresenter.this).mRootView).setWalletPayList(new ArrayList());
                ((VipPayContract.View) ((BasePresenter) VipPayPresenter.this).mRootView).setDefualtPrice(0, 0, false, false);
                ((VipPayContract.View) ((BasePresenter) VipPayPresenter.this).mRootView).setPayMentData(new ArrayList());
                VipPayPresenter.this.getPaymentTypes(0);
            }
        });
    }

    public void handleWalletGoodsList(WalletPayp walletPayp, PaymentTypep paymentTypep) {
        if (walletPayp != null && !walletPayp.isHasFirstPay() && walletPayp.getFirstMinLimit() > 0) {
            ((VipPayContract.View) this.mRootView).setMinMoney(walletPayp.getFirstMinLimit());
        }
        List<WalletPayNewp> handleWalletPayData = this.payUtils.handleWalletPayData(walletPayp, paymentTypep);
        if (handleWalletPayData == null || handleWalletPayData.size() <= 0) {
            ((VipPayContract.View) this.mRootView).setWalletPayList(new ArrayList());
            ((VipPayContract.View) this.mRootView).setDefualtPrice(0, 0, false, false);
            ((VipPayContract.View) this.mRootView).setPayMentData(new ArrayList());
            ((VipPayContract.View) this.mRootView).setPayMentData(getPayment(0));
            ((VipPayContract.View) this.mRootView).setEnableBtn(isSelectPayment(getPayment(0)));
            return;
        }
        WalletPayNewp walletPayNewp = handleWalletPayData.get(0);
        ((VipPayContract.View) this.mRootView).setDefualtId(walletPayNewp.getGoodsId(), 0);
        ((VipPayContract.View) this.mRootView).setWalletPayList(handleWalletPayData);
        ((VipPayContract.View) this.mRootView).setDefualtPrice(walletPayNewp.getPrices().intValue(), walletPayNewp.getGiftCounts(), walletPayNewp.isHasFirstPay(), walletPayNewp.isMoney());
        ((VipPayContract.View) this.mRootView).setPayMentData(getPayment(walletPayNewp.getPrices().intValue()));
        ((VipPayContract.View) this.mRootView).setEnableBtn(isSelectPayment(getPayment(walletPayNewp.getPrices().intValue())));
    }

    public void getPayResultInfo(final Payp payp, int i, final int i2, String str) {
        if (payp != null && StringUtils.emptyString(payp.getType()).contains("_")) {
            final int intValue = this.payUtils.getQuotaMoney(this.paymentTypep.getPayChannels(), payp.getType(), i).intValue();
            int i3 = intValue - i;
            if (i3 == 0) {
                getPayNoQuotaResultInfo(payp.getTypeInt(), intValue, i2, true);
            } else if (StringUtils.emptyString(str).contains("芝麻币")) {
                getCoin(payp, intValue, i2);
            } else {
                PaymentDialog paymentDialog = new PaymentDialog(((VipPayContract.View) this.mRootView).getHActivity());
                paymentDialog.show();
                if (isWalletPay()) {
                    paymentDialog.setSubTitle(TextStyleUtils.setVipStyleText(((VipPayContract.View) this.mRootView).getHActivity(), "此笔定额支付为" + intValue + "元，您的付款金额将全数转入您的钱包。", intValue + "", C5080R.C5083color.text_red));
                    paymentDialog.showContent(false);
                } else {
                    paymentDialog.showContent(true);
                    paymentDialog.setSubTitle(TextStyleUtils.setVipStyleText(((VipPayContract.View) this.mRootView).getHActivity(), "此笔定额支付：" + intValue + "元", intValue + "", C5080R.C5083color.text_red));
                    paymentDialog.setContent(TextStyleUtils.setVipContentStyleText(((VipPayContract.View) this.mRootView).getHActivity(), "您购买的" + str + "为" + i + "元，充值到账后剩余" + i3 + "元将转入您的钱包。", str, i + "", i3 + "", C5080R.C5083color.text_red));
                }
                paymentDialog.setOnRightLisentener(new View.OnClickListener() { // from class: com.seven.movie.pay.mvp.presenter.VipPayPresenter.6
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        VipPayPresenter.this.getPayNoQuotaResultInfo(payp.getTypeInt(), intValue, i2, true);
                    }
                });
            }
        } else if (payp == null || payp.getTypeInt() != 10 || ChatUitls.setPaymentToPt(this.mPopupWindowService)) {
            getPayNoQuotaResultInfo(payp.getTypeInt(), i, i2, false);
        }
    }

    public void getPayNoQuotaResultInfo(int i, int i2, int i3, boolean z) {
        if (i == 0) {
            ((VipPayContract.View) this.mRootView).showMessage("暂无支付方式");
        } else if (i == 1) {
            getVerificationPaymentInfo(i2, i3);
        } else {
            PayResultq payResultq = new PayResultq();
            if (i3 != 0) {
                payResultq.setGoodsId(i3);
                payResultq.setPayWay(i);
            }
            if (z || isWalletPay()) {
                payResultq.setFixedAmount(Integer.valueOf(i2 * 100));
            }
            if (isLouFengPay()) {
                payResultq.setThirdAmount(this.louFengInfop.getPrice());
                payResultq.setThirdCode(ChannelInfop.CODE_LOU_FENG);
                payResultq.setThirdOrderId(this.louFengInfop.getOrderId());
                payResultq.setPayWay(i);
                payResultq.setGoodsId(-100);
            }
            getPayRequest(payResultq).compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new C51847(this.mApplication, i2, i, i3));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.seven.movie.pay.mvp.presenter.VipPayPresenter$7 */
    /* loaded from: classes2.dex */
    public class C51847 extends ResultHandleSubscriber<PayResultp> {
        final /* synthetic */ int val$id;
        final /* synthetic */ int val$paymenType;
        final /* synthetic */ int val$price;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C51847(Context context, int i, int i2, int i3) {
            super(context);
            this.val$price = i;
            this.val$paymenType = i2;
            this.val$id = i3;
        }

        public void onSuccessHandler(PayResultp payResultp) throws Exception {
            VipPayPresenter.this.myPaymentResult = payResultp;
            if (payResultp != null) {
                payResultp.setPrice(this.val$price);
                payResultp.setType(this.val$paymenType);
                payResultp.setPayType(VipPayPresenter.this.payType);
                if (StringUtils.emptyString(payResultp.getSdkType()).equals("alipay")) {
                    VipPayPresenter.this.aliPay(payResultp.getSdkOrderInfo());
                    return;
                }
                int i = this.val$paymenType;
                if (4 == i) {
                    if (!TextUtils.isEmpty(payResultp.getBusinessOrderId())) {
                        EventBus.getDefault().post(5, EventBusHub.REFRESH_USERINFO);
                        EventBus.getDefault().post(true, EventBusHub.REFRESH_LF_DATA);
                        ((VipPayContract.View) ((BasePresenter) VipPayPresenter.this).mRootView).killMyself();
                    }
                } else if (10 == i) {
                    OtherAppLinkUtils.openURL(((VipPayContract.View) ((BasePresenter) VipPayPresenter.this).mRootView).getHActivity(), ((VipPayContract.View) ((BasePresenter) VipPayPresenter.this).mRootView).getHActivity(), payResultp.getPayUrl());
                } else {
                    ((VipPayContract.View) ((BasePresenter) VipPayPresenter.this).mRootView).otherPay(payResultp);
                }
            }
        }

        @Override // com.seven.movie.common.net.ResultHandleSubscriber
        public void onErrorHandlerMsg(@NotNull String str) {
            if (!StringUtils.emptyString(str).contains(ResultCode.NO_PAYMENT) || !VipPayPresenter.this.payUtils.isAgentPay(VipPayPresenter.this.paymentTypep.getPayTypes())) {
                super.onErrorHandlerMsg(str);
                return;
            }
            JumpDialog jumpDialog = new JumpDialog(((VipPayContract.View) ((BasePresenter) VipPayPresenter.this).mRootView).getHActivity(), true, false);
            jumpDialog.setContent("目前自助充值无适合渠道，\n请使用人工支付");
            jumpDialog.setLeftText("取消");
            jumpDialog.setRightText("确定");
            final int i = this.val$price;
            final int i2 = this.val$id;
            jumpDialog.onConfirmClickListener(new View.OnClickListener() { // from class: com.seven.movie.pay.mvp.presenter.-$$Lambda$VipPayPresenter$7$yxfLFC5xB5dsGIrRSPKw2JA1VPI
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    VipPayPresenter.C51847.this.lambda$onErrorHandlerMsg$0$VipPayPresenter$7(i, i2, view);
                }
            });
            jumpDialog.show();
        }

        public /* synthetic */ void lambda$onErrorHandlerMsg$0$VipPayPresenter$7(int i, int i2, View view) {
            VipPayPresenter.this.getVerificationPaymentInfo(i, i2);
        }

        @Override // com.seven.movie.common.net.ResultHandleSubscriber
        public void onSuccessMsg(String str) {
            if (StringUtils.isNotEmpty(str)) {
                ((VipPayContract.View) ((BasePresenter) VipPayPresenter.this).mRootView).showMessage(str);
            }
        }
    }

    public void aliPay(String str) {
        AlipayUtils alipayUtils = new AlipayUtils(((VipPayContract.View) this.mRootView).getHActivity());
        alipayUtils.setPayResultListener(new AlipayUtils.PayResultListener() { // from class: com.seven.movie.pay.mvp.presenter.VipPayPresenter.8
            @Override // com.seven.movie.pay.mvp.utils.AlipayUtils.PayResultListener
            public void paySuccess() {
                ((VipPayContract.View) ((BasePresenter) VipPayPresenter.this).mRootView).paySuccess();
            }

            @Override // com.seven.movie.pay.mvp.utils.AlipayUtils.PayResultListener
            public void payFiled(String str2) {
                ((VipPayContract.View) ((BasePresenter) VipPayPresenter.this).mRootView).showMessage(str2);
            }
        });
        alipayUtils.aliPayMent(str);
    }

    public void getVerificationPaymentInfo(final int i, final int i2) {
        this.mPayModelService.getPaymentTypes(composeNoLoading(), new NetModelCallback<PaymentTypep>() { // from class: com.seven.movie.pay.mvp.presenter.VipPayPresenter.9
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(PaymentTypep paymentTypep) {
                boolean z;
                if (!(paymentTypep == null || paymentTypep.getPayTypes() == null || paymentTypep.getPayTypes().size() <= 0)) {
                    for (String str : paymentTypep.getPayTypes()) {
                        if (SelectPayAdapter.AGENT.equals(str)) {
                            z = true;
                            break;
                        }
                    }
                }
                z = false;
                if (z) {
                    VipPayPresenter.this.setUserInfo(i, i2);
                } else {
                    ((VipPayContract.View) ((BasePresenter) VipPayPresenter.this).mRootView).showMessage("功能未开启,请稍后尝试");
                }
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
                ((VipPayContract.View) ((BasePresenter) VipPayPresenter.this).mRootView).showMessage("功能未开启,请稍后尝试");
            }
        }, this.payType);
    }

    public Observable<BaseRep<PayResultp>> getPayRequest(PayResultq payResultq) {
        if (this.payType.equals("2") || this.payType.equals("3")) {
            return ((VipPayContract.Model) this.mModel).getOrderInfo(payResultq);
        }
        if (this.payType.equals("1")) {
            return ((VipPayContract.Model) this.mModel).getOrderLiveInfo(payResultq);
        }
        return ((VipPayContract.Model) this.mModel).getOrderInfo(payResultq);
    }

    public void setUserInfo(int i, int i2) {
        if (SessionManager.getDefault().getAgentPayControl()) {
            jcPayOnClick(i, i2);
        } else {
            ((VipPayContract.View) this.mRootView).showMessage("功能正在维护，请稍后再试");
        }
    }

    public boolean vipPayGiveAwayDays(List<VIPInfop> list) {
        if (list != null && list.size() > 0) {
            for (int i = 0; i < list.size(); i++) {
                if (list.get(i).getVipGiveAwayDays() > 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public void setWalletPrice(int i) {
        this.vipGiveAwayDays = getWalletPrice(i);
    }

    public int getWalletPrice(int i) {
        if (this.map == null) {
            this.map = getWalletPriceMap();
        }
        if (this.map.size() > 0) {
            List<Integer> list = this.map.get(0);
            List<Integer> list2 = this.map.get(1);
            for (int size = list.size() - 1; size >= 0; size--) {
                if (i >= list.get(size).intValue()) {
                    return list2.get(size).intValue();
                }
            }
        }
        return 0;
    }

    public ArrayMap<Integer, List<Integer>> getWalletPriceMap() {
        ArrayMap<Integer, List<Integer>> arrayMap = new ArrayMap<>();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (!TextUtils.isEmpty(this.priceInterval)) {
            String[] split = this.priceInterval.split(CommonUtils.COMMA_STR);
            if (split.length > 0) {
                for (String str : split) {
                    String[] split2 = str.split(":");
                    if (split2.length >= 2) {
                        arrayList.add(Integer.valueOf(split2[0]));
                        arrayList2.add(Integer.valueOf(split2[1]));
                    }
                }
            }
        }
        if (arrayList.size() > 0) {
            arrayMap.put(0, arrayList);
            arrayMap.put(1, arrayList2);
        }
        return arrayMap;
    }

    public void jcPayOnClick(int i, int i2) {
        Bundle bundle = new Bundle();
        bundle.putInt("type", 3);
        bundle.putString(ApiConstant.SMALL_WEB.ALIAS, StringUtils.emptyString(ChannelInfoMgr.getChannelInfo().getAgentPayAppletAlias()));
        bundle.putInt(ApiConstant.PRICE, i);
        bundle.putInt(ApiConstant.GOODS_ID, i2);
        if (isWalletPay()) {
            bundle.putInt(ApiConstant.BUY_NUM, i);
        }
        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.SMALL_WEB_ACTIVITY, bundle, PermissionUtil.SMALL_PERMISSION);
    }

    public void buyResult() {
        ((VipPayContract.View) this.mRootView).showResultDialog();
        PayResultp payResultp = this.myPaymentResult;
        if (payResultp != null) {
            buyResult(StringUtils.emptyString(payResultp.getBusinessOrderId()));
        }
    }

    public void buyResult(final String str) {
        this.mTimerHandler = new TimerHandler(3, 3000L);
        this.mTimerHandler.setExecTimerListener(new TimerHandler.ExecTimerListener() { // from class: com.seven.movie.pay.mvp.presenter.VipPayPresenter.10
            @Override // com.common.use.util.TimerHandler.ExecTimerListener
            public void execInterval(int i) {
                VipPayPresenter.this.getResultInfo(str);
            }

            @Override // com.common.use.util.TimerHandler.ExecTimerListener
            public void autoFinish() {
                ((VipPayContract.View) ((BasePresenter) VipPayPresenter.this).mRootView).payFailure();
            }
        });
        this.mTimerHandler.startTime(1000);
    }

    public void getResultInfo(String str) {
        ((VipPayContract.Model) this.mModel).getPaymentResultInfo(str).compose(compose(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber<PaymentResultp>(this.mApplication) { // from class: com.seven.movie.pay.mvp.presenter.VipPayPresenter.11
            public void onSuccessHandler(PaymentResultp paymentResultp) throws Exception {
                if (paymentResultp == null) {
                    return;
                }
                if (paymentResultp.isSuc() || paymentResultp.isFail()) {
                    if (VipPayPresenter.this.mTimerHandler != null) {
                        VipPayPresenter.this.mTimerHandler.cancelTime();
                    }
                    if (paymentResultp.isSuc()) {
                        if (VipPayPresenter.this.isLive()) {
                            VipPayPresenter.this.mLiveBizService.updateLiveBalance();
                        }
                        ((VipPayContract.View) ((BasePresenter) VipPayPresenter.this).mRootView).paySuccess();
                        return;
                    }
                    ((VipPayContract.View) ((BasePresenter) VipPayPresenter.this).mRootView).payFailure();
                }
            }
        });
    }

    public void getCoin(final Payp payp, final int i, final int i2) {
        ((VipPayContract.Model) this.mModel).getCoin(Integer.valueOf(i * 100)).compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber<Coinp>(this.mApplication) { // from class: com.seven.movie.pay.mvp.presenter.VipPayPresenter.12
            public void onSuccessHandler(Coinp coinp) throws Exception {
                PaymentDialog paymentDialog = new PaymentDialog(((VipPayContract.View) ((BasePresenter) VipPayPresenter.this).mRootView).getHActivity());
                paymentDialog.show();
                paymentDialog.setSubTitle(TextStyleUtils.setVipStyleText(((VipPayContract.View) ((BasePresenter) VipPayPresenter.this).mRootView).getHActivity(), "此笔定额支付为" + coinp.getRealAmount() + "元", coinp.getRealAmount(), C5080R.C5083color.text_red));
                paymentDialog.setContent(TextStyleUtils.setVipStyleText(((VipPayContract.View) ((BasePresenter) VipPayPresenter.this).mRootView).getHActivity(), "已将商品变更为" + coinp.getCoin() + "芝麻币", coinp.getCoin() + "芝麻币", C5080R.C5083color.text_red));
                paymentDialog.setOnRightLisentener(new View.OnClickListener() { // from class: com.seven.movie.pay.mvp.presenter.VipPayPresenter.12.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        C517712 r5 = C517712.this;
                        VipPayPresenter vipPayPresenter = VipPayPresenter.this;
                        int typeInt = payp.getTypeInt();
                        C517712 r1 = C517712.this;
                        vipPayPresenter.getPayNoQuotaResultInfo(typeInt, i, i2, true);
                    }
                });
            }
        });
    }

    public boolean isVip() {
        return this.type == 1;
    }

    public boolean isInvatationCode() {
        return this.type == 2;
    }

    public boolean isLive() {
        return this.type == 3;
    }

    public boolean isWalletPay() {
        return this.type == 4;
    }

    public boolean isLouFengPay() {
        return this.type == 5;
    }

    public void setDedicatedService() {
        this.mDedicatedServiceBizService.openDedicatedService(((VipPayContract.View) this.mRootView).getHActivity(), 3);
    }

    @Subscriber(tag = EventBusHub.REFRESH_USERINFO)
    public void refreshData(int i) {
        if (i == 3) {
            if (SessionManager.getDefault().isPromotion() && isVip()) {
                this.type = 2;
            }
            initData();
        }
    }

    @Subscriber(tag = EventBusHub.RED.BUY_VIP)
    public void isShowVIPRed(boolean z) {
        ((VipPayContract.View) this.mRootView).showRed(((BadgeManager) Singleton.getSingleton(BadgeManager.class)).countByGroup(300).getCount() > 0);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void onDestroy() {
        super.onDestroy();
        TimerHandler timerHandler = this.mTimerHandler;
        if (timerHandler != null) {
            timerHandler.cancelTime();
        }
    }

    @Subscriber(tag = EventBusHub.REFRESH_VIP_BUY_DATA)
    public void refreshVipBuyData(boolean z) {
        initData();
    }
}

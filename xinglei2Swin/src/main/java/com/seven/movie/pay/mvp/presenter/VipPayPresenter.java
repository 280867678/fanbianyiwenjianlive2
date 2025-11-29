package com.seven.movie.pay.mvp.presenter;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.ArrayMap;
import com.common.use.util.StringUtils;
import com.common.use.util.TimerHandler;
import com.jess.arms.di.scope.FragmentScope;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.BasePresenter;
import com.jess.arms.utils.PermissionUtil;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.common.utils.ChatUitls;
import com.seven.movie.commondata.redpoint.BadgeManager;
import com.seven.movie.commonres.utils.TextStyleUtils;
import com.seven.movie.commonres.widget.dialog.PaymentDialog;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.core.RouterHub.DialogComponent;
import com.seven.movie.commonsdk.core.RouterHub.LiveComponent;
import com.seven.movie.commonsdk.core.RouterHub.PayComponent;
import com.seven.movie.commonsdk.utils.Singleton;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.api.ApiConstant.SMALL_WEB;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.ModelService;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.live.service.LiveBizService;
import com.seven.movie.commonservice.pay.bean.rep.LouFengInfop;
import com.seven.movie.commonservice.pay.bean.rep.PayResultp;
import com.seven.movie.commonservice.pay.bean.rep.Payp;
import com.seven.movie.commonservice.pay.bean.rep.VIPInfop;
import com.seven.movie.commonservice.pay.bean.rep.WalletPayp;
import com.seven.movie.commonservice.pay.bean.req.PayResultq;
import com.seven.movie.commonservice.pay.service.PayModelService;
import com.seven.movie.commonservice.systemsetting.bean.ChannelInfop;
import com.seven.movie.commonservice.user.bean.PaymentTypep;
import com.seven.movie.commonservice.user.service.DedicatedServiceBizService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.pay.R;
import com.seven.movie.pay.mvp.contract.VipPayContract.Model;
import com.seven.movie.pay.mvp.contract.VipPayContract.View;
import com.seven.movie.pay.mvp.model.entity.rep.WalletPayNewp;
import com.seven.movie.pay.mvp.utils.AlipayUtils;
import com.seven.movie.pay.mvp.utils.PayUtils;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import org.simple.eventbus.Subscriber;

@FragmentScope
public class VipPayPresenter extends HLWBasePresenter<Model, View> {
    private LouFengInfop louFengInfop;
    DedicatedServiceBizService mDedicatedServiceBizService = ((DedicatedServiceBizService) ARouterUtils.convertServiceForUri(RouterHub.USER_SDEDICATED_SERVICE_MODEL_SERVICEIMPL));
    private LiveBizService mLiveBizService = ((LiveBizService) ARouterUtils.convertServiceForUri(LiveComponent.LIVE_BIZ_SERVICE));
    PayModelService mPayModelService;
    private PopupWindowService mPopupWindowService = ((PopupWindowService) ARouterUtils.convertServiceForUri(DialogComponent.POPUP_WINDOW_SERVICE));
    private TimerHandler mTimerHandler;
    private ArrayMap<Integer, List<Integer>> map;
    private PayResultp myPaymentResult;
    private String payType = "2";
    private PayUtils payUtils;
    private PaymentTypep paymentTypep;
    private String priceInterval = "";
    private long startBuyResultTimer = null;
    private int type;
    private int vipGiveAwayDays;
    private WalletPayp walletPayp;

    @Inject
    public VipPayPresenter(Model model, View view) {
        super(model, view);
    }

    public void init(Bundle bundle) {
        super.init(bundle);
        ((View) this.mRootView).showRed(((BadgeManager) Singleton.getSingleton(BadgeManager.class)).countByGroup(300).getCount() > 0);
        this.payUtils = new PayUtils(((View) this.mRootView).getHActivity());
        this.mPayModelService = (PayModelService) ARouterUtils.convertServiceForUri(PayComponent.PAY_MODEL_SERVICE);
        ModelService modelService = this.mPayModelService;
        if (modelService != null) {
            IRepositoryManager iRepositoryManager = this.mRepositoryManager;
            if (iRepositoryManager != null) {
                modelService.initModelService(iRepositoryManager);
            }
        }
        if (bundle != null) {
            this.type = bundle.getInt("type");
            this.louFengInfop = (LouFengInfop) bundle.getParcelable(ApiConstant.DATA);
        }
        initData();
    }

    public void initData() {
        String str = "2";
        if (isInvatationCode()) {
            this.payType = str;
            ((View) this.mRootView).setGoodsInit();
        } else if (isVip()) {
            this.payType = str;
            ((View) this.mRootView).setVIPInit();
        } else if (isLive()) {
            this.payType = "1";
            ((View) this.mRootView).setLiveInit();
        } else if (isWalletPay()) {
            this.payType = "3";
            ((View) this.mRootView).setWalletPayInit();
        } else if (isLouFengPay()) {
            this.payType = "4";
            ((View) this.mRootView).setLoufengPayInit(this.louFengInfop);
            setLoufengInfo(this.louFengInfop);
        }
    }

    public void setLoufengInfo(LouFengInfop louFengInfop) {
        getPaymentTypes(louFengInfop.getRealPrice());
        ((View) this.mRootView).setDefualtPrice(louFengInfop.getRealPrice(), 0, false, false);
        ((View) this.mRootView).setLoufengInfo(louFengInfop);
    }

    public void queryAgentGoodsList() {
        ((Model) this.mModel).queryAgentGoodsList().compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new VipPayPresenter$1(this, this.mApplication));
    }

    public void getPaymentTypes(int i) {
        this.mPayModelService.getPaymentTypes(composeHasLoading(this.mRootView), new VipPayPresenter$2(this, i), this.payType);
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
            if (((Payp) list.get(i)).isSelect()) {
                return true;
            }
        }
        return false;
    }

    public void getVIPInfo() {
        ((Model) this.mModel).getVIPInfo().compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new VipPayPresenter$3(this, this.mApplication));
    }

    public void queryLivePayList() {
        ((Model) this.mModel).queryLivePayList().compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new VipPayPresenter$4(this, this.mApplication));
    }

    public void queryWalletGoodsList() {
        ((Model) this.mModel).queryWalletGoodsList().compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new VipPayPresenter$5(this, this.mApplication));
    }

    public void handleWalletGoodsList(WalletPayp walletPayp, PaymentTypep paymentTypep) {
        if (!(walletPayp == null || walletPayp.isHasFirstPay() || walletPayp.getFirstMinLimit() <= 0)) {
            ((View) this.mRootView).setMinMoney(walletPayp.getFirstMinLimit());
        }
        walletPayp = this.payUtils.handleWalletPayData(walletPayp, paymentTypep);
        if (walletPayp == null || walletPayp.size() <= 0) {
            ((View) this.mRootView).setWalletPayList(new ArrayList());
            ((View) this.mRootView).setDefualtPrice(0, 0, false, false);
            ((View) this.mRootView).setPayMentData(new ArrayList());
            ((View) this.mRootView).setPayMentData(getPayment(0));
            ((View) this.mRootView).setEnableBtn(isSelectPayment(getPayment(0)));
            return;
        }
        WalletPayNewp walletPayNewp = (WalletPayNewp) walletPayp.get(0);
        ((View) this.mRootView).setDefualtId(walletPayNewp.getGoodsId(), 0);
        ((View) this.mRootView).setWalletPayList(walletPayp);
        ((View) this.mRootView).setDefualtPrice(walletPayNewp.getPrices().intValue(), walletPayNewp.getGiftCounts(), walletPayNewp.isHasFirstPay(), walletPayNewp.isMoney());
        ((View) this.mRootView).setPayMentData(getPayment(walletPayNewp.getPrices().intValue()));
        ((View) this.mRootView).setEnableBtn(isSelectPayment(getPayment(walletPayNewp.getPrices().intValue())));
    }

    public void getPayResultInfo(Payp payp, int i, int i2, String str) {
        BasePresenter basePresenter = this;
        Payp payp2 = payp;
        int i3 = i;
        int i4 = i2;
        if (payp2 != null && StringUtils.emptyString(payp.getType()).contains("_")) {
            int intValue = basePresenter.payUtils.getQuotaMoney(basePresenter.paymentTypep.getPayChannels(), payp.getType(), (double) i3).intValue();
            int i5 = intValue - i3;
            if (i5 == 0) {
                getPayNoQuotaResultInfo(payp.getTypeInt(), intValue, i4, true);
            } else if (StringUtils.emptyString(str).contains("芝麻币")) {
                getCoin(payp2, intValue, i4);
            } else {
                Dialog paymentDialog = new PaymentDialog(((View) basePresenter.mRootView).getHActivity());
                paymentDialog.show();
                String str2 = "";
                StringBuilder stringBuilder;
                if (isWalletPay()) {
                    Context hActivity = ((View) basePresenter.mRootView).getHActivity();
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("此笔定额支付为");
                    stringBuilder2.append(intValue);
                    stringBuilder2.append("元，您的付款金额将全数转入您的钱包。");
                    String stringBuilder3 = stringBuilder2.toString();
                    stringBuilder = new StringBuilder();
                    stringBuilder.append(intValue);
                    stringBuilder.append(str2);
                    paymentDialog.setSubTitle(TextStyleUtils.setVipStyleText(hActivity, stringBuilder3, stringBuilder.toString(), R.color.text_red));
                    paymentDialog.showContent(false);
                } else {
                    paymentDialog.showContent(true);
                    Context hActivity2 = ((View) basePresenter.mRootView).getHActivity();
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("此笔定额支付：");
                    stringBuilder.append(intValue);
                    stringBuilder.append("元");
                    String stringBuilder4 = stringBuilder.toString();
                    StringBuilder stringBuilder5 = new StringBuilder();
                    stringBuilder5.append(intValue);
                    stringBuilder5.append(str2);
                    paymentDialog.setSubTitle(TextStyleUtils.setVipStyleText(hActivity2, stringBuilder4, stringBuilder5.toString(), R.color.text_red));
                    Context hActivity3 = ((View) basePresenter.mRootView).getHActivity();
                    StringBuilder stringBuilder6 = new StringBuilder();
                    stringBuilder6.append("您购买的");
                    stringBuilder6.append(str);
                    stringBuilder6.append("为");
                    stringBuilder6.append(i3);
                    stringBuilder6.append("元，充值到账后剩余");
                    stringBuilder6.append(i5);
                    stringBuilder6.append("元将转入您的钱包。");
                    String stringBuilder7 = stringBuilder6.toString();
                    stringBuilder6 = new StringBuilder();
                    stringBuilder6.append(i3);
                    stringBuilder6.append(str2);
                    String stringBuilder8 = stringBuilder6.toString();
                    StringBuilder stringBuilder9 = new StringBuilder();
                    stringBuilder9.append(i5);
                    stringBuilder9.append(str2);
                    paymentDialog.setContent(TextStyleUtils.setVipContentStyleText(hActivity3, stringBuilder7, str, stringBuilder8, stringBuilder9.toString(), R.color.text_red));
                }
                paymentDialog.setOnRightLisentener(new VipPayPresenter$6(basePresenter, payp2, intValue, i4));
            }
        } else if (payp2 == null || payp.getTypeInt() != 10 || ChatUitls.setPaymentToPt(basePresenter.mPopupWindowService)) {
            getPayNoQuotaResultInfo(payp.getTypeInt(), i3, i4, false);
        }
    }

    public void getPayNoQuotaResultInfo(int i, int i2, int i3, boolean z) {
        if (i == 0) {
            ((View) this.mRootView).showMessage("暂无支付方式");
            return;
        }
        if (i == 1) {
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
                payResultq.setGoodsId(true);
            }
            getPayRequest(payResultq).compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new VipPayPresenter$7(this, this.mApplication, i2, i, i3));
        }
    }

    public void aliPay(String str) {
        AlipayUtils alipayUtils = new AlipayUtils(((View) this.mRootView).getHActivity());
        alipayUtils.setPayResultListener(new VipPayPresenter$8(this));
        alipayUtils.aliPayMent(str);
    }

    public void getVerificationPaymentInfo(int i, int i2) {
        this.mPayModelService.getPaymentTypes(composeNoLoading(), new VipPayPresenter$9(this, i, i2), this.payType);
    }

    public Observable<BaseRep<PayResultp>> getPayRequest(PayResultq payResultq) {
        if (!this.payType.equals("2")) {
            if (!this.payType.equals("3")) {
                if (this.payType.equals("1")) {
                    return ((Model) this.mModel).getOrderLiveInfo(payResultq);
                }
                return ((Model) this.mModel).getOrderInfo(payResultq);
            }
        }
        return ((Model) this.mModel).getOrderInfo(payResultq);
    }

    public void setUserInfo(int i, int i2) {
        if (SessionManager.getDefault().getAgentPayControl()) {
            jcPayOnClick(i, i2);
        } else {
            ((View) this.mRootView).showMessage("功能正在维护，请稍后再试");
        }
    }

    public boolean vipPayGiveAwayDays(List<VIPInfop> list) {
        if (list != null && list.size() > 0) {
            for (int i = 0; i < list.size(); i++) {
                if (((VIPInfop) list.get(i)).getVipGiveAwayDays() > 0) {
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
            List list = (List) this.map.get(Integer.valueOf(0));
            List list2 = (List) this.map.get(Integer.valueOf(1));
            for (int size = list.size() - 1; size >= 0; size--) {
                if (i >= ((Integer) list.get(size)).intValue()) {
                    return ((Integer) list2.get(size)).intValue();
                }
            }
        }
        return 0;
    }

    public ArrayMap<Integer, List<Integer>> getWalletPriceMap() {
        ArrayMap<Integer, List<Integer>> arrayMap = new ArrayMap();
        List arrayList = new ArrayList();
        List arrayList2 = new ArrayList();
        if (!TextUtils.isEmpty(this.priceInterval)) {
            String[] split = this.priceInterval.split(",");
            if (split.length > 0) {
                for (String split2 : split) {
                    String[] split3 = split2.split(":");
                    if (split3.length >= 2) {
                        arrayList.add(Integer.valueOf(split3[0]));
                        arrayList2.add(Integer.valueOf(split3[1]));
                    }
                }
            }
        }
        if (arrayList.size() > 0) {
            arrayMap.put(Integer.valueOf(0), arrayList);
            arrayMap.put(Integer.valueOf(1), arrayList2);
        }
        return arrayMap;
    }

    public void jcPayOnClick(int i, int i2) {
        Bundle bundle = new Bundle();
        bundle.putInt("type", 3);
        bundle.putString(SMALL_WEB.ALIAS, StringUtils.emptyString(ChannelInfoMgr.getChannelInfo().getAgentPayAppletAlias()));
        bundle.putInt(ApiConstant.PRICE, i);
        bundle.putInt(ApiConstant.GOODS_ID, i2);
        if (isWalletPay() != 0) {
            bundle.putInt(ApiConstant.BUY_NUM, i);
        }
        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.SMALL_WEB_ACTIVITY, bundle, PermissionUtil.SMALL_PERMISSION);
    }

    public void buyResult() {
        ((View) this.mRootView).showResultDialog();
        PayResultp payResultp = this.myPaymentResult;
        if (payResultp != null) {
            buyResult(StringUtils.emptyString(payResultp.getBusinessOrderId()));
        }
    }

    public void buyResult(String str) {
        this.mTimerHandler = new TimerHandler(3, 3000);
        this.mTimerHandler.setExecTimerListener(new VipPayPresenter$10(this, str));
        this.mTimerHandler.startTime(1000);
    }

    public void getResultInfo(String str) {
        ((Model) this.mModel).getPaymentResultInfo(str).compose(compose(this.mApplication, this.mRootView)).subscribe(new VipPayPresenter$11(this, this.mApplication));
    }

    public void getCoin(Payp payp, int i, int i2) {
        ((Model) this.mModel).getCoin(Integer.valueOf(i * 100)).compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new VipPayPresenter$12(this, this.mApplication, payp, i, i2));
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
        this.mDedicatedServiceBizService.openDedicatedService(((View) this.mRootView).getHActivity(), 3);
    }

    @Subscriber(tag = "refresh_userInfo")
    public void refreshData(int i) {
        if (i == 3) {
            if (!(SessionManager.getDefault().isPromotion() == 0 || isVip() == 0)) {
                this.type = 2;
            }
            initData();
        }
    }

    @Subscriber(tag = "buy_vip")
    public void isShowVIPRed(boolean z) {
        ((View) this.mRootView).showRed(((BadgeManager) Singleton.getSingleton(BadgeManager.class)).countByGroup(300).getCount() > 0);
    }

    public void onDestroy() {
        super.onDestroy();
        TimerHandler timerHandler = this.mTimerHandler;
        if (timerHandler != null) {
            timerHandler.cancelTime();
        }
    }

    @Subscriber(tag = "refresh_vip_buy_data")
    public void refreshVipBuyData(boolean z) {
        initData();
    }
}

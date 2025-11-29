package com.seven.movie.pay.mvp.presenter;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.common.use.util.StringUtils;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.BasePresenter;
import com.jess.arms.p047di.scope.ActivityScope;
import com.jess.arms.utils.PermissionUtil;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.common.utils.ChatUitls;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.pay.bean.rep.PayResultp;
import com.seven.movie.commonservice.pay.bean.rep.PaymentResultp;
import com.seven.movie.commonservice.pay.bean.rep.Payp;
import com.seven.movie.commonservice.pay.bean.rep.VIPInfop;
import com.seven.movie.commonservice.pay.bean.req.PayResultq;
import com.seven.movie.commonservice.pay.service.PayModelService;
import com.seven.movie.commonservice.user.bean.PaymentTypep;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.commonservice.utils.MoneyUtils;
import com.seven.movie.pay.mvp.contract.SelectPayContract;
import com.seven.movie.pay.mvp.p097ui.activity.SelectPayActivity;
import com.seven.movie.pay.mvp.p097ui.adapter.SelectPayAdapter;
import com.seven.movie.pay.mvp.utils.PayUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import javax.inject.Inject;
import org.simple.eventbus.Subscriber;

@ActivityScope
/* loaded from: classes.dex */
public class SelectPayPresenter extends HLWBasePresenter<SelectPayContract.Model, SelectPayContract.View> {
    public static String CHARGE_LIVE = "1";
    public static String CHARGE_VIP = "2";
    private Timer buyResultTimer;
    private VIPInfop mVIPInfop;
    private PayResultp myPaymentTypep;
    List<String> timeInfos;
    String[] strAry = ((SelectPayContract.View) this.mRootView).getHActivity().getResources().getStringArray(C4053R.array.charge_sub_title);
    private long startBuyResultTimer = 0;
    PayModelService mPayModelService = (PayModelService) ARouterUtils.convertServiceForUri(RouterHub.PayComponent.PAY_MODEL_SERVICE);

    public int getResId() {
        return 0;
    }

    @Inject
    public SelectPayPresenter(SelectPayContract.Model model, SelectPayContract.View view) {
        super(model, view);
        String[] strArr = this.strAry;
        this.timeInfos = Arrays.asList(strArr[1], strArr[2], strArr[3]);
    }

    public static void startActivity(Context context) {
        context.startActivity(new Intent(context, SelectPayActivity.class));
    }

    public static void startActivity(Context context, Bundle bundle) {
        Intent intent = new Intent(context, SelectPayActivity.class);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Intent intent) {
        IRepositoryManager iRepositoryManager;
        super.init(intent);
        PayModelService payModelService = this.mPayModelService;
        if (!(payModelService == null || (iRepositoryManager = this.mRepositoryManager) == null)) {
            payModelService.initModelService(iRepositoryManager);
        }
        this.mVIPInfop = (VIPInfop) intent.getParcelableExtra(ApiConstant.DATA);
        if (this.mVIPInfop != null) {
            ((SelectPayContract.View) this.mRootView).setPrice("¥" + MoneyUtils.getRealMoney(this.mVIPInfop.getBuyPrice()));
            ((SelectPayContract.View) this.mRootView).setName(this.mVIPInfop.getName());
        }
        getPaymentInfo();
    }

    public void getPaymentInfo() {
        this.mPayModelService.getPaymentTypes(composeNoLoading(), new NetModelCallback<PaymentTypep>() { // from class: com.seven.movie.pay.mvp.presenter.SelectPayPresenter.1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(PaymentTypep paymentTypep) {
                if (paymentTypep == null || paymentTypep.getPayTypes() == null || paymentTypep.getPayTypes().size() <= 0) {
                    ((SelectPayContract.View) ((BasePresenter) SelectPayPresenter.this).mRootView).showNewEmptyView();
                    return;
                }
                ((SelectPayContract.View) ((BasePresenter) SelectPayPresenter.this).mRootView).setData(paymentTypep.getPayTypes());
                ((SelectPayContract.View) ((BasePresenter) SelectPayPresenter.this).mRootView).showData();
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
                ((SelectPayContract.View) ((BasePresenter) SelectPayPresenter.this).mRootView).showNewErrorView();
            }
        }, this.mVIPInfop.getPayType());
    }

    public void getPayResultInfo(final int i) {
        if (i == 4 && this.mVIPInfop != null && SessionManager.getDefault().getSessionUser().getCurrentMoney() < this.mVIPInfop.getBuyPrice()) {
            ((SelectPayContract.View) this.mRootView).showMessage("钱包余额不足");
        } else if (i == 1) {
            ((SelectPayContract.View) this.mRootView).agentPay(this.mVIPInfop.getBuyPrice(), this.mVIPInfop.getId());
        } else {
            PayResultq payResultq = new PayResultq();
            VIPInfop vIPInfop = this.mVIPInfop;
            if (vIPInfop != null) {
                payResultq.setGoodsId(vIPInfop.getId());
                payResultq.setPayWay(i);
            }
            if (CHARGE_LIVE.equals(this.mVIPInfop.getPayType())) {
                ((SelectPayContract.Model) this.mModel).getOrderLiveInfo(payResultq).compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber<PayResultp>(this.mApplication) { // from class: com.seven.movie.pay.mvp.presenter.SelectPayPresenter.2
                    public void onSuccessHandler(PayResultp payResultp) throws Exception {
                        SelectPayPresenter.this.myPaymentTypep = payResultp;
                        if (i == 4) {
                            ((SelectPayContract.View) ((BasePresenter) SelectPayPresenter.this).mRootView).balancePay(SelectPayPresenter.this.mVIPInfop);
                        } else if (payResultp != null) {
                            if (SelectPayPresenter.this.mVIPInfop != null) {
                                payResultp.setPrice(SelectPayPresenter.this.mVIPInfop.getBuyPrice());
                            }
                            payResultp.setType(i);
                            payResultp.setPayType(SelectPayPresenter.CHARGE_LIVE);
                            ((SelectPayContract.View) ((BasePresenter) SelectPayPresenter.this).mRootView).otherPay(payResultp);
                        }
                    }
                });
            } else {
                ((SelectPayContract.Model) this.mModel).getOrderInfo(payResultq).compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber<PayResultp>(this.mApplication) { // from class: com.seven.movie.pay.mvp.presenter.SelectPayPresenter.3
                    public void onSuccessHandler(PayResultp payResultp) throws Exception {
                        SelectPayPresenter.this.myPaymentTypep = payResultp;
                        if (i == 4) {
                            ((SelectPayContract.View) ((BasePresenter) SelectPayPresenter.this).mRootView).balancePay(SelectPayPresenter.this.mVIPInfop);
                        } else if (payResultp != null) {
                            if (SelectPayPresenter.this.mVIPInfop != null) {
                                payResultp.setPrice(SelectPayPresenter.this.mVIPInfop.getBuyPrice());
                            }
                            payResultp.setType(i);
                            payResultp.setPayType(SelectPayPresenter.CHARGE_VIP);
                            ((SelectPayContract.View) ((BasePresenter) SelectPayPresenter.this).mRootView).otherPay(payResultp);
                        }
                    }
                });
            }
        }
    }

    public void getResultInfo(String str) {
        ((SelectPayContract.Model) this.mModel).getPaymentResultInfo(str).compose(compose(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber<PaymentResultp>(this.mApplication) { // from class: com.seven.movie.pay.mvp.presenter.SelectPayPresenter.4
            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerMsg(String str2) {
            }

            public void onSuccessHandler(PaymentResultp paymentResultp) throws Exception {
                if (paymentResultp == null) {
                    return;
                }
                if (paymentResultp.isSuc() || paymentResultp.isFail()) {
                    if (SelectPayPresenter.this.buyResultTimer != null) {
                        SelectPayPresenter.this.buyResultTimer.cancel();
                    }
                    if (paymentResultp.isSuc()) {
                        ((SelectPayContract.View) ((BasePresenter) SelectPayPresenter.this).mRootView).paySuccess();
                    } else {
                        ((SelectPayContract.View) ((BasePresenter) SelectPayPresenter.this).mRootView).payFailure();
                    }
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str2) {
                super.onErrorHandlerCode(str2);
            }
        });
    }

    public void buyResult(final String str) {
        Timer timer = this.buyResultTimer;
        if (timer != null) {
            timer.cancel();
            this.buyResultTimer = null;
        }
        this.buyResultTimer = new Timer();
        this.startBuyResultTimer = System.currentTimeMillis();
        this.buyResultTimer.schedule(new TimerTask() { // from class: com.seven.movie.pay.mvp.presenter.SelectPayPresenter.5
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                if (System.currentTimeMillis() - SelectPayPresenter.this.startBuyResultTimer <= 10000) {
                    SelectPayPresenter.this.getResultInfo(str);
                    return;
                }
                SelectPayPresenter.this.buyResultTimer.cancel();
                ((SelectPayContract.View) ((BasePresenter) SelectPayPresenter.this).mRootView).payFailure();
            }
        }, 1000L, 3000L);
    }

    public List<Payp> setPaymentInfo(List<Payp> list, int i) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (i2 == i) {
                list.get(i2).setSelect(true);
            } else {
                list.get(i2).setSelect(false);
            }
            arrayList.add(list.get(i2));
        }
        return arrayList;
    }

    public void setSelected(boolean z) {
        if (z) {
            ((SelectPayContract.View) this.mRootView).setSelectBtn();
        } else {
            ((SelectPayContract.View) this.mRootView).setNormalBtn();
        }
    }

    public List<Payp> setPaymentData(Activity activity, List<String> list) {
        ArrayList arrayList = new ArrayList();
        PayUtils payUtils = new PayUtils(activity);
        boolean z = false;
        for (int i = 0; i < list.size(); i++) {
            Payp pay = payUtils.getPay(list.get(i));
            if (pay != null) {
                if (list.get(i).equals(this.mVIPInfop.getDefaultDepositWay())) {
                    pay.setSelect(true);
                    z = true;
                }
                arrayList.add(pay);
            }
        }
        if (!z) {
            ((Payp) arrayList.get(0)).setSelect(true);
        }
        return arrayList;
    }

    public int getSelectedPayment(List<Payp> list) {
        if (list != null && list.size() > 0) {
            for (int i = 0; i < list.size(); i++) {
                if (list.get(i).isSelect()) {
                    return list.get(i).getTypeInt();
                }
            }
        }
        return 0;
    }

    public String getDesInfo() {
        return this.timeInfos.get(getPosition(this.mVIPInfop.getName()));
    }

    public int getPosition(String str) {
        if (str.equals("月卡")) {
            return 0;
        }
        if (str.equals("半年卡")) {
            return 1;
        }
        return str.equals("年卡") ? 2 : 0;
    }

    public void setServiceChat(Activity activity, String str) {
        ChatUitls.setServiceChat(2);
    }

    @Subscriber(tag = EventBusHub.CLOSE_SELECT_PAY)
    public void closeActivity(boolean z) {
        ((SelectPayContract.View) this.mRootView).killMyself();
    }

    public void buyResult() {
        ((SelectPayContract.View) this.mRootView).showResultDialog();
        buyResult(StringUtils.emptyString(this.myPaymentTypep.getBusinessOrderId()));
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void onDestroy() {
        super.onDestroy();
        Timer timer = this.buyResultTimer;
        if (timer != null) {
            timer.cancel();
            this.buyResultTimer = null;
        }
    }

    public void getVerificationPaymentInfo(final int i, final int i2) {
        this.mPayModelService.getPaymentTypes(composeNoLoading(), new NetModelCallback<PaymentTypep>() { // from class: com.seven.movie.pay.mvp.presenter.SelectPayPresenter.6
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
                    SelectPayPresenter.this.setUserInfo(SessionManager.getDefault().getSessionUser(), i, i2);
                } else {
                    ((SelectPayContract.View) ((BasePresenter) SelectPayPresenter.this).mRootView).showMessage("功能未开启,请稍后尝试");
                }
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
                ((SelectPayContract.View) ((BasePresenter) SelectPayPresenter.this).mRootView).showMessage("功能未开启,请稍后尝试");
            }
        }, this.mVIPInfop.getPayType());
    }

    public void setUserInfo(SessionUser sessionUser, int i, int i2) {
        if (!sessionUser.isLogin()) {
            StartActivityUtils.login();
        } else if (SessionManager.getDefault().getAgentPayControl()) {
            jcPayOnClick(i, i2);
        } else {
            ((SelectPayContract.View) this.mRootView).showMessage("功能正在维护，请稍后再试");
        }
    }

    public void jcPayOnClick(int i, int i2) {
        Bundle bundle = new Bundle();
        bundle.putInt("type", 3);
        bundle.putString(ApiConstant.SMALL_WEB.ALIAS, StringUtils.emptyString(ChannelInfoMgr.getChannelInfo().getAgentPayAppletAlias()));
        bundle.putInt(ApiConstant.PRICE, i);
        bundle.putInt(ApiConstant.GOODS_ID, i2);
        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.SMALL_WEB_ACTIVITY, bundle, PermissionUtil.SMALL_PERMISSION);
    }

    public int getBuyType() {
        VIPInfop vIPInfop = this.mVIPInfop;
        if (vIPInfop != null) {
            return vIPInfop.getType();
        }
        return 0;
    }
}

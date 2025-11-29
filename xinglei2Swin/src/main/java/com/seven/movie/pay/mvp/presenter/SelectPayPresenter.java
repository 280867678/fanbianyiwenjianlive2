package com.seven.movie.pay.mvp.presenter;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.common.use.util.StringUtils;
import com.jess.arms.di.scope.ActivityScope;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.utils.PermissionUtil;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.common.utils.ChatUitls;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.R$array;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.core.RouterHub.PayComponent;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.api.ApiConstant.SMALL_WEB;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.ModelService;
import com.seven.movie.commonservice.pay.bean.rep.PayResultp;
import com.seven.movie.commonservice.pay.bean.rep.Payp;
import com.seven.movie.commonservice.pay.bean.rep.VIPInfop;
import com.seven.movie.commonservice.pay.bean.req.PayResultq;
import com.seven.movie.commonservice.pay.service.PayModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.commonservice.utils.MoneyUtils;
import com.seven.movie.pay.mvp.contract.SelectPayContract.Model;
import com.seven.movie.pay.mvp.contract.SelectPayContract.View;
import com.seven.movie.pay.mvp.ui.activity.SelectPayActivity;
import com.seven.movie.pay.mvp.utils.PayUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Timer;
import javax.inject.Inject;
import org.simple.eventbus.Subscriber;

@ActivityScope
public class SelectPayPresenter extends HLWBasePresenter<Model, View> {
    public static String CHARGE_LIVE = "1";
    public static String CHARGE_VIP = "2";
    private Timer buyResultTimer;
    PayModelService mPayModelService;
    private VIPInfop mVIPInfop;
    private PayResultp myPaymentTypep;
    private long startBuyResultTimer;
    String[] strAry = ((View) this.mRootView).getHActivity().getResources().getStringArray(R$array.charge_sub_title);
    List<String> timeInfos;

    public int getResId() {
        return 0;
    }

    @Inject
    public SelectPayPresenter(Model model, View view) {
        super(model, view);
        view = new String[3];
        String[] strArr = this.strAry;
        view[0] = strArr[1];
        view[1] = strArr[2];
        view[2] = strArr[3];
        this.timeInfos = Arrays.asList(view);
        this.startBuyResultTimer = null;
        this.mPayModelService = (PayModelService) ARouterUtils.convertServiceForUri(PayComponent.PAY_MODEL_SERVICE);
    }

    public static void startActivity(Context context) {
        context.startActivity(new Intent(context, SelectPayActivity.class));
    }

    public static void startActivity(Context context, Bundle bundle) {
        Intent intent = new Intent(context, SelectPayActivity.class);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    public void init(Intent intent) {
        super.init(intent);
        ModelService modelService = this.mPayModelService;
        if (modelService != null) {
            IRepositoryManager iRepositoryManager = this.mRepositoryManager;
            if (iRepositoryManager != null) {
                modelService.initModelService(iRepositoryManager);
            }
        }
        this.mVIPInfop = (VIPInfop) intent.getParcelableExtra(ApiConstant.DATA);
        if (this.mVIPInfop != null) {
            View view = (View) this.mRootView;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("¥");
            stringBuilder.append(MoneyUtils.getRealMoney(this.mVIPInfop.getBuyPrice()));
            view.setPrice(stringBuilder.toString());
            ((View) this.mRootView).setName(this.mVIPInfop.getName());
        }
        getPaymentInfo();
    }

    public void getPaymentInfo() {
        this.mPayModelService.getPaymentTypes(composeNoLoading(), new SelectPayPresenter$1(this), this.mVIPInfop.getPayType());
    }

    public void getPayResultInfo(int i) {
        if (i != 4 || this.mVIPInfop == null || SessionManager.getDefault().getSessionUser().getCurrentMoney() >= ((double) this.mVIPInfop.getBuyPrice())) {
            if (i == 1) {
                ((View) this.mRootView).agentPay(this.mVIPInfop.getBuyPrice(), this.mVIPInfop.getId());
            } else {
                PayResultq payResultq = new PayResultq();
                VIPInfop vIPInfop = this.mVIPInfop;
                if (vIPInfop != null) {
                    payResultq.setGoodsId(vIPInfop.getId());
                    payResultq.setPayWay(i);
                }
                if (CHARGE_LIVE.equals(this.mVIPInfop.getPayType())) {
                    ((Model) this.mModel).getOrderLiveInfo(payResultq).compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new SelectPayPresenter$2(this, this.mApplication, i));
                    return;
                }
                ((Model) this.mModel).getOrderInfo(payResultq).compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new SelectPayPresenter$3(this, this.mApplication, i));
            }
            return;
        }
        ((View) this.mRootView).showMessage("钱包余额不足");
    }

    public void getResultInfo(String str) {
        ((Model) this.mModel).getPaymentResultInfo(str).compose(compose(this.mApplication, this.mRootView)).subscribe(new SelectPayPresenter$4(this, this.mApplication));
    }

    public void buyResult(String str) {
        Timer timer = this.buyResultTimer;
        if (timer != null) {
            timer.cancel();
            this.buyResultTimer = null;
        }
        this.buyResultTimer = new Timer();
        this.startBuyResultTimer = System.currentTimeMillis();
        this.buyResultTimer.schedule(new SelectPayPresenter$5(this, str), 1000, 3000);
    }

    public List<Payp> setPaymentInfo(List<Payp> list, int i) {
        List<Payp> arrayList = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (i2 == i) {
                ((Payp) list.get(i2)).setSelect(true);
            } else {
                ((Payp) list.get(i2)).setSelect(false);
            }
            arrayList.add(list.get(i2));
        }
        return arrayList;
    }

    public void setSelected(boolean z) {
        if (z) {
            ((View) this.mRootView).setSelectBtn();
        } else {
            ((View) this.mRootView).setNormalBtn();
        }
    }

    public List<Payp> setPaymentData(Activity activity, List<String> list) {
        List<Payp> arrayList = new ArrayList();
        PayUtils payUtils = new PayUtils(activity);
        Object obj = null;
        for (int i = 0; i < list.size(); i++) {
            Payp pay = payUtils.getPay((String) list.get(i));
            if (pay != null) {
                if (((String) list.get(i)).equals(this.mVIPInfop.getDefaultDepositWay())) {
                    pay.setSelect(true);
                    obj = 1;
                }
                arrayList.add(pay);
            }
        }
        if (obj == null) {
            ((Payp) arrayList.get(null)).setSelect(true);
        }
        return arrayList;
    }

    public int getSelectedPayment(List<Payp> list) {
        if (list != null && list.size() > 0) {
            for (int i = 0; i < list.size(); i++) {
                if (((Payp) list.get(i)).isSelect()) {
                    return ((Payp) list.get(i)).getTypeInt();
                }
            }
        }
        return 0;
    }

    public String getDesInfo() {
        return (String) this.timeInfos.get(getPosition(this.mVIPInfop.getName()));
    }

    public int getPosition(String str) {
        if (str.equals("月卡")) {
            return 0;
        }
        if (str.equals("半年卡")) {
            return 1;
        }
        if (str.equals("年卡") != null) {
            return 2;
        }
        return 0;
    }

    public void setServiceChat(Activity activity, String str) {
        ChatUitls.setServiceChat(2);
    }

    @Subscriber(tag = "close_select_pay")
    public void closeActivity(boolean z) {
        ((View) this.mRootView).killMyself();
    }

    public void buyResult() {
        ((View) this.mRootView).showResultDialog();
        buyResult(StringUtils.emptyString(this.myPaymentTypep.getBusinessOrderId()));
    }

    public void onDestroy() {
        super.onDestroy();
        Timer timer = this.buyResultTimer;
        if (timer != null) {
            timer.cancel();
            this.buyResultTimer = null;
        }
    }

    public void getVerificationPaymentInfo(int i, int i2) {
        this.mPayModelService.getPaymentTypes(composeNoLoading(), new SelectPayPresenter$6(this, i, i2), this.mVIPInfop.getPayType());
    }

    public void setUserInfo(SessionUser sessionUser, int i, int i2) {
        if (sessionUser.isLogin() == null) {
            StartActivityUtils.login();
        } else if (SessionManager.getDefault().getAgentPayControl() != null) {
            jcPayOnClick(i, i2);
        } else {
            ((View) this.mRootView).showMessage("功能正在维护，请稍后再试");
        }
    }

    public void jcPayOnClick(int i, int i2) {
        Bundle bundle = new Bundle();
        bundle.putInt("type", 3);
        bundle.putString(SMALL_WEB.ALIAS, StringUtils.emptyString(ChannelInfoMgr.getChannelInfo().getAgentPayAppletAlias()));
        bundle.putInt(ApiConstant.PRICE, i);
        bundle.putInt(ApiConstant.GOODS_ID, i2);
        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.SMALL_WEB_ACTIVITY, bundle, PermissionUtil.SMALL_PERMISSION);
    }

    public int getBuyType() {
        VIPInfop vIPInfop = this.mVIPInfop;
        return vIPInfop != null ? vIPInfop.getType() : 0;
    }
}

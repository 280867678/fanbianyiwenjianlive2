package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.pay.app.service.PayModelServiceImpl;
import com.seven.movie.pay.app.service.PayPwServiceImpI;
import com.seven.movie.pay.app.service.PayServiceImpl;
import com.seven.movie.pay.mvp.p097ui.activity.CashInOderNewActivity;
import com.seven.movie.pay.mvp.p097ui.activity.ChargeRecordActivity;
import com.seven.movie.pay.mvp.p097ui.activity.LoufengPayActivity;
import com.seven.movie.pay.mvp.p097ui.activity.ModifyPasswordActivity;
import com.seven.movie.pay.mvp.p097ui.activity.ModifyPayPasswordActivity;
import com.seven.movie.pay.mvp.p097ui.activity.NotExistActivity;
import com.seven.movie.pay.mvp.p097ui.activity.PrivilegeIntroActivity;
import com.seven.movie.pay.mvp.p097ui.activity.PromotionIncomeActivity;
import com.seven.movie.pay.mvp.p097ui.activity.PromotionMakeMoneyActivity;
import com.seven.movie.pay.mvp.p097ui.activity.RechargeHelpActivity;
import com.seven.movie.pay.mvp.p097ui.activity.UploadRechargeRecordActivity;
import com.seven.movie.pay.mvp.p097ui.activity.VipBuyNewActivity;
import com.seven.movie.pay.mvp.p097ui.activity.VipRightsActivity;
import com.seven.movie.pay.mvp.p097ui.activity.WalletNewActivity;
import com.seven.movie.pay.mvp.p097ui.activity.WalletTutorialsActivity;
import com.seven.movie.pay.mvp.p097ui.activity.WalletWithdrawTipsActivity;
import com.seven.movie.pay.mvp.p097ui.activity.WithdrawCheckActivity;
import com.seven.movie.pay.mvp.p097ui.fragment.VipBuyFragment;
import com.seven.movie.pay.mvp.p097ui.fragment.VipBuyNewFragment;
import com.seven.movie.pay.mvp.p097ui.fragment.WalletBuyFragment;
import java.util.Map;

/* loaded from: classes.dex */
public class ARouter$$Group$$pay implements IRouteGroup {
    @Override // com.alibaba.android.arouter.facade.template.IRouteGroup
    public void loadInto(Map<String, RouteMeta> map) {
        map.put(RouterHub.PAY_CASHIN_ORDER, RouteMeta.build(RouteType.ACTIVITY, CashInOderNewActivity.class, "/pay/cashinodernewactivity", "pay", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.PAY_CHARGE_RECORD, RouteMeta.build(RouteType.ACTIVITY, ChargeRecordActivity.class, "/pay/chargerecordactivity", "pay", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.PAY_LOU_FENG, RouteMeta.build(RouteType.ACTIVITY, LoufengPayActivity.class, "/pay/loufengpayactivity", "pay", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.PAY_PASSWORD, RouteMeta.build(RouteType.ACTIVITY, ModifyPasswordActivity.class, "/pay/modifypasswordactivity", "pay", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.PAY_MODIF_YPAY_PASSWORD, RouteMeta.build(RouteType.ACTIVITY, ModifyPayPasswordActivity.class, "/pay/modifypaypasswordactivity", "pay", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.PAY_NOT_EXIST, RouteMeta.build(RouteType.ACTIVITY, NotExistActivity.class, "/pay/notexistactivity", "pay", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.PAY_PRIVILEGE_INTRO, RouteMeta.build(RouteType.ACTIVITY, PrivilegeIntroActivity.class, "/pay/privilegeintroactivity", "pay", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.PAY_PROMOTION_INCOME, RouteMeta.build(RouteType.ACTIVITY, PromotionIncomeActivity.class, "/pay/promotionincomeactivity", "pay", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.PAY_PROMOTION_MAKE_MONEY, RouteMeta.build(RouteType.ACTIVITY, PromotionMakeMoneyActivity.class, "/pay/promotionmakemoneyactivity", "pay", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.PAY_HELP, RouteMeta.build(RouteType.ACTIVITY, RechargeHelpActivity.class, "/pay/rechargehelpactivity", "pay", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.PAY_RECHARGE_RECORD, RouteMeta.build(RouteType.ACTIVITY, UploadRechargeRecordActivity.class, "/pay/uploadrechargerecordactivity", "pay", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.PAY_VIP_FRAGMENT, RouteMeta.build(RouteType.FRAGMENT, VipBuyFragment.class, "/pay/vipbuyfragment", "pay", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.PAY_VIP, RouteMeta.build(RouteType.ACTIVITY, VipBuyNewActivity.class, "/pay/vipbuynewactivity", "pay", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.PAY_VIP_NEW_FRAGMENT, RouteMeta.build(RouteType.FRAGMENT, VipBuyNewFragment.class, "/pay/vipbuynewfragment", "pay", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.PAY_VIP_RIGHTS, RouteMeta.build(RouteType.ACTIVITY, VipRightsActivity.class, "/pay/viprightsactivity", "pay", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.PAY_WALLET_FRAGMENT, RouteMeta.build(RouteType.FRAGMENT, WalletBuyFragment.class, "/pay/walletbuyfragment", "pay", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.PAY_NEW_WALLET, RouteMeta.build(RouteType.ACTIVITY, WalletNewActivity.class, "/pay/walletnewactivity", "pay", null, -1, 1));
        map.put(RouterHub.PAY_WITHDRAW_TUTORIALS, RouteMeta.build(RouteType.ACTIVITY, WalletTutorialsActivity.class, "/pay/wallettutorialsactivity", "pay", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.PAY_WITHDRAW_TIPS, RouteMeta.build(RouteType.ACTIVITY, WalletWithdrawTipsActivity.class, "/pay/walletwithdrawtipsactivity", "pay", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.PAY_WITHDRAW_CHECK, RouteMeta.build(RouteType.ACTIVITY, WithdrawCheckActivity.class, "/pay/withdrawcheckactivity", "pay", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.PayComponent.PAY_MODEL_SERVICE, RouteMeta.build(RouteType.PROVIDER, PayModelServiceImpl.class, "/pay/service/paymodelserviceimpl", "pay", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.MODULE_PAY.PAY_PW_SERVICE, RouteMeta.build(RouteType.PROVIDER, PayPwServiceImpI.class, "/pay/service/paypwserviceimpi", "pay", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.MODULE_PAY.PAY_SERVICE, RouteMeta.build(RouteType.PROVIDER, PayServiceImpl.class, "/pay/service/payservice", "pay", null, -1, Integer.MIN_VALUE));
    }
}

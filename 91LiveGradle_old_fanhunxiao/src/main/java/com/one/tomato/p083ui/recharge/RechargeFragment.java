package com.one.tomato.p083ui.recharge;

import android.os.Bundle;
import android.support.p002v4.widget.NestedScrollView;
import android.support.p005v7.widget.GridLayoutManager;
import android.support.p005v7.widget.RecyclerView;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.eclipsesource.p057v8.Platform;
import com.google.gson.Gson;
import com.one.tomato.R$id;
import com.one.tomato.adapter.RechargeMoneyAdapter;
import com.one.tomato.adapter.RechargeTypeAdapter;
import com.one.tomato.dialog.CustomAlertDialog;
import com.one.tomato.entity.JCParameter;
import com.one.tomato.entity.RechargeOrder;
import com.one.tomato.entity.RechargeTypeAndMoney;
import com.one.tomato.entity.p079db.LoginInfo;
import com.one.tomato.entity.p079db.SystemParam;
import com.one.tomato.mvp.base.BaseApplication;
import com.one.tomato.mvp.base.presenter.MvpBasePresenter;
import com.one.tomato.mvp.base.view.IBaseView;
import com.one.tomato.mvp.base.view.MvpBaseFragment;
import com.one.tomato.mvp.net.ApiImplService;
import com.one.tomato.thirdpart.domain.DomainServer;
import com.one.tomato.thirdpart.p082jc.JCRechargeUtil;
import com.one.tomato.thirdpart.recyclerview.BaseLinearLayoutManager;
import com.one.tomato.thirdpart.recyclerview.GridItemDecoration;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.DBUtil;
import com.one.tomato.utils.DeviceInfoUtil;
import com.one.tomato.utils.LogUtil;
import com.one.tomato.utils.RxUtils;
import com.one.tomato.utils.ToastUtil;
import com.security.sdk.open.RSAEncrypt;
import com.security.sdk.open.Security;
import com.totfq.liverr.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.one.tomato.ui.recharge.RechargeFragment */
/* compiled from: RechargeFragment.kt */
public final class RechargeFragment extends MvpBaseFragment<IBaseView, MvpBasePresenter<IBaseView>> {
    private static final String BUSINESS_TYPE_PURSE = "purse";
    private static final String BUSINESS_TYPE_TAB = BUSINESS_TYPE_TAB;
    public static final Companion Companion = new Companion(null);
    private HashMap _$_findViewCache;
    private String businessType;
    private boolean isGoPay;
    private boolean isQuery;
    private JCParameter jcParameter;
    private RechargeMoneyAdapter rechargeMoneyAdapter;
    private RechargeOrder rechargeOrder;
    private RechargeTypeAdapter rechargeTypeAdapter;
    private SystemParam systemParam;

    @Override // com.one.tomato.mvp.base.view.MvpBaseFragment
    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseFragment
    public int createLayoutID() {
        return R.layout.fragment_recharge;
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseFragment
    public MvpBasePresenter<IBaseView> createPresenter() {
        return null;
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseFragment, android.support.p002v4.app.Fragment, com.trello.rxlifecycle2.components.support.RxFragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    /* renamed from: com.one.tomato.ui.recharge.RechargeFragment$Companion */
    /* compiled from: RechargeFragment.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String getBUSINESS_TYPE_TAB() {
            return RechargeFragment.BUSINESS_TYPE_TAB;
        }

        public final String getBUSINESS_TYPE_PURSE() {
            return RechargeFragment.BUSINESS_TYPE_PURSE;
        }

        public final RechargeFragment getInstance(String str) {
            Intrinsics.checkParameterIsNotNull(str, "businessType");
            RechargeFragment rechargeFragment = new RechargeFragment();
            Bundle bundle = new Bundle();
            bundle.putString("businessType", str);
            rechargeFragment.setArguments(bundle);
            return rechargeFragment;
        }
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseFragment
    public void initView() {
        Bundle arguments = getArguments();
        this.businessType = arguments != null ? arguments.getString("businessType") : null;
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseFragment
    public void inintData() {
        this.systemParam = DBUtil.getSystemParam();
        Gson gson = BaseApplication.getGson();
        SystemParam systemParam2 = this.systemParam;
        this.jcParameter = (JCParameter) gson.fromJson(systemParam2 != null ? systemParam2.JCParameter : null, JCParameter.class);
        requestRechargeTypeAndMoneyList();
        setListener();
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseFragment, android.support.p002v4.app.Fragment, com.trello.rxlifecycle2.components.support.RxFragment
    public void onResume() {
        super.onResume();
        if (this.isGoPay) {
            confirmOnlineOrder();
        }
    }

    private final void setListener() {
        TextView textView;
        ((LinearLayout) _$_findCachedViewById(R$id.ll_empty)).setOnClickListener(new RechargeFragment$setListener$1(this));
        ((RelativeLayout) _$_findCachedViewById(R$id.rl_agent_order)).setOnClickListener(new RechargeFragment$setListener$2(this));
        TextView textView2 = (TextView) _$_findCachedViewById(R$id.tv_recharge_confirm);
        if (textView2 != null) {
            textView2.setOnClickListener(new RechargeFragment$setListener$3(this));
        }
        if (Intrinsics.areEqual(this.businessType, BUSINESS_TYPE_TAB) && (textView = (TextView) _$_findCachedViewById(R$id.tv_recharge_confirm)) != null) {
            textView.setVisibility(0);
        }
    }

    /* access modifiers changed from: private */
    public final void requestRechargeTypeAndMoneyList() {
        showWaitingDialog();
        ApiImplService.Companion.getApiImplService().requestRechargeTypeAndMoneyList().compose(RxUtils.schedulersTransformer()).subscribe(new RechargeFragment$requestRechargeTypeAndMoneyList$1(this));
    }

    /* access modifiers changed from: private */
    public final void initRechargeTypeAdapter(ArrayList<RechargeTypeAndMoney> arrayList) {
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R$id.recyclerView_type);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView_type");
        recyclerView.setLayoutManager(new GridLayoutManager(getMContext(), 4));
        GridItemDecoration.Builder builder = new GridItemDecoration.Builder(getMContext());
        builder.setColorResource(R.color.transparent);
        builder.setHorizontalSpan(R.dimen.dimen_14);
        builder.setVerticalSpan(R.dimen.dimen_12);
        ((RecyclerView) _$_findCachedViewById(R$id.recyclerView_type)).addItemDecoration(builder.build());
        this.rechargeTypeAdapter = new RechargeTypeAdapter(getMContext(), (RecyclerView) _$_findCachedViewById(R$id.recyclerView_type));
        RecyclerView recyclerView2 = (RecyclerView) _$_findCachedViewById(R$id.recyclerView_type);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView_type");
        RechargeTypeAdapter rechargeTypeAdapter2 = this.rechargeTypeAdapter;
        if (rechargeTypeAdapter2 != null) {
            recyclerView2.setAdapter(rechargeTypeAdapter2);
            RechargeTypeAdapter rechargeTypeAdapter3 = this.rechargeTypeAdapter;
            if (rechargeTypeAdapter3 != null) {
                rechargeTypeAdapter3.setNewData(arrayList);
                RechargeTypeAdapter rechargeTypeAdapter4 = this.rechargeTypeAdapter;
                if (rechargeTypeAdapter4 != null) {
                    rechargeTypeAdapter4.setEnableLoadMore(false);
                    RechargeTypeAdapter rechargeTypeAdapter5 = this.rechargeTypeAdapter;
                    if (rechargeTypeAdapter5 != null) {
                        rechargeTypeAdapter5.setRechargeTypeListener(new RechargeFragment$initRechargeTypeAdapter$1(this));
                    } else {
                        Intrinsics.throwUninitializedPropertyAccessException("rechargeTypeAdapter");
                        throw null;
                    }
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("rechargeTypeAdapter");
                    throw null;
                }
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("rechargeTypeAdapter");
                throw null;
            }
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("rechargeTypeAdapter");
            throw null;
        }
    }

    /* access modifiers changed from: private */
    public final void initRechargeMoneyAdapter(RechargeTypeAndMoney rechargeTypeAndMoney) {
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R$id.recyclerView_money);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView_money");
        recyclerView.setLayoutManager(new BaseLinearLayoutManager(getMContext(), 1, false));
        this.rechargeMoneyAdapter = new RechargeMoneyAdapter(getMContext(), (RecyclerView) _$_findCachedViewById(R$id.recyclerView_money));
        RecyclerView recyclerView2 = (RecyclerView) _$_findCachedViewById(R$id.recyclerView_money);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView_money");
        RechargeMoneyAdapter rechargeMoneyAdapter2 = this.rechargeMoneyAdapter;
        if (rechargeMoneyAdapter2 != null) {
            recyclerView2.setAdapter(rechargeMoneyAdapter2);
            notifyRechargeMoneyAdapter(rechargeTypeAndMoney);
            return;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rechargeMoneyAdapter");
        throw null;
    }

    /* access modifiers changed from: private */
    public final void notifyRechargeMoneyAdapter(RechargeTypeAndMoney rechargeTypeAndMoney) {
        RechargeMoneyAdapter rechargeMoneyAdapter2 = this.rechargeMoneyAdapter;
        if (rechargeMoneyAdapter2 != null) {
            rechargeMoneyAdapter2.setSelectPosition(0);
            RechargeMoneyAdapter rechargeMoneyAdapter3 = this.rechargeMoneyAdapter;
            if (rechargeMoneyAdapter3 != null) {
                rechargeMoneyAdapter3.setNewData(rechargeTypeAndMoney.rechargeFaceList);
                RechargeMoneyAdapter rechargeMoneyAdapter4 = this.rechargeMoneyAdapter;
                if (rechargeMoneyAdapter4 != null) {
                    rechargeMoneyAdapter4.setEnableLoadMore(false);
                    ((NestedScrollView) _$_findCachedViewById(R$id.nestedScrollView)).scrollTo(0, 0);
                    if (Intrinsics.areEqual(rechargeTypeAndMoney.payMethod, RechargeTypeAndMoney.RECHARGE_AGENT)) {
                        RelativeLayout relativeLayout = (RelativeLayout) _$_findCachedViewById(R$id.rl_agent_order);
                        Intrinsics.checkExpressionValueIsNotNull(relativeLayout, "rl_agent_order");
                        relativeLayout.setVisibility(0);
                        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R$id.ll_agent_tip);
                        Intrinsics.checkExpressionValueIsNotNull(linearLayout, "ll_agent_tip");
                        linearLayout.setVisibility(0);
                        LinearLayout linearLayout2 = (LinearLayout) _$_findCachedViewById(R$id.ll_online_tip);
                        Intrinsics.checkExpressionValueIsNotNull(linearLayout2, "ll_online_tip");
                        linearLayout2.setVisibility(8);
                        setProxyRechargeMessage();
                        return;
                    }
                    RelativeLayout relativeLayout2 = (RelativeLayout) _$_findCachedViewById(R$id.rl_agent_order);
                    Intrinsics.checkExpressionValueIsNotNull(relativeLayout2, "rl_agent_order");
                    relativeLayout2.setVisibility(8);
                    LinearLayout linearLayout3 = (LinearLayout) _$_findCachedViewById(R$id.ll_agent_tip);
                    Intrinsics.checkExpressionValueIsNotNull(linearLayout3, "ll_agent_tip");
                    linearLayout3.setVisibility(8);
                    LinearLayout linearLayout4 = (LinearLayout) _$_findCachedViewById(R$id.ll_online_tip);
                    Intrinsics.checkExpressionValueIsNotNull(linearLayout4, "ll_online_tip");
                    linearLayout4.setVisibility(0);
                    return;
                }
                Intrinsics.throwUninitializedPropertyAccessException("rechargeMoneyAdapter");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("rechargeMoneyAdapter");
            throw null;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rechargeMoneyAdapter");
        throw null;
    }

    public final void rechargeConfirmDialog() {
        LoginInfo loginInfo = DBUtil.getLoginInfo();
        Intrinsics.checkExpressionValueIsNotNull(loginInfo, "DBUtil.getLoginInfo()");
        if (!loginInfo.isLogin()) {
            CustomAlertDialog customAlertDialog = new CustomAlertDialog(getMContext());
            customAlertDialog.setCanceledOnTouchOutside(true);
            customAlertDialog.setTitle(R.string.recharge_login_tip_title);
            customAlertDialog.setMessage(R.string.recharge_login_tip_message);
            customAlertDialog.setCancelButton(R.string.recharge_login_tip_cancel_btn, new RechargeFragment$rechargeConfirmDialog$1(this, customAlertDialog));
            customAlertDialog.setConfirmButton(R.string.recharge_login_tip_confirm_btn, new RechargeFragment$rechargeConfirmDialog$2(this, customAlertDialog));
            return;
        }
        startRecharge();
    }

    /* access modifiers changed from: private */
    public final void startRecharge() {
        RechargeTypeAdapter rechargeTypeAdapter2 = this.rechargeTypeAdapter;
        if (rechargeTypeAdapter2 != null) {
            RechargeTypeAndMoney selectItem = rechargeTypeAdapter2.getSelectItem();
            Intrinsics.checkExpressionValueIsNotNull(selectItem, "rechargeTypeAdapter.selectItem");
            RechargeMoneyAdapter rechargeMoneyAdapter2 = this.rechargeMoneyAdapter;
            if (rechargeMoneyAdapter2 != null) {
                RechargeTypeAndMoney.RechargeMoney selectItem2 = rechargeMoneyAdapter2.getSelectItem();
                Intrinsics.checkExpressionValueIsNotNull(selectItem2, "rechargeMoneyAdapter.selectItem");
                if (selectItem2 == null) {
                    ToastUtil.showCenterToast((int) R.string.recharge_select_amount);
                } else if (Intrinsics.areEqual(RechargeTypeAndMoney.RECHARGE_AGENT, selectItem.payMethod)) {
                    JCRechargeUtil.createOrder(getActivity(), selectItem2.skuId, selectItem2.amount * 100);
                } else {
                    startRechargeWithOnline(selectItem, selectItem2);
                }
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("rechargeMoneyAdapter");
                throw null;
            }
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("rechargeTypeAdapter");
            throw null;
        }
    }

    private final void startRechargeWithOnline(RechargeTypeAndMoney rechargeTypeAndMoney, RechargeTypeAndMoney.RechargeMoney rechargeMoney) {
        if (!Intrinsics.areEqual(RechargeTypeAndMoney.RECHARGE_PTPAY, rechargeTypeAndMoney.payMethod) || !AppUtil.showPtInstallDialog(getMContext())) {
            showWaitingDialog();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("memberId", Integer.valueOf(DBUtil.getMemberId()));
            linkedHashMap.put("settingId", Integer.valueOf(rechargeMoney.f1759id));
            Security instance = Security.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(instance, "Security.getInstance()");
            linkedHashMap.put("metadata", instance.getSec());
            linkedHashMap.put("payType", rechargeTypeAndMoney.payMethod);
            linkedHashMap.put("platform", Platform.ANDROID);
            linkedHashMap.put("deviceNo", DeviceInfoUtil.getUniqueDeviceID());
            linkedHashMap.put("orderCode", "P000");
            int i = 1;
            if (rechargeTypeAndMoney.isFix == 1) {
                linkedHashMap.put("fixAmount", Integer.valueOf(rechargeMoney.amount * 100));
            }
            if (Intrinsics.areEqual(RechargeTypeAndMoney.RECHARGE_PTPAY, rechargeTypeAndMoney.payMethod)) {
                linkedHashMap.put("redirectUrl", "tomato://pt/recharge/purse");
            }
            if (rechargeMoney.type <= 0) {
                i = 0;
            }
            linkedHashMap.put("gift", Integer.valueOf(i));
            ApiImplService.Companion.getApiImplService().requestRechargeOnline(linkedHashMap).compose(RxUtils.schedulersTransformer()).subscribe(new RechargeFragment$startRechargeWithOnline$1(this, rechargeTypeAndMoney));
        }
    }

    /* access modifiers changed from: private */
    public final void openPayPlatform(String str) {
        String decrypt = RSAEncrypt.decrypt(str);
        String tag = getTAG();
        LogUtil.m2059e(tag, "url>>" + str);
        String tag2 = getTAG();
        LogUtil.m2059e(tag2, "decodeUrl>>" + decrypt);
        AppUtil.startBrowseView(decrypt);
    }

    private final void confirmOnlineOrder() {
        if (this.rechargeOrder != null && !this.isQuery) {
            this.isQuery = true;
            showWaitingDialog();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("memberId", Integer.valueOf(DBUtil.getMemberId()));
            RechargeOrder rechargeOrder2 = this.rechargeOrder;
            linkedHashMap.put("orderId", rechargeOrder2 != null ? rechargeOrder2.getOrderId() : null);
            ApiImplService.Companion.getApiImplService().requestRechargeOnlineConfirm(linkedHashMap).compose(RxUtils.schedulersTransformer()).subscribe(new RechargeFragment$confirmOnlineOrder$1(this));
        }
    }

    /* access modifiers changed from: private */
    public final void showRechargeFailDialog() {
        CustomAlertDialog customAlertDialog = new CustomAlertDialog(getMContext());
        customAlertDialog.bottomButtonVisiblity(2);
        customAlertDialog.setTitle(R.string.common_notify);
        customAlertDialog.setMessage(getResources().getString(R.string.recharge_order_query_fail_message));
        customAlertDialog.setConfirmButtonBackgroundRes(R.drawable.common_selector_solid_corner30_coloraccent);
        customAlertDialog.setConfirmButtonTextColor(R.color.white);
        customAlertDialog.setConfirmButton(R.string.common_confirm, new RechargeFragment$showRechargeFailDialog$1(customAlertDialog));
    }

    /* JADX WARNING: Removed duplicated region for block: B:31:0x009d  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x0112  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x014a  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x014e  */
    private final void setProxyRechargeMessage() {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        JSONException e;
        JSONException e2;
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R$id.liner_show_have_message_and_order);
        Intrinsics.checkExpressionValueIsNotNull(linearLayout, "liner_show_have_message_and_order");
        linearLayout.setVisibility(8);
        if (this.jcParameter != null) {
            StringBuilder sb = new StringBuilder();
            DomainServer instance = DomainServer.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(instance, "DomainServer.getInstance()");
            sb.append(instance.getJCUrl());
            sb.append(":");
            JCParameter jCParameter = this.jcParameter;
            sb.append(jCParameter != null ? jCParameter.httpPort : null);
            String sb2 = sb.toString();
            try {
                jSONObject = new JSONObject();
                try {
                    jSONObject.put("page", 1);
                    jSONObject.put("size", 10);
                    jSONObject.put("appUserId", DBUtil.getMemberId());
                    JCParameter jCParameter2 = this.jcParameter;
                    jSONObject.put("appFlag", jCParameter2 != null ? jCParameter2.appFlag : null);
                    JCParameter jCParameter3 = this.jcParameter;
                    jSONObject.put("clientApiKey", jCParameter3 != null ? jCParameter3.appKey : null);
                    JCParameter jCParameter4 = this.jcParameter;
                    jSONObject.put("clientSecretKey", jCParameter4 != null ? jCParameter4.appSecret : null);
                } catch (JSONException e3) {
                    e2 = e3;
                    e2.printStackTrace();
                    MediaType parse = MediaType.parse("application/json");
                    if (jSONObject != null) {
                    }
                }
            } catch (JSONException e4) {
                e2 = e4;
                jSONObject = null;
                e2.printStackTrace();
                MediaType parse2 = MediaType.parse("application/json");
                if (jSONObject != null) {
                }
            }
            MediaType parse22 = MediaType.parse("application/json");
            if (jSONObject != null) {
                RequestBody create = RequestBody.create(parse22, jSONObject.toString());
                Intrinsics.checkExpressionValueIsNotNull(create, "body");
                ApiImplService.Companion.getApiImplService().requestJCOrders(sb2 + "/application/public/order/list", create).compose(RxUtils.schedulersTransformer()).subscribe(new RechargeFragment$setProxyRechargeMessage$1$1(this));
                try {
                    jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("appUserId", DBUtil.getMemberId());
                        JCParameter jCParameter5 = this.jcParameter;
                        jSONObject2.put("appFlag", jCParameter5 != null ? jCParameter5.appFlag : null);
                        JCParameter jCParameter6 = this.jcParameter;
                        jSONObject2.put("clientApiKey", jCParameter6 != null ? jCParameter6.appKey : null);
                        JCParameter jCParameter7 = this.jcParameter;
                        jSONObject2.put("clientSecretKey", jCParameter7 != null ? jCParameter7.appSecret : null);
                    } catch (JSONException e5) {
                        e = e5;
                        e.printStackTrace();
                        MediaType parse3 = MediaType.parse("application/json");
                        if (jSONObject2 != null) {
                        }
                    }
                } catch (JSONException e6) {
                    e = e6;
                    jSONObject2 = null;
                    e.printStackTrace();
                    MediaType parse32 = MediaType.parse("application/json");
                    if (jSONObject2 != null) {
                    }
                }
                MediaType parse322 = MediaType.parse("application/json");
                if (jSONObject2 != null) {
                    RequestBody create2 = RequestBody.create(parse322, jSONObject2.toString());
                    Intrinsics.checkExpressionValueIsNotNull(create2, "body");
                    ApiImplService.Companion.getApiImplService().requestJCOrderMsg(sb2 + "/application/public/message/get", create2).compose(RxUtils.schedulersTransformer()).subscribe(new RechargeFragment$setProxyRechargeMessage$2$1(this));
                    return;
                }
                Intrinsics.throwNpe();
                throw null;
            }
            Intrinsics.throwNpe();
            throw null;
        }
    }
}

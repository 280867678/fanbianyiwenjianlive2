package com.one.tomato.ui.recharge;

import android.content.Context;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.support.v4.widget.NestedScrollView;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.eclipsesource.v8.Platform;
import com.google.gson.Gson;
import com.one.tomato.R$id;
import com.one.tomato.adapter.RechargeMoneyAdapter;
import com.one.tomato.adapter.RechargeTypeAdapter;
import com.one.tomato.dialog.CustomAlertDialog;
import com.one.tomato.entity.JCOrderMsg;
import com.one.tomato.entity.JCOrderRecord;
import com.one.tomato.entity.JCParameter;
import com.one.tomato.entity.RechargeOrder;
import com.one.tomato.entity.RechargeOrderConfirm;
import com.one.tomato.entity.RechargeTypeAndMoney;
import com.one.tomato.entity.db.LoginInfo;
import com.one.tomato.entity.db.SystemParam;
import com.one.tomato.mvp.base.BaseApplication;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import com.one.tomato.mvp.base.presenter.MvpBasePresenter;
import com.one.tomato.mvp.base.view.IBaseView;
import com.one.tomato.mvp.base.view.MvpBaseFragment;
import com.one.tomato.mvp.net.ApiImplService;
import com.one.tomato.mvp.ui.login.view.LoginActivity;
import com.one.tomato.thirdpart.domain.DomainServer;
import com.one.tomato.thirdpart.jc.JCRechargeUtil;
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
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: RechargeFragment.kt */
/* loaded from: classes3.dex */
public final class RechargeFragment extends MvpBaseFragment<IBaseView, MvpBasePresenter<IBaseView>> {
    private HashMap _$_findViewCache;
    private String businessType;
    private boolean isGoPay;
    private boolean isQuery;
    private JCParameter jcParameter;
    private RechargeMoneyAdapter rechargeMoneyAdapter;
    private RechargeOrder rechargeOrder;
    private RechargeTypeAdapter rechargeTypeAdapter;
    private SystemParam systemParam;
    public static final Companion Companion = new Companion(null);
    private static final String BUSINESS_TYPE_TAB = BUSINESS_TYPE_TAB;
    private static final String BUSINESS_TYPE_TAB = BUSINESS_TYPE_TAB;
    private static final String BUSINESS_TYPE_PURSE = "purse";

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

    @Override // com.one.tomato.mvp.base.view.MvpBaseFragment, com.trello.rxlifecycle2.components.support.RxFragment, android.support.v4.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    /* compiled from: RechargeFragment.kt */
    /* loaded from: classes3.dex */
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

        public final RechargeFragment getInstance(String businessType) {
            Intrinsics.checkParameterIsNotNull(businessType, "businessType");
            RechargeFragment rechargeFragment = new RechargeFragment();
            Bundle bundle = new Bundle();
            bundle.putString("businessType", businessType);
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
        SystemParam systemParam = this.systemParam;
        this.jcParameter = (JCParameter) gson.fromJson(systemParam != null ? systemParam.JCParameter : null, (Class<Object>) JCParameter.class);
        requestRechargeTypeAndMoneyList();
        setListener();
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseFragment, com.trello.rxlifecycle2.components.support.RxFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.isGoPay) {
            confirmOnlineOrder();
        }
    }

    private final void setListener() {
        TextView textView;
        ((LinearLayout) _$_findCachedViewById(R$id.ll_empty)).setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.ui.recharge.RechargeFragment$setListener$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RechargeFragment.this.requestRechargeTypeAndMoneyList();
            }
        });
        ((RelativeLayout) _$_findCachedViewById(R$id.rl_agent_order)).setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.ui.recharge.RechargeFragment$setListener$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Context mContext;
                mContext = RechargeFragment.this.getMContext();
                JCRechargeUtil.startOrderList(mContext);
            }
        });
        TextView textView2 = (TextView) _$_findCachedViewById(R$id.tv_recharge_confirm);
        if (textView2 != null) {
            textView2.setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.ui.recharge.RechargeFragment$setListener$3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RechargeFragment.this.rechargeConfirmDialog();
                }
            });
        }
        if (Intrinsics.areEqual(this.businessType, BUSINESS_TYPE_TAB) && (textView = (TextView) _$_findCachedViewById(R$id.tv_recharge_confirm)) != null) {
            textView.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void requestRechargeTypeAndMoneyList() {
        showWaitingDialog();
        ApiImplService.Companion.getApiImplService().requestRechargeTypeAndMoneyList().compose(RxUtils.schedulersTransformer()).subscribe(new ApiDisposableObserver<ArrayList<RechargeTypeAndMoney>>() { // from class: com.one.tomato.ui.recharge.RechargeFragment$requestRechargeTypeAndMoneyList$1
            public void onResult(ArrayList<RechargeTypeAndMoney> list) {
                Intrinsics.checkParameterIsNotNull(list, "list");
                RechargeFragment.this.hideWaitingDialog();
                LinearLayout ll_empty = (LinearLayout) RechargeFragment.this._$_findCachedViewById(R$id.ll_empty);
                Intrinsics.checkExpressionValueIsNotNull(ll_empty, "ll_empty");
                ll_empty.setVisibility(8);
                NestedScrollView nestedScrollView = (NestedScrollView) RechargeFragment.this._$_findCachedViewById(R$id.nestedScrollView);
                Intrinsics.checkExpressionValueIsNotNull(nestedScrollView, "nestedScrollView");
                nestedScrollView.setVisibility(0);
                if (!list.isEmpty()) {
                    RechargeFragment.this.initRechargeTypeAdapter(list);
                    RechargeFragment rechargeFragment = RechargeFragment.this;
                    RechargeTypeAndMoney rechargeTypeAndMoney = list.get(0);
                    Intrinsics.checkExpressionValueIsNotNull(rechargeTypeAndMoney, "list[0]");
                    rechargeFragment.initRechargeMoneyAdapter(rechargeTypeAndMoney);
                }
            }

            @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
            public void onResultError(ResponseThrowable e) {
                Intrinsics.checkParameterIsNotNull(e, "e");
                RechargeFragment.this.hideWaitingDialog();
                LinearLayout ll_empty = (LinearLayout) RechargeFragment.this._$_findCachedViewById(R$id.ll_empty);
                Intrinsics.checkExpressionValueIsNotNull(ll_empty, "ll_empty");
                ll_empty.setVisibility(0);
                NestedScrollView nestedScrollView = (NestedScrollView) RechargeFragment.this._$_findCachedViewById(R$id.nestedScrollView);
                Intrinsics.checkExpressionValueIsNotNull(nestedScrollView, "nestedScrollView");
                nestedScrollView.setVisibility(8);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initRechargeTypeAdapter(ArrayList<RechargeTypeAndMoney> arrayList) {
        RecyclerView recyclerView_type = (RecyclerView) _$_findCachedViewById(R$id.recyclerView_type);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView_type, "recyclerView_type");
        recyclerView_type.setLayoutManager(new GridLayoutManager(getMContext(), 4));
        GridItemDecoration.Builder builder = new GridItemDecoration.Builder(getMContext());
        builder.setColorResource(R.color.transparent);
        builder.setHorizontalSpan(R.dimen.dimen_14);
        builder.setVerticalSpan(R.dimen.dimen_12);
        ((RecyclerView) _$_findCachedViewById(R$id.recyclerView_type)).addItemDecoration(builder.build());
        this.rechargeTypeAdapter = new RechargeTypeAdapter(getMContext(), (RecyclerView) _$_findCachedViewById(R$id.recyclerView_type));
        RecyclerView recyclerView_type2 = (RecyclerView) _$_findCachedViewById(R$id.recyclerView_type);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView_type2, "recyclerView_type");
        RechargeTypeAdapter rechargeTypeAdapter = this.rechargeTypeAdapter;
        if (rechargeTypeAdapter != null) {
            recyclerView_type2.setAdapter(rechargeTypeAdapter);
            RechargeTypeAdapter rechargeTypeAdapter2 = this.rechargeTypeAdapter;
            if (rechargeTypeAdapter2 != null) {
                rechargeTypeAdapter2.setNewData(arrayList);
                RechargeTypeAdapter rechargeTypeAdapter3 = this.rechargeTypeAdapter;
                if (rechargeTypeAdapter3 != null) {
                    rechargeTypeAdapter3.setEnableLoadMore(false);
                    RechargeTypeAdapter rechargeTypeAdapter4 = this.rechargeTypeAdapter;
                    if (rechargeTypeAdapter4 != null) {
                        rechargeTypeAdapter4.setRechargeTypeListener(new RechargeTypeAdapter.RechargeTypeListener() { // from class: com.one.tomato.ui.recharge.RechargeFragment$initRechargeTypeAdapter$1
                            @Override // com.one.tomato.adapter.RechargeTypeAdapter.RechargeTypeListener
                            public void onItemClick(RechargeTypeAndMoney itemData) {
                                Intrinsics.checkParameterIsNotNull(itemData, "itemData");
                                RechargeFragment.this.notifyRechargeMoneyAdapter(itemData);
                            }
                        });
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

    /* JADX INFO: Access modifiers changed from: private */
    public final void initRechargeMoneyAdapter(RechargeTypeAndMoney rechargeTypeAndMoney) {
        RecyclerView recyclerView_money = (RecyclerView) _$_findCachedViewById(R$id.recyclerView_money);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView_money, "recyclerView_money");
        recyclerView_money.setLayoutManager(new BaseLinearLayoutManager(getMContext(), 1, false));
        this.rechargeMoneyAdapter = new RechargeMoneyAdapter(getMContext(), (RecyclerView) _$_findCachedViewById(R$id.recyclerView_money));
        RecyclerView recyclerView_money2 = (RecyclerView) _$_findCachedViewById(R$id.recyclerView_money);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView_money2, "recyclerView_money");
        RechargeMoneyAdapter rechargeMoneyAdapter = this.rechargeMoneyAdapter;
        if (rechargeMoneyAdapter != null) {
            recyclerView_money2.setAdapter(rechargeMoneyAdapter);
            notifyRechargeMoneyAdapter(rechargeTypeAndMoney);
            return;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rechargeMoneyAdapter");
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyRechargeMoneyAdapter(RechargeTypeAndMoney rechargeTypeAndMoney) {
        RechargeMoneyAdapter rechargeMoneyAdapter = this.rechargeMoneyAdapter;
        if (rechargeMoneyAdapter != null) {
            rechargeMoneyAdapter.setSelectPosition(0);
            RechargeMoneyAdapter rechargeMoneyAdapter2 = this.rechargeMoneyAdapter;
            if (rechargeMoneyAdapter2 != null) {
                rechargeMoneyAdapter2.setNewData(rechargeTypeAndMoney.rechargeFaceList);
                RechargeMoneyAdapter rechargeMoneyAdapter3 = this.rechargeMoneyAdapter;
                if (rechargeMoneyAdapter3 != null) {
                    rechargeMoneyAdapter3.setEnableLoadMore(false);
                    ((NestedScrollView) _$_findCachedViewById(R$id.nestedScrollView)).scrollTo(0, 0);
                    if (Intrinsics.areEqual(rechargeTypeAndMoney.payMethod, RechargeTypeAndMoney.RECHARGE_AGENT)) {
                        RelativeLayout rl_agent_order = (RelativeLayout) _$_findCachedViewById(R$id.rl_agent_order);
                        Intrinsics.checkExpressionValueIsNotNull(rl_agent_order, "rl_agent_order");
                        rl_agent_order.setVisibility(0);
                        LinearLayout ll_agent_tip = (LinearLayout) _$_findCachedViewById(R$id.ll_agent_tip);
                        Intrinsics.checkExpressionValueIsNotNull(ll_agent_tip, "ll_agent_tip");
                        ll_agent_tip.setVisibility(0);
                        LinearLayout ll_online_tip = (LinearLayout) _$_findCachedViewById(R$id.ll_online_tip);
                        Intrinsics.checkExpressionValueIsNotNull(ll_online_tip, "ll_online_tip");
                        ll_online_tip.setVisibility(8);
                        setProxyRechargeMessage();
                        return;
                    }
                    RelativeLayout rl_agent_order2 = (RelativeLayout) _$_findCachedViewById(R$id.rl_agent_order);
                    Intrinsics.checkExpressionValueIsNotNull(rl_agent_order2, "rl_agent_order");
                    rl_agent_order2.setVisibility(8);
                    LinearLayout ll_agent_tip2 = (LinearLayout) _$_findCachedViewById(R$id.ll_agent_tip);
                    Intrinsics.checkExpressionValueIsNotNull(ll_agent_tip2, "ll_agent_tip");
                    ll_agent_tip2.setVisibility(8);
                    LinearLayout ll_online_tip2 = (LinearLayout) _$_findCachedViewById(R$id.ll_online_tip);
                    Intrinsics.checkExpressionValueIsNotNull(ll_online_tip2, "ll_online_tip");
                    ll_online_tip2.setVisibility(0);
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
            final CustomAlertDialog customAlertDialog = new CustomAlertDialog(getMContext());
            customAlertDialog.setCanceledOnTouchOutside(true);
            customAlertDialog.setTitle(R.string.recharge_login_tip_title);
            customAlertDialog.setMessage(R.string.recharge_login_tip_message);
            customAlertDialog.setCancelButton(R.string.recharge_login_tip_cancel_btn, new View.OnClickListener() { // from class: com.one.tomato.ui.recharge.RechargeFragment$rechargeConfirmDialog$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Context mContext;
                    customAlertDialog.dismiss();
                    LoginActivity.Companion companion = LoginActivity.Companion;
                    mContext = RechargeFragment.this.getMContext();
                    if (mContext != null) {
                        companion.startActivity(mContext);
                    } else {
                        Intrinsics.throwNpe();
                        throw null;
                    }
                }
            });
            customAlertDialog.setConfirmButton(R.string.recharge_login_tip_confirm_btn, new View.OnClickListener() { // from class: com.one.tomato.ui.recharge.RechargeFragment$rechargeConfirmDialog$2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    customAlertDialog.dismiss();
                    RechargeFragment.this.startRecharge();
                }
            });
            return;
        }
        startRecharge();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startRecharge() {
        RechargeTypeAdapter rechargeTypeAdapter = this.rechargeTypeAdapter;
        if (rechargeTypeAdapter != null) {
            RechargeTypeAndMoney selectItem = rechargeTypeAdapter.getSelectItem();
            Intrinsics.checkExpressionValueIsNotNull(selectItem, "rechargeTypeAdapter.selectItem");
            RechargeMoneyAdapter rechargeMoneyAdapter = this.rechargeMoneyAdapter;
            if (rechargeMoneyAdapter != null) {
                RechargeTypeAndMoney.RechargeMoney selectItem2 = rechargeMoneyAdapter.getSelectItem();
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
            linkedHashMap.put("settingId", Integer.valueOf(rechargeMoney.id));
            Security security = Security.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(security, "Security.getInstance()");
            linkedHashMap.put("metadata", security.getSec());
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

    /* JADX INFO: Access modifiers changed from: private */
    public final void openPayPlatform(String str) {
        String decrypt = RSAEncrypt.decrypt(str);
        String tag = getTAG();
        LogUtil.e(tag, "url>>" + str);
        String tag2 = getTAG();
        LogUtil.e(tag2, "decodeUrl>>" + decrypt);
        AppUtil.startBrowseView(decrypt);
    }

    private final void confirmOnlineOrder() {
        if (this.rechargeOrder != null && !this.isQuery) {
            this.isQuery = true;
            showWaitingDialog();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("memberId", Integer.valueOf(DBUtil.getMemberId()));
            RechargeOrder rechargeOrder = this.rechargeOrder;
            linkedHashMap.put("orderId", rechargeOrder != null ? rechargeOrder.getOrderId() : null);
            ApiImplService.Companion.getApiImplService().requestRechargeOnlineConfirm(linkedHashMap).compose(RxUtils.schedulersTransformer()).subscribe(new ApiDisposableObserver<RechargeOrderConfirm>() { // from class: com.one.tomato.ui.recharge.RechargeFragment$confirmOnlineOrder$1
                public void onResult(RechargeOrderConfirm confirm) {
                    Context mContext;
                    String str;
                    Intrinsics.checkParameterIsNotNull(confirm, "confirm");
                    RechargeFragment.this.isGoPay = false;
                    RechargeFragment.this.isQuery = false;
                    RechargeFragment.this.hideWaitingDialog();
                    if (confirm.getStatus() == 1) {
                        ToastUtil.showCenterToast((int) R.string.recharge_success_message);
                        str = RechargeFragment.this.businessType;
                        if (Intrinsics.areEqual(str, RechargeFragment.Companion.getBUSINESS_TYPE_PURSE())) {
                            FragmentActivity activity = RechargeFragment.this.getActivity();
                            if (activity != null) {
                                ((RechargeActivity) activity).getRechargeAccountBalance();
                                return;
                            }
                            throw new TypeCastException("null cannot be cast to non-null type com.one.tomato.ui.recharge.RechargeActivity");
                        }
                    } else if (confirm.getStatus() == 0) {
                        mContext = RechargeFragment.this.getMContext();
                        final CustomAlertDialog customAlertDialog = new CustomAlertDialog(mContext);
                        customAlertDialog.bottomButtonVisiblity(2);
                        customAlertDialog.setTitle(AppUtil.getString(R.string.common_notify));
                        customAlertDialog.setMessage(AppUtil.getString(R.string.recharge_order_delay));
                        customAlertDialog.setConfirmButton(AppUtil.getString(R.string.common_dialog_ok), new View.OnClickListener() { // from class: com.one.tomato.ui.recharge.RechargeFragment$confirmOnlineOrder$1$onResult$1
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                CustomAlertDialog.this.dismiss();
                            }
                        });
                    } else if (confirm.getStatus() == 2) {
                        ToastUtil.showCenterToast((int) R.string.recharge_fail_message);
                        RechargeFragment.this.showRechargeFailDialog();
                    }
                }

                @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
                public void onResultError(ResponseThrowable e) {
                    Intrinsics.checkParameterIsNotNull(e, "e");
                    RechargeFragment.this.isGoPay = false;
                    RechargeFragment.this.isQuery = false;
                    RechargeFragment.this.hideWaitingDialog();
                    RechargeFragment.this.showRechargeFailDialog();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showRechargeFailDialog() {
        final CustomAlertDialog customAlertDialog = new CustomAlertDialog(getMContext());
        customAlertDialog.bottomButtonVisiblity(2);
        customAlertDialog.setTitle(R.string.common_notify);
        customAlertDialog.setMessage(getResources().getString(R.string.recharge_order_query_fail_message));
        customAlertDialog.setConfirmButtonBackgroundRes(R.drawable.common_selector_solid_corner30_coloraccent);
        customAlertDialog.setConfirmButtonTextColor(R.color.white);
        customAlertDialog.setConfirmButton(R.string.common_confirm, new View.OnClickListener() { // from class: com.one.tomato.ui.recharge.RechargeFragment$showRechargeFailDialog$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CustomAlertDialog.this.dismiss();
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x014e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void setProxyRechargeMessage() {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        JSONException e;
        JSONException e2;
        LinearLayout liner_show_have_message_and_order = (LinearLayout) _$_findCachedViewById(R$id.liner_show_have_message_and_order);
        Intrinsics.checkExpressionValueIsNotNull(liner_show_have_message_and_order, "liner_show_have_message_and_order");
        liner_show_have_message_and_order.setVisibility(8);
        if (this.jcParameter != null) {
            StringBuilder sb = new StringBuilder();
            DomainServer domainServer = DomainServer.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(domainServer, "DomainServer.getInstance()");
            sb.append(domainServer.getJCUrl());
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
                    if (jSONObject == null) {
                    }
                }
            } catch (JSONException e4) {
                e2 = e4;
                jSONObject = null;
            }
            MediaType parse2 = MediaType.parse("application/json");
            if (jSONObject == null) {
                RequestBody body = RequestBody.create(parse2, jSONObject.toString());
                Intrinsics.checkExpressionValueIsNotNull(body, "body");
                ApiImplService.Companion.getApiImplService().requestJCOrders(sb2 + "/application/public/order/list", body).compose(RxUtils.schedulersTransformer()).subscribe(new Observer<JCOrderRecord>() { // from class: com.one.tomato.ui.recharge.RechargeFragment$setProxyRechargeMessage$1$1
                    @Override // io.reactivex.Observer
                    public void onComplete() {
                    }

                    @Override // io.reactivex.Observer
                    public void onError(Throwable e5) {
                        Intrinsics.checkParameterIsNotNull(e5, "e");
                    }

                    @Override // io.reactivex.Observer
                    public void onSubscribe(Disposable d) {
                        Intrinsics.checkParameterIsNotNull(d, "d");
                    }

                    public void onNext(JCOrderRecord jcOrderRecord) {
                        Intrinsics.checkParameterIsNotNull(jcOrderRecord, "jcOrderRecord");
                        ArrayList<JCOrderRecord.ListBean> arrayList = jcOrderRecord.data;
                        if (arrayList != null && !arrayList.isEmpty()) {
                            Iterator<JCOrderRecord.ListBean> it2 = jcOrderRecord.data.iterator();
                            while (it2.hasNext()) {
                                if (it2.next().status == 1) {
                                    LinearLayout liner_show_have_message_and_order2 = (LinearLayout) RechargeFragment.this._$_findCachedViewById(R$id.liner_show_have_message_and_order);
                                    Intrinsics.checkExpressionValueIsNotNull(liner_show_have_message_and_order2, "liner_show_have_message_and_order");
                                    liner_show_have_message_and_order2.setVisibility(0);
                                    TextView text_have_message = (TextView) RechargeFragment.this._$_findCachedViewById(R$id.text_have_message);
                                    Intrinsics.checkExpressionValueIsNotNull(text_have_message, "text_have_message");
                                    text_have_message.setText(AppUtil.getString(R.string.agent_order_nodone));
                                    return;
                                }
                            }
                        }
                    }
                });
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
                        if (jSONObject2 == null) {
                        }
                    }
                } catch (JSONException e6) {
                    e = e6;
                    jSONObject2 = null;
                }
                MediaType parse32 = MediaType.parse("application/json");
                if (jSONObject2 == null) {
                    RequestBody body2 = RequestBody.create(parse32, jSONObject2.toString());
                    Intrinsics.checkExpressionValueIsNotNull(body2, "body");
                    ApiImplService.Companion.getApiImplService().requestJCOrderMsg(sb2 + "/application/public/message/get", body2).compose(RxUtils.schedulersTransformer()).subscribe(new Observer<JCOrderMsg>() { // from class: com.one.tomato.ui.recharge.RechargeFragment$setProxyRechargeMessage$2$1
                        @Override // io.reactivex.Observer
                        public void onComplete() {
                        }

                        @Override // io.reactivex.Observer
                        public void onError(Throwable e7) {
                            Intrinsics.checkParameterIsNotNull(e7, "e");
                        }

                        @Override // io.reactivex.Observer
                        public void onSubscribe(Disposable d) {
                            Intrinsics.checkParameterIsNotNull(d, "d");
                        }

                        public void onNext(JCOrderMsg bean) {
                            Intrinsics.checkParameterIsNotNull(bean, "bean");
                            if (bean.msg.messageCount > 0) {
                                LinearLayout liner_show_have_message_and_order2 = (LinearLayout) RechargeFragment.this._$_findCachedViewById(R$id.liner_show_have_message_and_order);
                                Intrinsics.checkExpressionValueIsNotNull(liner_show_have_message_and_order2, "liner_show_have_message_and_order");
                                liner_show_have_message_and_order2.setVisibility(0);
                                TextView text_have_message = (TextView) RechargeFragment.this._$_findCachedViewById(R$id.text_have_message);
                                Intrinsics.checkExpressionValueIsNotNull(text_have_message, "text_have_message");
                                text_have_message.setText(AppUtil.getString(R.string.agent_order_new_message));
                            }
                        }
                    });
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

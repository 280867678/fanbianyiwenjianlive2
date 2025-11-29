package com.one.tomato.mvp.p080ui.vip.p081ui;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.support.constraint.ConstraintLayout;
import android.support.p005v7.widget.RecyclerView;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.eclipsesource.p057v8.Platform;
import com.google.gson.Gson;
import com.one.tomato.R$id;
import com.one.tomato.dialog.CustomAlertDialog;
import com.one.tomato.dialog.VipFixDialog;
import com.one.tomato.dialog.VipRechargeDialog;
import com.one.tomato.entity.ImageBean;
import com.one.tomato.entity.RechargeAccount;
import com.one.tomato.entity.RechargeOrder;
import com.one.tomato.entity.RechargeTypeAndMoney;
import com.one.tomato.entity.RecommentActivity;
import com.one.tomato.entity.VipPackage;
import com.one.tomato.entity.VipRight;
import com.one.tomato.entity.p079db.SystemParam;
import com.one.tomato.entity.p079db.UserInfo;
import com.one.tomato.mvp.base.BaseApplication;
import com.one.tomato.mvp.base.presenter.MvpBasePresenter;
import com.one.tomato.mvp.base.view.IBaseView;
import com.one.tomato.mvp.base.view.MvpBaseActivity;
import com.one.tomato.mvp.net.ApiImplService;
import com.one.tomato.thirdpart.pictureselector.FullyGridLayoutManager;
import com.one.tomato.thirdpart.recyclerview.BaseLinearLayoutManager;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.DBUtil;
import com.one.tomato.utils.DeviceInfoUtil;
import com.one.tomato.utils.ImmersionBarUtil;
import com.one.tomato.utils.LogUtil;
import com.one.tomato.utils.RxUtils;
import com.one.tomato.utils.ViewUtil;
import com.one.tomato.utils.image.ImageLoaderUtil;
import com.one.tomato.utils.post.VideoDownloadCountUtils;
import com.security.sdk.open.RSAEncrypt;
import com.security.sdk.open.Security;
import com.totfq.liverr.R;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.vip.ui.VipActivity */
/* compiled from: VipActivity.kt */
public final class VipActivity extends MvpBaseActivity<IBaseView, MvpBasePresenter<IBaseView>> {
    public static final Companion Companion = new Companion(null);
    private HashMap _$_findViewCache;
    private int buildingGirlThreshold;
    private float endX;
    private boolean isGoPay;
    private boolean isQuery;
    private int packageSelect;
    private RechargeAccount rechargeAccount;
    private VipRechargeDialog rechargeDialog;
    private RechargeOrder rechargeOrder;
    private RecommentActivity recommentActivity;
    private SystemParam systemParam;
    private VipPackage vipPackage;

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public int createLayoutView() {
        return R.layout.activity_vip;
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public MvpBasePresenter<IBaseView> createPresenter() {
        return null;
    }

    /* renamed from: com.one.tomato.mvp.ui.vip.ui.VipActivity$Companion */
    /* compiled from: VipActivity.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void startActivity(Context context) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intent intent = new Intent();
            intent.setClass(context, VipActivity.class);
            context.startActivity(intent);
        }
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initView() {
        ImmersionBarUtil.init(this, (int) R.id.cl_title);
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initData() {
        initVipData();
        initVipRight();
        addListener();
        requestData();
    }

    private final void initVipData() {
        this.systemParam = DBUtil.getSystemParam();
        Gson gson = BaseApplication.getGson();
        SystemParam systemParam2 = this.systemParam;
        this.recommentActivity = (RecommentActivity) gson.fromJson(systemParam2 != null ? systemParam2.activityJson : null, RecommentActivity.class);
        SystemParam systemParam3 = this.systemParam;
        this.buildingGirlThreshold = systemParam3 != null ? systemParam3.buildingGirlThreshold : 4;
        if (this.buildingGirlThreshold == 0) {
            this.buildingGirlThreshold = 4;
        }
        UserInfo userInfo = DBUtil.getUserInfo();
        Intrinsics.checkExpressionValueIsNotNull(userInfo, "userInfo");
        ImageLoaderUtil.loadHeadImage(this, (ImageView) _$_findCachedViewById(R$id.iv_head), new ImageBean(userInfo.getAvatar()));
        ((TextView) _$_findCachedViewById(R$id.tv_user_name)).setText(userInfo.getName());
        if (Intrinsics.compare(userInfo.getVipType(), 0) == 1) {
            int vipType = userInfo.getVipType();
            if (vipType == 1) {
                ((TextView) _$_findCachedViewById(R$id.tv_user_vip_status)).setText(R.string.vip_package_agent);
                ((TextView) _$_findCachedViewById(R$id.tv_user_vip_expire)).setText(AppUtil.getString(R.string.vip_status_expire_suffix) + AppUtil.getString(R.string.vip_status_expire_forever));
                TextView textView = (TextView) _$_findCachedViewById(R$id.tv_money);
                Intrinsics.checkExpressionValueIsNotNull(textView, "tv_money");
                textView.setVisibility(8);
                TextView textView2 = (TextView) _$_findCachedViewById(R$id.tv_open_vip);
                Intrinsics.checkExpressionValueIsNotNull(textView2, "tv_open_vip");
                textView2.setVisibility(8);
                TextView textView3 = (TextView) _$_findCachedViewById(R$id.tv_vip_forever);
                Intrinsics.checkExpressionValueIsNotNull(textView3, "tv_vip_forever");
                textView3.setVisibility(0);
                ImageView imageView = (ImageView) _$_findCachedViewById(R$id.iv_user_vip_status);
                if (imageView != null) {
                    imageView.setImageResource(R.drawable.vip_status_foever);
                }
                ImageView imageView2 = (ImageView) _$_findCachedViewById(R$id.iv_vip_bg);
                if (imageView2 != null) {
                    imageView2.setImageResource(R.drawable.vip_status_bg_foever);
                }
            } else if (vipType == 3) {
                ImageView imageView3 = (ImageView) _$_findCachedViewById(R$id.iv_user_vip_status);
                if (imageView3 != null) {
                    imageView3.setImageResource(R.drawable.vip_status_3_moth);
                }
                ImageView imageView4 = (ImageView) _$_findCachedViewById(R$id.iv_vip_bg);
                if (imageView4 != null) {
                    imageView4.setImageResource(R.drawable.vip_status_bg_3_moth);
                }
                ((TextView) _$_findCachedViewById(R$id.tv_user_vip_status)).setText(getString(R.string.vip_3_moth));
                ((TextView) _$_findCachedViewById(R$id.tv_user_vip_expire)).setText(AppUtil.getString(R.string.vip_status_expire_suffix) + AppUtil.getString(R.string.vip_status_expire_time, userInfo.getExpireTime()));
            } else if (vipType == 4) {
                ImageView imageView5 = (ImageView) _$_findCachedViewById(R$id.iv_user_vip_status);
                if (imageView5 != null) {
                    imageView5.setImageResource(R.drawable.vip_status_year);
                }
                ImageView imageView6 = (ImageView) _$_findCachedViewById(R$id.iv_vip_bg);
                if (imageView6 != null) {
                    imageView6.setImageResource(R.drawable.vip_status_bg_year);
                }
                ((TextView) _$_findCachedViewById(R$id.tv_user_vip_status)).setText(getString(R.string.vip_year));
                ((TextView) _$_findCachedViewById(R$id.tv_user_vip_expire)).setText(AppUtil.getString(R.string.vip_status_expire_suffix) + AppUtil.getString(R.string.vip_status_expire_time, userInfo.getExpireTime()));
            } else if (vipType != 5) {
                ImageView imageView7 = (ImageView) _$_findCachedViewById(R$id.iv_user_vip_status);
                if (imageView7 != null) {
                    imageView7.setImageResource(R.drawable.vip_status_nomal);
                }
                ImageView imageView8 = (ImageView) _$_findCachedViewById(R$id.iv_vip_bg);
                if (imageView8 != null) {
                    imageView8.setImageResource(R.drawable.vip_status_bg_nomal);
                }
                ((TextView) _$_findCachedViewById(R$id.tv_user_vip_status)).setText(getString(R.string.vip_moth));
                ((TextView) _$_findCachedViewById(R$id.tv_user_vip_expire)).setText(AppUtil.getString(R.string.vip_status_expire_suffix) + AppUtil.getString(R.string.vip_status_expire_time, userInfo.getExpireTime()));
            } else {
                ImageView imageView9 = (ImageView) _$_findCachedViewById(R$id.iv_user_vip_status);
                if (imageView9 != null) {
                    imageView9.setImageResource(R.drawable.vip_status_half);
                }
                ImageView imageView10 = (ImageView) _$_findCachedViewById(R$id.iv_vip_bg);
                if (imageView10 != null) {
                    imageView10.setImageResource(R.drawable.vip_status_bg_half);
                }
                ((TextView) _$_findCachedViewById(R$id.tv_user_vip_status)).setText(getString(R.string.vip_half_year));
                ((TextView) _$_findCachedViewById(R$id.tv_user_vip_expire)).setText(AppUtil.getString(R.string.vip_status_expire_suffix) + AppUtil.getString(R.string.vip_status_expire_time, userInfo.getExpireTime()));
            }
        } else {
            ((TextView) _$_findCachedViewById(R$id.tv_user_vip_status)).setText(R.string.vip_status_common_user);
            ((TextView) _$_findCachedViewById(R$id.tv_user_vip_expire)).setText(AppUtil.getString(R.string.vip_status_expire_suffix) + AppUtil.getString(R.string.vip_status_expire_not_ope));
        }
        if (Intrinsics.compare(userInfo.getVipType(), 0) == 1) {
            VideoDownloadCountUtils instance = VideoDownloadCountUtils.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(instance, "VideoDownloadCountUtils.getInstance()");
            if (Intrinsics.compare(instance.getVipSaveCount(), 0) == 0) {
                ViewUtil.initTextViewWithSpannableString((TextView) _$_findCachedViewById(R$id.tv_download_count), new String[]{AppUtil.getString(R.string.vip_free_save_local_count), "0", AppUtil.getString(R.string.vip_free_save_local_count_unit)}, new String[]{String.valueOf(Color.parseColor("#969696")), String.valueOf(Color.parseColor("#FF5252")), String.valueOf(Color.parseColor("#969696"))}, new String[]{"14", "14", "14"});
            } else {
                VideoDownloadCountUtils instance2 = VideoDownloadCountUtils.getInstance();
                Intrinsics.checkExpressionValueIsNotNull(instance2, "VideoDownloadCountUtils.getInstance()");
                ViewUtil.initTextViewWithSpannableString((TextView) _$_findCachedViewById(R$id.tv_download_count), new String[]{AppUtil.getString(R.string.vip_free_save_local_count), String.valueOf(instance2.getVipSaveCount()), AppUtil.getString(R.string.vip_free_save_local_count_unit)}, new String[]{String.valueOf(Color.parseColor("#323232")), String.valueOf(Color.parseColor("#323232")), String.valueOf(Color.parseColor("#323232"))}, new String[]{"14", "14", "14"});
            }
        } else {
            ViewUtil.initTextViewWithSpannableString((TextView) _$_findCachedViewById(R$id.tv_download_count), new String[]{AppUtil.getString(R.string.vip_free_save_local_count), "0", AppUtil.getString(R.string.vip_free_save_local_count_unit)}, new String[]{String.valueOf(Color.parseColor("#969696")), String.valueOf(Color.parseColor("#969696")), String.valueOf(Color.parseColor("#969696"))}, new String[]{"14", "14", "14"});
            ((TextView) _$_findCachedViewById(R$id.tv_download_count)).setTextColor(getResources().getColor(R.color.text_light));
        }
        VipPackage vipPackage2 = this.vipPackage;
        updateSelectPackagePrice(vipPackage2 != null ? Integer.valueOf(vipPackage2.actualPrice) : 0);
    }

    private final void initVipRight() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new VipRight(R.drawable.vip_right_look_video, R.string.vip_power1));
        arrayList.add(new VipRight(R.drawable.vip_right_comment, R.string.vip_power2));
        arrayList.add(new VipRight(R.drawable.vip_right_tag, R.string.vip_power3));
        arrayList.add(new VipRight(R.drawable.vip_right_lf, R.string.vip_power4));
        VipActivity$initVipRight$adapter$1 vipActivity$initVipRight$adapter$1 = new VipActivity$initVipRight$adapter$1(this, arrayList, getMContext(), R.layout.item_vip_right, arrayList, (RecyclerView) _$_findCachedViewById(R$id.recyclerView_vip));
        ((RecyclerView) _$_findCachedViewById(R$id.recyclerView_vip)).setLayoutManager(new FullyGridLayoutManager(getMContext(), 4));
        ((RecyclerView) _$_findCachedViewById(R$id.recyclerView_vip)).setAdapter(vipActivity$initVipRight$adapter$1);
        vipActivity$initVipRight$adapter$1.setEnableLoadMore(false);
    }

    private final void addListener() {
        ((ImageView) _$_findCachedViewById(R$id.back)).setOnClickListener(new VipActivity$addListener$1(this));
        ((TextView) _$_findCachedViewById(R$id.tv_vip_history)).setOnClickListener(new VipActivity$addListener$2(this));
        ((ConstraintLayout) _$_findCachedViewById(R$id.card_vip)).setOnClickListener(new VipActivity$addListener$3(this));
        ((TextView) _$_findCachedViewById(R$id.tv_open_vip)).setOnClickListener(new VipActivity$addListener$4(this));
        ((TextView) _$_findCachedViewById(R$id.tv_order_history)).setOnClickListener(new VipActivity$addListener$5(this));
        ((TextView) _$_findCachedViewById(R$id.tv_order_feedback)).setOnClickListener(new VipActivity$addListener$6(this));
    }

    /* access modifiers changed from: private */
    public final void requestData() {
        getRechargeAccountBalance();
        requestVipPackage();
    }

    private final void getRechargeAccountBalance() {
        ApiImplService.Companion.getApiImplService().requestRechargeAccount(DBUtil.getMemberId()).compose(RxUtils.schedulersTransformer()).subscribe(new VipActivity$getRechargeAccountBalance$1(this));
    }

    private final void requestVipPackage() {
        showWaitingDialog();
        ApiImplService.Companion.getApiImplService().requestVipPackage().compose(RxUtils.schedulersTransformer()).compose(RxUtils.bindToLifecycler((RxAppCompatActivity) this)).subscribe(new VipActivity$requestVipPackage$1(this));
    }

    /* access modifiers changed from: private */
    public final void initVipPackage(ArrayList<VipPackage> arrayList, boolean z) {
        hideWaitingDialog();
        UserInfo userInfo = DBUtil.getUserInfo();
        if (arrayList != null) {
            this.packageSelect = 0;
        }
        VipActivity$initVipPackage$adapter$1 vipActivity$initVipPackage$adapter$1 = new VipActivity$initVipPackage$adapter$1(this, userInfo, arrayList, getMContext(), R.layout.item_vip_package, arrayList, (RecyclerView) _$_findCachedViewById(R$id.recyclerView_vip));
        ((RecyclerView) _$_findCachedViewById(R$id.recyclerView_package)).setLayoutManager(new BaseLinearLayoutManager(getMContext(), 0, false));
        ((RecyclerView) _$_findCachedViewById(R$id.recyclerView_package)).setAdapter(vipActivity$initVipPackage$adapter$1);
        vipActivity$initVipPackage$adapter$1.setEnableLoadMore(false);
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R$id.recyclerView_package);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView_package");
        recyclerView.setNestedScrollingEnabled(false);
        Integer num = null;
        if (!z) {
            vipActivity$initVipPackage$adapter$1.setEmptyViewState(1, null);
        } else if (arrayList != null) {
            this.vipPackage = arrayList.get(this.packageSelect);
            VipPackage vipPackage2 = this.vipPackage;
            if (vipPackage2 != null) {
                num = Integer.valueOf(vipPackage2.actualPrice);
            }
            updateSelectPackagePrice(num);
        }
        RecyclerView recyclerView2 = (RecyclerView) _$_findCachedViewById(R$id.recyclerView_package);
        if (recyclerView2 != null) {
            recyclerView2.addOnScrollListener(new VipActivity$initVipPackage$3(this));
        }
    }

    /* access modifiers changed from: private */
    public final void updateSelectPackagePrice(Integer num) {
        TextView textView = (TextView) _$_findCachedViewById(R$id.tv_money);
        String[] strArr = new String[2];
        strArr[0] = AppUtil.getString(R.string.vip_money_total);
        Object[] objArr = new Object[1];
        objArr[0] = num != null ? Integer.valueOf(num.intValue() / 100) : null;
        strArr[1] = AppUtil.getString(R.string.vip_money_cur, objArr);
        ViewUtil.initTextViewWithSpannableString(textView, strArr, new String[]{String.valueOf(Color.parseColor("#646464")), String.valueOf(Color.parseColor("#C88717"))}, new String[]{"16", "24"});
    }

    /* access modifiers changed from: private */
    public final void showRechargeTypeDialog() {
        VipRechargeDialog vipRechargeDialog = this.rechargeDialog;
        if (vipRechargeDialog == null) {
            this.rechargeDialog = new VipRechargeDialog(this, this.rechargeAccount);
        } else if (vipRechargeDialog != null) {
            vipRechargeDialog.show();
        }
        VipRechargeDialog vipRechargeDialog2 = this.rechargeDialog;
        if (vipRechargeDialog2 != null) {
            vipRechargeDialog2.setVipPackage(this.vipPackage);
        }
        VipRechargeDialog vipRechargeDialog3 = this.rechargeDialog;
        if (vipRechargeDialog3 != null) {
            vipRechargeDialog3.setVipRechargeDialogListener(new VipActivity$showRechargeTypeDialog$1(this));
        }
    }

    /* access modifiers changed from: private */
    public final void requestRechargeByPurse() {
        showWaitingDialog();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("memberId", Integer.valueOf(DBUtil.getMemberId()));
        VipPackage vipPackage2 = this.vipPackage;
        linkedHashMap.put("packageId", vipPackage2 != null ? Integer.valueOf(vipPackage2.f1764id) : null);
        ApiImplService.Companion.getApiImplService().requestRechargeByPurse(linkedHashMap).compose(RxUtils.bindToLifecycler((RxAppCompatActivity) this)).compose(RxUtils.schedulersTransformer()).subscribe(new VipActivity$requestRechargeByPurse$1(this));
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity, com.one.tomato.net.LoginResponseObserver
    public void onLoginSuccess() {
        super.onLoginSuccess();
        hideWaitingDialog();
        getRechargeAccountBalance();
        initVipData();
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity, com.one.tomato.net.LoginResponseObserver
    public void onLoginFail() {
        super.onLoginFail();
        hideWaitingDialog();
    }

    /* access modifiers changed from: private */
    public final void showRechargeFixDialog(VipPackage.PayType payType) {
        new VipFixDialog(this, this.vipPackage, payType).setVipFixDialogListener(new VipActivity$showRechargeFixDialog$1(this, payType));
    }

    /* access modifiers changed from: private */
    public final void requestRechargeOnline(VipPackage.PayType payType) {
        if (!Intrinsics.areEqual(RechargeTypeAndMoney.RECHARGE_PTPAY, payType.payType) || !AppUtil.showPtInstallDialog(getMContext())) {
            showWaitingDialog();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("memberId", Integer.valueOf(DBUtil.getMemberId()));
            VipPackage vipPackage2 = this.vipPackage;
            linkedHashMap.put("settingId", vipPackage2 != null ? Integer.valueOf(vipPackage2.f1764id) : null);
            Security instance = Security.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(instance, "Security.getInstance()");
            linkedHashMap.put("metadata", instance.getSec());
            linkedHashMap.put("payType", payType.payType);
            linkedHashMap.put("platform", Platform.ANDROID);
            linkedHashMap.put("deviceNo", DeviceInfoUtil.getUniqueDeviceID());
            if (payType.walletAmount > 0) {
                linkedHashMap.put("orderCode", "P004");
                linkedHashMap.put("walletAmount", Integer.valueOf(payType.walletAmount));
            } else {
                linkedHashMap.put("orderCode", "P002");
            }
            if (Intrinsics.areEqual(RechargeTypeAndMoney.RECHARGE_PTPAY, payType.payType)) {
                linkedHashMap.put("redirectUrl", "tomato://pt/recharge/vip");
            }
            ApiImplService.Companion.getApiImplService().requestRechargeOnline(linkedHashMap).compose(RxUtils.bindToLifecycler((RxAppCompatActivity) this)).compose(RxUtils.schedulersTransformer()).subscribe(new VipActivity$requestRechargeOnline$1(this, payType));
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

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, android.support.p002v4.app.FragmentActivity
    public void onResume() {
        super.onResume();
        if (this.isGoPay) {
            confirmOnlineOrder();
        }
    }

    private final void confirmOnlineOrder() {
        if (this.rechargeOrder != null && !this.isQuery) {
            this.isQuery = true;
            showWaitingDialog();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("memberId", Integer.valueOf(DBUtil.getMemberId()));
            RechargeOrder rechargeOrder2 = this.rechargeOrder;
            linkedHashMap.put("orderId", rechargeOrder2 != null ? rechargeOrder2.getOrderId() : null);
            ApiImplService.Companion.getApiImplService().requestRechargeOnlineConfirm(linkedHashMap).compose(RxUtils.bindToLifecycler((RxAppCompatActivity) this)).compose(RxUtils.schedulersTransformer()).subscribe(new VipActivity$confirmOnlineOrder$1(this));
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
        customAlertDialog.setConfirmButton(R.string.common_confirm, new VipActivity$showRechargeFailDialog$1(customAlertDialog));
    }
}

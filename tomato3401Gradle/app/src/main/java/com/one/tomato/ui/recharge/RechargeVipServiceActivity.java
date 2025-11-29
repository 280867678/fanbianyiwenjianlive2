package com.one.tomato.ui.recharge;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.broccoli.bh.R;
import com.one.tomato.R$id;
import com.one.tomato.entity.VipService;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import com.one.tomato.mvp.base.presenter.MvpBasePresenter;
import com.one.tomato.mvp.base.view.IBaseView;
import com.one.tomato.mvp.base.view.MvpBaseActivity;
import com.one.tomato.mvp.net.ApiImplService;
import com.one.tomato.thirdpart.jc.JCRechargeUtil;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.DBUtil;
import com.one.tomato.utils.RxUtils;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RechargeVipServiceActivity.kt */
/* loaded from: classes3.dex */
public final class RechargeVipServiceActivity extends MvpBaseActivity<IBaseView, MvpBasePresenter<IBaseView>> {
    public static final Companion Companion = new Companion(null);
    private HashMap _$_findViewCache;
    private VipService vipService;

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
        return R.layout.activity_recharge_vip_service;
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public MvpBasePresenter<IBaseView> createPresenter() {
        return null;
    }

    /* compiled from: RechargeVipServiceActivity.kt */
    /* loaded from: classes3.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void startActivity(Context context) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intent intent = new Intent();
            intent.setClass(context, RechargeVipServiceActivity.class);
            context.startActivity(intent);
        }
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initView() {
        initTitleBar();
        TextView titleTV = getTitleTV();
        if (titleTV != null) {
            titleTV.setText(R.string.recharge_vip_service_title);
        }
        ((LinearLayout) _$_findCachedViewById(R$id.ll_pt)).setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.ui.recharge.RechargeVipServiceActivity$initView$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VipService vipService;
                vipService = RechargeVipServiceActivity.this.vipService;
                AppUtil.startBrowseView(vipService != null ? vipService.ecsPTLink : null);
            }
        });
        ((LinearLayout) _$_findCachedViewById(R$id.ll_jc)).setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.ui.recharge.RechargeVipServiceActivity$initView$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Context mContext;
                mContext = RechargeVipServiceActivity.this.getMContext();
                JCRechargeUtil.startVipRechargeHelp(mContext);
            }
        });
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initData() {
        requestVipService();
    }

    private final void requestVipService() {
        VipService vipService = this.vipService;
        if (vipService == null) {
            showWaitingDialog();
            ApiImplService.Companion.getApiImplService().requestVipService(DBUtil.getMemberId()).compose(RxUtils.schedulersTransformer()).subscribe(new ApiDisposableObserver<VipService>() { // from class: com.one.tomato.ui.recharge.RechargeVipServiceActivity$requestVipService$1
                public void onResult(VipService vipService2) {
                    RechargeVipServiceActivity.this.hideWaitingDialog();
                    RechargeVipServiceActivity.this.vipService = vipService2;
                    RechargeVipServiceActivity.this.setVipServiceTip(vipService2);
                }

                @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
                public void onResultError(ResponseThrowable responseThrowable) {
                    RechargeVipServiceActivity.this.hideWaitingDialog();
                }
            });
            return;
        }
        setVipServiceTip(vipService);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setVipServiceTip(VipService vipService) {
        ((TextView) _$_findCachedViewById(R$id.tv_tip_content)).setText(vipService != null ? vipService.ecsTip1 : null);
    }
}

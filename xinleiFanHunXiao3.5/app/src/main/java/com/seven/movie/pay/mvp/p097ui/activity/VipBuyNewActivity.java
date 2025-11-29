package com.seven.movie.pay.mvp.p097ui.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.pay.C5080R;
import com.seven.movie.pay.mvp.contract.VipBuyNewContract;
import com.seven.movie.pay.mvp.p097ui.fragment.SVipBuyFragment;
import com.seven.movie.pay.mvp.p097ui.fragment.VipBuyNewFragment;
import com.seven.movie.pay.mvp.p097ui.fragment.WalletBuyFragment;
import com.seven.movie.pay.mvp.presenter.VipBuyNewPresenter;
import com.seven.movie.pay.p096di.component.DaggerVipBuyNewComponent;
import com.seven.movie.pay.p096di.module.VipBuyNewModule;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Route(path = RouterHub.PAY_VIP)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u000b\u001a\u00020\fH\u0014J\b\u0010\r\u001a\u00020\u000eH\u0014J\u0006\u0010\u000f\u001a\u00020\u000eJ\b\u0010\u0010\u001a\u00020\u000eH\u0014J\b\u0010\u0011\u001a\u00020\u000eH\u0016J\u0010\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u0015"}, m104d2 = {"Lcom/seven/movie/pay/mvp/ui/activity/VipBuyNewActivity;", "Lcom/seven/movie/common/base/HLWBaseActivity;", "Lcom/seven/movie/pay/mvp/presenter/VipBuyNewPresenter;", "Lcom/seven/movie/pay/mvp/contract/VipBuyNewContract$View;", "()V", "vipBuyFragment", "Lcom/seven/movie/pay/mvp/ui/fragment/SVipBuyFragment;", "getVipBuyFragment", "()Lcom/seven/movie/pay/mvp/ui/fragment/SVipBuyFragment;", "setVipBuyFragment", "(Lcom/seven/movie/pay/mvp/ui/fragment/SVipBuyFragment;)V", "getLayoutId", "", "initTitleBarView", "", "initView", "initWidget", "killMyself", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "module_pay_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.pay.mvp.ui.activity.VipBuyNewActivity */
/* loaded from: classes2.dex */
public final class VipBuyNewActivity extends HLWBaseActivity<VipBuyNewPresenter> implements VipBuyNewContract.View {
    private HashMap _$_findViewCache;
    @NotNull
    public SVipBuyFragment vipBuyFragment;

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
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @NotNull
    public final SVipBuyFragment getVipBuyFragment() {
        SVipBuyFragment sVipBuyFragment = this.vipBuyFragment;
        if (sVipBuyFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vipBuyFragment");
        }
        return sVipBuyFragment;
    }

    public final void setVipBuyFragment(@NotNull SVipBuyFragment sVipBuyFragment) {
        Intrinsics.checkNotNullParameter(sVipBuyFragment, "<set-?>");
        this.vipBuyFragment = sVipBuyFragment;
    }

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerVipBuyNewComponent.builder().appComponent(appComponent).vipBuyNewModule(new VipBuyNewModule(this)).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C5080R.C5087layout.activity_vip_buy_new;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasNoTitle();
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void killMyself() {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        initView();
    }

    public final void initView() {
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "intent");
        Bundle extras = intent.getExtras();
        Integer valueOf = extras != null ? Integer.valueOf(extras.getInt("type")) : null;
        if (valueOf != null && valueOf.intValue() == 4) {
            this.vipBuyFragment = new WalletBuyFragment();
        } else {
            this.vipBuyFragment = new VipBuyNewFragment();
        }
        Intrinsics.checkNotNull(extras);
        extras.putBoolean(ApiConstant.IS_ACTIVITY, true);
        SVipBuyFragment sVipBuyFragment = this.vipBuyFragment;
        if (sVipBuyFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vipBuyFragment");
        }
        sVipBuyFragment.setArguments(extras);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "supportFragmentManager");
        FragmentTransaction beginTransaction = supportFragmentManager.beginTransaction();
        Intrinsics.checkNotNullExpressionValue(beginTransaction, "mFragmentManager.beginTransaction()");
        int i = C5080R.C5085id.ll_fragment;
        SVipBuyFragment sVipBuyFragment2 = this.vipBuyFragment;
        if (sVipBuyFragment2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vipBuyFragment");
        }
        beginTransaction.add(i, sVipBuyFragment2);
        SVipBuyFragment sVipBuyFragment3 = this.vipBuyFragment;
        if (sVipBuyFragment3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vipBuyFragment");
        }
        beginTransaction.show(sVipBuyFragment3);
        beginTransaction.commitAllowingStateLoss();
    }
}

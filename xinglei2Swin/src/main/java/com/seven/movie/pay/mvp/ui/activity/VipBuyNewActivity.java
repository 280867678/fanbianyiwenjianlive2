package com.seven.movie.pay.mvp.ui.activity;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.pay.R;
import com.seven.movie.pay.di.component.DaggerVipBuyNewComponent;
import com.seven.movie.pay.di.module.VipBuyNewModule;
import com.seven.movie.pay.mvp.contract.VipBuyNewContract.View;
import com.seven.movie.pay.mvp.presenter.VipBuyNewPresenter;
import com.seven.movie.pay.mvp.ui.fragment.SVipBuyFragment;
import com.seven.movie.pay.mvp.ui.fragment.VipBuyNewFragment;
import com.seven.movie.pay.mvp.ui.fragment.WalletBuyFragment;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u000b\u001a\u00020\fH\u0014J\b\u0010\r\u001a\u00020\u000eH\u0014J\u0006\u0010\u000f\u001a\u00020\u000eJ\b\u0010\u0010\u001a\u00020\u000eH\u0014J\b\u0010\u0011\u001a\u00020\u000eH\u0016J\u0010\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016R\u001a\u0010\u0005\u001a\u00020\u0006X.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/seven/movie/pay/mvp/ui/activity/VipBuyNewActivity;", "Lcom/seven/movie/common/base/HLWBaseActivity;", "Lcom/seven/movie/pay/mvp/presenter/VipBuyNewPresenter;", "Lcom/seven/movie/pay/mvp/contract/VipBuyNewContract$View;", "()V", "vipBuyFragment", "Lcom/seven/movie/pay/mvp/ui/fragment/SVipBuyFragment;", "getVipBuyFragment", "()Lcom/seven/movie/pay/mvp/ui/fragment/SVipBuyFragment;", "setVipBuyFragment", "(Lcom/seven/movie/pay/mvp/ui/fragment/SVipBuyFragment;)V", "getLayoutId", "", "initTitleBarView", "", "initView", "initWidget", "killMyself", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "module_pay_hlwRelease"}, k = 1, mv = {1, 4, 0})
@Route(path = "/pay/VipBuyNewActivity")
public final class VipBuyNewActivity extends HLWBaseActivity<VipBuyNewPresenter> implements View {
    private HashMap _$_findViewCache;
    @NotNull
    public SVipBuyFragment vipBuyFragment;

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public android.view.View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        android.view.View view = (android.view.View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        view = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), view);
        return view;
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

    public void setupActivityComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerVipBuyNewComponent.builder().appComponent(appComponent).vipBuyNewModule(new VipBuyNewModule(this)).build().inject(this);
    }

    protected int getLayoutId() {
        return R.layout.activity_vip_buy_new;
    }

    protected void initTitleBarView() {
        this.mTitleBarView.hasNoTitle();
    }

    public void killMyself() {
        finish();
    }

    protected void initWidget() {
        super.initWidget();
        initView();
    }

    public final void initView() {
        Fragment fragment;
        String str;
        FragmentManager supportFragmentManager;
        FragmentTransaction beginTransaction;
        int i;
        Fragment fragment2;
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "intent");
        Bundle extras = intent.getExtras();
        Integer valueOf = extras != null ? Integer.valueOf(extras.getInt("type")) : null;
        if (valueOf != null) {
            if (valueOf.intValue() == 4) {
                this.vipBuyFragment = new WalletBuyFragment();
                Intrinsics.checkNotNull(extras);
                extras.putBoolean(ApiConstant.IS_ACTIVITY, true);
                fragment = this.vipBuyFragment;
                str = "vipBuyFragment";
                if (fragment == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(str);
                }
                fragment.setArguments(extras);
                supportFragmentManager = getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "supportFragmentManager");
                beginTransaction = supportFragmentManager.beginTransaction();
                Intrinsics.checkNotNullExpressionValue(beginTransaction, "mFragmentManager.beginTransaction()");
                i = R.id.ll_fragment;
                fragment2 = this.vipBuyFragment;
                if (fragment2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(str);
                }
                beginTransaction.add(i, fragment2);
                fragment = this.vipBuyFragment;
                if (fragment == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(str);
                }
                beginTransaction.show(fragment);
                beginTransaction.commitAllowingStateLoss();
            }
        }
        this.vipBuyFragment = new VipBuyNewFragment();
        Intrinsics.checkNotNull(extras);
        extras.putBoolean(ApiConstant.IS_ACTIVITY, true);
        fragment = this.vipBuyFragment;
        str = "vipBuyFragment";
        if (fragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
        }
        fragment.setArguments(extras);
        supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "supportFragmentManager");
        beginTransaction = supportFragmentManager.beginTransaction();
        Intrinsics.checkNotNullExpressionValue(beginTransaction, "mFragmentManager.beginTransaction()");
        i = R.id.ll_fragment;
        fragment2 = this.vipBuyFragment;
        if (fragment2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
        }
        beginTransaction.add(i, fragment2);
        fragment = this.vipBuyFragment;
        if (fragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
        }
        beginTransaction.show(fragment);
        beginTransaction.commitAllowingStateLoss();
    }
}

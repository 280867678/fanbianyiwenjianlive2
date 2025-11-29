package com.seven.movie.pay.mvp.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import com.common.use.util.KeyboardUtils;
import com.common.use.util.KeyboardUtils.OnSoftInputChangedListener;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.commonres.utils.TimesUtils;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.pay.R;
import com.seven.movie.pay.di.component.DaggerBindUsdtComponent;
import com.seven.movie.pay.di.module.BindUsdtModule;
import com.seven.movie.pay.mvp.contract.BindUsdtContract.View;
import com.seven.movie.pay.mvp.model.entity.rep.LiveConfigIncomep;
import com.seven.movie.pay.mvp.model.entity.rep.UsdtConfigp;
import com.seven.movie.pay.mvp.presenter.BindUsdtPresenter;
import com.seven.movie.pay.mvp.ui.activity.WalletNewActivity;
import com.seven.movie.pay.mvp.ui.widget.BindUsdtView;
import com.seven.movie.pay.mvp.ui.widget.UnBindUsdtView;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004B\u0005¢\u0006\u0002\u0010\u0005J\u0006\u0010\b\u001a\u00020\tJ$\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\b\u0010\u0012\u001a\u00020\tH\u0016J\b\u0010\u0013\u001a\u00020\tH\u0016J&\u0010\u0014\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\b\u0010\u0015\u001a\u00020\tH\u0016J\u0010\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0010\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u0018H\u0016J\b\u0010\u001b\u001a\u00020\tH\u0016J\u0012\u0010\u001c\u001a\u00020\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\u0012\u0010\u001f\u001a\u00020\t2\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J\u0010\u0010\"\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020#H\u0016J\u0010\u0010$\u001a\u00020\t2\u0006\u0010%\u001a\u00020&H\u0016J\u0010\u0010'\u001a\u00020\t2\u0006\u0010(\u001a\u00020)H\u0016J\u0012\u0010*\u001a\u00020\t2\b\u0010+\u001a\u0004\u0018\u00010#H\u0016J\b\u0010,\u001a\u00020\tH\u0016R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/seven/movie/pay/mvp/ui/fragment/BindUsdtFragment;", "Lcom/seven/movie/common/base/HLWBaseFragment;", "Lcom/seven/movie/pay/mvp/presenter/BindUsdtPresenter;", "Lcom/seven/movie/pay/mvp/contract/BindUsdtContract$View;", "Lcom/common/use/util/KeyboardUtils$OnSoftInputChangedListener;", "()V", "activity", "Lcom/seven/movie/pay/mvp/ui/activity/WalletNewActivity;", "initListener", "", "initView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "initWalletTips", "initWidget", "onCreateView", "onDestroy", "onSoftInputChanged", "height", "", "setBindPayFree", "text", "setCaseInSuccess", "setData", "data", "", "setLiveConfig", "liveConfigIncomep", "Lcom/seven/movie/pay/mvp/model/entity/rep/LiveConfigIncomep;", "setPayFree", "", "setUnBindTips", "time", "", "setupFragmentComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "showBindErc", "erc20Text", "showUnBindErc", "module_pay_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class BindUsdtFragment extends HLWBaseFragment<BindUsdtPresenter> implements View, OnSoftInputChangedListener {
    private HashMap _$_findViewCache;
    private WalletNewActivity activity;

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
        if (view == null) {
            view = getView();
            if (view == null) {
                return null;
            }
            view = view.findViewById(i);
            this._$_findViewCache.put(Integer.valueOf(i), view);
        }
        return view;
    }

    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public void setData(@Nullable Object obj) {
    }

    public void setupFragmentComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerBindUsdtComponent.builder().appComponent(appComponent).bindUsdtModule(new BindUsdtModule(this)).build().inject(this);
    }

    @NotNull
    public android.view.View initView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        layoutInflater = layoutInflater.inflate(R.layout.activity_bindusdt, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(layoutInflater, "inflater.inflate(R.layou…ndusdt, container, false)");
        return layoutInflater;
    }

    @Nullable
    public android.view.View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        layoutInflater = super.onCreateView(layoutInflater, viewGroup, bundle);
        viewGroup = this.contentLayout;
        bundle = getActivity();
        Intrinsics.checkNotNull(bundle);
        viewGroup.setBackgroundColor(ContextCompat.getColor(bundle, R.color.public_white));
        return layoutInflater;
    }

    public void initWidget() {
        super.initWidget();
        KeyboardUtils.registerSoftInputChangedListener(getActivity(), this);
        this.activity = (WalletNewActivity) getActivity();
        initListener();
    }

    public final void initListener() {
        ((BindUsdtView) _$_findCachedViewById(R.id.buv_usdt)).setPayOnClickListener(new BindUsdtFragment$initListener$1(this));
        ((UnBindUsdtView) _$_findCachedViewById(R.id.ubu_usdt)).setMOnClickListener(new BindUsdtFragment$initListener$2(this));
    }

    public void showBindErc(@Nullable String str) {
        BindUsdtView bindUsdtView = (BindUsdtView) _$_findCachedViewById(R.id.buv_usdt);
        Intrinsics.checkNotNullExpressionValue(bindUsdtView, "buv_usdt");
        bindUsdtView.setVisibility(0);
        UnBindUsdtView unBindUsdtView = (UnBindUsdtView) _$_findCachedViewById(R.id.ubu_usdt);
        Intrinsics.checkNotNullExpressionValue(unBindUsdtView, "ubu_usdt");
        unBindUsdtView.setVisibility(8);
        ((BindUsdtView) _$_findCachedViewById(R.id.buv_usdt)).setErcText(str);
        ((BindUsdtView) _$_findCachedViewById(R.id.buv_usdt)).setTextName("USDT钱包地址：");
    }

    public void showUnBindErc() {
        BindUsdtView bindUsdtView = (BindUsdtView) _$_findCachedViewById(R.id.buv_usdt);
        Intrinsics.checkNotNullExpressionValue(bindUsdtView, "buv_usdt");
        bindUsdtView.setVisibility(8);
        UnBindUsdtView unBindUsdtView = (UnBindUsdtView) _$_findCachedViewById(R.id.ubu_usdt);
        Intrinsics.checkNotNullExpressionValue(unBindUsdtView, "ubu_usdt");
        unBindUsdtView.setVisibility(0);
    }

    public void setBindPayFree(int i) {
        ((BindUsdtView) _$_findCachedViewById(R.id.buv_usdt)).setPayFree(i);
    }

    public void setPayFree(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "text");
        ((UnBindUsdtView) _$_findCachedViewById(R.id.ubu_usdt)).setPayFree(str);
    }

    public void setLiveConfig(@Nullable LiveConfigIncomep liveConfigIncomep) {
        UsdtConfigp usdt = liveConfigIncomep != null ? liveConfigIncomep.getUsdt() : null;
        ((BindUsdtView) _$_findCachedViewById(R.id.buv_usdt)).setLiveConfigIncomep(liveConfigIncomep);
        BindUsdtView bindUsdtView = (BindUsdtView) _$_findCachedViewById(R.id.buv_usdt);
        int i = 0;
        int realMinAmount = usdt != null ? usdt.getRealMinAmount() : 0;
        int realMaxAmount = usdt != null ? usdt.getRealMaxAmount() : 0;
        if (usdt != null) {
            i = usdt.getRealCardinalNumber();
        }
        bindUsdtView.setMinAndMax(realMinAmount, realMaxAmount, i);
        bindUsdtView = (BindUsdtView) _$_findCachedViewById(R.id.buv_usdt);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("预计");
        long j = 0;
        stringBuilder.append(TimesUtils.getYMDTime(usdt != null ? usdt.getRealPayTime() : 0));
        stringBuilder.append("(北京)到帐,确认提现");
        bindUsdtView.setPayBtnText(stringBuilder.toString());
        bindUsdtView = (BindUsdtView) _$_findCachedViewById(R.id.buv_usdt);
        if (usdt != null) {
            j = usdt.getRealPayTime();
        }
        bindUsdtView.setTips4Text(j);
    }

    public void setUnBindTips(long j) {
        ((UnBindUsdtView) _$_findCachedViewById(R.id.ubu_usdt)).setTips2Text(j);
    }

    public void setCaseInSuccess() {
        EventBus.getDefault().post(Boolean.valueOf(true), EventBusHub.MY_BALANCE);
    }

    public void initWalletTips() {
        ((UnBindUsdtView) _$_findCachedViewById(R.id.ubu_usdt)).initWalletTips();
    }

    public void onSoftInputChanged(int i) {
        if (i > 0) {
            i = this.activity;
            if (i != 0) {
                i.scrollToTop();
            }
        }
    }

    public void onDestroy() {
        super.onDestroy();
        KeyboardUtils.unregisterSoftInputChangedListener(this.activity);
    }
}

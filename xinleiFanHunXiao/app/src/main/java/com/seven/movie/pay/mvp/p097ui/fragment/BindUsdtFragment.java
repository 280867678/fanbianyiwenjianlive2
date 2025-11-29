package com.seven.movie.pay.mvp.p097ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.common.use.util.KeyboardUtils;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.commonres.utils.TimesUtils;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.pay.C5080R;
import com.seven.movie.pay.mvp.contract.BindUsdtContract;
import com.seven.movie.pay.mvp.model.entity.rep.LiveConfigIncomep;
import com.seven.movie.pay.mvp.model.entity.rep.UsdtConfigp;
import com.seven.movie.pay.mvp.p097ui.activity.WalletNewActivity;
import com.seven.movie.pay.mvp.p097ui.widget.BindUsdtView;
import com.seven.movie.pay.mvp.p097ui.widget.UnBindUsdtView;
import com.seven.movie.pay.mvp.presenter.BindUsdtPresenter;
import com.seven.movie.pay.p096di.component.DaggerBindUsdtComponent;
import com.seven.movie.pay.p096di.module.BindUsdtModule;
import com.slzhibo.library.analytics.AopConstants;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;

@Metadata(m233bv = {1, 0, 3}, m232d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004B\u0005¢\u0006\u0002\u0010\u0005J\u0006\u0010\b\u001a\u00020\tJ$\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\b\u0010\u0012\u001a\u00020\tH\u0016J\b\u0010\u0013\u001a\u00020\tH\u0016J&\u0010\u0014\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\b\u0010\u0015\u001a\u00020\tH\u0016J\u0010\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0010\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u0018H\u0016J\b\u0010\u001b\u001a\u00020\tH\u0016J\u0012\u0010\u001c\u001a\u00020\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\u0012\u0010\u001f\u001a\u00020\t2\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J\u0010\u0010\"\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020#H\u0016J\u0010\u0010$\u001a\u00020\t2\u0006\u0010%\u001a\u00020&H\u0016J\u0010\u0010'\u001a\u00020\t2\u0006\u0010(\u001a\u00020)H\u0016J\u0012\u0010*\u001a\u00020\t2\b\u0010+\u001a\u0004\u0018\u00010#H\u0016J\b\u0010,\u001a\u00020\tH\u0016R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006-"}, m231d2 = {"Lcom/seven/movie/pay/mvp/ui/fragment/BindUsdtFragment;", "Lcom/seven/movie/common/base/HLWBaseFragment;", "Lcom/seven/movie/pay/mvp/presenter/BindUsdtPresenter;", "Lcom/seven/movie/pay/mvp/contract/BindUsdtContract$View;", "Lcom/common/use/util/KeyboardUtils$OnSoftInputChangedListener;", "()V", "activity", "Lcom/seven/movie/pay/mvp/ui/activity/WalletNewActivity;", "initListener", "", "initView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "initWalletTips", "initWidget", "onCreateView", "onDestroy", "onSoftInputChanged", "height", "", "setBindPayFree", "text", "setCaseInSuccess", "setData", "data", "", "setLiveConfig", "liveConfigIncomep", "Lcom/seven/movie/pay/mvp/model/entity/rep/LiveConfigIncomep;", "setPayFree", "", "setUnBindTips", AopConstants.TIME_KEY, "", "setupFragmentComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "showBindErc", "erc20Text", "showUnBindErc", "module_pay_hlwRelease"}, m230k = 1, m229mv = {1, 4, 0})
/* renamed from: com.seven.movie.pay.mvp.ui.fragment.BindUsdtFragment */
/* loaded from: classes3.dex */
public final class BindUsdtFragment extends HLWBaseFragment<BindUsdtPresenter> implements BindUsdtContract.View, KeyboardUtils.OnSoftInputChangedListener {
    private HashMap _$_findViewCache;
    private WalletNewActivity activity;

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

    @Override // androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
    }

    public static final /* synthetic */ BindUsdtPresenter access$getMPresenter$p(BindUsdtFragment bindUsdtFragment) {
        return (BindUsdtPresenter) bindUsdtFragment.mPresenter;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerBindUsdtComponent.builder().appComponent(appComponent).bindUsdtModule(new BindUsdtModule(this)).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    @NotNull
    public View initView(@NotNull LayoutInflater inflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View inflate = inflater.inflate(C5080R.C5087layout.activity_bindusdt, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflater.inflate(R.layou…ndusdt, container, false)");
        return inflate;
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View onCreateView = super.onCreateView(inflater, viewGroup, bundle);
        View view = this.contentLayout;
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        view.setBackgroundColor(ContextCompat.getColor(activity, C5080R.C5083color.public_white));
        return onCreateView;
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
        KeyboardUtils.registerSoftInputChangedListener(getActivity(), this);
        this.activity = (WalletNewActivity) getActivity();
        initListener();
    }

    public final void initListener() {
        ((BindUsdtView) _$_findCachedViewById(C5080R.C5085id.buv_usdt)).setPayOnClickListener(new BindUsdtView.PayOnClickListener() { // from class: com.seven.movie.pay.mvp.ui.fragment.BindUsdtFragment$initListener$1
            @Override // com.seven.movie.pay.mvp.p097ui.widget.BindUsdtView.PayOnClickListener
            public void payOnClick(@Nullable String str) {
                BindUsdtPresenter access$getMPresenter$p = BindUsdtFragment.access$getMPresenter$p(BindUsdtFragment.this);
                if (access$getMPresenter$p != null) {
                    access$getMPresenter$p.payment(str);
                }
            }
        });
        ((UnBindUsdtView) _$_findCachedViewById(C5080R.C5085id.ubu_usdt)).setMOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.pay.mvp.ui.fragment.BindUsdtFragment$initListener$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BindUsdtPresenter access$getMPresenter$p = BindUsdtFragment.access$getMPresenter$p(BindUsdtFragment.this);
                if (access$getMPresenter$p != null) {
                    access$getMPresenter$p.bindErc20(((UnBindUsdtView) BindUsdtFragment.this._$_findCachedViewById(C5080R.C5085id.ubu_usdt)).getUsdtText());
                }
            }
        });
    }

    @Override // com.seven.movie.pay.mvp.contract.BindUsdtContract.View
    public void showBindErc(@Nullable String str) {
        BindUsdtView buv_usdt = (BindUsdtView) _$_findCachedViewById(C5080R.C5085id.buv_usdt);
        Intrinsics.checkNotNullExpressionValue(buv_usdt, "buv_usdt");
        buv_usdt.setVisibility(0);
        UnBindUsdtView ubu_usdt = (UnBindUsdtView) _$_findCachedViewById(C5080R.C5085id.ubu_usdt);
        Intrinsics.checkNotNullExpressionValue(ubu_usdt, "ubu_usdt");
        ubu_usdt.setVisibility(8);
        ((BindUsdtView) _$_findCachedViewById(C5080R.C5085id.buv_usdt)).setErcText(str);
        ((BindUsdtView) _$_findCachedViewById(C5080R.C5085id.buv_usdt)).setTextName("USDT钱包地址：");
    }

    @Override // com.seven.movie.pay.mvp.contract.BindUsdtContract.View
    public void showUnBindErc() {
        BindUsdtView buv_usdt = (BindUsdtView) _$_findCachedViewById(C5080R.C5085id.buv_usdt);
        Intrinsics.checkNotNullExpressionValue(buv_usdt, "buv_usdt");
        buv_usdt.setVisibility(8);
        UnBindUsdtView ubu_usdt = (UnBindUsdtView) _$_findCachedViewById(C5080R.C5085id.ubu_usdt);
        Intrinsics.checkNotNullExpressionValue(ubu_usdt, "ubu_usdt");
        ubu_usdt.setVisibility(0);
    }

    @Override // com.seven.movie.pay.mvp.contract.BindUsdtContract.View
    public void setBindPayFree(int i) {
        ((BindUsdtView) _$_findCachedViewById(C5080R.C5085id.buv_usdt)).setPayFree(i);
    }

    @Override // com.seven.movie.pay.mvp.contract.BindUsdtContract.View
    public void setPayFree(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        ((UnBindUsdtView) _$_findCachedViewById(C5080R.C5085id.ubu_usdt)).setPayFree(text);
    }

    @Override // com.seven.movie.pay.mvp.contract.BindUsdtContract.View
    public void setLiveConfig(@Nullable LiveConfigIncomep liveConfigIncomep) {
        UsdtConfigp usdt = liveConfigIncomep != null ? liveConfigIncomep.getUsdt() : null;
        ((BindUsdtView) _$_findCachedViewById(C5080R.C5085id.buv_usdt)).setLiveConfigIncomep(liveConfigIncomep);
        BindUsdtView bindUsdtView = (BindUsdtView) _$_findCachedViewById(C5080R.C5085id.buv_usdt);
        int i = 0;
        int realMinAmount = usdt != null ? usdt.getRealMinAmount() : 0;
        int realMaxAmount = usdt != null ? usdt.getRealMaxAmount() : 0;
        if (usdt != null) {
            i = usdt.getRealCardinalNumber();
        }
        bindUsdtView.setMinAndMax(realMinAmount, realMaxAmount, i);
        BindUsdtView bindUsdtView2 = (BindUsdtView) _$_findCachedViewById(C5080R.C5085id.buv_usdt);
        StringBuilder sb = new StringBuilder();
        sb.append("预计");
        long j = 0;
        sb.append(TimesUtils.getYMDTime(usdt != null ? usdt.getRealPayTime() : 0L));
        sb.append("(北京)到帐,确认提现");
        bindUsdtView2.setPayBtnText(sb.toString());
        BindUsdtView bindUsdtView3 = (BindUsdtView) _$_findCachedViewById(C5080R.C5085id.buv_usdt);
        if (usdt != null) {
            j = usdt.getRealPayTime();
        }
        bindUsdtView3.setTips4Text(j);
    }

    @Override // com.seven.movie.pay.mvp.contract.BindUsdtContract.View
    public void setUnBindTips(long j) {
        ((UnBindUsdtView) _$_findCachedViewById(C5080R.C5085id.ubu_usdt)).setTips2Text(j);
    }

    @Override // com.seven.movie.pay.mvp.contract.BindUsdtContract.View
    public void setCaseInSuccess() {
        EventBus.getDefault().post(true, EventBusHub.MY_BALANCE);
    }

    @Override // com.seven.movie.pay.mvp.contract.BindUsdtContract.View
    public void initWalletTips() {
        ((UnBindUsdtView) _$_findCachedViewById(C5080R.C5085id.ubu_usdt)).initWalletTips();
    }

    @Override // com.common.use.util.KeyboardUtils.OnSoftInputChangedListener
    public void onSoftInputChanged(int i) {
        WalletNewActivity walletNewActivity;
        if (i > 0 && (walletNewActivity = this.activity) != null) {
            walletNewActivity.scrollToTop();
        }
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        KeyboardUtils.unregisterSoftInputChangedListener(this.activity);
    }
}

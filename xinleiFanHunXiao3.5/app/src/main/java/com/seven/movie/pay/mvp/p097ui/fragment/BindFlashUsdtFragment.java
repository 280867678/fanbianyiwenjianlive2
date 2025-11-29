package com.seven.movie.pay.mvp.p097ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.pay.C5080R;
import com.seven.movie.pay.mvp.contract.BindFlashUsdtContract;
import com.seven.movie.pay.mvp.model.entity.rep.LiveConfigIncomep;
import com.seven.movie.pay.mvp.p097ui.widget.BindFlashUsdtView;
import com.seven.movie.pay.mvp.p097ui.widget.UnBindFlashUsdtView;
import com.seven.movie.pay.mvp.presenter.BindFlashUsdtPresenter;
import com.seven.movie.pay.p096di.component.DaggerBindFlashUsdtComponent;
import com.seven.movie.pay.p096di.module.BindFlashUsdtModule;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0005\u001a\u00020\u0006J\b\u0010\u0007\u001a\u00020\u0006H\u0014J$\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0006H\u0016J\b\u0010\u0011\u001a\u00020\u0006H\u0016J&\u0010\u0012\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\b\u0010\u0013\u001a\u00020\u0006H\u0016J\u0012\u0010\u0014\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\u001a\u0010\u0017\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u0010\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u0010\u0010\u001f\u001a\u00020\u00062\u0006\u0010 \u001a\u00020!H\u0016J\u0012\u0010\"\u001a\u00020\u00062\b\u0010#\u001a\u0004\u0018\u00010$H\u0016J\b\u0010%\u001a\u00020\u0006H\u0016¨\u0006&"}, m104d2 = {"Lcom/seven/movie/pay/mvp/ui/fragment/BindFlashUsdtFragment;", "Lcom/seven/movie/common/base/HLWBaseFragment;", "Lcom/seven/movie/pay/mvp/presenter/BindFlashUsdtPresenter;", "Lcom/seven/movie/pay/mvp/contract/BindFlashUsdtContract$View;", "()V", "initListener", "", "initTitleBarView", "initView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "initWalletTips", "initWidget", "onCreateView", "setCaseInSuccess", "setData", "data", "", "setLiveConfig", "mUsdtConfigp", "Lcom/seven/movie/pay/mvp/model/entity/rep/LiveConfigIncomep;", "show", "", "setUsdtRate", "rate", "", "setupFragmentComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "showBindErc", "erc20Text", "", "showUnBindErc", "module_pay_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.pay.mvp.ui.fragment.BindFlashUsdtFragment */
/* loaded from: classes2.dex */
public final class BindFlashUsdtFragment extends HLWBaseFragment<BindFlashUsdtPresenter> implements BindFlashUsdtContract.View {
    private HashMap _$_findViewCache;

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

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void initTitleBarView() {
    }

    @Override // androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
    }

    public static final /* synthetic */ BindFlashUsdtPresenter access$getMPresenter$p(BindFlashUsdtFragment bindFlashUsdtFragment) {
        return (BindFlashUsdtPresenter) bindFlashUsdtFragment.mPresenter;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerBindFlashUsdtComponent.builder().appComponent(appComponent).bindFlashUsdtModule(new BindFlashUsdtModule(this)).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    @NotNull
    public View initView(@NotNull LayoutInflater inflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View inflate = inflater.inflate(C5080R.C5087layout.activity_bind_flash_usdt, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflater.inflate(R.layou…h_usdt, container, false)");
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
        initListener();
    }

    @Override // com.seven.movie.pay.mvp.contract.BindFlashUsdtContract.View
    public void showBindErc(@Nullable String str) {
        BindFlashUsdtView buvf_usdt = (BindFlashUsdtView) _$_findCachedViewById(C5080R.C5085id.buvf_usdt);
        Intrinsics.checkNotNullExpressionValue(buvf_usdt, "buvf_usdt");
        buvf_usdt.setVisibility(0);
        UnBindFlashUsdtView ubuf_usdt = (UnBindFlashUsdtView) _$_findCachedViewById(C5080R.C5085id.ubuf_usdt);
        Intrinsics.checkNotNullExpressionValue(ubuf_usdt, "ubuf_usdt");
        ubuf_usdt.setVisibility(8);
        ((BindFlashUsdtView) _$_findCachedViewById(C5080R.C5085id.buvf_usdt)).setErcText(str);
        ((BindFlashUsdtView) _$_findCachedViewById(C5080R.C5085id.buvf_usdt)).setTextName("USDT钱包地址：");
    }

    @Override // com.seven.movie.pay.mvp.contract.BindFlashUsdtContract.View
    public void setUsdtRate(float f) {
        ((BindFlashUsdtView) _$_findCachedViewById(C5080R.C5085id.buvf_usdt)).setTextExchangeName(Float.valueOf(f));
    }

    @Override // com.seven.movie.pay.mvp.contract.BindFlashUsdtContract.View
    public void showUnBindErc() {
        BindFlashUsdtView buvf_usdt = (BindFlashUsdtView) _$_findCachedViewById(C5080R.C5085id.buvf_usdt);
        Intrinsics.checkNotNullExpressionValue(buvf_usdt, "buvf_usdt");
        buvf_usdt.setVisibility(8);
        UnBindFlashUsdtView ubuf_usdt = (UnBindFlashUsdtView) _$_findCachedViewById(C5080R.C5085id.ubuf_usdt);
        Intrinsics.checkNotNullExpressionValue(ubuf_usdt, "ubuf_usdt");
        ubuf_usdt.setVisibility(0);
    }

    public final void initListener() {
        ((BindFlashUsdtView) _$_findCachedViewById(C5080R.C5085id.buvf_usdt)).setPayOnClickListener(new BindFlashUsdtView.PayOnClickListener() { // from class: com.seven.movie.pay.mvp.ui.fragment.BindFlashUsdtFragment$initListener$1
            @Override // com.seven.movie.pay.mvp.p097ui.widget.BindFlashUsdtView.PayOnClickListener
            public void payOnClick(@Nullable String str) {
                BindFlashUsdtPresenter access$getMPresenter$p = BindFlashUsdtFragment.access$getMPresenter$p(BindFlashUsdtFragment.this);
                if (access$getMPresenter$p != null) {
                    access$getMPresenter$p.pay(str);
                }
            }
        });
        ((UnBindFlashUsdtView) _$_findCachedViewById(C5080R.C5085id.ubuf_usdt)).setMOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.pay.mvp.ui.fragment.BindFlashUsdtFragment$initListener$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BindFlashUsdtPresenter access$getMPresenter$p = BindFlashUsdtFragment.access$getMPresenter$p(BindFlashUsdtFragment.this);
                if (access$getMPresenter$p != null) {
                    access$getMPresenter$p.bindErc20(((UnBindFlashUsdtView) BindFlashUsdtFragment.this._$_findCachedViewById(C5080R.C5085id.ubuf_usdt)).getUsdtText());
                }
            }
        });
    }

    @Override // com.seven.movie.pay.mvp.contract.BindFlashUsdtContract.View
    public void setLiveConfig(@Nullable LiveConfigIncomep liveConfigIncomep, boolean z) {
        if (z) {
            ((BindFlashUsdtView) _$_findCachedViewById(C5080R.C5085id.buvf_usdt)).setLiveConfigIncomep(liveConfigIncomep);
        } else {
            ((UnBindFlashUsdtView) _$_findCachedViewById(C5080R.C5085id.ubuf_usdt)).setLiveConfigIncomep(liveConfigIncomep);
        }
    }

    @Override // com.seven.movie.pay.mvp.contract.BindFlashUsdtContract.View
    public void setCaseInSuccess() {
        EventBus.getDefault().post(true, EventBusHub.MY_BALANCE);
    }

    @Override // com.seven.movie.pay.mvp.contract.BindFlashUsdtContract.View
    public void initWalletTips() {
        ((UnBindFlashUsdtView) _$_findCachedViewById(C5080R.C5085id.ubuf_usdt)).initWalletTips();
    }
}

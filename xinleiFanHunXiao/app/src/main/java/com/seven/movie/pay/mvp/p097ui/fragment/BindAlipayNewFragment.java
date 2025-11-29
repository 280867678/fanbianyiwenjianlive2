package com.seven.movie.pay.mvp.p097ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import butterknife.BindView;
import com.common.use.delayclick.HOnClickListener;
import com.common.use.util.KeyboardUtils;
import com.jess.arms.base.BaseFragment;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.C3955R;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.pay.bean.rep.BindBankAlipayInfop;
import com.seven.movie.pay.C5080R;
import com.seven.movie.pay.mvp.contract.BindAlipayNewContract;
import com.seven.movie.pay.mvp.model.entity.rep.LiveConfigIncomep;
import com.seven.movie.pay.mvp.p097ui.activity.WalletNewActivity;
import com.seven.movie.pay.mvp.p097ui.widget.BindBankView;
import com.seven.movie.pay.mvp.p097ui.widget.UnBindAlipayView;
import com.seven.movie.pay.mvp.presenter.BindAlipayNewPresenter;
import com.seven.movie.pay.p096di.component.DaggerBindAlipayNewComponent;
import org.simple.eventbus.EventBus;

/* renamed from: com.seven.movie.pay.mvp.ui.fragment.BindAlipayNewFragment */
/* loaded from: classes3.dex */
public class BindAlipayNewFragment extends HLWBaseFragment<BindAlipayNewPresenter> implements BindAlipayNewContract.View, KeyboardUtils.OnSoftInputChangedListener {
    private WalletNewActivity activity;
    @BindView(2131427432)
    BindBankView bbkBank;
    @BindView(2131427836)
    NestedScrollView nsvBank;
    @BindView(2131428326)
    UnBindAlipayView ubkBank;

    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
    }

    public static BindAlipayNewFragment newInstance() {
        BindAlipayNewFragment bindAlipayNewFragment = new BindAlipayNewFragment();
        bindAlipayNewFragment.setArguments(new Bundle());
        return bindAlipayNewFragment;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerBindAlipayNewComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(C5080R.C5087layout.fragment_bind_alipay_new, viewGroup, false);
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.contentLayout.setBackgroundColor(getResources().getColor(C3955R.C3958color.public_white));
        return onCreateView;
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
        KeyboardUtils.registerSoftInputChangedListener(getActivity(), this);
        this.activity = (WalletNewActivity) getActivity();
        initData();
    }

    public void initData() {
        this.ubkBank.setPayListener(new HOnClickListener() { // from class: com.seven.movie.pay.mvp.ui.fragment.BindAlipayNewFragment.1
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                ((BindAlipayNewPresenter) ((BaseFragment) BindAlipayNewFragment.this).mPresenter).setBindAlipayInfo(BindAlipayNewFragment.this.ubkBank.getName(), BindAlipayNewFragment.this.ubkBank.getAccountName());
            }
        });
        this.bbkBank.setPayOnClickListener(new BindBankView.PayOnClickListener() { // from class: com.seven.movie.pay.mvp.ui.fragment.-$$Lambda$BindAlipayNewFragment$oOQt8PSvSXgqMqlNS5RWW82v5iA
            @Override // com.seven.movie.pay.mvp.p097ui.widget.BindBankView.PayOnClickListener
            public final void payOnClick(String str) {
                BindAlipayNewFragment.this.lambda$initData$0$BindAlipayNewFragment(str);
            }
        });
    }

    public /* synthetic */ void lambda$initData$0$BindAlipayNewFragment(String str) {
        ((BindAlipayNewPresenter) this.mPresenter).getCaseInInfo(str, this.bbkBank.getAlipayName(), this.bbkBank.getAlipayAccount());
    }

    @Override // com.seven.movie.pay.mvp.contract.BindAlipayNewContract.View
    public void showBindAlipay(BindBankAlipayInfop bindBankAlipayInfop) {
        showBindBankView(true);
        this.bbkBank.setAlipayData(bindBankAlipayInfop);
    }

    @Override // com.seven.movie.pay.mvp.contract.BindAlipayNewContract.View
    public void showUnBindBank() {
        showBindBankView(false);
    }

    @Override // com.seven.movie.pay.mvp.contract.BindAlipayNewContract.View
    public void setBindInfo(LiveConfigIncomep liveConfigIncomep) {
        this.bbkBank.setIncomeInfo(liveConfigIncomep);
    }

    @Override // com.seven.movie.pay.mvp.contract.BindAlipayNewContract.View
    public void bindSuccess() {
        showMessage("支付宝绑定成功");
        ((BindAlipayNewPresenter) this.mPresenter).getBindBankInfo();
    }

    @Override // com.seven.movie.pay.mvp.contract.BindAlipayNewContract.View
    public void setCaseInSuccess() {
        EventBus.getDefault().post(true, EventBusHub.MY_BALANCE);
    }

    public void showBindBankView(boolean z) {
        int i = 0;
        this.bbkBank.setVisibility(z ? 0 : 8);
        UnBindAlipayView unBindAlipayView = this.ubkBank;
        if (z) {
            i = 8;
        }
        unBindAlipayView.setVisibility(i);
    }

    @Override // com.common.use.util.KeyboardUtils.OnSoftInputChangedListener
    public void onSoftInputChanged(int i) {
        if (i > 0) {
            this.activity.scrollToTop();
        }
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        KeyboardUtils.unregisterSoftInputChangedListener(getActivity());
    }
}

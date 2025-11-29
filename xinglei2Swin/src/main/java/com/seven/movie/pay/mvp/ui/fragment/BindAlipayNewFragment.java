package com.seven.movie.pay.mvp.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import butterknife.BindView;
import com.common.use.util.KeyboardUtils;
import com.common.use.util.KeyboardUtils.OnSoftInputChangedListener;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.pay.bean.rep.BindBankAlipayInfop;
import com.seven.movie.pay.R;
import com.seven.movie.pay.di.component.DaggerBindAlipayNewComponent;
import com.seven.movie.pay.mvp.contract.BindAlipayNewContract.View;
import com.seven.movie.pay.mvp.model.entity.rep.LiveConfigIncomep;
import com.seven.movie.pay.mvp.presenter.BindAlipayNewPresenter;
import com.seven.movie.pay.mvp.ui.activity.WalletNewActivity;
import com.seven.movie.pay.mvp.ui.widget.BindBankView;
import com.seven.movie.pay.mvp.ui.widget.UnBindAlipayView;
import org.simple.eventbus.EventBus;

public class BindAlipayNewFragment extends HLWBaseFragment<BindAlipayNewPresenter> implements View, OnSoftInputChangedListener {
    private WalletNewActivity activity;
    @BindView(2131427432)
    BindBankView bbkBank;
    @BindView(2131427836)
    NestedScrollView nsvBank;
    @BindView(2131428326)
    UnBindAlipayView ubkBank;

    public void setData(@Nullable Object obj) {
    }

    public static BindAlipayNewFragment newInstance() {
        Fragment bindAlipayNewFragment = new BindAlipayNewFragment();
        bindAlipayNewFragment.setArguments(new Bundle());
        return bindAlipayNewFragment;
    }

    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerBindAlipayNewComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    public android.view.View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_bind_alipay_new, viewGroup, false);
    }

    @Nullable
    public android.view.View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        layoutInflater = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.contentLayout.setBackgroundColor(getResources().getColor(com.seven.movie.common.R.color.public_white));
        return layoutInflater;
    }

    public void initWidget() {
        super.initWidget();
        KeyboardUtils.registerSoftInputChangedListener(getActivity(), this);
        this.activity = (WalletNewActivity) getActivity();
        initData();
    }

    public void initData() {
        this.ubkBank.setPayListener(new BindAlipayNewFragment$1(this));
        this.bbkBank.setPayOnClickListener(new -$$Lambda$BindAlipayNewFragment$oOQt8PSvSXgqMqlNS5RWW82v5iA(this));
    }

    public /* synthetic */ void lambda$initData$0$BindAlipayNewFragment(String str) {
        ((BindAlipayNewPresenter) this.mPresenter).getCaseInInfo(str, this.bbkBank.getAlipayName(), this.bbkBank.getAlipayAccount());
    }

    public void showBindAlipay(BindBankAlipayInfop bindBankAlipayInfop) {
        showBindBankView(true);
        this.bbkBank.setAlipayData(bindBankAlipayInfop);
    }

    public void showUnBindBank() {
        showBindBankView(false);
    }

    public void setBindInfo(LiveConfigIncomep liveConfigIncomep) {
        this.bbkBank.setIncomeInfo(liveConfigIncomep);
    }

    public void bindSuccess() {
        showMessage("支付宝绑定成功");
        ((BindAlipayNewPresenter) this.mPresenter).getBindBankInfo();
    }

    public void setCaseInSuccess() {
        EventBus.getDefault().post(Boolean.valueOf(true), EventBusHub.MY_BALANCE);
    }

    public void showBindBankView(boolean z) {
        int i = 0;
        this.bbkBank.setVisibility(z ? 0 : 8);
        LinearLayout linearLayout = this.ubkBank;
        if (z) {
            i = 8;
        }
        linearLayout.setVisibility(i);
    }

    public void onSoftInputChanged(int i) {
        if (i > 0) {
            this.activity.scrollToTop();
        }
    }

    public void onDestroy() {
        super.onDestroy();
        KeyboardUtils.unregisterSoftInputChangedListener(getActivity());
    }
}

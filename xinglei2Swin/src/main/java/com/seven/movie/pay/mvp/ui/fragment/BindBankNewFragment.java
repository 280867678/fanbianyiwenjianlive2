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
import com.seven.movie.commonservice.pay.bean.BankInfop;
import com.seven.movie.commonservice.pay.bean.rep.BindBankAlipayInfop;
import com.seven.movie.pay.R;
import com.seven.movie.pay.di.component.DaggerBindBankNewComponent;
import com.seven.movie.pay.mvp.contract.BindBankNewContract.View;
import com.seven.movie.pay.mvp.model.entity.rep.LiveConfigIncomep;
import com.seven.movie.pay.mvp.presenter.BindBankNewPresenter;
import com.seven.movie.pay.mvp.ui.activity.WalletNewActivity;
import com.seven.movie.pay.mvp.ui.widget.BindBankView;
import com.seven.movie.pay.mvp.ui.widget.UnbindBankView;
import com.seven.movie.pay.mvp.ui.widget.UnbindBankView.OnScrollToTopListener;
import java.util.List;
import org.simple.eventbus.EventBus;

public class BindBankNewFragment extends HLWBaseFragment<BindBankNewPresenter> implements View, OnScrollToTopListener, OnSoftInputChangedListener {
    private WalletNewActivity activity;
    @BindView(2131427432)
    BindBankView bbkBank;
    @BindView(2131427836)
    NestedScrollView nsvBank;
    @BindView(2131428326)
    UnbindBankView ubkBank;

    public void setData(@Nullable Object obj) {
    }

    public static BindBankNewFragment newInstance() {
        Fragment bindBankNewFragment = new BindBankNewFragment();
        bindBankNewFragment.setArguments(new Bundle());
        return bindBankNewFragment;
    }

    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerBindBankNewComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    public android.view.View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_bind_bank_new, viewGroup, false);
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
        initBankView();
    }

    public void initBankView() {
        this.ubkBank.setOnScrollTopListener(this);
        this.ubkBank.setPayClickListener(new -$$Lambda$BindBankNewFragment$u8titEypsalKs2_jvpx7ySLSc1I(this));
        this.bbkBank.setPayOnClickListener(new BindBankNewFragment$1(this));
    }

    public /* synthetic */ void lambda$initBankView$0$BindBankNewFragment(android.view.View view) {
        ((BindBankNewPresenter) this.mPresenter).setBindBankInfo(this.ubkBank.getBankInfo());
    }

    public void setData(List<BankInfop> list) {
        this.ubkBank.setList(list);
    }

    public void bindSuccess() {
        showMessage("银行卡绑定成功");
        ((BindBankNewPresenter) this.mPresenter).getBindBankInfo();
    }

    public void showBindBank(BindBankAlipayInfop bindBankAlipayInfop) {
        showBindBankView(true);
        this.bbkBank.setBindBankData(bindBankAlipayInfop);
    }

    public void showUnBindBank() {
        showBindBankView(false);
        ((BindBankNewPresenter) this.mPresenter).getBankListInfo();
    }

    public void setBindInfo(LiveConfigIncomep liveConfigIncomep) {
        this.bbkBank.setIncomeInfo(liveConfigIncomep);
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

    public void scrollTop() {
        this.activity.scrollToTop();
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

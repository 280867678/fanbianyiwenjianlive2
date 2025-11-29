package com.seven.movie.pay.mvp.p097ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import butterknife.BindView;
import com.common.use.util.KeyboardUtils;
import com.jess.arms.base.BaseFragment;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.C3955R;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.pay.bean.BankInfop;
import com.seven.movie.commonservice.pay.bean.rep.BindBankAlipayInfop;
import com.seven.movie.pay.C5080R;
import com.seven.movie.pay.mvp.contract.BindBankNewContract;
import com.seven.movie.pay.mvp.model.entity.rep.LiveConfigIncomep;
import com.seven.movie.pay.mvp.p097ui.activity.WalletNewActivity;
import com.seven.movie.pay.mvp.p097ui.widget.BindBankView;
import com.seven.movie.pay.mvp.p097ui.widget.UnbindBankView;
import com.seven.movie.pay.mvp.presenter.BindBankNewPresenter;
import com.seven.movie.pay.p096di.component.DaggerBindBankNewComponent;
import java.util.List;
import org.simple.eventbus.EventBus;

/* renamed from: com.seven.movie.pay.mvp.ui.fragment.BindBankNewFragment */
/* loaded from: classes3.dex */
public class BindBankNewFragment extends HLWBaseFragment<BindBankNewPresenter> implements BindBankNewContract.View, UnbindBankView.OnScrollToTopListener, KeyboardUtils.OnSoftInputChangedListener {
    private WalletNewActivity activity;
    @BindView(2131427432)
    BindBankView bbkBank;
    @BindView(2131427836)
    NestedScrollView nsvBank;
    @BindView(2131428326)
    UnbindBankView ubkBank;

    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
    }

    public static BindBankNewFragment newInstance() {
        BindBankNewFragment bindBankNewFragment = new BindBankNewFragment();
        bindBankNewFragment.setArguments(new Bundle());
        return bindBankNewFragment;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerBindBankNewComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(C5080R.C5087layout.fragment_bind_bank_new, viewGroup, false);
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
        initBankView();
    }

    public void initBankView() {
        this.ubkBank.setOnScrollTopListener(this);
        this.ubkBank.setPayClickListener(new View.OnClickListener() { // from class: com.seven.movie.pay.mvp.ui.fragment.-$$Lambda$BindBankNewFragment$u8titEypsalKs2_jvpx7ySLSc1I
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BindBankNewFragment.this.lambda$initBankView$0$BindBankNewFragment(view);
            }
        });
        this.bbkBank.setPayOnClickListener(new BindBankView.PayOnClickListener() { // from class: com.seven.movie.pay.mvp.ui.fragment.BindBankNewFragment.1
            @Override // com.seven.movie.pay.mvp.p097ui.widget.BindBankView.PayOnClickListener
            public void payOnClick(String str) {
                ((BindBankNewPresenter) ((BaseFragment) BindBankNewFragment.this).mPresenter).getCaseInInfo(str, BindBankNewFragment.this.bbkBank.getBankName(), BindBankNewFragment.this.bbkBank.getBinkAccount());
            }
        });
    }

    public /* synthetic */ void lambda$initBankView$0$BindBankNewFragment(View view) {
        ((BindBankNewPresenter) this.mPresenter).setBindBankInfo(this.ubkBank.getBankInfo());
    }

    @Override // com.seven.movie.pay.mvp.contract.BindBankNewContract.View
    public void setData(List<BankInfop> list) {
        this.ubkBank.setList(list);
    }

    @Override // com.seven.movie.pay.mvp.contract.BindBankNewContract.View
    public void bindSuccess() {
        showMessage("银行卡绑定成功");
        ((BindBankNewPresenter) this.mPresenter).getBindBankInfo();
    }

    @Override // com.seven.movie.pay.mvp.contract.BindBankNewContract.View
    public void showBindBank(BindBankAlipayInfop bindBankAlipayInfop) {
        showBindBankView(true);
        this.bbkBank.setBindBankData(bindBankAlipayInfop);
    }

    @Override // com.seven.movie.pay.mvp.contract.BindBankNewContract.View
    public void showUnBindBank() {
        showBindBankView(false);
        ((BindBankNewPresenter) this.mPresenter).getBankListInfo();
    }

    @Override // com.seven.movie.pay.mvp.contract.BindBankNewContract.View
    public void setBindInfo(LiveConfigIncomep liveConfigIncomep) {
        this.bbkBank.setIncomeInfo(liveConfigIncomep);
    }

    @Override // com.seven.movie.pay.mvp.contract.BindBankNewContract.View
    public void setCaseInSuccess() {
        EventBus.getDefault().post(true, EventBusHub.MY_BALANCE);
    }

    public void showBindBankView(boolean z) {
        int i = 0;
        this.bbkBank.setVisibility(z ? 0 : 8);
        UnbindBankView unbindBankView = this.ubkBank;
        if (z) {
            i = 8;
        }
        unbindBankView.setVisibility(i);
    }

    @Override // com.seven.movie.pay.mvp.p097ui.widget.UnbindBankView.OnScrollToTopListener
    public void scrollTop() {
        this.activity.scrollToTop();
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

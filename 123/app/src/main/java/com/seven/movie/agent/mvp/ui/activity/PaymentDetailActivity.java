package com.seven.movie.agent.mvp.ui.activity;

import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentTransaction;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.agent.R;
import com.seven.movie.agent.di.component.DaggerPaymentDetailComponent;
import com.seven.movie.agent.mvp.contract.PaymentDetailContract;
import com.seven.movie.agent.mvp.presenter.PaymentDetailPresenter;
import com.seven.movie.agent.mvp.ui.fragment.IncomeRecordFragment;
import com.seven.movie.common.base.HLWBaseActivity;

/* loaded from: classes9.dex */
public class PaymentDetailActivity extends HLWBaseActivity<PaymentDetailPresenter> implements PaymentDetailContract.View {
    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerPaymentDetailComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return R.layout.activity_payment_detail;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle("收益记录");
        this.mTitleBarView.chooseWhiteTheme();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        initView();
    }

    public void initView() {
        IncomeRecordFragment incomeRecordFragment = new IncomeRecordFragment();
        FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
        beginTransaction.replace(R.id.ll_fragment, incomeRecordFragment, "content_fragement");
        beginTransaction.commitAllowingStateLoss();
    }
}

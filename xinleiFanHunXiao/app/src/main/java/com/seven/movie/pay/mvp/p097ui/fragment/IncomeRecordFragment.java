package com.seven.movie.pay.mvp.p097ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import butterknife.BindView;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBasePageFragment;
import com.seven.movie.pay.C5080R;
import com.seven.movie.pay.mvp.contract.IncomeRecordContract;
import com.seven.movie.pay.mvp.presenter.IncomeRecordPresenter;
import com.seven.movie.pay.p096di.component.DaggerIncomeRecordComponent;

/* renamed from: com.seven.movie.pay.mvp.ui.fragment.IncomeRecordFragment */
/* loaded from: classes3.dex */
public class IncomeRecordFragment extends HLWBasePageFragment<IncomeRecordPresenter> implements IncomeRecordContract.View {
    @BindView(2131427735)
    LinearLayout mLlHead;

    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
    }

    public static IncomeRecordFragment newInstance() {
        IncomeRecordFragment incomeRecordFragment = new IncomeRecordFragment();
        incomeRecordFragment.setArguments(new Bundle());
        return incomeRecordFragment;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerIncomeRecordComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(C5080R.C5087layout.fragment_income_record, viewGroup, false);
    }

    @Override // com.seven.movie.common.base.HLWBasePageFragment, com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
    }

    @Override // com.seven.movie.pay.mvp.contract.IncomeRecordContract.View
    public void showHeader(boolean z) {
        this.mLlHead.setVisibility(z ? 0 : 8);
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.mvp.IView
    public void showErrorView() {
        super.showErrorView();
        showHeader(false);
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.mvp.IView
    public void showEmptyView() {
        super.showEmptyView();
        showHeader(false);
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.mvp.IView
    public void showLoadingView() {
        super.showLoadingView();
        showHeader(false);
    }
}

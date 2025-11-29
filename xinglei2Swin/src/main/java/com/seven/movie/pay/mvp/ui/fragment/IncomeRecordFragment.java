package com.seven.movie.pay.mvp.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import butterknife.BindView;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.base.HLWBasePageFragment;
import com.seven.movie.pay.R;
import com.seven.movie.pay.di.component.DaggerIncomeRecordComponent;
import com.seven.movie.pay.mvp.contract.IncomeRecordContract.View;
import com.seven.movie.pay.mvp.presenter.IncomeRecordPresenter;

public class IncomeRecordFragment extends HLWBasePageFragment<IncomeRecordPresenter> implements View {
    @BindView(2131427735)
    LinearLayout mLlHead;

    public void setData(@Nullable Object obj) {
    }

    public static IncomeRecordFragment newInstance() {
        Fragment incomeRecordFragment = new IncomeRecordFragment();
        incomeRecordFragment.setArguments(new Bundle());
        return incomeRecordFragment;
    }

    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerIncomeRecordComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    public android.view.View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_income_record, viewGroup, false);
    }

    public void initWidget() {
        super.initWidget();
    }

    public void showHeader(boolean z) {
        this.mLlHead.setVisibility(z ? false : true);
    }

    public void showErrorView() {
        super.showErrorView();
        showHeader(false);
    }

    public void showEmptyView() {
        super.showEmptyView();
        showHeader(false);
    }

    public void showLoadingView() {
        super.showLoadingView();
        showHeader(false);
    }
}

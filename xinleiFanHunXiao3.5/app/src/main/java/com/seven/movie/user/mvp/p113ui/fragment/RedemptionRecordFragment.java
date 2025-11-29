package com.seven.movie.user.mvp.p113ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBasePageFragment;
import com.seven.movie.user.C5753R;
import com.seven.movie.user.mvp.contract.RedemptionRecordContract;
import com.seven.movie.user.mvp.presenter.RedemptionRecordPresenter;
import com.seven.movie.user.p112di.component.DaggerRedemptionRecordComponent;

/* renamed from: com.seven.movie.user.mvp.ui.fragment.RedemptionRecordFragment */
/* loaded from: classes6.dex */
public class RedemptionRecordFragment extends HLWBasePageFragment<RedemptionRecordPresenter> implements RedemptionRecordContract.View {
    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
    }

    public static RedemptionRecordFragment newInstance() {
        RedemptionRecordFragment redemptionRecordFragment = new RedemptionRecordFragment();
        redemptionRecordFragment.setArguments(new Bundle());
        return redemptionRecordFragment;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerRedemptionRecordComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(C5753R.C5760layout.fragment_redemption_record, viewGroup, false);
    }

    @Override // com.seven.movie.common.base.HLWBasePageFragment, com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
    }
}

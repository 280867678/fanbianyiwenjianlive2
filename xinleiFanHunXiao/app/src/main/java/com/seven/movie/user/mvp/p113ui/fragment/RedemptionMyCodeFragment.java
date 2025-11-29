package com.seven.movie.user.mvp.p113ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBasePageFragment;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.loading.LoadEntity;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.user.C5749R;
import com.seven.movie.user.mvp.contract.RedemptionMyCodeContract;
import com.seven.movie.user.mvp.presenter.RedemptionMyCodePresenter;
import com.seven.movie.user.p112di.component.DaggerRedemptionMyCodeComponent;

/* renamed from: com.seven.movie.user.mvp.ui.fragment.RedemptionMyCodeFragment */
/* loaded from: classes6.dex */
public class RedemptionMyCodeFragment extends HLWBasePageFragment<RedemptionMyCodePresenter> implements RedemptionMyCodeContract.View {
    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
    }

    public static RedemptionMyCodeFragment newInstance() {
        RedemptionMyCodeFragment redemptionMyCodeFragment = new RedemptionMyCodeFragment();
        redemptionMyCodeFragment.setArguments(new Bundle());
        return redemptionMyCodeFragment;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerRedemptionMyCodeComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(C5749R.C5756layout.fragment_redemption_my_code, viewGroup, false);
    }

    @Override // com.seven.movie.common.base.HLWBasePageFragment, com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void initLoadingStatusViewIfNeed() {
        super.initLoadingStatusViewIfNeed();
        if (this.mGloadingHolder == null) {
            return;
        }
        if (SessionManager.getDefault().getSessionUser().getStatus() != 3) {
            this.mGloadingHolder.withData(new LoadEntity().providerEmptyExchangeCodeNotPromotion());
        } else if (ChannelInfoMgr.getPaySwitch()) {
            this.mGloadingHolder.withData(new LoadEntity().providerEmptyExchangeCode());
        } else {
            this.mGloadingHolder.withData(new LoadEntity().providerEmptyExchangeCodeNotPromotion());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePageFragment, com.seven.movie.common.base.HLWBaseFragment
    public void onLoadRetry() {
        LoadEntity loadEntity = (LoadEntity) this.mGloadingHolder.getData();
        if (loadEntity != null) {
            if (loadEntity.getStatus() == 4) {
                StartActivityUtils.promotionInvatationBuy();
            } else {
                ((RedemptionMyCodePresenter) this.mPresenter).loadFirstData();
            }
        }
    }
}

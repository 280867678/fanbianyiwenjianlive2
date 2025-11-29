package com.seven.movie.live.mvp.ui.activity;

import android.widget.TextView;
import androidx.annotation.NonNull;
import butterknife.BindView;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.live.R;
import com.seven.movie.live.R2;
import com.seven.movie.live.di.component.DaggerChargeSuccessOrderComponent;
import com.seven.movie.live.mvp.contract.ChargeSuccessOrderContract;
import com.seven.movie.live.mvp.presenter.ChargeSuccessOrderPresenter;

/* loaded from: classes13.dex */
public class ChargeSuccessOrderActivity extends HLWBaseActivity<ChargeSuccessOrderPresenter> implements ChargeSuccessOrderContract.View {
    @BindView(R2.id.tv_order_all)
    TextView tvOrderAll;
    @BindView(R2.id.tv_order_live)
    TextView tvOrderLive;
    @BindView(R2.id.tv_order_vip)
    TextView tvOrderVip;

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerChargeSuccessOrderComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return R.layout.activity_charge_success_order;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle("购买订单");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
    }
}

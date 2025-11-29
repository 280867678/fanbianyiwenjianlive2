package com.seven.movie.live.mvp.ui.activity;

import android.widget.TextView;
import androidx.annotation.NonNull;
import butterknife.BindView;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.live.R$layout;
import com.seven.movie.live.di.component.DaggerChargeSuccessOrderComponent;
import com.seven.movie.live.mvp.contract.ChargeSuccessOrderContract.View;
import com.seven.movie.live.mvp.presenter.ChargeSuccessOrderPresenter;

public class ChargeSuccessOrderActivity extends HLWBaseActivity<ChargeSuccessOrderPresenter> implements View {
    @BindView(2131429462)
    TextView tvOrderAll;
    @BindView(2131429464)
    TextView tvOrderLive;
    @BindView(2131429467)
    TextView tvOrderVip;

    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerChargeSuccessOrderComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    protected int getLayoutId() {
        return R$layout.activity_charge_success_order;
    }

    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle("购买订单");
    }

    protected void initWidget() {
        super.initWidget();
    }
}

package com.seven.movie.live.mvp.p091ui.activity;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.OnClick;
import com.common.use.util.StringUtils;
import com.common.use.util.ToastUtils;
import com.jess.arms.integration.AppManager;
import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.common.utils.OtherAppLinkUtils;
import com.seven.movie.commonres.C4054R;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.pay.service.PayService;
import com.seven.movie.live.C4675R;
import com.seven.movie.live.mvp.contract.ChargePayContract;
import com.seven.movie.live.mvp.model.entity.rep.LiveDepositConfigResponse;
import com.seven.movie.live.mvp.p091ui.adapter.ChargeItemAdapter;
import com.seven.movie.live.mvp.presenter.ChargePayPresenter;
import com.seven.movie.live.p090di.component.DaggerChargePayComponent;

/* renamed from: com.seven.movie.live.mvp.ui.activity.ChargePayActivity */
/* loaded from: classes13.dex */
public class ChargePayActivity extends HLWBaseActivity<ChargePayPresenter> implements ChargePayContract.View {
    private ChargeItemAdapter chargeItemAdapter;
    @BindView(2131427565)
    NestedScrollView content;
    @BindView(2131428096)
    ImageView ivRedPoint;
    private LiveDepositConfigResponse liveConfig;
    @BindView(2131428779)
    RecyclerView rvFrame;
    @BindView(2131428947)
    TextView textAccount;
    @BindView(2131428950)
    TextView textCharge;
    @BindView(2131428958)
    TextView textLeft;
    @BindView(2131428960)
    TextView textMoney;

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerChargePayComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C4675R.C4682layout.activity_charge_pay;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitleAndRTxt("充值", "客服");
        this.mTitleBarView.chooseWhiteTheme();
        Drawable drawable = ContextCompat.getDrawable(getBaseContext(), C4054R.mipmap.rchg_nav_service);
        int dpToPixel = (int) DeviceUtils.dpToPixel(getBaseContext(), 14.0f);
        drawable.setBounds(0, 0, dpToPixel, dpToPixel);
        this.mTitleBarView.setRightTxtDrawable(drawable);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        ((ChargePayPresenter) this.mPresenter).queryLivePayList();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void onRightTitleClick() {
        super.onRightTitleClick();
        LiveDepositConfigResponse liveDepositConfigResponse = this.liveConfig;
        if (liveDepositConfigResponse != null) {
            OtherAppLinkUtils.openPotatoUrl(this, liveDepositConfigResponse.getCustomerServiceLink());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        showContent(false);
        this.chargeItemAdapter = new ChargeItemAdapter();
        this.rvFrame.setLayoutManager(new GridLayoutManager(getBaseContext(), 3));
        this.rvFrame.setAdapter(this.chargeItemAdapter);
    }

    @Override // com.seven.movie.live.mvp.contract.ChargePayContract.View
    public void showContent(boolean z) {
        this.content.setVisibility(z ? 0 : 8);
    }

    @Override // com.seven.movie.live.mvp.contract.ChargePayContract.View
    public void updateLivePayList(LiveDepositConfigResponse liveDepositConfigResponse) {
        if (liveDepositConfigResponse != null) {
            showContent(true);
            this.liveConfig = liveDepositConfigResponse;
            if (liveDepositConfigResponse.getCustomerServiceLink() == null || liveDepositConfigResponse.getCustomerServiceLink().isEmpty()) {
                this.mTitleBarView.hideRightTxt();
            }
            TextView textView = this.textAccount;
            textView.setText("账号：" + liveDepositConfigResponse.getCellphone());
            TextView textView2 = this.textLeft;
            textView2.setText(liveDepositConfigResponse.getDepositBalance() + "");
            this.textMoney.setText(liveDepositConfigResponse.getCurrencyName());
            this.chargeItemAdapter.setCoinName(liveDepositConfigResponse.getCurrencyName());
            this.chargeItemAdapter.setData(liveDepositConfigResponse.getAmountList());
            if (StringUtils.isEmpty(this.liveConfig.getDefaultDepositWay())) {
                this.textCharge.setBackgroundResource(C4675R.C4679drawable.btn_modify_nomal);
            } else {
                this.textCharge.setBackgroundResource(C4675R.C4679drawable.btn_jump_pressed);
            }
        }
    }

    @OnClick({2131427496, 2131428950})
    public void onClick(View view) {
        int id = view.getId();
        if (id == C4675R.C4680id.btn_record) {
            Bundle bundle = new Bundle();
            bundle.putInt(ApiConstant.DATA, 2);
            bundle.putString(ApiConstant.WEB_URL, this.liveConfig.getCustomerServiceLink());
            Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.PAY_CHARGE_RECORD, bundle);
        } else if (id != C4675R.C4680id.text_charge) {
        } else {
            if (StringUtils.isEmpty(this.liveConfig.getDefaultDepositWay())) {
                ToastUtils.showShort("功能未开启，请稍后重试");
                return;
            }
            LiveDepositConfigResponse.AmountListBean chooseIndex = this.chargeItemAdapter.getChooseIndex();
            PayService payService = ((ChargePayPresenter) this.mPresenter).mPayService;
            int id2 = chooseIndex.getId();
            payService.startSelectPay(id2, chooseIndex.getCoin() + this.liveConfig.getCurrencyName(), chooseIndex.getAmount() / 100, this.liveConfig.getDefaultDepositWay());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void onLoadRetry() {
        super.onLoadRetry();
        ((ChargePayPresenter) this.mPresenter).queryLivePayList();
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void showErrorView() {
        super.showErrorView();
        showContent(false);
    }
}

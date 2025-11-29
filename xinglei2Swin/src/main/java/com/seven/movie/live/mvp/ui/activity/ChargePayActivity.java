package com.seven.movie.live.mvp.ui.activity;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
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
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.integration.AppManager;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.common.utils.OtherAppLinkUtils;
import com.seven.movie.commonres.R$mipmap;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.pay.service.PayService;
import com.seven.movie.live.R$drawable;
import com.seven.movie.live.R$id;
import com.seven.movie.live.R$layout;
import com.seven.movie.live.di.component.DaggerChargePayComponent;
import com.seven.movie.live.mvp.contract.ChargePayContract.View;
import com.seven.movie.live.mvp.model.entity.rep.LiveDepositConfigResponse;
import com.seven.movie.live.mvp.presenter.ChargePayPresenter;
import com.seven.movie.live.mvp.ui.adapter.ChargeItemAdapter;

public class ChargePayActivity extends HLWBaseActivity<ChargePayPresenter> implements View {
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

    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerChargePayComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    protected int getLayoutId() {
        return R$layout.activity_charge_pay;
    }

    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitleAndRTxt("充值", "客服");
        this.mTitleBarView.chooseWhiteTheme();
        Drawable drawable = ContextCompat.getDrawable(getBaseContext(), R$mipmap.rchg_nav_service);
        int dpToPixel = (int) DeviceUtils.dpToPixel(getBaseContext(), 14.0f);
        drawable.setBounds(0, 0, dpToPixel, dpToPixel);
        this.mTitleBarView.setRightTxtDrawable(drawable);
    }

    protected void onResume() {
        super.onResume();
        ((ChargePayPresenter) this.mPresenter).queryLivePayList();
    }

    protected void onRightTitleClick() {
        super.onRightTitleClick();
        LiveDepositConfigResponse liveDepositConfigResponse = this.liveConfig;
        if (liveDepositConfigResponse != null) {
            OtherAppLinkUtils.openPotatoUrl(this, liveDepositConfigResponse.getCustomerServiceLink());
        }
    }

    protected void initWidget() {
        super.initWidget();
        showContent(false);
        this.chargeItemAdapter = new ChargeItemAdapter();
        this.rvFrame.setLayoutManager(new GridLayoutManager(getBaseContext(), 3));
        this.rvFrame.setAdapter(this.chargeItemAdapter);
    }

    public void showContent(boolean z) {
        this.content.setVisibility(z ? false : true);
    }

    public void updateLivePayList(LiveDepositConfigResponse liveDepositConfigResponse) {
        if (liveDepositConfigResponse != null) {
            showContent(true);
            this.liveConfig = liveDepositConfigResponse;
            if (liveDepositConfigResponse.getCustomerServiceLink() == null || liveDepositConfigResponse.getCustomerServiceLink().isEmpty()) {
                this.mTitleBarView.hideRightTxt();
            }
            TextView textView = this.textAccount;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("账号：");
            stringBuilder.append(liveDepositConfigResponse.getCellphone());
            textView.setText(stringBuilder.toString());
            textView = this.textLeft;
            stringBuilder = new StringBuilder();
            stringBuilder.append(liveDepositConfigResponse.getDepositBalance());
            stringBuilder.append("");
            textView.setText(stringBuilder.toString());
            this.textMoney.setText(liveDepositConfigResponse.getCurrencyName());
            this.chargeItemAdapter.setCoinName(liveDepositConfigResponse.getCurrencyName());
            this.chargeItemAdapter.setData(liveDepositConfigResponse.getAmountList());
            if (StringUtils.isEmpty(this.liveConfig.getDefaultDepositWay()) != null) {
                this.textCharge.setBackgroundResource(R$drawable.btn_modify_nomal);
            } else {
                this.textCharge.setBackgroundResource(R$drawable.btn_jump_pressed);
            }
        }
    }

    @OnClick({2131427496, 2131428950})
    public void onClick(android.view.View view) {
        view = view.getId();
        if (view == R$id.btn_record) {
            view = new Bundle();
            view.putInt(ApiConstant.DATA, 2);
            view.putString(ApiConstant.WEB_URL, this.liveConfig.getCustomerServiceLink());
            Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.PAY_CHARGE_RECORD, view);
        } else if (view == R$id.text_charge) {
            if (StringUtils.isEmpty(this.liveConfig.getDefaultDepositWay()) != null) {
                ToastUtils.showShort("功能未开启，请稍后重试");
                return;
            }
            view = this.chargeItemAdapter.getChooseIndex();
            PayService payService = ((ChargePayPresenter) this.mPresenter).mPayService;
            int id = view.getId();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(view.getCoin());
            stringBuilder.append(this.liveConfig.getCurrencyName());
            payService.startSelectPay(id, stringBuilder.toString(), view.getAmount() / 100, this.liveConfig.getDefaultDepositWay());
        }
    }

    protected void onLoadRetry() {
        super.onLoadRetry();
        ((ChargePayPresenter) this.mPresenter).queryLivePayList();
    }

    public void showErrorView() {
        super.showErrorView();
        showContent(false);
    }
}

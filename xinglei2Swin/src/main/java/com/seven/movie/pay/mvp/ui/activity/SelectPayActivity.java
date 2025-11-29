package com.seven.movie.pay.mvp.ui.activity;

import android.graphics.drawable.Drawable;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.LayoutManager;
import butterknife.BindView;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.common.use.util.StringUtils;
import com.common.use.util.ToastUtils;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.utils.ArmsUtils;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.R$mipmap;
import com.seven.movie.commonres.utils.WebViewUtils;
import com.seven.movie.commonres.widget.dialog.BuyDialog;
import com.seven.movie.commonres.widget.dialog.BuySuccessDialog;
import com.seven.movie.commonres.widget.dialog.JumpDialog;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.pay.bean.rep.PayResultp;
import com.seven.movie.commonservice.pay.bean.rep.VIPInfop;
import com.seven.movie.pay.R;
import com.seven.movie.pay.di.component.DaggerSelectPayComponent;
import com.seven.movie.pay.mvp.contract.SelectPayContract.View;
import com.seven.movie.pay.mvp.presenter.SelectPayPresenter;
import com.seven.movie.pay.mvp.ui.adapter.PayListAdapter;
import java.util.List;
import org.simple.eventbus.EventBus;

public class SelectPayActivity extends HLWBaseActivity<SelectPayPresenter> implements View {
    private boolean isPay = false;
    private JumpDialog jumpDialog;
    @BindView(2131427727)
    LinearLayout llEmpty;
    private BuyDialog mBuyDialog;
    private BuySuccessDialog mBuySuccessDialog;
    private LayoutManager mLayoutManager;
    @BindView(2131427722)
    LinearLayout mLlContent;
    private PayListAdapter mPayListAdapter;
    @BindView(2131427903)
    RelativeLayout mRlError;
    private SessionUser mSessionUser;
    @BindView(2131427943)
    RecyclerView rvList;
    @BindView(2131428040)
    TextView textName;
    @BindView(2131428183)
    TextView tvMoney;
    @BindView(2131428222)
    TextView tvPay;
    private String type = "";

    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerSelectPayComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    protected int getLayoutId() {
        return R.layout.activity_select_pay;
    }

    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitleAndRTxt(ArmsUtils.getString(this, R.string.select_pay), "客服");
        this.mTitleBarView.chooseWhiteTheme();
        Drawable drawable = ContextCompat.getDrawable(getBaseContext(), R$mipmap.rchg_nav_service);
        int dpToPixel = (int) DeviceUtils.dpToPixel(getBaseContext(), 14.0f);
        drawable.setBounds(0, 0, dpToPixel, dpToPixel);
        this.mTitleBarView.setRightTxtDrawable(drawable);
    }

    protected void initWidget() {
        super.initWidget();
        initRecyclerView();
        initLoading();
    }

    protected void onRightTitleClick() {
        super.onRightTitleClick();
        ((SelectPayPresenter) this.mPresenter).setServiceChat(this, SessionManager.getDefault().getSessionBrand().getPayChatUrl());
    }

    public void initRecyclerView() {
        this.mPayListAdapter = new PayListAdapter(R.layout.item_pay);
        this.mLayoutManager = new LinearLayoutManager(this);
        this.rvList.setLayoutManager(this.mLayoutManager);
        this.rvList.setAdapter(this.mPayListAdapter);
        this.mPayListAdapter.setOnItemClickListener(new -$$Lambda$SelectPayActivity$YhCocp8IigqGbGwg1pM1r1pSRvs(this));
    }

    public /* synthetic */ void lambda$initRecyclerView$0$SelectPayActivity(BaseQuickAdapter baseQuickAdapter, android.view.View view, int i) {
        ((SelectPayPresenter) this.mPresenter).setPaymentInfo(this.mPayListAdapter.getData(), i);
        this.mPayListAdapter.notifyDataSetChanged();
    }

    public void setData(List<String> list) {
        list = ((SelectPayPresenter) this.mPresenter).setPaymentData(this, list);
        ((SelectPayPresenter) this.mPresenter).setSelected(true);
        this.mPayListAdapter.setNewData(list);
        this.llEmpty.setVisibility(8);
        this.rvList.setVisibility(0);
    }

    public void showNewEmptyView() {
        ((SelectPayPresenter) this.mPresenter).setSelected(false);
        this.llEmpty.setVisibility(0);
        this.rvList.setVisibility(8);
        this.mLlContent.setVisibility(0);
        this.mRlError.setVisibility(8);
    }

    public void setSelectBtn() {
        this.tvPay.setEnabled(true);
        this.tvPay.setBackgroundResource(R.drawable.btn_white_nomal);
    }

    public void setNormalBtn() {
        this.tvPay.setEnabled(false);
        this.tvPay.setBackgroundResource(R.drawable.btn_white_enable_nomal);
    }

    public void agentPay(int i, int i2) {
        ((SelectPayPresenter) this.mPresenter).getVerificationPaymentInfo(i, i2);
    }

    public void balancePay(VIPInfop vIPInfop) {
        this.mBuySuccessDialog = new BuySuccessDialog(this);
        this.mBuySuccessDialog.setIvIcon(((SelectPayPresenter) this.mPresenter).getResId());
        this.mBuySuccessDialog.setTitle(vIPInfop.getName());
        this.mBuySuccessDialog.setContent(((SelectPayPresenter) this.mPresenter).getDesInfo());
        this.mBuySuccessDialog.setInfo(vIPInfop.getFunctionDTOListStr());
        this.mBuySuccessDialog.show();
    }

    public void otherPay(PayResultp payResultp) {
        this.type = payResultp.getPayType();
        this.isPay = true;
        WebViewUtils.startWebViewActivity(this, payResultp.getPayUrl(), "");
    }

    public void showMyLoading(String str) {
        this.mLoadingDialog.setText(str);
        this.mLoadingDialog.showDialog();
    }

    public void hiddenMyLoading() {
        this.mLoadingDialog.hiddenDialog();
    }

    public void setPrice(String str) {
        this.tvMoney.setText(str);
    }

    public void setName(String str) {
        if (StringUtils.isNotEmpty(str)) {
            this.textName.setText(str);
        }
    }

    public void paySuccess() {
        BuyDialog buyDialog = this.mBuyDialog;
        if (buyDialog != null) {
            buyDialog.setFinish(1);
        }
        showMessage("充值成功");
        if (!this.type.equals(SelectPayPresenter.CHARGE_LIVE)) {
            if (((SelectPayPresenter) this.mPresenter).getBuyType() == 2) {
                StartActivityUtils.promotionInvatationBuy();
            }
            EventBus.getDefault().post(Integer.valueOf(5), EventBusHub.REFRESH_USERINFO);
            EventBus.getDefault().post(Boolean.valueOf(true), EventBusHub.CLOSE_BUY);
            killMyself();
        }
    }

    public void payFailure() {
        BuyDialog buyDialog = this.mBuyDialog;
        if (buyDialog != null) {
            buyDialog.setFinish(2);
        }
        showLongMessage("订单处理中，稍后请在我的充值中查看");
    }

    public void showResultDialog() {
        this.mBuyDialog = new BuyDialog(this);
        this.mBuyDialog.showDialog();
        this.mBuyDialog.startTimer();
    }

    public void showNewErrorView() {
        this.mLlContent.setVisibility(8);
        this.mRlError.setVisibility(0);
    }

    public void showData() {
        this.mLlContent.setVisibility(0);
        this.mRlError.setVisibility(8);
    }

    @OnClick({2131428222, 2131428104})
    public void onClick(android.view.View view) {
        view = view.getId();
        if (view == R.id.tv_pay) {
            ((SelectPayPresenter) this.mPresenter).getPayResultInfo(((SelectPayPresenter) this.mPresenter).getSelectedPayment(this.mPayListAdapter.getData()));
        } else if (view == R.id.tv_btn_error) {
            ((SelectPayPresenter) this.mPresenter).getPaymentInfo();
        }
    }

    public void killMyself() {
        finish();
    }

    public void showLongMessage(@NonNull String str) {
        ToastUtils.showLong(str);
    }

    protected void onResume() {
        super.onResume();
        if (this.isPay) {
            this.isPay = false;
            ((SelectPayPresenter) this.mPresenter).buyResult();
        }
    }
}

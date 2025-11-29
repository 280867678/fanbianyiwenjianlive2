package com.seven.movie.pay.mvp.p097ui.activity;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.common.use.util.StringUtils;
import com.common.use.util.ToastUtils;
import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.utils.ArmsUtils;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonres.utils.WebViewUtils;
import com.seven.movie.commonres.widget.dialog.BuyDialog;
import com.seven.movie.commonres.widget.dialog.BuySuccessDialog;
import com.seven.movie.commonres.widget.dialog.JumpDialog;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.pay.bean.rep.PayResultp;
import com.seven.movie.commonservice.pay.bean.rep.Payp;
import com.seven.movie.commonservice.pay.bean.rep.VIPInfop;
import com.seven.movie.pay.C5080R;
import com.seven.movie.pay.mvp.contract.SelectPayContract;
import com.seven.movie.pay.mvp.p097ui.adapter.PayListAdapter;
import com.seven.movie.pay.mvp.presenter.SelectPayPresenter;
import com.seven.movie.pay.p096di.component.DaggerSelectPayComponent;
import java.util.List;
import org.simple.eventbus.EventBus;

/* renamed from: com.seven.movie.pay.mvp.ui.activity.SelectPayActivity */
/* loaded from: classes2.dex */
public class SelectPayActivity extends HLWBaseActivity<SelectPayPresenter> implements SelectPayContract.View {
    private JumpDialog jumpDialog;
    @BindView(2131427732)
    LinearLayout llEmpty;
    private BuyDialog mBuyDialog;
    private BuySuccessDialog mBuySuccessDialog;
    private RecyclerView.LayoutManager mLayoutManager;
    @BindView(2131427727)
    LinearLayout mLlContent;
    private PayListAdapter mPayListAdapter;
    @BindView(2131427908)
    RelativeLayout mRlError;
    private SessionUser mSessionUser;
    @BindView(2131427949)
    RecyclerView rvList;
    @BindView(2131428046)
    TextView textName;
    @BindView(2131428189)
    TextView tvMoney;
    @BindView(2131428228)
    TextView tvPay;
    private boolean isPay = false;
    private String type = "";

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerSelectPayComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C5080R.C5087layout.activity_select_pay;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitleAndRTxt(ArmsUtils.getString(this, C5080R.string.select_pay), "客服");
        this.mTitleBarView.chooseWhiteTheme();
        Drawable drawable = ContextCompat.getDrawable(getBaseContext(), C4053R.mipmap.rchg_nav_service);
        int dpToPixel = (int) DeviceUtils.dpToPixel(getBaseContext(), 14.0f);
        drawable.setBounds(0, 0, dpToPixel, dpToPixel);
        this.mTitleBarView.setRightTxtDrawable(drawable);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        initRecyclerView();
        initLoading();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void onRightTitleClick() {
        super.onRightTitleClick();
        ((SelectPayPresenter) this.mPresenter).setServiceChat(this, SessionManager.getDefault().getSessionBrand().getPayChatUrl());
    }

    public void initRecyclerView() {
        this.mPayListAdapter = new PayListAdapter(C5080R.C5087layout.item_pay);
        this.mLayoutManager = new LinearLayoutManager(this);
        this.rvList.setLayoutManager(this.mLayoutManager);
        this.rvList.setAdapter(this.mPayListAdapter);
        this.mPayListAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.seven.movie.pay.mvp.ui.activity.-$$Lambda$SelectPayActivity$YhCocp8IigqGbGwg1pM1r1pSRvs
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                SelectPayActivity.this.lambda$initRecyclerView$0$SelectPayActivity(baseQuickAdapter, view, i);
            }
        });
    }

    public /* synthetic */ void lambda$initRecyclerView$0$SelectPayActivity(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        ((SelectPayPresenter) this.mPresenter).setPaymentInfo(this.mPayListAdapter.getData(), i);
        this.mPayListAdapter.notifyDataSetChanged();
    }

    @Override // com.seven.movie.pay.mvp.contract.SelectPayContract.View
    public void setData(List<String> list) {
        List<Payp> paymentData = ((SelectPayPresenter) this.mPresenter).setPaymentData(this, list);
        ((SelectPayPresenter) this.mPresenter).setSelected(true);
        this.mPayListAdapter.setNewData(paymentData);
        this.llEmpty.setVisibility(8);
        this.rvList.setVisibility(0);
    }

    @Override // com.seven.movie.pay.mvp.contract.SelectPayContract.View
    public void showNewEmptyView() {
        ((SelectPayPresenter) this.mPresenter).setSelected(false);
        this.llEmpty.setVisibility(0);
        this.rvList.setVisibility(8);
        this.mLlContent.setVisibility(0);
        this.mRlError.setVisibility(8);
    }

    @Override // com.seven.movie.pay.mvp.contract.SelectPayContract.View
    public void setSelectBtn() {
        this.tvPay.setEnabled(true);
        this.tvPay.setBackgroundResource(C5080R.C5084drawable.btn_white_nomal);
    }

    @Override // com.seven.movie.pay.mvp.contract.SelectPayContract.View
    public void setNormalBtn() {
        this.tvPay.setEnabled(false);
        this.tvPay.setBackgroundResource(C5080R.C5084drawable.btn_white_enable_nomal);
    }

    @Override // com.seven.movie.pay.mvp.contract.SelectPayContract.View
    public void agentPay(int i, int i2) {
        ((SelectPayPresenter) this.mPresenter).getVerificationPaymentInfo(i, i2);
    }

    @Override // com.seven.movie.pay.mvp.contract.SelectPayContract.View
    public void balancePay(VIPInfop vIPInfop) {
        this.mBuySuccessDialog = new BuySuccessDialog(this);
        this.mBuySuccessDialog.setIvIcon(((SelectPayPresenter) this.mPresenter).getResId());
        this.mBuySuccessDialog.setTitle(vIPInfop.getName());
        this.mBuySuccessDialog.setContent(((SelectPayPresenter) this.mPresenter).getDesInfo());
        this.mBuySuccessDialog.setInfo(vIPInfop.getFunctionDTOListStr());
        this.mBuySuccessDialog.show();
    }

    @Override // com.seven.movie.pay.mvp.contract.SelectPayContract.View
    public void otherPay(PayResultp payResultp) {
        this.type = payResultp.getPayType();
        this.isPay = true;
        WebViewUtils.startWebViewActivity(this, payResultp.getPayUrl(), "");
    }

    @Override // com.seven.movie.pay.mvp.contract.SelectPayContract.View
    public void showMyLoading(String str) {
        this.mLoadingDialog.setText(str);
        this.mLoadingDialog.showDialog();
    }

    @Override // com.seven.movie.pay.mvp.contract.SelectPayContract.View
    public void hiddenMyLoading() {
        this.mLoadingDialog.hiddenDialog();
    }

    @Override // com.seven.movie.pay.mvp.contract.SelectPayContract.View
    public void setPrice(String str) {
        this.tvMoney.setText(str);
    }

    @Override // com.seven.movie.pay.mvp.contract.SelectPayContract.View
    public void setName(String str) {
        if (StringUtils.isNotEmpty(str)) {
            this.textName.setText(str);
        }
    }

    @Override // com.seven.movie.pay.mvp.contract.SelectPayContract.View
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
            EventBus.getDefault().post(5, EventBusHub.REFRESH_USERINFO);
            EventBus.getDefault().post(true, EventBusHub.CLOSE_BUY);
            killMyself();
        }
    }

    @Override // com.seven.movie.pay.mvp.contract.SelectPayContract.View
    public void payFailure() {
        BuyDialog buyDialog = this.mBuyDialog;
        if (buyDialog != null) {
            buyDialog.setFinish(2);
        }
        showLongMessage("订单处理中，稍后请在我的充值中查看");
    }

    @Override // com.seven.movie.pay.mvp.contract.SelectPayContract.View
    public void showResultDialog() {
        this.mBuyDialog = new BuyDialog(this);
        this.mBuyDialog.showDialog();
        this.mBuyDialog.startTimer();
    }

    @Override // com.seven.movie.pay.mvp.contract.SelectPayContract.View
    public void showNewErrorView() {
        this.mLlContent.setVisibility(8);
        this.mRlError.setVisibility(0);
    }

    @Override // com.seven.movie.pay.mvp.contract.SelectPayContract.View
    public void showData() {
        this.mLlContent.setVisibility(0);
        this.mRlError.setVisibility(8);
    }

    @OnClick({2131428228, 2131428110})
    public void onClick(View view) {
        int id = view.getId();
        if (id == C5080R.C5085id.tv_pay) {
            ((SelectPayPresenter) this.mPresenter).getPayResultInfo(((SelectPayPresenter) this.mPresenter).getSelectedPayment(this.mPayListAdapter.getData()));
        } else if (id == C5080R.C5085id.tv_btn_error) {
            ((SelectPayPresenter) this.mPresenter).getPaymentInfo();
        }
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void killMyself() {
        finish();
    }

    public void showLongMessage(@NonNull String str) {
        ToastUtils.showLong(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.isPay) {
            this.isPay = false;
            ((SelectPayPresenter) this.mPresenter).buyResult();
        }
    }
}

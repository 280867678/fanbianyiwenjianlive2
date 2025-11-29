package com.seven.movie.agent.mvp.p063ui.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.OnClick;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.common.use.util.StringUtils;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.agent.C3727R;
import com.seven.movie.agent.mvp.contract.AgentWalletContract;
import com.seven.movie.agent.mvp.presenter.AgentWalletPresenter;
import com.seven.movie.agent.mvp.presenter.PaymentDetailPresenter;
import com.seven.movie.agent.p062di.component.DaggerAgentWalletComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.widget.dialog.JumpDialog;
import com.seven.movie.commonres.widget.dialog.LoadingDialog;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.cache.session.SessionManager;

@Route(path = RouterHub.AGENT_WALLET)
/* renamed from: com.seven.movie.agent.mvp.ui.activity.AgentWalletActivity */
/* loaded from: classes9.dex */
public class AgentWalletActivity extends HLWBaseActivity<AgentWalletPresenter> implements AgentWalletContract.View {
    @BindView(2131427441)
    TextView btnAgentInviteMoreUser;
    @BindView(2131427442)
    TextView btnAgentNowBuy;
    @BindView(2131427443)
    TextView btnAgentViewMoreDetail;
    @BindView(2131427444)
    TextView btnAgentWithdraw;
    @BindView(2131427692)
    LinearLayout llAgentIncomeDetailContainer;
    @BindView(2131427693)
    LinearLayout llAgentIncomeDetailHeader;
    private LoadingDialog loadingNetDialog;
    @BindView(2131427906)
    RecyclerView rvAgentIncome;
    @BindView(2131428054)
    TextView tvAgentCurrentIncome;
    @BindView(2131428055)
    TextView tvAgentCurrentNewAddition;
    @BindView(2131428056)
    TextView tvAgentDownloadPerson;
    @BindView(2131428057)
    TextView tvAgentDownloadPersonFive;
    @BindView(2131428058)
    TextView tvAgentDownloadPersonFour;
    @BindView(2131428059)
    TextView tvAgentDownloadPersonOne;
    @BindView(2131428060)
    TextView tvAgentDownloadPersonThree;
    @BindView(2131428061)
    TextView tvAgentDownloadPersonTwo;
    @BindView(2131428062)
    TextView tvAgentMoney;
    @BindView(2131428243)
    View viewAgentIncomeDetailLine;

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerAgentWalletComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C3727R.C3734layout.activity_agent_wallet;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitleAndRTxt("代理赚钱", "如何赚钱");
        this.mTitleBarView.chooseWhiteTheme();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void onRightTitleClick() {
        super.onRightTitleClick();
        startActivity(new Intent(this, AgentMakeMoneyIntroActivity.class));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        this.loadingNetDialog = new LoadingDialog(this, 1);
    }

    @Override // com.seven.movie.agent.mvp.contract.AgentWalletContract.View
    public void showAgentMoney(String str, String str2, String str3, String str4) {
        this.tvAgentMoney.setText(str);
        this.tvAgentDownloadPerson.setText(str2);
        this.tvAgentCurrentIncome.setText(str3);
        this.tvAgentCurrentNewAddition.setText(str4);
    }

    @Override // com.seven.movie.agent.mvp.contract.AgentWalletContract.View
    public void showAgentLevelPerson(String str, String str2, String str3, String str4, String str5) {
        showLevelPerson(str, this.tvAgentDownloadPersonOne);
        showLevelPerson(str2, this.tvAgentDownloadPersonTwo);
        showLevelPerson(str3, this.tvAgentDownloadPersonThree);
        showLevelPerson(str4, this.tvAgentDownloadPersonFour);
        showLevelPerson(str5, this.tvAgentDownloadPersonFive);
    }

    private void showLevelPerson(String str, TextView textView) {
        if (StringUtils.isEmpty(str)) {
            textView.setText("0");
        } else {
            textView.setText(str);
        }
    }

    @Override // com.seven.movie.agent.mvp.contract.AgentWalletContract.View
    public void showDownloadPerson(BaseQuickAdapter baseQuickAdapter) {
        showIncomeDetail();
        if (baseQuickAdapter != null) {
            this.rvAgentIncome.setLayoutManager(new LinearLayoutManager(this));
            this.rvAgentIncome.setAdapter(baseQuickAdapter);
        }
    }

    @Override // com.seven.movie.agent.mvp.contract.AgentWalletContract.View
    public void showIncomeDetail() {
        this.viewAgentIncomeDetailLine.setVisibility(0);
        this.llAgentIncomeDetailHeader.setVisibility(0);
        this.llAgentIncomeDetailContainer.setVisibility(0);
    }

    @Override // com.seven.movie.agent.mvp.contract.AgentWalletContract.View
    public void hideIncomeDetail() {
        this.viewAgentIncomeDetailLine.setVisibility(8);
        this.llAgentIncomeDetailHeader.setVisibility(8);
        this.llAgentIncomeDetailContainer.setVisibility(8);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void showLoadingView() {
        this.loadingNetDialog.showDialog();
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void hiddenLoading() {
        this.loadingNetDialog.hiddenDialog();
    }

    @OnClick({2131427444, 2131427441, 2131427443, 2131427442})
    public void onViewClicked(View view) {
        int id = view.getId();
        if (id == C3727R.C3732id.btn_agent_withdraw) {
            if (StartActivityUtils.isLogin()) {
                StartActivityUtils.withDraw();
            }
        } else if (id == C3727R.C3732id.btn_agent_invite_more_user) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("type", true);
            Utils.navigation(this, RouterHub.USER_SHARE_QR, bundle);
        } else if (id == C3727R.C3732id.btn_agent_view_more_detail) {
            PaymentDetailPresenter.startActivity(this);
        } else if (id == C3727R.C3732id.btn_agent_now_buy) {
            showBuyAgent();
        }
    }

    private void showBuyAgent() {
        if (SessionManager.getDefault().isPromotion()) {
            StartActivityUtils.promotionInvatationBuy();
            return;
        }
        JumpDialog jumpDialog = new JumpDialog(this, true, false);
        jumpDialog.setRightText("购买代理员");
        jumpDialog.setContent("请先成为代理员，才可享有此福利");
        jumpDialog.onConfirmClickListener(new View.OnClickListener() { // from class: com.seven.movie.agent.mvp.ui.activity.AgentWalletActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                StartActivityUtils.promotionInvatationBuy();
            }
        });
        jumpDialog.show();
    }
}

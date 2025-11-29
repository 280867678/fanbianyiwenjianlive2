package com.seven.movie.agent.mvp.ui.activity;

import android.app.Activity;
import android.app.Dialog;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.Unbinder;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.util.ToastUtils;
import com.jess.arms.integration.AppManager;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.agent.R;
import com.seven.movie.commonres.utils.AnimationUtil;
import com.seven.movie.commonres.widget.KeyBoardView;
import com.seven.movie.commonres.widget.dialog.LoadingDialog;
import com.seven.movie.commonsdk.core.RouterHub.AgentComponent;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.commonservice.utils.MoneyUtils;
import com.seven.movie.commonservice.wallet.bean.QuotaConversionWalletp;
import com.seven.movie.commonservice.wallet.bean.Recyclingq;
import com.seven.movie.commonservice.wallet.service.WalletModelService;

@Route(path = "/agent/RecyclingDialogNewActivity")
public class RecyclingDialogNewActivity extends Activity {
    private long balance;
    @BindView(2131427667)
    KeyBoardView kvView;
    @BindView(2131427740)
    RelativeLayout llTwoBtn;
    private LoadingDialog loadingNetDialog;
    @BindView(2131427705)
    LinearLayout mLlDialog;
    private QuotaConversionWalletp mQuotaConversionWalletp;
    Unbinder mUnbinder;
    WalletModelService mWalletModelService;
    @BindView(2131427870)
    RelativeLayout rlBg;
    @BindView(2131427879)
    RelativeLayout rlInput;
    @BindView(2131428063)
    TextView tvAll;
    @BindView(2131428120)
    TextView tvInput;
    @BindView(2131428126)
    TextView tvLeft;
    @BindView(2131428186)
    TextView tvRight;
    @BindView(2131428201)
    TextView tvTitle;
    private int type;

    static /* synthetic */ void lambda$initView$0(View view) {
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_recyling_dialog);
        this.mUnbinder = ButterKnife.bind(this);
        setConfirmEnable(null);
        initData();
        initView();
        initDialog();
        initRequest();
    }

    public void initDialog() {
        this.loadingNetDialog = new LoadingDialog(this, 1);
    }

    public void initView() {
        AnimationUtil.startMoveToBottom(this.mLlDialog, 300);
        this.mLlDialog.setVisibility(0);
        this.kvView.setMaxValue(this.type == 1 ? this.balance : this.mQuotaConversionWalletp.getBalance());
        this.kvView.setInputListener(new RecyclingDialogNewActivity$1(this));
        this.kvView.setOnClickListener(-$$Lambda$RecyclingDialogNewActivity$uju39JR7zHbfaos4bCm88ec9SSk.INSTANCE);
    }

    public void initRequest() {
        this.mWalletModelService = (WalletModelService) ARouterUtils.convertServiceForUri(AgentComponent.AGRENT_MODEL_SERVICE);
        this.mWalletModelService.initModelService(ArmsUtils.obtainAppComponentFromContext(AppManager.getAppManager().getApp()).repositoryManager());
    }

    public void requestTransfer(int i, int i2, long j) {
        if (i == 1) {
            if (j == 0) {
                ToastUtils.showShort("转入金额不能为0");
                return;
            } else if (j > this.balance) {
                ToastUtils.showShort("转入金额大于了账户余额");
                return;
            }
        } else if (j == 0) {
            ToastUtils.showShort("转出金额不能为0");
            return;
        } else if (j > this.mQuotaConversionWalletp.getBalance()) {
            ToastUtils.showShort("转出金额大于了游戏余额");
            return;
        }
        Recyclingq recyclingq = new Recyclingq();
        recyclingq.setOperateType(i);
        recyclingq.setPlatformId(i2);
        recyclingq.setTradeAmount(j);
        this.loadingNetDialog.showDialog();
        this.mWalletModelService.transfer(-$$Lambda$RecyclingDialogNewActivity$GCoJdzCASPjoJuGiOv-tl1go1gg.INSTANCE, new RecyclingDialogNewActivity$2(this), recyclingq);
    }

    public void initData() {
        this.type = getIntent().getIntExtra("type", 0);
        this.mQuotaConversionWalletp = (QuotaConversionWalletp) getIntent().getParcelableExtra(ApiConstant.DATA);
        this.balance = getIntent().getLongExtra("balance", 0);
        initDialog(this.type);
    }

    public void initDialog(int i) {
        this.tvTitle.setText(i == 1 ? "转入" : "转出");
        this.tvAll.setText(i == 1 ? "全部转入" : "全部转出");
    }

    @OnClick({2131427879, 2131427870, 2131428186, 2131427705, 2131428126, 2131428063})
    public void onClick(View view) {
        view = view.getId();
        boolean z = false;
        if (view == R.id.rl_input) {
            this.kvView.setText(this.tvInput.getText().toString());
            AnimationUtil.startMoveToBottom(this.kvView, 200);
            this.kvView.setVisibility(0);
        } else if (view == R.id.rl_bg) {
            if (this.kvView.getVisibility() == null) {
                AnimationUtil.startBottomToGone(this.kvView);
                this.kvView.setVisibility(8);
                return;
            }
            finish();
        } else if (view == R.id.tv_right) {
            requestTransfer(this.type, this.mQuotaConversionWalletp.getPlatformId(), MoneyUtils.getStringToIntMoney(this.tvInput.getText().toString()));
        } else if (view != R.id.ll_dialog) {
            if (view == R.id.tv_left) {
                finish();
            } else if (view == R.id.tv_all) {
                this.tvInput.setText(this.type == 1 ? MoneyUtils.getRealMoneyCent(this.balance) : this.mQuotaConversionWalletp.getHandleBalance());
                this.kvView.setText(this.tvInput.getText().toString());
                if (this.tvInput.getText().toString().length() > null) {
                    z = true;
                }
                setConfirmEnable(z);
            }
        }
    }

    public void setConfirmEnable(boolean z) {
        this.tvRight.setEnabled(z);
        this.tvRight.setBackgroundResource(z ? R.drawable.tv_recycling_confirm_bg : R.drawable.btn_white_enable_nomal);
        this.tvRight.setTextColor(ContextCompat.getColor(this, z ? R.color.text_title : R.color.text_9f));
    }

    protected void onDestroy() {
        super.onDestroy();
        Unbinder unbinder = this.mUnbinder;
        if (unbinder != null) {
            unbinder.unbind();
        }
    }

    public void finish() {
        super.finish();
        if (VERSION.SDK_INT >= 16) {
            overridePendingTransition(R.anim.dialog_enter, R.anim.dialog_exit);
        }
    }

    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 4) {
            Dialog dialog = this.loadingNetDialog;
            if (dialog != null && dialog.isShowing()) {
                this.loadingNetDialog.dismiss();
                return false;
            } else if (this.kvView.getVisibility() == 0) {
                AnimationUtil.startBottomToGone(this.kvView);
                this.kvView.setVisibility(8);
                return false;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }
}

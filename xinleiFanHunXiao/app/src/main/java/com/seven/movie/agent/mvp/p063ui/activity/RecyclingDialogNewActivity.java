package com.seven.movie.agent.mvp.p063ui.activity;

import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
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
import com.google.gson.internal.LinkedTreeMap;
import com.jess.arms.integration.AppManager;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.agent.C3727R;
import com.seven.movie.agent.mvp.p063ui.activity.RecyclingDialogNewActivity;
import com.seven.movie.commonres.utils.AnimationUtil;
import com.seven.movie.commonres.widget.KeyBoardView;
import com.seven.movie.commonres.widget.dialog.JumpDialog;
import com.seven.movie.commonres.widget.dialog.LoadingDialog;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.api.ResultCode;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.commonservice.utils.MoneyUtils;
import com.seven.movie.commonservice.wallet.bean.QuotaConversionWalletp;
import com.seven.movie.commonservice.wallet.bean.Recyclingq;
import com.seven.movie.commonservice.wallet.service.WalletModelService;
import org.simple.eventbus.EventBus;

@Route(path = RouterHub.AGENT_RECYCLING_DIALOG)
/* renamed from: com.seven.movie.agent.mvp.ui.activity.RecyclingDialogNewActivity */
/* loaded from: classes8.dex */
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

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$initView$0(View view) {
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C3727R.C3734layout.activity_recyling_dialog);
        this.mUnbinder = ButterKnife.bind(this);
        setConfirmEnable(false);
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
        this.kvView.setInputListener(new KeyBoardView.OnClickNumListener() { // from class: com.seven.movie.agent.mvp.ui.activity.RecyclingDialogNewActivity.1
            @Override // com.seven.movie.commonres.widget.KeyBoardView.OnClickNumListener
            public void onInputNum(String str) {
                RecyclingDialogNewActivity.this.setConfirmEnable(!TextUtils.isEmpty(str));
                RecyclingDialogNewActivity.this.tvInput.setText(str);
            }
        });
        this.kvView.setOnClickListener($$Lambda$RecyclingDialogNewActivity$uju39JR7zHbfaos4bCm88ec9SSk.INSTANCE);
    }

    public void initRequest() {
        this.mWalletModelService = (WalletModelService) ARouterUtils.convertServiceForUri(RouterHub.AgentComponent.AGRENT_MODEL_SERVICE);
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
        this.mWalletModelService.transfer($$Lambda$RecyclingDialogNewActivity$GCoJdzCASPjoJuGiOvtl1go1gg.INSTANCE, new C38282(), recyclingq);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.seven.movie.agent.mvp.ui.activity.RecyclingDialogNewActivity$2 */
    /* loaded from: classes9.dex */
    public class C38282 implements NetModelCallback<LinkedTreeMap<String, Double>> {
        @Override // com.seven.movie.commonservice.common.NetModelCallback
        public /* synthetic */ void onError(Throwable th) {
            NetModelCallback.CC.$default$onError(this, th);
        }

        C38282() {
        }

        public void onSuccess(LinkedTreeMap<String, Double> linkedTreeMap) {
            EventBus.getDefault().post(linkedTreeMap, EventBusHub.QUOTA_CONVERSION_INTO);
            RecyclingDialogNewActivity.this.loadingNetDialog.hiddenDialog();
            RecyclingDialogNewActivity.this.finish();
        }

        @Override // com.seven.movie.commonservice.common.NetModelCallback
        public void onFail(String str) {
            RecyclingDialogNewActivity.this.loadingNetDialog.hiddenDialog();
            if (str.indexOf(ResultCode.RECYCLING_ERROR) >= 0) {
                final JumpDialog jumpDialog = new JumpDialog(AppManager.getAppManager().getTopActivity());
                jumpDialog.setContent("首次转换请在直播间内点击游戏中心-龙虎斗进行充值");
                jumpDialog.show();
                jumpDialog.onConfirmClickListener(new View.OnClickListener() { // from class: com.seven.movie.agent.mvp.ui.activity.-$$Lambda$RecyclingDialogNewActivity$2$T3CQffjoA0LWQUpUAf95bp3w_hQ
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        RecyclingDialogNewActivity.C38282.this.lambda$onFail$0$RecyclingDialogNewActivity$2(jumpDialog, view);
                    }
                });
                return;
            }
            ToastUtils.showShort(str);
        }

        public /* synthetic */ void lambda$onFail$0$RecyclingDialogNewActivity$2(JumpDialog jumpDialog, View view) {
            jumpDialog.dismiss();
            RecyclingDialogNewActivity.this.finish();
            EventBus.getDefault().post("", EventBusHub.GAME.CLOSE_QUOTA);
            EventBus.getDefault().post(9, EventBusHub.MAIN.PAGE_TO_INDEX_ID);
        }
    }

    public void initData() {
        this.type = getIntent().getIntExtra("type", 0);
        this.mQuotaConversionWalletp = (QuotaConversionWalletp) getIntent().getParcelableExtra(ApiConstant.DATA);
        this.balance = getIntent().getLongExtra("balance", 0L);
        initDialog(this.type);
    }

    public void initDialog(int i) {
        this.tvTitle.setText(i == 1 ? "转入" : "转出");
        this.tvAll.setText(i == 1 ? "全部转入" : "全部转出");
    }

    @OnClick({2131427879, 2131427870, 2131428186, 2131427705, 2131428126, 2131428063})
    public void onClick(View view) {
        int id = view.getId();
        boolean z = false;
        if (id == C3727R.C3732id.rl_input) {
            this.kvView.setText(this.tvInput.getText().toString());
            AnimationUtil.startMoveToBottom(this.kvView, 200);
            this.kvView.setVisibility(0);
        } else if (id == C3727R.C3732id.rl_bg) {
            if (this.kvView.getVisibility() == 0) {
                AnimationUtil.startBottomToGone(this.kvView);
                this.kvView.setVisibility(8);
                return;
            }
            finish();
        } else if (id == C3727R.C3732id.tv_right) {
            requestTransfer(this.type, this.mQuotaConversionWalletp.getPlatformId(), MoneyUtils.getStringToIntMoney(this.tvInput.getText().toString()));
        } else if (id != C3727R.C3732id.ll_dialog) {
            if (id == C3727R.C3732id.tv_left) {
                finish();
            } else if (id == C3727R.C3732id.tv_all) {
                this.tvInput.setText(this.type == 1 ? MoneyUtils.getRealMoneyCent(this.balance) : this.mQuotaConversionWalletp.getHandleBalance());
                this.kvView.setText(this.tvInput.getText().toString());
                if (this.tvInput.getText().toString().length() > 0) {
                    z = true;
                }
                setConfirmEnable(z);
            }
        }
    }

    public void setConfirmEnable(boolean z) {
        this.tvRight.setEnabled(z);
        this.tvRight.setBackgroundResource(z ? C3727R.C3731drawable.tv_recycling_confirm_bg : C3727R.C3731drawable.btn_white_enable_nomal);
        this.tvRight.setTextColor(ContextCompat.getColor(this, z ? C3727R.C3730color.text_title : C3727R.C3730color.text_9f));
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        Unbinder unbinder = this.mUnbinder;
        if (unbinder != null) {
            unbinder.unbind();
        }
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        if (Build.VERSION.SDK_INT >= 16) {
            overridePendingTransition(C3727R.C3728anim.dialog_enter, C3727R.C3728anim.dialog_exit);
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 4) {
            LoadingDialog loadingDialog = this.loadingNetDialog;
            if (loadingDialog != null && loadingDialog.isShowing()) {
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

package com.seven.movie.user.mvp.p113ui.activity;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import butterknife.BindView;
import butterknife.OnClick;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonres.widget.dialog.ExchangeSuccessDialog;
import com.seven.movie.commonres.widget.dialog.LoadingDialog;
import com.seven.movie.commonres.widget.dialog.LoginDialog;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.user.C5749R;
import com.seven.movie.user.mvp.contract.RedemptionCodeContract;
import com.seven.movie.user.mvp.model.entity.rep.Redemptionp;
import com.seven.movie.user.mvp.p113ui.fragment.RedemptionMyCodeFragment;
import com.seven.movie.user.mvp.p113ui.fragment.RedemptionRecordFragment;
import com.seven.movie.user.mvp.presenter.RedemptionCodePresenter;
import com.seven.movie.user.p112di.component.DaggerRedemptionCodeComponent;
import com.seven.movie.user.p112di.module.RedemptionCodeModule;
import org.simple.eventbus.EventBus;

@Route(path = RouterHub.USER_REDEMPTION_CODE)
/* renamed from: com.seven.movie.user.mvp.ui.activity.RedemptionCodeActivity */
/* loaded from: classes6.dex */
public class RedemptionCodeActivity extends HLWBaseActivity<RedemptionCodePresenter> implements RedemptionCodeContract.View {
    @BindView(2131427610)
    EditText etUserRedemption;
    private LoginDialog loginDialog;
    private ExchangeSuccessDialog mDialog;
    private LoadingDialog mLoadingDialog;
    @BindView(2131428597)
    TextView tvExchangeRecord;
    @BindView(2131428669)
    TextView tvMyCode;
    @BindView(2131428839)
    TextView tvUserRedemption;
    private int selectType = 1;
    private boolean isInit = false;

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerRedemptionCodeComponent.builder().appComponent(appComponent).redemptionCodeModule(new RedemptionCodeModule(this)).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C5749R.C5756layout.activity_redemption_code;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle(ArmsUtils.getString(getBaseContext(), C5749R.string.user_redemption_code));
        this.mTitleBarView.chooseWhiteTheme();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        this.mLoadingDialog = new LoadingDialog(this);
        initRecyerView();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
    }

    @Override // com.seven.movie.user.mvp.contract.RedemptionCodeContract.View
    public void initIsLogin() {
        if (this.loginDialog == null) {
            this.loginDialog = new LoginDialog(this);
            this.loginDialog.setText("使用此功能，请先登录");
            this.loginDialog.setRightOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.-$$Lambda$RedemptionCodeActivity$zliULgJyIF988kPyk81_Ev00ECo
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RedemptionCodeActivity.this.lambda$initIsLogin$0$RedemptionCodeActivity(view);
                }
            });
        }
        this.loginDialog.show();
    }

    public /* synthetic */ void lambda$initIsLogin$0$RedemptionCodeActivity(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("type", 1);
        Utils.navigation(this, RouterHub.USER_NEW_LOGIN_ACTIVITY, bundle);
    }

    public void initRecyerView() {
        this.etUserRedemption.addTextChangedListener(new TextWatcher() { // from class: com.seven.movie.user.mvp.ui.activity.RedemptionCodeActivity.1
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                if (editable.toString().length() > 0) {
                    RedemptionCodeActivity.this.tvUserRedemption.setEnabled(true);
                } else {
                    RedemptionCodeActivity.this.tvUserRedemption.setEnabled(false);
                }
            }
        });
        setScreenSelect();
    }

    @OnClick({2131428839, 2131428597, 2131428669})
    public void onClick(View view) {
        int id = view.getId();
        if (id == C5749R.C5754id.tv_user_redemption) {
            ((RedemptionCodePresenter) this.mPresenter).setRedemptionCode(this.etUserRedemption.getText().toString().trim());
        } else if (id == C5749R.C5754id.tv_exchange_record) {
            if (this.selectType != 1) {
                this.selectType = 1;
                setScreenSelect();
            }
        } else if (id == C5749R.C5754id.tv_my_code && this.selectType != 2) {
            this.selectType = 2;
            setScreenSelect();
        }
    }

    @Override // com.seven.movie.user.mvp.contract.RedemptionCodeContract.View
    public void success(Redemptionp redemptionp) {
        EventBus.getDefault().post(1, EventBusHub.REFRESH_USERINFO);
        this.selectType = 1;
        setScreenSelect();
        if (this.mDialog == null) {
            this.mDialog = new ExchangeSuccessDialog(this);
        }
        this.mDialog.setTitle(getResources().getString(C5749R.string.user_redemption_success));
        this.mDialog.setContent(redemptionp.getActivityAuthVoListStr());
        this.mDialog.show();
    }

    @Override // com.seven.movie.user.mvp.contract.RedemptionCodeContract.View
    public void setShowType(int i) {
        if (i > 0 && i != this.selectType) {
            this.selectType = i;
            if (this.tvExchangeRecord != null) {
                setScreenSelect();
            }
        }
    }

    public void setScreenSelect() {
        this.tvExchangeRecord.setSelected(false);
        this.tvMyCode.setSelected(false);
        int i = this.selectType;
        if (i == 1) {
            this.tvExchangeRecord.setSelected(true);
        } else if (i == 2) {
            this.tvMyCode.setSelected(true);
        }
        refreshRecyclerView();
    }

    public void refreshRecyclerView() {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.popBackStack((String) null, 1);
        FragmentTransaction beginTransaction = supportFragmentManager.beginTransaction();
        if (this.selectType == 1) {
            beginTransaction.replace(C5749R.C5754id.fragment_list, new RedemptionRecordFragment(), "fragment_list");
            beginTransaction.commitAllowingStateLoss();
            return;
        }
        beginTransaction.replace(C5749R.C5754id.fragment_list, new RedemptionMyCodeFragment(), "fragment_list");
        beginTransaction.commitAllowingStateLoss();
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void showLoadingView() {
        this.mLoadingDialog.showDialog();
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void hiddenLoading() {
        this.mLoadingDialog.hiddenDialog();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        LoginDialog loginDialog = this.loginDialog;
        if (loginDialog != null) {
            loginDialog.dismiss();
        }
    }
}

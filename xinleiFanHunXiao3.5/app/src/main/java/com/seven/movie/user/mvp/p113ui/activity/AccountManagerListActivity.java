package com.seven.movie.user.mvp.p113ui.activity;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.OnClick;
import com.jess.arms.integration.AppManager;
import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.user.C5753R;
import com.seven.movie.user.mvp.contract.AccountManagerListContract;
import com.seven.movie.user.mvp.presenter.AccountManagerListPresenter;
import com.seven.movie.user.mvp.presenter.AccountManagerPresenter;
import com.seven.movie.user.mvp.presenter.ModifyNickNamePresenter;
import com.seven.movie.user.p112di.component.DaggerAccountManagerListComponent;
import com.seven.movie.user.p112di.module.AccountManagerListModule;
import io.reactivex.annotations.NonNull;

/* renamed from: com.seven.movie.user.mvp.ui.activity.AccountManagerListActivity */
/* loaded from: classes6.dex */
public class AccountManagerListActivity extends HLWBaseActivity<AccountManagerListPresenter> implements AccountManagerListContract.View {
    @BindView(2131427788)
    ImageView ivGenderBack;
    @BindView(2131428702)
    TextView ivPayPwName;
    @BindView(2131427980)
    LinearLayout mLlLauncherPassword;
    @BindView(2131428002)
    LinearLayout mLlPayPassword;
    @BindView(2131428616)
    TextView mTvGenderName;
    @BindView(2131428776)
    TextView tvSubmit;
    @BindView(2131428895)
    View vGenderRedPoint;
    @BindView(2131428904)
    View vRedPoint;

    @Override // com.seven.movie.user.mvp.contract.AccountManagerListContract.View
    public void setCountryCodeText(String str, String str2) {
    }

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerAccountManagerListComponent.builder().appComponent(appComponent).accountManagerListModule(new AccountManagerListModule(this)).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C5753R.C5760layout.activity_account_manager_list;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle(ArmsUtils.getString(this, C5753R.string.user_personal_info));
        this.mTitleBarView.chooseWhiteTheme();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        initData();
    }

    @Override // com.seven.movie.user.mvp.contract.AccountManagerListContract.View
    public void initData() {
        if (SessionManager.getDefault().getSessionUser().isLogin()) {
            this.tvSubmit.setVisibility(8);
        } else {
            this.tvSubmit.setVisibility(0);
        }
        if (SessionManager.getDefault().getSessionBrand().isWalletPasswordSwitch()) {
            this.mLlPayPassword.setVisibility(0);
            if (SessionManager.getDefault().getSessionUser().isWithdrawPwd()) {
                this.ivPayPwName.setText(C5753R.string.modify_pay_password);
            } else {
                this.ivPayPwName.setText(C5753R.string.set_pay_password);
            }
        } else {
            this.mLlPayPassword.setVisibility(8);
        }
    }

    @Override // com.seven.movie.user.mvp.contract.AccountManagerListContract.View
    public void showGenderRedPoint(boolean z) {
        this.vGenderRedPoint.setVisibility(z ? 0 : 8);
    }

    @Override // com.seven.movie.user.mvp.contract.AccountManagerListContract.View
    public void setNoGender() {
        this.mTvGenderName.setText("未知");
        this.ivGenderBack.setVisibility(0);
    }

    @Override // com.seven.movie.user.mvp.contract.AccountManagerListContract.View
    public void setGender(String str) {
        this.mTvGenderName.setText(str);
        this.ivGenderBack.setVisibility(8);
    }

    @OnClick({2131428061, 2131428062, 2131428002, 2131428776, 2131427962, 2131428056, 2131428033})
    public void onClick(View view) {
        int id = view.getId();
        if (id == C5753R.C5758id.ll_user_modify_password) {
            AccountManagerPresenter.startActivity(this, ((AccountManagerListPresenter) this.mPresenter).getBundle());
        } else if (id == C5753R.C5758id.ll_user_nick_name) {
            ModifyNickNamePresenter.startActivity(this);
        } else if (id == C5753R.C5758id.ll_pay_password) {
            if (SessionManager.getDefault().isLogin()) {
                Bundle bundle = new Bundle();
                if (!SessionManager.getDefault().getSessionUser().isWithdrawPwd()) {
                    SessionManager.getDefault().setModifyPayPasswordStatus(12);
                    bundle.putBoolean("type", true);
                    Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.PAY_MODIF_YPAY_PASSWORD, bundle);
                    return;
                }
                bundle.putInt("type", 101);
                Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.PAY_PASSWORD, bundle);
                return;
            }
            StartActivityUtils.login();
        } else if (id == C5753R.C5758id.tv_submit) {
            StartActivityUtils.login();
        } else if (id == C5753R.C5758id.ll_gender) {
            if (SessionManager.getDefault().getSessionUser().getGender().equals("0")) {
                ((AccountManagerListPresenter) this.mPresenter).showDialog();
            }
        } else if (id == C5753R.C5758id.ll_user_head) {
            StartActivityUtils.avatar();
        } else if (id == C5753R.C5758id.ll_signature) {
            SessionUser sessionUser = SessionManager.getDefault().getSessionUser();
            if (sessionUser.isGoddess() || sessionUser.isUp()) {
                StartActivityUtils.signature();
            } else {
                showMessage("认证UP或女神可填写，详情找群管理人员");
            }
        }
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void killMyself() {
        onBackPressed();
    }
}

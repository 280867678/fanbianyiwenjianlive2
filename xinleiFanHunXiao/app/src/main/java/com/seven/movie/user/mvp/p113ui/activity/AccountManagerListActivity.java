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
import com.seven.movie.user.C5749R;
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
    @BindView(2131427787)
    ImageView ivGenderBack;
    @BindView(2131427976)
    LinearLayout mLlLauncherPassword;
    @BindView(2131427998)
    LinearLayout mLlPayPassword;
    @BindView(2131428611)
    TextView mTvGenderName;
    @BindView(2131428770)
    TextView tvSubmit;
    @BindView(2131428888)
    View vGenderRedPoint;
    @BindView(2131428897)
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
        return C5749R.C5756layout.activity_account_manager_list;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle(ArmsUtils.getString(this, C5749R.string.user_personal_info));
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
            if (!SessionManager.getDefault().getSessionUser().isPromotionSwitch() || !SessionManager.getDefault().isPromotion()) {
                this.mLlPayPassword.setVisibility(8);
            } else {
                this.mLlPayPassword.setVisibility(0);
            }
            this.tvSubmit.setVisibility(8);
            return;
        }
        this.mLlPayPassword.setVisibility(8);
        this.tvSubmit.setVisibility(0);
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

    @OnClick({2131428057, 2131428058, 2131427998, 2131428770, 2131427958, 2131428052, 2131428029})
    public void onClick(View view) {
        int id = view.getId();
        if (id == C5749R.C5754id.ll_user_modify_password) {
            AccountManagerPresenter.startActivity(this, ((AccountManagerListPresenter) this.mPresenter).getBundle());
        } else if (id == C5749R.C5754id.ll_user_nick_name) {
            ModifyNickNamePresenter.startActivity(this);
        } else if (id == C5749R.C5754id.ll_pay_password) {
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
        } else if (id == C5749R.C5754id.tv_submit) {
            StartActivityUtils.login();
        } else if (id == C5749R.C5754id.ll_gender) {
            if (SessionManager.getDefault().getSessionUser().getGender().equals("0")) {
                ((AccountManagerListPresenter) this.mPresenter).showDialog();
            }
        } else if (id == C5749R.C5754id.ll_user_head) {
            StartActivityUtils.avatar();
        } else if (id == C5749R.C5754id.ll_signature) {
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

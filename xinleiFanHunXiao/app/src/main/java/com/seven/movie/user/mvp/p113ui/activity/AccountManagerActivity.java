package com.seven.movie.user.mvp.p113ui.activity;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import butterknife.OnClick;
import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.user.C5749R;
import com.seven.movie.user.mvp.contract.AccountManagerContract;
import com.seven.movie.user.mvp.presenter.AccountManagerPresenter;
import com.seven.movie.user.mvp.presenter.ForgetPasswordPresenter;
import com.seven.movie.user.p112di.component.DaggerAccountManagerComponent;
import com.seven.movie.user.p112di.module.AccountManagerModule;

/* renamed from: com.seven.movie.user.mvp.ui.activity.AccountManagerActivity */
/* loaded from: classes6.dex */
public class AccountManagerActivity extends HLWBaseActivity<AccountManagerPresenter> implements AccountManagerContract.View {
    private Bundle mBundle;

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerAccountManagerComponent.builder().appComponent(appComponent).accountManagerModule(new AccountManagerModule(this)).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C5749R.C5756layout.activity_account_manager;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle(ArmsUtils.getString(this, C5749R.string.user_account_manager));
        this.mTitleBarView.chooseWhiteTheme();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
    }

    @OnClick({2131428068})
    public void onClick(View view) {
        if (view.getId() == C5749R.C5754id.ll_user_verification) {
            ForgetPasswordPresenter.startActivity(this, ((AccountManagerPresenter) this.mPresenter).getBundle());
        }
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void killMyself() {
        onBackPressed();
    }
}

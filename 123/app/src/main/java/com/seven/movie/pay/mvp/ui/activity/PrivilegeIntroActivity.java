package com.seven.movie.pay.mvp.ui.activity;

import androidx.annotation.NonNull;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.base.HLWBasePageActivity;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.pay.R;
import com.seven.movie.pay.di.component.DaggerPrivilegeIntroComponent;
import com.seven.movie.pay.mvp.contract.PrivilegeIntroContract;
import com.seven.movie.pay.mvp.presenter.PrivilegeIntroPresenter;

@Route(path = RouterHub.PAY_PRIVILEGE_INTRO)
/* loaded from: classes3.dex */
public class PrivilegeIntroActivity extends HLWBasePageActivity<PrivilegeIntroPresenter> implements PrivilegeIntroContract.View {
    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerPrivilegeIntroComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return R.layout.activity_privilege_intro;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle("特权介绍");
        this.mTitleBarView.chooseWhiteTheme();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePageActivity
    public void initRecyclerView() {
        super.initRecyclerView();
        this.ptrRecyclerView.setViewFooterBG(R.color.white);
        setDisplayRefreshEffect(true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePageActivity, com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
    }
}

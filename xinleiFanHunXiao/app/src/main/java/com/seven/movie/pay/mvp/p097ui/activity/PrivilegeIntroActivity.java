package com.seven.movie.pay.mvp.p097ui.activity;

import androidx.annotation.NonNull;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBasePageActivity;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.pay.C5080R;
import com.seven.movie.pay.mvp.contract.PrivilegeIntroContract;
import com.seven.movie.pay.mvp.presenter.PrivilegeIntroPresenter;
import com.seven.movie.pay.p096di.component.DaggerPrivilegeIntroComponent;

@Route(path = RouterHub.PAY_PRIVILEGE_INTRO)
/* renamed from: com.seven.movie.pay.mvp.ui.activity.PrivilegeIntroActivity */
/* loaded from: classes3.dex */
public class PrivilegeIntroActivity extends HLWBasePageActivity<PrivilegeIntroPresenter> implements PrivilegeIntroContract.View {
    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerPrivilegeIntroComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C5080R.C5087layout.activity_privilege_intro;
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
        this.ptrRecyclerView.setViewFooterBG(C5080R.C5083color.white);
        setDisplayRefreshEffect(true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePageActivity, com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
    }
}

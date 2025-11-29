package com.seven.movie.user.mvp.ui.activity;

import androidx.annotation.NonNull;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.user.R;
import com.seven.movie.user.di.component.DaggerTestComponent;
import com.seven.movie.user.di.module.TestModule;
import com.seven.movie.user.mvp.contract.TestContract;
import com.seven.movie.user.mvp.presenter.TestPresenter;
import com.wuhenzhizao.titlebar.widget.CommonTitleBar;

/* loaded from: classes6.dex */
public class TestActivity extends HLWBaseActivity<TestPresenter> implements TestContract.View {
    CommonTitleBar ctTitle;
    private boolean isEdit = false;

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
    }

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerTestComponent.builder().appComponent(appComponent).testModule(new TestModule(this)).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return R.layout.activity_test;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        this.ctTitle = (CommonTitleBar) findViewById(R.id.ct_title);
    }
}

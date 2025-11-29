package com.seven.movie.user.mvp.p113ui.activity;

import androidx.annotation.NonNull;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.user.C5749R;
import com.seven.movie.user.mvp.contract.TestContract;
import com.seven.movie.user.mvp.presenter.TestPresenter;
import com.seven.movie.user.p112di.component.DaggerTestComponent;
import com.seven.movie.user.p112di.module.TestModule;
import com.wuhenzhizao.titlebar.widget.CommonTitleBar;

/* renamed from: com.seven.movie.user.mvp.ui.activity.TestActivity */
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
        return C5749R.C5756layout.activity_test;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        this.ctTitle = (CommonTitleBar) findViewById(C5749R.C5754id.ct_title);
    }
}

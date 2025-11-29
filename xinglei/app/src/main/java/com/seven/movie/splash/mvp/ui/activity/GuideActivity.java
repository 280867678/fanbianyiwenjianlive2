package com.seven.movie.splash.mvp.ui.activity;

import androidx.annotation.NonNull;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.splash.R;
import com.seven.movie.splash.di.component.DaggerGuideComponent;
import com.seven.movie.splash.di.module.GuideModule;
import com.seven.movie.splash.mvp.contract.GuideContract;
import com.seven.movie.splash.mvp.presenter.GuidePresenter;

/* loaded from: classes5.dex */
public class GuideActivity extends HLWBaseActivity<GuidePresenter> implements GuideContract.View {
    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
    }

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerGuideComponent.builder().appComponent(appComponent).guideModule(new GuideModule(this)).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return R.layout.activity_guide;
    }
}

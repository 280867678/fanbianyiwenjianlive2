package com.seven.movie.splash.mvp.p107ui.activity;

import androidx.annotation.NonNull;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.splash.C5560R;
import com.seven.movie.splash.mvp.contract.GuideContract;
import com.seven.movie.splash.mvp.presenter.GuidePresenter;
import com.seven.movie.splash.p106di.component.DaggerGuideComponent;
import com.seven.movie.splash.p106di.module.GuideModule;

/* renamed from: com.seven.movie.splash.mvp.ui.activity.GuideActivity */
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
        return C5560R.C5567layout.activity_guide;
    }
}

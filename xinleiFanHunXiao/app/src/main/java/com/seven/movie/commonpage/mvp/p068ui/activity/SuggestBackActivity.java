package com.seven.movie.commonpage.mvp.p068ui.activity;

import androidx.annotation.NonNull;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonpage.C4035R;
import com.seven.movie.commonpage.mvp.contract.SuggestBackContract;
import com.seven.movie.commonpage.mvp.presenter.SuggestBackPresenter;
import com.seven.movie.commonpage.p067di.component.DaggerSuggestBackComponent;
import com.seven.movie.commonpage.p067di.module.SuggestBackModule;

/* renamed from: com.seven.movie.commonpage.mvp.ui.activity.SuggestBackActivity */
/* loaded from: classes10.dex */
public class SuggestBackActivity extends HLWBaseActivity<SuggestBackPresenter> implements SuggestBackContract.View {
    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
    }

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerSuggestBackComponent.builder().appComponent(appComponent).suggestBackModule(new SuggestBackModule(this)).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C4035R.C4042layout.activity_suggest_back;
    }
}

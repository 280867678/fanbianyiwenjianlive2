package com.seven.movie.commonpage.mvp.ui.activity;

import androidx.annotation.NonNull;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonpage.R;
import com.seven.movie.commonpage.di.component.DaggerSuggestBackComponent;
import com.seven.movie.commonpage.di.module.SuggestBackModule;
import com.seven.movie.commonpage.mvp.contract.SuggestBackContract$View;
import com.seven.movie.commonpage.mvp.presenter.SuggestBackPresenter;

public class SuggestBackActivity extends HLWBaseActivity<SuggestBackPresenter> implements SuggestBackContract$View {
    protected void initTitleBarView() {
    }

    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerSuggestBackComponent.builder().appComponent(appComponent).suggestBackModule(new SuggestBackModule(this)).build().inject(this);
    }

    protected int getLayoutId() {
        return R.layout.activity_suggest_back;
    }
}

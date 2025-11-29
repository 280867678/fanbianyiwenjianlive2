package com.seven.movie.p076di.module;

import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.mvp.contract.MainContract;
import com.seven.movie.mvp.model.MainModel;
import dagger.Module;
import dagger.Provides;

@Module
/* renamed from: com.seven.movie.di.module.MainModule */
/* loaded from: classes11.dex */
public class MainModule {
    private MainContract.View view;

    /* JADX INFO: Access modifiers changed from: package-private */
    @Provides
    @ActivityScope
    public MainContract.Model provideMainModel(MainModel mainModel) {
        return mainModel;
    }

    public MainModule(MainContract.View view) {
        this.view = view;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Provides
    @ActivityScope
    public MainContract.View provideMainView() {
        return this.view;
    }
}

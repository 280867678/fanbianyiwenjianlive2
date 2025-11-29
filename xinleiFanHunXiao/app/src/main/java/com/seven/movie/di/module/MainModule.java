package com.seven.movie.di.module;

import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.mvp.contract.MainContract;
import com.seven.movie.mvp.model.MainModel;
import dagger.Module;
import dagger.Provides;

@Module
/* loaded from: classes10.dex */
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

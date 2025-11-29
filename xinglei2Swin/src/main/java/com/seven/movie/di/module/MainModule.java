package com.seven.movie.di.module;

import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.mvp.contract.MainContract$Model;
import com.seven.movie.mvp.contract.MainContract$View;
import com.seven.movie.mvp.model.MainModel;
import dagger.Module;
import dagger.Provides;

@Module
public class MainModule {
    private MainContract$View view;

    @ActivityScope
    @Provides
    MainContract$Model provideMainModel(MainModel mainModel) {
        return mainModel;
    }

    public MainModule(MainContract$View mainContract$View) {
        this.view = mainContract$View;
    }

    @ActivityScope
    @Provides
    MainContract$View provideMainView() {
        return this.view;
    }
}

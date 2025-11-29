package com.seven.movie.actress.di.module;

import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.actress.mvp.contract.ActressClassifyContract$Model;
import com.seven.movie.actress.mvp.contract.ActressClassifyContract$View;
import com.seven.movie.actress.mvp.model.ActressClassifyModel;
import dagger.Module;
import dagger.Provides;

@Module
public class ActressClassifyModule {
    private ActressClassifyContract$View view;

    @FragmentScope
    @Provides
    ActressClassifyContract$Model provideActressClassifyModel(ActressClassifyModel actressClassifyModel) {
        return actressClassifyModel;
    }

    public ActressClassifyModule(ActressClassifyContract$View actressClassifyContract$View) {
        this.view = actressClassifyContract$View;
    }

    @FragmentScope
    @Provides
    ActressClassifyContract$View provideActressClassifyView() {
        return this.view;
    }
}

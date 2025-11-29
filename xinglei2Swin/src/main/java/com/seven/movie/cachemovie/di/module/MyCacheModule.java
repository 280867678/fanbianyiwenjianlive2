package com.seven.movie.cachemovie.di.module;

import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.cachemovie.mvp.contract.MyCacheContract$Model;
import com.seven.movie.cachemovie.mvp.contract.MyCacheContract$View;
import com.seven.movie.cachemovie.mvp.model.MyCacheModel;
import dagger.Module;
import dagger.Provides;

@Module
public class MyCacheModule {
    private MyCacheContract$View view;

    @FragmentScope
    @Provides
    MyCacheContract$Model provideMyCacheModel(MyCacheModel myCacheModel) {
        return myCacheModel;
    }

    public MyCacheModule(MyCacheContract$View myCacheContract$View) {
        this.view = myCacheContract$View;
    }

    @FragmentScope
    @Provides
    MyCacheContract$View provideMyCacheView() {
        return this.view;
    }
}

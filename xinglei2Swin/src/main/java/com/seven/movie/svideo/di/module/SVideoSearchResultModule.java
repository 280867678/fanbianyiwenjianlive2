package com.seven.movie.svideo.di.module;

import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.svideo.mvp.contract.SVideoSearchResultContract$Model;
import com.seven.movie.svideo.mvp.contract.SVideoSearchResultContract$View;
import com.seven.movie.svideo.mvp.model.SVideoSearchResultModel;
import dagger.Module;
import dagger.Provides;

@Module
public class SVideoSearchResultModule {
    private SVideoSearchResultContract$View view;

    @FragmentScope
    @Provides
    SVideoSearchResultContract$Model provideSVideoSearchResultModel(SVideoSearchResultModel sVideoSearchResultModel) {
        return sVideoSearchResultModel;
    }

    public SVideoSearchResultModule(SVideoSearchResultContract$View sVideoSearchResultContract$View) {
        this.view = sVideoSearchResultContract$View;
    }

    @FragmentScope
    @Provides
    SVideoSearchResultContract$View provideSVideoSearchResultView() {
        return this.view;
    }
}

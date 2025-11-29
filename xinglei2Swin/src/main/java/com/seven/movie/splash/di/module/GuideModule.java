package com.seven.movie.splash.di.module;

import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.splash.mvp.contract.GuideContract$Model;
import com.seven.movie.splash.mvp.contract.GuideContract$View;
import com.seven.movie.splash.mvp.model.GuideModel;
import dagger.Module;
import dagger.Provides;

@Module
public class GuideModule {
    private GuideContract$View view;

    @ActivityScope
    @Provides
    GuideContract$Model provideGuideModel(GuideModel guideModel) {
        return guideModel;
    }

    public GuideModule(GuideContract$View guideContract$View) {
        this.view = guideContract$View;
    }

    @ActivityScope
    @Provides
    GuideContract$View provideGuideView() {
        return this.view;
    }
}

package com.seven.movie.splash.p106di.module;

import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.splash.mvp.contract.GuideContract;
import com.seven.movie.splash.mvp.model.GuideModel;
import dagger.Module;
import dagger.Provides;

@Module
/* renamed from: com.seven.movie.splash.di.module.GuideModule */
/* loaded from: classes4.dex */
public class GuideModule {
    private GuideContract.View view;

    /* JADX INFO: Access modifiers changed from: package-private */
    @Provides
    @ActivityScope
    public GuideContract.Model provideGuideModel(GuideModel guideModel) {
        return guideModel;
    }

    public GuideModule(GuideContract.View view) {
        this.view = view;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Provides
    @ActivityScope
    public GuideContract.View provideGuideView() {
        return this.view;
    }
}

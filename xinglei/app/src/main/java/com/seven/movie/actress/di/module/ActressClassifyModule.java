package com.seven.movie.actress.di.module;

import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.actress.mvp.contract.ActressClassifyContract;
import com.seven.movie.actress.mvp.model.ActressClassifyModel;
import dagger.Module;
import dagger.Provides;

@Module
/* loaded from: classes7.dex */
public class ActressClassifyModule {
    private ActressClassifyContract.View view;

    /* JADX INFO: Access modifiers changed from: package-private */
    @FragmentScope
    @Provides
    public ActressClassifyContract.Model provideActressClassifyModel(ActressClassifyModel actressClassifyModel) {
        return actressClassifyModel;
    }

    public ActressClassifyModule(ActressClassifyContract.View view) {
        this.view = view;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @FragmentScope
    @Provides
    public ActressClassifyContract.View provideActressClassifyView() {
        return this.view;
    }
}

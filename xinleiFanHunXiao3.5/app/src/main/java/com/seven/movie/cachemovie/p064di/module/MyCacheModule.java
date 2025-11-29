package com.seven.movie.cachemovie.p064di.module;

import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.cachemovie.mvp.contract.MyCacheContract;
import com.seven.movie.cachemovie.mvp.model.MyCacheModel;
import dagger.Module;
import dagger.Provides;

@Module
/* renamed from: com.seven.movie.cachemovie.di.module.MyCacheModule */
/* loaded from: classes9.dex */
public class MyCacheModule {
    private MyCacheContract.View view;

    /* JADX INFO: Access modifiers changed from: package-private */
    @FragmentScope
    @Provides
    public MyCacheContract.Model provideMyCacheModel(MyCacheModel myCacheModel) {
        return myCacheModel;
    }

    public MyCacheModule(MyCacheContract.View view) {
        this.view = view;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @FragmentScope
    @Provides
    public MyCacheContract.View provideMyCacheView() {
        return this.view;
    }
}

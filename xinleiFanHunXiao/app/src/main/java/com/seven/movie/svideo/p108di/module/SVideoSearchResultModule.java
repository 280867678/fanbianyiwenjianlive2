package com.seven.movie.svideo.p108di.module;

import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.svideo.mvp.contract.SVideoSearchResultContract;
import com.seven.movie.svideo.mvp.model.SVideoSearchResultModel;
import dagger.Module;
import dagger.Provides;

@Module
/* renamed from: com.seven.movie.svideo.di.module.SVideoSearchResultModule */
/* loaded from: classes4.dex */
public class SVideoSearchResultModule {
    private SVideoSearchResultContract.View view;

    /* JADX INFO: Access modifiers changed from: package-private */
    @FragmentScope
    @Provides
    public SVideoSearchResultContract.Model provideSVideoSearchResultModel(SVideoSearchResultModel sVideoSearchResultModel) {
        return sVideoSearchResultModel;
    }

    public SVideoSearchResultModule(SVideoSearchResultContract.View view) {
        this.view = view;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @FragmentScope
    @Provides
    public SVideoSearchResultContract.View provideSVideoSearchResultView() {
        return this.view;
    }
}

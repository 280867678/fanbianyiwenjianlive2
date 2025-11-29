package com.seven.movie.commonpage.p067di.module;

import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.commonpage.mvp.contract.SuggestBackContract;
import com.seven.movie.commonpage.mvp.model.SuggestBackModel;
import dagger.Module;
import dagger.Provides;

@Module
/* renamed from: com.seven.movie.commonpage.di.module.SuggestBackModule */
/* loaded from: classes10.dex */
public class SuggestBackModule {
    private SuggestBackContract.View view;

    /* JADX INFO: Access modifiers changed from: package-private */
    @Provides
    @ActivityScope
    public SuggestBackContract.Model provideSuggestBackModel(SuggestBackModel suggestBackModel) {
        return suggestBackModel;
    }

    public SuggestBackModule(SuggestBackContract.View view) {
        this.view = view;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Provides
    @ActivityScope
    public SuggestBackContract.View provideSuggestBackView() {
        return this.view;
    }
}

package com.seven.movie.user.p112di.module;

import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.user.mvp.contract.FeedBackContract;
import com.seven.movie.user.mvp.model.FeedBackModel;
import dagger.Module;
import dagger.Provides;

@Module
/* renamed from: com.seven.movie.user.di.module.FeedBackModule */
/* loaded from: classes5.dex */
public class FeedBackModule {
    private FeedBackContract.View view;

    /* JADX INFO: Access modifiers changed from: package-private */
    @Provides
    @ActivityScope
    public FeedBackContract.Model provideFeedBackModel(FeedBackModel feedBackModel) {
        return feedBackModel;
    }

    public FeedBackModule(FeedBackContract.View view) {
        this.view = view;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Provides
    @ActivityScope
    public FeedBackContract.View provideFeedBackView() {
        return this.view;
    }
}

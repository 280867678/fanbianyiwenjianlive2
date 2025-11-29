package com.seven.movie.user.di.module;

import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.user.mvp.contract.FeedBackDetailContract;
import com.seven.movie.user.mvp.model.FeedBackDetailModel;
import dagger.Module;
import dagger.Provides;

@Module
/* loaded from: classes5.dex */
public class FeedBackDetailModule {
    private FeedBackDetailContract.View view;

    /* JADX INFO: Access modifiers changed from: package-private */
    @Provides
    @ActivityScope
    public FeedBackDetailContract.Model provideFeedBackDetailModel(FeedBackDetailModel feedBackDetailModel) {
        return feedBackDetailModel;
    }

    public FeedBackDetailModule(FeedBackDetailContract.View view) {
        this.view = view;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Provides
    @ActivityScope
    public FeedBackDetailContract.View provideFeedBackDetailView() {
        return this.view;
    }
}

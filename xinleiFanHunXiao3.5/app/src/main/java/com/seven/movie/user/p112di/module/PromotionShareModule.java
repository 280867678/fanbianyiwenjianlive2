package com.seven.movie.user.p112di.module;

import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.user.mvp.contract.PromotionShareContract;
import com.seven.movie.user.mvp.model.PromotionShareModel;
import dagger.Module;
import dagger.Provides;

@Module
/* renamed from: com.seven.movie.user.di.module.PromotionShareModule */
/* loaded from: classes6.dex */
public class PromotionShareModule {
    private PromotionShareContract.View view;

    /* JADX INFO: Access modifiers changed from: package-private */
    @Provides
    @ActivityScope
    public PromotionShareContract.Model providePromotionShareModel(PromotionShareModel promotionShareModel) {
        return promotionShareModel;
    }

    public PromotionShareModule(PromotionShareContract.View view) {
        this.view = view;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Provides
    @ActivityScope
    public PromotionShareContract.View providePromotionShareView() {
        return this.view;
    }
}

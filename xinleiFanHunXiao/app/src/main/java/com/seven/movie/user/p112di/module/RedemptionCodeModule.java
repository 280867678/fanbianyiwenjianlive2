package com.seven.movie.user.p112di.module;

import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.user.mvp.contract.RedemptionCodeContract;
import com.seven.movie.user.mvp.model.RedemptionCodeModel;
import dagger.Module;
import dagger.Provides;

@Module
/* renamed from: com.seven.movie.user.di.module.RedemptionCodeModule */
/* loaded from: classes5.dex */
public class RedemptionCodeModule {
    private RedemptionCodeContract.View view;

    /* JADX INFO: Access modifiers changed from: package-private */
    @Provides
    @ActivityScope
    public RedemptionCodeContract.Model provideRedemptionCodeModel(RedemptionCodeModel redemptionCodeModel) {
        return redemptionCodeModel;
    }

    public RedemptionCodeModule(RedemptionCodeContract.View view) {
        this.view = view;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Provides
    @ActivityScope
    public RedemptionCodeContract.View provideRedemptionCodeView() {
        return this.view;
    }
}

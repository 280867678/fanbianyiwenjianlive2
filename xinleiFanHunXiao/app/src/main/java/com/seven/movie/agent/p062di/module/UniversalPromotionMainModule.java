package com.seven.movie.agent.p062di.module;

import com.seven.movie.agent.mvp.contract.UniversalPromotionMainContract;
import com.seven.movie.agent.mvp.model.UniversalPromotionMainModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.agent.di.module.UniversalPromotionMainModule */
/* loaded from: classes8.dex */
public abstract class UniversalPromotionMainModule {
    @Binds
    abstract UniversalPromotionMainContract.Model bindUniversalPromotionMainModel(UniversalPromotionMainModel universalPromotionMainModel);
}

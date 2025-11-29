package com.seven.movie.agent.p062di.module;

import com.seven.movie.agent.mvp.contract.UniversalPromotionMainNewContract;
import com.seven.movie.agent.mvp.model.UniversalPromotionMainNewModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.agent.di.module.UniversalPromotionMainNewModule */
/* loaded from: classes9.dex */
public abstract class UniversalPromotionMainNewModule {
    @Binds
    abstract UniversalPromotionMainNewContract.Model bindUniversalPromotionMainNewModel(UniversalPromotionMainNewModel universalPromotionMainNewModel);
}

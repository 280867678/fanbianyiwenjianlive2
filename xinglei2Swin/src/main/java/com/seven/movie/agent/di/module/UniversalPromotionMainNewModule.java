package com.seven.movie.agent.di.module;

import com.seven.movie.agent.mvp.contract.UniversalPromotionMainNewContract$Model;
import com.seven.movie.agent.mvp.model.UniversalPromotionMainNewModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class UniversalPromotionMainNewModule {
    @Binds
    abstract UniversalPromotionMainNewContract$Model bindUniversalPromotionMainNewModel(UniversalPromotionMainNewModel universalPromotionMainNewModel);
}

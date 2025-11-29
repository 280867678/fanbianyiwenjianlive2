package com.seven.movie.agent.di.module;

import com.seven.movie.agent.mvp.contract.UniversalPromotionMainContract$Model;
import com.seven.movie.agent.mvp.model.UniversalPromotionMainModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class UniversalPromotionMainModule {
    @Binds
    abstract UniversalPromotionMainContract$Model bindUniversalPromotionMainModel(UniversalPromotionMainModel universalPromotionMainModel);
}

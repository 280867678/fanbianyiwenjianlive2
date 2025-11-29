package com.seven.movie.agent.di.module;

import com.seven.movie.agent.mvp.contract.QuotaConversionContract$Model;
import com.seven.movie.agent.mvp.model.QuotaConversionModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class QuotaConversionModule {
    @Binds
    abstract QuotaConversionContract$Model bindQuotaConversionModel(QuotaConversionModel quotaConversionModel);
}

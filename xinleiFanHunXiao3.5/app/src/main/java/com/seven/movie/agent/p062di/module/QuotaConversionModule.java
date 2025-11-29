package com.seven.movie.agent.p062di.module;

import com.seven.movie.agent.mvp.contract.QuotaConversionContract;
import com.seven.movie.agent.mvp.model.QuotaConversionModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.agent.di.module.QuotaConversionModule */
/* loaded from: classes9.dex */
public abstract class QuotaConversionModule {
    @Binds
    abstract QuotaConversionContract.Model bindQuotaConversionModel(QuotaConversionModel quotaConversionModel);
}

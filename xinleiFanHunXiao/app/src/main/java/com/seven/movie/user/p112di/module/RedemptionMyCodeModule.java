package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.RedemptionMyCodeContract;
import com.seven.movie.user.mvp.model.RedemptionMyCodeModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.user.di.module.RedemptionMyCodeModule */
/* loaded from: classes5.dex */
public abstract class RedemptionMyCodeModule {
    @Binds
    abstract RedemptionMyCodeContract.Model bindRedemptionMyCodeModel(RedemptionMyCodeModel redemptionMyCodeModel);
}

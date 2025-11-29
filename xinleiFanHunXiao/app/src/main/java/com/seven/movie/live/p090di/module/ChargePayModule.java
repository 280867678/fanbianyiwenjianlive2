package com.seven.movie.live.p090di.module;

import com.seven.movie.live.mvp.contract.ChargePayContract;
import com.seven.movie.live.mvp.model.ChargePayModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.live.di.module.ChargePayModule */
/* loaded from: classes13.dex */
public abstract class ChargePayModule {
    @Binds
    abstract ChargePayContract.Model bindChargePayModel(ChargePayModel chargePayModel);
}

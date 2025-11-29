package com.seven.movie.live.di.module;

import com.seven.movie.live.mvp.contract.ChargePayContract;
import com.seven.movie.live.mvp.model.ChargePayModel;
import dagger.Binds;
import dagger.Module;

@Module
/* loaded from: classes13.dex */
public abstract class ChargePayModule {
    @Binds
    abstract ChargePayContract.Model bindChargePayModel(ChargePayModel chargePayModel);
}

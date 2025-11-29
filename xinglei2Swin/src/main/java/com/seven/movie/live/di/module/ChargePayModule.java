package com.seven.movie.live.di.module;

import com.seven.movie.live.mvp.contract.ChargePayContract.Model;
import com.seven.movie.live.mvp.model.ChargePayModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class ChargePayModule {
    @Binds
    abstract Model bindChargePayModel(ChargePayModel chargePayModel);
}

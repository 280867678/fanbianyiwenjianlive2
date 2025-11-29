package com.seven.movie.live.di.module;

import com.seven.movie.live.mvp.contract.ChargeSuccessOrderContract.Model;
import com.seven.movie.live.mvp.model.ChargeSuccessOrderModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class ChargeSuccessOrderModule {
    @Binds
    abstract Model bindChargeSuccessOrderModel(ChargeSuccessOrderModel chargeSuccessOrderModel);
}

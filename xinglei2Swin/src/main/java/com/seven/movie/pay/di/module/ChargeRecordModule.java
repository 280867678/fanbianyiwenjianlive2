package com.seven.movie.pay.di.module;

import com.seven.movie.pay.mvp.contract.ChargeRecordContract.Model;
import com.seven.movie.pay.mvp.model.ChargeRecordModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class ChargeRecordModule {
    @Binds
    abstract Model bindChargeRecordModel(ChargeRecordModel chargeRecordModel);
}

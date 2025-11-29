package com.seven.movie.live.di.module;

import com.seven.movie.live.mvp.contract.ChargeSuccessOrderContract;
import com.seven.movie.live.mvp.model.ChargeSuccessOrderModel;
import dagger.Binds;
import dagger.Module;

@Module
/* loaded from: classes13.dex */
public abstract class ChargeSuccessOrderModule {
    @Binds
    abstract ChargeSuccessOrderContract.Model bindChargeSuccessOrderModel(ChargeSuccessOrderModel chargeSuccessOrderModel);
}

package com.seven.movie.pay.di.module;

import com.seven.movie.pay.mvp.contract.OnlineRechargeContract.Model;
import com.seven.movie.pay.mvp.model.OnlineRechargeModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class OnlineRechargeModule {
    @Binds
    abstract Model bindOnlineRechargeModel(OnlineRechargeModel onlineRechargeModel);
}

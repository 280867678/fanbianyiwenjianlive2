package com.seven.movie.pay.di.module;

import com.seven.movie.pay.mvp.contract.VipPayContract.Model;
import com.seven.movie.pay.mvp.model.VipPayModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class VipPayModule {
    @Binds
    abstract Model bindVipPayModel(VipPayModel vipPayModel);
}

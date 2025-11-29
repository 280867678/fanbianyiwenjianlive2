package com.seven.movie.pay.di.module;

import com.seven.movie.pay.mvp.contract.VipBuyContract.Model;
import com.seven.movie.pay.mvp.model.VipBuyModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class VipBuyModule {
    @Binds
    abstract Model bindVipBuyModel(VipBuyModel vipBuyModel);
}

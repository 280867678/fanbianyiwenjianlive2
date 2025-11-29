package com.seven.movie.pay.di.module;

import com.seven.movie.pay.mvp.contract.OnlineRechargeContract;
import com.seven.movie.pay.mvp.model.OnlineRechargeModel;
import dagger.Binds;
import dagger.Module;

@Module
/* loaded from: classes2.dex */
public abstract class OnlineRechargeModule {
    @Binds
    abstract OnlineRechargeContract.Model bindOnlineRechargeModel(OnlineRechargeModel onlineRechargeModel);
}

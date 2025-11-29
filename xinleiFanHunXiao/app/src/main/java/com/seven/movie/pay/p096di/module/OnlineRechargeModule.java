package com.seven.movie.pay.p096di.module;

import com.seven.movie.pay.mvp.contract.OnlineRechargeContract;
import com.seven.movie.pay.mvp.model.OnlineRechargeModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.pay.di.module.OnlineRechargeModule */
/* loaded from: classes2.dex */
public abstract class OnlineRechargeModule {
    @Binds
    abstract OnlineRechargeContract.Model bindOnlineRechargeModel(OnlineRechargeModel onlineRechargeModel);
}

package com.seven.movie.pay.di.module;

import com.seven.movie.pay.mvp.contract.VipPayContract;
import com.seven.movie.pay.mvp.model.VipPayModel;
import dagger.Binds;
import dagger.Module;

@Module
/* loaded from: classes2.dex */
public abstract class VipPayModule {
    @Binds
    abstract VipPayContract.Model bindVipPayModel(VipPayModel vipPayModel);
}

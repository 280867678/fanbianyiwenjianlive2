package com.seven.movie.pay.p096di.module;

import com.seven.movie.pay.mvp.contract.VipPayContract;
import com.seven.movie.pay.mvp.model.VipPayModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.pay.di.module.VipPayModule */
/* loaded from: classes2.dex */
public abstract class VipPayModule {
    @Binds
    abstract VipPayContract.Model bindVipPayModel(VipPayModel vipPayModel);
}

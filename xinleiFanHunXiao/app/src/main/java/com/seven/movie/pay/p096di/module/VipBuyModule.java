package com.seven.movie.pay.p096di.module;

import com.seven.movie.pay.mvp.contract.VipBuyContract;
import com.seven.movie.pay.mvp.model.VipBuyModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.pay.di.module.VipBuyModule */
/* loaded from: classes2.dex */
public abstract class VipBuyModule {
    @Binds
    abstract VipBuyContract.Model bindVipBuyModel(VipBuyModel vipBuyModel);
}

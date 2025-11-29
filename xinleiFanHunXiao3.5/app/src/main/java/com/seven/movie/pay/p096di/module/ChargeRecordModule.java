package com.seven.movie.pay.p096di.module;

import com.seven.movie.pay.mvp.contract.ChargeRecordContract;
import com.seven.movie.pay.mvp.model.ChargeRecordModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.pay.di.module.ChargeRecordModule */
/* loaded from: classes2.dex */
public abstract class ChargeRecordModule {
    @Binds
    abstract ChargeRecordContract.Model bindChargeRecordModel(ChargeRecordModel chargeRecordModel);
}

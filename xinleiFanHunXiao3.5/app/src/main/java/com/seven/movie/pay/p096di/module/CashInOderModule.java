package com.seven.movie.pay.p096di.module;

import com.seven.movie.pay.mvp.contract.CashInOderContract;
import com.seven.movie.pay.mvp.model.CashInOderModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.pay.di.module.CashInOderModule */
/* loaded from: classes2.dex */
public abstract class CashInOderModule {
    @Binds
    abstract CashInOderContract.Model bindCashInOderModel(CashInOderModel cashInOderModel);
}

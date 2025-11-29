package com.seven.movie.pay.p096di.module;

import com.seven.movie.pay.mvp.contract.CashInOderNewContract;
import com.seven.movie.pay.mvp.model.CashInOderNewModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.pay.di.module.CashInOderNewModule */
/* loaded from: classes2.dex */
public abstract class CashInOderNewModule {
    @Binds
    abstract CashInOderNewContract.Model bindCashInOderNewModel(CashInOderNewModel cashInOderNewModel);
}

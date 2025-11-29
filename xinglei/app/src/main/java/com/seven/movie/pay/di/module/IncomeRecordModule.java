package com.seven.movie.pay.di.module;

import com.seven.movie.pay.mvp.contract.IncomeRecordContract;
import com.seven.movie.pay.mvp.model.IncomeRecordModel;
import dagger.Binds;
import dagger.Module;

@Module
/* loaded from: classes2.dex */
public abstract class IncomeRecordModule {
    @Binds
    abstract IncomeRecordContract.Model bindIncomeRecordModel(IncomeRecordModel incomeRecordModel);
}

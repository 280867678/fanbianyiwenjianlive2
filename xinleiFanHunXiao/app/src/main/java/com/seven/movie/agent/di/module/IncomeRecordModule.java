package com.seven.movie.agent.di.module;

import com.seven.movie.agent.mvp.contract.IncomeRecordContract;
import com.seven.movie.agent.mvp.model.IncomeRecordModel;
import dagger.Binds;
import dagger.Module;

@Module
/* loaded from: classes8.dex */
public abstract class IncomeRecordModule {
    @Binds
    abstract IncomeRecordContract.Model bindIncomeRecordModel(IncomeRecordModel incomeRecordModel);
}

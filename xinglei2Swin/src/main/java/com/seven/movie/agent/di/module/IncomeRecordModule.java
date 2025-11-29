package com.seven.movie.agent.di.module;

import com.seven.movie.agent.mvp.contract.IncomeRecordContract$Model;
import com.seven.movie.agent.mvp.model.IncomeRecordModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class IncomeRecordModule {
    @Binds
    abstract IncomeRecordContract$Model bindIncomeRecordModel(IncomeRecordModel incomeRecordModel);
}

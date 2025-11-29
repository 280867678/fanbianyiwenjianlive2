package com.seven.movie.pay.di.module;

import com.seven.movie.pay.mvp.contract.IncomeRecordContract.Model;
import com.seven.movie.pay.mvp.model.IncomeRecordModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class IncomeRecordModule {
    @Binds
    abstract Model bindIncomeRecordModel(IncomeRecordModel incomeRecordModel);
}

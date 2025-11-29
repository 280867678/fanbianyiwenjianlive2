package com.seven.movie.pay.di.module;

import com.seven.movie.pay.mvp.contract.CashInOderNewContract.Model;
import com.seven.movie.pay.mvp.model.CashInOderNewModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class CashInOderNewModule {
    @Binds
    abstract Model bindCashInOderNewModel(CashInOderNewModel cashInOderNewModel);
}

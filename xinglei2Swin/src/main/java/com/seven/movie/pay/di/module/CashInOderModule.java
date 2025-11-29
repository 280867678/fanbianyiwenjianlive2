package com.seven.movie.pay.di.module;

import com.seven.movie.pay.mvp.contract.CashInOderContract.Model;
import com.seven.movie.pay.mvp.model.CashInOderModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class CashInOderModule {
    @Binds
    abstract Model bindCashInOderModel(CashInOderModel cashInOderModel);
}

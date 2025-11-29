package com.seven.movie.pay.di.module;

import com.seven.movie.pay.mvp.contract.WithdrawCheckContract.Model;
import com.seven.movie.pay.mvp.model.WithdrawCheckModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class WithdrawCheckModule {
    @Binds
    abstract Model bindWithdrawCheckModel(WithdrawCheckModel withdrawCheckModel);
}

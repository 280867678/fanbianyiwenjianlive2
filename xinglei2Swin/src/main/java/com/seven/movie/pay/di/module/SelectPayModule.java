package com.seven.movie.pay.di.module;

import com.seven.movie.pay.mvp.contract.SelectPayContract.Model;
import com.seven.movie.pay.mvp.model.SelectPayModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class SelectPayModule {
    @Binds
    abstract Model bindSelectPayModel(SelectPayModel selectPayModel);
}

package com.seven.movie.pay.di.module;

import com.seven.movie.pay.mvp.contract.NotExistContract.Model;
import com.seven.movie.pay.mvp.model.NotExistModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class NotExistModule {
    @Binds
    abstract Model bindNotExistModel(NotExistModel notExistModel);
}

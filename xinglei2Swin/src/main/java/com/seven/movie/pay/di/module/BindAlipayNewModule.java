package com.seven.movie.pay.di.module;

import com.seven.movie.pay.mvp.contract.BindAlipayNewContract.Model;
import com.seven.movie.pay.mvp.model.BindAlipayNewModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class BindAlipayNewModule {
    @Binds
    abstract Model bindBindAlipayNewModel(BindAlipayNewModel bindAlipayNewModel);
}

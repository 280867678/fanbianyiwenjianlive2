package com.seven.movie.pay.di.module;

import com.seven.movie.pay.mvp.contract.BindBankNewContract.Model;
import com.seven.movie.pay.mvp.model.BindBankNewModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class BindBankNewModule {
    @Binds
    abstract Model bindBindBankNewModel(BindBankNewModel bindBankNewModel);
}

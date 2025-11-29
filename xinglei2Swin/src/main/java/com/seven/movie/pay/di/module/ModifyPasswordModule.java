package com.seven.movie.pay.di.module;

import com.seven.movie.pay.mvp.contract.ModifyPasswordContract.Model;
import com.seven.movie.pay.mvp.model.ModifyPasswordModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class ModifyPasswordModule {
    @Binds
    abstract Model bindModifyPasswordModel(ModifyPasswordModel modifyPasswordModel);
}

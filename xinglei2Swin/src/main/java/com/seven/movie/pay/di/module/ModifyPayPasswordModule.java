package com.seven.movie.pay.di.module;

import com.seven.movie.pay.mvp.contract.ModifyPayPasswordContract.Model;
import com.seven.movie.pay.mvp.model.ModifyPayPasswordModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class ModifyPayPasswordModule {
    @Binds
    abstract Model bindModifyPayPasswordModel(ModifyPayPasswordModel modifyPayPasswordModel);
}

package com.seven.movie.pay.di.module;

import com.seven.movie.pay.mvp.contract.PrivilegeIntroContract.Model;
import com.seven.movie.pay.mvp.model.PrivilegeIntroModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class PrivilegeIntroModule {
    @Binds
    abstract Model bindPrivilegeIntroModel(PrivilegeIntroModel privilegeIntroModel);
}

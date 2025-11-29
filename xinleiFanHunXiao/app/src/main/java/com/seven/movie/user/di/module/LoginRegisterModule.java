package com.seven.movie.user.di.module;

import com.seven.movie.user.mvp.contract.LoginRegisterContract;
import com.seven.movie.user.mvp.model.LoginRegisterModel;
import dagger.Binds;
import dagger.Module;

@Module
/* loaded from: classes5.dex */
public abstract class LoginRegisterModule {
    @Binds
    abstract LoginRegisterContract.Model bindLoginRegisterModel(LoginRegisterModel loginRegisterModel);
}

package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.LoginRegisterContract;
import com.seven.movie.user.mvp.model.LoginRegisterModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.user.di.module.LoginRegisterModule */
/* loaded from: classes6.dex */
public abstract class LoginRegisterModule {
    @Binds
    abstract LoginRegisterContract.Model bindLoginRegisterModel(LoginRegisterModel loginRegisterModel);
}

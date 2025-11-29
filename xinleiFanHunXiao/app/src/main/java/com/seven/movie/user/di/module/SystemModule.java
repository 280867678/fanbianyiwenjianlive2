package com.seven.movie.user.di.module;

import com.seven.movie.user.mvp.contract.SystemContract;
import com.seven.movie.user.mvp.model.SystemModel;
import dagger.Binds;
import dagger.Module;

@Module
/* loaded from: classes5.dex */
public abstract class SystemModule {
    @Binds
    abstract SystemContract.Model bindSystemModel(SystemModel systemModel);
}

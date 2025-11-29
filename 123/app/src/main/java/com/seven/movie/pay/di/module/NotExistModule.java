package com.seven.movie.pay.di.module;

import com.seven.movie.pay.mvp.contract.NotExistContract;
import com.seven.movie.pay.mvp.model.NotExistModel;
import dagger.Binds;
import dagger.Module;

@Module
/* loaded from: classes2.dex */
public abstract class NotExistModule {
    @Binds
    abstract NotExistContract.Model bindNotExistModel(NotExistModel notExistModel);
}

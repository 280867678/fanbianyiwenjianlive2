package com.seven.movie.pay.di.module;

import com.seven.movie.pay.mvp.contract.SelectPayContract;
import com.seven.movie.pay.mvp.model.SelectPayModel;
import dagger.Binds;
import dagger.Module;

@Module
/* loaded from: classes2.dex */
public abstract class SelectPayModule {
    @Binds
    abstract SelectPayContract.Model bindSelectPayModel(SelectPayModel selectPayModel);
}

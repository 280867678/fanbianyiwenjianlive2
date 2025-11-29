package com.seven.movie.pay.di.module;

import com.seven.movie.pay.mvp.contract.BindAlipayNewContract;
import com.seven.movie.pay.mvp.model.BindAlipayNewModel;
import dagger.Binds;
import dagger.Module;

@Module
/* loaded from: classes2.dex */
public abstract class BindAlipayNewModule {
    @Binds
    abstract BindAlipayNewContract.Model bindBindAlipayNewModel(BindAlipayNewModel bindAlipayNewModel);
}

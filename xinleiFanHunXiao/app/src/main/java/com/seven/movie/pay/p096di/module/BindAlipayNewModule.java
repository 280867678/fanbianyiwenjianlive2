package com.seven.movie.pay.p096di.module;

import com.seven.movie.pay.mvp.contract.BindAlipayNewContract;
import com.seven.movie.pay.mvp.model.BindAlipayNewModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.pay.di.module.BindAlipayNewModule */
/* loaded from: classes2.dex */
public abstract class BindAlipayNewModule {
    @Binds
    abstract BindAlipayNewContract.Model bindBindAlipayNewModel(BindAlipayNewModel bindAlipayNewModel);
}

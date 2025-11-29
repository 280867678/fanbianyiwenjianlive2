package com.seven.movie.pay.p096di.module;

import com.seven.movie.pay.mvp.contract.WithdrawCheckContract;
import com.seven.movie.pay.mvp.model.WithdrawCheckModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.pay.di.module.WithdrawCheckModule */
/* loaded from: classes2.dex */
public abstract class WithdrawCheckModule {
    @Binds
    abstract WithdrawCheckContract.Model bindWithdrawCheckModel(WithdrawCheckModel withdrawCheckModel);
}

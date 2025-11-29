package com.seven.movie.pay.p096di.module;

import com.seven.movie.pay.mvp.contract.BindBankNewContract;
import com.seven.movie.pay.mvp.model.BindBankNewModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.pay.di.module.BindBankNewModule */
/* loaded from: classes2.dex */
public abstract class BindBankNewModule {
    @Binds
    abstract BindBankNewContract.Model bindBindBankNewModel(BindBankNewModel bindBankNewModel);
}

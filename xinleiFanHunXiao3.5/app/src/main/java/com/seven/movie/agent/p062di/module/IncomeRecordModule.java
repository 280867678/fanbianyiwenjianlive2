package com.seven.movie.agent.p062di.module;

import com.seven.movie.agent.mvp.contract.IncomeRecordContract;
import com.seven.movie.agent.mvp.model.IncomeRecordModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.agent.di.module.IncomeRecordModule */
/* loaded from: classes9.dex */
public abstract class IncomeRecordModule {
    @Binds
    abstract IncomeRecordContract.Model bindIncomeRecordModel(IncomeRecordModel incomeRecordModel);
}

package com.seven.movie.agent.p062di.module;

import com.seven.movie.agent.mvp.contract.MyCashContract;
import com.seven.movie.agent.mvp.model.MyCashModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.agent.di.module.MyCashModule */
/* loaded from: classes9.dex */
public abstract class MyCashModule {
    @Binds
    abstract MyCashContract.Model bindMyCashModel(MyCashModel myCashModel);
}

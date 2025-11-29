package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.SetIconContract;
import com.seven.movie.user.mvp.model.SetIconModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.user.di.module.SetIconModule */
/* loaded from: classes5.dex */
public abstract class SetIconModule {
    @Binds
    abstract SetIconContract.Model bindSetIconModel(SetIconModel setIconModel);
}

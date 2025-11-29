package com.seven.movie.user.di.module;

import com.seven.movie.user.mvp.contract.MessageNewContract;
import com.seven.movie.user.mvp.model.MessageNewModel;
import dagger.Binds;
import dagger.Module;

@Module
/* loaded from: classes5.dex */
public abstract class MessageNewModule {
    @Binds
    abstract MessageNewContract.Model bindMessageNewModel(MessageNewModel messageNewModel);
}

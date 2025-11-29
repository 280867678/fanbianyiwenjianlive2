package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.MessageNewContract;
import com.seven.movie.user.mvp.model.MessageNewModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.user.di.module.MessageNewModule */
/* loaded from: classes6.dex */
public abstract class MessageNewModule {
    @Binds
    abstract MessageNewContract.Model bindMessageNewModel(MessageNewModel messageNewModel);
}

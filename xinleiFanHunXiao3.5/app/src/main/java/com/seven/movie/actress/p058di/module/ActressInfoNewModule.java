package com.seven.movie.actress.p058di.module;

import com.seven.movie.actress.mvp.contract.ActressInfoNewContract;
import com.seven.movie.actress.mvp.model.ActressInfoNewModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.actress.di.module.ActressInfoNewModule */
/* loaded from: classes8.dex */
public abstract class ActressInfoNewModule {
    @Binds
    abstract ActressInfoNewContract.Model bindActressInfoNewModel(ActressInfoNewModel actressInfoNewModel);
}

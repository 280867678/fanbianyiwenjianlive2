package com.seven.movie.actress.di.module;

import com.seven.movie.actress.mvp.contract.ActressInfoNewContract;
import com.seven.movie.actress.mvp.model.ActressInfoNewModel;
import dagger.Binds;
import dagger.Module;

@Module
/* loaded from: classes7.dex */
public abstract class ActressInfoNewModule {
    @Binds
    abstract ActressInfoNewContract.Model bindActressInfoNewModel(ActressInfoNewModel actressInfoNewModel);
}

package com.seven.movie.user.di.module;

import com.seven.movie.user.mvp.contract.MyNewContract;
import com.seven.movie.user.mvp.model.MyNewModel;
import dagger.Binds;
import dagger.Module;

@Module
/* loaded from: classes5.dex */
public abstract class MyNewModule {
    @Binds
    abstract MyNewContract.Model bindMyNewModel(MyNewModel myNewModel);
}

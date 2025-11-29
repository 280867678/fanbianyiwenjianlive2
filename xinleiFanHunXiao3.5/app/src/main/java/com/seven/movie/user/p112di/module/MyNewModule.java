package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.MyNewContract;
import com.seven.movie.user.mvp.model.MyNewModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.user.di.module.MyNewModule */
/* loaded from: classes6.dex */
public abstract class MyNewModule {
    @Binds
    abstract MyNewContract.Model bindMyNewModel(MyNewModel myNewModel);
}

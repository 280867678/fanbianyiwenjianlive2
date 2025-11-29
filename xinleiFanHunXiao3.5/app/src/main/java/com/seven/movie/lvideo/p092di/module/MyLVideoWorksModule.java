package com.seven.movie.lvideo.p092di.module;

import com.seven.movie.lvideo.mvp.contract.MyLVideoWorksContract;
import com.seven.movie.lvideo.mvp.model.MyLVideoWorksModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.lvideo.di.module.MyLVideoWorksModule */
/* loaded from: classes14.dex */
public abstract class MyLVideoWorksModule {
    @Binds
    abstract MyLVideoWorksContract.Model bindMyLVideoWorksModel(MyLVideoWorksModel myLVideoWorksModel);
}

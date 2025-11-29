package com.seven.movie.lvideo.di.module;

import com.seven.movie.lvideo.mvp.contract.MyLVideoWorksContract;
import com.seven.movie.lvideo.mvp.model.MyLVideoWorksModel;
import dagger.Binds;
import dagger.Module;

@Module
/* loaded from: classes13.dex */
public abstract class MyLVideoWorksModule {
    @Binds
    abstract MyLVideoWorksContract.Model bindMyLVideoWorksModel(MyLVideoWorksModel myLVideoWorksModel);
}

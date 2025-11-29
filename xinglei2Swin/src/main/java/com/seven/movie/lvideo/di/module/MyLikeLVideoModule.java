package com.seven.movie.lvideo.di.module;

import com.seven.movie.lvideo.mvp.contract.MyLikeLVideoContract$Model;
import com.seven.movie.lvideo.mvp.model.MyLikeLVideoModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class MyLikeLVideoModule {
    @Binds
    abstract MyLikeLVideoContract$Model bindMyLikeLVideoModel(MyLikeLVideoModel myLikeLVideoModel);
}

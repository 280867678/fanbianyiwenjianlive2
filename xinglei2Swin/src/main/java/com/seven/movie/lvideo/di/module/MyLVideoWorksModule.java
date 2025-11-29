package com.seven.movie.lvideo.di.module;

import com.seven.movie.lvideo.mvp.contract.MyLVideoWorksContract$Model;
import com.seven.movie.lvideo.mvp.model.MyLVideoWorksModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class MyLVideoWorksModule {
    @Binds
    abstract MyLVideoWorksContract$Model bindMyLVideoWorksModel(MyLVideoWorksModel myLVideoWorksModel);
}

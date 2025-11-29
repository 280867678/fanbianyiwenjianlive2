package com.seven.movie.content.di.module;

import com.seven.movie.content.mvp.contract.MyCollectContract$Model;
import com.seven.movie.content.mvp.model.MyCollectModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class MyCollectModule {
    @Binds
    abstract MyCollectContract$Model bindMyCollectModel(MyCollectModel myCollectModel);
}

package com.seven.movie.smallweb.di.module;

import com.seven.movie.smallweb.mvp.contract.SmallWebContract.Model;
import com.seven.movie.smallweb.mvp.model.SmallWebModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class SmallWebModule {
    @Binds
    abstract Model bindSmallWebModel(SmallWebModel smallWebModel);
}

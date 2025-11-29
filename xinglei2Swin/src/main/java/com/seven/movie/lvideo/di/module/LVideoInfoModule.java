package com.seven.movie.lvideo.di.module;

import com.seven.movie.lvideo.mvp.contract.LVideoInfoContract$Model;
import com.seven.movie.lvideo.mvp.model.LVideoInfoModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class LVideoInfoModule {
    @Binds
    abstract LVideoInfoContract$Model bindLVideoInfoModel(LVideoInfoModel lVideoInfoModel);
}

package com.seven.movie.lvideo.di.module;

import com.seven.movie.lvideo.mvp.contract.LVideoInfoListContract$Model;
import com.seven.movie.lvideo.mvp.model.LVideoInfoListModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class LVideoInfoListModule {
    @Binds
    abstract LVideoInfoListContract$Model bindLVideoInfoListModel(LVideoInfoListModel lVideoInfoListModel);
}

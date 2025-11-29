package com.seven.movie.lvideo.di.module;

import com.seven.movie.lvideo.mvp.contract.HotTopListContract$Model;
import com.seven.movie.lvideo.mvp.model.HotTopListModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class HotTopListModule {
    @Binds
    abstract HotTopListContract$Model bindHotTopListModel(HotTopListModel hotTopListModel);
}

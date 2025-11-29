package com.seven.movie.lvideo.di.module;

import com.seven.movie.lvideo.mvp.contract.WorksListContract$Model;
import com.seven.movie.lvideo.mvp.model.WorksListModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class WorksListModule {
    @Binds
    abstract WorksListContract$Model bindWorksListModel(WorksListModel worksListModel);
}

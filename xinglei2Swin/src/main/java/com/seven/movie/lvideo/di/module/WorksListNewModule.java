package com.seven.movie.lvideo.di.module;

import com.seven.movie.lvideo.mvp.contract.WorksListNewContract$Model;
import com.seven.movie.lvideo.mvp.model.WorksListNewModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class WorksListNewModule {
    @Binds
    abstract WorksListNewContract$Model bindWorksListNewModel(WorksListNewModel worksListNewModel);
}

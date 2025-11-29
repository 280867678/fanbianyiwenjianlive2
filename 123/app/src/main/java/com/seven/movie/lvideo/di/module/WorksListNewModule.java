package com.seven.movie.lvideo.di.module;

import com.seven.movie.lvideo.mvp.contract.WorksListNewContract;
import com.seven.movie.lvideo.mvp.model.WorksListNewModel;
import dagger.Binds;
import dagger.Module;

@Module
/* loaded from: classes13.dex */
public abstract class WorksListNewModule {
    @Binds
    abstract WorksListNewContract.Model bindWorksListNewModel(WorksListNewModel worksListNewModel);
}

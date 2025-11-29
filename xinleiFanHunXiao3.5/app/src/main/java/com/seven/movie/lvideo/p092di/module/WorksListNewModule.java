package com.seven.movie.lvideo.p092di.module;

import com.seven.movie.lvideo.mvp.contract.WorksListNewContract;
import com.seven.movie.lvideo.mvp.model.WorksListNewModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.lvideo.di.module.WorksListNewModule */
/* loaded from: classes14.dex */
public abstract class WorksListNewModule {
    @Binds
    abstract WorksListNewContract.Model bindWorksListNewModel(WorksListNewModel worksListNewModel);
}

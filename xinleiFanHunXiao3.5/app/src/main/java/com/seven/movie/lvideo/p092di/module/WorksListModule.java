package com.seven.movie.lvideo.p092di.module;

import com.seven.movie.lvideo.mvp.contract.WorksListContract;
import com.seven.movie.lvideo.mvp.model.WorksListModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.lvideo.di.module.WorksListModule */
/* loaded from: classes14.dex */
public abstract class WorksListModule {
    @Binds
    abstract WorksListContract.Model bindWorksListModel(WorksListModel worksListModel);
}

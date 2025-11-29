package com.seven.movie.home.p079di.module;

import com.seven.movie.home.mvp.contract.GroupMoreFlowContract;
import com.seven.movie.home.mvp.model.GroupMoreFlowModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.home.di.module.GroupMoreFlowModule */
/* loaded from: classes11.dex */
public abstract class GroupMoreFlowModule {
    @Binds
    abstract GroupMoreFlowContract.Model bindGroupMoreFlowModel(GroupMoreFlowModel groupMoreFlowModel);
}

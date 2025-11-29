package com.seven.movie.content.di.module;

import com.seven.movie.content.mvp.contract.MyCollectContract;
import com.seven.movie.content.mvp.model.MyCollectModel;
import dagger.Binds;
import dagger.Module;

@Module
/* loaded from: classes10.dex */
public abstract class MyCollectModule {
    @Binds
    abstract MyCollectContract.Model bindMyCollectModel(MyCollectModel myCollectModel);
}

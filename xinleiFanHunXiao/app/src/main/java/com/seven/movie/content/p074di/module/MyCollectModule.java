package com.seven.movie.content.p074di.module;

import com.seven.movie.content.mvp.contract.MyCollectContract;
import com.seven.movie.content.mvp.model.MyCollectModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.content.di.module.MyCollectModule */
/* loaded from: classes10.dex */
public abstract class MyCollectModule {
    @Binds
    abstract MyCollectContract.Model bindMyCollectModel(MyCollectModel myCollectModel);
}

package com.seven.movie.lvideo.di.module;

import com.seven.movie.lvideo.mvp.contract.MyLikeLVideoContract;
import com.seven.movie.lvideo.mvp.model.MyLikeLVideoModel;
import dagger.Binds;
import dagger.Module;

@Module
/* loaded from: classes13.dex */
public abstract class MyLikeLVideoModule {
    @Binds
    abstract MyLikeLVideoContract.Model bindMyLikeLVideoModel(MyLikeLVideoModel myLikeLVideoModel);
}

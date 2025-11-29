package com.seven.movie.smallweb.di.module;

import com.seven.movie.smallweb.mvp.contract.SmallWebContract;
import com.seven.movie.smallweb.mvp.model.SmallWebModel;
import dagger.Binds;
import dagger.Module;

@Module
/* loaded from: classes3.dex */
public abstract class SmallWebModule {
    @Binds
    abstract SmallWebContract.Model bindSmallWebModel(SmallWebModel smallWebModel);
}

package com.seven.movie.smallweb.p104di.module;

import com.seven.movie.smallweb.mvp.contract.SmallWebContract;
import com.seven.movie.smallweb.mvp.model.SmallWebModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.smallweb.di.module.SmallWebModule */
/* loaded from: classes4.dex */
public abstract class SmallWebModule {
    @Binds
    abstract SmallWebContract.Model bindSmallWebModel(SmallWebModel smallWebModel);
}

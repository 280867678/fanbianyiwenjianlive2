package com.seven.movie.svideo.p108di.module;

import com.seven.movie.svideo.mvp.contract.SVideoSearchFilterContract;
import com.seven.movie.svideo.mvp.model.SVideoSearchFilterModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.svideo.di.module.SVideoSearchFilterModule */
/* loaded from: classes4.dex */
public abstract class SVideoSearchFilterModule {
    @Binds
    abstract SVideoSearchFilterContract.Model bindSVideoSearchFilterModel(SVideoSearchFilterModel sVideoSearchFilterModel);
}

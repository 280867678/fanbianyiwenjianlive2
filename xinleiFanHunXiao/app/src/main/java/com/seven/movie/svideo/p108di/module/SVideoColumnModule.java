package com.seven.movie.svideo.p108di.module;

import com.seven.movie.svideo.mvp.contract.SVideoColumnContract;
import com.seven.movie.svideo.mvp.model.SVideoColumnModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.svideo.di.module.SVideoColumnModule */
/* loaded from: classes4.dex */
public abstract class SVideoColumnModule {
    @Binds
    abstract SVideoColumnContract.Model bindSVideoColumnModel(SVideoColumnModel sVideoColumnModel);
}

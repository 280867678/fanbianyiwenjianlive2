package com.seven.movie.svideo.di.module;

import com.seven.movie.svideo.mvp.contract.SvPlayerContract;
import com.seven.movie.svideo.mvp.model.SvPlayerModel;
import dagger.Binds;
import dagger.Module;

@Module
/* loaded from: classes4.dex */
public abstract class SvPlayerModule {
    @Binds
    abstract SvPlayerContract.Model bindSvPlayerModel(SvPlayerModel svPlayerModel);
}

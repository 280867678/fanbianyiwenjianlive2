package com.seven.movie.svideo.p108di.module;

import com.seven.movie.svideo.mvp.contract.SvPlayerContract;
import com.seven.movie.svideo.mvp.model.SvPlayerModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.svideo.di.module.SvPlayerModule */
/* loaded from: classes4.dex */
public abstract class SvPlayerModule {
    @Binds
    abstract SvPlayerContract.Model bindSvPlayerModel(SvPlayerModel svPlayerModel);
}

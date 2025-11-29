package com.seven.movie.svideo.di.module;

import com.seven.movie.svideo.mvp.contract.SvPlayerContract$Model;
import com.seven.movie.svideo.mvp.model.SvPlayerModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class SvPlayerModule {
    @Binds
    abstract SvPlayerContract$Model bindSvPlayerModel(SvPlayerModel svPlayerModel);
}

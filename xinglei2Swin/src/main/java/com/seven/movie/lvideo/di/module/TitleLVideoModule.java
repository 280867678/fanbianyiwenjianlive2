package com.seven.movie.lvideo.di.module;

import com.seven.movie.lvideo.mvp.contract.TitleLVideoContract$Model;
import com.seven.movie.lvideo.mvp.model.TitleLVideoModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class TitleLVideoModule {
    @Binds
    abstract TitleLVideoContract$Model bindTitleLVideoModel(TitleLVideoModel titleLVideoModel);
}

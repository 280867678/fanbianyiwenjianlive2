package com.seven.movie.lvideo.di.module;

import com.seven.movie.lvideo.mvp.contract.LVideoSingleVideoContract$Model;
import com.seven.movie.lvideo.mvp.model.LVideoSingleVideoModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class LVideoSingleVideoModule {
    @Binds
    abstract LVideoSingleVideoContract$Model bindLVideoSingleVideoModel(LVideoSingleVideoModel lVideoSingleVideoModel);
}

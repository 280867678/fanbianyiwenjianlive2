package com.seven.movie.lvideo.di.module;

import com.seven.movie.lvideo.mvp.contract.LVideoDetaiContract$Model;
import com.seven.movie.lvideo.mvp.model.LVideoDetaiModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class LVideoDetaiModule {
    @Binds
    abstract LVideoDetaiContract$Model bindLVideoDetaiModel(LVideoDetaiModel lVideoDetaiModel);
}

package com.seven.movie.lvideo.di.module;

import com.seven.movie.lvideo.mvp.contract.UpInfoFragmentContract$Model;
import com.seven.movie.lvideo.mvp.model.UpInfoFragmentModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class UpInfoFragmentModule {
    @Binds
    abstract UpInfoFragmentContract$Model bindUpInfoFragmentModel(UpInfoFragmentModel upInfoFragmentModel);
}

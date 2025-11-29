package com.seven.movie.lvideo.di.module;

import com.seven.movie.lvideo.mvp.contract.UpInfoFragmentContract;
import com.seven.movie.lvideo.mvp.model.UpInfoFragmentModel;
import dagger.Binds;
import dagger.Module;

@Module
/* loaded from: classes13.dex */
public abstract class UpInfoFragmentModule {
    @Binds
    abstract UpInfoFragmentContract.Model bindUpInfoFragmentModel(UpInfoFragmentModel upInfoFragmentModel);
}

package com.seven.movie.lvideo.di.module;

import com.seven.movie.lvideo.mvp.contract.LVideoSingleVideoContract;
import com.seven.movie.lvideo.mvp.model.LVideoSingleVideoModel;
import dagger.Binds;
import dagger.Module;

@Module
/* loaded from: classes13.dex */
public abstract class LVideoSingleVideoModule {
    @Binds
    abstract LVideoSingleVideoContract.Model bindLVideoSingleVideoModel(LVideoSingleVideoModel lVideoSingleVideoModel);
}

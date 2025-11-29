package com.seven.movie.lvideo.di.module;

import com.seven.movie.lvideo.mvp.contract.LVideoContract;
import com.seven.movie.lvideo.mvp.model.LVideoModel;
import dagger.Binds;
import dagger.Module;

@Module
/* loaded from: classes13.dex */
public abstract class LVideoModule {
    @Binds
    abstract LVideoContract.Model bindLVideoModel(LVideoModel lVideoModel);
}

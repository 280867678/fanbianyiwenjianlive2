package com.seven.movie.lvideo.di.module;

import com.seven.movie.lvideo.mvp.contract.LVideoInfoContract;
import com.seven.movie.lvideo.mvp.model.LVideoInfoModel;
import dagger.Binds;
import dagger.Module;

@Module
/* loaded from: classes13.dex */
public abstract class LVideoInfoModule {
    @Binds
    abstract LVideoInfoContract.Model bindLVideoInfoModel(LVideoInfoModel lVideoInfoModel);
}

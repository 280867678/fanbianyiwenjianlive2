package com.seven.movie.lvideo.di.module;

import com.seven.movie.lvideo.mvp.contract.LVideoInfoListContract;
import com.seven.movie.lvideo.mvp.model.LVideoInfoListModel;
import dagger.Binds;
import dagger.Module;

@Module
/* loaded from: classes13.dex */
public abstract class LVideoInfoListModule {
    @Binds
    abstract LVideoInfoListContract.Model bindLVideoInfoListModel(LVideoInfoListModel lVideoInfoListModel);
}

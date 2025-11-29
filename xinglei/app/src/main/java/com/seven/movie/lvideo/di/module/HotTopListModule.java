package com.seven.movie.lvideo.di.module;

import com.seven.movie.lvideo.mvp.contract.HotTopListContract;
import com.seven.movie.lvideo.mvp.model.HotTopListModel;
import dagger.Binds;
import dagger.Module;

@Module
/* loaded from: classes13.dex */
public abstract class HotTopListModule {
    @Binds
    abstract HotTopListContract.Model bindHotTopListModel(HotTopListModel hotTopListModel);
}

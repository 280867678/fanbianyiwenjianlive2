package com.seven.movie.lvideo.p092di.module;

import com.seven.movie.lvideo.mvp.contract.HotTopListContract;
import com.seven.movie.lvideo.mvp.model.HotTopListModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.lvideo.di.module.HotTopListModule */
/* loaded from: classes14.dex */
public abstract class HotTopListModule {
    @Binds
    abstract HotTopListContract.Model bindHotTopListModel(HotTopListModel hotTopListModel);
}

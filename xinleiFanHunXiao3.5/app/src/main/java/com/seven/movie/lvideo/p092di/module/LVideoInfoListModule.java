package com.seven.movie.lvideo.p092di.module;

import com.seven.movie.lvideo.mvp.contract.LVideoInfoListContract;
import com.seven.movie.lvideo.mvp.model.LVideoInfoListModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.lvideo.di.module.LVideoInfoListModule */
/* loaded from: classes14.dex */
public abstract class LVideoInfoListModule {
    @Binds
    abstract LVideoInfoListContract.Model bindLVideoInfoListModel(LVideoInfoListModel lVideoInfoListModel);
}

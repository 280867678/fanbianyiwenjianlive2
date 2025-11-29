package com.seven.movie.lvideo.p092di.module;

import com.seven.movie.lvideo.mvp.contract.LVideoInfoContract;
import com.seven.movie.lvideo.mvp.model.LVideoInfoModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.lvideo.di.module.LVideoInfoModule */
/* loaded from: classes14.dex */
public abstract class LVideoInfoModule {
    @Binds
    abstract LVideoInfoContract.Model bindLVideoInfoModel(LVideoInfoModel lVideoInfoModel);
}

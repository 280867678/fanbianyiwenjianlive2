package com.seven.movie.lvideo.p092di.module;

import com.seven.movie.lvideo.mvp.contract.LVideoSingleVideoContract;
import com.seven.movie.lvideo.mvp.model.LVideoSingleVideoModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.lvideo.di.module.LVideoSingleVideoModule */
/* loaded from: classes14.dex */
public abstract class LVideoSingleVideoModule {
    @Binds
    abstract LVideoSingleVideoContract.Model bindLVideoSingleVideoModel(LVideoSingleVideoModel lVideoSingleVideoModel);
}

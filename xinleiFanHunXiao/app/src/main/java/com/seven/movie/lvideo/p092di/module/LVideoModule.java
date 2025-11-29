package com.seven.movie.lvideo.p092di.module;

import com.seven.movie.lvideo.mvp.contract.LVideoContract;
import com.seven.movie.lvideo.mvp.model.LVideoModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.lvideo.di.module.LVideoModule */
/* loaded from: classes13.dex */
public abstract class LVideoModule {
    @Binds
    abstract LVideoContract.Model bindLVideoModel(LVideoModel lVideoModel);
}

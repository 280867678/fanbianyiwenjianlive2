package com.seven.movie.lvideo.p092di.module;

import com.seven.movie.lvideo.mvp.contract.LVideoDetaiContract;
import com.seven.movie.lvideo.mvp.model.LVideoDetaiModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.lvideo.di.module.LVideoDetaiModule */
/* loaded from: classes14.dex */
public abstract class LVideoDetaiModule {
    @Binds
    abstract LVideoDetaiContract.Model bindLVideoDetaiModel(LVideoDetaiModel lVideoDetaiModel);
}

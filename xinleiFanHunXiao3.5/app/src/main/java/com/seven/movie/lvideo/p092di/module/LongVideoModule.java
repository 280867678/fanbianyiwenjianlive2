package com.seven.movie.lvideo.p092di.module;

import com.seven.movie.lvideo.mvp.contract.LongVideoContract;
import com.seven.movie.lvideo.mvp.model.LongVideoModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.lvideo.di.module.LongVideoModule */
/* loaded from: classes14.dex */
public abstract class LongVideoModule {
    @Binds
    abstract LongVideoContract.Model bindLongVideoModel(LongVideoModel longVideoModel);
}

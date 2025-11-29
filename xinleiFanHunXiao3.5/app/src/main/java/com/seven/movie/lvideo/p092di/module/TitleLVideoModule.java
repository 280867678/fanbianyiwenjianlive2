package com.seven.movie.lvideo.p092di.module;

import com.seven.movie.lvideo.mvp.contract.TitleLVideoContract;
import com.seven.movie.lvideo.mvp.model.TitleLVideoModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.lvideo.di.module.TitleLVideoModule */
/* loaded from: classes14.dex */
public abstract class TitleLVideoModule {
    @Binds
    abstract TitleLVideoContract.Model bindTitleLVideoModel(TitleLVideoModel titleLVideoModel);
}

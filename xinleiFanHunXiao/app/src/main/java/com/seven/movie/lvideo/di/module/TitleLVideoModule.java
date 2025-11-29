package com.seven.movie.lvideo.di.module;

import com.seven.movie.lvideo.mvp.contract.TitleLVideoContract;
import com.seven.movie.lvideo.mvp.model.TitleLVideoModel;
import dagger.Binds;
import dagger.Module;

@Module
/* loaded from: classes13.dex */
public abstract class TitleLVideoModule {
    @Binds
    abstract TitleLVideoContract.Model bindTitleLVideoModel(TitleLVideoModel titleLVideoModel);
}

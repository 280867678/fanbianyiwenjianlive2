package com.seven.movie.content.di.module;

import com.seven.movie.content.mvp.contract.VideoCollectContract;
import com.seven.movie.content.mvp.model.VideoCollectModel;
import dagger.Binds;
import dagger.Module;

@Module
/* loaded from: classes10.dex */
public abstract class VideoCollectModule {
    @Binds
    abstract VideoCollectContract.Model bindVideoCollectModel(VideoCollectModel videoCollectModel);
}

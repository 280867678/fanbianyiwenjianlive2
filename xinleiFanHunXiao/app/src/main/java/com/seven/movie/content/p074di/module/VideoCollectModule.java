package com.seven.movie.content.p074di.module;

import com.seven.movie.content.mvp.contract.VideoCollectContract;
import com.seven.movie.content.mvp.model.VideoCollectModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.content.di.module.VideoCollectModule */
/* loaded from: classes10.dex */
public abstract class VideoCollectModule {
    @Binds
    abstract VideoCollectContract.Model bindVideoCollectModel(VideoCollectModel videoCollectModel);
}

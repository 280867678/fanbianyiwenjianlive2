package com.seven.movie.actress.di.module;

import com.seven.movie.player.mvp.contract.IVideoModel;
import com.seven.movie.player.mvp.model.VideoModel;
import dagger.Binds;
import dagger.Module;

@Module
/* loaded from: classes7.dex */
public abstract class ActressListModule {
    @Binds
    abstract IVideoModel bindVideoModel(VideoModel videoModel);
}

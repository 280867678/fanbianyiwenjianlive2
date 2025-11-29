package com.seven.movie.actress.p058di.module;

import com.seven.movie.player.mvp.contract.IVideoModel;
import com.seven.movie.player.mvp.model.VideoModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.actress.di.module.MostPlayModule */
/* loaded from: classes7.dex */
public abstract class MostPlayModule {
    @Binds
    abstract IVideoModel bindVideoModel(VideoModel videoModel);
}

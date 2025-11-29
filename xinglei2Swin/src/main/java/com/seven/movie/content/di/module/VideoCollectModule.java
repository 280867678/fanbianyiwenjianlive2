package com.seven.movie.content.di.module;

import com.seven.movie.content.mvp.contract.VideoCollectContract$Model;
import com.seven.movie.content.mvp.model.VideoCollectModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class VideoCollectModule {
    @Binds
    abstract VideoCollectContract$Model bindVideoCollectModel(VideoCollectModel videoCollectModel);
}

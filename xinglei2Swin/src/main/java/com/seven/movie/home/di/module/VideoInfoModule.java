package com.seven.movie.home.di.module;

import com.seven.movie.home.mvp.contract.VideoInfoContract$Model;
import com.seven.movie.home.mvp.model.VideoInfoModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class VideoInfoModule {
    @Binds
    abstract VideoInfoContract$Model bindVideoInfoModel(VideoInfoModel videoInfoModel);
}

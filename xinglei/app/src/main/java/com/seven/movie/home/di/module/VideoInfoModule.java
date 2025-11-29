package com.seven.movie.home.di.module;

import com.seven.movie.home.mvp.contract.VideoInfoContract;
import com.seven.movie.home.mvp.model.VideoInfoModel;
import dagger.Binds;
import dagger.Module;

@Module
/* loaded from: classes11.dex */
public abstract class VideoInfoModule {
    @Binds
    abstract VideoInfoContract.Model bindVideoInfoModel(VideoInfoModel videoInfoModel);
}

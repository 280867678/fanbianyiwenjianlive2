package com.seven.movie.home.p079di.module;

import com.seven.movie.home.mvp.contract.VideoInfoContract;
import com.seven.movie.home.mvp.model.VideoInfoModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.home.di.module.VideoInfoModule */
/* loaded from: classes12.dex */
public abstract class VideoInfoModule {
    @Binds
    abstract VideoInfoContract.Model bindVideoInfoModel(VideoInfoModel videoInfoModel);
}

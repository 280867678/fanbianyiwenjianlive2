package com.seven.movie.cachemovie.di.module;

import com.seven.movie.cachemovie.mvp.contract.DownloadedContract;
import com.seven.movie.cachemovie.mvp.model.DownloadedModel;
import dagger.Binds;
import dagger.Module;

@Module
/* loaded from: classes8.dex */
public abstract class DownloadedModule {
    @Binds
    abstract DownloadedContract.Model bindDownloadedModel(DownloadedModel downloadedModel);
}

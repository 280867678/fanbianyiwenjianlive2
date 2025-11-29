package com.seven.movie.cachemovie.di.module;

import com.seven.movie.cachemovie.mvp.contract.DownloadingContract$Model;
import com.seven.movie.cachemovie.mvp.model.DownloadingModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class DownloadingModule {
    @Binds
    abstract DownloadingContract$Model bindDownloadingModel(DownloadingModel downloadingModel);
}

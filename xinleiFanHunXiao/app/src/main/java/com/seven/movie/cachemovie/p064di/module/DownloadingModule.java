package com.seven.movie.cachemovie.p064di.module;

import com.seven.movie.cachemovie.mvp.contract.DownloadingContract;
import com.seven.movie.cachemovie.mvp.model.DownloadingModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.cachemovie.di.module.DownloadingModule */
/* loaded from: classes8.dex */
public abstract class DownloadingModule {
    @Binds
    abstract DownloadingContract.Model bindDownloadingModel(DownloadingModel downloadingModel);
}

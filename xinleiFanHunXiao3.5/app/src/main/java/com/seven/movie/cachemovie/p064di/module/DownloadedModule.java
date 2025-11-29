package com.seven.movie.cachemovie.p064di.module;

import com.seven.movie.cachemovie.mvp.contract.DownloadedContract;
import com.seven.movie.cachemovie.mvp.model.DownloadedModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.cachemovie.di.module.DownloadedModule */
/* loaded from: classes9.dex */
public abstract class DownloadedModule {
    @Binds
    abstract DownloadedContract.Model bindDownloadedModel(DownloadedModel downloadedModel);
}

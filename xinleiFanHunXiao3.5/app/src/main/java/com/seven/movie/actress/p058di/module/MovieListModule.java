package com.seven.movie.actress.p058di.module;

import com.seven.movie.actress.mvp.contract.MovieListContract;
import com.seven.movie.actress.mvp.model.MovieListModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.actress.di.module.MovieListModule */
/* loaded from: classes8.dex */
public abstract class MovieListModule {
    @Binds
    abstract MovieListContract.Model bindMovieListModel(MovieListModel movieListModel);
}

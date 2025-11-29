package com.seven.movie.actress.di.module;

import com.seven.movie.actress.mvp.contract.MovieListContract;
import com.seven.movie.actress.mvp.model.MovieListModel;
import dagger.Binds;
import dagger.Module;

@Module
/* loaded from: classes7.dex */
public abstract class MovieListModule {
    @Binds
    abstract MovieListContract.Model bindMovieListModel(MovieListModel movieListModel);
}

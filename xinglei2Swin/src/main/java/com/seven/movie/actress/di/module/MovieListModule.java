package com.seven.movie.actress.di.module;

import com.seven.movie.actress.mvp.contract.MovieListContract$Model;
import com.seven.movie.actress.mvp.model.MovieListModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class MovieListModule {
    @Binds
    abstract MovieListContract$Model bindMovieListModel(MovieListModel movieListModel);
}

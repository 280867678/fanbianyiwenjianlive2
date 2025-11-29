package com.seven.movie.actress.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.actress.di.module.MovieListModule;
import com.seven.movie.actress.mvp.contract.MovieListContract$View;
import com.seven.movie.actress.mvp.ui.fragment.MovieListFragment;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {MovieListModule.class})
@FragmentScope
public interface MovieListComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        MovieListComponent build();

        @BindsInstance
        Builder view(MovieListContract$View movieListContract$View);
    }

    void inject(MovieListFragment movieListFragment);
}

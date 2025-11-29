package com.seven.movie.actress.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.actress.di.module.MovieListModule;
import com.seven.movie.actress.mvp.contract.MovieListContract;
import com.seven.movie.actress.mvp.ui.fragment.MovieListFragment;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {MovieListModule.class})
/* loaded from: classes7.dex */
public interface MovieListComponent {

    @Component.Builder
    /* loaded from: classes7.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        MovieListComponent build();

        @BindsInstance
        Builder view(MovieListContract.View view);
    }

    void inject(MovieListFragment movieListFragment);
}

package com.seven.movie.actress.p058di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.actress.mvp.contract.MovieListContract;
import com.seven.movie.actress.mvp.p059ui.fragment.MovieListFragment;
import com.seven.movie.actress.p058di.module.MovieListModule;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {MovieListModule.class})
/* renamed from: com.seven.movie.actress.di.component.MovieListComponent */
/* loaded from: classes8.dex */
public interface MovieListComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.actress.di.component.MovieListComponent$Builder */
    /* loaded from: classes8.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        MovieListComponent build();

        @BindsInstance
        Builder view(MovieListContract.View view);
    }

    void inject(MovieListFragment movieListFragment);
}

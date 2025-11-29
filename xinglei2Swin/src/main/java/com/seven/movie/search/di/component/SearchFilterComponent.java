package com.seven.movie.search.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.search.di.module.SearchFilterModule;
import com.seven.movie.search.mvp.contract.SearchFilterContract.View;
import com.seven.movie.search.mvp.ui.fragment.SearchFilterFragment;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {SearchFilterModule.class})
@FragmentScope
public interface SearchFilterComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        SearchFilterComponent build();

        @BindsInstance
        Builder view(View view);
    }

    void inject(SearchFilterFragment searchFilterFragment);
}

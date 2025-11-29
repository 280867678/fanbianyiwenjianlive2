package com.seven.movie.home.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.home.di.module.SearchFilterModule;
import com.seven.movie.home.mvp.contract.SearchFilterContract$View;
import com.seven.movie.home.mvp.ui.fragment.SearchFilterFragment;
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
        Builder view(SearchFilterContract$View searchFilterContract$View);
    }

    void inject(SearchFilterFragment searchFilterFragment);
}

package com.seven.movie.search.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.search.di.module.SearchHistoryModule;
import com.seven.movie.search.mvp.contract.SearchHistoryContract.View;
import com.seven.movie.search.mvp.ui.fragment.SearchHistoryFragment;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {SearchHistoryModule.class})
@FragmentScope
public interface SearchHistoryComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        SearchHistoryComponent build();

        @BindsInstance
        Builder view(View view);
    }

    void inject(SearchHistoryFragment searchHistoryFragment);
}

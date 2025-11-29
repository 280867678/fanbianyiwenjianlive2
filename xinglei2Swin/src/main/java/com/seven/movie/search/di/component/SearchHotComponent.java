package com.seven.movie.search.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.search.di.module.SearchHotModule;
import com.seven.movie.search.mvp.contract.SearchHotContract.View;
import com.seven.movie.search.mvp.ui.fragment.SearchHotFragment;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {SearchHotModule.class})
@FragmentScope
public interface SearchHotComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        SearchHotComponent build();

        @BindsInstance
        Builder view(View view);
    }

    void inject(SearchHotFragment searchHotFragment);
}

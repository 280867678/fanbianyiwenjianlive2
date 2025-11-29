package com.seven.movie.search.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.search.di.module.SearchResultNewModule;
import com.seven.movie.search.mvp.contract.SearchResultNewContract.View;
import com.seven.movie.search.mvp.ui.fragment.SearchResultNewFragment;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {SearchResultNewModule.class})
@FragmentScope
public interface SearchResultNewComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        SearchResultNewComponent build();

        @BindsInstance
        Builder view(View view);
    }

    void inject(SearchResultNewFragment searchResultNewFragment);
}

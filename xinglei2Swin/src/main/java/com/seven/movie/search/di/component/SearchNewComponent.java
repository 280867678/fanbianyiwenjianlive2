package com.seven.movie.search.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.search.di.module.SearchNewModule;
import com.seven.movie.search.mvp.contract.SearchNewContract.View;
import com.seven.movie.search.mvp.ui.fragment.SearchNewFragment;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {SearchNewModule.class})
@FragmentScope
public interface SearchNewComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        SearchNewComponent build();

        @BindsInstance
        Builder view(View view);
    }

    void inject(SearchNewFragment searchNewFragment);
}

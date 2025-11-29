package com.seven.movie.search.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.search.di.module.SearchHistoryModule;
import com.seven.movie.search.mvp.contract.SearchHistoryContract;
import com.seven.movie.search.mvp.ui.fragment.SearchHistoryFragment;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {SearchHistoryModule.class})
/* loaded from: classes3.dex */
public interface SearchHistoryComponent {

    @Component.Builder
    /* loaded from: classes3.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        SearchHistoryComponent build();

        @BindsInstance
        Builder view(SearchHistoryContract.View view);
    }

    void inject(SearchHistoryFragment searchHistoryFragment);
}

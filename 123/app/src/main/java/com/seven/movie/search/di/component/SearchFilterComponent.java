package com.seven.movie.search.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.search.di.module.SearchFilterModule;
import com.seven.movie.search.mvp.contract.SearchFilterContract;
import com.seven.movie.search.mvp.ui.fragment.SearchFilterFragment;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {SearchFilterModule.class})
/* loaded from: classes3.dex */
public interface SearchFilterComponent {

    @Component.Builder
    /* loaded from: classes3.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        SearchFilterComponent build();

        @BindsInstance
        Builder view(SearchFilterContract.View view);
    }

    void inject(SearchFilterFragment searchFilterFragment);
}

package com.seven.movie.search.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.search.di.module.SearchHotModule;
import com.seven.movie.search.mvp.contract.SearchHotContract;
import com.seven.movie.search.mvp.ui.fragment.SearchHotFragment;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {SearchHotModule.class})
/* loaded from: classes3.dex */
public interface SearchHotComponent {

    @Component.Builder
    /* loaded from: classes3.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        SearchHotComponent build();

        @BindsInstance
        Builder view(SearchHotContract.View view);
    }

    void inject(SearchHotFragment searchHotFragment);
}

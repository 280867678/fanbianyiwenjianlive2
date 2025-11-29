package com.seven.movie.search.p100di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.search.mvp.contract.SearchFilterContract;
import com.seven.movie.search.mvp.p101ui.fragment.SearchFilterFragment;
import com.seven.movie.search.p100di.module.SearchFilterModule;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {SearchFilterModule.class})
/* renamed from: com.seven.movie.search.di.component.SearchFilterComponent */
/* loaded from: classes3.dex */
public interface SearchFilterComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.search.di.component.SearchFilterComponent$Builder */
    /* loaded from: classes3.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        SearchFilterComponent build();

        @BindsInstance
        Builder view(SearchFilterContract.View view);
    }

    void inject(SearchFilterFragment searchFilterFragment);
}

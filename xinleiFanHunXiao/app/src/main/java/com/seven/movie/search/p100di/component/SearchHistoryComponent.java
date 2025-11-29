package com.seven.movie.search.p100di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.search.mvp.contract.SearchHistoryContract;
import com.seven.movie.search.mvp.p101ui.fragment.SearchHistoryFragment;
import com.seven.movie.search.p100di.module.SearchHistoryModule;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {SearchHistoryModule.class})
/* renamed from: com.seven.movie.search.di.component.SearchHistoryComponent */
/* loaded from: classes3.dex */
public interface SearchHistoryComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.search.di.component.SearchHistoryComponent$Builder */
    /* loaded from: classes3.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        SearchHistoryComponent build();

        @BindsInstance
        Builder view(SearchHistoryContract.View view);
    }

    void inject(SearchHistoryFragment searchHistoryFragment);
}

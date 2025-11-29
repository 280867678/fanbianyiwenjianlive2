package com.seven.movie.search.p100di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.search.mvp.contract.SearchHotContract;
import com.seven.movie.search.mvp.p101ui.fragment.SearchHotFragment;
import com.seven.movie.search.p100di.module.SearchHotModule;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {SearchHotModule.class})
/* renamed from: com.seven.movie.search.di.component.SearchHotComponent */
/* loaded from: classes3.dex */
public interface SearchHotComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.search.di.component.SearchHotComponent$Builder */
    /* loaded from: classes3.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        SearchHotComponent build();

        @BindsInstance
        Builder view(SearchHotContract.View view);
    }

    void inject(SearchHotFragment searchHotFragment);
}

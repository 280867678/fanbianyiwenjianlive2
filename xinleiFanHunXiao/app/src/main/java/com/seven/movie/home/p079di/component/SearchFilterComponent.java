package com.seven.movie.home.p079di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.home.mvp.contract.SearchFilterContract;
import com.seven.movie.home.mvp.p080ui.fragment.SearchFilterFragment;
import com.seven.movie.home.p079di.module.SearchFilterModule;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {SearchFilterModule.class})
/* renamed from: com.seven.movie.home.di.component.SearchFilterComponent */
/* loaded from: classes11.dex */
public interface SearchFilterComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.home.di.component.SearchFilterComponent$Builder */
    /* loaded from: classes11.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        SearchFilterComponent build();

        @BindsInstance
        Builder view(SearchFilterContract.View view);
    }

    void inject(SearchFilterFragment searchFilterFragment);
}

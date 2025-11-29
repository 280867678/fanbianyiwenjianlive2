package com.seven.movie.search.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.search.di.module.SearchResultNewModule;
import com.seven.movie.search.mvp.contract.SearchResultNewContract;
import com.seven.movie.search.mvp.ui.fragment.SearchResultNewFragment;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {SearchResultNewModule.class})
/* loaded from: classes3.dex */
public interface SearchResultNewComponent {

    @Component.Builder
    /* loaded from: classes3.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        SearchResultNewComponent build();

        @BindsInstance
        Builder view(SearchResultNewContract.View view);
    }

    void inject(SearchResultNewFragment searchResultNewFragment);
}

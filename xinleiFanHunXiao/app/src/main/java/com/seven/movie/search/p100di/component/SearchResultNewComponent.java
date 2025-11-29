package com.seven.movie.search.p100di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.search.mvp.contract.SearchResultNewContract;
import com.seven.movie.search.mvp.p101ui.fragment.SearchResultNewFragment;
import com.seven.movie.search.p100di.module.SearchResultNewModule;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {SearchResultNewModule.class})
/* renamed from: com.seven.movie.search.di.component.SearchResultNewComponent */
/* loaded from: classes3.dex */
public interface SearchResultNewComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.search.di.component.SearchResultNewComponent$Builder */
    /* loaded from: classes3.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        SearchResultNewComponent build();

        @BindsInstance
        Builder view(SearchResultNewContract.View view);
    }

    void inject(SearchResultNewFragment searchResultNewFragment);
}

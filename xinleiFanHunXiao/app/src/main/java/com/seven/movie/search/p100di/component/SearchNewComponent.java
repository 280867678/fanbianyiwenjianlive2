package com.seven.movie.search.p100di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.search.mvp.contract.SearchNewContract;
import com.seven.movie.search.mvp.p101ui.fragment.SearchNewFragment;
import com.seven.movie.search.p100di.module.SearchNewModule;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {SearchNewModule.class})
/* renamed from: com.seven.movie.search.di.component.SearchNewComponent */
/* loaded from: classes3.dex */
public interface SearchNewComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.search.di.component.SearchNewComponent$Builder */
    /* loaded from: classes3.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        SearchNewComponent build();

        @BindsInstance
        Builder view(SearchNewContract.View view);
    }

    void inject(SearchNewFragment searchNewFragment);
}

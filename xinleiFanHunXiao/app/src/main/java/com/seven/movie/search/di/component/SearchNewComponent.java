package com.seven.movie.search.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.search.di.module.SearchNewModule;
import com.seven.movie.search.mvp.contract.SearchNewContract;
import com.seven.movie.search.mvp.ui.fragment.SearchNewFragment;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {SearchNewModule.class})
/* loaded from: classes3.dex */
public interface SearchNewComponent {

    @Component.Builder
    /* loaded from: classes3.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        SearchNewComponent build();

        @BindsInstance
        Builder view(SearchNewContract.View view);
    }

    void inject(SearchNewFragment searchNewFragment);
}
